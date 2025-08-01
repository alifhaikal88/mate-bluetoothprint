/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
 */
package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class TTInteractionStyle003002Layout
extends TTInteractionStyleBaseFrameLayout {
    private PAGImageView g;
    private PAGTextView h;

    public TTInteractionStyle003002Layout(Context context) {
        this(context, null);
    }

    public TTInteractionStyle003002Layout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTInteractionStyle003002Layout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    protected void a(Context context) {
        PAGTextView pAGTextView;
        int n2;
        int n3;
        PAGImageView pAGImageView;
        int n4 = ad.b(context, 6.0f);
        this.setPadding(n4, n4, n4, n4);
        this.a = this.e(context);
        this.a.setId(i.aA);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = n3 = ad.b(context, 26.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.addView((View)this.a);
        this.g = pAGImageView = new PAGImageView(context);
        pAGImageView.setId(i.aB);
        this.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = n3;
        this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.addView((View)this.g);
        TTBackUpAdImageView tTBackUpAdImageView = this.h(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = n2 = ad.b(context, 10.0f);
        layoutParams3.topMargin = n2;
        layoutParams3.bottomMargin = n2;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.addView((View)tTBackUpAdImageView);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(0);
        pAGLinearLayout.setGravity(17);
        this.addView((View)pAGLinearLayout);
        this.h = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(i.aC);
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setMaxLines(1);
        this.h.setTextColor(-1);
        this.h.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.h.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        pAGLinearLayout.addView((View)this.h);
    }

    public PAGTextView getTtBuDescTV() {
        return this.h;
    }

    public PAGImageView getTtBuImg() {
        return this.g;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

