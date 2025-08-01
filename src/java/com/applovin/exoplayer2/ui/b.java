/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.util.AttributeSet
 *  android.view.View
 *  com.applovin.exoplayer2.ui.SubtitleView
 *  com.applovin.exoplayer2.ui.SubtitleView$a
 *  com.applovin.exoplayer2.ui.i
 *  com.applovin.exoplayer2.ui.j
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.ui.SubtitleView;
import com.applovin.exoplayer2.ui.c;
import com.applovin.exoplayer2.ui.i;
import com.applovin.exoplayer2.ui.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class b
extends View
implements SubtitleView.a {
    private final List<i> a = new ArrayList();
    private List<a> b = Collections.emptyList();
    private int c = 0;
    private float d = 0.0533f;
    private c e = c.a;
    private float f = 0.08f;

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static a a(a a2) {
        a.a a3 = a2.a().a(-3.4028235E38f).b(Integer.MIN_VALUE).a((Layout.Alignment)null);
        if (a2.g == 0) {
            a3.a(1.0f - a2.f, 0);
        } else {
            a3.a(-a2.f - 1.0f, 1);
        }
        int n2 = a2.h;
        if (n2 != 0) {
            if (n2 == 2) {
                a3.a(0);
            }
        } else {
            a3.a(2);
        }
        return a3.e();
    }

    public void a(List<a> list, c c2, float f2, int n2, float f3) {
        this.b = list;
        this.e = c2;
        this.d = f2;
        this.c = n2;
        this.f = f3;
        while (this.a.size() < list.size()) {
            this.a.add((Object)new i(this.getContext()));
        }
        this.invalidate();
    }

    public void dispatchDraw(Canvas canvas) {
        List<a> list = this.b;
        if (list.isEmpty()) {
            return;
        }
        int n2 = this.getHeight();
        int n3 = this.getPaddingLeft();
        int n4 = this.getPaddingTop();
        int n5 = this.getWidth() - this.getPaddingRight();
        int n6 = n2 - this.getPaddingBottom();
        if (n6 > n4) {
            if (n5 <= n3) {
                return;
            }
            int n7 = n6 - n4;
            float f2 = j.a((int)this.c, (float)this.d, (int)n2, (int)n7);
            if (f2 <= 0.0f) {
                return;
            }
            int n8 = list.size();
            int n9 = 0;
            while (n9 < n8) {
                a a2 = (a)list.get(n9);
                if (a2.q != Integer.MIN_VALUE) {
                    a2 = b.a(a2);
                }
                a a3 = a2;
                float f3 = j.a((int)a3.o, (float)a3.p, (int)n2, (int)n7);
                i i2 = (i)this.a.get(n9);
                c c2 = this.e;
                float f4 = this.f;
                int n10 = n9;
                int n11 = n8;
                int n12 = n7;
                int n13 = n6;
                int n14 = n5;
                int n15 = n5;
                i2.a(a3, c2, f2, f3, f4, canvas, n3, n4, n14, n13);
                n9 = n10 + 1;
                n8 = n11;
                n7 = n12;
                n6 = n13;
                n5 = n15;
            }
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

