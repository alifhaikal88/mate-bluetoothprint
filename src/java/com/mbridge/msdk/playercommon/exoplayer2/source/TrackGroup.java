/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;

public final class TrackGroup
implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new Parcelable.Creator<TrackGroup>(){

        public final TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        public final TrackGroup[] newArray(int n2) {
            return new TrackGroup[n2];
        }
    };
    private final Format[] formats;
    private int hashCode;
    public final int length;

    TrackGroup(Parcel parcel) {
        int n2;
        this.length = n2 = parcel.readInt();
        this.formats = new Format[n2];
        for (int i2 = 0; i2 < this.length; ++i2) {
            this.formats[i2] = (Format)parcel.readParcelable(Format.class.getClassLoader());
        }
    }

    public /* varargs */ TrackGroup(Format ... arrformat) {
        boolean bl = arrformat.length > 0;
        Assertions.checkState((boolean)bl);
        this.formats = arrformat;
        this.length = arrformat.length;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            TrackGroup trackGroup = (TrackGroup)object;
            return this.length == trackGroup.length && Arrays.equals((Object[])this.formats, (Object[])trackGroup.formats);
        }
        return false;
    }

    public final Format getFormat(int n2) {
        return this.formats[n2];
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 527 + Arrays.hashCode((Object[])this.formats);
        }
        return this.hashCode;
    }

    public final int indexOf(Format format) {
        Format[] arrformat;
        for (int i2 = 0; i2 < (arrformat = this.formats).length; ++i2) {
            if (format != arrformat[i2]) continue;
            return i2;
        }
        return -1;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeInt(this.length);
        for (int i2 = 0; i2 < this.length; ++i2) {
            parcel.writeParcelable((Parcelable)this.formats[i2], 0);
        }
    }

}

