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
 *  android.view.animation.AccelerateDecelerateInterpolator
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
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
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.widget.SplashDiffuseView;
import com.bytedance.sdk.component.utils.s;

public class PressButtonInteractView
extends FrameLayout {
    private Context a;
    private ImageView b;
    private SplashDiffuseView c;
    private AnimatorSet d;
    private boolean e = true;

    public PressButtonInteractView(Context context) {
        super(context);
        this.a = context;
        this.d = new AnimatorSet();
        this.c();
        this.d();
        this.post(new Runnable(){

            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)PressButtonInteractView.this.b.getLayoutParams();
                layoutParams.topMargin = (int)((float)PressButtonInteractView.this.c.getMeasuredHeight() / 2.0f - e.a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int)((float)PressButtonInteractView.this.c.getMeasuredWidth() / 2.0f - e.a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int)((float)(-PressButtonInteractView.this.c.getMeasuredHeight()) / 2.0f + e.a(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int)((float)(-PressButtonInteractView.this.c.getMeasuredWidth()) / 2.0f + e.a(PressButtonInteractView.this.getContext(), 5.0f));
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.setMarginStart(layoutParams.leftMargin);
                    layoutParams.setMarginEnd(layoutParams.rightMargin);
                }
                PressButtonInteractView.this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
        });
    }

    private void c() {
        this.c = new SplashDiffuseView(this.a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.a, 40.0f), (int)e.a(this.a, 40.0f));
        layoutParams.gravity = 8388627;
        this.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams);
        this.b = new ImageView(this.a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.a, 62.0f), (int)e.a(this.a, 62.0f));
        layoutParams2.gravity = 16;
        this.b.setImageResource(s.d(this.a, "tt_splash_hand"));
        this.addView((View)this.b, (ViewGroup.LayoutParams)layoutParams2);
    }

    private void d() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleX", (float[])new float[]{1.0f, 0.9f});
        objectAnimator.setDuration(800L);
        objectAnimator.setRepeatMode(2);
        objectAnimator.setRepeatCount(-1);
        objectAnimator.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
        objectAnimator.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
                if (PressButtonInteractView.this.e) {
                    PressButtonInteractView.this.c.a();
                }
                PressButtonInteractView pressButtonInteractView = PressButtonInteractView.this;
                pressButtonInteractView.e = true ^ pressButtonInteractView.e;
            }

            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)PressButtonInteractView.this.b, (String)"alpha", (float[])new float[]{0.0f, 1.0f});
                objectAnimator.setDuration(200L);
                objectAnimator.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
                objectAnimator.start();
                PressButtonInteractView.this.b.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.b, (String)"scaleY", (float[])new float[]{1.0f, 0.9f});
        objectAnimator2.setDuration(800L);
        objectAnimator2.setRepeatMode(2);
        objectAnimator2.setRepeatCount(-1);
        objectAnimator2.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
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

}

