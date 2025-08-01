/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.bytedance.sdk.openadsdk.core.widget.a.e
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.a.b.a;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.a.b;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.f.d;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

public class h
extends e {
    private final q a;

    public h(Context context, x x2, q q2, j j2) {
        super(context, x2, q2.Y(), j2, false);
        this.a = q2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private WebResourceResponse a(WebView var1_1, String var2_2) {
        block2 : {
            if (TextUtils.isEmpty((CharSequence)var2_2)) {
                return null;
            }
            var3_3 = f.a(var2_2);
            var4_4 = f.a.d;
            var5_5 = null;
            if (var3_3 == var4_4) break block2;
            var6_6 = this.a.Q().iterator();
            do lbl-1000: // 3 sources:
            {
                var7_7 = var6_6.hasNext();
                var5_5 = null;
                if (!var7_7) break block2;
                var8_8 = (n)var6_6.next();
                if (TextUtils.isEmpty((CharSequence)var8_8.a()) || TextUtils.isEmpty((CharSequence)var2_2)) ** GOTO lbl-1000
                var9_9 = var8_8.a();
                if (!var9_9.startsWith("https")) continue;
                var9_9 = var9_9.replaceFirst("https", "http");
            } while (!(var10_10 = var2_2.startsWith("https") != false ? var2_2.replaceFirst("https", "http") : var2_2).equals((Object)var9_9));
            var5_5 = var8_8;
        }
        if (var3_3 == f.a.d) return this.a(var2_2, b.a(this.a, var2_2));
        if (var5_5 == null) return a.a(var2_2, var3_3, "");
        return this.a(var2_2, b.a(this.a, var2_2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private WebResourceResponse a(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        InputStream inputStream = d.a(string, string2);
        if (inputStream == null) return null;
        try {
            return new WebResourceResponse(f.a.d.a(), "utf-8", inputStream);
        }
        catch (Throwable throwable) {
            l.c("ExpressClient", "get image WebResourceResponse error", throwable);
        }
        return null;
    }

    private void a(long l2, long l3, String string, int n2) {
        if (this.f != null) {
            if (this.f.b() == null) {
                return;
            }
            f.a a2 = f.a(string);
            if (a2 == f.a.a) {
                this.f.b().a(string, l2, l3, n2);
                return;
            }
            if (a2 == f.a.c) {
                this.f.b().b(string, l2, l3, n2);
            }
        }
    }

    public void onLoadResource(WebView webView, String string) {
        super.onLoadResource(webView, string);
        CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
    }

    public void onPageFinished(WebView webView, String string) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/nativeexpress/h;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
        this.safedk_h_onPageFinished_bc341daea618153e0d56462a79153794(webView, string);
    }

    public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
        this.h = false;
        super.onPageStarted(webView, string, bitmap);
    }

    public void safedk_h_onPageFinished_bc341daea618153e0d56462a79153794(WebView webView, String string) {
        this.g = false;
        super.onPageFinished(webView, string);
    }

    public WebResourceResponse safedk_h_shouldInterceptRequest_09a6f9d5fcf86f84f8ad581c20585796(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            WebResourceResponse webResourceResponse = this.shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            return webResourceResponse;
        }
        catch (Throwable throwable) {
            l.c("ExpressClient", "shouldInterceptRequest error1", throwable);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public WebResourceResponse safedk_h_shouldInterceptRequest_7473eff97739a5905e8956ba2e9cca46(WebView webView, String string) {
        try {
            long l2 = System.currentTimeMillis();
            WebResourceResponse webResourceResponse = this.a(webView, string);
            long l3 = System.currentTimeMillis();
            int n2 = webResourceResponse != null ? 1 : 2;
            this.a(l2, l3, string, n2);
            if (webResourceResponse == null) return super.shouldInterceptRequest(webView, string);
            return webResourceResponse;
        }
        catch (Throwable throwable) {
            l.c("ExpressClient", "shouldInterceptRequest error2", throwable);
        }
        return super.shouldInterceptRequest(webView, string);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/nativeexpress/h;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)this.safedk_h_shouldInterceptRequest_09a6f9d5fcf86f84f8ad581c20585796(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/nativeexpress/h;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)this.safedk_h_shouldInterceptRequest_7473eff97739a5905e8956ba2e9cca46(webView, string));
    }
}

