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
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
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

public class TTInteractionStyle002003HLayout
extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003HLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle002003HLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle002003HLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        int n2;
        int n3;
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGLinearLayout.setOrientation(1);
        this.addView((View)pAGLinearLayout);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGLinearLayout.addView((View)pAGFrameLayout);
        this.a = this.e(context);
        this.a.setId(i.aA);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGFrameLayout.addView((View)this.a);
        this.b = this.f(context);
        this.b.setId(i.az);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGFrameLayout.addView((View)this.b);
        TTBackUpAdImageView tTBackUpAdImageView = this.h(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        layoutParams4.leftMargin = n3 = ad.b(context, 10.0f);
        layoutParams4.topMargin = n3;
        layoutParams4.bottomMargin = n3;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGFrameLayout.addView((View)tTBackUpAdImageView);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.weight = 1.0f;
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setGravity(81);
        int n4 = ad.b(context, 16.0f);
        pAGLinearLayout2.setPadding(n4, n4, n4, n4);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(i.av);
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, ad.b(context, 40.0f)));
        pAGRelativeLayout.setGravity(17);
        pAGLinearLayout2.addView((View)pAGRelativeLayout);
        this.c = this.g(context);
        this.c.setId(i.as);
        int n5 = ad.b(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(n5, n5);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.addRule(20);
        }
        layoutParams6.addRule(9);
        layoutParams6.addRule(15);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGRelativeLayout.addView((View)this.c);
        this.d = this.b(context);
        this.d.setId(i.ax);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, n3 * 2);
        layoutParams7.leftMargin = n2 = ad.b(context, 6.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.setMarginStart(n2);
        }
        layoutParams7.addRule(1, this.c.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.addRule(17, this.c.getId());
        }
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGRelativeLayout.addView((View)this.d);
        this.e = this.c(context);
        this.e.setId(i.ay);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, ad.b(context, 20.0f));
        layoutParams8.addRule(3, this.d.getId());
        layoutParams8.addRule(8, this.c.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams8.addRule(17, this.c.getId());
        }
        layoutParams8.addRule(1, this.c.getId());
        layoutParams8.leftMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams8.setMarginStart(n2);
        }
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGRelativeLayout.addView((View)this.e);
        this.f = this.d(context);
        this.f.setId(i.at);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, ad.b(context, 22.0f));
        layoutParams9.topMargin = n4;
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        pAGLinearLayout2.addView((View)this.f);
    }

    protected PAGTextView b(Context context) {
        PAGTextView pAGTextView = super.b(context);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 13.0f);
        pAGTextView.setText((CharSequence)"Pangle");
        return pAGTextView;
    }

    protected PAGTextView c(Context context) {
        PAGTextView pAGTextView = super.c(context);
        pAGTextView.setTextColor(-1);
        return pAGTextView;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

