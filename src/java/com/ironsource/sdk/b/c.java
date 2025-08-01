/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.ironsource.sdk.c.f
 *  com.ironsource.sdk.c.f$a
 *  com.ironsource.sdk.utils.Logger
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.sdk.b;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;

public class c
extends WebViewClient {
    private static final String b = "c";
    private final f.a a;

    public c(f.a a2) {
        this.a = a2;
    }

    private static String a(String string2, String string3) {
        StringBuilder stringBuilder = new StringBuilder("ISNAdViewWebClient | External Adunit failed to load.");
        stringBuilder.append(string2);
        stringBuilder.append(" Status code: ");
        stringBuilder.append(string3);
        return stringBuilder.toString();
    }

    public void onLoadResource(WebView webView, String string2) {
        super.onLoadResource(webView, string2);
        CreativeInfoManager.onResourceLoaded((String)"com.supersonicads", (WebView)webView, (String)string2);
    }

    public void onPageFinished(WebView webView, String string2) {
        super.onPageFinished(webView, string2);
        CreativeInfoManager.onWebViewPageFinished((String)"com.supersonicads", (WebView)webView, (String)string2);
    }

    public void onReceivedError(WebView webView, int n2, String string2, String string3) {
        try {
            String string4 = c.a("onReceivedError", String.valueOf((int)n2));
            this.a.a(string4);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        super.onReceivedError(webView, n2, string2, string3);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            String string2 = c.a("onReceivedErrorM", String.valueOf((int)webResourceError.getErrorCode()));
            this.a.a(string2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String string2 = "";
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                string2 = String.valueOf((int)webResourceResponse.getStatusCode());
            }
            String string3 = c.a("onReceivedHttpError", string2);
            this.a.a(string3);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            String string2 = b;
            StringBuilder stringBuilder = new StringBuilder("Chromium process crashed - detail.didCrash():");
            stringBuilder.append(renderProcessGoneDetail.didCrash());
            Logger.e((String)string2, (String)stringBuilder.toString());
            String string3 = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            this.a.b(string3);
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return true;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.supersonicads", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.supersonicads", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }
}

