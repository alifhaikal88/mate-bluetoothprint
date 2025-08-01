/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout$LayoutParams
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.sdk.o
 */
package com.applovin.impl.adview.activity.a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.activity.a.a;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.o;

public class b
extends a {
    public b(e e2, Activity activity, o o2) {
        super(e2, activity, o2);
    }

    public void a(n n2, v v2, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.d.addView((View)appLovinAdView);
        if (n2 != null) {
            int n3 = this.c.ag() ? 3 : 5;
            int n4 = n3 | 48;
            this.a(this.c.ac(), n4, n2);
        }
        if (v2 != null) {
            this.d.addView((View)v2, (ViewGroup.LayoutParams)this.e);
        }
        if (viewGroup != null) {
            viewGroup.addView((View)this.d);
            return;
        }
        this.b.setContentView((View)this.d);
    }
}

