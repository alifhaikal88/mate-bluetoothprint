/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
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
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGPAGLoadingFourLayout
extends PAGLoadingBaseLayout {
    public PAGPAGLoadingFourLayout(Context context) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(0);
        this.d = new PAGTextView(context);
        this.d.setId(520093749);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = ad.b(context, 15.0f);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.d.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.d.setTextSize(1, 30.0f);
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = ad.b(context, 15.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGTextView.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView.setTextSize(1, 30.0f);
        pAGTextView.setText((CharSequence)"%");
        linearLayout2.addView((View)this.d);
        linearLayout2.addView((View)pAGTextView);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.bottomMargin = ad.b(context, 15.0f);
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGTextView2.setAlpha(0.34f);
        pAGTextView2.setText((CharSequence)"loading");
        pAGTextView2.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView2.setTextSize(1, 19.0f);
        linearLayout.addView((View)linearLayout2);
        linearLayout.addView((View)pAGTextView2);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.g = new TwoSemicirclesView(context, null);
        this.g.setId(520093751);
        this.g.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        this.h = new TwoSemicirclesView(context, null);
        this.h.setId(520093752);
        this.h.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        pAGFrameLayout.addView((View)this.g);
        pAGFrameLayout.addView((View)this.h);
        this.a(context);
        this.addView((View)linearLayout);
        this.addView((View)pAGFrameLayout);
        this.addView((View)this.e);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

