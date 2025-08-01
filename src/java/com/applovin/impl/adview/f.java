/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebView
 *  android.webkit.WebViewRenderProcess
 *  android.webkit.WebViewRenderProcessClient
 *  com.applovin.impl.sdk.AppLovinAdBase
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.d.b
 *  com.applovin.impl.sdk.d.c
 *  com.applovin.impl.sdk.d.c$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.y
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.adview.d;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.d.b;
import com.applovin.impl.sdk.d.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;

class f {
    private final o a;
    private final WebViewRenderProcessClient b = new WebViewRenderProcessClient(){

        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        }

        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            if (webView instanceof d) {
                e e2 = ((d)webView).getCurrentAd();
                f.this.a.T().a((AppLovinAdBase)e2).a(b.C).a();
                f.this.a.F();
                if (y.a()) {
                    y y2 = f.this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("WebView render process unresponsive for ad: ");
                    stringBuilder.append((Object)e2);
                    y2.e("AdWebViewRenderProcessClient", stringBuilder.toString());
                }
            }
        }
    };

    f(o o2) {
        this.a = o2;
    }

    WebViewRenderProcessClient a() {
        return this.b;
    }

}

