/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.drawable.ClipDrawable
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.LayerDrawable
 *  android.graphics.drawable.RotateDrawable
 *  android.graphics.drawable.ScaleDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.LinearInterpolator
 *  android.widget.FrameLayout
 *  java.lang.Integer
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.customview;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.a;

public class PAGProgressBar
extends FrameLayout {
    private int a = 100;
    private int b;
    private Drawable c;
    private Drawable d;
    private Drawable e;
    private boolean f;
    private ValueAnimator g;

    public PAGProgressBar(Context context) {
        super(context);
    }

    public PAGProgressBar(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    private void a() {
        ValueAnimator valueAnimator;
        this.g = valueAnimator = ValueAnimator.ofInt((int[])new int[]{0, 10000});
        valueAnimator.setDuration(2000L);
        this.g.setRepeatCount(-1);
        this.g.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.g.setRepeatMode(1);
        this.g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PAGProgressBar.this.setProgress((Integer)valueAnimator.getAnimatedValue());
            }
        });
        this.g.start();
        this.setMax(10000);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        if (this.e != null) {
            this.a();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.g.removeAllUpdateListeners();
            this.g = null;
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.e = drawable;
        this.setProgressDrawable(drawable);
        if (this.f && this.g == null) {
            this.a();
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a.a(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    public void setMax(int n2) {
        this.a = n2;
    }

    public void setPadding(int n2, int n3, int n4, int n5) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.setPaddingRelative(n2, n3, n4, n5);
            return;
        }
        super.setPadding(n2, n3, n4, n5);
    }

    public void setProgress(int n2) {
        this.b = n2;
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setLevel((int)(10000.0f * (float)n2 / (float)this.a));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        Drawable drawable2;
        this.d = drawable;
        this.setBackground(drawable);
        Drawable drawable3 = this.d;
        if (drawable3 instanceof LayerDrawable) {
            int n2 = ((LayerDrawable)drawable3).getNumberOfLayers();
            for (int i2 = 0; i2 < n2; ++i2) {
                Drawable drawable4 = ((LayerDrawable)this.d).getDrawable(i2);
                if (!(drawable4 instanceof ScaleDrawable) && !(drawable4 instanceof ClipDrawable)) continue;
                this.c = drawable4;
            }
        }
        if ((drawable2 = this.d) instanceof RotateDrawable) {
            this.c = drawable2;
        }
    }

}

