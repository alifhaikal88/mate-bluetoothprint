/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.http.SslError
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.webkit.JsPromptResult
 *  android.webkit.JsResult
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.mbridge.msdk.click;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class h {
    public static long a = 0L;
    private static final String d = "h";
    boolean b;
    boolean c;
    private int e = 15000;
    private int f = 3000;
    private Handler g = new Handler(Looper.getMainLooper());
    private c h;
    private a i;
    private String j;
    private String k;
    private WebView l;
    private boolean m;
    private String n;
    private int o;
    private boolean p = false;
    private boolean q;
    private final Runnable r = new Runnable(){

        public final void run() {
            h.this.p = true;
            h.this.o = 1;
            h.m(h.this);
        }
    };
    private final Runnable s = new Runnable(){

        public final void run() {
            h.this.p = true;
            h.this.o = 2;
            h.m(h.this);
        }
    };

    public h() {
        c c2;
        this.h = c2 = d.a().b(b.d().h());
        if (c2 == null) {
            this.h = d.a().b();
        }
        this.m = this.h.V();
        this.e = (int)this.h.aa();
        this.f = (int)this.h.aa();
    }

    private void a(final Context context, final String string, final String string2) {
        WebView webView;
        this.l = webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        this.l.getSettings().setCacheMode(2);
        this.l.getSettings().setLoadsImagesAutomatically(false);
        this.l.setWebViewClient(new WebViewClient(){

            public void onLoadResource(WebView webView, String string3) {
                super.onLoadResource(webView, string3);
                CreativeInfoManager.onResourceLoaded((String)"com.mintegral.msdk", (WebView)webView, (String)string3);
            }

            public final void onPageFinished(WebView webView, String string3) {
                Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/click/h$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.mintegral.msdk", (WebView)webView, (String)string3);
                this.safedk_h$2_onPageFinished_881d0a771615e0fdd841c25008640441(webView, string3);
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public final void onPageStarted(WebView webView, String string4, Bitmap bitmap) {
                try {
                    String string22;
                    MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)"javascript:window.navigator.vibrate([]);");
                    if (h.this.q) {
                        h.this.o = 0;
                        h.c(h.this);
                        return;
                    }
                    h.this.c = false;
                    if (webView.getTag() == null) {
                        webView.setTag((Object)"has_first_started");
                    } else {
                        h.this.b = true;
                    }
                    String string3 = string22 = d;
                    // MONITORENTER : string3
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
                h.this.j = string4;
                if (h.this.i != null && h.this.i.a(string4)) {
                    h.this.q = true;
                    h.c(h.this);
                    return;
                }
                h.e(h.this);
                // MONITOREXIT : string3
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public final void onReceivedError(WebView webView, int n2, String string5, String string22) {
                String string3;
                String string4 = string3 = d;
                // MONITORENTER : string4
                h.this.q = true;
                h.this.b();
                h.c(h.this);
                // MONITOREXIT : string4
                if (h.this.i == null) return;
                h.this.i.a(n2, webView.getUrl(), string5, h.this.n);
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                try {
                    if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                        sslErrorHandler.cancel();
                    }
                    if (TextUtils.isEmpty((CharSequence)string2)) return;
                    if (TextUtils.isEmpty((CharSequence)string)) return;
                    new p(context).a(string, string2, webView.getUrl());
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }

            public void safedk_h$2_onPageFinished_881d0a771615e0fdd841c25008640441(WebView webView, String string3) {
                super.onPageFinished(webView, string3);
                try {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)"javascript:window.navigator.vibrate([]);");
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.mintegral.msdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string3) {
                return CreativeInfoManager.onWebViewResponse((String)"com.mintegral.msdk", (String)string3, (WebResourceResponse)super.shouldInterceptRequest(webView, string3));
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public final boolean shouldOverrideUrlLoading(WebView webView, String string4) {
                String string22;
                String string3 = string22 = d;
                // MONITORENTER : string3
                h.this.c = true;
                h.this.d();
                if (h.this.q) {
                    h.this.c();
                    h.c(h.this);
                    // MONITOREXIT : string3
                    return true;
                }
                h.this.j = string4;
                if (h.this.i != null && h.this.i.b(string4)) {
                    h.this.q = true;
                    h.this.c();
                    h.c(h.this);
                    // MONITOREXIT : string3
                    return true;
                }
                // MONITOREXIT : string3
                if (!h.this.m) {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)h.this.l, (String)string4);
                    return true;
                }
                HashMap hashMap = new HashMap();
                if (h.this.l.getUrl() != null) {
                    hashMap.put((Object)"Referer", (Object)h.this.l.getUrl());
                }
                MintegralNetworkBridge.webviewLoadUrl((WebView)h.this.l, (String)string4, (Map)hashMap);
                return true;
            }
        });
        WebChromeClient webChromeClient = new WebChromeClient(){

            public final boolean onJsAlert(WebView webView, String string, String string2, JsResult jsResult) {
                return true;
            }

            public final boolean onJsConfirm(WebView webView, String string, String string2, JsResult jsResult) {
                return true;
            }

            public final boolean onJsPrompt(WebView webView, String string, String string2, String string3, JsPromptResult jsPromptResult) {
                return true;
            }

            public final void onProgressChanged(WebView webView, int n2) {
                if (n2 == 100) {
                    try {
                        MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)"javascript:window.navigator.vibrate([]);");
                        if (!h.this.q && !h.this.c) {
                            h.l(h.this);
                        }
                        if (h.this.i != null) {
                            h.this.i.c(webView.getUrl());
                            return;
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
            }
        };
        this.l.setWebChromeClient(webChromeClient);
    }

    private void a(final String string, final String string2, final Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            this.a(string, string2, context, this.j);
            return;
        }
        this.g.post(new Runnable(){

            public final void run() {
                h h2 = h.this;
                h2.a(string, string2, context, h2.j);
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(String string, String string2, Context context, String string3) {
        try {
            this.a(context, string, string2);
            if (!TextUtils.isEmpty((CharSequence)this.k)) {
                this.l.getSettings().setDefaultTextEncodingName("utf-8");
                this.f = 2000;
                this.e = 2000;
                aa.b(d, this.k);
                MintegralNetworkBridge.webviewLoadDataWithBaseURL((WebView)this.l, (String)string3, (String)this.k, (String)"*/*", (String)"utf-8", (String)string3);
                return;
            }
            if (this.m) {
                HashMap hashMap = new HashMap();
                if (this.l.getUrl() != null) {
                    hashMap.put((Object)"Referer", (Object)this.l.getUrl());
                }
                MintegralNetworkBridge.webviewLoadUrl((WebView)this.l, (String)string3, (Map)hashMap);
                return;
            }
            MintegralNetworkBridge.webviewLoadUrl((WebView)this.l, (String)string3);
            return;
        }
        catch (Throwable throwable) {
            a a2 = this.i;
            if (a2 == null) return;
            try {
                a2.a(0, this.j, throwable.getMessage(), this.n);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return;
        }
    }

    private void b() {
        this.d();
        this.c();
    }

    private void c() {
        this.g.removeCallbacks(this.s);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void c(h h2) {
        String string;
        String string2 = string = d;
        synchronized (string2) {
            try {
                h2.b();
                a a2 = h2.i;
                if (a2 != null) {
                    a2.a(h2.j, h2.p, h2.n);
                }
            }
            catch (Throwable throwable) {
                aa.d(d, throwable.getMessage());
            }
            catch (Exception exception) {
                aa.d(d, exception.getMessage());
            }
            return;
        }
    }

    private void d() {
        this.g.removeCallbacks(this.r);
    }

    static /* synthetic */ void e(h h2) {
        h2.c();
        h2.g.postDelayed(h2.s, (long)h2.e);
    }

    static /* synthetic */ void l(h h2) {
        h2.d();
        h2.g.postDelayed(h2.r, (long)h2.f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void m(h h2) {
        String string;
        String string2 = string = d;
        synchronized (string2) {
            try {
                h2.b();
                h2.l.destroy();
                a a2 = h2.i;
                if (a2 != null) {
                    a2.a(h2.j, h2.p, h2.n);
                }
            }
            catch (Throwable throwable) {
                aa.d(d, throwable.getMessage());
            }
            catch (Exception exception) {
                aa.d(d, exception.getMessage());
            }
            return;
        }
    }

    public final void a(String string, String string2, Context context, String string3, a a2) {
        Objects.requireNonNull((Object)a2, (String)"OverrideUrlLoadingListener can not be null");
        this.j = string3;
        this.i = a2;
        this.a(string, string2, context);
    }

    public final void a(String string, String string2, Context context, String string3, String string4, a a2) {
        Objects.requireNonNull((Object)a2, (String)"OverrideUrlLoadingListener can not be null");
        this.k = string4;
        this.j = string3;
        this.i = a2;
        this.a(string, string2, context);
    }

    static interface a {
        public void a(int var1, String var2, String var3, String var4);

        public void a(String var1, boolean var2, String var3);

        public boolean a(String var1);

        public boolean b(String var1);

        public boolean c(String var1);
    }

}

