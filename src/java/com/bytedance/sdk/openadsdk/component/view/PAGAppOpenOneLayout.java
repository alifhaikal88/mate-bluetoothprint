/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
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
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGAppOpenOneLayout
extends PAGAppOpenBaseLayout {
    public PAGAppOpenOneLayout(Context context) {
        super(context);
        this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.setBackgroundColor(Color.parseColor((String)"#000000"));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        pAGLinearLayout.setOrientation(1);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(520093753);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 84.0f;
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a = new PAGImageView(context);
        this.a.setId(520093754);
        this.a.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.b = new PAGFrameLayout(context);
        this.b.setId(520093755);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.c = new PAGImageView(context);
        this.c.setId(520093756);
        this.c.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.d = new PAGTextView(context);
        this.d.setId(520093757);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(ad.b(context, 31.0f), ad.b(context, 14.0f));
        layoutParams3.addRule(12);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.d.setBackground(s.c(context, "tt_ad_logo_new"));
        this.d.setGravity(17);
        View view = this.a(context);
        pAGRelativeLayout.addView((View)this.a);
        pAGRelativeLayout.addView((View)this.b);
        pAGRelativeLayout.addView((View)this.c);
        pAGRelativeLayout.addView((View)this.d);
        pAGRelativeLayout.addView(view);
        pAGRelativeLayout.addView((View)this.i);
        int n2 = ad.b(context, 2.0f);
        int n3 = ad.b(context, 20.0f);
        int n4 = ad.b(context, 22.0f);
        int n5 = ad.b(context, 40.0f);
        this.f = new PAGLinearLayout(context);
        this.f.setId(520093758);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 16.0f;
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.f.setBackgroundColor(Color.parseColor((String)"#FFFFFF"));
        this.f.setClickable(false);
        this.f.setGravity(17);
        this.f.setOrientation(0);
        this.f.setPadding(n3, 0, n3, 0);
        this.g = new TTRoundRectImageView(context);
        this.g.setId(520093759);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(n5, n5);
        layoutParams5.leftMargin = n2;
        layoutParams5.rightMargin = n4;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(n2);
            layoutParams5.setMarginEnd(n4);
        }
        this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.h = new PAGTextView(context);
        this.h.setId(520093761);
        this.h.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setMaxLines(2);
        this.h.setTextColor(Color.parseColor((String)"#161823"));
        this.h.setTextSize(1, 22.0f);
        this.f.addView((View)this.g);
        this.f.addView((View)this.h);
        pAGLinearLayout.addView((View)pAGRelativeLayout);
        pAGLinearLayout.addView((View)this.f);
        this.addView((View)pAGLinearLayout);
    }

    public View a(Context context) {
        this.e = new ButtonFlash(context);
        this.e.setId(520093717);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ad.b(context, 180.0f), ad.b(context, 43.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.bottomMargin = ad.b(context, 24.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.e.setBackground(s.c(context, "tt_button_back"));
        this.e.setEllipsize(TextUtils.TruncateAt.END);
        this.e.setGravity(17);
        this.e.setLines(1);
        this.e.setText(s.b(context, "tt_video_download_apk"));
        this.e.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.e.setTextSize(1, 16.0f);
        this.e.setTag((Object)"open_ad_click_button_tag");
        return this.e;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

