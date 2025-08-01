/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.ConsoleMessage
 *  android.webkit.ConsoleMessage$MessageLevel
 *  android.webkit.JsResult
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.ValueCallback
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.adcolony.sdk.AdColonyAdView
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.a
 *  com.adcolony.sdk.b
 *  com.adcolony.sdk.c
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.i0
 *  com.adcolony.sdk.j
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.l0
 *  com.adcolony.sdk.z0
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AdColonyNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.io.ByteArrayInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Map
 *  java.util.Objects
 *  java.util.concurrent.ConcurrentHashMap
 *  kotlin.Unit
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Lambda
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.l0;
import com.adcolony.sdk.w;
import com.adcolony.sdk.z0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public class b1
extends WebView {
    public static final g u = new g(null);
    private final int a;
    private final h0 b;
    private int c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private f1 j;
    private boolean k;
    private com.adcolony.sdk.c l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;

    protected b1(Context context, int n, h0 h02) {
        super(context);
        this.a = n;
        this.b = h02;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = c0.b();
    }

    @JvmStatic
    public static final b1 a(Context context, h0 h02, int n, com.adcolony.sdk.c c2) {
        return u.a(context, h02, n, c2);
    }

    private final void a(int n, String string, String string2) {
        com.adcolony.sdk.c c2 = this.l;
        if (c2 != null) {
            f1 f12 = c0.b();
            c0.b((f1)f12, (String)"id", (int)this.c);
            c0.a((f1)f12, (String)"ad_session_id", (String)this.getAdSessionId());
            c0.b((f1)f12, (String)"container_id", (int)c2.c());
            c0.b((f1)f12, (String)"code", (int)n);
            c0.a((f1)f12, (String)"error", (String)string);
            c0.a((f1)f12, (String)"url", (String)string2);
            new h0("WebView.on_error", c2.k(), f12).c();
        }
        e0.a a2 = new e0.a().a("onReceivedError: ");
        if (string == null) {
            string = "WebViewErrorMessage: null description";
        }
        a2.a(string).a(e0.i);
    }

    private final void a(h0 h02, final Function0<Unit> function0) {
        f1 f12 = h02.a();
        if (c0.d((f1)f12, (String)"id") == this.c) {
            com.adcolony.sdk.c c2;
            String string;
            String string2;
            int n = c0.d((f1)f12, (String)"container_id");
            com.adcolony.sdk.c c3 = this.l;
            boolean bl = c3 != null && n == c3.c();
            if (bl && Intrinsics.areEqual((Object)(string2 = c0.h((f1)f12, (String)"ad_session_id")), (Object)(string = (c2 = this.l) == null ? null : c2.a()))) {
                z0.b((Runnable)new Runnable(){

                    public final /* synthetic */ void run() {
                        function0.invoke();
                    }
                });
            }
        }
    }

    private final void a(Exception exception) {
        new e0.a().a(exception.getClass().toString()).a(" during metadata injection w/ metadata = ").a(c0.h((f1)this.j, (String)"metadata")).a(e0.i);
        com.adcolony.sdk.c c2 = this.l;
        if (c2 == null) {
            return;
        }
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"id", (String)this.getAdSessionId());
        new h0("AdSession.on_error", c2.k(), f12).c();
    }

    private final void d() {
        com.adcolony.sdk.c c2;
        ArrayList arrayList;
        com.adcolony.sdk.c c3 = this.l;
        if (c3 != null && (arrayList = c3.i()) != null) {
            arrayList.add((Object)com.adcolony.sdk.a.a((String)"WebView.execute_js", (j0)new j0(){

                public void a(final h0 h02) {
                    this.a(h02, (Function0<Unit>)((Function0)new Function0<Unit>(){

                        public final void a() {
                            this.a(c0.h((f1)h02.a(), (String)"custom_js"));
                        }
                    }));
                }

            }, (boolean)true));
            arrayList.add((Object)com.adcolony.sdk.a.a((String)"WebView.set_visible", (j0)new j0(){

                public void a(final h0 h02) {
                    this.a(h02, (Function0<Unit>)((Function0)new Function0<Unit>(){

                        public final void a() {
                            this.setVisible(h02);
                        }
                    }));
                }

            }, (boolean)true));
            arrayList.add((Object)com.adcolony.sdk.a.a((String)"WebView.set_bounds", (j0)new j0(){

                public void a(final h0 h02) {
                    this.a(h02, (Function0<Unit>)((Function0)new Function0<Unit>(){

                        public final void a() {
                            this.setBounds(h02);
                        }
                    }));
                }

            }, (boolean)true));
            arrayList.add((Object)com.adcolony.sdk.a.a((String)"WebView.set_transparent", (j0)new j0(){

                public void a(final h0 h02) {
                    this.a(h02, (Function0<Unit>)((Function0)new Function0<Unit>(){

                        public final void a() {
                            this.setTransparent(c0.b((f1)h02.a(), (String)"transparent"));
                        }
                    }));
                }

            }, (boolean)true));
        }
        if ((c2 = this.l) == null) {
            return;
        }
        ArrayList arrayList2 = c2.j();
        if (arrayList2 == null) {
            return;
        }
        arrayList2.add((Object)"WebView.execute_js");
        arrayList2.add((Object)"WebView.set_visible");
        arrayList2.add((Object)"WebView.set_bounds");
        arrayList2.add((Object)"WebView.set_transparent");
    }

    private final WebViewClient g() {
        int n = Build.VERSION.SDK_INT;
        if (n >= 26) {
            return this.getWebViewClientApi26();
        }
        if (n >= 24) {
            return this.getWebViewClientApi24();
        }
        if (n >= 23) {
            return this.getWebViewClientApi23();
        }
        if (n >= 21) {
            return this.getWebViewClientApi21();
        }
        return this.getWebViewClientDefault();
    }

    private final void setTransparent(boolean bl) {
        int n = bl ? 0 : -1;
        this.setBackgroundColor(n);
    }

    public final void a(h0 h02) {
        this.setBounds(h02);
    }

    protected /* synthetic */ void a(h0 h02, int n, com.adcolony.sdk.c c2) {
        int n2;
        this.c = n;
        this.l = c2;
        f1 f12 = h02.a();
        String string = c0.i((f1)f12, (String)"url");
        if (string == null) {
            string = c0.h((f1)f12, (String)"data");
        }
        this.f = string;
        this.g = c0.h((f1)f12, (String)"base_url");
        this.d = c0.h((f1)f12, (String)"custom_js");
        this.h = c0.h((f1)f12, (String)"ad_session_id");
        this.j = c0.f((f1)f12, (String)"info");
        this.i = c0.h((f1)f12, (String)"mraid_filepath");
        this.o = c0.d((f1)f12, (String)"width");
        this.p = c0.d((f1)f12, (String)"height");
        this.m = c0.d((f1)f12, (String)"x");
        this.n = n2 = c0.d((f1)f12, (String)"y");
        this.s = this.o;
        this.t = this.p;
        this.q = this.m;
        this.r = n2;
        this.k();
        this.f();
    }

    protected final /* synthetic */ void a(String string) {
        if (this.k) {
            new e0.a().a("Ignoring call to execute_js as WebView has been destroyed.").a(e0.c);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this.evaluateJavascript(string, null);
                return;
            }
            catch (IllegalStateException illegalStateException) {
                new e0.a().a("Device reporting incorrect OS version, evaluateJavascript ").a("is not available. Disabling AdColony.").a(e0.h);
                AdColony.disable();
                return;
            }
        }
        AdColonyNetworkBridge.webviewLoadUrl((WebView)this, (String)Intrinsics.stringPlus((String)"javascript:", (Object)string));
    }

    protected /* synthetic */ boolean a(f1 f12, String string) {
        Context context = com.adcolony.sdk.a.a();
        com.adcolony.sdk.b b2 = context instanceof com.adcolony.sdk.b ? (com.adcolony.sdk.b)context : null;
        if (b2 == null) {
            return false;
        }
        com.adcolony.sdk.a.b().c().a((Context)b2, f12, string);
        return true;
    }

    public final void b(h0 h02, int n, com.adcolony.sdk.c c2) {
        this.a(h02, n, c2);
        this.e();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.jirbo.adcolony", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected /* synthetic */ void e() {
        this.d();
        this.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.o, this.p);
        layoutParams.setMargins(this.getCurrentX(), this.getCurrentY(), 0, 0);
        layoutParams.gravity = 0;
        com.adcolony.sdk.c c2 = this.l;
        if (c2 == null) {
            return;
        }
        c2.addView((View)this, (ViewGroup.LayoutParams)layoutParams);
    }

    public final void f() {
        com.adcolony.sdk.a.b().c().a(this, this.h, this.l);
    }

    protected final /* synthetic */ String getAdSessionId() {
        return this.h;
    }

    protected final /* synthetic */ AdColonyAdView getAdView() {
        return (AdColonyAdView)com.adcolony.sdk.a.b().c().d().get((Object)this.h);
    }

    protected final /* synthetic */ String getBaseUrl() {
        return this.g;
    }

    public final int getCurrentHeight() {
        return this.p;
    }

    public final int getCurrentWidth() {
        return this.o;
    }

    public final int getCurrentX() {
        return this.m;
    }

    public final int getCurrentY() {
        return this.n;
    }

    protected final /* synthetic */ boolean getDestroyed() {
        return this.k;
    }

    protected final /* synthetic */ f1 getInfo() {
        return this.j;
    }

    public final int getInitialHeight() {
        return this.t;
    }

    public final int getInitialWidth() {
        return this.s;
    }

    public final int getInitialX() {
        return this.q;
    }

    public final int getInitialY() {
        return this.r;
    }

    protected final /* synthetic */ AdColonyInterstitial getInterstitial() {
        return (AdColonyInterstitial)com.adcolony.sdk.a.b().c().f().get((Object)this.h);
    }

    protected final /* synthetic */ String getMUrl() {
        return this.f;
    }

    protected final /* synthetic */ h0 getMessage() {
        return this.b;
    }

    protected final /* synthetic */ String getMraidFilepath() {
        return this.i;
    }

    protected final /* synthetic */ com.adcolony.sdk.c getParentContainer() {
        return this.l;
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new c();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new d();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new e(this);
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new f();
    }

    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new b();
    }

    public final int getWebViewModuleId() {
        return this.a;
    }

    protected final /* synthetic */ String h() {
        String string;
        block3 : {
            block2 : {
                AdColonyInterstitial adColonyInterstitial = this.getInterstitial();
                if (adColonyInterstitial == null) break block2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((Object)adColonyInterstitial.a());
                stringBuilder.append(" : ");
                stringBuilder.append(adColonyInterstitial.getZoneID());
                string = stringBuilder.toString();
                if (string != null) break block3;
            }
            string = "unknown";
        }
        return string;
    }

    protected /* synthetic */ void i() {
        boolean bl = true;
        this.setFocusable(bl);
        this.setHorizontalScrollBarEnabled(false);
        this.setVerticalScrollBarEnabled(false);
        int n = Build.VERSION.SDK_INT;
        if (n >= 19) {
            WebView.setWebContentsDebuggingEnabled((boolean)false);
        }
        this.setWebChromeClient((WebChromeClient)new a());
        WebSettings webSettings = this.getSettings();
        webSettings.setJavaScriptEnabled(bl);
        webSettings.setBuiltInZoomControls(bl);
        webSettings.setDisplayZoomControls(false);
        webSettings.setUseWideViewPort(bl);
        webSettings.setGeolocationEnabled(bl);
        if (n >= 17) {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (n >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(bl);
            webSettings.setAllowUniversalAccessFromFileURLs(bl);
            webSettings.setAllowFileAccess(bl);
        }
        this.setWebViewClient(this.g());
        this.j();
        if (!(this instanceof com.adcolony.sdk.j)) {
            this.e();
        }
        if (this.d.length() <= 0) {
            bl = false;
        }
        if (bl) {
            this.a(this.d);
        }
    }

    protected /* synthetic */ void j() {
        if (!StringsKt.startsWith$default((String)this.f, (String)"http", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)this.f, (String)"file", (boolean)false, (int)2, null)) {
            AdColonyNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)this.g, (String)this.f, (String)"text/html", null, null);
            return;
        }
        if (!StringsKt.contains$default((CharSequence)this.f, (CharSequence)".html", (boolean)false, (int)2, null) && StringsKt.startsWith$default((String)this.f, (String)"file", (boolean)false, (int)2, null)) {
            String string = this.f;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<html><script src=\"");
            stringBuilder.append(this.f);
            stringBuilder.append("\"></script></html>");
            AdColonyNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)string, (String)stringBuilder.toString(), (String)"text/html", null, null);
            return;
        }
        AdColonyNetworkBridge.webviewLoadUrl((WebView)this, (String)this.f);
    }

    protected /* synthetic */ void k() {
        boolean bl = this.i.length() > 0;
        if (bl) {
            try {
                this.e = com.adcolony.sdk.a.b().p().a(this.i, false).toString();
                Regex regex = new Regex("bridge.os_name\\s*=\\s*\"\"\\s*;");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("bridge.os_name = \"\";\nvar ADC_DEVICE_INFO = ");
                stringBuilder.append((Object)this.j);
                stringBuilder.append(";\n");
                String string = stringBuilder.toString();
                this.e = regex.replaceFirst((CharSequence)this.e, string);
                return;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                this.a((Exception)indexOutOfBoundsException);
                return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.a((Exception)illegalArgumentException);
                return;
            }
            catch (IOException iOException) {
                this.a((Exception)iOException);
            }
        }
    }

    public final void l() {
        if (!this.k) {
            this.k = true;
            z0.b((Runnable)new Runnable(){

                public final void run() {
                    this.setWebChromeClient(null);
                    this.setWebViewClient(new WebViewClient(){

                        public void onLoadResource(WebView webView, String string) {
                            super.onLoadResource(webView, string);
                            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
                        }

                        public void onPageFinished(WebView webView, String string) {
                            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b1$m$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
                            this.safedk_b1$m$a_onPageFinished_dfa9d6c9a0fd59300f91b341d7038d79(webView, string);
                        }

                        public void safedk_b1$m$a_onPageFinished_dfa9d6c9a0fd59300f91b341d7038d79(WebView webView, String string) {
                            this.destroy();
                        }

                        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
                        }

                        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
                        }
                    });
                    this.clearCache(true);
                    this.removeAllViews();
                    AdColonyNetworkBridge.webviewLoadUrl((WebView)this, (String)"about:blank");
                }

            });
        }
    }

    protected void onMeasure(int n, int n2) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n, n2);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl = motionEvent != null && motionEvent.getAction() == 1;
        if (bl) {
            AdColonyInterstitial adColonyInterstitial;
            AdColonyAdView adColonyAdView = this.getAdView();
            if (adColonyAdView != null && !adColonyAdView.c()) {
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"ad_session_id", (String)this.getAdSessionId());
                new h0("WebView.on_first_click", 1, f12).c();
                adColonyAdView.setUserInteraction(true);
            }
            if ((adColonyInterstitial = this.getInterstitial()) != null) {
                adColonyInterstitial.b(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    protected final /* synthetic */ void setAdSessionId(String string) {
        this.h = string;
    }

    protected final /* synthetic */ void setBaseUrl(String string) {
        this.g = string;
    }

    protected /* synthetic */ void setBounds(h0 h02) {
        f1 f12 = h02.a();
        this.m = c0.d((f1)f12, (String)"x");
        this.n = c0.d((f1)f12, (String)"y");
        this.o = c0.d((f1)f12, (String)"width");
        this.p = c0.d((f1)f12, (String)"height");
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        Objects.requireNonNull((Object)layoutParams, (String)"null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams)layoutParams;
        layoutParams2.setMargins(this.getCurrentX(), this.getCurrentY(), 0, 0);
        layoutParams2.width = this.getCurrentWidth();
        layoutParams2.height = this.getCurrentHeight();
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
    }

    protected final /* synthetic */ void setInfo(f1 f12) {
        this.j = f12;
    }

    protected final /* synthetic */ void setMUrl(String string) {
        this.f = string;
    }

    protected final /* synthetic */ void setMraidFilepath(String string) {
        this.i = string;
    }

    protected /* synthetic */ void setVisible(h0 h02) {
        int n = c0.b((f1)h02.a(), (String)"visible") ? 0 : 4;
        this.setVisibility(n);
    }

    private final class a
    extends WebChromeClient {
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            boolean bl;
            String string;
            boolean bl2;
            boolean bl3;
            block10 : {
                b1 b12;
                h0 h02;
                f1 f12;
                block9 : {
                    boolean bl4;
                    boolean bl5;
                    ConsoleMessage.MessageLevel messageLevel = consoleMessage == null ? null : consoleMessage.messageLevel();
                    string = consoleMessage == null ? null : consoleMessage.message();
                    boolean bl6 = string != null && StringsKt.contains$default((CharSequence)string, (CharSequence)"Viewport target-densitydpi is not supported.", (boolean)false, (int)2, null);
                    bl3 = bl6 || (bl4 = string != null && StringsKt.contains$default((CharSequence)string, (CharSequence)"Viewport argument key \"shrink-to-fit\" not recognized and ignored", (boolean)false, (int)2, null));
                    bl = messageLevel == ConsoleMessage.MessageLevel.ERROR;
                    bl2 = messageLevel == ConsoleMessage.MessageLevel.WARNING;
                    boolean bl7 = string != null && StringsKt.contains$default((CharSequence)string, (CharSequence)"ADC3_update is not defined", (boolean)false, (int)2, null);
                    if (bl7) break block9;
                    if (string == null) {
                        bl5 = false;
                    } else {
                        boolean bl8 = StringsKt.contains$default((CharSequence)string, (CharSequence)"NativeLayer.dispatch_messages is not a function", (boolean)false, (int)2, null);
                        bl5 = false;
                        if (bl8) {
                            bl5 = true;
                        }
                    }
                    if (!bl5) break block10;
                }
                if ((f12 = (h02 = (b12 = b1.this).getMessage()) == null ? null : h02.a()) == null) {
                    f12 = new f1();
                }
                b12.a(f12, "Unable to communicate with AdColony. Please ensure that you have added an exception for our Javascript interface in your ProGuard configuration and that you do not have a faulty proxy enabled on your device.");
            }
            if (!bl3 && (bl2 || bl)) {
                String string2;
                AdColonyInterstitial adColonyInterstitial = b1.this.getInterstitial();
                if (adColonyInterstitial == null || (string2 = adColonyInterstitial.a()) == null) {
                    string2 = "unknown";
                }
                e0.a a2 = new e0.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onConsoleMessage: ");
                stringBuilder.append((Object)string);
                stringBuilder.append(" with ad id: ");
                stringBuilder.append(string2);
                e0.a a3 = a2.a(stringBuilder.toString());
                e0 e02 = bl ? e0.i : e0.g;
                a3.a(e02);
            }
            return true;
        }

        public boolean onJsAlert(WebView webView, String string, String string2, JsResult jsResult) {
            if (jsResult != null) {
                jsResult.confirm();
            }
            return true;
        }
    }

    protected class b
    extends WebViewClient {
        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b1$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_b1$b_onPageFinished_0e12afd155a1cf60bb162a0eb5225e6c(webView, string);
        }

        public void onReceivedError(WebView webView, int n, String string, String string2) {
            b1.this.a(n, string, string2);
        }

        public void safedk_b1$b_onPageFinished_0e12afd155a1cf60bb162a0eb5225e6c(WebView webView, String string) {
            Unit unit;
            f1 f12 = c0.b();
            c0.b((f1)f12, (String)"id", (int)b1.this.c);
            c0.a((f1)f12, (String)"url", (String)string);
            com.adcolony.sdk.c c2 = b1.this.getParentContainer();
            if (c2 == null) {
                unit = null;
            } else {
                c0.a((f1)f12, (String)"ad_session_id", (String)b1.this.getAdSessionId());
                c0.b((f1)f12, (String)"container_id", (int)c2.c());
                new h0("WebView.on_load", c2.k(), f12).c();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                new h0("WebView.on_load", b1.this.getWebViewModuleId(), f12).c();
            }
        }

        public WebResourceResponse safedk_b1$b_shouldInterceptRequest_0ca5ebfe38eda105850ffc849552c836(WebView webView, String string) {
            boolean bl = true;
            if (string == null || StringsKt.endsWith$default((String)string, (String)"mraid.js", (boolean)false, (int)2, null) != bl) {
                bl = false;
            }
            if (bl) {
                String string2 = b1.this.e;
                Charset charset = com.adcolony.sdk.h.a;
                Objects.requireNonNull((Object)string2, (String)"null cannot be cast to non-null type java.lang.String");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(string2.getBytes(charset));
                return new WebResourceResponse("text/javascript", charset.name(), (InputStream)byteArrayInputStream);
            }
            return null;
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b1$b;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)this.safedk_b1$b_shouldInterceptRequest_0ca5ebfe38eda105850ffc849552c836(webView, string));
        }
    }

    protected class c
    extends b {
        @Override
        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public void onPageFinished(WebView webView, String string) {
            super.onPageFinished(webView, string);
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public WebResourceResponse safedk_b1$c_shouldInterceptRequest_a61a47777a4fd015f0516e049b64a00e(WebView webView, String string) {
            return null;
        }

        public WebResourceResponse safedk_b1$c_shouldInterceptRequest_cc7e34e898e9d23c776de5d72d322351(WebView webView, WebResourceRequest webResourceRequest) {
            Uri uri;
            String string;
            boolean bl = true;
            if (webResourceRequest == null || (uri = webResourceRequest.getUrl()) == null || (string = uri.toString()) == null || StringsKt.endsWith$default((String)string, (String)"mraid.js", (boolean)false, (int)2, null) != bl) {
                bl = false;
            }
            if (bl) {
                String string2 = b1.this.e;
                Charset charset = com.adcolony.sdk.h.a;
                Objects.requireNonNull((Object)string2, (String)"null cannot be cast to non-null type java.lang.String");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(string2.getBytes(charset));
                return new WebResourceResponse("text/javascript", charset.name(), (InputStream)byteArrayInputStream);
            }
            return null;
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b1$c;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)this.safedk_b1$c_shouldInterceptRequest_cc7e34e898e9d23c776de5d72d322351(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b1$c;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)this.safedk_b1$c_shouldInterceptRequest_a61a47777a4fd015f0516e049b64a00e(webView, string));
        }
    }

    protected class d
    extends c {
        @Override
        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public void onPageFinished(WebView webView, String string) {
            super.onPageFinished(webView, string);
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public void onReceivedError(WebView webView, int n, String string, String string2) {
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Uri uri;
            if (webResourceError == null) {
                return;
            }
            b1 b12 = b1.this;
            int n = webResourceError.getErrorCode();
            String string = webResourceError.getDescription().toString();
            String string2 = webResourceRequest == null || (uri = webResourceRequest.getUrl()) == null ? null : uri.toString();
            b12.a(n, string, string2);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    protected class e
    extends d {
        public e(b1 b12) {
        }

        @Override
        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public void onPageFinished(WebView webView, String string) {
            super.onPageFinished(webView, string);
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    protected class f
    extends e {
        public f() {
            super(b1.this);
        }

        @Override
        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        @Override
        public void onPageFinished(WebView webView, String string) {
            super.onPageFinished(webView, string);
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean bl = renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash();
            if (bl) {
                b1.this.a(c0.b(), "An error occurred while rendering the ad. Ad closing.");
            }
            return true;
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    public static final class g {
        private g() {
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final b1 a(Context context, h0 h02, int n, com.adcolony.sdk.c c2) {
            int n2 = com.adcolony.sdk.a.b().r().e();
            f1 f12 = h02.a();
            Object object = c0.b((f1)f12, (String)"use_mraid_module") ? new l0(context, n2, h02, com.adcolony.sdk.a.b().r().e()) : (c0.b((f1)f12, (String)"enable_messages") ? new c1(context, n2, h02) : new b1(context, n2, h02));
            ((b1)((Object)object)).a(h02, n, c2);
            ((b1)((Object)object)).i();
            return object;
        }
    }

}

