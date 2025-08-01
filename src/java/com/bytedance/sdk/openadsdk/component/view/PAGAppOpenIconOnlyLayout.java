/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTopBarView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class PAGAppOpenIconOnlyLayout
extends PAGAppOpenBaseLayout {
    public PAGAppOpenIconOnlyLayout(Context context) {
        super(context);
        this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        int[] arrn = new int[]{Color.parseColor((String)"#324045"), Color.parseColor((String)"#403747"), Color.parseColor((String)"#2F3446")};
        this.setBackground((Drawable)new GradientDrawable(GradientDrawable.Orientation.BL_TR, arrn));
        this.a = new PAGImageView(context);
        this.a.setId(520093754);
        this.a.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f = new PAGLinearLayout(context);
        this.f.setId(520093758);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, ad.b(context, 24.0f));
        layoutParams.leftMargin = ad.b(context, 16.0f);
        layoutParams.topMargin = ad.b(context, 64.0f);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.f.setBackgroundColor(0);
        this.f.setClickable(false);
        this.f.setGravity(15);
        this.f.setOrientation(0);
        this.g = new TTRoundRectImageView(context);
        this.g.setId(520093759);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ad.b(context, 24.0f), ad.b(context, 24.0f));
        this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.h = new PAGTextView(context);
        this.h.setId(520093761);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        layoutParams3.leftMargin = ad.b(context, 4.0f);
        this.h.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setMaxLines(2);
        this.h.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.h.setTextSize(12.0f);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(13);
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.j = new TTRoundRectImageView(context);
        this.j.setId(i.bv);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(ad.b(context, 152.0f), ad.b(context, 152.0f));
        layoutParams5.addRule(14);
        this.j.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.k = new PAGTextView(context);
        this.k.setId(i.bw);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(3, i.bv);
        layoutParams6.topMargin = ad.b(context, 20.0f);
        layoutParams6.leftMargin = ad.b(context, 45.0f);
        layoutParams6.rightMargin = ad.b(context, 45.0f);
        layoutParams6.addRule(14);
        this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.k.setTextSize(24.0f);
        this.k.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.k.setGravity(17);
        this.k.setMaxLines(1);
        this.k.setEllipsize(TextUtils.TruncateAt.END);
        this.l = new PAGTextView(context);
        this.l.setId(i.bx);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(3, i.bw);
        layoutParams7.topMargin = ad.b(context, 12.0f);
        layoutParams7.leftMargin = ad.b(context, 45.0f);
        layoutParams7.rightMargin = ad.b(context, 45.0f);
        layoutParams7.addRule(14);
        this.l.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.l.setTextSize(14.0f);
        this.l.setTextColor(855638015);
        this.l.setGravity(17);
        this.l.setMaxLines(3);
        this.l.setEllipsize(TextUtils.TruncateAt.END);
        this.e = new ButtonFlash(context);
        this.e.setId(520093717);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(ad.b(context, 236.0f), ad.b(context, 48.0f));
        layoutParams8.addRule(3, i.bx);
        layoutParams8.topMargin = ad.b(context, 45.0f);
        layoutParams8.addRule(14);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        this.e.setBackground(s.c(context, "tt_button_blue_back"));
        this.e.setEllipsize(TextUtils.TruncateAt.END);
        this.e.setLines(1);
        this.e.setText((CharSequence)"DOWNLOAD");
        this.e.setGravity(17);
        this.e.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.e.setTextSize(18.0f);
        this.e.setTag((Object)"open_ad_click_button_tag");
        this.d = new PAGTextView(context);
        this.d.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(ad.b(context, 31.0f), ad.b(context, 14.0f));
        layoutParams9.leftMargin = ad.b(context, 10.0f);
        layoutParams9.bottomMargin = ad.b(context, 10.0f);
        layoutParams9.addRule(12);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        this.d.setBackground(s.c(context, "tt_ad_logo_new"));
        this.d.setGravity(17);
        this.addView((View)this.i);
        this.addView((View)this.a);
        this.f.addView((View)this.g);
        this.f.addView((View)this.h);
        this.addView((View)this.f);
        pAGRelativeLayout.addView((View)this.j);
        pAGRelativeLayout.addView((View)this.k);
        pAGRelativeLayout.addView((View)this.l);
        pAGRelativeLayout.addView((View)this.e);
        this.addView((View)pAGRelativeLayout);
        this.addView((View)this.d);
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

