/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.click.CommonJumpLoader
 *  com.mbridge.msdk.click.CommonJumpLoader$JumpLoaderResult
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ae
 *  com.mbridge.msdk.foundation.tools.ae$a
 *  com.mbridge.msdk.foundation.webview.BrowserView
 *  com.mbridge.msdk.foundation.webview.BrowserView$a
 *  com.mbridge.msdk.out.Campaign
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 */
package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.click.CommonJumpLoader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.HashMap;

public class a
implements BrowserView.a {
    private static String a = "a";
    private Context b;
    private BaseTrackingListener c;
    private CampaignEx d;
    private boolean e = true;
    private BrowserView f;
    private Handler g;
    private com.mbridge.msdk.click.a h;
    private long i;
    private int j = 10000;
    private boolean k = false;
    private CommonJumpLoader.JumpLoaderResult l = null;
    private String m;
    private boolean n;
    private final Runnable o = new Runnable(){

        public final void run() {
            a a2;
            String string = a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("webview js\uff01\u8d85\u65f6\u4e0a\u9650\uff1a");
            stringBuilder.append(a.this.j);
            stringBuilder.append("ms");
            aa.d((String)string, (String)stringBuilder.toString());
            if (a.this.h != null && a.this.l != null) {
                a.this.l.setSuccess(false);
                a.this.l.setUrl(a.this.m);
                a.this.l.setType(2);
                a.this.l.setExceptionMsg("linktype 8 time out");
                a.this.h.a(a.this.l, a.this.d, 1, false);
            }
            if ((a2 = a.this).d(null, a2.m) && !a.this.k) {
                a.this.k = true;
                a a3 = a.this;
                a3.a(a3.b, a.this.m, a.this.d);
            }
            if (a.this.c != null) {
                a.this.c.onFinishRedirection((Campaign)a.this.d, a.this.m);
            }
        }
    };

    public a(Context context, CampaignEx campaignEx, com.mbridge.msdk.click.a a2, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.b = context;
        this.d = campaignEx;
        this.f = browserView;
        this.c = baseTrackingListener;
        this.g = new Handler(Looper.getMainLooper());
        c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) {
            c2 = d.a().b();
        }
        this.h = a2;
        this.l = new CommonJumpLoader.JumpLoaderResult();
        this.j = (int)c2.aa();
    }

    private void a(Context context, String string, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        String string2 = campaignEx != null ? campaignEx.getCurrentLRid() : "";
        try {
            Class.forName((String)"com.mbridge.msdk.activity.MBCommonActivity");
            Intent intent = new Intent(context, Class.forName((String)"com.mbridge.msdk.activity.MBCommonActivity"));
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            b.a.put((Object)string, (Object)this.f);
            if (ae.a.b((String)string)) {
                string = string.replace((CharSequence)"market://details?id=", (CharSequence)"");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://play.google.com/store/apps/details?id=");
                stringBuilder.append(string);
                string = stringBuilder.toString();
            }
            intent.putExtra("url", string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("webview url = ");
            stringBuilder.append(string);
            aa.b((String)"url", (String)stringBuilder.toString());
            intent.setFlags(805306368);
            intent.putExtra("mvcommon", (Serializable)campaignEx);
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return;
        }
        catch (Exception exception) {
            ae.a((Context)context, (String)string, (BaseTrackingListener)this.c, (String)string2);
            return;
        }
    }

    private void c() {
        this.g.postDelayed(this.o, (long)this.j);
    }

    private void d() {
        this.g.removeCallbacks(this.o);
    }

    /*
     * Exception decompiling
     */
    private boolean d(WebView var1_1, String var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
    private boolean e(WebView var1_1, String var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    public final void a() {
    }

    public final void a(WebView webView, int n2, final String string, final String string2) {
        aa.c((String)a, (String)string);
        this.d();
        com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable(){

            public final void run() {
                if (a.this.c != null) {
                    a.this.c.onFinishRedirection((Campaign)a.this.d, string2);
                }
                if (a.this.h != null && a.this.l != null) {
                    a.this.l.setSuccess(false);
                    a.this.l.setUrl(string2);
                    a.this.l.setType(2);
                    a.this.l.setExceptionMsg(string);
                    a.this.h.a(a.this.l, a.this.d, 1, true);
                }
            }
        });
        if (this.d(webView, string2) && !this.k) {
            this.k = true;
            this.a(this.b, string2, this.d);
        }
    }

    public final void a(WebView webView, String string) {
        if (this.i == 0L) {
            this.i = System.currentTimeMillis();
            if (!this.n) {
                this.n = true;
                this.c();
            }
        }
        this.m = string;
        this.e = true;
    }

    public final void a(WebView webView, String string, Bitmap bitmap) {
        if (this.i == 0L) {
            this.i = System.currentTimeMillis();
            if (!this.n) {
                this.n = true;
                this.c();
            }
            this.k = false;
        }
        this.m = string;
        this.e = true;
    }

    public final boolean b(WebView webView, final String string) {
        boolean bl;
        String string2 = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("shouldOverrideUrlLoading1  ");
        stringBuilder.append(string);
        aa.d((String)string2, (String)stringBuilder.toString());
        this.e = false;
        if (ae.a.a((String)string) && ae.a.a((Context)this.b, (String)string, null)) {
            this.k = true;
        }
        if (bl = this.e(webView, string)) {
            this.i = 0L;
            this.e = false;
            this.d();
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable(){

                public final void run() {
                    if (a.this.h != null && a.this.l != null) {
                        a.this.l.setSuccess(true);
                        a.this.l.setUrl(string);
                        a.this.l.setType(2);
                        a.this.h.a(a.this.l, a.this.d, 1, true);
                    }
                    if (a.this.c != null) {
                        a.this.c.onFinishRedirection((Campaign)a.this.d, string);
                    }
                }
            });
        }
        return bl;
    }

    public final void c(WebView webView, final String string) {
        boolean bl;
        block7 : {
            block6 : {
                String string2 = a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onPageFinished1  ");
                stringBuilder.append(string);
                aa.d((String)string2, (String)stringBuilder.toString());
                if (!this.e) {
                    return;
                }
                this.i = 0L;
                this.e = false;
                com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable(){

                    public final void run() {
                        if (a.this.c != null) {
                            a.this.c.onFinishRedirection((Campaign)a.this.d, string);
                        }
                        if (a.this.h != null && a.this.l != null) {
                            a.this.l.setSuccess(true);
                            a.this.l.setUrl(string);
                            a.this.l.setType(2);
                            a.this.h.a(a.this.l, a.this.d, 1, true);
                        }
                    }
                });
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return;
                }
                this.d();
                Uri uri = Uri.parse((String)string);
                if (uri.getScheme().equals((Object)"http")) break block6;
                boolean bl2 = uri.getScheme().equals((Object)"https");
                bl = false;
                if (!bl2) break block7;
            }
            bl = true;
        }
        if (bl && !this.k) {
            this.k = true;
            this.a(this.b, string, this.d);
        }
    }

}

