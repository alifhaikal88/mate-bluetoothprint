/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.ValueCallback
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.mbridge.msdk.c.b.a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.mbsignalcommon.base.BaseWebView
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.List
 */
package com.mbridge.msdk.mbbanner.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

public final class a
extends com.mbridge.msdk.mbsignalcommon.base.b {
    String a;
    List<CampaignEx> b;
    com.mbridge.msdk.mbbanner.common.b.a c;
    private final String d = "BannerWebViewClient";

    public a(String string2, List<CampaignEx> list, com.mbridge.msdk.mbbanner.common.b.a a2) {
        this.a = string2;
        this.b = list;
        this.c = a2;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    @Override
    public void onLoadResource(WebView webView, String string2) {
        super.onLoadResource(webView, string2);
        CreativeInfoManager.onResourceLoaded((String)"com.mintegral.msdk", (WebView)webView, (String)string2);
    }

    @Override
    public void onPageFinished(WebView webView, String string2) {
        super.onPageFinished(webView, string2);
        CreativeInfoManager.onWebViewPageFinished((String)"com.mintegral.msdk", (WebView)webView, (String)string2);
    }

    public final void onPageStarted(WebView webView, String string2, Bitmap bitmap) {
        super.onPageStarted(webView, string2, bitmap);
        try {
            StringBuilder stringBuilder = new StringBuilder("javascript:");
            stringBuilder.append(com.mbridge.msdk.c.b.a.a().b());
            if (Build.VERSION.SDK_INT <= 19) {
                MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)stringBuilder.toString());
                return;
            }
            webView.evaluateJavascript(stringBuilder.toString(), (ValueCallback)new ValueCallback<String>(){});
            return;
        }
        catch (Throwable throwable) {
            aa.b("BannerWebViewClient", "onPageStarted", throwable);
            return;
        }
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.mintegral.msdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
        return CreativeInfoManager.onWebViewResponse((String)"com.mintegral.msdk", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String string2) {
        block7 : {
            block6 : {
                block5 : {
                    try {
                        BaseWebView baseWebView = (BaseWebView)webView;
                        if (System.currentTimeMillis() - baseWebView.lastTouchTime <= (long)com.mbridge.msdk.click.b.a.c || !com.mbridge.msdk.click.b.a.a((CampaignEx)this.b.get(0), baseWebView.getUrl(), com.mbridge.msdk.click.b.a.b)) break block5;
                        return false;
                    }
                    catch (Throwable throwable) {
                        aa.b("BannerWebViewClient", "shouldOverrideUrlLoading", throwable);
                        return false;
                    }
                }
                if (this.b.size() <= 1) break block6;
                a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(b.d().g(), new Intent("android.intent.action.VIEW", Uri.parse((String)string2)));
                string2 = null;
            }
            com.mbridge.msdk.mbbanner.common.b.a a2 = this.c;
            if (a2 == null) break block7;
            a2.a(false, string2);
        }
        return true;
    }

}

