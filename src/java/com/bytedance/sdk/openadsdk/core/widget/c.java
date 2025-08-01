/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.ColorFilter
 *  android.graphics.LinearGradient
 *  android.graphics.Paint
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  androidx.core.view.ViewCompat
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.o;

public class c
extends Drawable {
    private final int a;
    private final int b;
    private final int[] c;
    private final float[] d;
    private final LinearGradient e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private RectF j;
    private Paint k;

    public c(int n2, int[] arrn, float[] arrf, int n3, LinearGradient linearGradient, int n4, int n5, int n6, int n7) {
        this.a = n2;
        this.c = arrn;
        this.d = arrf;
        this.b = n3;
        this.e = linearGradient;
        this.f = n4;
        this.g = n5;
        this.h = n6;
        this.i = n7;
    }

    private void a() {
        Paint paint;
        int[] arrn;
        this.k = paint = new Paint();
        int n2 = 1;
        paint.setAntiAlias((boolean)n2);
        this.k.setShadowLayer((float)this.g, (float)this.h, (float)this.i, this.b);
        if (this.j != null && (arrn = this.c) != null && arrn.length > n2) {
            float[] arrf = this.d;
            if (arrf == null || arrf.length <= 0 || arrf.length != arrn.length) {
                n2 = 0;
            }
            Paint paint2 = this.k;
            LinearGradient linearGradient = this.e;
            if (linearGradient == null) {
                float f2 = this.j.left;
                float f3 = this.j.right;
                int[] arrn2 = this.c;
                float[] arrf2 = n2 != 0 ? this.d : null;
                float[] arrf3 = arrf2;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                linearGradient = new LinearGradient(f2, 0.0f, f3, 0.0f, arrn2, arrf3, tileMode);
            }
            paint2.setShader((Shader)linearGradient);
            return;
        }
        this.k.setColor(this.a);
    }

    public static void a(View view, a a2) {
        if (view != null) {
            if (a2 == null) {
                return;
            }
            view.setLayerType(1, null);
            ViewCompat.setBackground((View)view, (Drawable)a2.a());
        }
    }

    public void draw(Canvas canvas) {
        if (this.j == null) {
            Rect rect = this.getBounds();
            this.j = new RectF((float)(rect.left + this.g - this.h), (float)(rect.top + this.g - this.i), (float)(rect.right - this.g - this.h), (float)(rect.bottom - this.g - this.i));
        }
        if (this.k == null) {
            this.a();
        }
        RectF rectF = this.j;
        int n2 = this.f;
        canvas.drawRoundRect(rectF, (float)n2, (float)n2, this.k);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int n2) {
        Paint paint = this.k;
        if (paint != null) {
            paint.setAlpha(n2);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.k;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    public static class a {
        private int a = s.i(o.a(), "tt_ssxinmian8");
        private int b = s.i(o.a(), "tt_ssxinxian3");
        private int[] c;
        private float[] d;
        private LinearGradient e;
        private int f = 10;
        private int g = 16;
        private int h = 0;
        private int i = 0;

        public a a(int n2) {
            this.a = n2;
            return this;
        }

        public a a(int[] arrn) {
            this.c = arrn;
            return this;
        }

        public c a() {
            c c2 = new c(this.a, this.c, this.d, this.b, this.e, this.f, this.g, this.h, this.i);
            return c2;
        }

        public a b(int n2) {
            this.b = n2;
            return this;
        }

        public a c(int n2) {
            this.f = n2;
            return this;
        }

        public a d(int n2) {
            this.h = n2;
            return this;
        }

        public a e(int n2) {
            this.i = n2;
            return this;
        }
    }

}

