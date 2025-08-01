/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.graphics.Bitmap
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bykv.vk.openvk.preload.falconx.loader.ILoader
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.common.a
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.b.d
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.widget.ShadowTextView
 *  com.bytedance.sdk.openadsdk.core.widget.a.c
 *  com.bytedance.sdk.openadsdk.core.widget.a.d
 *  com.bytedance.sdk.openadsdk.core.widget.a.e
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.l.a
 *  com.bytedance.sdk.openadsdk.l.c
 *  com.bytedance.sdk.openadsdk.l.d
 *  com.bytedance.sdk.openadsdk.l.g
 *  com.bytedance.sdk.openadsdk.utils.l
 *  com.bytedance.sdk.openadsdk.utils.o
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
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
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.i;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.b.o;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.core.widget.a.d;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.i.g;
import com.bytedance.sdk.openadsdk.l.f;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.l;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class TTPlayableLandingPageActivity
extends TTBaseActivity
implements x.a,
com.bytedance.sdk.openadsdk.core.b.d,
g {
    private static final f.a O = new f.a(){

        @Override
        public void a(String string, String string2) {
            com.bytedance.sdk.component.utils.l.b(string, string2);
        }

        @Override
        public void a(String string, String string2, Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c(string, string2, throwable);
        }
    };
    private boolean A;
    private com.com.bytedance.overseas.sdk.a.c B;
    private final AtomicBoolean C = new AtomicBoolean(false);
    private String D;
    private final AtomicInteger E = new AtomicInteger(0);
    private final AtomicInteger F = new AtomicInteger(0);
    private final AtomicInteger G = new AtomicInteger(0);
    private int H;
    private int I;
    private com.bytedance.sdk.openadsdk.l.g J;
    private ILoader K;
    private boolean L = false;
    private com.bytedance.sdk.openadsdk.b.c.e M;
    private j N;
    com.bytedance.sdk.openadsdk.core.t a;
    TTAdDislikeToast b;
    final AtomicBoolean c = new AtomicBoolean(false);
    protected com.bytedance.sdk.openadsdk.i.d d = new com.bytedance.sdk.openadsdk.i.d(){

        @Override
        public void a() {
            if (!TTPlayableLandingPageActivity.this.isFinishing()) {
                if (!t.g(TTPlayableLandingPageActivity.this.x)) {
                    return;
                }
                if (t.i(TTPlayableLandingPageActivity.this.x)) {
                    TTPlayableLandingPageActivity.this.y.removeMessages(2);
                    TTPlayableLandingPageActivity.this.y.sendMessage(TTPlayableLandingPageActivity.this.b(1));
                }
            }
        }

        @Override
        public void a(int n2) {
            if (t.g(TTPlayableLandingPageActivity.this.x) && TTPlayableLandingPageActivity.this.o != null) {
                TTPlayableLandingPageActivity.this.o.setProgress(n2);
            }
        }

        @Override
        public void b() {
            if (t.g(TTPlayableLandingPageActivity.this.x) && t.h(TTPlayableLandingPageActivity.this.x)) {
                TTPlayableLandingPageActivity.this.y.sendMessageDelayed(TTPlayableLandingPageActivity.this.b(0), 1000L);
            }
        }
    };
    private SSWebView e;
    private SSWebView f;
    private boolean g = true;
    private boolean h = true;
    private RelativeLayout i;
    private ShadowTextView j;
    private ShadowImageView k;
    private Context l;
    private int m;
    private PAGProgressBar n;
    private PlayableLoadingView o;
    private String p;
    private String q;
    private com.bytedance.sdk.openadsdk.core.x r;
    private com.bytedance.sdk.openadsdk.core.x s;
    private int t;
    private String u;
    private String v;
    private final String w = "embeded_ad";
    private q x;
    private final x y = new x(Looper.getMainLooper(), this);
    private boolean z;

    /*
     * Exception decompiling
     */
    private void a(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.a.c.a((Context)this.l).a(false).b(false).a(sSWebView.getWebView());
        sSWebView.setUserAgentString(l.a((WebView)sSWebView.getWebView(), (int)this.m));
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.setMixedContentMode(0);
        }
    }

    private void a(String string) {
        c.c(this.x, "embeded_ad", string, null);
    }

    private Message b(int n2) {
        Message message = Message.obtain();
        message.what = 2;
        message.arg1 = n2;
        return message;
    }

    private View d() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout((Context)this);
        pAGFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.e = new SSWebView((Context)this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.e.setVisibility(4);
        this.n = new PAGProgressBar((Context)this, null, 16973855);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ad.b((Context)this, 3.0f));
        layoutParams2.gravity = 49;
        this.n.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.n.setProgress(1);
        this.n.setProgressDrawable(s.c((Context)this, "tt_browser_progress_style"));
        this.f = new SSWebView((Context)this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.o = new PlayableLoadingView((Context)this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        this.o.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.o.setClickable(true);
        this.o.setFocusable(true);
        this.k = new ShadowImageView((Context)this);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(ad.b((Context)this, 28.0f), ad.b((Context)this, 28.0f));
        layoutParams5.leftMargin = ad.b((Context)this, 12.0f);
        layoutParams5.topMargin = ad.b((Context)this, 20.0f);
        this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.k.setScaleType(ImageView.ScaleType.CENTER);
        this.k.setImageResource(s.d((Context)this, "tt_unmute_wrapper"));
        this.j = new ShadowTextView((Context)this);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, ad.b((Context)this, 28.0f));
        layoutParams6.gravity = 8388661;
        layoutParams6.leftMargin = ad.b((Context)this, 16.0f);
        layoutParams6.rightMargin = ad.b((Context)this, 80.0f);
        layoutParams6.topMargin = ad.b((Context)this, 20.0f);
        this.j.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.j.setGravity(17);
        this.j.setText((CharSequence)s.a((Context)this, "tt_reward_feedback"));
        this.j.setTextColor(Color.parseColor((String)"#ffffff"));
        this.j.setTextSize(14.0f);
        this.i = new PAGRelativeLayout((Context)this);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(ad.b((Context)this, 28.0f), ad.b((Context)this, 28.0f));
        layoutParams7.gravity = 8388661;
        layoutParams7.topMargin = ad.b((Context)this, 20.0f);
        layoutParams7.rightMargin = ad.b((Context)this, 24.0f);
        this.i.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.i.setBackground(s.c((Context)this, "tt_mute_btn_bg"));
        this.i.setGravity(17);
        this.i.setVisibility(8);
        PAGImageView pAGImageView = new PAGImageView((Context)this);
        pAGImageView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(ad.b((Context)this, 12.0f), ad.b((Context)this, 12.0f)));
        pAGImageView.setImageDrawable(s.c((Context)this, "tt_video_close_drawable"));
        pAGImageView.setVisibility(0);
        this.i.addView((View)pAGImageView);
        pAGFrameLayout.addView((View)this.e);
        pAGFrameLayout.addView((View)this.n);
        pAGFrameLayout.addView((View)this.f);
        pAGFrameLayout.addView((View)this.o);
        pAGFrameLayout.addView((View)this.k);
        pAGFrameLayout.addView((View)this.j);
        pAGFrameLayout.addView((View)this.i);
        return pAGFrameLayout;
    }

    /*
     * Exception decompiling
     */
    private void e() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl71.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void f() {
        if (this.x.M() == 4) {
            this.B = com.com.bytedance.overseas.sdk.a.d.a((Context)this.l, (q)this.x, (String)"interaction");
        }
    }

    private void g() {
        String string = String.valueOf((int)this.x.aZ());
        int n2 = com.bytedance.sdk.openadsdk.core.o.d().z((String)string).p;
        if (n2 >= 0) {
            this.y.sendEmptyMessageDelayed(1, 1000L * (long)n2);
            return;
        }
        ad.a((View)this.i, 0);
    }

    private void h() {
        j j2;
        SSWebView sSWebView = this.e;
        if (sSWebView == null) {
            return;
        }
        sSWebView.setLandingPage(true);
        this.e.setTag("landingpage");
        this.e.setMaterialMeta(this.x.aJ());
        this.N = j2 = new j(this.x, this.e.getWebView(), new i(){

            @Override
            public void a(int n2) {
                c.a.a(TTPlayableLandingPageActivity.this.H, TTPlayableLandingPageActivity.this.G.get(), TTPlayableLandingPageActivity.this.F.get(), TTPlayableLandingPageActivity.this.E.get() - TTPlayableLandingPageActivity.this.F.get(), TTPlayableLandingPageActivity.this.x, "embeded_ad", n2);
            }
        }, this.I).a(true);
        j2.a("embeded_ad");
        this.N.a(this.M);
        SSWebView sSWebView2 = this.e;
        e e2 = new e(this.l, this.r, this.p, this.N, true){

            public void onLoadResource(WebView webView, String string) {
                super.onLoadResource(webView, string);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public void onPageFinished(WebView webView, String string) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$13;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                this.safedk_TTPlayableLandingPageActivity$13_onPageFinished_c9ab2344cb52957c4d4365c705498690(webView, string);
            }

            public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
                super.onPageStarted(webView, string, bitmap);
                if (TTPlayableLandingPageActivity.this.J != null) {
                    TTPlayableLandingPageActivity.this.J.g(string);
                }
            }

            public void onReceivedError(WebView webView, int n2, String string, String string2) {
                super.onReceivedError(webView, n2, string, string2);
                TTPlayableLandingPageActivity.this.g = false;
                if (TTPlayableLandingPageActivity.this.J != null) {
                    TTPlayableLandingPageActivity.this.J.a(n2, string, string2);
                }
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.g = false;
            }

            /*
             * Exception decompiling
             */
            public void onReceivedHttpError(WebView var1, WebResourceRequest var2, WebResourceResponse var3) {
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
            public void safedk_TTPlayableLandingPageActivity$13_onPageFinished_c9ab2344cb52957c4d4365c705498690(WebView var1, String var2) {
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
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public WebResourceResponse safedk_TTPlayableLandingPageActivity$13_shouldInterceptRequest_76f9bf03be3039af52a7a5b3cfdb8fa3(WebView webView, String string) {
                try {
                    if (TTPlayableLandingPageActivity.this.J != null) {
                        TTPlayableLandingPageActivity.this.J.i(string);
                    }
                    if (!TextUtils.isEmpty((CharSequence)TTPlayableLandingPageActivity.this.D)) {
                        TTPlayableLandingPageActivity.this.E.incrementAndGet();
                    }
                    long l2 = System.currentTimeMillis();
                    WebResourceResponseModel webResourceResponseModel = com.bytedance.sdk.openadsdk.d.b.a().a(TTPlayableLandingPageActivity.this.K, TTPlayableLandingPageActivity.this.D, string);
                    long l3 = System.currentTimeMillis();
                    if (TTPlayableLandingPageActivity.this.M != null) {
                        f.a a2 = com.bytedance.sdk.component.adexpress.c.f.a(string);
                        int n2 = webResourceResponseModel != null && webResourceResponseModel.getWebResourceResponse() != null ? 1 : 2;
                        if (a2 == f.a.a) {
                            TTPlayableLandingPageActivity.this.M.a(string, l2, l3, n2);
                        } else if (a2 == f.a.c) {
                            TTPlayableLandingPageActivity.this.M.b(string, l2, l3, n2);
                        }
                    }
                    if (webResourceResponseModel != null && webResourceResponseModel.getWebResourceResponse() != null) {
                        TTPlayableLandingPageActivity.this.F.incrementAndGet();
                        com.bytedance.sdk.component.utils.l.b("TTPWPActivity", "GeckoLog: hit++");
                        if (TTPlayableLandingPageActivity.this.J == null) return webResourceResponseModel.getWebResourceResponse();
                        TTPlayableLandingPageActivity.this.J.j(string);
                        return webResourceResponseModel.getWebResourceResponse();
                    }
                    if (webResourceResponseModel == null) return super.shouldInterceptRequest(webView, string);
                    if (webResourceResponseModel.getMsg() != 2) return super.shouldInterceptRequest(webView, string);
                    TTPlayableLandingPageActivity.this.G.incrementAndGet();
                    return super.shouldInterceptRequest(webView, string);
                }
                catch (Exception exception) {
                    return super.shouldInterceptRequest(webView, string);
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$13;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)this.safedk_TTPlayableLandingPageActivity$13_shouldInterceptRequest_76f9bf03be3039af52a7a5b3cfdb8fa3(webView, string));
            }
        };
        sSWebView2.setWebViewClient((WebViewClient)e2);
        this.a(this.e);
        this.a(this.f);
        this.k();
        com.bytedance.sdk.openadsdk.utils.o.a((SSWebView)this.e, (String)this.u);
        this.e.setWebChromeClient((WebChromeClient)new d(this.r, this.N){

            /*
             * Exception decompiling
             */
            public void onProgressChanged(WebView var1, int var2) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16.1 : ALOAD_0 : trying to set 1 previously set to 0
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
        });
        this.e.setOnTouchListener(new View.OnTouchListener(){

            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTPlayableLandingPageActivity.this.N != null) {
                    TTPlayableLandingPageActivity.this.N.a(motionEvent.getActionMasked());
                }
                return false;
            }
        });
    }

    private void i() {
        ShadowImageView shadowImageView;
        ShadowTextView shadowTextView;
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.M != null) {
                        TTPlayableLandingPageActivity.this.M.h();
                    }
                    TTPlayableLandingPageActivity.this.a("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        if ((shadowTextView = this.j) != null) {
            shadowTextView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.b();
                }
            });
        }
        if ((shadowImageView = this.k) != null) {
            shadowImageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.L = true ^ tTPlayableLandingPageActivity.L;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.b(tTPlayableLandingPageActivity2.L);
                    if (TTPlayableLandingPageActivity.this.J != null) {
                        TTPlayableLandingPageActivity.this.J.a(TTPlayableLandingPageActivity.this.L);
                    }
                }
            });
        }
        this.e.setBackgroundColor(-16777216);
        this.f.setBackgroundColor(-16777216);
        ad.a((View)this.e, 4);
        ad.a((View)this.f, 0);
    }

    static /* synthetic */ PAGProgressBar j(TTPlayableLandingPageActivity tTPlayableLandingPageActivity) {
        return tTPlayableLandingPageActivity.n;
    }

    private void j() {
        if (this.C.getAndSet(true)) {
            return;
        }
        SSWebView sSWebView = this.e;
        if (sSWebView != null && this.f != null) {
            ad.a((View)sSWebView, 0);
            ad.a((View)this.f, 8);
        }
    }

    private void k() {
        if (this.f == null) {
            return;
        }
        String string = this.l();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        SSWebView sSWebView = this.f;
        e e2 = new e(this.l, this.s, this.p, null, false){

            public void onLoadResource(WebView webView, String string) {
                super.onLoadResource(webView, string);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public void onPageFinished(WebView webView, String string) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                this.safedk_TTPlayableLandingPageActivity$6_onPageFinished_629e8be9bee29013f618402c8cbceaa2(webView, string);
            }

            public void onReceivedError(WebView webView, int n2, String string, String string2) {
                super.onReceivedError(webView, n2, string, string2);
                TTPlayableLandingPageActivity.this.h = false;
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.h = false;
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTPlayableLandingPageActivity.this.h = false;
            }

            public void safedk_TTPlayableLandingPageActivity$6_onPageFinished_629e8be9bee29013f618402c8cbceaa2(WebView webView, String string) {
                super.onPageFinished(webView, string);
                if (TTPlayableLandingPageActivity.this.h) {
                    TTPlayableLandingPageActivity.this.a("loading_h5_success");
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
            }
        };
        sSWebView.setWebViewClient((WebViewClient)e2);
        this.f.a_(string);
    }

    static /* synthetic */ boolean k(TTPlayableLandingPageActivity tTPlayableLandingPageActivity) {
        return tTPlayableLandingPageActivity.g;
    }

    private String l() {
        q q2;
        String string = com.bytedance.sdk.openadsdk.core.o.d().y();
        if (!TextUtils.isEmpty((CharSequence)string) && (q2 = this.x) != null) {
            if (q2.aa() == null) {
                return string;
            }
            String string2 = this.x.aa().b();
            double d2 = this.x.aa().d();
            int n2 = this.x.aa().e();
            String string3 = this.x.N() != null && !TextUtils.isEmpty((CharSequence)this.x.N().a()) ? this.x.N().a() : "";
            String string4 = this.x.Y();
            String string5 = this.x.aa().c();
            String string6 = this.x.aa().a();
            String string7 = this.x.aa().b();
            StringBuilder stringBuilder = new StringBuilder(string);
            stringBuilder.append("?appname=");
            stringBuilder.append(string2);
            stringBuilder.append("&stars=");
            stringBuilder.append(d2);
            stringBuilder.append("&comments=");
            stringBuilder.append(n2);
            stringBuilder.append("&icon=");
            stringBuilder.append(string3);
            stringBuilder.append("&downloading=");
            stringBuilder.append(false);
            stringBuilder.append("&id=");
            stringBuilder.append(string4);
            stringBuilder.append("&pkg_name=");
            stringBuilder.append(string5);
            stringBuilder.append("&download_url=");
            stringBuilder.append(string6);
            stringBuilder.append("&name=");
            stringBuilder.append(string7);
            string = stringBuilder.toString();
        }
        return string;
    }

    static /* synthetic */ void l(TTPlayableLandingPageActivity tTPlayableLandingPageActivity) {
        tTPlayableLandingPageActivity.j();
    }

    private void m() {
        com.bytedance.sdk.openadsdk.core.x x2;
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.x);
        this.M = new o(3, "embeded_ad", this.x);
        this.r = new com.bytedance.sdk.openadsdk.core.x((Context)this);
        String string = this.x.bb();
        this.r.b(this.e).a(this.x).a((List<q>)arrayList).d(this.p).e(this.q).c("embeded_ad").b(this.t).a(this).a(this.M).a(this.d).a(this.e).f(string);
        this.s = x2 = new com.bytedance.sdk.openadsdk.core.x((Context)this);
        x2.b(this.f).a(this.x).d(this.p).e(this.q).a(this).b(this.t).c(false).a(this.M).a(this.f).f(string);
        this.e();
    }

    private void n() {
        TTAdDislikeToast tTAdDislikeToast = this.b;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.a(TTAdDislikeToast.getDislikeTip());
        }
    }

    private void o() {
        TTAdDislikeToast tTAdDislikeToast = this.b;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.a(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    protected void a() {
        if (this.o == null) {
            return;
        }
        q q2 = this.x;
        if (q2 != null && !t.g(q2)) {
            this.o.a();
            return;
        }
        this.o.b();
        if (this.o.getPlayView() != null) {
            com.bytedance.sdk.openadsdk.core.b.a a2 = new com.bytedance.sdk.openadsdk.core.b.a((Context)this, this.x, "embeded_ad", this.t){

                public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                    if (this.e != null && this.e.r() == 1 && !bl) {
                        return;
                    }
                    super.a(view, f2, f3, f4, f5, sparseArray, bl);
                    TTPlayableLandingPageActivity.this.z = true;
                    TTPlayableLandingPageActivity.this.A = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", (Object)TTPlayableLandingPageActivity.this.u);
                    }
                    catch (JSONException jSONException) {
                        com.bytedance.sdk.component.utils.l.c("TTPWPActivity", "onClick JSON ERROR", jSONException);
                    }
                    c.b(TTPlayableLandingPageActivity.this.x, this.f, "click_playable_download_button_loading", jSONObject);
                }
            };
            a2.a(this.B);
            this.o.getPlayView().setOnClickListener((View.OnClickListener)a2);
        }
        if (t.i(this.x)) {
            this.y.sendMessageDelayed(this.b(2), 10000L);
        }
    }

    @Override
    public void a(int n2) {
        boolean bl = n2 <= 0;
        this.b(bl);
    }

    @Override
    public void a(Message message) {
        int n2 = message.what;
        if (n2 != 1) {
            if (n2 != 2) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("playable hidden loading , type:");
            stringBuilder.append(message.arg1);
            com.bytedance.sdk.component.utils.l.b(stringBuilder.toString());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                jSONObject.put("playable_url", (Object)this.u);
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.c("TTPWPActivity", "handleMsg json error", jSONException);
            }
            c.b(this.x, "embeded_ad", "remove_loading_page", jSONObject);
            this.y.removeMessages(2);
            PlayableLoadingView playableLoadingView = this.o;
            if (playableLoadingView != null) {
                playableLoadingView.a();
                return;
            }
        } else {
            ad.a((View)this.i, 0);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(boolean var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    protected void b() {
        if (this.x != null) {
            if (this.isFinishing()) {
                return;
            }
            if (this.c.get()) {
                this.n();
                return;
            }
            if (this.a == null) {
                this.c();
            }
            this.a.a(new t.a(){

                @Override
                public void a() {
                }

                @Override
                public void a(int n2, String string) {
                    if (!TTPlayableLandingPageActivity.this.c.get() && !TextUtils.isEmpty((CharSequence)string)) {
                        TTPlayableLandingPageActivity.this.c.set(true);
                        TTPlayableLandingPageActivity.this.o();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.t t2 = this.a;
            if (t2 != null) {
                t2.a();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void b(boolean bl) {
        try {
            this.L = bl;
            int n2 = bl ? s.d(this.l, "tt_mute_wrapper") : s.d(this.l, "tt_unmute_wrapper");
            this.k.setImageResource(n2);
            com.bytedance.sdk.openadsdk.l.g g2 = this.J;
            if (g2 == null) return;
            g2.a(bl);
            return;
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.e("TTPWPActivity", exception.getMessage());
        }
    }

    void c() {
        q q2 = this.x;
        if (q2 != null) {
            this.a = new b((Context)this, q2.ac(), this.x.ae(), this.x.ao().toString());
        }
        if (this.b == null) {
            this.b = new TTAdDislikeToast((Context)this);
            ((FrameLayout)this.findViewById(16908290)).addView((View)this.b);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onBackPressed() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.M;
        if (e2 != null) {
            e2.h();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTPlayableLandingPageActivity_onCreate_b29a726f009faf2d46960cd08c7bddfd(bundle);
    }

    /*
     * Exception decompiling
     */
    protected void onDestroy() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    protected void onPause() {
        com.bytedance.sdk.openadsdk.l.g g2;
        com.bytedance.sdk.openadsdk.core.x x2;
        super.onPause();
        com.bytedance.sdk.openadsdk.core.x x3 = this.r;
        if (x3 != null) {
            x3.l();
            this.r.b(false);
        }
        if ((x2 = this.s) != null) {
            x2.l();
        }
        if ((g2 = this.J) != null) {
            g2.a(true);
            this.J.q();
            this.J.b(false);
        }
        DeviceUtils.AudioInfoReceiver.b(this);
    }

    @Override
    protected void onResume() {
        j j2;
        com.bytedance.sdk.openadsdk.l.g g2;
        com.bytedance.sdk.openadsdk.core.x x2;
        super.onResume();
        com.bytedance.sdk.openadsdk.core.x x3 = this.r;
        if (x3 != null) {
            x3.k();
            SSWebView sSWebView = this.e;
            if (sSWebView != null) {
                com.bytedance.sdk.openadsdk.core.x x4 = this.r;
                boolean bl = sSWebView.getVisibility() == 0;
                x4.b(bl);
            }
        }
        if ((x2 = this.s) != null) {
            x2.k();
        }
        if ((g2 = this.J) != null) {
            g2.r();
            this.J.b(true);
        }
        if ((j2 = this.N) != null) {
            j2.g();
        }
        DeviceUtils.AudioInfoReceiver.a(this);
        if (DeviceUtils.f() == 0) {
            this.L = true;
        }
        this.b(this.L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            q q2 = this.x;
            String string = q2 != null ? q2.ao().toString() : null;
            bundle.putString("material_meta", string);
            bundle.putInt("sdk_version", this.m);
            bundle.putString("adid", this.p);
            bundle.putString("log_extra", this.q);
            bundle.putInt("source", this.t);
            bundle.putBoolean("ad_pending_download", this.z);
            bundle.putString("url", this.u);
            bundle.putString("web_title", this.v);
            bundle.putString("event_tag", "embeded_ad");
        }
        catch (Throwable throwable) {}
        super.onSaveInstanceState(bundle);
    }

    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.M;
        if (e2 != null) {
            e2.j();
        }
    }

    protected void onStop() {
        j j2;
        super.onStop();
        com.bytedance.sdk.openadsdk.b.c.e e2 = this.M;
        if (e2 != null) {
            e2.i();
        }
        if ((j2 = this.N) != null) {
            j2.h();
        }
    }

    /*
     * Exception decompiling
     */
    protected void safedk_TTPlayableLandingPageActivity_onCreate_b29a726f009faf2d46960cd08c7bddfd(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ALOAD_0 : trying to set 1 previously set to 0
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

