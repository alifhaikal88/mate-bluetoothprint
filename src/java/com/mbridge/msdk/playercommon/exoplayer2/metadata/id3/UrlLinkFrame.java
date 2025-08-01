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
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class UrlLinkFrame
extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new Parcelable.Creator<UrlLinkFrame>(){

        public final UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        public final UrlLinkFrame[] newArray(int n2) {
            return new UrlLinkFrame[n2];
        }
    };
    public final String description;
    public final String url;

    UrlLinkFrame(Parcel parcel) {
        super(parcel.readString());
        this.description = parcel.readString();
        this.url = parcel.readString();
    }

    public UrlLinkFrame(String string, String string2, String string3) {
        super(string);
        this.description = string2;
        this.url = string3;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            UrlLinkFrame urlLinkFrame = (UrlLinkFrame)((Object)object);
            return this.id.equals((Object)urlLinkFrame.id) && Util.areEqual((Object)this.description, (Object)urlLinkFrame.description) && Util.areEqual((Object)this.url, (Object)urlLinkFrame.url);
        }
        return false;
    }

    public final int hashCode() {
        int n2 = 31 * (527 + this.id.hashCode());
        String string = this.description;
        int n3 = string != null ? string.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string2 = this.url;
        int n5 = 0;
        if (string2 != null) {
            n5 = string2.hashCode();
        }
        return n4 + n5;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        stringBuilder.append(": url=");
        stringBuilder.append(this.url);
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.id);
        parcel.writeString(this.description);
        parcel.writeString(this.url);
    }

}

