/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.LinearInterpolator
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.widget.SplashDiffuseView;
import com.bytedance.sdk.component.utils.s;

public class PressInteractView
extends FrameLayout {
    private Context a;
    private ImageView b;
    private SplashDiffuseView c;
    private AnimatorSet d;
    private boolean e = true;
    private TextView f;

    public PressInteractView(Context context) {
        super(context);
        this.a = context;
        this.d = new AnimatorSet();
        this.c();
        this.d();
        this.post(new Runnable(){

            public void run() {
                int n2 = (int)e.a(PressInteractView.this.a, 50.0f);
                int n3 = (int)e.a(PressInteractView.this.a, 50.0f);
                if (PressInteractView.this.c.getMeasuredHeight() > 0) {
                    n2 = PressInteractView.this.c.getMeasuredHeight();
                }
                if (PressInteractView.this.c.getMeasuredWidth() > 0) {
                    n3 = PressInteractView.this.c.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)PressInteractView.this.b.getLayoutParams();
                layoutParams.topMargin = (int)((float)n2 / 2.0f - e.a(PressInteractView.this.getContext(), 5.0f)) + (int)e.a(PressInteractView.this.a, 40.0f);
                layoutParams.leftMargin = (int)((float)n3 / 2.0f - e.a(PressInteractView.this.getContext(), 5.0f)) + (int)e.a(PressInteractView.this.a, 20.0f);
                layoutParams.bottomMargin = (int)((float)(-n2) / 2.0f + e.a(PressInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int)((float)(-n3) / 2.0f + e.a(PressInteractView.this.getContext(), 5.0f));
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.setMarginStart(layoutParams.leftMargin);
                    layoutParams.setMarginEnd(layoutParams.rightMargin);
                }
                PressInteractView.this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
        });
    }

    private void c() {
        TextView textView;
        this.c = new SplashDiffuseView(this.a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.a, 50.0f), (int)e.a(this.a, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int)e.a(this.a, 40.0f);
        layoutParams.leftMargin = (int)e.a(this.a, 20.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams);
        this.b = new ImageView(this.a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.a, 78.0f), (int)e.a(this.a, 78.0f));
        this.b.setImageResource(s.d(this.a, "tt_splash_hand"));
        this.addView((View)this.b, (ViewGroup.LayoutParams)layoutParams2);
        this.f = textView = new TextView(this.a);
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int)e.a(this.a, 10.0f);
        this.addView((View)this.f, (ViewGroup.LayoutParams)layoutParams3);
        this.f.setVisibility(8);
    }

    private void d() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleX", (float[])new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        objectAnimator.setDuration(600L);
        objectAnimator.setRepeatMode(2);
        objectAnimator.setRepeatCount(-1);
        objectAnimator.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
                if (PressInteractView.this.e) {
                    PressInteractView.this.c.a();
                }
                PressInteractView pressInteractView = PressInteractView.this;
                pressInteractView.e = true ^ pressInteractView.e;
            }

            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)PressInteractView.this.b, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
                objectAnimator.setDuration(200L);
                objectAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
                objectAnimator.start();
                PressInteractView.this.b.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleY", (float[])new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        objectAnimator2.setDuration(600L);
        objectAnimator2.setRepeatMode(2);
        objectAnimator2.setRepeatCount(-1);
        this.d.playTogether(new Animator[]{objectAnimator, objectAnimator2});
    }

    public void a() {
        this.d.start();
    }

    public void b() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void setGuideText(String string) {
        this.f.setVisibility(0);
        this.f.setText((CharSequence)string);
    }

    public void setGuideTextColor(int n2) {
        this.f.setTextColor(n2);
    }

}

