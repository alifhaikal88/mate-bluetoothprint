/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  com.mbridge.msdk.mbsignalcommon.base.b
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.mbsignalcommon.windvane.d;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

public final class l
extends b {
    public static boolean b = true;
    protected String a = null;
    private int c = 0;
    private d d;

    /*
     * Exception decompiling
     */
    private WebResourceResponse a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29.1 : ACONST_NULL : trying to set 1 previously set to 0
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
        super.onLoadResource(webView, string);
        CreativeInfoManager.onResourceLoaded((String)"com.mintegral.msdk", (WebView)webView, (String)string);
    }

    public void onPageFinished(WebView webView, String string) {
        super.onPageFinished(webView, string);
        CreativeInfoManager.onWebViewPageFinished((String)"com.mintegral.msdk", (WebView)webView, (String)string);
    }

    public final void onPageStarted(WebView webView, String string, Bitmap bitmap) {
        super.onPageStarted(webView, string, bitmap);
        this.a = string;
        d d2 = this.d;
        if (d2 != null) {
            d2.a(webView, string, bitmap);
        }
    }

    public WebResourceResponse safedk_l_shouldInterceptRequest_23115cfea29ff7cbb9b5f684f85028aa(WebView webView, String string) {
        WebResourceResponse webResourceResponse = this.a(string);
        if (webResourceResponse != null) {
            return webResourceResponse;
        }
        return super.shouldInterceptRequest(webView, string);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.mintegral.msdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/mbsignalcommon/windvane/l;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse((String)"com.mintegral.msdk", (String)string, (WebResourceResponse)this.safedk_l_shouldInterceptRequest_23115cfea29ff7cbb9b5f684f85028aa(webView, string));
    }
}

