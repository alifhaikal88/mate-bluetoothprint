/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.common.c
 *  com.bytedance.sdk.openadsdk.common.e
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.a.c.a;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.common.c;
import com.bytedance.sdk.openadsdk.common.d;
import com.bytedance.sdk.openadsdk.common.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;

public class LandingPageLoadingLayout
extends PAGFrameLayout {
    View a;
    private e b;
    private int c;
    private long d = 10L;
    private Runnable e;
    private Runnable f;

    public LandingPageLoadingLayout(Context context) {
        super(context);
        this.c();
    }

    private void b(int n2) {
        e e2 = this.b;
        if (e2 != null) {
            e2.a(n2);
        }
        if (n2 == 100) {
            this.b();
        }
    }

    private void c() {
        this.setBackgroundColor(-1);
        this.a = new PAGTextView(this.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ad.b(this.getContext(), 32.0f), ad.b(this.getContext(), 14.0f));
        this.a.setVisibility(8);
        this.a.setId(520093739);
        layoutParams.gravity = 8388691;
        layoutParams.leftMargin = ad.b(this.getContext(), 16.0f);
        layoutParams.bottomMargin = ad.b(this.getContext(), 16.0f);
        this.a.setBackgroundResource(s.d(this.getContext(), "tt_ad_logo_new"));
        this.addView(this.a, (ViewGroup.LayoutParams)layoutParams);
        this.setVisibility(8);
    }

    public void a() {
        this.post(new Runnable(){

            public void run() {
                if (LandingPageLoadingLayout.this.b != null) {
                    LandingPageLoadingLayout.this.setVisibility(0);
                    LandingPageLoadingLayout.this.b.b();
                }
            }
        });
        if (this.e == null) {
            this.e = new Runnable(){

                public void run() {
                    LandingPageLoadingLayout.this.b();
                }
            };
        }
        this.postDelayed(this.e, 1000L * this.d);
    }

    public void a(int n2) {
        if (n2 != 100 && n2 - this.c < 7) {
            return;
        }
        this.c = n2;
        if (a.b()) {
            this.b(this.c);
            return;
        }
        if (this.f == null) {
            this.f = new Runnable(){

                public void run() {
                    LandingPageLoadingLayout landingPageLoadingLayout = LandingPageLoadingLayout.this;
                    landingPageLoadingLayout.b(landingPageLoadingLayout.c);
                }
            };
        }
        this.post(this.f);
    }

    public void a(q q2, String string) {
        this.a(q2, string, false);
    }

    public void a(final q q2, final String string, boolean bl) {
        int n2;
        String string2;
        n n3;
        String[] arrstring;
        p p2;
        if (q2 != null) {
            p p3 = q2.i();
            if (p3 != null) {
                this.d = p3.a();
            }
            String string3 = q2.aF();
            String[] arrstring2 = q2.aG();
            n2 = q2.aE();
            n n4 = q2.N();
            n n5 = null;
            if (n4 != null) {
                boolean bl2 = TextUtils.isEmpty((CharSequence)q2.N().a());
                n5 = null;
                if (!bl2) {
                    n5 = q2.N();
                }
            }
            n3 = n5;
            p2 = p3;
            string2 = string3;
            arrstring = arrstring2;
        } else {
            string2 = null;
            arrstring = null;
            n3 = null;
            p2 = null;
            n2 = 0;
        }
        if (n2 == 1) {
            d d2 = new d(this.getContext(), string2, arrstring, n3, p2);
            this.b = d2;
        } else {
            c c2 = new c(this.getContext(), string2, arrstring, n3, p2);
            this.b = c2;
        }
        View view = this.b.e();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup)view.getParent()).removeView(view);
        }
        this.addView(view);
        View view2 = this.a;
        if (view2 != null) {
            if (bl) {
                view2.setVisibility(0);
            }
            this.a.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTWebsiteActivity.a(LandingPageLoadingLayout.this.getContext(), q2, string);
                }
            });
        }
    }

    public void b() {
        Runnable runnable;
        this.c = 0;
        e e2 = this.b;
        if (e2 != null) {
            this.removeView(e2.e);
            this.b.d();
        }
        this.setVisibility(8);
        this.b = null;
        Runnable runnable2 = this.e;
        if (runnable2 != null) {
            this.removeCallbacks(runnable2);
        }
        if ((runnable = this.f) != null) {
            this.removeCallbacks(runnable);
        }
        this.f = null;
        this.e = null;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.e;
        if (runnable != null) {
            this.removeCallbacks(runnable);
            this.e = null;
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

}

