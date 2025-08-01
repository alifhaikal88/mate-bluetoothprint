/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.RectF
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class RingProgressView
extends View {
    private Context a;
    private Paint b;
    private RectF c;
    private float d;
    private ValueAnimator e;
    private int f = 1500;
    private boolean g;

    public RingProgressView(Context context) {
        Paint paint;
        super(context);
        this.a = context;
        this.b = paint = new Paint();
        paint.setAntiAlias(true);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(10.0f);
        this.b.setColor(Color.parseColor((String)"#80FFFFFF"));
        this.c = new RectF();
    }

    public void a() {
        ValueAnimator valueAnimator;
        this.e = valueAnimator = ValueAnimator.ofFloat((float[])new float[]{0.0f, 360.0f});
        valueAnimator.setDuration((long)this.f);
        this.e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingProgressView.this.d = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                RingProgressView.this.requestLayout();
            }
        });
        this.e.start();
    }

    public void b() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void c() {
        this.g = true;
        this.invalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g) {
            return;
        }
        canvas.drawArc(this.c, 270.0f, this.d, false, this.b);
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        int n4 = View.MeasureSpec.getSize((int)n2);
        int n5 = View.MeasureSpec.getSize((int)n3);
        this.setMeasuredDimension(Math.min((int)n4, (int)n5), Math.min((int)n4, (int)n5));
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.c.set(5.0f, 5.0f, (float)(n2 - 5), (float)(n3 - 5));
    }

    public void setDuration(int n2) {
        this.f = n2;
    }

}

