/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.net.http.SslError
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Locale
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.widget.a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.a.c;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.l;
import com.com.bytedance.overseas.sdk.a.a;
import com.com.bytedance.overseas.sdk.a.b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

public class e
extends SSWebView.a {
    private static final HashSet<String> n;
    private final boolean a;
    private String b;
    protected final x c;
    protected final Context d;
    protected final String e;
    protected j f;
    protected boolean g = true;
    protected boolean h = true;
    private i i;
    private Map<String, Object> j;
    private boolean k;
    private JSONObject l;
    private q m;

    static {
        HashSet hashSet;
        n = hashSet = new HashSet();
        hashSet.add((Object)"png");
        hashSet.add((Object)"ico");
        hashSet.add((Object)"jpg");
        hashSet.add((Object)"gif");
        hashSet.add((Object)"svg");
        hashSet.add((Object)"jpeg");
    }

    public e(Context context, x x2, String string, j j2, boolean bl) {
        this.d = context;
        this.c = x2;
        this.e = string;
        this.f = j2;
        this.a = bl;
    }

    private void a(String string, String string2) {
        if ((this.e(string) || "market".equals((Object)string)) && (this.i != null || this.l != null) && this.b(string2)) {
            this.a();
        }
        this.i = null;
        this.l = null;
    }

    protected static String d(String string) {
        if (string == null) {
            return null;
        }
        int n2 = string.lastIndexOf(46);
        if (n2 >= 0) {
            if (n2 == -1 + string.length()) {
                return null;
            }
            String string2 = string.substring(n2);
            if (string2 == null) {
                return null;
            }
            if (n.contains((Object)string2.toLowerCase(Locale.getDefault()))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("image/");
                stringBuilder.append(string2);
                return stringBuilder.toString();
            }
        }
        return null;
    }

    private boolean e(String string) {
        if (!o.f(this.m)) {
            return false;
        }
        return TextUtils.equals((CharSequence)this.m.aO(), (CharSequence)string);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.bytedance.sdk.openadsdk");
        context.startActivity(intent);
    }

    public void a() {
        if (!TextUtils.isEmpty((CharSequence)this.b) && o.e(this.m)) {
            if (this.k) {
                return;
            }
            i i2 = this.i;
            if (i2 != null) {
                com.bytedance.sdk.openadsdk.b.c.a("click", this.m, i2, this.b, true, this.j, 1);
                this.k = true;
                return;
            }
            JSONObject jSONObject = this.l;
            if (jSONObject != null) {
                com.bytedance.sdk.openadsdk.b.c.a(this.m, this.b, "click", jSONObject);
                this.k = true;
            }
        }
    }

    public void a(i i2) {
        this.i = i2;
    }

    public void a(q q2) {
        this.m = q2;
    }

    public void a(String string) {
        this.b = string;
    }

    public void a(Map<String, Object> map) {
        this.j = map;
    }

    public void a(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public boolean b(String string) {
        boolean bl;
        block7 : {
            block6 : {
                String string2;
                if (this.d == null) {
                    return false;
                }
                q q2 = this.m;
                String string3 = "";
                if (q2 != null && q2.aa() != null) {
                    string3 = this.m.aa().c();
                    string2 = this.m.aa().a();
                } else {
                    string2 = string3;
                }
                if (a.a(string, this.d, this.b, this.m, null) || a.a(this.m, string3, this.d, this.b, null)) break block6;
                boolean bl2 = b.a(this.d, string2, string3, this.b, this.m);
                bl = false;
                if (!bl2) break block7;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    public boolean c(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public void onLoadResource(WebView webView, String string) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/a/e;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
        this.safedk_e_onLoadResource_50869e1279cbbc3809cb43223ce9244c(webView, string);
    }

    public void onPageFinished(WebView webView, String string) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/a/e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
        this.safedk_e_onPageFinished_2ba4556b1ab06a8eda65b17c04e5ca95(webView, string);
    }

    public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
        super.onPageStarted(webView, string, bitmap);
        j j2 = this.f;
        if (j2 != null) {
            j2.a(webView, string, bitmap);
        }
        if (this.h) {
            boolean bl = Build.VERSION.SDK_INT >= 19;
            c.a(this.d).a(bl).b(webView.getSettings().getBuiltInZoomControls()).a(webView);
        }
    }

    public void onReceivedError(WebView webView, int n2, String string, String string2) {
        super.onReceivedError(webView, n2, string, string2);
        if (Build.VERSION.SDK_INT >= 23) {
            return;
        }
        if (this.f != null) {
            boolean bl = webView != null && string2 != null && string2.equals((Object)webView.getUrl());
            this.f.a(webView, n2, string, string2, e.d(string2), bl);
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (this.f != null && webResourceError != null) {
            Uri uri = webResourceRequest.getUrl();
            String string = "";
            String string2 = uri != null ? uri.toString() : string;
            Map map = webResourceRequest.getRequestHeaders();
            if (map.containsKey((Object)"accept")) {
                string = (String)map.get((Object)"accept");
            }
            String string3 = string;
            boolean bl = webResourceRequest != null && webResourceRequest.isForMainFrame();
            this.f.a(webView, webResourceError.getErrorCode(), String.valueOf((Object)webResourceError.getDescription()), string2, string3, bl);
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f != null && webResourceResponse != null) {
            Uri uri = webResourceRequest.getUrl();
            String string = "";
            String string2 = uri != null ? uri.toString() : string;
            Map map = webResourceRequest.getRequestHeaders();
            if (map.containsKey((Object)"accept")) {
                string = (String)map.get((Object)"accept");
            }
            String string3 = string;
            boolean bl = webResourceRequest != null && webResourceRequest.isForMainFrame();
            this.f.a(webView, webResourceResponse.getStatusCode(), String.valueOf((Object)webResourceResponse.getReasonPhrase()), string2, string3, bl);
        }
    }

    /*
     * Exception decompiling
     */
    public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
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

    @Override
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.d.e.a().b();
        }
        catch (Exception exception) {}
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_e_onLoadResource_50869e1279cbbc3809cb43223ce9244c(WebView webView, String string) {
        super.onLoadResource(webView, string);
    }

    public void safedk_e_onPageFinished_2ba4556b1ab06a8eda65b17c04e5ca95(WebView webView, String string) {
        j j2;
        if (com.bytedance.sdk.component.utils.l.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onPageFinished ");
            stringBuilder.append(string);
            com.bytedance.sdk.component.utils.l.a("WebChromeClient", stringBuilder.toString());
        }
        if ((j2 = this.f) != null) {
            j2.a(webView, string, this.a);
        }
        super.onPageFinished(webView, string);
    }

    public WebResourceResponse safedk_e_shouldInterceptRequest_7edc59fd66ed7112c9376b0ef739170a(WebView webView, WebResourceRequest webResourceRequest) {
        j j2 = this.f;
        if (j2 != null) {
            j2.a(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public WebResourceResponse safedk_e_shouldInterceptRequest_9ac30df502435983a782a193caed2411(WebView webView, String string) {
        return super.shouldInterceptRequest(webView, string);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/a/e;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)this.safedk_e_shouldInterceptRequest_7edc59fd66ed7112c9376b0ef739170a(webView, webResourceRequest));
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/a/e;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)this.safedk_e_shouldInterceptRequest_9ac30df502435983a782a193caed2411(webView, string));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean shouldOverrideUrlLoading(WebView webView, String string) {
        Uri uri;
        block8 : {
            String string2;
            block7 : {
                block6 : {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("shouldOverrideUrlLoading ");
                    stringBuilder.append(string);
                    com.bytedance.sdk.component.utils.l.b("WebChromeClient", stringBuilder.toString());
                    try {
                        uri = Uri.parse((String)string);
                        string2 = uri.getScheme().toLowerCase();
                        if (!"bytedance".equals((Object)string2)) break block6;
                        l.a(uri, this.c);
                        return true;
                    }
                    catch (Throwable throwable) {
                        com.bytedance.sdk.component.utils.l.b("WebChromeClient", "shouldOverrideUrlLoading", throwable);
                        x x2 = this.c;
                        if (x2 == null || !x2.d()) return super.shouldOverrideUrlLoading(webView, string);
                        return true;
                    }
                }
                if (!this.c(string)) break block7;
                return true;
            }
            if (com.bytedance.sdk.component.utils.o.a(string)) return super.shouldOverrideUrlLoading(webView, string);
            if (!o.f(this.m)) break block8;
            this.a(string2, string);
            return true;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            e.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.d, intent);
            return true;
        }
        catch (Throwable throwable) {}
        return true;
    }
}

