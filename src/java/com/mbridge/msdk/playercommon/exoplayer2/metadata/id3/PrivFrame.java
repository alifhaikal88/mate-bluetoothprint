/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

public final class PrivFrame
extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new Parcelable.Creator<PrivFrame>(){

        public final PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        public final PrivFrame[] newArray(int n2) {
            return new PrivFrame[n2];
        }
    };
    public static final String ID = "PRIV";
    public final String owner;
    public final byte[] privateData;

    PrivFrame(Parcel parcel) {
        super(ID);
        this.owner = parcel.readString();
        this.privateData = parcel.createByteArray();
    }

    public PrivFrame(String string, byte[] arrby) {
        super(ID);
        this.owner = string;
        this.privateData = arrby;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            PrivFrame privFrame = (PrivFrame)((Object)object);
            return Util.areEqual((Object)this.owner, (Object)privFrame.owner) && Arrays.equals((byte[])this.privateData, (byte[])privFrame.privateData);
        }
        return false;
    }

    public final int hashCode() {
        String string = this.owner;
        int n2 = string != null ? string.hashCode() : 0;
        return 31 * (527 + n2) + Arrays.hashCode((byte[])this.privateData);
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        stringBuilder.append(": owner=");
        stringBuilder.append(this.owner);
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.owner);
        parcel.writeByteArray(this.privateData);
    }

}

