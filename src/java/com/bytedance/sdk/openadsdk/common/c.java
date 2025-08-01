/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.AnimatorSet
 *  android.animation.AnimatorSet$Builder
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.graphics.Color
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.common.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class c
extends e {
    ObjectAnimator a;
    private AnimatorSet h;
    private LinearLayout i;

    public c(Context context, String string, String[] arrstring, n n2, p p2) {
        super(context, string, arrstring, n2, p2);
    }

    private View f() {
        int n2;
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f);
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        this.i = new LinearLayout(this.f);
        if (Build.VERSION.SDK_INT >= 17) {
            this.i.setLayoutDirection(0);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ad.b(this.f, 60.0f));
        this.i.setGravity(17);
        this.i.setOrientation(0);
        pAGLinearLayout.addView((View)this.i, (ViewGroup.LayoutParams)layoutParams);
        int n3 = ad.b(this.f, 17.0f);
        int n4 = ad.b(this.f, 35.0f);
        int n5 = ad.b(this.f, 1.5f);
        View view = new View(this.f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(n3, n4);
        layoutParams2.rightMargin = n2 = -n5;
        view.setBackgroundResource(s.d(this.f, "tt_ad_landing_loading_three_left"));
        this.i.addView(view, (ViewGroup.LayoutParams)layoutParams2);
        View view2 = new View(this.f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(n3, n4);
        layoutParams3.rightMargin = n2;
        view2.setBackgroundResource(s.d(this.f, "tt_ad_landing_loading_three_mid"));
        this.i.addView(view2, (ViewGroup.LayoutParams)layoutParams3);
        View view3 = new View(this.f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(n3, n4);
        view3.setBackgroundResource(s.d(this.f, "tt_ad_landing_loading_three_mid"));
        this.i.addView(view3, (ViewGroup.LayoutParams)layoutParams4);
        View view4 = new View(this.f);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(n3, n4);
        layoutParams5.leftMargin = n2;
        view4.setBackgroundResource(s.d(this.f, "tt_ad_landing_loading_three_mid"));
        this.i.addView(view4, (ViewGroup.LayoutParams)layoutParams5);
        View view5 = new View(this.f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(n3, n4);
        layoutParams6.leftMargin = n2;
        view5.setBackgroundResource(s.d(this.f, "tt_ad_landing_loading_three_right"));
        this.i.addView(view5, (ViewGroup.LayoutParams)layoutParams6);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = ad.b(this.f, 10.0f);
        pAGLinearLayout2.setGravity(17);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams7);
        PAGTextView pAGTextView = new PAGTextView(this.f);
        pAGTextView.setId(i.bt);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.gravity = 17;
        pAGTextView.setGravity(17);
        pAGTextView.setPadding(ad.b(this.f, 10.0f), 0, 0, 0);
        pAGTextView.setText((CharSequence)s.a(this.f, "tt_loading_language"));
        pAGTextView.setTextColor(Color.parseColor((String)"#80161823"));
        pAGTextView.setTextSize(14.0f);
        pAGLinearLayout2.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams8);
        if (this.g != null) {
            pAGTextView.setText((CharSequence)this.g.c());
        }
        return pAGLinearLayout;
    }

    @Override
    protected void a() {
        this.e = this.f();
    }

    @Override
    public void a(int n2) {
    }

    @Override
    public void b() {
        this.h = new AnimatorSet();
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            ObjectAnimator objectAnimator;
            this.a = objectAnimator = ObjectAnimator.ofFloat((Object)linearLayout.getChildAt(0), (String)"translationY", (float[])new float[]{-9.0f, 9.0f}).setDuration(300L);
            objectAnimator.setRepeatMode(2);
            this.a.setRepeatCount(-1);
            AnimatorSet.Builder builder = this.h.play((Animator)this.a);
            for (int i2 = 1; i2 < this.i.getChildCount(); ++i2) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                View view = this.i.getChildAt(i2);
                float[] arrf = new float[]{-f2, f2};
                ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)view, (String)"translationY", (float[])arrf).setDuration(300L);
                objectAnimator2.setRepeatMode(2);
                objectAnimator2.setRepeatCount(-1);
                builder = builder.with((Animator)objectAnimator2);
            }
            this.h.start();
        }
    }

    @Override
    public void c() {
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if ((animatorSet = this.h) != null) {
            animatorSet.cancel();
        }
    }

    @Override
    public void d() {
        super.d();
    }
}

