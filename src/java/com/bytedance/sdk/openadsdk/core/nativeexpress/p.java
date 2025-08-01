/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.WebChromeClient
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$LayoutAlgorithm
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bytedance.sdk.component.adexpress.a
 *  com.bytedance.sdk.component.adexpress.a.c.b
 *  com.bytedance.sdk.component.adexpress.b.g
 *  com.bytedance.sdk.component.adexpress.b.k
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.d.a
 *  com.bytedance.sdk.component.adexpress.d.b
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.core.m
 *  com.bytedance.sdk.openadsdk.core.widget.a.c
 *  com.bytedance.sdk.openadsdk.core.widget.a.d
 *  com.bytedance.sdk.openadsdk.utils.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.l
 *  com.bytedance.sdk.openadsdk.utils.z
 *  com.com.bytedance.overseas.sdk.a.c
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.adexpress.a.c.b;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.k;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.d.e;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.theme.a;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.h;
import com.bytedance.sdk.openadsdk.core.widget.a.c;
import com.bytedance.sdk.openadsdk.core.widget.a.d;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.z;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class p
extends com.bytedance.sdk.component.adexpress.d.a {
    com.bytedance.sdk.openadsdk.utils.a f;
    private Context g;
    private String h;
    private q i;
    private JSONObject j;
    private com.bytedance.sdk.openadsdk.b.c.e k;
    private String l;
    private j m;
    private final Map<String, com.com.bytedance.overseas.sdk.a.c> n = Collections.synchronizedMap((Map)new HashMap());
    private x o;
    private g p;
    private q.a q;
    private volatile int r = 0;
    private final com.bytedance.sdk.component.g.h s = new com.bytedance.sdk.component.g.h("webviewrender_template"){

        public void run() {
            if (p.this.e.get()) {
                return;
            }
            p p2 = p.this;
            p2.j = p2.m().c();
            p p3 = p.this;
            p3.a(p3.j);
            if (p.this.i != null && p.this.i.I() != null) {
                p p4 = p.this;
                p4.d = com.bytedance.sdk.component.adexpress.a.b.a.c(p4.i.I().e());
            }
            if (p.this.r == 0) {
                p.this.r();
            }
            l.c().post(p.this.t);
        }
    };
    private final Runnable t = new Runnable(){

        public void run() {
            if (p.this.e.get()) {
                return;
            }
            if (p.this.p != null) {
                p.this.n();
                p p2 = p.this;
                p.super.a(p2.p);
            }
        }
    };

    public p(Context context, com.bytedance.sdk.component.adexpress.b.m m2, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.b.c.e e2, q q2) {
        super(context, m2, themeStatusBroadcastReceiver);
        if (this.b == null) {
            return;
        }
        this.g = context;
        this.h = m2.d();
        this.i = q2;
        this.k = e2;
        themeStatusBroadcastReceiver.a((a)((Object)this));
        this.r();
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            c.a((Context)this.g).a(false).a(sSWebView.getWebView());
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.a(true);
            sSWebView.j();
            sSWebView.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a((WebView)sSWebView.getWebView(), (int)5509));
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
            com.bytedance.sdk.component.utils.l.e("TTAD.WebViewRender", exception.toString());
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private void b(boolean var1) {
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

    public static boolean b(String string) {
        return "banner_call".equals((Object)string) || "banner_ad".equals((Object)string) || "slide_banner_ad".equals((Object)string) || "banner_ad_landingpage".equals((Object)string);
        {
        }
    }

    private void r() {
        if (this.b.getWebView() != null && aa.e()) {
            this.s();
            return;
        }
        this.r = 1;
        aa.a((Runnable)new Runnable(){

            public void run() {
                p.this.s();
            }
        });
    }

    private void s() {
        if (this.b != null) {
            x x2;
            if (this.b.getWebView() == null) {
                return;
            }
            if (this.r == 2) {
                return;
            }
            this.l = com.bytedance.sdk.component.adexpress.a.b.a.e();
            this.b.setDisplayZoomControls(false);
            this.a(z.a((String)this.l));
            this.o();
            this.o = x2 = new x(this.g);
            x2.e(true);
            this.p();
            this.r = 2;
        }
    }

    public SSWebView a() {
        return this.b;
    }

    public void a(int n2) {
        if (n2 == this.c) {
            return;
        }
        this.c = n2;
        boolean bl = n2 == 0;
        this.b(bl);
    }

    public void a(g g2) {
        this.p = g2;
        aa.b((com.bytedance.sdk.component.g.h)this.s);
    }

    public void a(n n2) {
        super.a(n2);
        if (!this.a) {
            return;
        }
        com.bytedance.sdk.component.utils.h.b().postDelayed(new Runnable(){

            public void run() {
                com.bytedance.sdk.component.utils.l.b("TTAD.WebViewRender", "resumeTimers..........");
                WebView webView = p.this.b.getWebView();
                if (webView != null) {
                    webView.resumeTimers();
                }
            }
        }, 2000L);
    }

    public void b(int n2) {
        JSONObject jSONObject;
        if (this.o == null) {
            return;
        }
        jSONObject = new JSONObject();
        try {
            jSONObject.put("status", n2);
        }
        catch (JSONException jSONException) {}
        this.o.a("themeChange", jSONObject);
    }

    public void d() {
        j j2;
        if (this.e.get()) {
            return;
        }
        x x2 = this.o;
        if (x2 != null) {
            x2.b();
            this.o.m();
            this.o = null;
        }
        if ((j2 = this.m) != null) {
            j2.c(false);
        }
        super.d();
        l.c().removeCallbacks(this.t);
        this.n.clear();
    }

    public void f() {
        if (this.a() == null) {
            return;
        }
        try {
            this.a().getWebView().resumeTimers();
        }
        catch (Exception exception) {}
    }

    public void g() {
        x x2 = this.o;
        if (x2 == null) {
            return;
        }
        x2.a("expressWebviewRecycle", null);
    }

    public void j() {
        super.j();
        if (this.o == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.o.a("expressShow", jSONObject);
        }
        catch (Exception exception) {}
    }

    protected void k() {
        com.bytedance.sdk.openadsdk.utils.a a2;
        super.k();
        this.f = a2 = m.a().g();
        a2.a((com.bytedance.sdk.component.adexpress.a)this);
    }

    protected void l() {
        super.l();
        com.bytedance.sdk.openadsdk.utils.a a2 = this.f;
        if (a2 != null) {
            a2.b((com.bytedance.sdk.component.adexpress.a)this);
        }
    }

    public void n() {
        if (this.b != null && this.b.getWebView() != null) {
            x x2 = this.o;
            if (x2 == null) {
                return;
            }
            x2.b(this.b).a(this.i).d(this.i.Y()).e(this.i.ac()).b(ac.a(this.h)).f(this.i.bb()).a((k)this).a(this.j).a(this.b).a(this.k);
        }
    }

    public void o() {
        q q2 = this.i;
        if (q2 != null && q2.I() != null) {
            this.q = this.i.I();
        }
    }

    public void p() {
        if (this.b != null) {
            if (this.b.getWebView() == null) {
                return;
            }
            this.b.setBackgroundColor(0);
            this.b.setBackgroundResource(17170445);
            this.a(this.b);
            if (this.a() != null) {
                this.m = new j(this.i, this.a().getWebView()).a(false);
            }
            this.m.a(this.k);
            this.b.setWebViewClient((WebViewClient)new h(this.g, this.o, this.i, this.m));
            this.b.setWebChromeClient((WebChromeClient)new d(this.o, this.m));
            if (Build.VERSION.SDK_INT >= 17) {
                e.a().a(this.b, (com.bytedance.sdk.component.adexpress.d.b)this.o);
            }
        }
    }

    public x q() {
        return this.o;
    }

}

