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

public final class GeobFrame
extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>(){

        public final GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        public final GeobFrame[] newArray(int n2) {
            return new GeobFrame[n2];
        }
    };
    public static final String ID = "GEOB";
    public final byte[] data;
    public final String description;
    public final String filename;
    public final String mimeType;

    GeobFrame(Parcel parcel) {
        super(ID);
        this.mimeType = parcel.readString();
        this.filename = parcel.readString();
        this.description = parcel.readString();
        this.data = parcel.createByteArray();
    }

    public GeobFrame(String string, String string2, String string3, byte[] arrby) {
        super(ID);
        this.mimeType = string;
        this.filename = string2;
        this.description = string3;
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
            GeobFrame geobFrame = (GeobFrame)((Object)object);
            return Util.areEqual((Object)this.mimeType, (Object)geobFrame.mimeType) && Util.areEqual((Object)this.filename, (Object)geobFrame.filename) && Util.areEqual((Object)this.description, (Object)geobFrame.description) && Arrays.equals((byte[])this.data, (byte[])geobFrame.data);
        }
        return false;
    }

    public final int hashCode() {
        String string = this.mimeType;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = 31 * (527 + n2);
        String string2 = this.filename;
        int n4 = string2 != null ? string2.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string3 = this.description;
        int n6 = 0;
        if (string3 != null) {
            n6 = string3.hashCode();
        }
        return 31 * (n5 + n6) + Arrays.hashCode((byte[])this.data);
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        stringBuilder.append(": mimeType=");
        stringBuilder.append(this.mimeType);
        stringBuilder.append(", filename=");
        stringBuilder.append(this.filename);
        stringBuilder.append(", description=");
        stringBuilder.append(this.description);
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.mimeType);
        parcel.writeString(this.filename);
        parcel.writeString(this.description);
        parcel.writeByteArray(this.data);
    }

}

