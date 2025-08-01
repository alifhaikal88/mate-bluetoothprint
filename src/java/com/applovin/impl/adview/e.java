/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.net.http.SslError
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.c.a
 *  com.applovin.impl.c.d
 *  com.applovin.impl.c.m
 *  com.applovin.impl.sdk.AppLovinAdBase
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.ab
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.b
 *  com.applovin.impl.sdk.d.c
 *  com.applovin.impl.sdk.d.c$a
 *  com.applovin.impl.sdk.d.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.s
 *  com.applovin.impl.sdk.s$a
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.utils.h
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAdSize
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.adview;

import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.b;
import com.applovin.impl.adview.d;
import com.applovin.impl.adview.g;
import com.applovin.impl.c.a;
import com.applovin.impl.c.m;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.d.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdkSettings;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class e
extends ab {
    private final o a;
    private final y b;
    private final b c;

    public e(b b2, o o2) {
        this.a = o2;
        this.b = o2.F();
        this.c = b2;
    }

    private void a(PointF pointF) {
        this.c.a(pointF);
    }

    private void a(d d2, Uri uri) {
        this.a(d2, uri, false);
    }

    private void a(d d2, Uri uri, boolean bl) {
        com.applovin.impl.sdk.ad.e e2 = d2.getCurrentAd();
        AppLovinAdView appLovinAdView = this.c.r();
        if (appLovinAdView != null && e2 != null) {
            com.applovin.impl.sdk.d.d d3 = d2.getStatsManagerHelper();
            if (d3 != null) {
                d3.b();
            }
            if (e2 instanceof a) {
                ((a)e2).g().o();
            }
            this.c.a(e2, appLovinAdView, uri, d2.getAndClearLastClickLocation(), bl);
            return;
        }
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = ");
            stringBuilder.append((Object)uri);
            y2.e("AdWebView", stringBuilder.toString());
        }
    }

    private void a(a a2, d d2) {
        this.a(a2, d2, false);
    }

    private void a(a a2, d d2, boolean bl) {
        com.applovin.impl.c.d d3 = a2.aV();
        if (d3 != null) {
            m.a((Set)d3.c(), (o)this.c.q());
            this.a(d2, d3.a(), bl);
        }
    }

    private void b() {
        this.c.l();
    }

    private void c() {
        this.c.k();
    }

    protected b a() {
        return this.c;
    }

    protected boolean a(WebView webView, String string2) {
        if (this.c == null) {
            return true;
        }
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Processing click on ad URL \"");
            stringBuilder.append(string2);
            stringBuilder.append("\"");
            y2.c("AdWebView", stringBuilder.toString());
        }
        if (string2 != null && webView instanceof d) {
            Uri uri = Uri.parse((String)string2);
            d d2 = (d)webView;
            String string3 = uri.getScheme();
            String string4 = uri.getHost();
            String string5 = uri.getPath();
            com.applovin.impl.sdk.ad.e e2 = this.c.p();
            if (e2 == null) {
                if (y.a()) {
                    this.b.e("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean bl = true ^ d2.getLastClickLocation().equals((Object)new PointF());
            boolean bl2 = !e2.N() || bl;
            if ("applovin".equals((Object)string3) && "com.applovin.sdk".equals((Object)string4)) {
                if ("/adservice/close_ad".equals((Object)string5)) {
                    String string6 = (String)this.a.ay().getExtraParameters().get((Object)"enable_close_URL_ad_value");
                    if (StringUtils.isValidString((String)string6) && Boolean.parseBoolean((String)string6)) {
                        e2.setMaxAdValue("close_url", (Object)string2);
                    }
                    this.b();
                    return true;
                }
                if ("/adservice/expand_ad".equals((Object)string5)) {
                    if (e2.M() && !bl) {
                        if (y.a()) {
                            this.b.e("AdWebView", "Skipping expand command without user interaction");
                        }
                        return true;
                    }
                    this.a(d2.getAndClearLastClickLocation());
                    return true;
                }
                if ("/adservice/contract_ad".equals((Object)string5)) {
                    this.c();
                    return true;
                }
                if ("/adservice/no_op".equals((Object)string5)) {
                    return true;
                }
                if ("/adservice/load_url".equals((Object)string5)) {
                    if (e2.M() && !bl) {
                        if (y.a()) {
                            this.b.e("AdWebView", "Skipping URL load command without user interaction");
                        }
                        return true;
                    }
                    u.a((Uri)uri, (b)this.c, (o)this.a);
                    return true;
                }
                if ("/adservice/track_click_now".equals((Object)string5)) {
                    if (e2.M() && !bl) {
                        if (y.a()) {
                            this.b.e("AdWebView", "Skipping click tracking command without user interaction");
                        }
                        return true;
                    }
                    if (e2 instanceof a) {
                        this.a((a)e2, d2);
                        return true;
                    }
                    this.a(d2, Uri.parse((String)"/adservice/track_click_now"));
                    return true;
                }
                if ("/adservice/deeplink".equals((Object)string5)) {
                    a a2;
                    if (e2.M() && !bl) {
                        if (y.a()) {
                            this.b.e("AdWebView", "Skipping deep link plus command without user interaction");
                        }
                        return true;
                    }
                    if (e2 instanceof a && (a2 = (a)e2).aY()) {
                        this.a(a2, d2);
                        return true;
                    }
                    this.a(d2, uri);
                    return true;
                }
                if ("/adservice/postback".equals((Object)string5)) {
                    u.a((Uri)uri, (com.applovin.impl.sdk.ad.e)e2, (o)this.a);
                    return true;
                }
                if ("/adservice/install".equals((Object)string5)) {
                    a a3;
                    if (e2 instanceof a && (a3 = (a)e2).aY()) {
                        this.a(a3, d2, true);
                        return true;
                    }
                    this.a(d2, e2.j(), true);
                    return true;
                }
                if (this.c.h() != null) {
                    if ("/video_began".equals((Object)string5)) {
                        double d3 = w.a((String)uri.getQueryParameter("duration"), (double)0.0);
                        this.c.h().a(d3);
                        return true;
                    }
                    if ("/video_completed".equals((Object)string5)) {
                        this.c.h().g_();
                        return true;
                    }
                    if ("/video_progress".equals((Object)string5)) {
                        double d4 = w.a((String)uri.getQueryParameter("percent_viewed"), (double)0.0);
                        this.c.h().b(d4);
                        return true;
                    }
                    if ("/video_waiting".equals((Object)string5)) {
                        this.c.h().h_();
                        return true;
                    }
                    if ("/video_resumed".equals((Object)string5)) {
                        this.c.h().c();
                        return true;
                    }
                } else {
                    if (y.a()) {
                        y y3 = this.b;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unknown URL: ");
                        stringBuilder.append(string2);
                        y3.d("AdWebView", stringBuilder.toString());
                    }
                    if (y.a()) {
                        y y4 = this.b;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Path: ");
                        stringBuilder.append(string5);
                        y4.d("AdWebView", stringBuilder.toString());
                        return true;
                    }
                }
            } else if (bl2) {
                List list = e2.aF();
                List list2 = e2.aG();
                if (!list.isEmpty() && !list.contains((Object)string3) || !list2.isEmpty() && !list2.contains((Object)string4)) {
                    if (y.a()) {
                        this.b.e("AdWebView", "URL is not whitelisted - bypassing click");
                        return true;
                    }
                } else {
                    a a4;
                    if (e2 instanceof a && (a4 = (a)e2).aY()) {
                        this.a(a4, d2);
                        return true;
                    }
                    this.a(d2, uri);
                }
            }
        }
        return true;
    }

    public void onLoadResource(WebView webView, String string2) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/e;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded((String)"com.applovin", (WebView)webView, (String)string2);
        this.safedk_e_onLoadResource_df42eadbb55e217828fc3a86e1a5edec(webView, string2);
    }

    public void onPageFinished(WebView webView, String string2) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished((String)"com.applovin", (WebView)webView, (String)string2);
        this.safedk_e_onPageFinished_fc62d2b322f1d681911f04dbcd3ae005(webView, string2);
    }

    public void onReceivedError(WebView webView, int n2, String string2, String string3) {
        super.onReceivedError(webView, n2, string2, string3);
        b b2 = this.c;
        if (b2 != null) {
            com.applovin.impl.sdk.ad.e e2 = b2.p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received error with error code: ");
            stringBuilder.append(n2);
            stringBuilder.append(" with description \\'");
            stringBuilder.append(string2);
            stringBuilder.append("\\' for URL: ");
            stringBuilder.append(string3);
            String string4 = stringBuilder.toString();
            if (e2 != null) {
                this.a.T().a((AppLovinAdBase)e2).a(com.applovin.impl.sdk.d.b.y, string4).a();
            }
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string4);
                stringBuilder2.append(" for ad: ");
                stringBuilder2.append((Object)e2);
                y2.e("AdWebView", stringBuilder2.toString());
            }
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        this.onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        b b2 = this.c;
        if (b2 != null) {
            com.applovin.impl.sdk.ad.e e2 = b2.p();
            this.a.T().a((AppLovinAdBase)e2).a(com.applovin.impl.sdk.d.b.z).a();
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Received HTTP error: ");
                stringBuilder.append((Object)webResourceResponse);
                stringBuilder.append("for url: ");
                stringBuilder.append((Object)webResourceRequest.getUrl());
                stringBuilder.append(" and ad: ");
                stringBuilder.append((Object)e2);
                y2.e("AdWebView", stringBuilder.toString());
            }
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        b b2 = this.c;
        if (b2 != null) {
            com.applovin.impl.sdk.ad.e e2 = b2.p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received SSL error: ");
            stringBuilder.append((Object)sslError);
            String string2 = stringBuilder.toString();
            this.a.T().a((AppLovinAdBase)e2).a(com.applovin.impl.sdk.d.b.B, string2).a();
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string2);
                stringBuilder2.append(" for ad: ");
                stringBuilder2.append((Object)e2);
                y2.e("AdWebView", stringBuilder2.toString());
            }
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast((Intent)new Intent("com.applovin.render_process_gone"), null);
        if (this.c == null) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Render process gone for ad: ");
        stringBuilder.append((Object)this.c.p());
        stringBuilder.append(". Process did crash: ");
        stringBuilder.append(renderProcessGoneDetail.didCrash());
        y.j((String)"AdWebView", (String)stringBuilder.toString());
        com.applovin.impl.sdk.ad.e e2 = this.c.p();
        if (e2 != null) {
            this.a.T().a((AppLovinAdBase)e2).a(com.applovin.impl.sdk.d.b.A).a();
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"top_main_method", (Object)"onRenderProcessGone");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("size=");
            stringBuilder2.append((Object)e2.getSize());
            stringBuilder2.append(",ad_id=");
            stringBuilder2.append(e2.getAdIdNumber());
            stringBuilder2.append(",dsp=");
            stringBuilder2.append(e2.getDspName());
            hashMap.put((Object)"details", (Object)stringBuilder2.toString());
            if (h.g()) {
                String string2 = renderProcessGoneDetail.didCrash() ? "crash" : "non_crash";
                hashMap.put((Object)"source", (Object)string2);
            }
            this.a.ag().a(s.a.g, (Map)hashMap);
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.gg)).booleanValue()) {
            if (renderProcessGoneDetail.didCrash() && ((Boolean)this.a.a(com.applovin.impl.sdk.c.b.gj)).booleanValue()) {
                String string3 = e2 != null ? String.valueOf((long)e2.getAdIdNumber()) : "null";
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: ");
                stringBuilder3.append(string3);
                throw new RuntimeException(stringBuilder3.toString());
            }
            if (webView != null && webView.equals((Object)this.c.s())) {
                this.c.f();
                AppLovinAdSize appLovinAdSize = this.c.b();
                if (w.a((AppLovinAdSize)appLovinAdSize)) {
                    this.c.a(appLovinAdSize);
                    this.c.e();
                }
            }
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_e_onLoadResource_df42eadbb55e217828fc3a86e1a5edec(WebView webView, String string2) {
        super.onLoadResource(webView, string2);
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loaded resource: ");
            stringBuilder.append(string2);
            y2.c("AdWebView", stringBuilder.toString());
        }
    }

    public void safedk_e_onPageFinished_fc62d2b322f1d681911f04dbcd3ae005(WebView webView, String string2) {
        super.onPageFinished(webView, string2);
        b b2 = this.c;
        if (b2 != null) {
            b2.a(webView);
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }

    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri uri = webResourceRequest.getUrl();
        if (uri != null) {
            return this.a(webView, uri.toString());
        }
        if (y.a()) {
            this.b.e("AdWebView", "No url found for request");
        }
        return false;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String string2) {
        return this.a(webView, string2);
    }
}

