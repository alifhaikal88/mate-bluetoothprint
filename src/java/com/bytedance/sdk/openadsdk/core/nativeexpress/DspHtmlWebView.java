/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.SSWebView$a
 *  com.bytedance.sdk.openadsdk.core.g.e
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.model.i
 *  com.bytedance.sdk.openadsdk.core.model.j
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.b
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.b$c
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.o
 *  com.bytedance.sdk.openadsdk.core.z
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.g.e;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.b;
import com.bytedance.sdk.openadsdk.core.nativeexpress.o;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class DspHtmlWebView
extends SSWebView
implements b.c {
    protected boolean a = false;
    protected boolean b = false;
    AtomicBoolean c = new AtomicBoolean(false);
    AtomicBoolean d = new AtomicBoolean(false);
    private o e;
    private c f;
    private q g;
    private String h;
    private int i = 0;
    private List<String> j;
    private b k;
    private int l;
    private long m;

    public DspHtmlWebView(Context context) {
        super(context);
    }

    static /* synthetic */ List a(DspHtmlWebView dspHtmlWebView, List list) {
        dspHtmlWebView.j = list;
        return list;
    }

    static /* synthetic */ List b(DspHtmlWebView dspHtmlWebView) {
        return dspHtmlWebView.j;
    }

    static /* synthetic */ q c(DspHtmlWebView dspHtmlWebView) {
        return dspHtmlWebView.g;
    }

    static /* synthetic */ String d(DspHtmlWebView dspHtmlWebView) {
        return dspHtmlWebView.h;
    }

    private void q() {
        if (this.j == null) {
            com.bytedance.sdk.openadsdk.b.c.b(this.g, this.h, "dsp_html_success_url", null);
            return;
        }
        com.bytedance.sdk.openadsdk.b.c.a(new h("dsp_html_error_url"){

            /*
             * Exception decompiling
             */
            public void run() {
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
        });
    }

    public void a() {
        if (this.c.compareAndSet(false, true)) {
            this.a = true;
            this.f.a(this.getWebView());
            this.f.a(this.b);
            this.o();
            this.q();
        }
    }

    public void a(int n2, int n3) {
        JSONObject jSONObject;
        b b2 = this.k;
        if (b2 != null) {
            b2.a(n2, n3);
        }
        this.i = n3;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", n3);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.m);
        }
        catch (Throwable throwable) {}
        com.bytedance.sdk.openadsdk.b.c.b(this.g, this.h, "render_html_fail", jSONObject);
    }

    public void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.f.a(view, friendlyObstructionPurpose);
    }

    public void a(q q2, b b2, String string2) {
        this.k = b2;
        this.g = q2;
        this.h = string2;
        this.f = new c();
        this.e = new o(this.getContext());
        this.setWebViewClient((WebViewClient)new a(this));
        this.setWebChromeClient(new WebChromeClient(){

            public void onProgressChanged(WebView webView, int n2) {
                DspHtmlWebView.this.l = n2;
                super.onProgressChanged(webView, n2);
                if (n2 >= 100) {
                    DspHtmlWebView.this.a();
                }
            }
        });
        com.bytedance.sdk.component.utils.h.b().post(new Runnable(){

            public void run() {
                WebView webView = DspHtmlWebView.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener(){

                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            DspHtmlWebView.this.e.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }

        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void a(String var1_1) {
        if (TextUtils.isEmpty((CharSequence)var1_1) != false) return;
        if (this.g == null) {
            return;
        }
        if (!this.e.b()) {
            return;
        }
        var2_2 = ac.a((String)this.h);
        var3_3 = com.bytedance.sdk.component.utils.o.a((String)var1_1);
        var4_4 = null;
        if (!var3_3 && (this.g.ab() == null || TextUtils.isEmpty((CharSequence)this.g.ab().a()))) {
            var24_5 = new j();
            var24_5.a(var1_1);
            this.g.a(var24_5);
            var5_6 = null;
        } else {
            var5_6 = var1_1;
        }
        this.g.a(true);
        var6_7 = this.g;
        var7_8 = false;
        if (var6_7 == null) ** GOTO lbl-1000
        var21_9 = var6_7.ab();
        var7_8 = false;
        if (var21_9 == null) ** GOTO lbl-1000
        var22_10 = TextUtils.isEmpty((CharSequence)this.g.ab().a());
        var7_8 = false;
        if (!(var22_10 || (var7_8 = z.a((Context)this.getContext(), (q)this.g, (int)var2_2, (String)this.h, (boolean)true, null)) || TextUtils.isEmpty((CharSequence)this.g.ab().b()))) {
            var23_11 = this.g.ab().b();
            com.bytedance.sdk.openadsdk.b.c.a(this.g, this.h, "open_fallback_url", null);
            var8_12 = var23_11;
        } else lbl-1000: // 3 sources:
        {
            var8_12 = var5_6;
        }
        if (!var7_8) {
            if (TextUtils.isEmpty((CharSequence)var8_12) != false) return;
            z.a((Context)this.getContext(), (q)this.g, (int)var2_2, null, null, (String)this.h, (boolean)true, (String)var8_12);
        }
        if (this.e != null) {
            var10_13 = this.k;
            if (var10_13 != null) {
                var18_14 = var10_13.a();
                var19_15 = this.k.b();
                this.k.a((View)this, 2);
                var4_4 = var19_15;
                var11_16 = var18_14;
            } else {
                var11_16 = null;
            }
            var12_17 = this.e.a(this.getContext(), var4_4, var11_16);
            var13_18 = new HashMap();
            var13_18.put((Object)"click_scence", (Object)1);
            var15_19 = this.g;
            var16_20 = this.h;
            var17_21 = this.e.b() != false ? 1 : 2;
            com.bytedance.sdk.openadsdk.b.c.a("click", var15_19, var12_17, var16_20, true, (Map<String, Object>)var13_18, var17_21);
        }
        if ((var9_22 = this.e) == null) return;
        var9_22.a();
    }

    public void b(String string2) {
        if (this.j == null) {
            this.j = new ArrayList();
        }
        this.j.add((Object)string2);
    }

    public void l() {
        super.l();
        this.f.b();
    }

    public void o() {
        JSONObject jSONObject;
        b b2 = this.k;
        if (b2 != null) {
            b2.b_();
        }
        jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.m);
        }
        catch (Throwable throwable) {}
        com.bytedance.sdk.openadsdk.b.c.b(this.g, this.h, "render_html_success", jSONObject);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a) {
            this.f.a(this.getWebView());
        }
    }

    protected void onDetachedFromWindow() {
        JSONObject jSONObject;
        super.onDetachedFromWindow();
        jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", (double)((float)this.l / 100.0f));
        }
        catch (Throwable throwable) {}
        com.bytedance.sdk.openadsdk.b.c.b(this.g, this.h, "load_rate", jSONObject);
        this.f.a();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onVisibilityChanged(View view, int n2) {
        super.onVisibilityChanged(view, n2);
        boolean bl = n2 == 0;
        this.b = bl;
        this.f.a(bl);
    }

    public void p() {
        this.c.set(false);
        String string2 = this.g.aw();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        String string3 = e.a((String)string2);
        String string4 = TextUtils.isEmpty((CharSequence)string3) ? string2 : string3;
        this.i = 0;
        this.a(null, string4, "text/html", "UTF-8", null);
        this.m = SystemClock.elapsedRealtime();
    }

    static class a
    extends SSWebView.a {
        public static final Set<String> a = new HashSet<String>(){
            {
                this.add((Object)".jpeg");
                this.add((Object)".png");
                this.add((Object)".bmp");
                this.add((Object)".gif");
                this.add((Object)".jpg");
                this.add((Object)".webp");
            }
        };
        b.c b;

        public a(b.c c2) {
            this.b = c2;
        }

        private void a(String string2) {
            String string3;
            b.c c2;
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            int n2 = string2.lastIndexOf(".");
            if (n2 > 0 && a.contains((Object)(string3 = string2.substring(n2).toLowerCase())) && (c2 = this.b) != null) {
                c2.b(string2);
            }
        }

        private void a(String string2, int n2, String string3) {
            b.c c2 = this.b;
            if (c2 != null) {
                c2.a(106, n2);
            }
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
        }

        public void onPageFinished(WebView webView, String string2) {
            Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/nativeexpress/DspHtmlWebView$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
            this.safedk_DspHtmlWebView$a_onPageFinished_f186edbdfc2fb7e3457a585cefd890de(webView, string2);
        }

        public void onReceivedError(WebView webView, int n2, String string2, String string3) {
            super.onReceivedError(webView, n2, string2, string3);
            if (Build.VERSION.SDK_INT < 21) {
                this.a(string3, n2, string2);
                this.a(string3);
            }
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (Build.VERSION.SDK_INT >= 21 && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                this.a(webResourceRequest.getUrl().toString());
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && Build.VERSION.SDK_INT >= 21 && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    this.a(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                this.a(webResourceRequest.getUrl().toString());
            }
        }

        public void safedk_DspHtmlWebView$a_onPageFinished_f186edbdfc2fb7e3457a585cefd890de(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            b.c c2 = this.b;
            if (c2 != null) {
                c2.a();
            }
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String string2) {
            this.b.a(string2);
            return true;
        }

    }

    public static interface b {
        public View a();

        public void a(int var1, int var2);

        public void a(View var1, int var2);

        public View b();

        public void b_();
    }

    public static class c {
        protected int a = 0;
        private f b = f.a();

        c() {
        }

        public void a() {
            f f2;
            int n2 = this.a;
            if (n2 != 0 && n2 != 4 && (f2 = this.b) != null) {
                f2.d();
            }
            this.a = 4;
            this.b = null;
        }

        public void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
            f f2 = this.b;
            if (f2 != null) {
                f2.a(view, friendlyObstructionPurpose);
            }
        }

        public void a(WebView webView) {
            if (webView == null) {
                return;
            }
            if (this.a == 0) {
                if (this.b == null) {
                    this.b = f.a();
                }
                this.b.a(webView);
                this.b.b();
                this.a = 1;
            }
        }

        public void a(boolean bl) {
            f f2;
            if (this.a == 1 && bl && (f2 = this.b) != null) {
                f2.c();
                this.a = 3;
            }
        }

        public void b() {
            this.a();
        }
    }

}

