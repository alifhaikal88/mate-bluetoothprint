/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.LinearGradient
 *  android.graphics.Matrix
 *  android.graphics.Paint
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.RectF
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.Xfermode
 *  android.widget.TextView
 *  java.lang.Float
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.widget.TextView;

public class ButtonFlash
extends TextView {
    private int a;
    private int b;
    private Paint c;
    private LinearGradient d;
    private RectF e;
    private Matrix f;
    private ValueAnimator g;
    private boolean h = true;

    public ButtonFlash(Context context) {
        super(context);
        this.b();
    }

    private void b() {
        this.e = new RectF();
        this.c = new Paint();
        this.c();
    }

    private void c() {
        ValueAnimator valueAnimator;
        this.g = valueAnimator = ValueAnimator.ofFloat((float[])new float[]{0.0f, 1.0f});
        valueAnimator.setDuration(3000L);
        this.g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f2 = ((Float)valueAnimator.getAnimatedValue()).floatValue() * (float)(2 * ButtonFlash.this.a) - (float)ButtonFlash.this.a;
                if (ButtonFlash.this.f != null) {
                    ButtonFlash.this.f.setTranslate(f2, (float)ButtonFlash.this.b);
                }
                if (ButtonFlash.this.d != null) {
                    ButtonFlash.this.d.setLocalMatrix(ButtonFlash.this.f);
                }
                ButtonFlash.this.invalidate();
            }
        });
        if (this.h) {
            this.g.setRepeatCount(-1);
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
            }
        }
    }

    public void a() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.g.cancel();
            this.invalidate();
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f != null) {
            canvas.drawRoundRect(this.e, 100.0f, 100.0f, this.c);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        LinearGradient linearGradient;
        Matrix matrix;
        super.onSizeChanged(n2, n3, n4, n5);
        this.a = n2;
        this.b = n3;
        this.d = linearGradient = new LinearGradient(0.0f, 0.0f, (float)this.a / 2.0f, (float)this.b, new int[]{16777215, 1358954495, 16777215}, new float[]{0.1f, 0.3f, 0.5f}, Shader.TileMode.CLAMP);
        this.c.setShader((Shader)linearGradient);
        this.c.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        this.f = matrix = new Matrix();
        matrix.setTranslate((float)(-this.a), (float)this.b);
        this.d.setLocalMatrix(this.f);
        this.e.set(0.0f, 0.0f, (float)this.a, (float)this.b);
    }

    public void setAutoRun(boolean bl) {
        this.h = bl;
    }

}

