/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGLoadingBaseLayout
extends PAGRelativeLayout {
    TTRoundRectImageView a;
    PAGTextView b;
    PAGProgressBar c;
    PAGTextView d;
    PAGTextView e;
    PAGLinearLayout f;
    TwoSemicirclesView g;
    TwoSemicirclesView h;

    public PAGLoadingBaseLayout(Context context) {
        super(context);
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.setBackgroundColor(Color.parseColor((String)"#161823"));
    }

    public void a(Context context) {
        this.e = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ad.b(context, 32.0f), ad.b(context, 14.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(ad.b(context, 20.0f));
        }
        layoutParams.leftMargin = ad.b(context, 20.0f);
        layoutParams.bottomMargin = ad.b(context, 20.0f);
        layoutParams.addRule(12);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.e.setBackground(s.c(context, "tt_ad_logo_new"));
    }

    public TwoSemicirclesView getInnerCircle() {
        return this.g;
    }

    public PAGTextView getLoadingAppName() {
        return this.b;
    }

    public TTRoundRectImageView getLoadingIcon() {
        return this.a;
    }

    public PAGTextView getLoadingLogo() {
        return this.e;
    }

    public PAGProgressBar getLoadingProgressBar() {
        return this.c;
    }

    public PAGTextView getLoadingProgressNumber() {
        return this.d;
    }

    public TwoSemicirclesView getOuterCircle() {
        return this.h;
    }

    public PAGLinearLayout getWaveContainer() {
        return this.f;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

