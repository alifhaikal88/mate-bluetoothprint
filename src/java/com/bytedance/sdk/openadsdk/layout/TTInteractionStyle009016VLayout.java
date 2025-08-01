/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class TTInteractionStyle009016VLayout
extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle009016VLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle009016VLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle009016VLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        int n2 = ad.b(context, 10.0f);
        int n3 = ad.b(context, 5.0f);
        int n4 = ad.b(context, 16.0f);
        int n5 = ad.b(context, 15.0f);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.addView((View)pAGRelativeLayout);
        this.a = this.e(context);
        this.a.setId(i.aA);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGRelativeLayout.addView((View)this.a);
        this.b = this.f(context);
        this.b.setId(i.az);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGRelativeLayout.addView((View)this.b);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(i.ar);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, ad.b(context, 60.0f));
        layoutParams4.addRule(12);
        pAGRelativeLayout2.setBackgroundColor(Color.parseColor((String)"#26000000"));
        pAGRelativeLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGRelativeLayout.addView((View)pAGRelativeLayout2);
        this.c = this.g(context);
        this.c.setId(i.as);
        int n6 = ad.b(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(n6, n6);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.addRule(20);
        }
        layoutParams5.addRule(9);
        layoutParams5.addRule(15);
        layoutParams5.leftMargin = n5;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(n5);
        }
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        pAGRelativeLayout2.addView((View)this.c);
        this.d = this.b(context);
        this.d.setId(i.ax);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = n3;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.setMarginStart(n3);
        }
        layoutParams6.addRule(1, i.as);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.addRule(17, i.as);
        }
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGRelativeLayout2.addView((View)this.d);
        this.f = this.d(context);
        this.f.setId(i.at);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(ad.b(context, 70.0f), ad.b(context, 36.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.addRule(21);
        }
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = n5;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.setMarginEnd(n5);
        }
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGRelativeLayout2.addView((View)this.f);
        TTBackUpAdImageView tTBackUpAdImageView = this.h(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i.ar);
        layoutParams8.leftMargin = n4;
        layoutParams8.bottomMargin = n2;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGRelativeLayout.addView((View)tTBackUpAdImageView);
    }

    protected PAGTextView b(Context context) {
        PAGTextView pAGTextView = super.b(context);
        pAGTextView.setGravity(16);
        pAGTextView.setMaxWidth(ad.b(context, 150.0f));
        pAGTextView.setTextColor(Color.parseColor((String)"#B7B7B7"));
        pAGTextView.setTextSize(2, 15.0f);
        pAGTextView.setText((CharSequence)"APP NAME");
        return pAGTextView;
    }

    protected PAGTextView d(Context context) {
        PAGTextView pAGTextView = super.d(context);
        pAGTextView.setBackgroundResource(s.d(context, "tt_download_corner_bg"));
        pAGTextView.setTextSize(2, 14.0f);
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

