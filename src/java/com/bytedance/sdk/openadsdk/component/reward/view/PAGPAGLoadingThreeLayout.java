/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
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
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGPAGLoadingThreeLayout
extends PAGLoadingBaseLayout {
    public PAGPAGLoadingThreeLayout(Context context) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        this.f = new PAGLinearLayout(context);
        this.f.setId(520093750);
        this.f.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 60.0f)));
        this.f.setOrientation(0);
        this.f.setGravity(17);
        int n2 = ad.b(context, 17.0f);
        int n3 = ad.b(context, 35.0f);
        int n4 = ad.b(context, -1.5f);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(n2, n3);
        layoutParams2.rightMargin = n4;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginEnd(n4);
        }
        view.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        view.setBackground(s.c(context, "tt_ad_loading_three_left"));
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(n2, n3);
        layoutParams3.rightMargin = n4;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginEnd(n4);
        }
        view2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        view2.setBackground(s.c(context, "tt_ad_loading_three_mid"));
        View view3 = new View(context);
        view3.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(n2, n3));
        view3.setBackground(s.c(context, "tt_ad_loading_three_mid"));
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(n2, n3);
        layoutParams4.leftMargin = n4;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.setMarginStart(n4);
        }
        view4.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        view4.setBackground(s.c(context, "tt_ad_loading_three_mid"));
        View view5 = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(n2, n3);
        layoutParams5.leftMargin = n4;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(n4);
        }
        view5.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        view5.setBackground(s.c(context, "tt_ad_loading_three_right"));
        this.f.addView(view);
        this.f.addView(view2);
        this.f.addView(view3);
        this.f.addView(view4);
        this.f.addView(view5);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = ad.b(context, 10.0f);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(0);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        pAGTextView.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView.setTextSize(1, 30.0f);
        pAGTextView.setText((CharSequence)"Loading ");
        this.d = new PAGTextView(context);
        this.d.setId(520093749);
        this.d.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        this.d.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.d.setTextSize(1, 30.0f);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        pAGTextView2.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView2.setTextSize(1, 30.0f);
        pAGTextView2.setText((CharSequence)"%");
        linearLayout2.addView((View)pAGTextView);
        linearLayout2.addView((View)this.d);
        linearLayout2.addView((View)pAGTextView2);
        linearLayout.addView((View)this.f);
        linearLayout.addView((View)linearLayout2);
        this.a(context);
        this.addView((View)linearLayout);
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

