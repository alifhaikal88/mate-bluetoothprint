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
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGPAGLoadingOneLayout
extends PAGLoadingBaseLayout {
    public PAGPAGLoadingOneLayout(Context context) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        this.a = new TTRoundRectImageView(context);
        this.a.setId(520093745);
        int n2 = ad.b(context, 60.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(n2, n2));
        this.b = new PAGTextView(context);
        this.b.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, ad.b(context, 28.0f));
        layoutParams2.topMargin = ad.b(context, 24.0f);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setGravity(17);
        this.b.setMaxWidth(ad.b(context, 150.0f));
        this.b.setSingleLine(true);
        this.b.setTextColor(Color.parseColor((String)"#ffffff"));
        this.b.setTextSize(1, 20.0f);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = ad.b(context, 32.0f);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        View view = new View(context);
        view.setId(520093747);
        view.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(ad.b(context, 206.0f), ad.b(context, 19.0f)));
        view.setBackgroundResource(s.d(context, "tt_ad_loading_rect"));
        this.c = new PAGProgressBar(context, null, 16973855);
        this.c.setId(520093748);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(ad.b(context, 200.0f), ad.b(context, 13.0f));
        layoutParams4.topMargin = ad.b(context, 3.0f);
        layoutParams4.leftMargin = ad.b(context, 3.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.setMarginStart(ad.b(context, 3.0f));
        }
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.c.setMax(100);
        this.c.setProgress(1);
        this.c.setProgressDrawable(s.c(context, "tt_full_reward_loading_progress_style"));
        relativeLayout.addView(view);
        relativeLayout.addView((View)this.c);
        LinearLayout linearLayout2 = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.topMargin = ad.b(context, 13.0f);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(0);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        pAGTextView.setAlpha(0.5f);
        pAGTextView.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView.setTextSize(1, 17.0f);
        pAGTextView.setText((CharSequence)"Loading");
        this.d = new PAGTextView(context);
        this.d.setId(520093749);
        this.d.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        this.d.setAlpha(0.5f);
        this.d.setTextColor(Color.parseColor((String)"#FFFFFF"));
        this.d.setTextSize(1, 17.0f);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        pAGTextView2.setAlpha(0.5f);
        pAGTextView2.setTextColor(Color.parseColor((String)"#FFFFFF"));
        pAGTextView2.setTextSize(1, 17.0f);
        pAGTextView2.setText((CharSequence)"%");
        linearLayout2.addView((View)pAGTextView);
        linearLayout2.addView((View)this.d);
        linearLayout2.addView((View)pAGTextView2);
        linearLayout.addView((View)this.a);
        linearLayout.addView((View)this.b);
        linearLayout.addView((View)relativeLayout);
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

