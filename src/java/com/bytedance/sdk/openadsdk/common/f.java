/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebView
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewBottomBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewTitleBar;
import com.bytedance.sdk.openadsdk.common.g;
import com.bytedance.sdk.openadsdk.common.i;
import com.bytedance.sdk.openadsdk.core.model.q;

public class f {
    private final q a;
    private RelativeLayout b;
    private final Context c;
    private SSWebView d;
    private ImageView e;
    private final String f;
    private i g;
    private g h;

    public f(Context context, q q2, String string) {
        this.c = context;
        this.a = q2;
        this.f = string;
        this.f();
    }

    private static RelativeLayout a(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView((View)new LandingPageBrowserNewTitleBar(context));
        SSWebView sSWebView = new SSWebView(context);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.i.ac);
        relativeLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)layoutParams);
        LandingPageBrowserNewBottomBar landingPageBrowserNewBottomBar = new LandingPageBrowserNewBottomBar(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(landingPageBrowserNewBottomBar.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView((View)landingPageBrowserNewBottomBar, (ViewGroup.LayoutParams)layoutParams2);
        return relativeLayout;
    }

    private void f() {
        RelativeLayout relativeLayout;
        g g2;
        i i2;
        this.b = relativeLayout = f.a(this.c);
        this.d = (SSWebView)relativeLayout.findViewById(com.bytedance.sdk.openadsdk.utils.i.O);
        RelativeLayout relativeLayout2 = (RelativeLayout)this.b.findViewById(com.bytedance.sdk.openadsdk.utils.i.ac);
        this.g = i2 = new i(this.c, relativeLayout2, this.a);
        this.e = i2.c();
        LinearLayout linearLayout = (LinearLayout)this.b.findViewById(com.bytedance.sdk.openadsdk.utils.i.ah);
        this.h = g2 = new g(this.c, linearLayout, this.d, this.a, this.f);
    }

    public void a() {
        g g2;
        i i2 = this.g;
        if (i2 != null) {
            i2.a();
        }
        if ((g2 = this.h) != null) {
            g2.a();
        }
    }

    public void a(WebView webView, int n2) {
        g g2;
        i i2 = this.g;
        if (i2 != null) {
            i2.a(n2);
        }
        if ((g2 = this.h) != null) {
            g2.a(webView);
        }
    }

    public void b() {
        g g2;
        i i2 = this.g;
        if (i2 != null) {
            i2.b();
        }
        if ((g2 = this.h) != null) {
            g2.b();
        }
    }

    public ImageView c() {
        return this.e;
    }

    public SSWebView d() {
        return this.d;
    }

    public View e() {
        return this.b;
    }
}

