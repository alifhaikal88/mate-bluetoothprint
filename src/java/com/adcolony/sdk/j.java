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
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.c1$c
 *  com.adcolony.sdk.c1$d
 *  com.adcolony.sdk.c1$e
 *  com.adcolony.sdk.c1$f
 *  com.adcolony.sdk.c1$g
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.adcolony.sdk;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.l;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class j
extends c1 {
    public static final f F = new f(null);

    protected j(Context context, int n2, h0 h02) {
        super(context, n2, h02);
    }

    @JvmStatic
    public static final j a(Context context, h0 h02) {
        return F.a(context, h02);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.jirbo.adcolony", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new b();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new c();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new d();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new e();
    }

    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new a();
    }

    protected /* synthetic */ void i() {
        h0 h02 = ((b1)((Object)this)).getMessage();
        f1 f12 = h02 == null ? null : h02.a();
        if (f12 == null) {
            f12 = c0.b();
        }
        ((b1)((Object)this)).setMraidFilepath(c0.h((f1)f12, (String)"mraid_filepath"));
        ((b1)((Object)this)).setBaseUrl(c0.h((f1)f12, (String)"base_url"));
        this.setIab(c0.f((f1)f12, (String)"iab"));
        ((b1)((Object)this)).setInfo(c0.f((f1)f12, (String)"info"));
        ((b1)((Object)this)).setAdSessionId(c0.h((f1)f12, (String)"ad_session_id"));
        ((b1)((Object)this)).setMUrl(this.d(f12));
        super.i();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected /* synthetic */ void setBounds(h0 h02) {
        b1.super.setBounds(h02);
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"success", (boolean)true);
        c0.b((f1)f12, (String)"id", (int)this.getModuleId());
        h02.a(f12).c();
    }

    protected /* synthetic */ void setVisible(h0 h02) {
        b1.super.setVisible(h02);
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"success", (boolean)true);
        c0.b((f1)f12, (String)"id", (int)this.getModuleId());
        h02.a(f12).c();
    }

    protected class a
    extends c1.c {
        public a() {
            super((c1)j.this);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/j$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_j$a_onPageFinished_4680445f51efc15a9dfca3d7db0ba439(webView, string2);
        }

        public void safedk_j$a_onPageFinished_4680445f51efc15a9dfca3d7db0ba439(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            new g().a();
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    protected class b
    extends c1.d {
        public b() {
            super((c1)j.this);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/j$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_j$b_onPageFinished_8e6333890f85e3d369647d566c5f4e2d(webView, string2);
        }

        public void safedk_j$b_onPageFinished_8e6333890f85e3d369647d566c5f4e2d(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            new g().a();
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    protected class c
    extends c1.e {
        public c() {
            super((c1)j.this);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/j$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_j$c_onPageFinished_df5925373c77328ce45a8c4c3c53804a(webView, string2);
        }

        public void safedk_j$c_onPageFinished_df5925373c77328ce45a8c4c3c53804a(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            new g().a();
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    protected class d
    extends c1.f {
        public d() {
            super((c1)j.this);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/j$d;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_j$d_onPageFinished_89575704d0e561d30be28c9c4b795be2(webView, string2);
        }

        public void safedk_j$d_onPageFinished_89575704d0e561d30be28c9c4b795be2(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            new g().a();
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }
    }

    protected class e
    extends c1.g {
        public e() {
            super((c1)j.this);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/j$e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string2);
            this.safedk_j$e_onPageFinished_08730707c7c7e937de2d01674f0cebb1(webView, string2);
        }

        public void safedk_j$e_onPageFinished_08730707c7c7e937de2d01674f0cebb1(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            new g().a();
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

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
        public final j a(Context context, h0 h02) {
            int n2 = com.adcolony.sdk.a.b().r().e();
            j j2 = Intrinsics.areEqual((Object)c0.h((f1)h02.a(), (String)"type"), (Object)"aurora") ? new com.adcolony.sdk.e(context, n2, h02) : new j(context, n2, h02);
            j2.i();
            return j2;
        }
    }

    private final class g {
        public final void a() {
            if (!(j.this instanceof l)) {
                f1 f12 = c0.b();
                j j2 = j.this;
                c0.b((f1)f12, (String)"success", (boolean)true);
                c0.b((f1)f12, (String)"id", (int)j2.getModuleId());
                h0 h02 = ((b1)((Object)j.this)).getMessage();
                if (h02 == null) {
                    return;
                }
                h0 h03 = h02.a(f12);
                if (h03 == null) {
                    return;
                }
                h03.c();
            }
        }
    }

}

