/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
 */
package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class TTInteractionStyle003002HLayout
extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle003002HLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle003002HLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle003002HLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        int n2 = ad.b(context, 10.0f);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        layoutParams.gravity = 17;
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setPadding(n2, n2, n2, n2);
        this.addView((View)pAGLinearLayout);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGLinearLayout.addView((View)pAGFrameLayout);
        this.a = this.e(context);
        this.a.setId(i.aA);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGFrameLayout.addView((View)this.a);
        this.b = this.f(context);
        this.b.setId(i.az);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGFrameLayout.addView((View)this.b);
        TTBackUpAdImageView tTBackUpAdImageView = this.h(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 80;
        layoutParams5.leftMargin = n2;
        layoutParams5.topMargin = n2;
        layoutParams5.bottomMargin = n2;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        pAGFrameLayout.addView((View)tTBackUpAdImageView);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams6.weight = 1.0f;
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGLinearLayout.addView((View)pAGRelativeLayout);
        this.c = this.g(context);
        this.c.setId(i.as);
        int n3 = ad.b(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(n3, n3);
        layoutParams7.addRule(15);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGRelativeLayout.addView((View)this.c);
        this.d = this.b(context);
        this.d.setId(i.ax);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(15);
        layoutParams8.leftMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams8.setMarginStart(n2);
        }
        layoutParams8.addRule(1, i.as);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams8.addRule(17, i.as);
        }
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGRelativeLayout.addView((View)this.d);
        this.f = this.d(context);
        this.f.setId(i.at);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(ad.b(context, 100.0f), ad.b(context, 32.0f));
        layoutParams9.addRule(11);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams9.addRule(21);
        }
        layoutParams9.addRule(15);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        pAGRelativeLayout.addView((View)this.f);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

