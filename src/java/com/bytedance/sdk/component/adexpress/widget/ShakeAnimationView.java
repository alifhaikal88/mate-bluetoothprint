/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.view.View
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.Interpolator
 *  android.view.animation.RotateAnimation
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.layout.a
 *  com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView$1$1$1
 *  com.bytedance.sdk.component.utils.t
 *  com.bytedance.sdk.component.utils.t$a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.utils.t;

public class ShakeAnimationView
extends LinearLayout {
    private TextView a;
    private ImageView b;
    private t c;
    private TextView d;
    private a e;
    private LinearLayout f;
    private int g;
    private int h;
    private int i;

    public ShakeAnimationView(Context context, View view, int n2, int n3, int n4) {
        super(context);
        this.g = n2;
        this.h = n3;
        this.i = n4;
        this.a(context, view);
    }

    public void a() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)((Object)this), (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        objectAnimator.setDuration(300L);
        objectAnimator.start();
        this.postDelayed(new Runnable(){

            public void run() {
                if (ShakeAnimationView.this.b != null) {
                    final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                    rotateAnimation.setInterpolator((Interpolator)new b());
                    rotateAnimation.setDuration(1000L);
                    rotateAnimation.setAnimationListener(new Animation.AnimationListener(){

                        public void onAnimationEnd(Animation animation) {
                            ShakeAnimationView.this.postDelayed((Runnable)new 1(this), 250L);
                        }

                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    ShakeAnimationView.this.b.startAnimation((Animation)rotateAnimation);
                }
            }

        }, 500L);
    }

    protected void a(Context context, View view) {
        this.addView(view);
        if (view instanceof com.bytedance.sdk.component.adexpress.layout.a) {
            com.bytedance.sdk.component.adexpress.layout.a a2 = (com.bytedance.sdk.component.adexpress.layout.a)view;
            this.f = a2.getHandContainer();
            this.b = a2.getRockImg();
            this.a = a2.getRockTopText();
            this.d = a2.getRockText();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor((String)"#57000000"));
        this.f.setBackground((Drawable)gradientDrawable);
    }

    public LinearLayout getShakeLayout() {
        return this.f;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isShown()) {
            if (this.c == null) {
                this.c = new t(this.getContext().getApplicationContext());
            }
            this.c.a(new t.a(){});
            this.c.a((float)this.g);
            this.c.c((float)this.h);
            this.c.a(this.i);
            this.c.a();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t t2 = this.c;
        if (t2 != null) {
            t2.b();
        }
    }

    public void onWindowFocusChanged(boolean bl) {
        t t2 = this.c;
        if (t2 != null) {
            if (bl) {
                t2.a();
                return;
            }
            t2.b();
        }
    }

    public void setOnShakeViewListener(a a2) {
        this.e = a2;
    }

    public void setShakeText(String string2) {
        this.d.setText((CharSequence)string2);
    }

    public static interface a {
    }

    private static class b
    implements Interpolator {
        private b() {
        }

        public float getInterpolation(float f2) {
            if (f2 <= 0.25f) {
                return 0.5f + f2 * -2.0f;
            }
            if (f2 <= 0.5f) {
                return f2 * 4.0f - 1.0f;
            }
            if (f2 <= 0.75f) {
                return 3.0f + f2 * -4.0f;
            }
            return f2 * 2.0f - 1.5f;
        }
    }

}

