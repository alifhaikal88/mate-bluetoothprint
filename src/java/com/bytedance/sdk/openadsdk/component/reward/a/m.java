/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Paint
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.Log
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.webkit.DownloadListener
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bykv.vk.openvk.preload.falconx.loader.ILoader
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.SSWebView$a
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.common.f
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.e
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.a.j
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.core.aa
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.widget.a.c
 *  com.bytedance.sdk.openadsdk.core.widget.a.d
 *  com.bytedance.sdk.openadsdk.core.widget.a.e
 *  com.bytedance.sdk.openadsdk.core.widget.b
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.utils.d
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.bytedance.sdk.openadsdk.utils.l
 *  com.bytedance.sdk.openadsdk.utils.o
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.i;
import com.bytedance.sdk.openadsdk.b.o;
import com.bytedance.sdk.openadsdk.common.f;
import com.bytedance.sdk.openadsdk.component.reward.a.e;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.l;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class m
implements com.bytedance.sdk.openadsdk.i.g {
    private long A;
    private SparseArray<c.a> B = new SparseArray();
    private boolean C = true;
    private float D = -1.0f;
    private float E = -1.0f;
    private f F;
    private boolean G;
    private final com.bytedance.sdk.openadsdk.component.reward.a.a H;
    private boolean I = false;
    private com.bytedance.sdk.openadsdk.core.widget.a.e J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private long O = -1L;
    private long P;
    private volatile int Q = 0;
    private int R;
    private int S;
    private String T;
    private ILoader U;
    private volatile int V = 0;
    private volatile int W = 0;
    private long X = 0L;
    private String Y;
    private int Z = -1;
    com.bytedance.sdk.openadsdk.core.x a;
    com.bytedance.sdk.openadsdk.core.x b;
    protected boolean c = true;
    protected String d;
    com.bytedance.sdk.openadsdk.b.j e;
    int f = 0;
    String g = "";
    protected com.bytedance.sdk.openadsdk.b.c.e h;
    boolean i = false;
    private final q j;
    private final String k;
    private int l;
    private final boolean m;
    private int n;
    private int o;
    private SSWebView p;
    private SSWebView q;
    private boolean r = false;
    private final AtomicBoolean s = new AtomicBoolean(true);
    private boolean t;
    private boolean u;
    private boolean v;
    private View w;
    private View x;
    private float y;
    private float z;

    public m(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        this.H = a2;
        this.j = a2.a;
        this.k = a2.g;
        this.m = a2.f;
    }

    static /* synthetic */ View A(m m2) {
        return m2.x;
    }

    static /* synthetic */ View B(m m2) {
        return m2.w;
    }

    static /* synthetic */ boolean C(m m2) {
        return m2.m;
    }

    private void J() {
        this.b.a("showPlayableEndCardOverlay", null);
        this.H.X.sendEmptyMessageDelayed(600, 1000L);
    }

    private com.bytedance.sdk.openadsdk.b.c.e K() {
        int n2 = t.b(this.j) ? 3 : 2;
        String string = this.m ? "rewarded_video" : "fullscreen_interstitial_ad";
        return new o(n2, string, this.j);
    }

    static /* synthetic */ float a(m m2, float f2) {
        m2.y = f2;
        return f2;
    }

    static /* synthetic */ long a(m m2, long l2) {
        m2.A = l2;
        return l2;
    }

    static /* synthetic */ SparseArray a(m m2, SparseArray sparseArray) {
        m2.B = sparseArray;
        return sparseArray;
    }

    static /* synthetic */ View a(m m2, View view) {
        m2.x = view;
        return view;
    }

    private static String a(String string, q q2, int n2, int n3, int n4) {
        float f2 = q2.al();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            String string2;
            if (n2 == 1) {
                String string3;
                if (string.contains((CharSequence)"?")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("&");
                    string3 = stringBuilder.toString();
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("?");
                    string3 = stringBuilder.toString();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("orientation=portrait");
                string = stringBuilder.toString();
            }
            if (string.contains((CharSequence)"?")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("&");
                string2 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("?");
                string2 = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("height=");
            stringBuilder.append(n3);
            stringBuilder.append("&width=");
            stringBuilder.append(n4);
            stringBuilder.append("&aspect_ratio=");
            stringBuilder.append(f2);
            string = stringBuilder.toString();
        }
        if (!t.b(q2)) {
            string = com.bytedance.sdk.openadsdk.utils.d.a((String)string);
        }
        return string;
    }

    private void a(String string, final d d2) {
        SSWebView sSWebView = this.p;
        if (sSWebView != null && sSWebView.getWebView() != null) {
            SSWebView sSWebView2;
            SSWebView sSWebView3;
            com.bytedance.sdk.openadsdk.core.widget.a.e e2;
            com.bytedance.sdk.openadsdk.b.j j2;
            this.e = j2 = new com.bytedance.sdk.openadsdk.b.j(this.j, this.p.getWebView(), new i(){

                @Override
                public void a(int n2) {
                    if (!TextUtils.isEmpty((CharSequence)m.this.T)) {
                        c.a.a(m.this.R, m.this.Q, m.this.W, m.this.V - m.this.W, m.this.j, "landingpage_endcard", n2);
                    }
                }
            }, this.S).a(true);
            if (this.o()) {
                string = "landingpage_endcard";
            }
            j2.a(string);
            this.e.b(this.k);
            this.e.b(true);
            Context context = com.bytedance.sdk.openadsdk.core.o.a();
            com.bytedance.sdk.openadsdk.core.x x2 = this.a;
            String string2 = this.j.Y();
            com.bytedance.sdk.openadsdk.b.j j3 = this.e;
            boolean bl = this.j.G() || t.b(this.j);
            this.J = e2 = new com.bytedance.sdk.openadsdk.core.widget.a.e(context, x2, string2, j3, bl){

                public void onLoadResource(WebView webView, String string) {
                    super.onLoadResource(webView, string);
                    CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                }

                public void onPageFinished(WebView webView, String string) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/m$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                    this.safedk_m$5_onPageFinished_00ff5637f4585c428ddc71e5b9c15ce9(webView, string);
                }

                public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
                    super.onPageStarted(webView, string, bitmap);
                    if (m.this.h != null) {
                        m.this.h.e();
                    }
                    m.b((m)m.this).I.c(string);
                    d d22 = d2;
                    if (d22 != null) {
                        d22.a(webView, string, bitmap);
                    }
                }

                /*
                 * Exception decompiling
                 */
                public void onReceivedError(WebView var1, int var2, String var3, String var4) {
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

                /*
                 * Exception decompiling
                 */
                public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl85.1 : ALOAD_3 : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

                /*
                 * Exception decompiling
                 */
                public void onReceivedHttpError(WebView var1, WebResourceRequest var2, WebResourceResponse var3) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl99.1 : ALOAD_2 : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

                public void safedk_m$5_onPageFinished_00ff5637f4585c428ddc71e5b9c15ce9(WebView webView, String string) {
                    super.onPageFinished(webView, string);
                    m.this.t = true;
                    DeviceUtils.AudioInfoReceiver.a(m.this);
                    m.this.Z = DeviceUtils.f();
                    if (m.this.h != null) {
                        m.this.h.f();
                    }
                    m.b((m)m.this).I.b(string);
                    d d22 = d2;
                    if (d22 != null) {
                        d22.a(webView, string);
                    }
                }

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public WebResourceResponse safedk_m$5_shouldInterceptRequest_08c8f6ebc9bae1d4e4b3e41c4cbf031d(WebView webView, String string) {
                    WebResourceResponseModel webResourceResponseModel;
                    block7 : {
                        if (t.b(m.this.j)) {
                            long l2 = System.currentTimeMillis();
                            String string2 = m.this.j.K().l();
                            String string3 = m.this.j.K().m();
                            WebResourceResponse webResourceResponse = com.bytedance.sdk.openadsdk.core.video.b.a.a().a(string3, string2, string);
                            long l3 = System.currentTimeMillis();
                            if (m.this.h == null) return webResourceResponse;
                            f.a a2 = com.bytedance.sdk.component.adexpress.c.f.a(string);
                            int n2 = webResourceResponse != null ? 1 : 2;
                            if (a2 == f.a.a) {
                                m.this.h.a(string, l2, l3, n2);
                                return webResourceResponse;
                            }
                            if (a2 != f.a.c) return webResourceResponse;
                            m.this.h.b(string, l2, l3, n2);
                            return webResourceResponse;
                        }
                        try {
                            if (TextUtils.isEmpty((CharSequence)m.this.T)) {
                                return super.shouldInterceptRequest(webView, string);
                            }
                            m.l(m.this);
                            webResourceResponseModel = com.bytedance.sdk.openadsdk.d.b.a().a(m.this.U, m.this.T, string);
                            if (webResourceResponseModel == null) break block7;
                        }
                        catch (Throwable throwable) {
                            com.bytedance.sdk.component.utils.l.c("TTAD.RFWVM", "shouldInterceptRequest url error", throwable);
                            return super.shouldInterceptRequest(webView, string);
                        }
                        if (webResourceResponseModel.getWebResourceResponse() == null) break block7;
                        m.n(m.this);
                        com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "GeckoLog: hit++");
                        return webResourceResponseModel.getWebResourceResponse();
                    }
                    if (webResourceResponseModel == null) return super.shouldInterceptRequest(webView, string);
                    if (webResourceResponseModel.getMsg() != 2) return super.shouldInterceptRequest(webView, string);
                    m.o(m.this);
                    return super.shouldInterceptRequest(webView, string);
                }

                public WebResourceResponse safedk_m$5_shouldInterceptRequest_f1078127e61b9dfa8b35656fafa1cd3b(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        WebResourceResponse webResourceResponse = this.shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                        return webResourceResponse;
                    }
                    catch (Throwable throwable) {
                        com.bytedance.sdk.component.utils.l.c("TTAD.RFWVM", "shouldInterceptRequest error1", throwable);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/m$5;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)this.safedk_m$5_shouldInterceptRequest_f1078127e61b9dfa8b35656fafa1cd3b(webView, webResourceRequest));
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/m$5;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)this.safedk_m$5_shouldInterceptRequest_08c8f6ebc9bae1d4e4b3e41c4cbf031d(webView, string));
                }
            };
            this.p.setWebViewClient((WebViewClient)e2);
            this.J.a(this.j);
            com.bytedance.sdk.openadsdk.core.widget.a.e e3 = this.J;
            String string3 = this.m ? "rewarded_video" : "fullscreen_interstitial_ad";
            e3.a(string3);
            if (this.j.G() && (sSWebView2 = this.p) != null && sSWebView2.getWebView() != null) {
                this.p.getWebView().setOnTouchListener(new View.OnTouchListener(){
                    private final int b = com.bytedance.sdk.openadsdk.core.o.b();

                    /*
                     * Exception decompiling
                     */
                    public boolean onTouch(View var1, MotionEvent var2) {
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
            if ((sSWebView3 = this.p) != null) {
                sSWebView3.setWebChromeClient((WebChromeClient)new com.bytedance.sdk.openadsdk.core.widget.a.d(this.a, this.e){

                    public void onProgressChanged(WebView webView, int n2) {
                        super.onProgressChanged(webView, n2);
                        d d22 = d2;
                        if (d22 != null) {
                            d22.a(webView, n2);
                        }
                    }
                });
            }
            this.a(this.p);
            if (Build.VERSION.SDK_INT >= 24) {
                this.p.setLayerType(1, null);
            }
            this.p.setBackgroundColor(-1);
            this.p.setDisplayZoomControls(false);
        }
        this.e();
    }

    static /* synthetic */ boolean a(m m2, String string) {
        return m2.a(string);
    }

    private boolean a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return true;
        }
        return this.j.G() && string.endsWith(".mp4");
    }

    static /* synthetic */ float b(m m2, float f2) {
        m2.z = f2;
        return f2;
    }

    static /* synthetic */ float c(m m2, float f2) {
        m2.D = f2;
        return f2;
    }

    static /* synthetic */ float d(m m2, float f2) {
        m2.E = f2;
        return f2;
    }

    static /* synthetic */ boolean d(m m2, boolean bl) {
        m2.u = bl;
        return bl;
    }

    static /* synthetic */ String f(m m2) {
        return m2.Y;
    }

    static /* synthetic */ boolean f(m m2, boolean bl) {
        m2.C = bl;
        return bl;
    }

    static /* synthetic */ boolean g(m m2, boolean bl) {
        m2.r = bl;
        return bl;
    }

    static /* synthetic */ int l(m m2) {
        int n2 = m2.V;
        m2.V = n2 + 1;
        return n2;
    }

    static /* synthetic */ int n(m m2) {
        int n2 = m2.W;
        m2.W = n2 + 1;
        return n2;
    }

    static /* synthetic */ int o(m m2) {
        int n2 = m2.Q;
        m2.Q = n2 + 1;
        return n2;
    }

    static /* synthetic */ AtomicBoolean p(m m2) {
        return m2.s;
    }

    static /* synthetic */ long q(m m2) {
        return m2.A;
    }

    static /* synthetic */ float r(m m2) {
        return m2.y;
    }

    static /* synthetic */ float s(m m2) {
        return m2.z;
    }

    static /* synthetic */ float t(m m2) {
        return m2.D;
    }

    static /* synthetic */ float u(m m2) {
        return m2.E;
    }

    static /* synthetic */ boolean v(m m2) {
        return m2.G;
    }

    static /* synthetic */ f w(m m2) {
        return m2.F;
    }

    static /* synthetic */ SparseArray x(m m2) {
        return m2.B;
    }

    static /* synthetic */ boolean y(m m2) {
        return m2.r;
    }

    static /* synthetic */ boolean z(m m2) {
        return m2.C;
    }

    public void A() {
        com.bytedance.sdk.openadsdk.b.j j2 = this.e;
        if (j2 != null) {
            j2.a(System.currentTimeMillis());
        }
    }

    public boolean B() {
        return this.i;
    }

    public void C() {
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 != null) {
            e2.c();
            this.h.d();
        }
    }

    public void D() {
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 != null) {
            e2.j();
        }
    }

    public boolean E() {
        com.bytedance.sdk.openadsdk.core.x x2 = this.a;
        if (x2 == null) {
            return false;
        }
        return x2.i();
    }

    public void F() {
        ad.a((View)this.p, 0);
        ad.a((View)this.q, 8);
    }

    public void G() {
        com.bytedance.sdk.openadsdk.b.c.b(this.j, this.k, "use_second_endcard", null);
        this.M = true;
        this.O = SystemClock.elapsedRealtime();
        try {
            this.a.a("click_endcard_close", null);
        }
        catch (Exception exception) {}
    }

    public boolean H() {
        SSWebView sSWebView = this.p;
        return sSWebView == null || sSWebView.getWebView() == null;
        {
        }
    }

    public void I() {
        com.bytedance.sdk.openadsdk.b.j j2 = this.e;
        if (j2 != null) {
            j2.e();
        }
    }

    public void a() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.l = this.H.j;
        this.n = this.H.l;
        this.o = this.H.m;
        long l2 = SystemClock.elapsedRealtime();
        this.b();
        this.X = SystemClock.elapsedRealtime() - l2;
    }

    public void a(float f2) {
        ad.a((View)this.p, f2);
    }

    @Override
    public void a(int n2) {
        int n3 = this.Z;
        if (n3 <= 0 && n2 > 0) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "onVolumeChanged >>>> become unmuted, notify h5");
            this.d(false);
        } else if (n3 > 0 && n2 == 0) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "onVolumeChanged >>>> become mute notification h5");
            this.d(true);
        }
        this.Z = n2;
    }

    public void a(int n2, int n3) {
        if (this.a != null) {
            if (this.H.V.isFinishing()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", n2);
                jSONObject.put("height", n3);
                this.a.a("resize", jSONObject);
                return;
            }
            catch (Exception exception) {
                Log.e((String)"TTAD.RFWVM", (String)"", (Throwable)exception);
            }
        }
    }

    public void a(DownloadListener downloadListener) {
        SSWebView sSWebView = this.p;
        if (sSWebView != null) {
            if (downloadListener == null) {
                return;
            }
            sSWebView.setDownloadListener(downloadListener);
        }
    }

    public void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.a.c.a((Context)this.H.V).a(false).b(false).a(sSWebView.getWebView());
        sSWebView.setUserAgentString(l.a((WebView)sSWebView.getWebView(), (int)5509));
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.setMixedContentMode(0);
        }
    }

    public void a(f f2) {
        this.F = f2;
    }

    public void a(com.bytedance.sdk.openadsdk.core.x x2, boolean bl) {
        if (this.a != null) {
            if (this.H.V.isFinishing()) {
                return;
            }
            x2.b(bl);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.x x2, boolean bl, boolean bl2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", bl);
            jSONObject.put("endcard_show", bl2);
            x2.a("endcard_control_event", jSONObject);
        }
        catch (Exception exception) {}
    }

    public void a(Boolean bl, com.bytedance.sdk.openadsdk.i.e e2, String string) {
        com.bytedance.sdk.openadsdk.core.x x2;
        if (this.p == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (t.b(this.j)) {
            hashMap.put((Object)"click_scence", (Object)3);
        } else {
            hashMap.put((Object)"click_scence", (Object)2);
        }
        this.h = this.K();
        this.a = new com.bytedance.sdk.openadsdk.core.x((Context)this.H.V);
        String string2 = this.j.bb();
        com.bytedance.sdk.openadsdk.core.x x3 = this.a.b(this.p).a(this.j).d(this.j.Y()).e(this.j.ac());
        boolean bl2 = bl;
        int n2 = 7;
        int n3 = bl2 ? 7 : 5;
        com.bytedance.sdk.openadsdk.core.x x4 = x3.b(n3).a(new b((View)this.p)).f(string2).a(this.p);
        String string3 = this.o() ? "landingpage_endcard" : string;
        x4.c(string3).a((Map<String, Object>)hashMap).a(this.h).a(new com.bytedance.sdk.openadsdk.core.widget.b(){

            public void a() {
                if (m.this.J != null) {
                    m.this.J.a();
                }
            }
        });
        HashMap hashMap2 = new HashMap();
        if (t.c(this.j)) {
            hashMap2.put((Object)"click_scence", (Object)2);
        }
        this.b = x2 = new com.bytedance.sdk.openadsdk.core.x((Context)this.H.V);
        com.bytedance.sdk.openadsdk.core.x x5 = x2.b(this.q).a(this.j).d(this.j.Y()).e(this.j.ac());
        if (!bl.booleanValue()) {
            n2 = 5;
        }
        com.bytedance.sdk.openadsdk.core.x x6 = x5.b(n2).a(new b((View)this.q)).a(this.q).f(string2);
        if (this.o()) {
            string = "landingpage_endcard";
        }
        x6.c(string).a((Map<String, Object>)hashMap2).a(this.h).a(new com.bytedance.sdk.openadsdk.core.widget.b(){

            public void a() {
                if (m.this.J != null) {
                    m.this.J.a();
                }
            }
        }).a(new x.a(){

            @Override
            public void a() {
                View view;
                View.OnClickListener onClickListener;
                m.this.K = true;
                m.b((m)m.this).X.removeMessages(600);
                m.b((m)m.this).R.d(false);
                m.b((m)m.this).D.set(true);
                m.b((m)m.this).Y.p();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onOverlayRendFinish: hasClicked=");
                stringBuilder.append(m.this.j.bj());
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", stringBuilder.toString());
                if (!m.this.j.bj() && ac.h(t.a(m.this.j)) && (onClickListener = (View.OnClickListener)(view = m.b((m)m.this).T.j()).getTag(view.getId())) != null) {
                    a a2 = new a(m.this.H, view, onClickListener);
                    view.setOnClickListener((View.OnClickListener)a2);
                    view.setOnTouchListener((View.OnTouchListener)a2);
                }
            }
        });
        this.a.a(new c(this.p));
        this.b.a(new c(this.q));
        this.a.a(this.H.T.j()).a(this.H.q).a(e2).a(this.H.I.o()).a(new com.bytedance.sdk.openadsdk.i.b(){

            @Override
            public void a() {
                m.this.N = true;
                m.b((m)m.this).T.j().performClick();
            }

            @Override
            public void a(boolean bl, int n2, String string) {
                if (bl) {
                    m.b((m)m.this).I.c();
                }
                if (q.b(m.b((m)m.this).a) && !t.b(m.b((m)m.this).a)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("TimeTrackLog report from js ");
                    stringBuilder.append(bl);
                    com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", stringBuilder.toString());
                    m.this.a(bl, n2, string);
                }
            }
        });
        this.a.f(this.L);
        this.b.a(this.H.T.j()).a(new com.bytedance.sdk.openadsdk.i.b(){

            @Override
            public void a() {
                m.this.N = true;
                m.b((m)m.this).T.j().performClick();
            }

            @Override
            public void a(boolean bl, int n2, String string) {
            }
        });
    }

    public void a(String string, final com.bytedance.sdk.openadsdk.core.video.c.b b2) {
        this.a(string, new d(){

            /*
             * Exception decompiling
             */
            @Override
            public void a(WebView var1, int var2) {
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

            @Override
            public void a(WebView webView, String string) {
                if (m.b((m)m.this).V.isFinishing()) {
                    return;
                }
                m.b((m)m.this).I.f(m.this.p());
            }

            @Override
            public void a(WebView webView, String string, Bitmap bitmap) {
                if (!m.this.I && t.k(m.b((m)m.this).a)) {
                    m.this.I = true;
                    m.b((m)m.this).I.a(m.b((m)m.this).o, m.b((m)m.this).a, m.b((m)m.this).V.o());
                    if (!t.c(m.this.j)) {
                        m.b((m)m.this).X.sendEmptyMessageDelayed(600, 1000L * (long)m.b((m)m.this).I.j());
                    }
                    m.b((m)m.this).I.g();
                    m.b((m)m.this).V.b();
                }
            }
        });
        if (t.k(this.H.a)) {
            this.a(this.q);
            this.H.I.a(new DownloadListener(){

                public void onDownloadStart(String string, String string2, String string3, String string4, long l2) {
                    m.b((m)m.this).H.b();
                    com.bytedance.sdk.openadsdk.core.video.c.b b22 = b2;
                    if (b22 != null) {
                        b22.r();
                    }
                }
            });
        }
        this.H.I.a(this.H.q);
        this.a(new DownloadListener(){

            public void onDownloadStart(String string, String string2, String string3, String string4, long l2) {
                m.b((m)m.this).H.b();
                com.bytedance.sdk.openadsdk.core.video.c.b b22 = b2;
                if (b22 != null) {
                    b22.r();
                }
            }
        });
    }

    public void a(boolean bl) {
        this.c = bl;
    }

    public void a(boolean bl, int n2, String string) {
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 == null) {
            return;
        }
        if (bl) {
            e2.b();
            return;
        }
        e2.a(n2, string);
    }

    public void a(boolean bl, boolean bl2) {
        this.a(this.a, bl, bl2);
    }

    void b() {
        SSWebView sSWebView;
        boolean bl;
        f f2;
        SSWebView sSWebView2;
        this.w = this.H.V.findViewById(16908290);
        this.G = bl = this.H.s;
        if (bl && (f2 = this.F) != null) {
            this.p = f2.d();
        } else {
            SSWebView sSWebView3;
            this.p = sSWebView3 = (SSWebView)this.H.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.n);
            if (sSWebView3 != null && !q.a(this.j)) {
                this.p.c_();
            } else {
                ad.a((View)this.p, 8);
            }
        }
        this.q = sSWebView = (SSWebView)this.H.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.o);
        if (sSWebView != null && t.b(this.j)) {
            this.q.c_();
            this.q.setDisplayZoomControls(false);
        } else {
            ad.a((View)this.q, 8);
        }
        SSWebView sSWebView4 = this.p;
        if (sSWebView4 != null) {
            sSWebView4.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener(){

                public void onGlobalLayout() {
                    if (m.this.p != null) {
                        if (m.this.p.getViewTreeObserver() == null) {
                            return;
                        }
                        m.this.p.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)this);
                        int n2 = m.this.p.getMeasuredWidth();
                        int n3 = m.this.p.getMeasuredHeight();
                        if (m.this.p.getVisibility() == 0) {
                            m.this.a(n2, n3);
                        }
                    }
                }
            });
        }
        if ((sSWebView2 = this.q) != null) {
            sSWebView2.setLandingPage(true);
            SSWebView sSWebView5 = this.q;
            String string = t.b(this.j) ? this.k : "landingpage_endcard";
            sSWebView5.setTag(string);
            this.q.setWebViewClient((WebViewClient)new SSWebView.a());
            this.q.setMaterialMeta(this.j.aJ());
        }
    }

    public void b(int n2) {
        ad.a((View)this.p, n2);
        SSWebView sSWebView = this.p;
        if (sSWebView != null) {
            ad.a((View)sSWebView.getWebView(), n2);
        }
        if (this.p != null && (this.j.G() || t.b(this.j))) {
            this.p.setLandingPage(true);
            SSWebView sSWebView2 = this.p;
            String string = t.b(this.j) ? this.k : "landingpage_endcard";
            sSWebView2.setTag(string);
            this.p.setMaterialMeta(this.j.aJ());
        }
        if (n2 == 0 && t.c(this.j)) {
            this.f();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(com.bytedance.sdk.openadsdk.core.x x2, boolean bl) {
        try {
            this.H.I.d(bl);
            JSONObject jSONObject = new JSONObject();
            int n2 = bl ? 1 : 0;
            jSONObject.put("viewStatus", n2);
            x2.a("viewableChange", jSONObject);
            return;
        }
        catch (Exception exception) {}
    }

    public void b(boolean bl) {
        this.a(this.a, bl);
    }

    public void c(boolean bl) {
        this.b(this.a, bl);
    }

    public boolean c() {
        return this.N;
    }

    /*
     * Exception decompiling
     */
    public void d(boolean var1) {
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

    public boolean d() {
        return this.M;
    }

    public void e() {
        q q2 = this.j;
        if (q2 != null && !q2.bu() && this.U == null && this.o()) {
            int n2;
            this.T = this.j.af();
            this.U = com.bytedance.sdk.openadsdk.d.b.a().b();
            this.R = n2 = com.bytedance.sdk.openadsdk.d.b.a().a(this.U, this.T);
            int n3 = n2 > 0 ? 2 : 0;
            this.S = n3;
            if (!TextUtils.isEmpty((CharSequence)this.T)) {
                c.a.a(this.X, this.j, "landingpage_endcard", this.U, this.T);
            }
        }
        if (!TextUtils.isEmpty((CharSequence)this.d) && this.d.contains((CharSequence)"play.google.com/store") || com.bytedance.sdk.openadsdk.core.model.o.d(this.j)) {
            this.i = true;
            return;
        }
        if (this.p != null && this.c && !TextUtils.isEmpty((CharSequence)this.d) && !q.a(this.j)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.d);
            stringBuilder.append("&is_pre_render=1");
            String string = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("preLoadEndCard: ");
            stringBuilder2.append(string);
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", stringBuilder2.toString());
            com.bytedance.sdk.openadsdk.b.j j2 = this.e;
            if (j2 != null) {
                j2.d();
            }
            com.bytedance.sdk.openadsdk.utils.o.a((SSWebView)this.p, (String)string);
        }
    }

    public void f() {
        String string;
        com.bykv.vk.openvk.component.video.api.c.b b2 = this.j.K();
        if (b2 == null) {
            return;
        }
        this.Y = string = b2.l();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        this.Y = m.a(this.Y, this.j, this.l, this.o, this.n);
        Context context = com.bytedance.sdk.openadsdk.core.o.a();
        com.bytedance.sdk.openadsdk.core.x x2 = this.b;
        String string2 = this.j.Y();
        com.bytedance.sdk.openadsdk.b.j j2 = this.e;
        boolean bl = this.j.G() || t.b(this.j);
        com.bytedance.sdk.openadsdk.core.widget.a.e e2 = new com.bytedance.sdk.openadsdk.core.widget.a.e(context, x2, string2, j2, bl){

            public void onLoadResource(WebView webView, String string) {
                super.onLoadResource(webView, string);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public void onPageFinished(WebView webView, String string) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/m$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                this.safedk_m$2_onPageFinished_6b3f041b3ea7e76826c68485c9ff1d5f(webView, string);
            }

            public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
                super.onPageStarted(webView, string, bitmap);
                if (m.this.h != null) {
                    m.this.h.e();
                }
            }

            /*
             * Exception decompiling
             */
            public void onReceivedError(WebView var1, int var2, String var3, String var4) {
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

            /*
             * Exception decompiling
             */
            public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50.1 : ALOAD_3 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

            /*
             * Exception decompiling
             */
            public void onReceivedHttpError(WebView var1, WebResourceRequest var2, WebResourceResponse var3) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63.1 : ALOAD_2 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

            public void safedk_m$2_onPageFinished_6b3f041b3ea7e76826c68485c9ff1d5f(WebView webView, String string) {
                super.onPageFinished(webView, string);
                if (m.this.h != null) {
                    m.this.h.f();
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
            }
        };
        this.q.setWebViewClient((WebViewClient)e2);
        this.q.setWebChromeClient((WebChromeClient)new com.bytedance.sdk.openadsdk.core.widget.a.d(this.b, this.e){

            public void onProgressChanged(WebView webView, int n2) {
                super.onProgressChanged(webView, n2);
                if (m.b((m)m.this).s && m.b((m)m.this).P != null) {
                    m.b((m)m.this).P.a(webView, n2);
                }
            }
        });
        com.bytedance.sdk.openadsdk.utils.o.a((SSWebView)this.q, (String)this.Y);
        this.u = true;
    }

    public void g() {
        this.s.set(this.u);
        if (this.q.getVisibility() == 0 && this.u) {
            this.J();
            return;
        }
        this.H.R.c(false);
        this.H.I.e();
        this.a(this.a, true, false);
        this.b(this.a, false);
        this.a(this.a, false);
        this.p.l();
        if (this.u) {
            this.q.setVisibility(0);
            this.a(this.b, this.H.d, true);
            this.b(this.b, true);
            this.a(this.b, true);
            this.H.X.removeMessages(600);
            if (!this.H.S.a(this.H.Y)) {
                this.H.Y.x();
                return;
            }
        } else {
            this.H.S.d();
        }
    }

    public SSWebView h() {
        return this.p;
    }

    public SSWebView i() {
        return this.q;
    }

    public com.bytedance.sdk.openadsdk.core.x j() {
        return this.a;
    }

    public com.bytedance.sdk.openadsdk.core.x k() {
        return this.b;
    }

    public com.bytedance.sdk.openadsdk.b.j l() {
        return this.e;
    }

    public void m() {
        String string;
        String string2;
        this.d = string2 = t.f(this.j);
        this.d = string = m.a(string2, this.j, this.l, this.o, this.n);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.L = this.d.contains((CharSequence)"use_second_endcard=1");
        }
    }

    public void n() {
        com.bytedance.sdk.openadsdk.b.j j2;
        long l2;
        com.bytedance.sdk.openadsdk.core.x x2;
        com.bytedance.sdk.openadsdk.core.x x3;
        SSWebView sSWebView;
        SSWebView sSWebView2 = this.p;
        if (sSWebView2 != null) {
            aa.a((WebView)sSWebView2.getWebView());
        }
        if ((sSWebView = this.q) != null) {
            aa.a((WebView)sSWebView.getWebView());
        }
        if ((l2 = this.P) > 0L) {
            if (this.O > 0L) {
                this.P = l2 + (SystemClock.elapsedRealtime() - this.O);
            }
            com.bytedance.sdk.openadsdk.b.c.a(this.H.a, this.k, "second_endcard_duration", null, this.P);
        }
        this.p = null;
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        boolean bl = true;
        if (e2 != null && !com.bytedance.sdk.openadsdk.core.model.o.c(this.j)) {
            this.h.a(bl);
            this.h.l();
        }
        if ((x2 = this.a) != null) {
            x2.m();
        }
        if ((x3 = this.b) != null) {
            x3.m();
        }
        if ((j2 = this.e) != null) {
            if (!this.j.G() && !t.b(this.j)) {
                bl = false;
            }
            j2.c(bl);
        }
        DeviceUtils.AudioInfoReceiver.b(this);
    }

    public boolean o() {
        String string = this.d;
        if (string == null) {
            return false;
        }
        try {
            boolean bl = Uri.parse((String)string).getQueryParameterNames().contains((Object)"show_landingpage");
            return bl;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public boolean p() {
        return this.s.get();
    }

    public void q() {
        com.bytedance.sdk.openadsdk.b.j j2;
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 != null) {
            e2.i();
        }
        if ((j2 = this.e) != null) {
            j2.h();
        }
    }

    public void r() {
        SSWebView sSWebView;
        com.bytedance.sdk.openadsdk.core.x x2;
        SSWebView sSWebView2 = this.p;
        if (sSWebView2 != null) {
            sSWebView2.k();
        }
        if ((sSWebView = this.q) != null) {
            sSWebView.k();
        }
        if (this.O > 0L) {
            this.P += SystemClock.elapsedRealtime() - this.O;
            this.O = 0L;
        }
        if ((x2 = this.a) != null) {
            x2.l();
            this.a.b(false);
            this.b(this.a, false);
            this.a(this.a, true, false);
        }
        if (this.b != null && t.c(this.j)) {
            this.b.l();
            this.b.b(false);
            this.b(this.b, false);
            this.a(this.b, true, false);
        }
    }

    public void s() {
        com.bytedance.sdk.openadsdk.b.j j2;
        SSWebView sSWebView;
        com.bytedance.sdk.openadsdk.core.x x2;
        SSWebView sSWebView2 = this.p;
        if (sSWebView2 != null) {
            sSWebView2.i();
        }
        if ((sSWebView = this.q) != null) {
            sSWebView.i();
        }
        if (this.O == 0L) {
            this.O = SystemClock.elapsedRealtime();
        }
        if ((x2 = this.a) != null) {
            x2.k();
            SSWebView sSWebView3 = this.p;
            if (sSWebView3 != null) {
                if (sSWebView3.getVisibility() == 0) {
                    this.a.b(true);
                    this.b(this.a, true);
                    this.a(this.a, false, true);
                } else {
                    this.a.b(false);
                    this.b(this.a, false);
                    this.a(this.a, true, false);
                }
            }
        }
        if (this.b != null && t.c(this.j)) {
            this.b.k();
            SSWebView sSWebView4 = this.q;
            if (sSWebView4 != null) {
                if (sSWebView4.getVisibility() == 0) {
                    this.b.b(true);
                    this.b(this.b, true);
                    this.a(this.b, false, true);
                    if (!this.K && this.H.a.bj()) {
                        this.J();
                    }
                } else {
                    this.b.b(false);
                    this.b(this.b, false);
                    this.a(this.b, true, false);
                }
            }
        }
        if ((j2 = this.e) != null) {
            j2.g();
        }
    }

    public int t() {
        return this.f;
    }

    public String u() {
        return this.g;
    }

    public String v() {
        return this.d;
    }

    public boolean w() {
        return this.L && !this.M && this.s.get() && this.t;
    }

    public void x() {
    }

    public void y() {
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 != null) {
            e2.h();
        }
    }

    public void z() {
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.h;
        if (e2 != null) {
            e2.g();
        }
    }

    private static class a
    extends com.bytedance.sdk.openadsdk.core.b.a
    implements b.a {
        private final View.OnClickListener G;
        private final com.bytedance.sdk.openadsdk.component.reward.a.a a;
        private final View b;

        public a(com.bytedance.sdk.openadsdk.component.reward.a.a a2, View view, View.OnClickListener onClickListener) {
            TTBaseVideoActivity tTBaseVideoActivity = a2.V;
            q q2 = a2.a;
            String string = a2.g;
            int n2 = a2.f ? 7 : 5;
            super((Context)tTBaseVideoActivity, q2, string, n2);
            this.a = a2;
            this.b = view;
            this.G = onClickListener;
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"close_auto_click", (Object)true);
            hashMap.put((Object)"click_scence", (Object)2);
            this.a((Map)hashMap);
            this.a(a2.H.c());
            this.a((b.a)this);
        }

        public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
            if (this.e.bj()) {
                this.G.onClick(view);
                this.b.setOnTouchListener(null);
                this.b.setOnClickListener(this.G);
                return;
            }
            super.a(view, f2, f3, f4, f5, sparseArray, bl);
            this.a.V.onRewardBarClick(view);
        }

        @Override
        public void a(View view, int n2) {
            this.b.setOnTouchListener(null);
            this.b.setOnClickListener(this.G);
        }
    }

    private static class b
    implements com.bytedance.sdk.openadsdk.i.a {
        private final View a;

        public b(View view) {
            this.a = view;
        }

        @Override
        public int a() {
            View view = this.a;
            int n2 = view != null ? view.getMeasuredHeight() : -1;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mWebView height is ");
            stringBuilder.append(n2);
            com.bytedance.sdk.component.utils.l.c("TTAndroidObject", stringBuilder.toString());
            if (n2 <= 0) {
                n2 = ad.d(com.bytedance.sdk.openadsdk.core.o.a());
            }
            return n2;
        }

        @Override
        public int b() {
            View view = this.a;
            int n2 = view != null ? view.getMeasuredWidth() : -1;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mWebView width is ");
            stringBuilder.append(n2);
            com.bytedance.sdk.component.utils.l.c("TTAndroidObject", stringBuilder.toString());
            if (n2 <= 0) {
                n2 = ad.c(com.bytedance.sdk.openadsdk.core.o.a());
            }
            return n2;
        }
    }

    private static class c
    implements com.bytedance.sdk.openadsdk.i.i {
        private final SSWebView a;

        private c(SSWebView sSWebView) {
            this.a = sSWebView;
        }

        @Override
        public void a() {
            SSWebView sSWebView = this.a;
            if (sSWebView == null) {
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "webView has destroy when onPauseWebView");
                return;
            }
            sSWebView.k();
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "js make webView onPause OK");
        }

        @Override
        public void b() {
            SSWebView sSWebView = this.a;
            if (sSWebView == null) {
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "webView has destroy when onPauseWebViewTimers");
                return;
            }
            sSWebView.n();
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "js make webView pauseTimers OK");
        }
    }

    public static interface d {
        public void a(WebView var1, int var2);

        public void a(WebView var1, String var2);

        public void a(WebView var1, String var2, Bitmap var3);
    }

}

