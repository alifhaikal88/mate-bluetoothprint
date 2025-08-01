/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.view.animation.LinearInterpolator
 *  com.bytedance.sdk.openadsdk.component.f.a
 *  com.bytedance.sdk.openadsdk.component.h.a
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.component.f;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.openadsdk.component.f.a;

public class b {
    private final com.bytedance.sdk.openadsdk.component.h.a a;
    private a b;
    private int c = 0;
    private float d = 5.0f;
    private int e = 0;
    private ValueAnimator f;
    private boolean g;

    public b(com.bytedance.sdk.openadsdk.component.h.a a2) {
        this.a = a2;
    }

    public void a() {
        ValueAnimator valueAnimator;
        int n2 = (int)(1000.0f * this.d);
        this.f = valueAnimator = ValueAnimator.ofInt((int[])new int[]{0, n2});
        valueAnimator.setDuration((long)n2);
        this.f.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int n2 = (Integer)valueAnimator.getAnimatedValue();
                b.this.a.a((long)b.this.c);
                b.this.a(n2);
            }
        });
    }

    public void a(float f2) {
        this.d = f2;
        if (f2 <= 0.0f) {
            this.d = 5.0f;
        }
        this.a();
    }

    public void a(int n2) {
        this.c = n2;
        float f2 = 1.0f * (float)n2 / 1000.0f;
        int n3 = (int)Math.ceil((double)(this.d - f2));
        boolean bl = true;
        if (n3 <= 0) {
            a a2 = this.b;
            if (a2 != null && !this.g) {
                a2.b();
                this.g = bl;
            }
            n3 = 0;
        }
        if (!(f2 >= (float)this.e)) {
            bl = false;
        }
        a a3 = this.b;
        if (a3 != null) {
            a3.a(n3, n2, bl);
        }
    }

    public void a(a a2) {
        this.b = a2;
    }

    public ValueAnimator b() {
        return this.f;
    }

    public void b(int n2) {
        this.e = n2;
    }

    public int c() {
        return this.e;
    }

}

