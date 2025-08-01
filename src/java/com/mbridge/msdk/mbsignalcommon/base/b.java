/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.http.SslError
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.mbsignalcommon.base;

import android.net.http.SslError;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.base.a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.d;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

public class b
extends WebViewClient {
    private a a;
    private d b;

    public final void a(a a2) {
        this.a = a2;
    }

    public final void a(d d2) {
        this.b = d2;
    }

    public final a b() {
        return this.a;
    }

    public void onLoadResource(WebView webView, String string) {
        super.onLoadResource(webView, string);
        CreativeInfoManager.onResourceLoaded((String)"com.mintegral.msdk", (WebView)webView, (String)string);
    }

    public void onPageFinished(WebView webView, String string) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/mbsignalcommon/base/b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished((String)"com.mintegral.msdk", (WebView)webView, (String)string);
        this.safedk_b_onPageFinished_d6339d7aa13731306daf8ed1861b283b(webView, string);
    }

    public void onReceivedError(WebView webView, int n2, String string, String string2) {
        super.onReceivedError(webView, n2, string, string2);
        d d2 = this.b;
        if (d2 != null) {
            d2.a(webView, n2, string, string2);
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        d d2 = this.b;
        if (d2 != null) {
            d2.a(webView, sslErrorHandler, sslError);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public boolean onRenderProcessGone(WebView var1_1, RenderProcessGoneDetail var2_2) {
        aa.d("BaseWebViewClient", "WebView called onRenderProcessGone");
        if (var1_1 == null) ** GOTO lbl11
        try {
            var5_3 = (ViewGroup)var1_1.getParent();
            if (var5_3 != null) {
                var5_3.removeView((View)var1_1);
            }
            if (var1_1 instanceof WindVaneWebView) {
                ((WindVaneWebView)var1_1).release();
            } else {
                var1_1.destroy();
            }
lbl11: // 3 sources:
            if ((var4_4 = this.b) == null) return true;
            var4_4.a(var1_1);
            return true;
        }
        catch (Throwable var3_5) {
            aa.d("BaseWebViewClient", var3_5.getMessage());
            return super.onRenderProcessGone(var1_1, var2_2);
        }
    }

    public void safedk_b_onPageFinished_d6339d7aa13731306daf8ed1861b283b(WebView webView, String string) {
        super.onPageFinished(webView, string);
        d d2 = this.b;
        if (d2 != null) {
            d2.a(webView, string);
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.mintegral.msdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
        return CreativeInfoManager.onWebViewResponse((String)"com.mintegral.msdk", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String string) {
        a a2 = this.a;
        if (a2 != null && a2.a(string)) {
            return true;
        }
        d d2 = this.b;
        if (d2 != null) {
            d2.b(webView, string);
        }
        return super.shouldOverrideUrlLoading(webView, string);
    }
}

