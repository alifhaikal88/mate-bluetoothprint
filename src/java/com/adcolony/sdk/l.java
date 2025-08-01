/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.e1
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.adcolony.sdk;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class l
extends j {
    public static final f G = new f(null);
    public static boolean H;

    private l(Context context, h0 h02) {
        super(context, 1, h02);
    }

    public /* synthetic */ l(Context context, h0 h02, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, h02);
    }

    @JvmStatic
    public static final l b(Context context, h0 h02) {
        return G.a(context, h02);
    }

    protected /* synthetic */ boolean a(f1 f12, String string2) {
        if (!b1.super.a(f12, string2)) {
            new e0.a().a("Unable to communicate with controller, disabling AdColony.").a(e0.h);
            AdColony.disable();
        }
        return true;
    }

    protected /* synthetic */ String c(f1 f12) {
        if (H) {
            return "android_asset/ADCController.js";
        }
        return c1.super.c(f12);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.jirbo.adcolony", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new b();
    }

    @Override
    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new c();
    }

    @Override
    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new d();
    }

    @Override
    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new e();
    }

    @Override
    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new a();
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    private final class a
    extends j.a {
        @Override
        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        @Override
        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_l$a_onPageFinished_d2c48e34f7049239ad569ffa52725f5c(webView, string2);
        }

        public void safedk_l$a_onPageFinished_d2c48e34f7049239ad569ffa52725f5c(WebView webView, String string2) {
            new g().a();
            super.onPageFinished(webView, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    private final class b
    extends j.b {
        @Override
        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        @Override
        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_l$b_onPageFinished_d2597c64a947ee59437adf384a15a2e2(webView, string2);
        }

        public void safedk_l$b_onPageFinished_d2597c64a947ee59437adf384a15a2e2(WebView webView, String string2) {
            new g().a();
            super.onPageFinished(webView, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    private final class c
    extends j.c {
        @Override
        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        @Override
        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_l$c_onPageFinished_79020b79c988678f325604dbb19029ca(webView, string2);
        }

        public void safedk_l$c_onPageFinished_79020b79c988678f325604dbb19029ca(WebView webView, String string2) {
            new g().a();
            super.onPageFinished(webView, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    private final class d
    extends j.d {
        @Override
        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        @Override
        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$d;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_l$d_onPageFinished_f9b73c93986e0b214790c6c27b066e42(webView, string2);
        }

        public void safedk_l$d_onPageFinished_f9b73c93986e0b214790c6c27b066e42(WebView webView, String string2) {
            new g().a();
            super.onPageFinished(webView, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    private final class e
    extends j.e {
        @Override
        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        @Override
        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l$e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_l$e_onPageFinished_d5ecf758fa8b837c0c6445e7f4010c01(webView, string2);
        }

        public void safedk_l$e_onPageFinished_d5ecf758fa8b837c0c6445e7f4010c01(WebView webView, String string2) {
            new g().a();
            super.onPageFinished(webView, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    public static final class f {
        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final l a(Context context, h0 h02) {
            l l2 = new l(context, h02, null);
            l2.i();
            return l2;
        }
    }

    private final class g {
        public final void a() {
            if (!l.this.getModuleInitialized()) {
                e1 e12 = new e1();
                for (AdColonyInterstitial adColonyInterstitial : com.adcolony.sdk.a.b().c().g()) {
                    f1 f12 = new f1();
                    c0.a((f1)f12, (String)"ad_session_id", (String)adColonyInterstitial.b());
                    c0.a((f1)f12, (String)"ad_id", (String)adColonyInterstitial.a());
                    c0.a((f1)f12, (String)"zone_id", (String)adColonyInterstitial.getZoneID());
                    c0.a((f1)f12, (String)"ad_request_id", (String)adColonyInterstitial.g());
                    e12.a(f12);
                }
                c0.a((f1)((b1)((Object)l.this)).getInfo(), (String)"ads_to_restore", (e1)e12);
            }
        }
    }

}

