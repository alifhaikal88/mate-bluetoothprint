/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Integer
 *  java.lang.Object
 */
package com.applovin.impl.adview.activity.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;

public class d
extends com.applovin.impl.adview.activity.a.a {
    public d(e e2, Activity activity, o o2) {
        super(e2, activity, o2);
    }

    public void a(ImageView imageView, n n2, n n3, a a2, v v2, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.d.addView((View)appLovinAdView);
        int n4 = 3;
        if (n2 != null) {
            int n5 = this.c.ah() ? 3 : 5;
            int n6 = n5 | 48;
            this.a(this.c.ac(), n6, n2);
        }
        if (n3 != null) {
            if (!this.c.ag()) {
                n4 = 5;
            }
            int n7 = n4 | 48;
            this.a(this.c.ac(), n7, n3);
        }
        if (imageView != null) {
            int n8 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)((Integer)this.a.a(b.cS)));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n8, n8, ((Integer)this.a.a(b.cU)).intValue());
            int n9 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)((Integer)this.a.a(b.cT)));
            layoutParams.setMargins(n9, n9, n9, n9);
            this.d.addView((View)imageView, (ViewGroup.LayoutParams)layoutParams);
        }
        if (a2 != null) {
            this.d.addView((View)a2, (ViewGroup.LayoutParams)this.e);
        }
        if (v2 != null) {
            this.d.addView((View)v2, new ViewGroup.LayoutParams(-1, -1));
        }
        if (viewGroup != null) {
            viewGroup.addView((View)this.d);
            return;
        }
        this.b.setContentView((View)this.d);
    }
}

