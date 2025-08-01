/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.view.View
 *  android.view.animation.LinearInterpolator
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

public class RippleView
extends View {
    private float a;
    private float b;
    private ValueAnimator c;
    private ValueAnimator d;
    private Paint e;
    private long f = 300L;
    private float g = 0.0f;
    private float h;
    private Animator.AnimatorListener i;
    private int j;

    public RippleView(Context context, int n2) {
        super(context);
        this.j = n2;
        this.a();
    }

    public void a() {
        Paint paint;
        this.e = paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.e.setColor(this.j);
    }

    public void b() {
        ValueAnimator valueAnimator;
        float[] arrf = new float[]{0.0f, this.h};
        this.c = valueAnimator = ValueAnimator.ofFloat((float[])arrf);
        valueAnimator.setDuration(this.f);
        this.c.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.g = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        this.c.start();
    }

    public void c() {
        ValueAnimator valueAnimator;
        float[] arrf = new float[]{this.h, 0.0f};
        this.d = valueAnimator = ValueAnimator.ofFloat((float[])arrf);
        valueAnimator.setDuration(this.f);
        this.d.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.g = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.i;
        if (animatorListener != null) {
            this.d.addListener(animatorListener);
        }
        this.d.start();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.a, this.b, this.g, this.e);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.a = (float)n2 / 2.0f;
        this.b = (float)n3 / 2.0f;
        this.h = (float)(Math.hypot((double)n2, (double)n3) / 2.0);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.i = animatorListener;
    }

}

