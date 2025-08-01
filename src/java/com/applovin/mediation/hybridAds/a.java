/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.applovin.mediation.hybridAds.c
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 */
package com.applovin.mediation.hybridAds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.s;
import com.applovin.mediation.hybridAds.c;
import com.applovin.sdk.AppLovinSdkUtils;

public class a
extends FrameLayout
implements View.OnClickListener {
    private a a;

    public a(c c2, Context context) {
        super(context);
        this.setOnClickListener((View.OnClickListener)this);
        s s2 = new s(context);
        int n2 = AppLovinSdkUtils.dpToPx((Context)context, (int)c2.d());
        s2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n2, n2, 17));
        s2.a(n2);
        this.addView((View)s2);
        int n3 = AppLovinSdkUtils.dpToPx((Context)context, (int)(c2.d() + 2 * c2.e()));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n3, n3, 8388661);
        int n4 = AppLovinSdkUtils.dpToPx((Context)context, (int)c2.b());
        int n5 = AppLovinSdkUtils.dpToPx((Context)context, (int)c2.c());
        layoutParams.setMargins(n5, n4, n5, 0);
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public void onClick(View view) {
        this.a.a(this);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setListener(a a2) {
        this.a = a2;
    }

    static interface a {
        public void a(a var1);
    }

}

