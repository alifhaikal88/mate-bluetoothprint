/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class InternalFrame
extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new Parcelable.Creator<InternalFrame>(){

        public final InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        public final InternalFrame[] newArray(int n2) {
            return new InternalFrame[n2];
        }
    };
    public static final String ID = "----";
    public final String description;
    public final String domain;
    public final String text;

    InternalFrame(Parcel parcel) {
        super(ID);
        this.domain = (String)Assertions.checkNotNull((Object)parcel.readString());
        this.description = (String)Assertions.checkNotNull((Object)parcel.readString());
        this.text = (String)Assertions.checkNotNull((Object)parcel.readString());
    }

    public InternalFrame(String string2, String string3, String string4) {
        super(ID);
        this.domain = string2;
        this.description = string3;
        this.text = string4;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            InternalFrame internalFrame = (InternalFrame)object;
            return Util.areEqual(this.description, internalFrame.description) && Util.areEqual(this.domain, internalFrame.domain) && Util.areEqual(this.text, internalFrame.text);
        }
        return false;
    }

    public final int hashCode() {
        String string2 = this.domain;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = 31 * (527 + n2);
        String string3 = this.description;
        int n4 = string3 != null ? string3.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string4 = this.text;
        int n6 = 0;
        if (string4 != null) {
            n6 = string4.hashCode();
        }
        return n5 + n6;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        stringBuilder.append(": domain=");
        stringBuilder.append(this.domain);
        stringBuilder.append(", description=");
        stringBuilder.append(this.description);
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.id);
        parcel.writeString(this.domain);
        parcel.writeString(this.text);
    }

}

