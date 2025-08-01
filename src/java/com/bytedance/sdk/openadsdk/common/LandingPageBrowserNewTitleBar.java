/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class LandingPageBrowserNewTitleBar
extends RelativeLayout {
    public LandingPageBrowserNewTitleBar(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        int n2;
        this.setId(i.ac);
        this.setBackgroundColor(-1);
        Context context = this.getContext();
        this.setLayoutParams(new ViewGroup.LayoutParams(-1, ad.b(context, 44.0f)));
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(i.ad);
        pAGImageView.setClickable(true);
        pAGImageView.setFocusable(true);
        pAGImageView.setPadding(ad.b(context, 12.0f), ad.b(context, 14.0f), ad.b(context, 12.0f), ad.b(context, 14.0f));
        pAGImageView.setImageResource(s.d(context, "tt_ad_xmark"));
        this.addView((View)pAGImageView, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(ad.b(context, 40.0f), ad.b(context, 44.0f)));
        PAGImageView pAGImageView2 = new PAGImageView(context);
        pAGImageView2.setId(i.af);
        pAGImageView2.setPadding(ad.b(context, 8.0f), ad.b(context, 10.0f), ad.b(context, 8.0f), ad.b(context, 10.0f));
        pAGImageView2.setImageResource(s.d(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ad.b(context, 40.0f), ad.b(context, 44.0f));
        layoutParams.addRule(11);
        this.addView((View)pAGImageView2, (ViewGroup.LayoutParams)layoutParams);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setId(i.ae);
        pAGTextView.setSingleLine(true);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(Color.parseColor((String)"#222222"));
        pAGTextView.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ad.b(context, 191.0f), ad.b(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i.af);
        layoutParams2.addRule(1, i.ad);
        layoutParams2.leftMargin = n2 = ad.b(context, 10.0f);
        layoutParams2.rightMargin = n2;
        this.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams2);
        PAGProgressBar pAGProgressBar = new PAGProgressBar(context, null, 16973855);
        pAGProgressBar.setId(i.ag);
        pAGProgressBar.setProgress(1);
        pAGProgressBar.setProgressDrawable(s.c(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, ad.b(context, 2.0f));
        layoutParams3.addRule(12);
        this.addView((View)pAGProgressBar, (ViewGroup.LayoutParams)layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor((String)"#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, ad.b(context, 0.5f));
        layoutParams4.addRule(12);
        this.addView(view, (ViewGroup.LayoutParams)layoutParams4);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

