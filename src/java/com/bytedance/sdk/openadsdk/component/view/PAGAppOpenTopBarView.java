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
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGAppOpenTopBarView
extends PAGRelativeLayout {
    private final PAGTextView a;
    private final PAGTextView b;

    public PAGAppOpenTopBarView(Context context) {
        PAGTextView pAGTextView;
        PAGTextView pAGTextView2;
        super(context);
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -2));
        int n2 = ad.b((Context)context, (float)12.0f);
        int n3 = ad.b((Context)context, (float)16.0f);
        int n4 = ad.b((Context)context, (float)20.0f);
        int n5 = ad.b((Context)context, (float)24.0f);
        this.a = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(520093713);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, n5);
        layoutParams.topMargin = n4;
        layoutParams.leftMargin = n3;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(n3);
        }
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGTextView.setBackground(s.c((Context)context, (String)"tt_app_open_top_bg"));
        pAGTextView.setGravity(17);
        pAGTextView.setPadding(n2, 0, n2, 0);
        pAGTextView.setText((CharSequence)s.a((Context)context, (String)"tt_reward_feedback"));
        pAGTextView.setTextColor(Color.parseColor((String)"#ffffff"));
        pAGTextView.setTextSize(1, 14.0f);
        this.b = pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(520093714);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, n5);
        layoutParams2.topMargin = n4;
        layoutParams2.rightMargin = n3;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginEnd(n3);
        }
        layoutParams2.addRule(11);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21);
        }
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGTextView2.setBackground(s.c((Context)context, (String)"tt_app_open_top_bg"));
        pAGTextView2.setGravity(17);
        pAGTextView2.setPadding(n2, 0, n2, 0);
        pAGTextView2.setText(s.b((Context)context, (String)"tt_txt_skip"));
        pAGTextView2.setTextColor(Color.parseColor((String)"#ffffff"));
        pAGTextView2.setTextSize(1, 14.0f);
        this.addView((View)pAGTextView);
        this.addView((View)pAGTextView2);
    }

    public PAGTextView getTopDislike() {
        return this.a;
    }

    public PAGTextView getTopSkip() {
        return this.b;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

