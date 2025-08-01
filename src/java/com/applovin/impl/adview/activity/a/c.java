/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Point
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ProgressBar
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.applovin.impl.adview.activity.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.h;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.u;
import com.applovin.impl.adview.v;
import com.applovin.impl.adview.w;
import com.applovin.impl.c.g;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.x;
import com.applovin.sdk.AppLovinSdkUtils;

public class c
extends com.applovin.impl.adview.activity.a.a {
    public c(e e2, Activity activity, o o2) {
        super(e2, activity, o2);
    }

    public void a(ImageView imageView, n n2, final w w2, a a2, ProgressBar progressBar, h h2, View view, AppLovinAdView appLovinAdView, v v2, ImageView imageView2, ViewGroup viewGroup) {
        com.applovin.impl.c.a a3;
        FrameLayout.LayoutParams layoutParams = this.c.aS() == e.d.b ? new FrameLayout.LayoutParams(-1, -2, 48) : (this.c.aS() == e.d.c ? new FrameLayout.LayoutParams(-1, -2, 80) : (this.c.aS() == e.d.d ? new FrameLayout.LayoutParams(-2, -1, 3) : (this.c.aS() == e.d.e ? new FrameLayout.LayoutParams(-2, -1, 5) : this.e)));
        if (this.c.aP()) {
            appLovinAdView.setLayoutParams((ViewGroup.LayoutParams)this.e);
            this.d.addView((View)appLovinAdView);
            View view2 = new View((Context)this.b);
            view2.setLayoutParams((ViewGroup.LayoutParams)this.e);
            view2.setBackgroundColor(Color.argb((int)254, (int)0, (int)0, (int)0));
            view2.setOnTouchListener(new View.OnTouchListener(){

                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
            this.d.addView(view2);
            view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.d.addView(view);
        } else {
            view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.d.addView(view);
            appLovinAdView.setLayoutParams((ViewGroup.LayoutParams)this.e);
            this.d.addView((View)appLovinAdView);
            appLovinAdView.setVisibility(4);
        }
        if (w2 != null) {
            u u2 = this.c.D();
            if (this.a.a(b.gP).booleanValue()) {
                LinearLayout linearLayout = new LinearLayout((Context)this.b);
                linearLayout.setOrientation(1);
                linearLayout.setWeightSum(100.0f);
                linearLayout.setGravity(u2.d());
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                LinearLayout linearLayout2 = new LinearLayout((Context)this.b);
                linearLayout2.setOrientation(0);
                linearLayout2.setWeightSum(100.0f);
                linearLayout2.setGravity(u2.d());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, 0, (float)u2.b());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -1, (float)u2.a());
                int n3 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)u2.c());
                layoutParams4.setMargins(n3, n3, n3, n3);
                linearLayout2.addView((View)w2, (ViewGroup.LayoutParams)layoutParams4);
                linearLayout.addView((View)linearLayout2, (ViewGroup.LayoutParams)layoutParams3);
                this.d.addView((View)linearLayout, (ViewGroup.LayoutParams)layoutParams2);
            } else {
                int n4;
                int n5;
                double d2 = u2.a();
                Double.isNaN((double)d2);
                double d3 = d2 / 100.0;
                double d4 = u2.b();
                Double.isNaN((double)d4);
                double d5 = d4 / 100.0;
                if (viewGroup != null) {
                    n4 = viewGroup.getWidth();
                    n5 = viewGroup.getHeight();
                } else {
                    Point point = com.applovin.impl.sdk.utils.h.a((Context)this.b);
                    int n6 = point.x;
                    n5 = point.y;
                    n4 = n6;
                }
                double d6 = n4;
                Double.isNaN((double)d6);
                int n7 = (int)(d6 * d3);
                double d7 = n5;
                Double.isNaN((double)d7);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(n7, (int)(d7 * d5), u2.d());
                int n8 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)u2.c());
                layoutParams5.setMargins(n8, n8, n8, n8);
                this.d.addView((View)w2, (ViewGroup.LayoutParams)layoutParams5);
            }
            if (u2.i() > 0.0f) {
                w2.setVisibility(4);
                long l2 = com.applovin.impl.sdk.utils.w.b(u2.i());
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(u2.g()){
                    final /* synthetic */ long b;
                    {
                        this.b = l2;
                    }

                    public void run() {
                        x.a((View)w2, this.b, null);
                    }
                }, (long)l2);
            }
            if (u2.j() > 0.0f) {
                long l3 = com.applovin.impl.sdk.utils.w.b(u2.j());
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(u2.h()){
                    final /* synthetic */ long b;
                    {
                        this.b = l2;
                    }

                    public void run() {
                        x.b((View)w2, this.b, null);
                    }
                }, (long)l3);
            }
        }
        if (n2 != null) {
            int n9;
            int n10;
            if (this.c.ah()) {
                n9 = 48;
                n10 = 3;
            } else {
                n9 = 48;
                n10 = 5;
            }
            int n11 = n9 | n10;
            this.a(this.c.ac(), n11, n2);
        }
        if (imageView != null) {
            int n12 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)this.a.a(b.cS));
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(n12, n12, this.a.a(b.cU).intValue());
            int n13 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)this.a.a(b.cT));
            layoutParams6.setMargins(n13, n13, n13, n13);
            this.d.addView((View)imageView, (ViewGroup.LayoutParams)layoutParams6);
        }
        if (a2 != null) {
            this.d.addView((View)a2, (ViewGroup.LayoutParams)this.e);
        }
        if (h2 != null) {
            int n14 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)this.a.a(b.cF));
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(n14, n14, this.a.a(b.cE).intValue());
            int n15 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)this.a.a(b.cD));
            layoutParams7.setMargins(n15, n15, n15, n15);
            this.d.addView((View)h2, (ViewGroup.LayoutParams)layoutParams7);
        }
        if (progressBar != null) {
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, 20, 80);
            layoutParams8.setMargins(0, 0, 0, this.a.a(b.cX).intValue());
            this.d.addView((View)progressBar, (ViewGroup.LayoutParams)layoutParams8);
        }
        if (imageView2 != null && (a3 = (com.applovin.impl.c.a)this.c).aX()) {
            int n16 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)a3.aW().c());
            int n17 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)a3.aW().d());
            int n18 = AppLovinSdkUtils.dpToPx((Context)this.b, (int)this.a.a(b.fo));
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(n16, n17, 83);
            layoutParams9.setMargins(n18, n18, n18, n18);
            this.d.addView((View)imageView2, (ViewGroup.LayoutParams)layoutParams9);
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

    public void a(n n2, v v2, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        com.applovin.impl.sdk.utils.c.a(this.d, view);
        int n3 = 48;
        if (n2 != null) {
            int n4 = this.c.ag() ? 3 : 5;
            int n5 = n4 | n3;
            this.a(this.c.ac(), n5, n2);
        }
        if (progressBar != null) {
            if (this.a.a(b.dg).booleanValue()) {
                n3 = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, n3);
            layoutParams.setMargins(0, 0, 0, this.a.a(b.dh).intValue());
            this.d.addView((View)progressBar, (ViewGroup.LayoutParams)layoutParams);
        }
        if (v2 != null) {
            this.d.addView((View)v2, (ViewGroup.LayoutParams)this.e);
        }
    }

}

