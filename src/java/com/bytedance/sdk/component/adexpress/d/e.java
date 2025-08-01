/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.MutableContextWrapper
 *  android.text.TextUtils
 *  android.webkit.DownloadListener
 *  android.webkit.WebChromeClient
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$LayoutAlgorithm
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.component.adexpress.d;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.a.z;
import com.bytedance.sdk.component.adexpress.a.a.a;
import com.bytedance.sdk.component.adexpress.d.b;
import com.bytedance.sdk.component.adexpress.d.c;
import com.bytedance.sdk.component.adexpress.d.d;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class e {
    private static final byte[] d = new byte[0];
    private static int e = 10;
    private static volatile e g;
    private List<SSWebView> a = new ArrayList();
    private Map<Integer, c> b = new HashMap();
    private Map<Integer, d> c = new HashMap();
    private final AtomicBoolean f = new AtomicBoolean(false);

    private e() {
        com.bytedance.sdk.component.adexpress.a.a.c c2 = a.a().c();
        if (c2 != null) {
            e = c2.j();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a() {
        if (g != null) return g;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (g != null) return g;
            g = new e();
            // ** MonitorExit[var1] (shouldn't be in output)
            return g;
        }
    }

    private void e(SSWebView sSWebView) {
        sSWebView.removeAllViews();
        sSWebView.c();
        sSWebView.setWebChromeClient(null);
        sSWebView.setWebViewClient(null);
        sSWebView.setDownloadListener(null);
        sSWebView.setJavaScriptEnabled(true);
        sSWebView.setAppCacheEnabled(false);
        sSWebView.setSupportZoom(false);
        sSWebView.setUseWideViewPort(true);
        sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
        sSWebView.setDomStorageEnabled(true);
        sSWebView.setBuiltInZoomControls(false);
        sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        sSWebView.setLoadWithOverviewMode(false);
        sSWebView.setDefaultTextEncodingName("UTF-8");
        sSWebView.setDefaultFontSize(16);
    }

    public SSWebView a(Context context, String string2) {
        if (this.c() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.c.c.a(string2) && this.c() <= 1) {
            Object[] arrobject = new Object[]{"get WebView from pool; but ad type is does not meet the requirement ", this.c()};
            l.a("WebViewPool", arrobject);
            return null;
        }
        SSWebView sSWebView = (SSWebView)((Object)this.a.remove(0));
        if (sSWebView == null) {
            return null;
        }
        try {
            ((MutableContextWrapper)sSWebView.getContext()).setBaseContext(context);
            sSWebView.setRecycler(false);
            Object[] arrobject = new Object[]{"get WebView from pool; current available count: ", this.c()};
            l.a("WebViewPool", arrobject);
            return sSWebView;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[]{"get WebView from pool exception; current available count: ", this.c()};
            l.a("WebViewPool", arrobject);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2) {
        byte[] arrby;
        byte[] arrby2 = arrby = d;
        synchronized (arrby2) {
            e = n2;
            return;
        }
    }

    public void a(WebView webView, z z2, String string2) {
        if (webView != null && z2 != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            d d2 = (d)this.c.get((Object)webView.hashCode());
            if (d2 != null) {
                d2.a(z2);
            } else {
                d2 = new d(z2);
                this.c.put((Object)webView.hashCode(), (Object)d2);
            }
            webView.addJavascriptInterface((Object)d2, string2);
        }
    }

    public void a(WebView webView, String string2) {
        if (webView != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            d d2 = (d)this.c.get((Object)webView.hashCode());
            if (d2 != null) {
                d2.a(null);
            }
            webView.removeJavascriptInterface(string2);
        }
    }

    public void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        this.e(sSWebView);
        sSWebView.b_("SDK_INJECT_GLOBAL");
        this.d(sSWebView);
        this.b(sSWebView);
    }

    public void a(SSWebView sSWebView, b b2) {
        if (sSWebView != null) {
            if (b2 == null) {
                return;
            }
            c c2 = (c)this.b.get((Object)sSWebView.hashCode());
            if (c2 != null) {
                c2.a(b2);
            } else {
                c2 = new c(b2);
                this.b.put((Object)sSWebView.hashCode(), (Object)c2);
            }
            sSWebView.a(c2, "SDK_INJECT_GLOBAL");
        }
    }

    public void b() {
        for (SSWebView sSWebView : this.a) {
            if (sSWebView == null) continue;
            sSWebView.l();
        }
        this.a.clear();
    }

    public void b(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.a.size() >= e) {
            l.b("WebViewPool", "WebView pool is full\uff0cdestroy webview");
            sSWebView.l();
            return;
        }
        if (!this.a.contains((Object)sSWebView)) {
            try {
                ((MutableContextWrapper)sSWebView.getContext()).setBaseContext(com.bytedance.sdk.component.adexpress.d.a());
                sSWebView.setRecycler(true);
                this.a.add((Object)sSWebView);
                Object[] arrobject = new Object[]{"recycle WebView\uff0ccurrent available count: ", this.c()};
                l.a("WebViewPool", arrobject);
                return;
            }
            catch (Exception exception) {
                Object[] arrobject = new Object[]{"recycle WebView fail\uff0ccurrent available count: ", this.c(), "exception is ", exception.getMessage()};
                l.a("WebViewPool", arrobject);
            }
        }
    }

    public int c() {
        return this.a.size();
    }

    public boolean c(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        l.b("WebViewPool", "WebView render fail and abandon");
        sSWebView.l();
        return true;
    }

    public int d() {
        return this.a.size();
    }

    public void d(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        c c2 = (c)this.b.get((Object)sSWebView.hashCode());
        if (c2 != null) {
            c2.a(null);
        }
        sSWebView.b_("SDK_INJECT_GLOBAL");
    }
}

