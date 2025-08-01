/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.h
 *  com.applovin.impl.mediation.h$a
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.impl.adview.e;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class t
extends d
implements h.a {
    private final com.applovin.impl.sdk.ad.a a;
    private AppLovinAdLoadListener b;
    private com.applovin.impl.adview.d c;

    public t(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskProcessJavaScriptTagAd", o2);
        this.a = new com.applovin.impl.sdk.ad.a(jSONObject, jSONObject2, b2, o2);
        this.b = appLovinAdLoadListener;
        o2.ao().a((h.a)this);
    }

    public void a(com.applovin.impl.mediation.a.a a2) {
        if (a2.j().equalsIgnoreCase(this.a.Q())) {
            this.f.ao().b((h.a)this);
            AppLovinAdLoadListener appLovinAdLoadListener = this.b;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived((AppLovinAd)this.a);
                this.b = null;
            }
        }
    }

    public void run() {
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rendering AppLovin ad #");
            stringBuilder.append(this.a.getAdIdNumber());
            y2.b(string2, stringBuilder.toString());
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                try {
                    t t2 = t.this;
                    t t3 = t.this;
                    t2.c = new com.applovin.impl.adview.d(t3.new a(t3.f), t.this.f, t.this.f());
                }
                catch (Throwable throwable) {
                    t.this.f.ao().b((h.a)t.this);
                    if (y.a()) {
                        t.this.h.b(t.this.g, "Failed to initialize WebView", throwable);
                    }
                    if (t.this.b != null) {
                        t.this.b.failedToReceiveAd(-1);
                        t.this.b = null;
                    }
                    return;
                }
                AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)t.this.c, (String)t.this.a.aB(), (String)t.this.a.b(), (String)"text/html", null, (String)"");
            }
        });
    }

    private class a
    extends e {
        private a(o o2) {
            super(null, o2);
        }

        private boolean a(String string2, b<String> b2) {
            Iterator iterator = t.this.f.b(b2).iterator();
            while (iterator.hasNext()) {
                if (!((String)iterator.next()).equalsIgnoreCase(string2)) continue;
                return true;
            }
            return false;
        }

        @Override
        protected boolean a(WebView webView, String string2) {
            if (y.a()) {
                y y2 = t.this.h;
                String string3 = t.this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Processing click on ad URL \"");
                stringBuilder.append(string2);
                stringBuilder.append("\"");
                y2.c(string3, stringBuilder.toString());
            }
            if (string2 != null && webView instanceof com.applovin.impl.adview.d) {
                Uri uri = Uri.parse((String)string2);
                String string4 = uri.getScheme();
                String string5 = uri.getHost();
                if (this.a(string4, (b<String>)b.cs)) {
                    if (this.a(string5, (b<String>)b.ct)) {
                        if (y.a()) {
                            t.this.h.b(t.this.g, "Ad load succeeded");
                        }
                        if (t.this.b != null) {
                            t.this.b.adReceived((AppLovinAd)t.this.a);
                            t.this.b = null;
                        }
                    } else if (this.a(string5, (b<String>)b.cu)) {
                        if (y.a()) {
                            t.this.h.b(t.this.g, "Ad load failed");
                        }
                        if (t.this.b != null) {
                            t.this.b.failedToReceiveAd(204);
                            t.this.b = null;
                        }
                    } else if (y.a()) {
                        t.this.h.e(t.this.g, "Unrecognized webview event");
                    }
                }
            }
            return true;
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
    }

}

