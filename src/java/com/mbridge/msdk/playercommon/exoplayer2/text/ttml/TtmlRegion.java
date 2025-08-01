/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

final class TtmlRegion {
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final float width;

    public TtmlRegion(String string2) {
        this(string2, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public TtmlRegion(String string2, float f2, float f3, int n2, int n3, float f4, int n4, float f5) {
        this.id = string2;
        this.position = f2;
        this.line = f3;
        this.lineType = n2;
        this.lineAnchor = n3;
        this.width = f4;
        this.textSizeType = n4;
        this.textSize = f5;
    }
}

