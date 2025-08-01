/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.c
 *  com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTopBarView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.c;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.utils.ad;

public class PAGAppOpenHtmlLayout
extends PAGAppOpenBaseLayout {
    a n;

    public PAGAppOpenHtmlLayout(Context context, q q2) {
        super(context);
        this.a(context, q2);
    }

    private void a(Context context, q q2) {
        DspHtmlWebView dspHtmlWebView = new DspHtmlWebView(context);
        c.a().c(dspHtmlWebView);
        dspHtmlWebView.a(q2, new DspHtmlWebView.b(){

            @Override
            public View a() {
                if (PAGAppOpenHtmlLayout.this.i != null) {
                    return PAGAppOpenHtmlLayout.this.i.getTopDislike();
                }
                return null;
            }

            @Override
            public void a(int n2, int n3) {
                if (PAGAppOpenHtmlLayout.this.n != null) {
                    PAGAppOpenHtmlLayout.this.n.b();
                }
            }

            @Override
            public void a(View view, int n2) {
                if (PAGAppOpenHtmlLayout.this.n != null) {
                    PAGAppOpenHtmlLayout.this.n.a(view, n2);
                }
            }

            @Override
            public View b() {
                return PAGAppOpenHtmlLayout.this;
            }

            @Override
            public void b_() {
                if (PAGAppOpenHtmlLayout.this.n != null) {
                    PAGAppOpenHtmlLayout.this.n.a();
                }
            }
        }, "open_ad");
        this.addView((View)dspHtmlWebView, new ViewGroup.LayoutParams(-1, -1));
        dspHtmlWebView.p();
        int n2 = ad.b((Context)context, (float)9.0f);
        int n3 = ad.b((Context)context, (float)10.0f);
        this.d = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)31.0f), ad.b((Context)context, (float)14.0f));
        layoutParams.leftMargin = n3;
        layoutParams.bottomMargin = n3;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        this.d.setBackgroundResource(s.d((Context)context, (String)"tt_ad_logo_new"));
        this.d.setGravity(17);
        this.addView((View)this.d, (ViewGroup.LayoutParams)layoutParams);
        this.m = new DSPAdChoice(context);
        this.m.setPadding(n2, 0, n2, 0);
        this.m.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)32.0f), ad.b((Context)context, (float)14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, n3, n3);
        this.addView((View)this.m, (ViewGroup.LayoutParams)layoutParams2);
        if (this.i != null) {
            this.addView((View)this.i);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = null;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setRenderListener(a a2) {
        this.n = a2;
    }

    public static interface a {
        public void a();

        public void a(View var1, int var2);

        public void b();
    }

}

