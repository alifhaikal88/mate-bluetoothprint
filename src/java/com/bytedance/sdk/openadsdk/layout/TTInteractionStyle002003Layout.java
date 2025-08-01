/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
 *  com.bytedance.sdk.openadsdk.utils.i
 */
package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class TTInteractionStyle002003Layout
extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003Layout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle002003Layout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle002003Layout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        int n2;
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGLinearLayout.setOrientation(1);
        this.addView((View)pAGLinearLayout);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 337.0f;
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
        layoutParams4.leftMargin = n2 = ad.b(context, 10.0f);
        layoutParams4.topMargin = n2;
        layoutParams4.bottomMargin = n2;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGFrameLayout.addView((View)tTBackUpAdImageView);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.weight = 263.0f;
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setGravity(81);
        int n3 = ad.b(context, 16.0f);
        pAGLinearLayout2.setPadding(n3, n3, n3, n3);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        this.c = this.g(context);
        this.c.setId(i.as);
        int n4 = ad.b(context, 45.0f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(n4, n4);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGLinearLayout2.addView((View)this.c);
        this.d = this.b(context);
        this.d.setId(i.ax);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.topMargin = ad.b(context, 4.0f);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGLinearLayout2.addView((View)this.d);
        this.e = this.c(context);
        this.e.setId(i.ay);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.topMargin = n2;
        layoutParams8.bottomMargin = ad.b(context, 25.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGLinearLayout2.addView((View)this.e);
        this.f = this.d(context);
        this.f.setId(i.at);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, ad.b(context, 32.0f));
        layoutParams9.topMargin = n3;
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        pAGLinearLayout2.addView((View)this.f);
    }

    protected PAGTextView b(Context context) {
        PAGTextView pAGTextView = super.b(context);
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

