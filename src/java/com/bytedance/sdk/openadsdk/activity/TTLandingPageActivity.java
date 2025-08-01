/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.DownloadListener
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.i;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserDownloadButton;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewBottomBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewTitleBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserTitleBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserTitleBarForDark;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.g;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.a.d;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.l;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

public class TTLandingPageActivity
extends TTBaseActivity
implements com.bytedance.sdk.openadsdk.g.d {
    private int A;
    private final AtomicInteger B = new AtomicInteger(0);
    private boolean C;
    private com.bytedance.sdk.openadsdk.common.i D;
    private g E;
    private LandingPageLoadingLayout F;
    private boolean G;
    private String H = "\u30c0\u30a6\u30f3\u30ed\u30fc\u30c9";
    j a;
    TTAdDislikeDialog b;
    TTAdDislikeToast c;
    final AtomicBoolean d = new AtomicBoolean(false);
    final AtomicBoolean e = new AtomicBoolean(false);
    private SSWebView f;
    private ImageView g;
    private TextView h;
    private Context i;
    private PangleViewStub j;
    private Button k;
    private PAGProgressBar l;
    private String m;
    private String n;
    private x o;
    private int p;
    private String q;
    private q r;
    private com.com.bytedance.overseas.sdk.a.c s;
    private String t;
    private final AtomicBoolean u = new AtomicBoolean(true);
    private String v;
    private ILoader w;
    private final AtomicInteger x = new AtomicInteger(0);
    private final AtomicInteger y = new AtomicInteger(0);
    private int z;

    /*
     * Exception decompiling
     */
    private void a(int var1) {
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

    private void a(final String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        Button button = this.k;
        if (button != null) {
            button.post(new Runnable(){

                public void run() {
                    if (TTLandingPageActivity.this.k != null && !TTLandingPageActivity.this.isFinishing()) {
                        TTLandingPageActivity.this.k.setText((CharSequence)string2);
                    }
                }
            });
        }
    }

    private View b() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout((Context)this);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout((Context)this);
        pAGLinearLayout.setOrientation(1);
        pAGFrameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PangleViewStub pangleViewStub = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserTitleBar(context);
            }
        });
        pangleViewStub.setId(com.bytedance.sdk.openadsdk.utils.i.Y);
        pAGLinearLayout.addView((View)pangleViewStub, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b((Context)this, 44.0f)));
        PangleViewStub pangleViewStub2 = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserTitleBarForDark(context);
            }
        });
        pangleViewStub2.setId(com.bytedance.sdk.openadsdk.utils.i.Z);
        pAGLinearLayout.addView((View)pangleViewStub2, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b((Context)this, 44.0f)));
        PangleViewStub pangleViewStub3 = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserNewTitleBar(context);
            }
        });
        pangleViewStub3.setId(com.bytedance.sdk.openadsdk.utils.i.aa);
        pAGLinearLayout.addView((View)pangleViewStub3, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b((Context)this, 44.0f)));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout((Context)this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)layoutParams);
        SSWebView sSWebView = new SSWebView((Context)this);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.O);
        pAGFrameLayout2.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PangleViewStub pangleViewStub4 = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserDownloadButton(context);
            }
        });
        pangleViewStub4.setId(com.bytedance.sdk.openadsdk.utils.i.W);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        pAGFrameLayout2.addView((View)pangleViewStub4, (ViewGroup.LayoutParams)layoutParams2);
        PAGProgressBar pAGProgressBar = new PAGProgressBar((Context)this, null, 16973855);
        pAGProgressBar.setId(com.bytedance.sdk.openadsdk.utils.i.ab);
        pAGProgressBar.setProgress(1);
        pAGProgressBar.setVisibility(8);
        pAGProgressBar.setProgressDrawable(s.c((Context)this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, ad.b((Context)this, 3.0f));
        layoutParams3.gravity = 49;
        pAGFrameLayout2.addView((View)pAGProgressBar, (ViewGroup.LayoutParams)layoutParams3);
        PangleViewStub pangleViewStub5 = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserNewBottomBar(context);
            }
        });
        pangleViewStub5.setId(com.bytedance.sdk.openadsdk.utils.i.X);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, ad.b((Context)this, 44.0f));
        layoutParams4.gravity = 80;
        pAGFrameLayout2.addView((View)pangleViewStub5, (ViewGroup.LayoutParams)layoutParams4);
        LandingPageLoadingLayout landingPageLoadingLayout = new LandingPageLoadingLayout((Context)this);
        landingPageLoadingLayout.setId(520093721);
        pAGFrameLayout.addView((View)landingPageLoadingLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        return pAGFrameLayout;
    }

    private void b(final int n2) {
        if (this.g != null) {
            if (!this.g()) {
                return;
            }
            aa.a(new Runnable(){

                public void run() {
                    ad.a((View)TTLandingPageActivity.this.g, n2);
                }
            });
        }
    }

    private void c() {
        q q2 = this.r;
        if (q2 != null && q2.M() == 4) {
            Button button;
            PangleViewStub pangleViewStub = this.j;
            if (pangleViewStub != null) {
                pangleViewStub.setVisibility(0);
            }
            this.k = button = (Button)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.am);
            if (button != null) {
                this.a(this.d());
                if (this.s == null) {
                    String string2 = TextUtils.isEmpty((CharSequence)this.q) ? ac.b(this.p) : this.q;
                    this.s = com.com.bytedance.overseas.sdk.a.d.a((Context)this, this.r, string2);
                }
                a a2 = new a((Context)this, this.r, this.q, this.p);
                a2.a(false);
                this.k.setOnClickListener((View.OnClickListener)a2);
                this.k.setOnTouchListener((View.OnTouchListener)a2);
                a2.c(true);
                a2.a(this.s);
            }
        }
    }

    private String d() {
        q q2 = this.r;
        if (q2 != null && !TextUtils.isEmpty((CharSequence)q2.X())) {
            this.H = this.r.X();
        }
        return this.H;
    }

    private void e() {
        ImageView imageView;
        PAGProgressBar pAGProgressBar;
        LandingPageLoadingLayout landingPageLoadingLayout;
        ImageView imageView2;
        this.f = (SSWebView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.O);
        this.j = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.W);
        PangleViewStub pangleViewStub = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.Y);
        PangleViewStub pangleViewStub2 = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.Z);
        this.F = landingPageLoadingLayout = (LandingPageLoadingLayout)this.findViewById(520093721);
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.a(this.r, this.q, true);
            this.F.a();
        }
        if (this.C) {
            ImageView imageView3;
            g g2;
            com.bytedance.sdk.openadsdk.common.i i2;
            PangleViewStub pangleViewStub3 = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.aa);
            PangleViewStub pangleViewStub4 = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.X);
            pangleViewStub3.setVisibility(0);
            pangleViewStub4.setVisibility(0);
            RelativeLayout relativeLayout = (RelativeLayout)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.ac);
            LinearLayout linearLayout = (LinearLayout)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.ah);
            this.D = i2 = new com.bytedance.sdk.openadsdk.common.i((Context)this, relativeLayout, this.r);
            this.g = imageView3 = i2.c();
            imageView3.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
            this.E = g2 = new g((Context)this, linearLayout, this.f, this.r, "landingpage");
            return;
        }
        int n2 = h.b().m();
        if (n2 != 0) {
            if (n2 == 1 && pangleViewStub2 != null) {
                pangleViewStub2.setVisibility(0);
            }
        } else if (pangleViewStub != null) {
            pangleViewStub.setVisibility(0);
        }
        if ((imageView = (ImageView)this.findViewById(520093720)) != null) {
            imageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TTLandingPageActivity.this.f != null) {
                        if (TTLandingPageActivity.this.f.e()) {
                            TTLandingPageActivity.this.f.f();
                            return;
                        }
                        if (TTLandingPageActivity.this.g()) {
                            TTLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        TTLandingPageActivity.this.finish();
                    }
                }
            });
        }
        this.g = imageView2 = (ImageView)this.findViewById(520093716);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.h = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.ao);
        this.l = pAGProgressBar = (PAGProgressBar)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.ab);
        pAGProgressBar.setVisibility(0);
        TextView textView = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.an);
        textView.setText((CharSequence)s.a(o.a(), "tt_reward_feedback"));
        textView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTLandingPageActivity.this.a();
            }
        });
    }

    private void f() {
        x x2;
        this.o = x2 = new x((Context)this);
        x2.b(this.f).d(this.m).e(this.n).a(this.r).b(this.p).a(this.r.H()).f(this.r.bb()).a(this.f).c("landingpage").a(this);
    }

    private boolean g() {
        return !TextUtils.isEmpty((CharSequence)this.t) && this.t.contains((CharSequence)"__luban_sdk");
    }

    private void h() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.o.a("temai_back_event", jSONObject);
        }
        catch (Exception exception) {}
    }

    /*
     * Exception decompiling
     */
    private void i() {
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

    private void j() {
        TTAdDislikeToast tTAdDislikeToast = this.c;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.a(TTAdDislikeToast.getDislikeTip());
    }

    private void k() {
        if (!this.isFinishing()) {
            TTAdDislikeToast tTAdDislikeToast = this.c;
            if (tTAdDislikeToast == null) {
                return;
            }
            tTAdDislikeToast.a(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    protected void a() {
        if (this.isFinishing()) {
            return;
        }
        if (this.e.get()) {
            this.j();
            return;
        }
        if (this.b == null) {
            this.i();
        }
        this.b.a();
    }

    @Override
    public void a(boolean bl, JSONArray jSONArray) {
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onBackPressed() {
        if (this.g() && !this.u.getAndSet(true)) {
            this.h();
            this.b(0);
            return;
        }
        try {
            super.onBackPressed();
            return;
        }
        catch (Throwable throwable) {
            Object[] arrobject = new Object[]{"onBackPressed: ", throwable.getMessage()};
            com.bytedance.sdk.component.utils.l.d("TTAD.LandingPageAct", arrobject);
            return;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c();
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTLandingPageActivity_onCreate_25eba51ad9d383e12499a1be9e89d678(bundle);
    }

    /*
     * Exception decompiling
     */
    protected void onDestroy() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25.1 : ALOAD_0 : trying to set 1 previously set to 0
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
        super.onPause();
        x x2 = this.o;
        if (x2 != null) {
            x2.l();
        }
    }

    @Override
    protected void onResume() {
        j j2;
        super.onResume();
        x x2 = this.o;
        if (x2 != null) {
            x2.k();
        }
        if ((j2 = this.a) != null) {
            j2.g();
        }
        if (!this.G) {
            this.G = true;
            this.a(4);
        }
    }

    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.c.a(this, this.r);
    }

    protected void onStop() {
        super.onStop();
        j j2 = this.a;
        if (j2 != null) {
            j2.h();
        }
    }

    protected void safedk_TTLandingPageActivity_onCreate_25eba51ad9d383e12499a1be9e89d678(Bundle bundle) {
        SSWebView sSWebView;
        String string2;
        SSWebView sSWebView2;
        this.a(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.l.e()) {
            this.finish();
            return;
        }
        try {
            o.a((Context)this);
        }
        catch (Throwable throwable) {}
        long l2 = SystemClock.elapsedRealtime();
        try {
            this.setContentView(this.b());
        }
        catch (Throwable throwable) {
            this.finish();
            return;
        }
        Intent intent = this.getIntent();
        int n2 = intent.getIntExtra("sdk_version", 1);
        this.m = intent.getStringExtra("adid");
        this.n = intent.getStringExtra("log_extra");
        this.p = intent.getIntExtra("source", -1);
        this.t = string2 = intent.getStringExtra("url");
        this.b(4);
        String string3 = intent.getStringExtra("web_title");
        this.q = intent.getStringExtra("event_tag");
        this.v = intent.getStringExtra("gecko_id");
        if (b.c()) {
            String string4 = intent.getStringExtra("multi_process_materialmeta");
            if (string4 != null) {
                try {
                    this.r = com.bytedance.sdk.openadsdk.core.b.a(new JSONObject(string4));
                }
                catch (Exception exception) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", exception);
                }
            }
        } else {
            this.r = com.bytedance.sdk.openadsdk.core.s.a().b();
            com.bytedance.sdk.openadsdk.core.s.a().f();
        }
        if (this.r == null) {
            this.finish();
            return;
        }
        this.C = o.d().v();
        this.e();
        if (!TextUtils.isEmpty((CharSequence)this.v)) {
            int n3;
            this.w = com.bytedance.sdk.openadsdk.d.b.a().b();
            this.z = n3 = com.bytedance.sdk.openadsdk.d.b.a().a(this.w, this.v);
            int n4 = n3 > 0 ? 2 : 0;
            this.A = n4;
        }
        this.i = this;
        if (this.f != null) {
            com.bytedance.sdk.openadsdk.core.widget.a.c.a((Context)this).a(false).b(false).a(this.f.getWebView());
        }
        if ((sSWebView = this.f) != null && sSWebView.getWebView() != null) {
            this.a = new j(this.r, this.f.getWebView(), new i(){

                @Override
                public void a(int n2) {
                    c.a.a(TTLandingPageActivity.this.z, TTLandingPageActivity.this.y.get(), TTLandingPageActivity.this.B.get(), TTLandingPageActivity.this.x.get() - TTLandingPageActivity.this.B.get(), TTLandingPageActivity.this.r, "landingpage", n2);
                }
            }, this.A).a(true);
        }
        this.f();
        this.f.setLandingPage(true);
        this.f.setTag("landingpage");
        this.f.setMaterialMeta(this.r.aJ());
        SSWebView sSWebView3 = this.f;
        e e2 = new e(this.i, this.o, this.m, this.a, true){

            @Override
            public void onLoadResource(WebView webView, String string2) {
                super.onLoadResource(webView, string2);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
            }

            @Override
            public void onPageFinished(WebView webView, String string2) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$11;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
                this.safedk_TTLandingPageActivity$11_onPageFinished_1af914e6e2436e87b26d0e2b22115cd8(webView, string2);
            }

            /*
             * Exception decompiling
             */
            public void safedk_TTLandingPageActivity$11_onPageFinished_1af914e6e2436e87b26d0e2b22115cd8(WebView var1, String var2) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19.1 : ALOAD_0 : trying to set 1 previously set to 0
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
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public WebResourceResponse safedk_TTLandingPageActivity$11_shouldInterceptRequest_28dfad374ddc302a7489c83dc8fd56af(WebView webView, String string2) {
                WebResourceResponseModel webResourceResponseModel;
                block5 : {
                    try {
                        if (TextUtils.isEmpty((CharSequence)TTLandingPageActivity.this.v)) {
                            return super.shouldInterceptRequest(webView, string2);
                        }
                        TTLandingPageActivity.this.x.incrementAndGet();
                        webResourceResponseModel = com.bytedance.sdk.openadsdk.d.b.a().a(TTLandingPageActivity.this.w, TTLandingPageActivity.this.v, string2);
                        if (webResourceResponseModel == null) break block5;
                    }
                    catch (Throwable throwable) {
                        com.bytedance.sdk.component.utils.l.c("TTAD.LandingPageAct", "shouldInterceptRequest url error", throwable);
                        return super.shouldInterceptRequest(webView, string2);
                    }
                    if (webResourceResponseModel.getWebResourceResponse() == null) break block5;
                    TTLandingPageActivity.this.B.incrementAndGet();
                    com.bytedance.sdk.component.utils.l.b("TTAD.LandingPageAct", "GeckoLog: hit++");
                    return webResourceResponseModel.getWebResourceResponse();
                }
                if (webResourceResponseModel == null) return super.shouldInterceptRequest(webView, string2);
                if (webResourceResponseModel.getMsg() != 2) return super.shouldInterceptRequest(webView, string2);
                TTLandingPageActivity.this.y.incrementAndGet();
                return super.shouldInterceptRequest(webView, string2);
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$11;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string2, (WebResourceResponse)this.safedk_TTLandingPageActivity$11_shouldInterceptRequest_28dfad374ddc302a7489c83dc8fd56af(webView, string2));
            }
        };
        sSWebView3.setWebViewClient(e2);
        SSWebView sSWebView4 = this.f;
        if (sSWebView4 != null) {
            sSWebView4.setUserAgentString(l.a(sSWebView4.getWebView(), n2));
        }
        if (Build.VERSION.SDK_INT >= 21 && (sSWebView2 = this.f) != null) {
            sSWebView2.setMixedContentMode(0);
        }
        c.a(this.r, "landingpage", this.A);
        com.bytedance.sdk.openadsdk.utils.o.a(this.f, string2);
        this.f.setWebChromeClient(new d(this.o, this.a){

            @Override
            public void onProgressChanged(WebView webView, int n2) {
                super.onProgressChanged(webView, n2);
                if (TTLandingPageActivity.this.F != null) {
                    TTLandingPageActivity.this.F.a(n2);
                }
                if (TTLandingPageActivity.this.C) {
                    if (TTLandingPageActivity.this.D != null) {
                        TTLandingPageActivity.this.D.a(n2);
                    }
                    if (TTLandingPageActivity.this.E != null && n2 == 100) {
                        TTLandingPageActivity.this.E.a(webView);
                    }
                    return;
                }
                if (TTLandingPageActivity.this.l != null && !TTLandingPageActivity.this.isFinishing()) {
                    if (n2 == 100 && TTLandingPageActivity.this.l.isShown()) {
                        TTLandingPageActivity.this.l.setVisibility(8);
                        return;
                    }
                    TTLandingPageActivity.this.l.setProgress(n2);
                }
            }
        });
        if (this.f.getWebView() != null) {
            if (this.C) {
                this.f.getWebView().setOnTouchListener(new View.OnTouchListener(){
                    float a = 0.0f;

                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (TTLandingPageActivity.this.a != null) {
                            TTLandingPageActivity.this.a.a(motionEvent.getActionMasked());
                        }
                        if (motionEvent.getAction() == 0) {
                            this.a = motionEvent.getY();
                        }
                        if (motionEvent.getAction() == 2) {
                            float f2;
                            float f3 = motionEvent.getY();
                            if (f3 - (f2 = this.a) > 8.0f) {
                                if (TTLandingPageActivity.this.D != null) {
                                    TTLandingPageActivity.this.D.a();
                                }
                                if (TTLandingPageActivity.this.E != null) {
                                    TTLandingPageActivity.this.E.a();
                                }
                                return false;
                            }
                            if (f3 - f2 < -8.0f) {
                                if (TTLandingPageActivity.this.D != null) {
                                    TTLandingPageActivity.this.D.b();
                                }
                                if (TTLandingPageActivity.this.E != null) {
                                    TTLandingPageActivity.this.E.b();
                                }
                            }
                        }
                        return false;
                    }
                });
            } else {
                this.f.getWebView().setOnTouchListener(new View.OnTouchListener(){

                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (TTLandingPageActivity.this.a != null) {
                            TTLandingPageActivity.this.a.a(motionEvent.getActionMasked());
                        }
                        return false;
                    }
                });
            }
        }
        this.f.setDownloadListener(new DownloadListener(){

            public void onDownloadStart(String string2, String string3, String string4, String string5, long l2) {
                if (TTLandingPageActivity.this.s != null) {
                    TTLandingPageActivity.this.s.d();
                }
            }
        });
        TextView textView = this.h;
        if (textView != null) {
            if (TextUtils.isEmpty((CharSequence)string3)) {
                string3 = s.a((Context)this, "tt_web_title_default");
            }
            textView.setText((CharSequence)string3);
        }
        this.c();
        c.a.a(SystemClock.elapsedRealtime() - l2, this.r, "landingpage", this.w, this.v);
    }

}

