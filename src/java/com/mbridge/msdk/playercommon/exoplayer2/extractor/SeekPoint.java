/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

public final class SeekPoint {
    public static final SeekPoint START = new SeekPoint(0L, 0L);
    public final long position;
    public final long timeUs;

    public SeekPoint(long l2, long l3) {
        this.timeUs = l2;
        this.position = l3;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            SeekPoint seekPoint = (SeekPoint)object;
            return this.timeUs == seekPoint.timeUs && this.position == seekPoint.position;
        }
        return false;
    }

    public final int hashCode() {
        return 31 * (int)this.timeUs + (int)this.position;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[timeUs=");
        stringBuilder.append(this.timeUs);
        stringBuilder.append(", position=");
        stringBuilder.append(this.position);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

