/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.ValueCallback
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinPostbackListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ae
extends ab {
    private final o a;
    private final y b;
    private WebView c;
    private final Set<WebView> d = Collections.synchronizedSet((Set)new HashSet());

    public ae(o o2) {
        this.a = o2;
        this.b = o2.F();
    }

    private void a(final WebView webView) {
        if (webView != null && this.d.remove((Object)webView)) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    webView.destroy();
                }
            });
        }
    }

    private WebView b(String string2) {
        w.j();
        WebView webView = w.a((Context)o.au(), (String)"web tracker");
        if (webView == null) {
            return null;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient((WebViewClient)this);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<html><head><link rel=\"icon\" href=\"data:,\">");
        stringBuilder.append(string2);
        stringBuilder.append("</head><body></body></html>");
        AppLovinNetworkBridge.webviewLoadData((WebView)webView, (String)stringBuilder.toString(), (String)"text/html", (String)"UTF-8");
        return webView;
    }

    public void a(final l l2, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                String string2 = StringUtils.appendQueryParameters(l2.a(), l2.c(), (Boolean)ae.this.a.a(b.dM));
                if (ae.this.c == null) {
                    ae ae2 = ae.this;
                    ae2.c = ae2.b("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>");
                    if (ae.this.c == null) {
                        ae.this.b;
                        if (y.a()) {
                            ae.this.b.e("WebTrackerManager", "Failed to fire postback since web view could not be created");
                        }
                        appLovinPostbackListener.onPostbackFailure(string2, -1);
                        return;
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("al_firePostback('");
                stringBuilder.append(string2);
                stringBuilder.append("')");
                String string3 = stringBuilder.toString();
                if (h.c()) {
                    ae.this.c.evaluateJavascript(string3, null);
                } else {
                    WebView webView = ae.this.c;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("javascript:");
                    stringBuilder2.append(string3);
                    AppLovinNetworkBridge.webviewLoadUrl((WebView)webView, (String)stringBuilder2.toString());
                }
                appLovinPostbackListener.onPostbackSuccess(string2);
            }
        });
    }

    public void a(final String string2) {
        if (!AppLovinSdkUtils.isValidString((String)string2)) {
            if (y.a()) {
                this.b.e("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
            return;
        }
        if (!string2.startsWith("<script")) {
            if (y.a()) {
                this.b.e("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
            }
            return;
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                final WebView webView = ae.this.b(string2);
                if (webView == null) {
                    ae.this.b;
                    if (y.a()) {
                        ae.this.b.e("WebTrackerManager", "Failed to fire tracker since web view could not be created");
                    }
                    return;
                }
                ae.this.d.add((Object)webView);
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                    public void run() {
                        ae.this.a(webView);
                    }
                }, (long)((Integer)ae.this.a.a(b.dp)).intValue());
            }

        });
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
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == this.c) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    ae.this.c.destroy();
                    ae.this.c = null;
                }
            });
        } else {
            this.a(webView);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }

}

