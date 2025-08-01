/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceCommand
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35.SpliceCommand;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

public final class PrivateCommand
extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new Parcelable.Creator<PrivateCommand>(){

        public final PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel);
        }

        public final PrivateCommand[] newArray(int n2) {
            return new PrivateCommand[n2];
        }
    };
    public final byte[] commandBytes;
    public final long identifier;
    public final long ptsAdjustment;

    private PrivateCommand(long l2, byte[] arrby, long l3) {
        this.ptsAdjustment = l3;
        this.identifier = l2;
        this.commandBytes = arrby;
    }

    private PrivateCommand(Parcel parcel) {
        this.ptsAdjustment = parcel.readLong();
        this.identifier = parcel.readLong();
        byte[] arrby = new byte[parcel.readInt()];
        this.commandBytes = arrby;
        parcel.readByteArray(arrby);
    }

    static PrivateCommand parseFromSection(ParsableByteArray parsableByteArray, int n2, long l2) {
        long l3 = parsableByteArray.readUnsignedInt();
        int n3 = n2 - 4;
        byte[] arrby = new byte[n3];
        parsableByteArray.readBytes(arrby, 0, n3);
        PrivateCommand privateCommand = new PrivateCommand(l3, arrby, l2);
        return privateCommand;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeLong(this.ptsAdjustment);
        parcel.writeLong(this.identifier);
        parcel.writeInt(this.commandBytes.length);
        parcel.writeByteArray(this.commandBytes);
    }

}

