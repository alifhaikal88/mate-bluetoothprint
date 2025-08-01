/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.AnimatorSet
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$FontMetrics
 *  android.graphics.RectF
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.animation.LinearInterpolator
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

public class TTCountdownView
extends View {
    public static final String a = s.a(o.a(), "tt_count_down_view");
    private float b;
    private float c;
    private int d;
    private float e;
    private float f;
    private final String g;
    private Paint h;
    private Paint i;
    private Paint j;
    private Paint k;
    private float l;
    private float m;
    private RectF n;
    private a o;
    private AnimatorSet p;
    private ValueAnimator q;
    private ValueAnimator r;
    private ValueAnimator s;

    private void a(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.k.getFontMetrics();
        String string = a;
        String string2 = this.g;
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            string = string2;
        }
        canvas.drawText(string, 0.0f, 0.0f - (fontMetrics.ascent + fontMetrics.descent) / 2.0f, this.k);
        canvas.restore();
    }

    private int b() {
        return (int)(2.0f * (this.b / 2.0f + this.c) + (float)ad.b(this.getContext(), 4.0f));
    }

    private void b(Canvas canvas) {
        canvas.save();
        float f2 = this.a(this.l, 360);
        float f3 = this.d;
        canvas.drawCircle(0.0f, 0.0f, this.c, this.i);
        canvas.drawCircle(0.0f, 0.0f, this.c, this.j);
        canvas.drawArc(this.n, f3, f2, false, this.h);
        canvas.restore();
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.r;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.r = null;
        }
        float[] arrf = new float[]{this.l, 0.0f};
        this.r = valueAnimator = ValueAnimator.ofFloat((float[])arrf);
        valueAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.r.setDuration((long)(1000.0f * this.a(this.l, this.e)));
        this.r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTCountdownView.this.l = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.r;
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.q = null;
        }
        float[] arrf = new float[]{this.m, 0.0f};
        this.q = valueAnimator = ValueAnimator.ofFloat((float[])arrf);
        valueAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.q.setDuration((long)(1000.0f * this.a(this.m, this.f)));
        this.q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTCountdownView.this.m = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                TTCountdownView.this.postInvalidate();
            }
        });
        return this.q;
    }

    public float a(float f2, float f3) {
        return f2 * f3;
    }

    public float a(float f2, int n2) {
        return f2 * (float)n2;
    }

    public void a() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        AnimatorSet animatorSet = this.p;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.p = null;
        }
        if ((valueAnimator2 = this.s) != null) {
            valueAnimator2.cancel();
            this.s = null;
        }
        if ((valueAnimator = this.q) != null) {
            valueAnimator.cancel();
            this.q = null;
        }
        if ((valueAnimator3 = this.r) != null) {
            valueAnimator3.cancel();
            this.r = null;
        }
        this.l = 1.0f;
        this.m = 1.0f;
        this.invalidate();
    }

    public a getCountdownListener() {
        return this.o;
    }

    protected void onDetachedFromWindow() {
        this.a();
        super.onDetachedFromWindow();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate((float)this.getMeasuredWidth() / 2.0f, (float)this.getMeasuredHeight() / 2.0f);
        this.b(canvas);
        this.a(canvas);
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        int n4 = View.MeasureSpec.getSize((int)n2);
        int n5 = View.MeasureSpec.getMode((int)n2);
        int n6 = View.MeasureSpec.getSize((int)n3);
        int n7 = View.MeasureSpec.getMode((int)n3);
        if (n5 != 1073741824) {
            n4 = this.b();
        }
        if (n7 != 1073741824) {
            n6 = this.b();
        }
        this.setMeasuredDimension(n4, n6);
    }

    public void setCountDownTime(int n2) {
        float f2;
        this.f = f2 = (float)n2;
        this.e = f2;
        this.a();
    }

    public void setCountdownListener(a a2) {
        this.o = a2;
    }

    public static interface a {
    }

}

