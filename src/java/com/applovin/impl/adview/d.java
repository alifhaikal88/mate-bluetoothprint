/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Paint
 *  android.net.Uri
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnLongClickListener
 *  android.view.View$OnTouchListener
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.ValueCallback
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$PluginState
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.webkit.WebViewRenderProcessClient
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.adview.y
 *  com.applovin.impl.c.a
 *  com.applovin.impl.c.d
 *  com.applovin.impl.c.i
 *  com.applovin.impl.c.i$a
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.ab
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.d
 *  com.applovin.impl.sdk.network.l
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.s
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.utils.h
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAdSize
 *  com.applovin.sdk.AppLovinPostbackListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.adview.b;
import com.applovin.impl.adview.c;
import com.applovin.impl.adview.e;
import com.applovin.impl.adview.f;
import com.applovin.impl.adview.i;
import com.applovin.impl.adview.y;
import com.applovin.impl.c.a;
import com.applovin.impl.c.i;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.util.Map;

public class d
extends i {
    private static WebView c;
    private final com.applovin.impl.sdk.y a;
    private final o b;
    private com.applovin.impl.sdk.d.d d;
    private com.applovin.impl.sdk.ad.e e;
    private boolean f;

    public d(e e2, o o2, Context context) {
        super(context);
        if (o2 != null) {
            this.b = o2;
            this.a = o2.F();
            this.setBackgroundColor(0);
            WebSettings webSettings = this.getSettings();
            webSettings.setSupportMultipleWindows(false);
            webSettings.setJavaScriptEnabled(true);
            e e3 = e2 != null ? e2 : new ab();
            this.setWebViewClient((WebViewClient)e3);
            b b2 = e2 != null ? e2.a() : null;
            this.setWebChromeClient((WebChromeClient)new c(b2, o2));
            this.setVerticalScrollBarEnabled(false);
            this.setHorizontalScrollBarEnabled(false);
            this.setScrollBarStyle(33554432);
            if (h.i() && ((Boolean)o2.a(com.applovin.impl.sdk.c.b.gm)).booleanValue()) {
                this.setWebViewRenderProcessClient(new f(o2).a());
            }
            this.setOnTouchListener(new View.OnTouchListener(){

                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!view.hasFocus()) {
                        view.requestFocus();
                    }
                    return false;
                }
            });
            this.setOnLongClickListener(new View.OnLongClickListener(){

                public boolean onLongClick(View view) {
                    d.this.a;
                    if (com.applovin.impl.sdk.y.a()) {
                        d.this.a.b("AdWebView", "Received a LongClick event.");
                    }
                    return true;
                }
            });
            return;
        }
        throw new IllegalArgumentException("No sdk specified.");
    }

    private String a(String string2, String string3) {
        if (StringUtils.isValidString((String)string2)) {
            return string2.replace((CharSequence)"{SOURCE}", (CharSequence)string3);
        }
        return null;
    }

    public static void a(l l2, final o o2, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                String string2 = l.this.a();
                d.c();
                if (c == null) {
                    appLovinPostbackListener.onPostbackFailure(string2, -1);
                    return;
                }
                if (l.this.c() != null) {
                    string2 = StringUtils.appendQueryParameters((String)string2, (Map)l.this.c(), (boolean)((Boolean)o2.a(com.applovin.impl.sdk.c.b.dM)));
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("al_firePostback('");
                stringBuilder.append(string2);
                stringBuilder.append("');");
                String string3 = stringBuilder.toString();
                if (h.c()) {
                    c.evaluateJavascript(string3, null);
                } else {
                    WebView webView = c;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("javascript:");
                    stringBuilder2.append(string3);
                    AppLovinNetworkBridge.webviewLoadUrl((WebView)webView, (String)stringBuilder2.toString());
                }
                appLovinPostbackListener.onPostbackSuccess(string2);
            }
        });
    }

    private void a(String string2, String string3, String string4, o o2, a a2) {
        String string5 = this.a(string4, string2);
        if (StringUtils.isValidString((String)string5)) {
            if (a2.c() && a2.isOpenMeasurementEnabled() && !a2.q()) {
                string5 = o2.ad().a(string5);
            }
            String string6 = string5;
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y2 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rendering webview for VAST ad with resourceContents : ");
                stringBuilder.append(string6);
                y2.b("AdWebView", stringBuilder.toString());
            }
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)string3, (String)string6, (String)"text/html", null, (String)"");
            return;
        }
        String string7 = this.a((String)o2.a(com.applovin.impl.sdk.c.b.fe), string2);
        if (StringUtils.isValidString((String)string7)) {
            if (a2.c() && a2.isOpenMeasurementEnabled()) {
                string7 = o2.ad().a(string7);
            }
            String string8 = string7;
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y3 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rendering webview for VAST ad with resourceContents : ");
                stringBuilder.append(string8);
                y3.b("AdWebView", stringBuilder.toString());
            }
            AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)string3, (String)string8, (String)"text/html", null, (String)"");
            return;
        }
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y4 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rendering webview for VAST ad with resourceURL : ");
            stringBuilder.append(string2);
            y4.b("AdWebView", stringBuilder.toString());
        }
        AppLovinNetworkBridge.webviewLoadUrl((WebView)this, (String)string2);
    }

    private void b(com.applovin.impl.sdk.ad.e e2) {
        y y2;
        AppLovinNetworkBridge.webviewLoadUrl((WebView)this, (String)"about:blank");
        int n2 = this.e.aE();
        if (n2 >= 0) {
            this.setLayerType(n2, null);
        }
        if (h.b()) {
            boolean bl = e2.aA();
            this.getSettings().setMediaPlaybackRequiresUserGesture(bl);
        }
        if (h.c() && e2.aC()) {
            d.setWebContentsDebuggingEnabled((boolean)true);
        }
        if ((y2 = e2.aD()) != null) {
            Boolean bl;
            Integer n3;
            Boolean bl2;
            Boolean bl3;
            Boolean bl4;
            Boolean bl5;
            Boolean bl6;
            Boolean bl7;
            Boolean bl8;
            Boolean bl9;
            Boolean bl10;
            Boolean bl11;
            Boolean bl12;
            WebSettings webSettings = this.getSettings();
            WebSettings.PluginState pluginState = y2.b();
            if (pluginState != null) {
                webSettings.setPluginState(pluginState);
            }
            if ((bl2 = y2.c()) != null) {
                webSettings.setAllowFileAccess(bl2.booleanValue());
            }
            if ((bl8 = y2.d()) != null) {
                webSettings.setLoadWithOverviewMode(bl8.booleanValue());
            }
            if ((bl3 = y2.e()) != null) {
                webSettings.setUseWideViewPort(bl3.booleanValue());
            }
            if ((bl11 = y2.f()) != null) {
                webSettings.setAllowContentAccess(bl11.booleanValue());
            }
            if ((bl10 = y2.g()) != null) {
                webSettings.setBuiltInZoomControls(bl10.booleanValue());
            }
            if ((bl7 = y2.h()) != null) {
                webSettings.setDisplayZoomControls(bl7.booleanValue());
            }
            if ((bl4 = y2.i()) != null) {
                webSettings.setSaveFormData(bl4.booleanValue());
            }
            if ((bl12 = y2.j()) != null) {
                webSettings.setGeolocationEnabled(bl12.booleanValue());
            }
            if ((bl9 = y2.k()) != null) {
                webSettings.setNeedInitialFocus(bl9.booleanValue());
            }
            if ((bl5 = y2.l()) != null) {
                webSettings.setAllowFileAccessFromFileURLs(bl5.booleanValue());
            }
            if ((bl = y2.m()) != null) {
                webSettings.setAllowUniversalAccessFromFileURLs(bl.booleanValue());
            }
            if (h.d() && (n3 = y2.a()) != null) {
                webSettings.setMixedContentMode(n3.intValue());
            }
            if (h.e() && (bl6 = y2.n()) != null) {
                webSettings.setOffscreenPreRaster(bl6.booleanValue());
            }
        }
    }

    private static void c() {
        WebView webView;
        if (c != null) {
            return;
        }
        c = webView = w.a((Context)o.au(), (String)"postbacks");
        if (webView == null) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        AppLovinNetworkBridge.webviewLoadData((WebView)c, (String)"<html><head>\n<script type=\"text/javascript\">\n    window.al_firePostback = function(postback) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = postback;\n    }, 100);\n};\n</script></head>\n<body></body></html>", (String)"text/html", (String)"UTF-8");
        c.setWebViewClient((WebViewClient)new ab(){

            public void onLoadResource(WebView webView, String string2) {
                super.onLoadResource(webView, string2);
                CreativeInfoManager.onResourceLoaded((String)"com.applovin", (WebView)webView, (String)string2);
            }

            public void onPageFinished(WebView webView, String string2) {
                super.onPageFinished(webView, string2);
                CreativeInfoManager.onWebViewPageFinished((String)"com.applovin", (WebView)webView, (String)string2);
            }

            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (webView == c) {
                    c.destroy();
                    c = null;
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            d.c();
                        }
                    });
                }
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
            }

        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.applovin.impl.sdk.ad.e e2) {
        if (!this.f) {
            this.e = e2;
            try {
                this.b(e2);
                if (w.a((AppLovinAdSize)e2.getSize())) {
                    this.setVisibility(0);
                }
                if (e2 instanceof com.applovin.impl.sdk.ad.a) {
                    com.applovin.impl.sdk.ad.a a2 = (com.applovin.impl.sdk.ad.a)e2;
                    String string2 = a2.b();
                    if (!a2.q() && a2.isOpenMeasurementEnabled()) {
                        string2 = this.b.ad().a(string2);
                    }
                    String string3 = string2;
                    AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)e2.aB(), (String)string3, (String)"text/html", null, (String)"");
                    if (!com.applovin.impl.sdk.y.a()) return;
                    this.a.b("AdWebView", "AppLovinAd rendered");
                    return;
                }
                if (!(e2 instanceof a)) return;
                a a3 = (a)e2;
                com.applovin.impl.c.d d2 = a3.aV();
                if (d2 != null) {
                    com.applovin.impl.c.i i2 = d2.b();
                    Uri uri = i2.b();
                    String string4 = uri != null ? uri.toString() : "";
                    String string5 = string4;
                    String string6 = i2.c();
                    String string7 = a3.aZ();
                    if (!StringUtils.isValidString((String)string5) && !StringUtils.isValidString((String)string6)) {
                        if (!com.applovin.impl.sdk.y.a()) return;
                        this.a.e("AdWebView", "Unable to load companion ad. No resources provided.");
                        return;
                    }
                    if (i2.a() == i.a.b) {
                        if (com.applovin.impl.sdk.y.a()) {
                            this.a.b("AdWebView", "Rendering WebView for static VAST ad");
                        }
                        String string8 = this.a((String)this.b.a(com.applovin.impl.sdk.c.b.fd), string5);
                        if (a3.c() && a3.isOpenMeasurementEnabled() && a3.e()) {
                            string8 = this.b.ad().a(string8);
                        }
                        String string9 = string8;
                        AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)e2.aB(), (String)string9, (String)"text/html", null, (String)"");
                        return;
                    }
                    if (i2.a() == i.a.d) {
                        if (StringUtils.isValidString((String)string6)) {
                            String string10 = this.a(string7, string6);
                            if (StringUtils.isValidString((String)string10)) {
                                string6 = string10;
                            }
                            if (a3.c() && a3.isOpenMeasurementEnabled() && !a3.q()) {
                                string6 = this.b.ad().a(string6);
                            }
                            String string11 = string6;
                            if (com.applovin.impl.sdk.y.a()) {
                                com.applovin.impl.sdk.y y2 = this.a;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Rendering WebView for HTML VAST ad with resourceContents: ");
                                stringBuilder.append(string11);
                                y2.b("AdWebView", stringBuilder.toString());
                            }
                            AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)e2.aB(), (String)string11, (String)"text/html", null, (String)"");
                            return;
                        }
                        if (!StringUtils.isValidString((String)string5)) return;
                        if (com.applovin.impl.sdk.y.a()) {
                            this.a.b("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                        }
                        this.a(string5, e2.aB(), string7, this.b, a3);
                        return;
                    }
                    if (i2.a() == i.a.c) {
                        if (StringUtils.isValidString((String)string5)) {
                            if (com.applovin.impl.sdk.y.a()) {
                                this.a.b("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                            }
                            this.a(string5, e2.aB(), string7, this.b, a3);
                            return;
                        }
                        if (!StringUtils.isValidString((String)string6)) return;
                        String string12 = this.a(string7, string6);
                        if (StringUtils.isValidString((String)string12)) {
                            string6 = string12;
                        }
                        if (a3.c() && a3.isOpenMeasurementEnabled() && !a3.q()) {
                            string6 = this.b.ad().a(string6);
                        }
                        String string13 = string6;
                        if (com.applovin.impl.sdk.y.a()) {
                            com.applovin.impl.sdk.y y3 = this.a;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Rendering WebView for iFrame VAST ad with resourceContents: ");
                            stringBuilder.append(string13);
                            y3.b("AdWebView", stringBuilder.toString());
                        }
                        AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)e2.aB(), (String)string13, (String)"text/html", null, (String)"");
                        return;
                    }
                    if (!com.applovin.impl.sdk.y.a()) return;
                    this.a.e("AdWebView", "Failed to render VAST companion ad of invalid type");
                    return;
                }
                if (!com.applovin.impl.sdk.y.a()) return;
                this.a.b("AdWebView", "No companion ad provided.");
                return;
            }
            catch (Throwable throwable) {
                String string14 = e2 != null ? String.valueOf((long)e2.getAdIdNumber()) : "null";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to render AppLovin ad (");
                stringBuilder.append(string14);
                stringBuilder.append(") - ");
                stringBuilder.append((Object)throwable);
                throw new RuntimeException(stringBuilder.toString());
            }
        } else {
            com.applovin.impl.sdk.y.j((String)"AdWebView", (String)"Ad can not be loaded in a destroyed webview");
        }
    }

    public void a(String string2) {
        this.a(string2, (Runnable)null);
    }

    public void a(String string2, Runnable runnable) {
        try {
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y2 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Forwarding \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" to ad template");
                y2.b("AdWebView", stringBuilder.toString());
            }
            AppLovinNetworkBridge.webviewLoadUrl((WebView)this, (String)string2);
            return;
        }
        catch (Throwable throwable) {
            if (com.applovin.impl.sdk.y.a()) {
                this.a.b("AdWebView", "Unable to forward to template", throwable);
            }
            this.b.ag().a("AdWebView", string2, throwable);
            if (runnable != null) {
                runnable.run();
            }
            return;
        }
    }

    public void computeScroll() {
    }

    public void destroy() {
        this.f = true;
        super.destroy();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.applovin", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    com.applovin.impl.sdk.ad.e getCurrentAd() {
        return this.e;
    }

    public com.applovin.impl.sdk.d.d getStatsManagerHelper() {
        return this.d;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onScrollChanged(int n2, int n3, int n4, int n5) {
    }

    public void scrollTo(int n2, int n3) {
    }

    public void setStatsManagerHelper(com.applovin.impl.sdk.d.d d2) {
        this.d = d2;
    }

}

