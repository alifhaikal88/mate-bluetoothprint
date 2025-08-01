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

public final class ChapterFrame
extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>(){

        public final ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        public final ChapterFrame[] newArray(int n2) {
            return new ChapterFrame[n2];
        }
    };
    public static final String ID = "CHAP";
    public final String chapterId;
    public final long endOffset;
    public final int endTimeMs;
    public final long startOffset;
    public final int startTimeMs;
    private final Id3Frame[] subFrames;

    ChapterFrame(Parcel parcel) {
        super(ID);
        this.chapterId = parcel.readString();
        this.startTimeMs = parcel.readInt();
        this.endTimeMs = parcel.readInt();
        this.startOffset = parcel.readLong();
        this.endOffset = parcel.readLong();
        int n2 = parcel.readInt();
        this.subFrames = new Id3Frame[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.subFrames[i2] = (Id3Frame)parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String string, int n2, int n3, long l2, long l3, Id3Frame[] arrid3Frame) {
        super(ID);
        this.chapterId = string;
        this.startTimeMs = n2;
        this.endTimeMs = n3;
        this.startOffset = l2;
        this.endOffset = l3;
        this.subFrames = arrid3Frame;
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
            ChapterFrame chapterFrame = (ChapterFrame)((Object)object);
            return this.startTimeMs == chapterFrame.startTimeMs && this.endTimeMs == chapterFrame.endTimeMs && this.startOffset == chapterFrame.startOffset && this.endOffset == chapterFrame.endOffset && Util.areEqual((Object)this.chapterId, (Object)chapterFrame.chapterId) && Arrays.equals((Object[])this.subFrames, (Object[])chapterFrame.subFrames);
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
        int n2 = 31 * (31 * (31 * (31 * (527 + this.startTimeMs) + this.endTimeMs) + (int)this.startOffset) + (int)this.endOffset);
        String string = this.chapterId;
        int n3 = string != null ? string.hashCode() : 0;
        return n2 + n3;
    }

    public final void writeToParcel(Parcel parcel, int n2) {
        parcel.writeString(this.chapterId);
        parcel.writeInt(this.startTimeMs);
        parcel.writeInt(this.endTimeMs);
        parcel.writeLong(this.startOffset);
        parcel.writeLong(this.endOffset);
        parcel.writeInt(this.subFrames.length);
        Id3Frame[] arrid3Frame = this.subFrames;
        int n3 = arrid3Frame.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            parcel.writeParcelable((Parcelable)arrid3Frame[i2], 0);
        }
    }

}

