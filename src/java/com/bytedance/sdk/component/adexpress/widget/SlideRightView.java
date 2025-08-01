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
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.TextView
 *  java.lang.CharSequence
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
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.a.b.b;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.utils.s;

public class SlideRightView
extends FrameLayout {
    private Context a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private TextView e;
    private AnimatorSet f = new AnimatorSet();
    private AnimatorSet g = new AnimatorSet();
    private AnimatorSet h = new AnimatorSet();
    private AnimatorSet i = new AnimatorSet();

    public SlideRightView(Context context) {
        super(context);
        this.a = context;
        this.b();
    }

    private void b() {
        ImageView imageView;
        TextView textView;
        ImageView imageView2;
        ImageView imageView3;
        this.d = imageView2 = new ImageView(this.a);
        imageView2.setBackgroundResource(s.d(this.a, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        this.addView((View)this.d, (ViewGroup.LayoutParams)layoutParams);
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.c = imageView = new ImageView(this.a);
        imageView.setImageResource(s.d(this.a, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.a, 50.0f), (int)e.a(this.a, 50.0f));
        layoutParams2.gravity = 48;
        this.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams2);
        this.b = imageView3 = new ImageView(this.a);
        imageView3.setImageResource(s.d(this.a, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int)e.a(this.a, 80.0f), (int)e.a(this.a, 80.0f));
        layoutParams3.gravity = 48;
        this.addView((View)this.b, (ViewGroup.LayoutParams)layoutParams3);
        this.e = textView = new TextView(this.a);
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        this.addView((View)this.e, (ViewGroup.LayoutParams)layoutParams4);
        this.post(new Runnable(){

            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)SlideRightView.this.b.getLayoutParams();
                layoutParams.topMargin = (int)((float)SlideRightView.this.c.getMeasuredHeight() / 2.0f - e.a(SlideRightView.this.getContext(), 7.0f));
                layoutParams.leftMargin = -SlideRightView.this.c.getMeasuredWidth();
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.setMarginStart(layoutParams.leftMargin);
                    layoutParams.setMarginEnd(layoutParams.rightMargin);
                }
                SlideRightView.this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams)SlideRightView.this.d.getLayoutParams();
                layoutParams2.topMargin = (int)((float)SlideRightView.this.c.getMeasuredHeight() / 2.0f - e.a(SlideRightView.this.getContext(), 5.0f));
                layoutParams2.leftMargin = (int)((float)SlideRightView.this.c.getMeasuredWidth() / 2.0f);
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.setMarginStart(layoutParams.leftMargin);
                    layoutParams.setMarginEnd(layoutParams.rightMargin);
                }
                SlideRightView.this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
            }
        });
    }

    private void c() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.b, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleX", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator3 = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleY", (float[])new float[]{0.0f, 1.0f});
        ObjectAnimator objectAnimator4 = ObjectAnimator.ofFloat((Object)this.d, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
        this.h.setDuration(300L);
        this.h.playTogether(new Animator[]{objectAnimator, objectAnimator2, objectAnimator3, objectAnimator4});
        ImageView imageView = this.b;
        float[] arrf = new float[]{0.0f, e.a(this.getContext(), 80.0f)};
        ObjectAnimator objectAnimator5 = ObjectAnimator.ofFloat((Object)imageView, (String)"translationX", (float[])arrf);
        objectAnimator5.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        int[] arrn = new int[]{0, (int)e.a(this.getContext(), 80.0f)};
        ValueAnimator valueAnimator = ValueAnimator.ofInt((int[])arrn);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer n2 = (Integer)valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)SlideRightView.this.d.getLayoutParams();
                layoutParams.width = n2;
                SlideRightView.this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
        });
        valueAnimator.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        ImageView imageView2 = this.c;
        float[] arrf2 = new float[]{0.0f, e.a(this.getContext(), 80.0f)};
        ObjectAnimator objectAnimator6 = ObjectAnimator.ofFloat((Object)imageView2, (String)"translationX", (float[])arrf2);
        objectAnimator6.setInterpolator((TimeInterpolator)b.a(0.2f, 0.0f, 0.3f, 1.0f));
        this.i.setDuration(1500L);
        this.i.playTogether(new Animator[]{objectAnimator5, valueAnimator, objectAnimator6});
        ObjectAnimator objectAnimator7 = ObjectAnimator.ofFloat((Object)this.b, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        ObjectAnimator objectAnimator8 = ObjectAnimator.ofFloat((Object)this.d, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        ObjectAnimator objectAnimator9 = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{1.0f, 0.0f});
        this.g.setDuration(50L);
        this.g.playTogether(new Animator[]{objectAnimator7, objectAnimator8, objectAnimator9});
        AnimatorSet animatorSet = this.f;
        Animator[] arranimator = new Animator[]{this.h, this.i, this.g};
        animatorSet.playSequentially(arranimator);
    }

    public void a() {
        this.c();
        this.f.start();
        this.f.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

            public void onAnimationEnd(Animator animator2) {
                super.onAnimationEnd(animator2);
                SlideRightView.this.postDelayed(new Runnable(){

                    public void run() {
                        SlideRightView.this.f.start();
                    }
                }, 200L);
            }

        });
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
    }

    public void setGuideText(String string2) {
        this.e.setText((CharSequence)string2);
    }

}

