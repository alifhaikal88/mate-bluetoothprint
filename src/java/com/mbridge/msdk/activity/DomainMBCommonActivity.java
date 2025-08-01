/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.View
 *  android.webkit.WebView
 *  android.widget.Toast
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.webview.BrowserView
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 */
package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.ao;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.HashMap;

public class DomainMBCommonActivity
extends Activity {
    String a = "";
    private CampaignEx b;
    protected BrowserView browserView;
    private BrowserView.a c = new BrowserView.a(){

        @Override
        public final void a() {
            DomainMBCommonActivity.this.finish();
        }

        @Override
        public final void a(WebView webView, int n2, String string2, String string3) {
        }

        @Override
        public final void a(WebView webView, String string2) {
        }

        @Override
        public final void a(WebView webView, String string2, Bitmap bitmap) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onPageStarted  ");
            stringBuilder.append(string2);
            aa.d("MBCommonActivity", stringBuilder.toString());
        }

        @Override
        public final boolean b(WebView webView, String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("shouldOverrideUrlLoading  ");
            stringBuilder.append(string2);
            aa.d("MBCommonActivity", stringBuilder.toString());
            if (ae.a.a(string2) && ae.a.a((Context)DomainMBCommonActivity.this, string2, null)) {
                DomainMBCommonActivity.this.finish();
            }
            return DomainMBCommonActivity.this.a(webView, string2);
        }

        @Override
        public final void c(WebView webView, String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onPageFinished  ");
            stringBuilder.append(string2);
            aa.d("MBCommonActivity", stringBuilder.toString());
        }
    };

    /*
     * Exception decompiling
     */
    private boolean a(WebView var1_1, String var2_2) {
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

    public static void safedk_DomainMBCommonActivity_startActivityForResult_59ae5eb4a78c244ce349805287cdb317(DomainMBCommonActivity domainMBCommonActivity, Intent intent, int n2) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lcom/mbridge/msdk/activity/DomainMBCommonActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        domainMBCommonActivity.startActivityForResult(intent, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.mintegral.msdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onCreate(Bundle bundle) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/activity/DomainMBCommonActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_DomainMBCommonActivity_onCreate_20067957e7b38f3b04f68e054526d30b(bundle);
    }

    public void safedk_DomainMBCommonActivity_onCreate_20067957e7b38f3b04f68e054526d30b(Bundle bundle) {
        String string2;
        super.onCreate(bundle);
        try {
            this.requestWindowFeature(1);
        }
        catch (Throwable throwable) {
            aa.d("MBCommonActivity", throwable.getMessage());
        }
        if (b.d().g() == null) {
            b.d().b(this.getApplicationContext());
        }
        b.d().a((Context)this);
        this.a = string2 = this.getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            BrowserView browserView;
            this.b = (CampaignEx)this.getIntent().getSerializableExtra("mvcommon");
            if (com.mbridge.msdk.foundation.webview.b.a.containsKey((Object)this.a)) {
                BrowserView browserView2;
                this.browserView = browserView2 = (BrowserView)com.mbridge.msdk.foundation.webview.b.a.get((Object)this.a);
                if (browserView2 != null) {
                    browserView2.setListener(this.c);
                }
            } else {
                BrowserView browserView3;
                this.browserView = browserView3 = new BrowserView((Context)this, this.b);
                browserView3.setListener(this.c);
                this.browserView.loadUrl(this.a);
            }
            if ((browserView = this.browserView) != null) {
                ao.a((View)browserView);
                this.setContentView((View)this.browserView);
                return;
            }
        } else {
            Toast.makeText((Context)this, (CharSequence)"Error: no data", (int)0).show();
        }
    }

}

