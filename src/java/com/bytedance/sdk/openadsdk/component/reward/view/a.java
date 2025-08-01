/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class a {
    public static void a(FrameLayout frameLayout) {
        int n2;
        Context context = frameLayout.getContext();
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(i.w);
        pAGRelativeLayout.setBackgroundColor(Color.parseColor((String)"#F8F8F8"));
        frameLayout.addView((View)pAGRelativeLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        LandingPageLoadingLayout landingPageLoadingLayout = new LandingPageLoadingLayout(context);
        landingPageLoadingLayout.setId(i.x);
        pAGRelativeLayout.addView((View)landingPageLoadingLayout, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(i.y);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        pAGLinearLayout.setGravity(1);
        pAGLinearLayout.setId(i.G);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        pAGRelativeLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setId(i.z);
        pAGLinearLayout.addView((View)tTRoundRectImageView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(ad.b(context, 80.0f), ad.b(context, 80.0f)));
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setId(i.A);
        pAGTextView.setTextColor(Color.parseColor((String)"#161823"));
        pAGTextView.setTextSize(2, 24.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = ad.b(context, 12.0f);
        pAGLinearLayout.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams2);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(i.B);
        pAGTextView2.setGravity(17);
        pAGTextView2.setTextColor(Color.parseColor((String)"#80161823"));
        pAGTextView2.setTextSize(2, 16.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            pAGTextView2.setTextAlignment(4);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = n2 = ad.b(context, 60.0f);
        layoutParams3.rightMargin = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginStart(layoutParams3.leftMargin);
            layoutParams3.setMarginEnd(layoutParams3.rightMargin);
        }
        layoutParams3.topMargin = ad.b(context, 8.0f);
        pAGLinearLayout.addView((View)pAGTextView2, (ViewGroup.LayoutParams)layoutParams3);
        PAGTextView pAGTextView3 = new PAGTextView(context);
        pAGTextView3.setId(i.C);
        pAGTextView3.setGravity(17);
        pAGTextView3.setTextColor(-1);
        pAGTextView3.setText(s.b(context, "tt_video_mobile_go_detail"));
        pAGTextView3.setBackgroundResource(s.d(context, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(ad.b(context, 255.0f), ad.b(context, 44.0f));
        layoutParams4.topMargin = ad.b(context, 32.0f);
        pAGLinearLayout.addView((View)pAGTextView3, (ViewGroup.LayoutParams)layoutParams4);
        PAGTextView pAGTextView4 = new PAGTextView(context);
        pAGTextView4.setId(i.D);
        pAGTextView4.setBackgroundResource(s.d(context, "tt_ad_logo_new"));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(ad.b(context, 32.0f), ad.b(context, 14.0f));
        layoutParams5.addRule(12);
        layoutParams5.leftMargin = ad.b(context, 16.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(layoutParams5.leftMargin);
        }
        layoutParams5.bottomMargin = ad.b(context, 20.0f);
        pAGRelativeLayout.addView((View)pAGTextView4, (ViewGroup.LayoutParams)layoutParams5);
    }

    public static void b(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(i.l);
        rFDownloadBarLayout.setVisibility(8);
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setBackgroundColor(s.h(context, "tt_download_bar_background_new"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 90.0f));
        layoutParams.gravity = 80;
        frameLayout.addView((View)rFDownloadBarLayout, (ViewGroup.LayoutParams)layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(i.m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(i.n);
        frameLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(i.o);
        frameLayout.addView((View)sSWebView2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView((View)new RFEndCardBackUpLayout(context), (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }
}

