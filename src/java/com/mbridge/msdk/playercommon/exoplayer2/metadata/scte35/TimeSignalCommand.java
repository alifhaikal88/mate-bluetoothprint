/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceCommand;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

public final class TimeSignalCommand
extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new Parcelable.Creator<TimeSignalCommand>(){

        public final TimeSignalCommand createFromParcel(Parcel parcel) {
            TimeSignalCommand timeSignalCommand = new TimeSignalCommand(parcel.readLong(), parcel.readLong());
            return timeSignalCommand;
        }

        public final TimeSignalCommand[] newArray(int n2) {
            return new TimeSignalCommand[n2];
        }
    };
    public final long playbackPositionUs;
    public final long ptsTime;

    private TimeSignalCommand(long l2, long l3) {
        this.ptsTime = l2;
        this.playbackPositionUs = l3;
    }

    static TimeSignalCommand parseFromSection(ParsableByteArray parsableByteArray, long l2, TimestampAdjuster timestampAdjuster) {
        long l3 = TimeSignalCommand.parseSpliceTime(parsableByteArray, l2);
        return new TimeSignalCommand(l3, timestampAdjuster.adjustTsTimestamp(l3));
    }

    static long parseSpliceTime(ParsableByteArray parsableByteArray, long l2) {
        long l3 = parsableByteArray.readUnsignedByte();
        if ((128L & l3) != 0L) {
            return 0x1FFFFFFFFL & l2 + ((l3 & 1L) << 32 | parsableByteArray.readUnsignedInt());
        }
        return -9223372036854775807L;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeLong(this.ptsTime);
        parcel.writeLong(this.playbackPositionUs);
    }

}

