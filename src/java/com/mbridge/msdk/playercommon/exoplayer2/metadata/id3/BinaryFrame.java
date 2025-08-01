/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import java.util.Arrays;

public final class BinaryFrame
extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new Parcelable.Creator<BinaryFrame>(){

        public final BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        public final BinaryFrame[] newArray(int n2) {
            return new BinaryFrame[n2];
        }
    };
    public final byte[] data;

    BinaryFrame(Parcel parcel) {
        super(parcel.readString());
        this.data = parcel.createByteArray();
    }

    public BinaryFrame(String string, byte[] arrby) {
        super(string);
        this.data = arrby;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            BinaryFrame binaryFrame = (BinaryFrame)((Object)object);
            return this.id.equals((Object)binaryFrame.id) && Arrays.equals((byte[])this.data, (byte[])binaryFrame.data);
        }
        return false;
    }

    public final int hashCode() {
        return 31 * (527 + this.id.hashCode()) + Arrays.hashCode((byte[])this.data);
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.id);
        parcel.writeByteArray(this.data);
    }

}

