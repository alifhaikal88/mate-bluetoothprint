/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  com.iab.omid.library.vungle.utils.d
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.utils.d;
import org.json.JSONObject;

public class g {
    private static g a = new g();

    private g() {
    }

    public static final g a() {
        return a;
    }

    public void a(WebView webView) {
        this.a(webView, "finishSession", new Object[0]);
    }

    public void a(WebView webView, float f2) {
        Object[] arrobject = new Object[]{Float.valueOf((float)f2)};
        this.a(webView, "setDeviceVolume", arrobject);
    }

    public void a(WebView webView, ErrorType errorType, String string2) {
        Object[] arrobject = new Object[]{errorType.toString(), string2};
        this.a(webView, "error", arrobject);
    }

    public void a(WebView webView, String string2) {
        this.a(webView, "setNativeViewHierarchy", new Object[]{string2});
    }

    public void a(WebView webView, String string2, String string3) {
        if (string2 != null && !TextUtils.isEmpty((CharSequence)string3)) {
            this.c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace((CharSequence)"%SCRIPT_SRC%", (CharSequence)string2).replace((CharSequence)"%INJECTION_ID%", (CharSequence)string3));
        }
    }

    public void a(WebView webView, String string2, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.a(webView, "publishMediaEvent", new Object[]{string2, jSONObject});
            return;
        }
        this.a(webView, "publishMediaEvent", new Object[]{string2});
    }

    public void a(WebView webView, String string2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.a(webView, "startSession", new Object[]{string2, jSONObject, jSONObject2, jSONObject3});
    }

    /* varargs */ void a(WebView webView, String string2, Object ... arrobject) {
        if (webView != null) {
            StringBuilder stringBuilder = new StringBuilder(128);
            stringBuilder.append("if(window.omidBridge!==undefined){omidBridge.");
            stringBuilder.append(string2);
            stringBuilder.append("(");
            this.a(stringBuilder, arrobject);
            stringBuilder.append(")}");
            this.a(webView, stringBuilder);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The WebView is null for ");
        stringBuilder.append(string2);
        d.a((String)stringBuilder.toString());
    }

    void a(final WebView webView, StringBuilder stringBuilder) {
        final String string2 = stringBuilder.toString();
        Handler handler = webView.getHandler();
        if (handler != null && Looper.myLooper() != handler.getLooper()) {
            handler.post(new Runnable(){

                public void run() {
                    g.this.c(webView, string2);
                }
            });
            return;
        }
        this.c(webView, string2);
    }

    public void a(WebView webView, JSONObject jSONObject) {
        this.a(webView, "init", new Object[]{jSONObject});
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    void a(StringBuilder var1_1, Object[] var2_2) {
        if (var2_2 == null) return;
        if (var2_2.length <= 0) return;
        var3_3 = var2_2.length;
        var4_4 = 0;
        do {
            block6 : {
                if (var4_4 >= var3_3) {
                    var1_1.setLength(-1 + var1_1.length());
                    return;
                }
                var5_5 = var2_2[var4_4];
                if (var5_5 != null) break block6;
                var1_1.append('\"');
                ** GOTO lbl21
            }
            if (var5_5 instanceof String) {
                var8_6 = var5_5.toString();
                if (var8_6.startsWith("{")) {
                    var1_1.append(var8_6);
                } else {
                    var1_1.append('\"');
                    var1_1.append(var8_6);
lbl21: // 2 sources:
                    var1_1.append('\"');
                }
            } else {
                var1_1.append(var5_5);
            }
            var1_1.append(",");
            ++var4_4;
        } while (true);
    }

    public void b(WebView webView) {
        this.a(webView, "publishImpressionEvent", new Object[0]);
    }

    public void b(WebView webView, String string2) {
        this.a(webView, "setState", new Object[]{string2});
    }

    public void b(WebView webView, JSONObject jSONObject) {
        this.a(webView, "publishLoadedEvent", new Object[]{jSONObject});
    }

    public void c(WebView webView) {
        this.a(webView, "publishLoadedEvent", new Object[0]);
    }

    public void c(WebView webView, JSONObject jSONObject) {
        this.a(webView, "setLastActivity", new Object[]{jSONObject});
    }

    /*
     * Exception decompiling
     */
    public boolean c(WebView var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ICONST_1 : trying to set 1 previously set to 0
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

}

