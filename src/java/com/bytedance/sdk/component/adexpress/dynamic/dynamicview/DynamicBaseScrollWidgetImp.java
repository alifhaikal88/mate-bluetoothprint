/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.LinearInterpolator
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e;

public class DynamicBaseScrollWidgetImp
extends DynamicBaseWidgetImp
implements e {
    ObjectAnimator a;
    ObjectAnimator b;
    private int t = 0;
    private Runnable u = new Runnable(){

        public void run() {
            DynamicBaseScrollWidgetImp.this.a();
        }
    };

    public DynamicBaseScrollWidgetImp(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
    }

    private void a() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int n2;
        final View view = this.getChildAt(this.t);
        final View view2 = this.getChildAt((1 + this.t) % this.getChildCount());
        float[] arrf = new float[]{0.0f, -(this.h + this.getChildAt(this.t).getHeight()) / 2};
        this.a = objectAnimator2 = ObjectAnimator.ofFloat((Object)view, (String)"translationY", (float[])arrf);
        objectAnimator2.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.a.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        float[] arrf2 = new float[]{(this.h + view2.getHeight()) / 2, 0.0f};
        this.b = objectAnimator = ObjectAnimator.ofFloat((Object)view2, (String)"translationY", (float[])arrf2);
        objectAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.b.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                view2.setVisibility(0);
            }
        });
        this.a.setDuration(500L);
        this.b.setDuration(500L);
        this.a.start();
        this.b.start();
        this.t = n2 = 1 + this.t;
        this.t = n2 % this.getChildCount();
        this.postDelayed(this.u, 2000L);
    }

    @Override
    public void b() {
        ObjectAnimator objectAnimator;
        this.removeCallbacks(this.u);
        ObjectAnimator objectAnimator2 = this.a;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.a.cancel();
        }
        if ((objectAnimator = this.b) != null) {
            objectAnimator.removeAllUpdateListeners();
            this.b.cancel();
        }
        super.b();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i2 = 0; i2 < this.getChildCount(); ++i2) {
            View view = this.getChildAt(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)view.getLayoutParams();
            layoutParams.topMargin = (this.h - layoutParams.height) / 2;
            view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            if (i2 == 0) continue;
            view.setVisibility(8);
        }
        this.postDelayed(this.u, 2500L);
    }

}

