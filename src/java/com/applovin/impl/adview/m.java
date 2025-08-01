/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.impl.adview;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.adview.d;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.l;
import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;

class m
extends Dialog
implements l {
    private final Activity a;
    private final o b;
    private final y c;
    private final d d;
    private final a e;
    private RelativeLayout f;
    private j g;

    m(a a2, d d2, Activity activity, o o2) {
        super((Context)activity, 16973840);
        if (a2 != null) {
            if (d2 != null) {
                if (o2 != null) {
                    if (activity != null) {
                        this.b = o2;
                        this.c = o2.F();
                        this.a = activity;
                        this.d = d2;
                        this.e = a2;
                        this.requestWindowFeature(1);
                        this.setCancelable(false);
                        return;
                    }
                    throw new IllegalArgumentException("No activity specified");
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No main view specified");
        }
        throw new IllegalArgumentException("No ad specified");
    }

    private int a(int n2) {
        return AppLovinSdkUtils.dpToPx((Context)this.a, (int)n2);
    }

    private void a(j.a a2) {
        j j2;
        if (this.g != null) {
            if (y.a()) {
                this.c.d("ExpandedAdDialog", "Attempting to create duplicate close button");
            }
            return;
        }
        this.g = j2 = j.a((j.a)a2, (Context)this.a);
        j2.setVisibility(8);
        this.g.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                m.this.d();
            }
        });
        this.g.setClickable(false);
        int n2 = this.a((Integer)this.b.a(b.cm));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n2, n2);
        layoutParams.addRule(10);
        boolean bl = (Boolean)this.b.a(b.cp);
        int n3 = 9;
        int n4 = bl ? 9 : 11;
        layoutParams.addRule(n4);
        this.g.a(n2);
        int n5 = this.a((Integer)this.b.a(b.co));
        int n6 = this.a((Integer)this.b.a(b.cn));
        layoutParams.setMargins(n6, n5, n6, 0);
        this.f.addView((View)this.g, (ViewGroup.LayoutParams)layoutParams);
        this.g.bringToFront();
        int n7 = this.a((Integer)this.b.a(b.cq));
        View view = new View((Context)this.a);
        view.setBackgroundColor(0);
        int n8 = n2 + n7;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(n8, n8);
        layoutParams2.addRule(10);
        if (!((Boolean)this.b.a(b.cp)).booleanValue()) {
            n3 = 11;
        }
        layoutParams2.addRule(n3);
        layoutParams2.setMargins(n6 - this.a(5), n5 - this.a(5), n6 - this.a(5), 0);
        view.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (m.this.g.isClickable()) {
                    m.this.g.performClick();
                }
            }
        });
        this.f.addView(view, (ViewGroup.LayoutParams)layoutParams2);
        view.bringToFront();
    }

    private void c() {
        RelativeLayout relativeLayout;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.f = relativeLayout = new RelativeLayout((Context)this.a);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.f.setBackgroundColor(-1157627904);
        this.f.addView((View)this.d);
        if (!this.e.m()) {
            this.a(this.e.n());
            this.e();
        }
        this.setContentView((View)this.f);
    }

    private void d() {
        this.d.a("javascript:al_onCloseTapped();");
        this.dismiss();
    }

    private void e() {
        this.a.runOnUiThread(new Runnable(){

            public void run() {
                try {
                    if (m.this.g == null) {
                        m.this.d();
                    }
                    m.this.g.setVisibility(0);
                    m.this.g.bringToFront();
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(300L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener(){

                        public void onAnimationEnd(Animation animation) {
                            m.this.g.setClickable(true);
                        }

                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    m.this.g.startAnimation((Animation)alphaAnimation);
                    return;
                }
                catch (Throwable throwable) {
                    m.this.c;
                    if (y.a()) {
                        m.this.c.b("ExpandedAdDialog", "Unable to fade in close button", throwable);
                    }
                    m.this.d();
                    return;
                }
            }

        });
    }

    public a a() {
        return this.e;
    }

    public d b() {
        return this.d;
    }

    @Override
    public void dismiss() {
        com.applovin.impl.sdk.d.d d2 = this.d.getStatsManagerHelper();
        if (d2 != null) {
            d2.e();
        }
        this.a.runOnUiThread(new Runnable(){

            public void run() {
                m.this.f.removeView((View)m.this.d);
                m.super.dismiss();
            }
        });
    }

    public void onBackPressed() {
        this.d.a("javascript:al_onBackPressed();", new Runnable(){

            public void run() {
                m.this.dismiss();
            }
        });
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onStart() {
        super.onStart();
        try {
            Window window = this.getWindow();
            if (window != null) {
                window.setFlags(this.a.getWindow().getAttributes().flags, this.a.getWindow().getAttributes().flags);
                window.addFlags(16777216);
                return;
            }
            if (!y.a()) return;
            this.c.e("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            return;
        }
        catch (Throwable throwable) {
            if (!y.a()) return;
            this.c.b("ExpandedAdDialog", "Setting window flags failed.", throwable);
        }
    }

}

