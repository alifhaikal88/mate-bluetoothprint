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
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGImageView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.utils.ad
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
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGAppOpenTwoLayout
extends PAGAppOpenBaseLayout {
    public PAGAppOpenTwoLayout(Context context) {
        super(context);
        this.setId(520093753);
        this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.setBackgroundColor(Color.parseColor((String)"#000000"));
        int n2 = ad.b((Context)context, (float)8.0f);
        int n3 = ad.b((Context)context, (float)9.0f);
        int n4 = ad.b((Context)context, (float)10.0f);
        int n5 = ad.b((Context)context, (float)20.0f);
        int n6 = ad.b((Context)context, (float)40.0f);
        this.a = new PAGImageView(context);
        this.a.setId(520093754);
        this.a.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.b = new PAGFrameLayout(context);
        this.b.setId(520093755);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.c = new PAGImageView(context);
        this.c.setId(520093756);
        this.c.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.d = new PAGTextView(context);
        this.d.setId(520093757);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)31.0f), ad.b((Context)context, (float)14.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginStart(n4);
        }
        layoutParams2.leftMargin = n4;
        layoutParams2.bottomMargin = n4;
        layoutParams2.addRule(12);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.d.setBackground(s.c((Context)context, (String)"tt_ad_logo_new"));
        this.d.setGravity(17);
        this.m = new DSPAdChoice(context);
        this.m.setPadding(n3, 0, n3, 0);
        this.m.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)32.0f), ad.b((Context)context, (float)14.0f));
        layoutParams3.addRule(12);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(0, 0, n4, n4);
        this.m.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.e = new ButtonFlash(context);
        this.e.setId(520093717);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)236.0f), ad.b((Context)context, (float)48.0f));
        layoutParams4.addRule(2, 520093758);
        layoutParams4.addRule(14);
        layoutParams4.bottomMargin = ad.b((Context)context, (float)24.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.e.setBackground(s.c((Context)context, (String)"tt_button_back"));
        this.e.setEllipsize(TextUtils.TruncateAt.END);
        this.e.setGravity(17);
        this.e.setLines(1);
        this.e.setText(s.b((Context)context, (String)"tt_video_download_apk"));
        this.e.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.e.setTextSize(1, 18.0f);
        this.e.setTag((Object)"open_ad_click_button_tag");
        this.f = new PAGLinearLayout(context);
        this.f.setId(520093758);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, ad.b((Context)context, (float)60.0f));
        layoutParams5.addRule(12);
        layoutParams5.addRule(14);
        layoutParams5.leftMargin = n5;
        layoutParams5.rightMargin = n5;
        layoutParams5.bottomMargin = ad.b((Context)context, (float)34.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(n5);
            layoutParams5.setMarginEnd(n5);
        }
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.f.setBackground(s.c((Context)context, (String)"tt_user_info"));
        this.f.setClickable(false);
        this.f.setGravity(17);
        this.f.setOrientation(0);
        this.f.setPadding(n5, 0, n5, 0);
        this.g = new TTRoundRectImageView(context);
        this.g.setId(520093759);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(n6, n6);
        layoutParams6.rightMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.setMarginEnd(n2);
        }
        this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.h = new PAGTextView(context);
        this.h.setId(520093761);
        this.h.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setMaxLines(2);
        this.h.setTextColor(Color.parseColor((String)"#161823"));
        this.h.setTextSize(1, 22.0f);
        this.f.addView((View)this.g);
        this.f.addView((View)this.h);
        this.addView((View)this.a);
        this.addView((View)this.b);
        this.addView((View)this.c);
        this.addView((View)this.d);
        this.addView((View)this.m);
        this.addView((View)this.e);
        this.addView((View)this.f);
        this.addView((View)this.i);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

