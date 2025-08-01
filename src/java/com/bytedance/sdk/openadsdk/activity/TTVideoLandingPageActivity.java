/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.AsyncTask
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.webkit.DownloadListener
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.api.d.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$b
 *  com.bykv.vk.openvk.preload.falconx.loader.ILoader
 *  com.bytedance.sdk.component.adexpress.c.a
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.common.PangleViewStub
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.widget.CornerIV
 *  com.bytedance.sdk.openadsdk.core.widget.a.d
 *  com.bytedance.sdk.openadsdk.core.widget.a.e
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.g.d
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.c
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.b;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.i;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.a.d;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class TTVideoLandingPageActivity
extends TTBaseActivity
implements com.bytedance.sdk.openadsdk.g.d {
    protected Button A;
    protected com.com.bytedance.overseas.sdk.a.c B;
    protected boolean C = false;
    protected String D;
    protected boolean E = false;
    protected boolean F = true;
    protected boolean G = false;
    protected String H = null;
    protected int I;
    protected com.bytedance.sdk.openadsdk.multipro.b.a J;
    protected j K;
    protected AtomicBoolean L = new AtomicBoolean(true);
    protected JSONArray M = null;
    protected String N;
    protected com.bytedance.sdk.openadsdk.core.b.a O = null;
    private ILoader P;
    private final AtomicInteger Q = new AtomicInteger(0);
    private final AtomicInteger R = new AtomicInteger(0);
    private final AtomicInteger S = new AtomicInteger(0);
    private int T;
    private int U;
    private final c.b V = new c.b(){

        public void a(boolean bl) {
            TTVideoLandingPageActivity.this.C = bl;
            if (!TTVideoLandingPageActivity.this.isFinishing()) {
                if (bl) {
                    ad.a((View)TTVideoLandingPageActivity.this.a, 8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)TTVideoLandingPageActivity.this.k.getLayoutParams();
                    TTVideoLandingPageActivity.this.q = marginLayoutParams.leftMargin;
                    TTVideoLandingPageActivity.this.p = marginLayoutParams.topMargin;
                    TTVideoLandingPageActivity.this.r = marginLayoutParams.width;
                    TTVideoLandingPageActivity.this.s = marginLayoutParams.height;
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -1;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.leftMargin = 0;
                    TTVideoLandingPageActivity.this.k.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
                    return;
                }
                ad.a((View)TTVideoLandingPageActivity.this.a, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)TTVideoLandingPageActivity.this.k.getLayoutParams();
                marginLayoutParams.width = TTVideoLandingPageActivity.this.r;
                marginLayoutParams.height = TTVideoLandingPageActivity.this.s;
                marginLayoutParams.leftMargin = TTVideoLandingPageActivity.this.q;
                marginLayoutParams.topMargin = TTVideoLandingPageActivity.this.p;
                TTVideoLandingPageActivity.this.k.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
            }
        }
    };
    private final v.a W = new v.a(){

        private void a(int n2) {
            if (TTVideoLandingPageActivity.this.I == 0 && n2 != 0 && TTVideoLandingPageActivity.this.a != null && TTVideoLandingPageActivity.this.H != null) {
                TTVideoLandingPageActivity.this.a.a_(TTVideoLandingPageActivity.this.H);
            }
            if (TTVideoLandingPageActivity.this.m != null && TTVideoLandingPageActivity.this.m.getNativeVideoController() != null && !TTVideoLandingPageActivity.this.E && TTVideoLandingPageActivity.this.I != n2) {
                ((com.bytedance.sdk.openadsdk.core.video.nativevideo.c)TTVideoLandingPageActivity.this.m.getNativeVideoController()).d(n2);
            }
            TTVideoLandingPageActivity.this.I = n2;
        }

        @Override
        public void a(Context context, Intent intent, boolean bl, final int n2) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    2.this.a(n2);
                }
            });
        }

    };
    protected SSWebView a;
    protected ImageView b;
    protected ImageView c;
    protected TextView d;
    protected Context e;
    protected int f;
    protected String g;
    protected String h;
    protected x i;
    protected int j;
    protected FrameLayout k;
    protected int l = -1;
    protected NativeVideoTsView m;
    protected long n;
    protected q o;
    protected int p = 0;
    protected int q = 0;
    protected int r = 0;
    protected int s = 0;
    protected String t = "\u30c0\u30a6\u30f3\u30ed\u30fc\u30c9";
    protected RelativeLayout u;
    protected TextView v;
    protected CornerIV w;
    protected TextView x;
    protected TextView y;
    protected PangleViewStub z;

    private void a(final int n2) {
        if (this.c != null) {
            if (!this.q()) {
                return;
            }
            aa.a((Runnable)new Runnable(){

                public void run() {
                    ad.a((View)TTVideoLandingPageActivity.this.c, n2);
                }
            });
        }
    }

    private void a(com.bykv.vk.openvk.component.video.api.d.c c2) {
        boolean bl = this.E;
        boolean bl2 = true;
        Boolean bl3 = bl2;
        if (!bl && !c2.o()) {
            bl2 = false;
        }
        this.E = bl2;
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", bl3);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bl3);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", (Boolean)this.E);
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", (Long)c2.e());
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", (Long)(c2.h() + c2.f()));
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", (Long)c2.h());
    }

    private void a(final String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        Button button = this.A;
        if (button != null) {
            button.post(new Runnable(){

                public void run() {
                    if (TTVideoLandingPageActivity.this.A != null && !TTVideoLandingPageActivity.this.isFinishing()) {
                        TTVideoLandingPageActivity.this.A.setText((CharSequence)string);
                    }
                }
            });
        }
    }

    private void l() {
        q q2 = this.o;
        if (q2 != null && q2.M() == 4) {
            Button button;
            this.z.setVisibility(0);
            this.A = button = (Button)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.am);
            if (button != null) {
                this.a(this.b());
                this.A.setOnClickListener((View.OnClickListener)this.O);
                this.A.setOnTouchListener((View.OnTouchListener)this.O);
            }
        }
    }

    private void m() {
        x x2;
        this.i = x2 = new x((Context)this);
        x2.b(this.a).d(this.g).e(this.h).b(this.j).a(this.o).a(this.o.H()).a(this.a).c("landingpage_split_screen").f(this.o.bb());
    }

    private void n() {
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null && !this.p()) {
            this.m.m();
        }
    }

    private void o() {
        if (this.m != null && !this.p()) {
            this.m.m();
        }
    }

    private boolean p() {
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            return this.m.getNativeVideoController().o();
        }
        return true;
    }

    private boolean q() {
        return !TextUtils.isEmpty((CharSequence)this.H) && this.H.contains((CharSequence)"__luban_sdk");
    }

    private void r() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.i.a("temai_back_event", jSONObject);
        }
        catch (Exception exception) {}
    }

    protected abstract View a();

    public void a(boolean bl, JSONArray jSONArray) {
        if (bl && jSONArray != null && jSONArray.length() > 0) {
            this.M = jSONArray;
        }
    }

    protected String b() {
        q q2 = this.o;
        if (q2 != null && !TextUtils.isEmpty((CharSequence)q2.X())) {
            this.t = this.o.X();
        }
        return this.t;
    }

    protected void c() {
        ImageView imageView;
        NativeVideoTsView nativeVideoTsView;
        ImageView imageView2;
        this.z = (PangleViewStub)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.W);
        this.a = (SSWebView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.O);
        this.b = imageView2 = (ImageView)this.findViewById(520093720);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.a != null) {
                        if (TTVideoLandingPageActivity.this.a.e()) {
                            TTVideoLandingPageActivity.this.a.f();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.q()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        NativeVideoTsView nativeVideoTsView = TTVideoLandingPageActivity.this.m;
                        JSONObject jSONObject = null;
                        if (nativeVideoTsView != null) {
                            com.bykv.vk.openvk.component.video.api.d.c c2 = TTVideoLandingPageActivity.this.m.getNativeVideoController();
                            jSONObject = null;
                            if (c2 != null) {
                                jSONObject = ac.a(TTVideoLandingPageActivity.this.o, TTVideoLandingPageActivity.this.m.getNativeVideoController().f(), TTVideoLandingPageActivity.this.m.getNativeVideoController().l());
                            }
                        }
                        JSONObject jSONObject2 = jSONObject;
                        c.a(TTVideoLandingPageActivity.this.o, "embeded_ad", "detail_back", TTVideoLandingPageActivity.this.f(), TTVideoLandingPageActivity.this.g(), jSONObject2, null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        if ((nativeVideoTsView = this.m) != null) {
            nativeVideoTsView.setIsAutoPlay(this.G);
        }
        this.c = imageView = (ImageView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.I);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.m != null) {
                        com.bykv.vk.openvk.component.video.api.d.c c2 = TTVideoLandingPageActivity.this.m.getNativeVideoController();
                        JSONObject jSONObject = null;
                        if (c2 != null) {
                            jSONObject = ac.a(TTVideoLandingPageActivity.this.o, TTVideoLandingPageActivity.this.m.getNativeVideoController().f(), TTVideoLandingPageActivity.this.m.getNativeVideoController().l());
                        }
                        JSONObject jSONObject2 = jSONObject;
                        c.a(TTVideoLandingPageActivity.this.o, "embeded_ad", "detail_skip", TTVideoLandingPageActivity.this.f(), TTVideoLandingPageActivity.this.g(), jSONObject2, null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.d = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.ao);
        this.k = (FrameLayout)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.H);
        this.u = (RelativeLayout)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.J);
        this.v = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.L);
        this.x = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.M);
        this.y = (TextView)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.N);
        this.w = (CornerIV)this.findViewById(com.bytedance.sdk.openadsdk.utils.i.K);
        this.h();
    }

    /*
     * Exception decompiling
     */
    protected void d() {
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
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected abstract boolean e();

    protected long f() {
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            return this.m.getNativeVideoController().h();
        }
        return 0L;
    }

    protected int g() {
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            return this.m.getNativeVideoController().j();
        }
        return 0;
    }

    protected void h() {
        q q2 = this.o;
        if (q2 != null) {
            if (q2.M() != 4) {
                return;
            }
            ad.a((View)this.u, 0);
            String string = !TextUtils.isEmpty((CharSequence)this.o.V()) ? this.o.V() : (!TextUtils.isEmpty((CharSequence)this.o.W()) ? this.o.W() : (!TextUtils.isEmpty((CharSequence)this.o.L()) ? this.o.L() : ""));
            if (this.o.N() != null && this.o.N().a() != null) {
                ad.a((View)this.w, 0);
                ad.a((View)this.v, 4);
                com.bytedance.sdk.openadsdk.k.c.a().a(this.o.N(), (ImageView)this.w, this.o);
            } else if (!TextUtils.isEmpty((CharSequence)string)) {
                ad.a((View)this.w, 4);
                ad.a((View)this.v, 0);
                this.v.setText((CharSequence)string.substring(0, 1));
            }
            if (!TextUtils.isEmpty((CharSequence)this.o.X())) {
                this.y.setText((CharSequence)this.o.X());
            }
            if (!TextUtils.isEmpty((CharSequence)string)) {
                this.x.setText((CharSequence)string);
            }
            ad.a((View)this.x, 0);
            ad.a((View)this.y, 0);
        }
    }

    public void i() {
        com.bytedance.sdk.openadsdk.core.b.a a2;
        q q2 = this.o;
        if (q2 == null) {
            return;
        }
        this.B = com.com.bytedance.overseas.sdk.a.d.a((Context)this, (q)q2, (String)this.D);
        this.O = a2 = new com.bytedance.sdk.openadsdk.core.b.a((Context)this, this.o, this.D, this.j);
        a2.a(false);
        this.O.c(true);
        this.y.setOnClickListener((View.OnClickListener)this.O);
        this.y.setOnTouchListener((View.OnTouchListener)this.O);
        this.O.a(this.B);
    }

    protected void j() {
        v.a(this.W, this.e);
    }

    protected void k() {
        try {
            v.a(this.W);
        }
        catch (Exception exception) {}
    }

    public void onBackPressed() {
        NativeVideoTsView nativeVideoTsView;
        if (this.C && (nativeVideoTsView = this.m) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((com.bykv.vk.openvk.component.video.api.d.a)this.m.getNativeVideoController()).e(null, null);
            this.C = false;
            return;
        }
        if (this.q() && !this.L.getAndSet(true)) {
            this.r();
            this.a(0);
            return;
        }
        super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l();
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTVideoLandingPageActivity_onCreate_00f7eed8d0b750507d9a73e3bf289e5e(bundle);
    }

    /*
     * Exception decompiling
     */
    protected void onDestroy() {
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

    protected void onPause() {
        super.onPause();
        x x2 = this.i;
        if (x2 != null) {
            x2.l();
        }
        this.o();
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.a(this.m.getNativeVideoController());
        }
    }

    @Override
    protected void onResume() {
        j j2;
        super.onResume();
        if (!this.F) {
            this.n();
        }
        this.F = false;
        x x2 = this.i;
        if (x2 != null) {
            x2.k();
        }
        if ((j2 = this.K) != null) {
            j2.g();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        q q2;
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = (q2 = this.o) != null ? q2.ao().toString() : null;
        bundle.putString("material_meta", string);
        bundle.putLong("video_play_position", this.n);
        bundle.putBoolean("is_complete", this.E);
        long l2 = this.n;
        NativeVideoTsView nativeVideoTsView = this.m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            l2 = this.m.getNativeVideoController().e();
        }
        bundle.putLong("video_play_position", l2);
        super.onSaveInstanceState(bundle);
    }

    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.c.a((Activity)this, (q)this.o);
    }

    protected void onStop() {
        super.onStop();
        j j2 = this.K;
        if (j2 != null) {
            j2.h();
        }
    }

    /*
     * Exception decompiling
     */
    protected void safedk_TTVideoLandingPageActivity_onCreate_00f7eed8d0b750507d9a73e3bf289e5e(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl211.1 : ALOAD_1 : trying to set 1 previously set to 0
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

    private static class a
    extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap a;
        private final WeakReference<b> b;

        private a(Bitmap bitmap, b b2) {
            this.a = bitmap;
            this.b = new WeakReference((Object)b2);
        }

        protected /* varargs */ Drawable a(Void ... arrvoid) {
            Bitmap bitmap;
            block3 : {
                try {
                    bitmap = com.bytedance.sdk.component.adexpress.c.a.a((Context)o.a(), (Bitmap)this.a, (int)25);
                    if (bitmap != null) break block3;
                    return null;
                }
                catch (Throwable throwable) {
                    l.e("TTVideoLandingPage", throwable.getMessage());
                    return null;
                }
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(o.a().getResources(), bitmap);
            return bitmapDrawable;
        }

        protected void a(Drawable drawable) {
            WeakReference<b> weakReference;
            if (drawable != null && (weakReference = this.b) != null && weakReference.get() != null) {
                ((b)this.b.get()).a(drawable);
            }
        }

        protected /* synthetic */ Object doInBackground(Object[] arrobject) {
            return this.a((Void[])arrobject);
        }

        protected /* synthetic */ void onPostExecute(Object object) {
            this.a((Drawable)object);
        }
    }

}

