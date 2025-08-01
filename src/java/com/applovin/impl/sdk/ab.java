/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.y;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.util.HashMap;
import java.util.Map;

public class ab
extends WebViewClient {
    public void onLoadResource(WebView webView, String string2) {
        super.onLoadResource(webView, string2);
        CreativeInfoManager.onResourceLoaded((String)"com.applovin", (WebView)webView, (String)string2);
    }

    public void onPageFinished(WebView webView, String string2) {
        super.onPageFinished(webView, string2);
        CreativeInfoManager.onWebViewPageFinished((String)"com.applovin", (WebView)webView, (String)string2);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"top_main_method", (Object)"onRenderProcessGone");
        if (h.g()) {
            String string2 = renderProcessGoneDetail.didCrash() ? "crash" : "non_crash";
            hashMap.put((Object)"source", (Object)string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("renderer_priority_at_exit=");
            stringBuilder.append(renderProcessGoneDetail.rendererPriorityAtExit());
            hashMap.put((Object)"details", (Object)stringBuilder.toString());
        }
        Long l2 = (Long)o.a.a(b.dU);
        o.a.ag().a(s.a.g, (Map<String, String>)hashMap, l2);
        y.f("RenderProcessGoneHandlingWebViewClient", "onRenderProcessGone() handled");
        return true;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }
}

