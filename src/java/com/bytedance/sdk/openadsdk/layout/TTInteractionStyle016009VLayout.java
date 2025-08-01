/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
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
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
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

public class TTInteractionStyle016009VLayout
extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle016009VLayout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle016009VLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle016009VLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        int n2 = ad.b(context, 10.0f);
        int n3 = ad.b(context, 6.0f);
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
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, ad.b(context, 48.0f));
        layoutParams4.addRule(12);
        pAGRelativeLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGRelativeLayout2.setBackgroundColor(Color.parseColor((String)"#26000000"));
        pAGRelativeLayout2.setGravity(16);
        pAGRelativeLayout2.setPadding(n5, 0, 0, 0);
        pAGRelativeLayout.addView((View)pAGRelativeLayout2);
        this.c = this.g(context);
        this.c.setId(i.as);
        int n6 = ad.b(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(n6, n6);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.addRule(20);
        }
        layoutParams5.addRule(9);
        layoutParams5.addRule(15);
        layoutParams5.leftMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(n2);
        }
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        pAGRelativeLayout2.addView((View)this.c);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.addRule(17, i.as);
        }
        layoutParams6.addRule(1, i.as);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGRelativeLayout2.addView((View)pAGLinearLayout);
        this.d = this.b(context);
        this.d.setId(i.ax);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(ad.b(context, 130.0f), ad.b(context, 20.0f));
        layoutParams7.leftMargin = n3;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.setMarginStart(n3);
        }
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGLinearLayout.addView((View)this.d);
        this.e = this.c(context);
        this.e.setId(i.ay);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.leftMargin = n3;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams8.setMarginStart(n3);
        }
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGLinearLayout.addView((View)this.e);
        this.f = this.d(context);
        this.f.setId(i.at);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(ad.b(context, 80.0f), ad.b(context, 30.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams9.addRule(21);
        }
        layoutParams9.addRule(11);
        layoutParams9.addRule(15);
        layoutParams9.rightMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams9.setMarginEnd(n2);
        }
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        pAGRelativeLayout2.addView((View)this.f);
        TTBackUpAdImageView tTBackUpAdImageView = this.h(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(2, i.ar);
        layoutParams10.leftMargin = n4;
        layoutParams10.bottomMargin = n2;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams10);
        pAGRelativeLayout.addView((View)tTBackUpAdImageView);
    }

    protected PAGTextView b(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(16);
        pAGTextView.setMaxWidth(ad.b(context, 153.0f));
        pAGTextView.setSingleLine();
        pAGTextView.setText((CharSequence)"Pangle");
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 14.0f);
        return pAGTextView;
    }

    protected PAGTextView c(Context context) {
        PAGTextView pAGTextView = super.c(context);
        pAGTextView.setGravity(16);
        pAGTextView.setMaxWidth(ad.b(context, 153.0f));
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 13.0f);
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

