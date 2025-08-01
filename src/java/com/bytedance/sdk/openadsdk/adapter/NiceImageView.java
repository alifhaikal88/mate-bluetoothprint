/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.Path$Direction
 *  android.graphics.Path$Op
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.RectF
 *  android.graphics.Xfermode
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  java.lang.Math
 */
package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class NiceImageView
extends PAGImageView {
    private final Context a;
    private boolean b;
    private boolean c;
    private int d;
    private int e = -1;
    private int f;
    private int g = -1;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private final Xfermode n;
    private int o;
    private int p;
    private float q;
    private final float[] r;
    private final float[] s;
    private RectF t;
    private final RectF u;
    private final Paint v;
    private final Path w;
    private Path x;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public NiceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a = context;
        this.h = ad.b(context, 10.0f);
        this.r = new float[8];
        this.s = new float[8];
        this.u = new RectF();
        this.t = new RectF();
        this.v = new Paint();
        this.w = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.n = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.n = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.x = new Path();
        }
        this.c();
        this.d();
    }

    private void a() {
        if (!this.b) {
            RectF rectF = this.u;
            int n2 = this.d;
            rectF.set((float)n2 / 2.0f, (float)n2 / 2.0f, (float)this.o - (float)n2 / 2.0f, (float)this.p - (float)n2 / 2.0f);
        }
    }

    private void a(int n2, int n3) {
        this.w.reset();
        this.v.setStrokeWidth((float)n2);
        this.v.setColor(n3);
        this.v.setStyle(Paint.Style.STROKE);
    }

    private void a(Canvas canvas) {
        if (this.b) {
            int n2;
            int n3 = this.d;
            if (n3 > 0) {
                this.a(canvas, n3, this.e, this.q - (float)n3 / 2.0f);
            }
            if ((n2 = this.f) > 0) {
                this.a(canvas, n2, this.g, this.q - (float)this.d - (float)n2 / 2.0f);
                return;
            }
        } else {
            int n4 = this.d;
            if (n4 > 0) {
                this.a(canvas, n4, this.e, this.u, this.r);
            }
        }
    }

    private void a(Canvas canvas, int n2, int n3, float f2) {
        this.a(n2, n3);
        this.w.addCircle((float)this.o / 2.0f, (float)this.p / 2.0f, f2, Path.Direction.CCW);
        canvas.drawPath(this.w, this.v);
    }

    private void a(Canvas canvas, int n2, int n3, RectF rectF, float[] arrf) {
        this.a(n2, n3);
        this.w.addRoundRect(rectF, arrf, Path.Direction.CCW);
        canvas.drawPath(this.w, this.v);
    }

    private void a(boolean bl) {
        if (bl) {
            this.h = 0;
        }
        this.c();
        this.a();
        this.invalidate();
    }

    private void b() {
        if (this.b) {
            float f2;
            this.q = f2 = (float)Math.min((int)this.o, (int)this.p) / 2.0f;
            RectF rectF = this.t;
            int n2 = this.o;
            float f3 = (float)n2 / 2.0f - f2;
            int n3 = this.p;
            rectF.set(f3, (float)n3 / 2.0f - f2, f2 + (float)n2 / 2.0f, f2 + (float)n3 / 2.0f);
            return;
        }
        this.t.set(0.0f, 0.0f, (float)this.o, (float)this.p);
        if (this.c) {
            this.t = this.u;
        }
    }

    private void c() {
        if (this.b) {
            return;
        }
        int n2 = this.h;
        if (n2 > 0) {
            float[] arrf;
            for (int i2 = 0; i2 < (arrf = this.r).length; ++i2) {
                int n3 = this.h;
                arrf[i2] = n3;
                this.s[i2] = (float)n3 - (float)this.d / 2.0f;
            }
        } else {
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float[] arrf = this.r;
            int n4 = this.i;
            arrf[1] = f3 = (float)n4;
            arrf[0] = f3;
            int n5 = this.j;
            arrf[3] = f6 = (float)n5;
            arrf[2] = f6;
            int n6 = this.l;
            arrf[5] = f9 = (float)n6;
            arrf[4] = f9;
            int n7 = this.k;
            arrf[7] = f7 = (float)n7;
            arrf[6] = f7;
            float[] arrf2 = this.s;
            float f10 = n4;
            int n8 = this.d;
            arrf2[1] = f2 = f10 - (float)n8 / 2.0f;
            arrf2[0] = f2;
            arrf2[3] = f5 = (float)n5 - (float)n8 / 2.0f;
            arrf2[2] = f5;
            arrf2[5] = f8 = (float)n6 - (float)n8 / 2.0f;
            arrf2[4] = f8;
            arrf2[7] = f4 = (float)n7 - (float)n8 / 2.0f;
            arrf2[6] = f4;
        }
    }

    private void d() {
        if (!this.b) {
            this.f = 0;
        }
    }

    public void isCircle(boolean bl) {
        this.b = bl;
        this.d();
        this.b();
        this.invalidate();
    }

    public void isCoverSrc(boolean bl) {
        this.c = bl;
        this.b();
        this.invalidate();
    }

    protected void onDraw(Canvas canvas) {
        canvas.saveLayer(this.t, null, 31);
        if (!this.c) {
            int n2 = this.o;
            int n3 = this.d;
            int n4 = n2 - n3 * 2;
            int n5 = this.f;
            float f2 = 1.0f * (float)(n4 - n5 * 2) / (float)n2;
            int n6 = this.p;
            canvas.scale(f2, 1.0f * (float)(n6 - n3 * 2 - n5 * 2) / (float)n6, (float)n2 / 2.0f, (float)n6 / 2.0f);
        }
        super.onDraw(canvas);
        this.v.reset();
        this.w.reset();
        if (this.b) {
            this.w.addCircle((float)this.o / 2.0f, (float)this.p / 2.0f, this.q, Path.Direction.CCW);
        } else {
            this.w.addRoundRect(this.t, this.s, Path.Direction.CCW);
        }
        this.v.setAntiAlias(true);
        this.v.setStyle(Paint.Style.FILL);
        this.v.setXfermode(this.n);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.w, this.v);
        } else {
            this.x.addRect(this.t, Path.Direction.CCW);
            this.x.op(this.w, Path.Op.DIFFERENCE);
            canvas.drawPath(this.x, this.v);
        }
        this.v.setXfermode(null);
        int n7 = this.m;
        if (n7 != 0) {
            this.v.setColor(n7);
            canvas.drawPath(this.w, this.v);
        }
        canvas.restore();
        this.a(canvas);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.o = n2;
        this.p = n3;
        this.a();
        this.b();
    }

    public void setBorderColor(int n2) {
        this.e = n2;
        this.invalidate();
    }

    public void setBorderWidth(int n2) {
        this.d = ad.b(this.a, (float)n2);
        this.a(false);
    }

    public void setCornerBottomLeftRadius(int n2) {
        this.k = ad.b(this.a, (float)n2);
        this.a(true);
    }

    public void setCornerBottomRightRadius(int n2) {
        this.l = ad.b(this.a, (float)n2);
        this.a(true);
    }

    public void setCornerRadius(int n2) {
        this.h = ad.b(this.a, (float)n2);
        this.a(false);
    }

    public void setCornerTopLeftRadius(int n2) {
        this.i = ad.b(this.a, (float)n2);
        this.a(true);
    }

    public void setCornerTopRightRadius(int n2) {
        this.j = ad.b(this.a, (float)n2);
        this.a(true);
    }

    public void setInnerBorderColor(int n2) {
        this.g = n2;
        this.invalidate();
    }

    public void setInnerBorderWidth(int n2) {
        this.f = ad.b(this.a, (float)n2);
        this.d();
        this.invalidate();
    }

    public void setMaskColor(int n2) {
        this.m = n2;
        this.invalidate();
    }
}

