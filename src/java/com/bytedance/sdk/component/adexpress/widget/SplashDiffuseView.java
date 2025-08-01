/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.LinearGradient
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.util.AttributeSet
 *  android.view.View
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.component.adexpress.a.b.b;

public class SplashDiffuseView
extends View {
    private static int c = 50;
    private Paint a;
    private int b = 10;
    private ObjectAnimator d;

    public SplashDiffuseView(Context context) {
        this(context, null);
    }

    public SplashDiffuseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public SplashDiffuseView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.b();
    }

    private void b() {
        Paint paint;
        ObjectAnimator objectAnimator;
        this.a = paint = new Paint();
        paint.setAntiAlias(true);
        this.a.setColor(Color.parseColor((String)"#FFFFFFFF"));
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(18.0f);
        this.d = objectAnimator = ObjectAnimator.ofFloat((Object)((Object)this), (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        objectAnimator.setDuration(200L);
    }

    public void a() {
        int n2;
        int n3;
        c = n2 = (int)Math.min((float)((float)this.getMeasuredWidth() / 2.0f), (float)((float)this.getMeasuredHeight() / 2.0f));
        c = n3 = n2 - 18;
        ValueAnimator valueAnimator = ValueAnimator.ofInt((int[])new int[]{10, n3});
        valueAnimator.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        valueAnimator.setDuration(500L);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int n2 = (Integer)valueAnimator.getAnimatedValue();
                SplashDiffuseView.this.b = n2;
                SplashDiffuseView.this.invalidate();
            }
        });
        valueAnimator.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                SplashDiffuseView.this.d.start();
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                SplashDiffuseView.this.setVisibility(0);
                SplashDiffuseView.this.setAlpha(1.0f);
            }
        });
        valueAnimator.start();
    }

    public void invalidate() {
        if (this.hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void onDraw(Canvas canvas) {
        Paint paint = this.a;
        LinearGradient linearGradient = new LinearGradient((float)(this.getMeasuredWidth() / 2), 0.0f, (float)(this.getMeasuredWidth() / 2), (float)this.getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP);
        paint.setShader((Shader)linearGradient);
        canvas.drawCircle((float)this.getMeasuredWidth() / 2.0f, (float)this.getMeasuredHeight() / 2.0f, (float)this.b, this.a);
    }

}

