/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Parcel
 *  android.os.Parcelable
 *  android.os.Parcelable$Creator
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

public final class ChapterTocFrame
extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>(){

        public final ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        public final ChapterTocFrame[] newArray(int n2) {
            return new ChapterTocFrame[n2];
        }
    };
    public static final String ID = "CTOC";
    public final String[] children;
    public final String elementId;
    public final boolean isOrdered;
    public final boolean isRoot;
    private final Id3Frame[] subFrames;

    ChapterTocFrame(Parcel parcel) {
        super(ID);
        this.elementId = parcel.readString();
        byte by = parcel.readByte();
        boolean bl = true;
        int n2 = 0;
        boolean bl2 = by != 0;
        this.isRoot = bl2;
        if (parcel.readByte() == 0) {
            bl = false;
        }
        this.isOrdered = bl;
        this.children = parcel.createStringArray();
        int n3 = parcel.readInt();
        this.subFrames = new Id3Frame[n3];
        while (n2 < n3) {
            this.subFrames[n2] = (Id3Frame)parcel.readParcelable(Id3Frame.class.getClassLoader());
            ++n2;
        }
    }

    public ChapterTocFrame(String string2, boolean bl, boolean bl2, String[] arrstring, Id3Frame[] arrid3Frame) {
        super(ID);
        this.elementId = string2;
        this.isRoot = bl;
        this.isOrdered = bl2;
        this.children = arrstring;
        this.subFrames = arrid3Frame;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame)object;
            return this.isRoot == chapterTocFrame.isRoot && this.isOrdered == chapterTocFrame.isOrdered && Util.areEqual(this.elementId, chapterTocFrame.elementId) && Arrays.equals((Object[])this.children, (Object[])chapterTocFrame.children) && Arrays.equals((Object[])this.subFrames, (Object[])chapterTocFrame.subFrames);
        }
        return false;
    }

    public final Id3Frame getSubFrame(int n2) {
        return this.subFrames[n2];
    }

    public final int getSubFrameCount() {
        return this.subFrames.length;
    }

    public final int hashCode() {
        int n2 = 31 * (31 * (527 + this.isRoot) + this.isOrdered);
        String string2 = this.elementId;
        int n3 = string2 != null ? string2.hashCode() : 0;
        return n2 + n3;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.elementId);
        parcel.writeByte((byte)(this.isRoot ? 1 : 0));
        parcel.writeByte((byte)(this.isOrdered ? 1 : 0));
        parcel.writeStringArray(this.children);
        parcel.writeInt(this.subFrames.length);
        Id3Frame[] arrid3Frame = this.subFrames;
        int n3 = arrid3Frame.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            parcel.writeParcelable((Parcelable)arrid3Frame[i2], 0);
        }
    }

}

