/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Message
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.webkit.DownloadListener
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.net.URLEncoder
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.i.h;
import com.bytedance.sdk.openadsdk.l.d;
import com.bytedance.sdk.openadsdk.l.f;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class g
implements Handler.Callback,
com.bytedance.sdk.openadsdk.i.g {
    private static final f.a h = new f.a(){

        @Override
        public void a(String string2, String string3) {
            com.bytedance.sdk.component.utils.l.b(string2, string3);
        }

        @Override
        public void a(String string2, String string3, Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c(string2, string3, throwable);
        }
    };
    protected final AtomicBoolean a = new AtomicBoolean(false);
    boolean b = false;
    boolean c = false;
    long d = 0L;
    int e = 0;
    int f = 0;
    int g = 0;
    private volatile boolean i;
    private final Activity j;
    private final q k;
    private final String l;
    private final a m;
    private final Handler n = new Handler((Handler.Callback)this);
    private m o;
    private int p = 1;
    private PlayableLoadingView q;
    private boolean r = true;
    private HomeWatcherReceiver s;
    private com.bytedance.sdk.openadsdk.l.g t;
    private boolean u;
    private boolean v;
    private final com.bytedance.sdk.openadsdk.i.d w = new com.bytedance.sdk.openadsdk.i.d(){

        @Override
        public void a() {
            if (g.a((g)g.this).V.isFinishing()) {
                return;
            }
            if (!g.a((g)g.this).a.aQ()) {
                return;
            }
            if (!t.i(g.a((g)g.this).a)) {
                g.this.n.removeMessages(800);
                g.this.n.sendMessage(g.b(1));
            }
        }

        @Override
        public void a(int n2) {
        }

        @Override
        public void b() {
        }
    };

    public g(a a2) {
        this.m = a2;
        this.j = a2.V;
        this.l = a2.g;
        this.k = a2.a;
    }

    static /* synthetic */ a a(g g2) {
        return g2.m;
    }

    private void a(Context context) {
        try {
            this.s.a(null);
            context.getApplicationContext().unregisterReceiver((BroadcastReceiver)this.s);
        }
        catch (Throwable throwable) {}
    }

    public static Message b(int n2) {
        Message message = Message.obtain();
        message.what = 800;
        message.arg1 = n2;
        return message;
    }

    private void p() {
        this.q = (PlayableLoadingView)this.j.findViewById(i.bi);
    }

    private boolean q() {
        if (this.q == null) {
            return false;
        }
        if (this.k.aQ() && t.k(this.k)) {
            this.q.b();
            return true;
        }
        this.q.a();
        return false;
    }

    private String r() {
        String string2 = o.d().A();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getPlayableLoadH5Url->loadH5Url=");
        stringBuilder.append(string2);
        com.bytedance.sdk.component.utils.l.c("Playable", stringBuilder.toString());
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (this.k.aa() == null) {
                return string2;
            }
            String string3 = this.k.aa().b();
            double d2 = this.k.aa().d();
            int n2 = this.k.aa().e();
            String string4 = this.k.N() != null && !TextUtils.isEmpty((CharSequence)this.k.N().a()) ? this.k.N().a() : "";
            String string5 = this.k.Y();
            String string6 = this.k.aa().c();
            String string7 = this.k.aa().a();
            String string8 = this.k.aa().b();
            String string9 = this.k.V();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("appname=");
            stringBuilder2.append(URLEncoder.encode((String)string3));
            stringBuilder2.append("&stars=");
            stringBuilder2.append(d2);
            stringBuilder2.append("&comments=");
            stringBuilder2.append(n2);
            stringBuilder2.append("&icon=");
            stringBuilder2.append(URLEncoder.encode((String)string4));
            stringBuilder2.append("&downloading=");
            stringBuilder2.append(true);
            stringBuilder2.append("&id=");
            stringBuilder2.append(URLEncoder.encode((String)string5));
            stringBuilder2.append("&packageName=");
            stringBuilder2.append(URLEncoder.encode((String)string6));
            stringBuilder2.append("&downloadUrl=");
            stringBuilder2.append(URLEncoder.encode((String)string7));
            stringBuilder2.append("&name=");
            stringBuilder2.append(URLEncoder.encode((String)string8));
            stringBuilder2.append("&orientation=");
            String string10 = this.p == 1 ? "portrait" : "landscape";
            stringBuilder2.append(string10);
            stringBuilder2.append("&apptitle=");
            stringBuilder2.append(URLEncoder.encode((String)string9));
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string2);
            stringBuilder3.append("?");
            stringBuilder3.append((Object)stringBuilder2);
            string2 = stringBuilder3.toString();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Playable-loadH5Url=");
            stringBuilder4.append(string2);
            com.bytedance.sdk.component.utils.l.c("Playable", stringBuilder4.toString());
        }
        return string2;
    }

    public void a() {
        if (this.u) {
            return;
        }
        this.u = true;
        this.o = this.m.Q;
        this.p = this.m.j;
        this.p();
        if (t.b(this.k)) {
            DeviceUtils.AudioInfoReceiver.a(this);
        }
        if (this.q() && t.k(this.k) && t.i(this.k)) {
            Handler handler = this.n;
            handler.sendMessageDelayed(handler.obtainMessage(800, 2, 0), 10000L);
        }
    }

    @Override
    public void a(int n2) {
        if (t.l(this.m.a) && !this.m.u.get()) {
            return;
        }
        if (t.k(this.m.a) || t.l(this.m.a)) {
            if (this.m.O.b()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onVolumeChanged by SDK mIsMute=");
                stringBuilder.append(this.m.d);
                stringBuilder.append(" mVolume=");
                stringBuilder.append(n2);
                stringBuilder.append(" mLastVolume=");
                stringBuilder.append(this.m.O.a());
                com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", stringBuilder.toString());
                if (n2 == 0) {
                    this.m.R.b(true);
                    this.m.G.b(true);
                    return;
                }
                this.m.R.b(false);
                this.m.G.b(false);
                return;
            }
            this.m.O.a(-1);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onVolumeChanged by User mIsMute=");
            stringBuilder.append(this.m.d);
            stringBuilder.append(" mVolume=");
            stringBuilder.append(n2);
            stringBuilder.append(" mLastVolume=");
            stringBuilder.append(this.m.O.a());
            com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", stringBuilder.toString());
            if (this.m.e) {
                if (n2 == 0) {
                    this.m.d = true;
                    this.m.R.b(true);
                    this.m.G.b(true);
                    return;
                }
                this.m.d = false;
                this.m.R.b(false);
                this.m.G.b(false);
            }
        }
    }

    public void a(int n2, q q2, boolean bl) {
        if (q2 == null) {
            return;
        }
        this.f = q2.aq();
        this.g = o.d().a(String.valueOf((int)n2), bl);
    }

    /*
     * Exception decompiling
     */
    public void a(int var1, String var2, String var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void a(long l2) {
        Message message = Message.obtain();
        message.what = 900;
        message.arg1 = this.k();
        this.n.sendMessageDelayed(message, l2);
    }

    public void a(DownloadListener downloadListener) {
        SSWebView sSWebView = this.o.i();
        if (sSWebView == null) {
            return;
        }
        String string2 = this.r();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        e e2 = new e((Context)this.j, this.o.k(), this.k.Y(), null, false){

            @Override
            public void onLoadResource(WebView webView, String string2) {
                super.onLoadResource(webView, string2);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
            }

            @Override
            public void onPageFinished(WebView webView, String string2) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/g$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
                this.safedk_g$6_onPageFinished_370f2133e1d73328720bce910a054185(webView, string2);
            }

            @Override
            public void onReceivedError(WebView webView, int n2, String string2, String string3) {
                super.onReceivedError(webView, n2, string2, string3);
                g.this.r = false;
            }

            @Override
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                g.this.r = false;
            }

            @Override
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                g.this.r = false;
            }

            public void safedk_g$6_onPageFinished_370f2133e1d73328720bce910a054185(WebView webView, String string2) {
                if (g.this.r) {
                    com.bytedance.sdk.openadsdk.b.c.c(g.this.k, g.this.l, "loading_h5_success", null);
                }
                super.onPageFinished(webView, string2);
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
            }
        };
        sSWebView.setWebViewClient(e2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("startWebViewLoading: ");
        stringBuilder.append(string2);
        com.bytedance.sdk.component.utils.l.b("TTAD.RFPM", stringBuilder.toString());
        sSWebView.a_(string2);
        sSWebView.setDisplayZoomControls(false);
        sSWebView.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.o.k(), this.o.l()));
        sSWebView.setDownloadListener(downloadListener);
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e e2) {
        PlayableLoadingView playableLoadingView = this.q;
        if (playableLoadingView != null && playableLoadingView.getPlayView() != null && t.k(this.k)) {
            this.q.getPlayView().setOnClickListener((View.OnClickListener)e2);
            this.q.getPlayView().setOnTouchListener((View.OnTouchListener)e2);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(com.bytedance.sdk.openadsdk.i.e var1, boolean var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl105 : LDC_W : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void a(String string2) {
        if (!this.c) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        long l2 = System.currentTimeMillis() - this.d;
        try {
            jSONObject.put("duration", l2);
        }
        catch (JSONException jSONException) {
            com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "sendPlayableEvent error", jSONException);
        }
        com.bytedance.sdk.openadsdk.b.c.b(this.k, this.l, string2, jSONObject);
        if ("return_foreground".equals((Object)string2)) {
            this.c = false;
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            long l2 = System.currentTimeMillis() - this.d;
            try {
                jSONObject.put("duration", l2);
                return;
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "endShow json error", jSONException);
            }
        }
    }

    public void a(boolean bl) {
        if (Build.VERSION.SDK_INT >= 19 && bl) {
            this.o.h().setDomStorageEnabled(true);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(boolean var1, String var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void b() {
        if (this.a.getAndSet(true)) {
            return;
        }
        this.o.F();
        if (t.c(this.k)) {
            this.o.f();
        }
    }

    public void b(String string2) {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.h(string2);
        }
    }

    /*
     * Exception decompiling
     */
    public void b(boolean var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void c() {
        this.b = true;
    }

    public void c(int n2) {
        PlayableLoadingView playableLoadingView = this.q;
        if (playableLoadingView != null) {
            playableLoadingView.setProgress(n2);
        }
    }

    public void c(String string2) {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.g(string2);
        }
    }

    public void c(boolean bl) {
        this.i = bl;
        if (!bl) {
            this.n.removeMessages(900);
        }
    }

    public int d(int n2) {
        return this.g - (this.f - n2);
    }

    public void d(boolean bl) {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.b(bl);
        }
    }

    public boolean d() {
        return this.b;
    }

    public void e() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.c(false);
        this.a(this.j.getApplicationContext());
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.v();
        }
        this.n.removeCallbacksAndMessages(null);
        DeviceUtils.AudioInfoReceiver.b(this);
    }

    public void e(int n2) {
        this.e = n2 - 1;
    }

    public void e(boolean bl) {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.a(bl);
        }
    }

    public void f() {
        try {
            HomeWatcherReceiver homeWatcherReceiver;
            this.s = homeWatcherReceiver = new HomeWatcherReceiver();
            homeWatcherReceiver.a(new HomeWatcherReceiver.a(){

                @Override
                public void a() {
                    g.this.c = true;
                }

                @Override
                public void b() {
                    g.this.c = true;
                }
            });
            IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            this.j.getApplicationContext().registerReceiver((BroadcastReceiver)this.s, intentFilter);
        }
        catch (Throwable throwable) {}
    }

    public void f(int n2) {
        this.e = n2;
    }

    public void f(boolean bl) {
        if (!bl) {
            return;
        }
        boolean bl2 = t.k(this.k);
        if (bl2 && this.k.aQ() && !t.i(this.k)) {
            Handler handler = this.n;
            handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
        }
        if (bl2) {
            this.m.I.b();
            this.m.Q.b(true);
            this.m.Q.c(true);
            com.bytedance.sdk.openadsdk.b.c.c(this.m.a, this.l, "py_loading_success", null);
        }
    }

    public void g() {
        this.d = System.currentTimeMillis();
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(900, this.j(), 0));
        this.c(true);
    }

    public void h() {
        PlayableLoadingView playableLoadingView = this.q;
        if (playableLoadingView != null) {
            playableLoadingView.a();
        }
    }

    public boolean handleMessage(Message message) {
        if (message.what == 900) {
            if (this.i) {
                if (!t.k(this.m.a)) {
                    return true;
                }
                int n2 = message.arg1;
                if (n2 > 0) {
                    this.m.R.d(true);
                    int n3 = this.m.I.d(n2);
                    if (n3 == n2) {
                        this.m.R.a(String.valueOf((int)n2), null);
                    } else if (n3 > 0) {
                        j j2 = this.m.R;
                        String string2 = String.valueOf((int)n2);
                        String string3 = s.a(this.m.V.getApplicationContext(), "tt_skip_ad_time_text");
                        Object[] arrobject = new Object[]{n3};
                        j2.a(string2, String.format((String)string3, (Object[])arrobject));
                    } else {
                        this.m.R.a(String.valueOf((int)n2), s.a(this.m.V.getApplicationContext(), "tt_txt_skip"));
                        this.m.R.e(true);
                    }
                    Message message2 = Message.obtain();
                    message2.what = 900;
                    message2.arg1 = n2 - 1;
                    this.n.sendMessageDelayed(message2, 1000L);
                    this.m.I.e(n2);
                } else if (t.c(this.k)) {
                    this.m.R.c();
                    this.m.R.e(true);
                } else {
                    this.m.R.d(false);
                    this.m.D.set(true);
                    this.m.Y.p();
                }
                this.m.V.j();
                return true;
            }
            return true;
        }
        if (message.what == 800) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                if (this.m.a.K() != null) {
                    jSONObject.put("playable_url", (Object)this.m.a.K().l());
                }
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFPM", "handleMessage json error", jSONException);
            }
            com.bytedance.sdk.openadsdk.b.c.b(this.m.a, this.m.V.a, "remove_loading_page", jSONObject);
            this.n.removeMessages(800);
            this.m.I.h();
        }
        return true;
    }

    public boolean i() {
        return this.i;
    }

    public int j() {
        return this.f;
    }

    public int k() {
        return this.e;
    }

    public void l() {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.r();
            if (ad.d((View)this.m.Q.h())) {
                this.t.b(true);
            }
        }
    }

    public void m() {
        com.bytedance.sdk.openadsdk.l.g g2 = this.t;
        if (g2 != null) {
            g2.q();
            this.t.b(false);
        }
        this.n.removeMessages(900);
    }

    public void n() {
        this.n.removeMessages(900);
        this.n.removeMessages(600);
    }

    public com.bytedance.sdk.openadsdk.i.d o() {
        return this.w;
    }

}

