/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorListenerAdapter
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashSlideUp
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.a.b.b;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashSlideUp;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashSlideUp5;
import com.bytedance.sdk.component.utils.l;

public class SlideUpView
extends RelativeLayout {
    private ImageView a;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private AnimatorSet f = new AnimatorSet();
    private AnimatorSet g = new AnimatorSet();
    private AnimatorSet h = new AnimatorSet();
    private AnimatorSet i = new AnimatorSet();
    private String j;
    private int k = 100;

    public SlideUpView(Context context) {
        super(context);
        this.a(context);
    }

    public SlideUpView(Context context, String string) {
        super(context);
        this.setClipChildren(false);
        this.j = string;
        this.a(context);
    }

    public void a() {
        this.c();
        this.f.start();
        this.f.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideUpView.this.postDelayed(new Runnable(){

                    public void run() {
                        SlideUpView.this.f.start();
                    }
                }, 200L);
            }

        });
    }

    protected void a(Context context) {
        if (context == null) {
            context = d.a();
        }
        if ("5".equals((Object)this.j)) {
            this.addView((View)new TTDynamicSplashSlideUp5(context));
            double d2 = this.k;
            Double.isNaN((double)d2);
            this.k = (int)(d2 * 1.25);
        } else {
            this.addView((View)new TTDynamicSplashSlideUp(context));
        }
        this.a = (ImageView)this.findViewById(a.o);
        this.b = (ImageView)this.findViewById(a.n);
        this.d = (TextView)this.findViewById(a.s);
        this.c = (ImageView)this.findViewById(a.p);
        this.e = (TextView)this.findViewById(a.r);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        try {
            AnimatorSet animatorSet;
            AnimatorSet animatorSet2;
            AnimatorSet animatorSet3;
            AnimatorSet animatorSet4 = this.f;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            if ((animatorSet = this.h) != null) {
                animatorSet.cancel();
            }
            if ((animatorSet2 = this.g) != null) {
                animatorSet2.cancel();
            }
            if ((animatorSet3 = this.i) == null) return;
            animatorSet3.cancel();
            return;
        }
        catch (Exception exception) {
            l.d(exception.getMessage());
        }
    }

    public void c() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.a, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.a, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        ImageView imageView = this.a;
        float[] arrf = new float[]{0.0f, e.a(this.getContext(), -this.k)};
        ObjectAnimator objectAnimator3 = ObjectAnimator.ofFloat((Object)imageView, (String)"translationY", (float[])arrf);
        objectAnimator3.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        int[] arrn = new int[]{0, (int)e.a(this.getContext(), this.k)};
        ValueAnimator valueAnimator = ValueAnimator.ofInt((int[])arrn);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer n2 = (Integer)valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)SlideUpView.this.c.getLayoutParams();
                layoutParams.height = n2;
                SlideUpView.this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
        });
        valueAnimator.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimator4 = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator5 = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        ObjectAnimator objectAnimator6 = ObjectAnimator.ofFloat((Object)this.b, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator7 = ObjectAnimator.ofFloat((Object)this.b, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        ObjectAnimator objectAnimator8 = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleX", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator9 = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleY", (float[])new float[]{0.0f, 1.0f});
        ImageView imageView2 = this.b;
        float[] arrf2 = new float[]{0.0f, e.a(this.getContext(), -this.k)};
        ObjectAnimator objectAnimator10 = ObjectAnimator.ofFloat((Object)imageView2, (String)"translationY", (float[])arrf2);
        objectAnimator10.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        this.g.setDuration(50L);
        this.i.setDuration(1500L);
        this.h.setDuration(50L);
        this.g.playTogether(new Animator[]{objectAnimator2, objectAnimator7, objectAnimator5});
        this.h.playTogether(new Animator[]{objectAnimator, objectAnimator6, objectAnimator8, objectAnimator9, objectAnimator4});
        this.i.playTogether(new Animator[]{objectAnimator3, valueAnimator, objectAnimator10});
        AnimatorSet animatorSet = this.f;
        Animator[] arranimator = new Animator[]{this.h, this.i, this.g};
        animatorSet.playSequentially(arranimator);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b();
    }

    public void setGuideText(String string) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence)string);
        }
    }

    public void setSlideText(String string) {
        if (this.e != null) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                this.e.setText((CharSequence)"");
                return;
            }
            this.e.setText((CharSequence)string);
        }
    }

}

