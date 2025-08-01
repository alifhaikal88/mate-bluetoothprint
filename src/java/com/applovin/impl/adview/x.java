/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.applovin.impl.sdk.o
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 */
package com.applovin.impl.adview;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.impl.adview.w;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.lang.ref.WeakReference;

public class x
extends ab {
    private final y a;
    private WeakReference<a> b;

    public x(o o2) {
        this.a = o2.F();
    }

    private void a(WebView webView, String string2) {
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Processing click on ad URL \"");
            stringBuilder.append(string2);
            stringBuilder.append("\"");
            y2.c("WebViewButtonClient", stringBuilder.toString());
        }
        if (string2 != null && webView instanceof w) {
            w w2 = (w)webView;
            Uri uri = Uri.parse((String)string2);
            String string3 = uri.getScheme();
            String string4 = uri.getHost();
            String string5 = uri.getPath();
            a a2 = (a)this.b.get();
            if ("applovin".equalsIgnoreCase(string3) && "com.applovin.sdk".equalsIgnoreCase(string4) && a2 != null) {
                if ("/track_click".equals((Object)string5)) {
                    a2.a(w2);
                    return;
                }
                if ("/close_ad".equals((Object)string5)) {
                    a2.b(w2);
                    return;
                }
                if ("/skip_ad".equals((Object)string5)) {
                    a2.c(w2);
                    return;
                }
                if ("/install".equals((Object)string5)) {
                    a2.d(w2);
                    return;
                }
                if ("/load_url".equals((Object)string5)) {
                    a2.a(uri, w2);
                    return;
                }
                if (y.a()) {
                    y y3 = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown URL: ");
                    stringBuilder.append(string2);
                    y3.d("WebViewButtonClient", stringBuilder.toString());
                }
                if (y.a()) {
                    y y4 = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Path: ");
                    stringBuilder.append(string5);
                    y4.d("WebViewButtonClient", stringBuilder.toString());
                }
            }
        }
    }

    public void a(WeakReference<a> weakReference) {
        this.b = weakReference;
    }

    @Override
    public void onLoadResource(WebView webView, String string2) {
        super.onLoadResource(webView, string2);
        CreativeInfoManager.onResourceLoaded((String)"com.applovin", (WebView)webView, (String)string2);
    }

    @Override
    public void onPageFinished(WebView webView, String string2) {
        super.onPageFinished(webView, string2);
        CreativeInfoManager.onWebViewPageFinished((String)"com.applovin", (WebView)webView, (String)string2);
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String string2) {
        this.a(webView, string2);
        return true;
    }

    public static interface a {
        public void a(Uri var1, w var2);

        public void a(w var1);

        public void b(w var1);

        public void c(w var1);

        public void d(w var1);
    }

}

