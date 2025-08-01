/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Cap
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.Xfermode
 *  android.graphics.drawable.BitmapDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import com.bytedance.sdk.component.utils.l;

public class BrushMaskView
extends View {
    private static final String a = "BrushMaskView";
    private Paint b;
    private Bitmap c;
    private Canvas d;
    private Paint e;
    private BitmapDrawable f;
    private Paint g;
    private Path h;
    private Path i;
    private Paint j;

    public BrushMaskView(Context context) {
        super(context);
        this.a(context);
    }

    private int a(int n2) {
        int n3 = View.MeasureSpec.getMode((int)n2);
        int n4 = View.MeasureSpec.getSize((int)n2);
        if (n3 == 1073741824) {
            return n4;
        }
        if (n3 == Integer.MIN_VALUE) {
            return Math.min((int)0, (int)n4);
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(int n2, int n3) {
        if (n2 <= 0) return;
        if (n3 <= 0) {
            return;
        }
        try {
            Bitmap bitmap;
            this.c = bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
            Canvas canvas = this.d;
            if (canvas == null) {
                this.d = new Canvas(this.c);
            } else {
                canvas.setBitmap(bitmap);
            }
            RectF rectF = new RectF(0.0f, 0.0f, (float)n2, (float)n3);
            this.d.drawRoundRect(rectF, 120.0f, 120.0f, this.b);
            if (this.f == null) return;
            Rect rect = new Rect(0, 0, n2, n3);
            this.f.setBounds(rect);
            this.f.draw(this.d);
            return;
        }
        catch (Exception exception) {
            l.e((String)a, (String)exception.getMessage());
        }
    }

    private void a(Context context) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        this.b = paint3 = new Paint();
        paint3.setAntiAlias(true);
        this.b.setDither(true);
        this.setMaskColor(-1426063361);
        this.e = paint4 = new Paint();
        paint4.setAntiAlias(true);
        this.e.setDither(true);
        this.j = paint2 = new Paint();
        paint2.setColor(-7829368);
        this.j.setAlpha(100);
        this.j.setAntiAlias(true);
        this.j.setDither(true);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeCap(Paint.Cap.ROUND);
        if (Build.VERSION.SDK_INT >= 21) {
            this.setWatermark(-1);
        } else {
            this.setMaskColor(-1426063361);
        }
        this.g = paint = new Paint();
        paint.setAntiAlias(true);
        this.g.setDither(true);
        this.g.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setStrokeCap(Paint.Cap.ROUND);
        this.setEraserSize(60.0f);
        this.h = new Path();
        this.i = new Path();
    }

    private void b(float f2, float f3) {
        this.h.reset();
        this.i.reset();
        this.h.moveTo(f2, f3);
        this.i.moveTo(f2, f3);
    }

    public void a() {
        this.a(this.getWidth(), this.getHeight());
        this.invalidate();
    }

    public void a(float f2, float f3) {
        this.b(f2, f3);
        this.invalidate();
    }

    public void b() {
        this.c();
    }

    public void c() {
        final int n2 = this.getWidth();
        final int n3 = this.getHeight();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400L);
        valueAnimator.setIntValues(new int[]{0, n2});
        valueAnimator.setInterpolator(new TimeInterpolator(){

            public float getInterpolation(float f2) {
                int n22 = (int)(f2 * (float)n2);
                if (BrushMaskView.this.d != null) {
                    Canvas canvas = BrushMaskView.this.d;
                    int n32 = n3;
                    canvas.drawRect(0.0f, (float)(n32 / 2), (float)(n22 - 50), (float)(n32 / 2), BrushMaskView.this.g);
                    BrushMaskView.this.d.drawCircle((float)n22, (float)(n3 / 2), 10.0f, BrushMaskView.this.g);
                }
                BrushMaskView.this.postInvalidate();
                return f2;
            }
        });
        valueAnimator.start();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.e);
        }
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        this.setMeasuredDimension(this.a(n2), this.a(n3));
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.a(n2, n3);
    }

    public void setEraserSize(float f2) {
        this.g.setStrokeWidth(f2);
        this.j.setStrokeWidth(f2);
    }

    public void setMaskColor(int n2) {
        this.b.setColor(n2);
    }

    public void setWatermark(int n2) {
        if (n2 == -1) {
            this.f = null;
            return;
        }
        this.f = new BitmapDrawable(BitmapFactory.decodeResource((Resources)this.getResources(), (int)n2));
    }

}

