/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class LandingPageBrowserNewBottomBar
extends LinearLayout {
    public LandingPageBrowserNewBottomBar(Context context) {
        super(context);
        this.a();
    }

    private static ImageView a(Context context, float f2, float f3, float f4, float f5) {
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setClickable(true);
        pAGImageView.setFocusable(true);
        pAGImageView.setPadding(ad.b(context, f4), ad.b(context, f5), ad.b(context, f4), ad.b(context, f5));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad.b(context, 40.0f), ad.b(context, 44.0f));
        if (f2 > 0.0f) {
            layoutParams.leftMargin = ad.b(context, f2);
        }
        if (f3 > 0.0f) {
            layoutParams.rightMargin = ad.b(context, f3);
        }
        pAGImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return pAGImageView;
    }

    private void a() {
        Context context = this.getContext();
        this.setId(i.ah);
        this.setLayoutParams(new ViewGroup.LayoutParams(-1, ad.b(context, 44.5f)));
        this.setBackgroundColor(-1);
        this.setClickable(true);
        this.setFocusable(true);
        this.setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor((String)"#1F161823"));
        this.addView(view, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 0.5f)));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(0);
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 44.0f)));
        ImageView imageView = LandingPageBrowserNewBottomBar.a(context, 16.0f, 0.0f, 14.75f, 12.5f);
        imageView.setId(i.ai);
        imageView.setImageResource(s.d(context, "tt_ad_arrow_backward_wrapper"));
        pAGLinearLayout.addView((View)imageView);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView(view2, (ViewGroup.LayoutParams)layoutParams);
        ImageView imageView2 = LandingPageBrowserNewBottomBar.a(context, 8.0f, 0.0f, 14.75f, 12.5f);
        imageView2.setId(i.aj);
        imageView2.setImageResource(s.d(context, "tt_ad_arrow_forward_wrapper"));
        pAGLinearLayout.addView((View)imageView2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        pAGLinearLayout.addView(view3, (ViewGroup.LayoutParams)layoutParams2);
        ImageView imageView3 = LandingPageBrowserNewBottomBar.a(context, 8.0f, 0.0f, 10.0f, 12.0f);
        imageView3.setId(i.ak);
        imageView3.setImageResource(s.d(context, "tt_ad_refresh"));
        pAGLinearLayout.addView((View)imageView3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        pAGLinearLayout.addView(view4, (ViewGroup.LayoutParams)layoutParams3);
        ImageView imageView4 = LandingPageBrowserNewBottomBar.a(context, 0.0f, 16.0f, 9.0f, 11.0f);
        imageView4.setId(i.al);
        imageView4.setImageResource(s.d(context, "tt_ad_link"));
        pAGLinearLayout.addView((View)imageView4);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

