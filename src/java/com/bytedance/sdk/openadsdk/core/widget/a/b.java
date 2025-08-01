/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.MutableContextWrapper
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$LayoutAlgorithm
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bytedance.sdk.component.adexpress.d.b
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.core.widget.a.a
 *  com.bytedance.sdk.openadsdk.core.widget.a.c
 *  com.bytedance.sdk.openadsdk.utils.l
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.openadsdk.core.widget.a;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.adexpress.d.e;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.a.a;
import com.bytedance.sdk.openadsdk.core.widget.a.c;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.l;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.util.concurrent.atomic.AtomicInteger;

public class b
implements a {
    private static volatile b c;
    x a;
    private SSWebView b;
    private AtomicInteger d = new AtomicInteger(o.d().Z());

    private void a(SSWebView sSWebView) {
        if (sSWebView != null) {
            if (sSWebView.getWebView() == null) {
                return;
            }
            try {
                c.a((Context)o.a()).a(false).a(sSWebView.getWebView());
                sSWebView.setVerticalScrollBarEnabled(false);
                sSWebView.setHorizontalScrollBarEnabled(false);
                sSWebView.a(true);
                sSWebView.j();
                sSWebView.setUserAgentString(l.a((WebView)sSWebView.getWebView(), (int)5509));
                if (Build.VERSION.SDK_INT >= 21) {
                    sSWebView.setMixedContentMode(0);
                }
                sSWebView.setJavaScriptEnabled(true);
                sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
                sSWebView.setDomStorageEnabled(true);
                sSWebView.setDatabaseEnabled(true);
                sSWebView.setAppCacheEnabled(true);
                sSWebView.setAllowFileAccess(false);
                sSWebView.setSupportZoom(true);
                sSWebView.setBuiltInZoomControls(true);
                sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                sSWebView.setUseWideViewPort(true);
                return;
            }
            catch (Exception exception) {
                com.bytedance.sdk.component.utils.l.e("PreLoadWebView", exception.toString());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b b() {
        if (c != null) return c;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (c != null) return c;
            c = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return c;
        }
    }

    public void a() {
        e.a().a(this.b);
        Object[] arrobject = new Object[]{"preload finish", this.d.get()};
        com.bytedance.sdk.component.utils.l.a("PreLoadWebView", arrobject);
        this.d.decrementAndGet();
        if (this.d.get() != 0) {
            this.c();
        }
    }

    public void c() {
        x x2;
        SSWebView sSWebView;
        Object[] arrobject = new Object[]{"preload start", this.d.get()};
        com.bytedance.sdk.component.utils.l.a("PreLoadWebView", arrobject);
        String string = com.bytedance.sdk.component.adexpress.a.b.a.e();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        try {
            this.b = sSWebView = new SSWebView((Context)new MutableContextWrapper(o.a()));
        }
        catch (Exception exception) {}
        if (sSWebView.getWebView() == null) {
            return;
        }
        this.b.setWebViewClient(new WebViewClient(){

            public void onLoadResource(WebView webView, String string) {
                super.onLoadResource(webView, string);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public void onPageFinished(WebView webView, String string) {
                super.onPageFinished(webView, string);
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return true;
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
            }
        });
        this.a(this.b);
        Uri uri = Uri.parse((String)string).buildUpon().appendQueryParameter("isPreLoad", "1").build();
        this.a = x2 = new x(o.a());
        x2.b(this.b).a(this).a(this.b);
        if (Build.VERSION.SDK_INT >= 17) {
            e.a().a(this.b, (com.bytedance.sdk.component.adexpress.d.b)this.a);
        }
        this.b.a_(uri.toString());
    }

}

