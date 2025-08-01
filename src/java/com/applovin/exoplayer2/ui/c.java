/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Typeface
 *  android.view.accessibility.CaptioningManager
 *  android.view.accessibility.CaptioningManager$CaptionStyle
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Object
 */
package com.applovin.exoplayer2.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import com.applovin.exoplayer2.l.ai;

public final class c {
    public static final c a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final Typeface g;

    static {
        c c2;
        a = c2 = new c(-1, -16777216, 0, 0, -1, null);
    }

    public c(int n2, int n3, int n4, int n5, int n6, Typeface typeface) {
        this.b = n2;
        this.c = n3;
        this.d = n4;
        this.e = n5;
        this.f = n6;
        this.g = typeface;
    }

    public static c a(CaptioningManager.CaptionStyle captionStyle) {
        if (ai.a >= 21) {
            return c.c(captionStyle);
        }
        return c.b(captionStyle);
    }

    private static c b(CaptioningManager.CaptionStyle captionStyle) {
        c c2 = new c(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
        return c2;
    }

    private static c c(CaptioningManager.CaptionStyle captionStyle) {
        int n2 = captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : c.a.b;
        int n3 = n2;
        int n4 = captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : c.a.c;
        int n5 = n4;
        int n6 = captionStyle.hasWindowColor() ? captionStyle.windowColor : c.a.d;
        int n7 = n6;
        int n8 = captionStyle.hasEdgeType() ? captionStyle.edgeType : c.a.e;
        int n9 = n8;
        int n10 = captionStyle.hasEdgeColor() ? captionStyle.edgeColor : c.a.f;
        c c2 = new c(n3, n5, n7, n9, n10, captionStyle.getTypeface());
        return c2;
    }
}

