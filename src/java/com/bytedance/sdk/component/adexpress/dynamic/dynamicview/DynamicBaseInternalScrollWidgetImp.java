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
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e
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

public class DynamicBaseInternalScrollWidgetImp
extends DynamicBaseWidgetImp
implements e {
    ObjectAnimator a;
    ObjectAnimator b;
    private int t = 0;
    private boolean u = false;
    private Runnable v = new Runnable(){

        public void run() {
            DynamicBaseInternalScrollWidgetImp.this.a();
        }
    };

    public DynamicBaseInternalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
    }

    private void a() {
        View view;
        final View view2 = this.getChildAt(this.t);
        int n2 = this.t;
        if (n2 == 0) {
            this.u = false;
        }
        if (n2 + 1 < this.getChildCount() && ((ViewGroup)this.getChildAt(1 + this.t)).getChildCount() > 0) {
            view = this.getChildAt(1 + this.t);
            float[] arrf = new float[]{0.0f, -(this.g + this.getChildAt(this.t).getWidth()) / 2};
            this.a = ObjectAnimator.ofFloat((Object)view2, (String)"translationX", (float[])arrf);
        } else {
            this.u = true;
            view = this.getChildAt(this.t - 1);
            float[] arrf = new float[]{0.0f, (this.g + this.getChildAt(this.t).getWidth()) / 2};
            this.a = ObjectAnimator.ofFloat((Object)view2, (String)"translationX", (float[])arrf);
        }
        this.a.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.a.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                view2.setVisibility(8);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.u) {
            float[] arrf = new float[]{-(this.g + view.getWidth()) / 2, 0.0f};
            this.b = ObjectAnimator.ofFloat((Object)view, (String)"translationX", (float[])arrf);
        } else {
            float[] arrf = new float[]{(this.g + view.getWidth()) / 2, 0.0f};
            this.b = ObjectAnimator.ofFloat((Object)view, (String)"translationX", (float[])arrf);
        }
        this.b.setInterpolator((TimeInterpolator)new LinearInterpolator());
        this.b.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                view.setVisibility(0);
            }
        });
        this.a.setDuration(500L);
        this.b.setDuration(500L);
        this.a.start();
        this.b.start();
        this.t = this.u ? --this.t : 1 + this.t;
        this.postDelayed(this.v, 2000L);
    }

    public void b() {
        ObjectAnimator objectAnimator;
        this.removeCallbacks(this.v);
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
        this.postDelayed(this.v, 2500L);
    }

}

