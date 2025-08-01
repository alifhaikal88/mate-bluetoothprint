/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.webkit.JavascriptInterface
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebView
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.k
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.widget.PangleWebView
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Random
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.sdk.component.f.b.b;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.k;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.c.e;
import com.bytedance.sdk.openadsdk.b.i;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.f;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class j {
    private static final int[] a = new int[]{10, 30, 50, 75, 100};
    private boolean A = false;
    private i B;
    private volatile long C = 0L;
    private final AtomicInteger D = new AtomicInteger(0);
    private final AtomicInteger E = new AtomicInteger(0);
    private final AtomicBoolean F = new AtomicBoolean(false);
    private volatile int G = 0;
    private int H = -1;
    private volatile long I;
    private volatile long J;
    private volatile long K;
    private final AtomicBoolean L = new AtomicBoolean(false);
    private String M;
    private long N;
    private int b = 0;
    private long c = -1L;
    private int d = 1;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final AtomicBoolean g = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private int i = -1;
    private boolean j;
    private String k;
    private String l;
    private final Context m = o.a();
    private final q n;
    private String o = "landingpage";
    private long p = 0L;
    private long q = 0L;
    private long r = 0L;
    private long s = 0L;
    private long t = 0L;
    private boolean u = false;
    private final boolean v = false;
    private final AtomicInteger w = new AtomicInteger(0);
    private WebView x;
    private boolean y = false;
    private e z;

    public j(q q2, WebView webView) {
        this.n = q2;
        this.x = webView;
        if (webView == null) {
            return;
        }
        this.N = webView instanceof PangleWebView ? ((PangleWebView)webView).a : System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this.x.addJavascriptInterface((Object)new a(), "JS_LANDING_PAGE_LOG_OBJ");
            }
            catch (Exception exception) {
                l.c((String)"LandingPageLog", (String)"addJavascriptInterface exception", (Throwable)exception);
            }
        }
        if (q2 != null && q2.aR() != null) {
            this.c = q2.aR().optLong("page_id", -1L);
        }
    }

    public j(q q2, WebView webView, i i2, int n2) {
        this(q2, webView);
        this.B = i2;
        this.H = n2;
    }

    static /* synthetic */ AtomicInteger a(j j2) {
        return j2.w;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(int n2, String string) {
        try {
            String string2;
            if (TextUtils.isEmpty((CharSequence)f.b)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder stringBuilder = new StringBuilder(f.b);
            jSONObject.putOpt("cid", (Object)this.a().Y());
            jSONObject.putOpt("ad_id", (Object)this.a().Y());
            jSONObject.put("log_extra", (Object)this.a().ac());
            ac.a(stringBuilder, "\"/** adInfo **/\"", jSONObject.toString());
            ac.a(stringBuilder, "\"/** first_page **/\"", String.valueOf((int)n2));
            long l2 = this.c;
            String string3 = "0";
            String string4 = l2 != -1L ? "1" : string3;
            ac.a(stringBuilder, "\"/** ix_to_externalurl **/\"", string4);
            if (this.H == 2) {
                string3 = "2";
            }
            ac.a(stringBuilder, "\"/** preload_status **/\"", string3);
            ac.a(stringBuilder, "\"/** scene_state **/\"", string);
            ac.a(stringBuilder, "\"/** web_init_time **/\"", String.valueOf((long)this.N));
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("\"");
            stringBuilder2.append(this.a().af());
            stringBuilder2.append("\"");
            ac.a(stringBuilder, "\"/** channel_name **/\"", stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("\"");
            stringBuilder3.append(UUID.randomUUID().toString());
            stringBuilder3.append("\"");
            ac.a(stringBuilder, "\"/** session_id **/\"", stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("\"");
            stringBuilder4.append(this.a().P());
            stringBuilder4.append("\"");
            ac.a(stringBuilder, "\"/** web_url **/\"", stringBuilder4.toString());
            String string5 = stringBuilder.toString();
            if (TextUtils.isEmpty((CharSequence)string5) || TextUtils.isEmpty((CharSequence)(string2 = this.c(string5))) || this.x == null) return;
            {
                aa.a((Runnable)new Runnable(){

                    public void run() {
                        k.a((WebView)j.this.x, (String)string2);
                    }
                });
                return;
            }
        }
        catch (Throwable throwable) {
            l.d((String)throwable.getMessage());
        }
    }

    private void a(String string, String string2, long l2) {
        if (this.g.compareAndSet(false, true)) {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put("url", (Object)string);
                jSONObject.put("type", (Object)string2);
            }
            catch (Throwable throwable) {}
            this.a("load_finish_progress", jSONObject, l2);
        }
    }

    private void a(String string, JSONObject jSONObject) {
        this.a(string, jSONObject, -1L);
    }

    /*
     * Exception decompiling
     */
    private void a(String var1, JSONObject var2, long var3) {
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

    private void a(boolean bl, final String string) {
        if (!bl) {
            return;
        }
        c.a(new h("sendPrefLog", this.j()){
            final /* synthetic */ int b;
            {
                this.b = n2;
                super(string3);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public void run() {
                boolean bl;
                f f2;
                block5 : {
                    f2 = o.d().z();
                    bl = j.this.a(f2, string);
                    if (bl) break block5;
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence)f.b)) {
                    j.this.a(this.b, string);
                    return;
                }
                if (TextUtils.isEmpty((CharSequence)f2.c) || !bl) return;
                try {
                    String string2 = f2.c;
                    b b2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
                    b2.a(string2);
                    HashMap hashMap = new HashMap();
                    hashMap.put((Object)"content-type", (Object)"application/json; charset=utf-8");
                    b2.d((Map<String, String>)hashMap);
                    b2.a(new com.bytedance.sdk.component.f.a.a(){

                        public void a(com.bytedance.sdk.component.f.b.c c2, com.bytedance.sdk.component.f.b b2) {
                            try {
                                f.b = b2.d();
                                j.this.a(1.this.b, string);
                                return;
                            }
                            catch (Exception exception) {
                                l.c((String)"LandingPageLog", (String)"TTWebViewClient : onPageFinished", (Throwable)exception);
                                return;
                            }
                        }

                        public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                            l.b((String)"send landing page js error", (String)iOException.toString());
                        }
                    });
                    return;
                }
                catch (Throwable throwable) {
                    l.d((String)throwable.getMessage());
                }
            }

        });
    }

    private boolean a(f f2, String string) {
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 50: {
                if (!string.equals((Object)"2")) break;
                n3 = 2;
                break;
            }
            case 49: {
                if (!string.equals((Object)"1")) break;
                n3 = 1;
                break;
            }
            case 48: {
                if (!string.equals((Object)"0")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return false;
            }
            case 2: {
                return f2.f;
            }
            case 1: {
                return f2.e;
            }
            case 0: 
        }
        return f2.d;
    }

    private String c(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    private boolean i() {
        q q2;
        return this.A && (q2 = this.n) != null && q2.bu();
    }

    /*
     * Exception decompiling
     */
    private int j() {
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

    public j a(boolean bl) {
        this.y = bl;
        return this;
    }

    public q a() {
        return this.n;
    }

    public void a(int n2) {
        if (this.C != 0L) {
            if (n2 != 1 && n2 != 3) {
                return;
            }
            this.E.incrementAndGet();
            if (!this.F.getAndSet(true)) {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", (Object)this.n.P());
                }
                catch (JSONException jSONException) {}
                this.a("click_time", jSONObject, Math.max((long)(SystemClock.elapsedRealtime() - this.C), (long)0L));
            }
        }
    }

    public void a(long l2) {
        this.q = l2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(WebView webView, int n2) {
        if (webView == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onWebProgress: ");
        stringBuilder.append(n2);
        l.b((String)"LandingPageLog", (String)stringBuilder.toString());
        if (this.C == 0L) {
            this.C = SystemClock.elapsedRealtime();
        }
        if (this.r == 0L && n2 > 0) {
            this.r = System.currentTimeMillis();
        } else if (this.s == 0L && n2 == 100) {
            this.s = System.currentTimeMillis();
        }
        if (this.b != a.length && ("landingpage".equals((Object)this.o) || "landingpage_endcard".equals((Object)this.o) || "landingpage_split_screen".equals((Object)this.o) || "landingpage_direct".equals((Object)this.o))) {
            int[] arrn;
            int n3 = this.b;
            while (n3 < (arrn = a).length && n2 >= arrn[this.b]) {
                JSONObject jSONObject;
                int n4;
                this.b = n4 = n3 + 1;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", (Object)webView.getUrl());
                    long l2 = this.c;
                    if (l2 != -1L) {
                        jSONObject.put("page_id", l2);
                    }
                    jSONObject.putOpt("render_type", (Object)"h5");
                    jSONObject.putOpt("render_type_2", (Object)0);
                    jSONObject.put("pct", arrn[n3]);
                }
                catch (Exception exception) {}
                this.a("progress_load_finish", jSONObject);
                n3 = n4;
            }
        }
        if (n2 == 100) {
            this.a(webView.getUrl(), "progress", Math.min((long)(this.s - this.r), (long)600000L));
        }
    }

    public void a(WebView webView, int n2, String string, String string2, String string3, boolean bl) {
        boolean bl2;
        e e2 = this.z;
        if (e2 != null) {
            e2.a(null);
        }
        if (!(bl2 = string3 != null && string3.startsWith("image")) && this.d != 2) {
            this.d = 3;
        }
        this.i = n2;
        this.k = string;
        this.l = string2;
        this.j = bl;
    }

    public void a(WebView webView, WebResourceRequest webResourceRequest) {
    }

    /*
     * Exception decompiling
     */
    public void a(WebView var1, String var2, Bitmap var3) {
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

    /*
     * Exception decompiling
     */
    public void a(WebView var1, String var2, boolean var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl115.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void a(SSWebView sSWebView) {
        if ("landingpage".equals((Object)this.o) || "landingpage_endcard".equals((Object)this.o) || "landingpage_split_screen".equals((Object)this.o) || "landingpage_direct".equals((Object)this.o)) {
            int n2 = o.d().ab();
            if (n2 == 0) {
                return;
            }
            if (1 + new Random().nextInt(100) > n2) {
                return;
            }
            if (sSWebView != null && sSWebView.getWebView() != null) {
                q q2;
                if (sSWebView.getVisibility() != 0) {
                    return;
                }
                Bitmap bitmap = ad.a((SSWebView)sSWebView);
                if (bitmap != null && (q2 = this.n) != null) {
                    ad.a((q)q2, (String)this.o, (String)"landing_page_blank", (Bitmap)bitmap, (String)sSWebView.getUrl(), (long)this.c);
                }
            }
        }
    }

    public void a(e e2) {
        this.z = e2;
    }

    public void a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        this.o = string;
    }

    public e b() {
        return this.z;
    }

    public void b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        this.M = string;
    }

    public void b(boolean bl) {
        this.A = bl;
    }

    public void c(boolean bl) {
        l.b((String)"LandingPageLog", (String)"onDestroy");
        WebView webView = this.x;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            }
            catch (Exception exception) {
                l.c((String)"LandingPageLog", (String)"removeJavascriptInterface exception", (Throwable)exception);
            }
        }
        if (this.f.compareAndSet(false, true)) {
            this.a(bl, "1");
            c.a(this.n, this.o, System.currentTimeMillis() - this.t, this.H, this.j());
        } else if (this.d == 2 && !this.h.get()) {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.d);
                jSONObject.put("max_scroll_percent", this.w.get());
                jSONObject.put("jump_times", this.D.getAndSet(0));
                jSONObject.put("click_times", this.E.getAndSet(0));
                jSONObject.putOpt("render_type", (Object)"h5");
                jSONObject.putOpt("render_type_2", (Object)0);
            }
            catch (JSONException jSONException) {}
            this.a("stay_page", jSONObject, 0L);
        }
        this.x = null;
    }

    public boolean c() {
        return this.A;
    }

    public void d() {
        if (this.i()) {
            this.I = SystemClock.elapsedRealtime();
            c.a(this.n, this.M);
        }
    }

    public void e() {
        if (this.i()) {
            this.J = SystemClock.elapsedRealtime();
            this.f();
        }
    }

    public void f() {
        if (!this.i()) {
            return;
        }
        if (this.J > 0L && this.K > 0L && !this.L.getAndSet(true)) {
            c.a(this.K - this.J, this.n, this.M);
        }
    }

    public void g() {
        l.b((String)"LandingPageLog", (String)"onResume");
        if (this.t == 0L) {
            this.t = System.currentTimeMillis();
        }
        this.p = System.currentTimeMillis();
    }

    public void h() {
        l.b((String)"LandingPageLog", (String)"onStop");
        if (!("landingpage".equals((Object)this.o) || "landingpage_endcard".equals((Object)this.o) || "landingpage_split_screen".equals((Object)this.o) || "landingpage_direct".equals((Object)this.o))) {
            return;
        }
        boolean bl = this.d == 2;
        if (bl) {
            JSONObject jSONObject;
            long l2;
            if (this.q <= 0L && this.c()) {
                return;
            }
            l2 = System.currentTimeMillis() - Math.max((long)this.p, (long)this.q);
            jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.d);
                jSONObject.put("max_scroll_percent", this.w.get());
                jSONObject.put("jump_times", this.D.getAndSet(0));
                jSONObject.put("click_times", this.E.getAndSet(0));
                jSONObject.putOpt("render_type", (Object)"h5");
                jSONObject.putOpt("render_type_2", (Object)0);
            }
            catch (JSONException jSONException) {}
            this.h.set(true);
            this.a("stay_page", jSONObject, Math.min((long)l2, (long)600000L));
        }
    }

    private class a {
        private a() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        /*
         * Exception decompiling
         */
        @JavascriptInterface
        public void readPercent(String var1) {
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
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
    }

}

