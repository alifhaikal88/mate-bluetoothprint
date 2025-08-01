/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorListenerAdapter
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.http.SslError
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.LinearInterpolator
 *  android.webkit.DownloadListener
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bykv.vk.openvk.preload.falconx.loader.ILoader
 *  com.bytedance.sdk.component.adexpress.c.a
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.b.a
 *  com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout
 *  com.bytedance.sdk.openadsdk.core.aa
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.c.c
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.core.widget.a.c
 *  com.bytedance.sdk.openadsdk.core.widget.a.d
 *  com.bytedance.sdk.openadsdk.core.widget.a.e
 *  com.bytedance.sdk.openadsdk.core.widget.b
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.bytedance.sdk.openadsdk.utils.l
 *  com.bytedance.sdk.openadsdk.utils.o
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.c.a;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.f.b;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class o {
    private View A;
    private long B;
    private final AtomicBoolean C = new AtomicBoolean(false);
    private final Activity D;
    private String E;
    private com.com.bytedance.overseas.sdk.a.c F;
    private j G;
    private boolean H;
    private final AtomicBoolean I = new AtomicBoolean(false);
    private boolean J;
    private e K;
    private String L;
    private ILoader M;
    private volatile int N = 0;
    private volatile int O = 0;
    private volatile int P = 0;
    private int Q;
    private int R;
    ImageView a;
    FrameLayout b;
    TextView c;
    FrameLayout d;
    TextView e;
    RelativeLayout f;
    final q g;
    FrameLayout h;
    ObjectAnimator i;
    ValueAnimator j;
    ObjectAnimator k;
    ObjectAnimator l;
    c.a m;
    com.bytedance.sdk.openadsdk.core.b.a n;
    com.bytedance.sdk.openadsdk.core.b.b o;
    private View p;
    private TextView q;
    private TextView r;
    private TTRoundRectImageView s;
    private TextView t;
    private x u;
    private SSWebView v;
    private FrameLayout w;
    private LandingPageLoadingLayout x;
    private View y;
    private ImageView z;

    public o(Activity activity, final q q2, String string, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.b.b b2;
        this.D = activity;
        this.g = q2;
        this.E = string;
        if (q2 != null) {
            this.L = q2.af();
        }
        if (!TextUtils.isEmpty((CharSequence)this.L)) {
            int n2;
            this.M = com.bytedance.sdk.openadsdk.d.b.a().b();
            this.Q = n2 = com.bytedance.sdk.openadsdk.d.b.a().a(this.M, this.L);
            int n3 = n2 > 0 ? 2 : 0;
            this.R = n3;
        }
        boolean bl = o.c(q2);
        if (o.b(q2)) {
            this.E = "landingpage_split_screen";
        } else if (bl) {
            this.E = "landingpage_direct";
        }
        this.n = new com.bytedance.sdk.openadsdk.core.b.a(com.bytedance.sdk.openadsdk.core.o.a(), q2, this.E, ac.a(string));
        View view = activity.findViewById(16908290);
        this.n.a(view);
        this.o = b2 = new com.bytedance.sdk.openadsdk.core.b.b(com.bytedance.sdk.openadsdk.core.o.a(), q2, this.E, ac.a(string), true){

            public boolean a(i i2, Map<String, Object> map) {
                if (o.f(q2) && o.this.K != null) {
                    o.this.K.a(i2);
                    o.this.K.a(map);
                    if (o.e(o.this.g) || o.this.J) {
                        return true;
                    }
                }
                return super.a(i2, map);
            }
        };
        b2.a(view);
        this.h = frameLayout;
        if (bl) {
            try {
                ValueAnimator valueAnimator;
                int[] arrn = new int[]{0, (int)(1000L * q2.i().b())};
                this.j = valueAnimator = ValueAnimator.ofInt((int[])arrn);
                valueAnimator.setDuration((long)(1000.0f * ((float)q2.i().b() / l.d)));
                this.j.setInterpolator((TimeInterpolator)new LinearInterpolator());
                this.j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (o.this.m != null) {
                            o.this.m.a(((Integer)valueAnimator.getAnimatedValue()).longValue(), 1000L * o.this.g.i().b());
                        }
                    }
                });
                this.j.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

                    public void onAnimationEnd(Animator animator) {
                        if (o.this.m != null) {
                            o.this.m.a(1000L * o.this.g.i().b(), 100);
                        }
                    }
                });
                this.j.start();
                return;
            }
            catch (Exception exception) {
                Log.e((String)"LandingPageModel", (String)"LandingPageModel: ", (Throwable)exception);
            }
        }
    }

    public static boolean a(q q2) {
        boolean bl;
        block4 : {
            block5 : {
                bl = false;
                if (q2 == null) break block4;
                if (o.g(q2)) {
                    return false;
                }
                if (o.c(q2)) break block5;
                boolean bl2 = o.b(q2);
                bl = false;
                if (!bl2) break block4;
            }
            bl = true;
        }
        return bl;
    }

    public static boolean b(q q2) {
        boolean bl;
        block4 : {
            block5 : {
                if (q2 == null) {
                    return false;
                }
                int n2 = q2.M();
                bl = false;
                if (n2 != 3) break block4;
                int n3 = q2.o();
                bl = false;
                if (n3 != 6) break block4;
                boolean bl2 = t.b(q2);
                bl = false;
                if (bl2) break block4;
                int n4 = q2.ak();
                bl = false;
                if (n4 != 1) break block4;
                if (q2.al() == 0.0f) break block5;
                float f2 = q2.al() FCMPL 100.0f;
                bl = false;
                if (f2 != false) break block4;
            }
            bl = true;
        }
        return bl;
    }

    public static boolean c(q q2) {
        boolean bl;
        block5 : {
            block6 : {
                if (q2 == null) {
                    return false;
                }
                if (o.g(q2)) {
                    return true;
                }
                int n2 = q2.M();
                bl = false;
                if (n2 != 3) break block5;
                int n3 = q2.o();
                bl = false;
                if (n3 != 5) break block5;
                boolean bl2 = t.b(q2);
                bl = false;
                if (bl2) break block5;
                if (q2.al() == 0.0f) break block6;
                float f2 = q2.al() FCMPL 100.0f;
                bl = false;
                if (f2 != false) break block5;
            }
            bl = true;
        }
        return bl;
    }

    public static boolean d(q q2) {
        return o.c(q2) && !o.g(q2);
    }

    public static boolean e(q q2) {
        return q2 != null && q2.aP() != 1 && o.f(q2);
    }

    public static boolean f(q q2) {
        return q2 != null && (q2.o() == 19 || q2.o() == 20);
    }

    public static boolean g(q q2) {
        return q2 != null && q2.o() == 19;
    }

    public static boolean h(q q2) {
        if (q2 == null) {
            return false;
        }
        boolean bl = com.bytedance.sdk.openadsdk.core.o.d().v();
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = q2.G();
            bl2 = false;
            if (bl3) {
                boolean bl4 = o.b(q2);
                bl2 = false;
                if (!bl4) {
                    boolean bl5 = o.c(q2);
                    bl2 = false;
                    if (!bl5) {
                        bl2 = true;
                    }
                }
            }
        }
        return bl2;
    }

    private void i() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        SSWebView sSWebView = this.v;
        if (sSWebView != null && sSWebView.getWebView() != null) {
            e e2;
            com.bytedance.sdk.openadsdk.core.widget.a.c.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a(false).b(false).a(this.v.getWebView());
            SSWebView sSWebView2 = this.v;
            if (sSWebView2 != null && sSWebView2.getWebView() != null) {
                j j2;
                this.G = j2 = new j(this.g, this.v.getWebView(), new com.bytedance.sdk.openadsdk.b.i(){

                    @Override
                    public void a(int n2) {
                        c.a.a(o.this.Q, o.this.P, o.this.O, o.this.N - o.this.O, o.this.g, o.this.E, n2);
                    }
                }, this.R).a(true);
                j2.a(this.E);
            }
            this.j();
            this.v.setLandingPage(true);
            this.v.setTag(this.E);
            this.v.setMaterialMeta(this.g.aJ());
            this.K = e2 = new e(com.bytedance.sdk.openadsdk.core.o.a(), this.u, this.g.Y(), this.G, true){

                public void onLoadResource(WebView webView, String string) {
                    super.onLoadResource(webView, string);
                    CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                }

                public void onPageFinished(WebView webView, String string) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/o$12;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                    this.safedk_o$12_onPageFinished_12795e920b30f431947f495459af3ec8(webView, string);
                }

                public void onPageStarted(WebView webView, String string, Bitmap bitmap) {
                    super.onPageStarted(webView, string, bitmap);
                    if (o.this.D instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
                        ((com.bytedance.sdk.openadsdk.core.video.c.c)o.this.D).b();
                    }
                    o.this.B = System.currentTimeMillis();
                }

                public void onReceivedError(WebView webView, int n2, String string, String string2) {
                    super.onReceivedError(webView, n2, string, string2);
                    String string3 = 12.d((String)string2);
                    j j2 = this.f;
                    boolean bl = true;
                    if (j2 != null) {
                        boolean bl2 = webView != null && string2 != null && string2.equals((Object)webView.getUrl());
                        this.f.a(webView, n2, string, string2, 12.d((String)string2), bl2);
                    }
                    boolean bl3 = string3 != null && string3.startsWith("image");
                    if (string3 == null || !string3.startsWith("mp4")) {
                        bl = false;
                    }
                    if (!(bl3 || bl || o.this.C.get())) {
                        o.this.m();
                    }
                }

                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        o.this.m();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                public void safedk_o$12_onPageFinished_12795e920b30f431947f495459af3ec8(WebView webView, String string) {
                    super.onPageFinished(webView, string);
                    o.this.k();
                }

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public WebResourceResponse safedk_o$12_shouldInterceptRequest_6c295cd0c541cf78581d552845194e46(WebView webView, String string) {
                    WebResourceResponseModel webResourceResponseModel;
                    block5 : {
                        try {
                            if (TextUtils.isEmpty((CharSequence)o.this.L)) {
                                return super.shouldInterceptRequest(webView, string);
                            }
                            o.n(o.this);
                            webResourceResponseModel = com.bytedance.sdk.openadsdk.d.b.a().a(o.this.M, o.this.L, string);
                            if (webResourceResponseModel == null) break block5;
                        }
                        catch (Throwable throwable) {
                            com.bytedance.sdk.component.utils.l.c((String)"LandingPageModel", (String)"shouldInterceptRequest url error", (Throwable)throwable);
                            return super.shouldInterceptRequest(webView, string);
                        }
                        if (webResourceResponseModel.getWebResourceResponse() == null) break block5;
                        o.p(o.this);
                        com.bytedance.sdk.component.utils.l.b((String)"LandingPageModel", (String)"GeckoLog: hit++");
                        return webResourceResponseModel.getWebResourceResponse();
                    }
                    if (webResourceResponseModel == null) return super.shouldInterceptRequest(webView, string);
                    if (webResourceResponseModel.getMsg() != 2) return super.shouldInterceptRequest(webView, string);
                    o.q(o.this);
                    return super.shouldInterceptRequest(webView, string);
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/o$12;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)this.safedk_o$12_shouldInterceptRequest_6c295cd0c541cf78581d552845194e46(webView, string));
                }
            };
            this.v.setWebViewClient((WebViewClient)e2);
            this.K.a(this.g);
            this.K.a(this.E);
            this.v.setWebChromeClient((WebChromeClient)new com.bytedance.sdk.openadsdk.core.widget.a.d(this.u, this.G){

                public void onProgressChanged(WebView webView, int n2) {
                    super.onProgressChanged(webView, n2);
                    if (o.this.D != null && !o.this.D.isFinishing() && n2 == 100) {
                        o.this.k();
                    }
                    if (o.this.x != null) {
                        o.this.x.a(n2);
                    }
                }
            });
            if (this.F == null) {
                this.F = com.com.bytedance.overseas.sdk.a.d.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (q)this.g, (String)this.E);
            }
            this.v.setDownloadListener(new DownloadListener(){

                public void onDownloadStart(String string, String string2, String string3, String string4, long l2) {
                    if (o.this.F != null) {
                        o.this.F.d();
                    }
                }
            });
            SSWebView sSWebView3 = this.v;
            sSWebView3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a((WebView)sSWebView3.getWebView(), (int)5509));
            if (Build.VERSION.SDK_INT >= 21) {
                this.v.setMixedContentMode(0);
            }
            this.v.getWebView().setOnTouchListener(new View.OnTouchListener(){

                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!o.this.J || o.f(o.this.g)) {
                        o.this.o.onTouch(view, motionEvent);
                    }
                    if ((!o.this.J || o.f(o.this.g)) && motionEvent.getAction() == 1 && o.this.o.g()) {
                        o.this.v.getWebView().performClick();
                        o.this.J = true;
                    }
                    if (o.this.G != null) {
                        o.this.G.a(motionEvent.getActionMasked());
                    }
                    return false;
                }
            });
            this.v.getWebView().setOnClickListener((View.OnClickListener)this.o);
            c.a(this.g, this.E, this.R);
            com.bytedance.sdk.openadsdk.utils.o.a((SSWebView)this.v, (String)this.g.P());
            this.H = true;
        }
        if (this.v != null && (landingPageLoadingLayout = this.x) != null) {
            landingPageLoadingLayout.a();
        }
    }

    private void j() {
        x x2;
        this.u = x2 = new x((Context)this.D);
        x2.b(this.v).d(this.g.Y()).e(this.g.ac()).a(this.g).b(-1).a(this.g.H()).c(this.E).f(this.g.bb()).a(this.v).a(new com.bytedance.sdk.openadsdk.core.widget.b(){

            public void a() {
                if (o.this.K != null) {
                    o.this.K.a();
                }
            }
        });
    }

    private void k() {
        if (!this.C.get()) {
            if (this.I.get()) {
                return;
            }
            this.C.set(true);
            c.a(this.g, this.E, System.currentTimeMillis() - this.B, true);
            this.l();
        }
    }

    private void l() {
        this.f.setVisibility(8);
        if (!o.c(this.g)) {
            ObjectAnimator objectAnimator;
            if (!this.c()) {
                return;
            }
            this.l = objectAnimator = ObjectAnimator.ofFloat((Object)this, (String)"timeVisible", (float[])new float[]{0.0f, 1.0f});
            objectAnimator.setDuration(100L);
            this.l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)o.this.w.getLayoutParams();
                    double d2 = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                    Double.isNaN((double)d2);
                    layoutParams.weight = (float)(d2 * 0.25);
                    o o2 = o.this;
                    double d3 = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                    Double.isNaN((double)d3);
                    o2.a((float)(1.0 - d3 * 0.2));
                    o.this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                }
            });
            this.l.start();
        }
    }

    private void m() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        if (this.C.get()) {
            return;
        }
        this.n();
        this.I.set(true);
        Activity activity = this.D;
        if (activity instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
            ((com.bytedance.sdk.openadsdk.core.video.c.c)activity).c();
        }
        if ((landingPageLoadingLayout = this.x) != null) {
            landingPageLoadingLayout.b();
        }
        this.p.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)this.p.getLayoutParams();
        layoutParams.addRule(13);
        layoutParams.addRule(10, 0);
        this.p.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        if (this.g.N() != null && !TextUtils.isEmpty((CharSequence)this.g.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.g.N().a(), this.g.N().b(), this.g.N().c(), (ImageView)this.s, this.g);
        }
        this.q.setText((CharSequence)this.g.L());
        this.r.setText((CharSequence)this.g.W());
        if (this.t != null) {
            this.b();
            this.t.setClickable(true);
            this.t.setOnClickListener((View.OnClickListener)this.n);
            this.t.setOnTouchListener((View.OnTouchListener)this.n);
        }
    }

    static /* synthetic */ int n(o o2) {
        int n2 = o2.N;
        o2.N = n2 + 1;
        return n2;
    }

    private void n() {
        Activity activity;
        if (o.c(this.g) && (activity = this.D) instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
            ((com.bytedance.sdk.openadsdk.core.video.c.c)activity).b();
            ((com.bytedance.sdk.openadsdk.core.video.c.c)this.D).i();
        }
    }

    private void o() {
        if (this.c()) {
            ObjectAnimator objectAnimator;
            this.y.setVisibility(0);
            this.i = objectAnimator = ObjectAnimator.ofFloat((Object)this.z, (String)"translationY", (float[])new float[]{16.0f, 0.0f}).setDuration(500L);
            objectAnimator.setRepeatMode(2);
            this.i.setRepeatCount(-1);
            this.i.start();
            this.y.setClickable(true);
            this.y.setOnTouchListener(new View.OnTouchListener(){

                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!o.this.J) {
                        o.this.o.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    o.this.k = ObjectAnimator.ofFloat((Object)this, (String)"timeSlide", (float[])new float[]{0.0f, 1.0f});
                    o.this.k.setDuration(200L);
                    o.this.k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)o.this.w.getLayoutParams();
                            double d2 = 2.07f * ((Float)valueAnimator.getAnimatedValue()).floatValue();
                            Double.isNaN((double)d2);
                            layoutParams.weight = (float)(d2 + 0.25);
                            o o2 = o.this;
                            double d3 = ((Float)valueAnimator.getAnimatedValue()).floatValue();
                            Double.isNaN((double)d3);
                            o2.a((float)(0.800000011920929 - d3 * 0.5));
                            o.this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                        }
                    });
                    if (o.this.o.g()) {
                        o.this.y.performClick();
                        o.this.J = true;
                    }
                    o.this.k.start();
                    o.this.y.setVisibility(8);
                    return true;
                }

            });
            this.y.setOnClickListener((View.OnClickListener)this.o);
        }
        if (!this.p()) {
            this.h.setVisibility(8);
            this.b.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    c.b(o.this.g, o.this.E);
                }
            });
            q q2 = this.g;
            if (q2 != null && q2.Q() != null && this.g.Q().size() > 0 && this.g.Q().get(0) != null && !TextUtils.isEmpty((CharSequence)((n)this.g.Q().get(0)).a())) {
                com.bytedance.sdk.openadsdk.k.c.a().a((n)this.g.Q().get(0), this.a, this.g);
            }
        }
        try {
            String string = ((n)this.g.Q().get(0)).a();
            d.a().a(string).a(((n)this.g.Q().get(0)).b()).b(((n)this.g.Q().get(0)).c()).d(ad.d((Context)com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(new h(){

                public Bitmap a(Bitmap bitmap) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        return a.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (Bitmap)bitmap, (int)25);
                    }
                    return null;
                }
            }).a(new b<Bitmap>(this.g, string, new com.bytedance.sdk.component.d.o<Bitmap>(){

                public void a(int n2, String string, Throwable throwable) {
                }

                /*
                 * Exception decompiling
                 */
                public void a(k<Bitmap> var1) {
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
            }));
        }
        catch (Exception exception) {}
    }

    static /* synthetic */ int p(o o2) {
        int n2 = o2.O;
        o2.O = n2 + 1;
        return n2;
    }

    private boolean p() {
        return q.c(this.g);
    }

    static /* synthetic */ int q(o o2) {
        int n2 = o2.P;
        o2.P = n2 + 1;
        return n2;
    }

    static /* synthetic */ boolean x(o o2) {
        return o2.p();
    }

    public void a() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        SSWebView sSWebView;
        View view;
        View view2;
        Long l2 = SystemClock.elapsedRealtime();
        this.v = sSWebView = (SSWebView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.t);
        if (sSWebView != null && !q.a(this.g)) {
            this.v.c_();
        } else {
            ad.a((View)this.v, (int)8);
        }
        this.w = (FrameLayout)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.s);
        this.x = (LandingPageLoadingLayout)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.x);
        this.y = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.u);
        this.z = (ImageView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.v);
        this.A = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.E);
        this.b = (FrameLayout)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.q);
        this.a = (ImageView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.r);
        this.f = (RelativeLayout)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.w);
        this.c = (TextView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.bt);
        this.d = (FrameLayout)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.j);
        this.p = view = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.y);
        if (view == null) {
            this.p = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.G);
        }
        this.q = (TextView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.A);
        this.r = (TextView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.B);
        this.s = (TTRoundRectImageView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.z);
        this.t = (TextView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.C);
        if (this.c != null && this.g.i() != null) {
            this.c.setText((CharSequence)this.g.i().c());
        }
        this.e = (TextView)this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.D);
        if ((o.c(this.g) || o.b(this.g)) && this.g.i() != null) {
            TextView textView = this.e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            l.c().postDelayed(new Runnable(){

                public void run() {
                    if (!o.this.C.get()) {
                        c.a(o.this.g, o.this.E, System.currentTimeMillis() - o.this.B, false);
                        o.this.m();
                    }
                }
            }, 1000L * this.g.i().a());
        }
        this.i();
        if (o.b(this.g)) {
            this.o();
            if (!this.c()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)this.w.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
        }
        if (o.c(this.g) && (view2 = this.A) != null) {
            view2.setVisibility(8);
        }
        if ((landingPageLoadingLayout = this.x) != null) {
            landingPageLoadingLayout.a(this.g, this.E);
        }
        c.a.a(SystemClock.elapsedRealtime() - l2, this.g, this.E, this.M, this.L);
    }

    public void a(float f2) {
        try {
            ((com.bytedance.sdk.openadsdk.core.video.c.c)this.D).d();
        }
        catch (Throwable throwable) {}
    }

    public void a(c.a a2) {
        this.m = a2;
    }

    protected void b() {
        q q2 = this.g;
        if (q2 != null && !TextUtils.isEmpty((CharSequence)q2.X())) {
            this.t.setText((CharSequence)this.g.X());
        }
    }

    public boolean c() {
        return this.g.ad() == 15 || this.g.ad() == 16;
        {
        }
    }

    public void d() {
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.A;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void e() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        SSWebView sSWebView;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        SSWebView sSWebView2;
        ValueAnimator valueAnimator;
        j j2;
        ObjectAnimator objectAnimator3;
        j j3 = this.G;
        if (j3 != null && (sSWebView2 = this.v) != null) {
            j3.a(sSWebView2);
        }
        if ((valueAnimator = this.j) != null) {
            valueAnimator.removeAllUpdateListeners();
            this.j.removeAllListeners();
            this.j.cancel();
        }
        if ((objectAnimator = this.k) != null) {
            objectAnimator.removeAllUpdateListeners();
            this.k.cancel();
        }
        if ((objectAnimator3 = this.l) != null) {
            objectAnimator3.removeAllUpdateListeners();
            this.l.cancel();
        }
        if ((landingPageLoadingLayout = this.x) != null) {
            landingPageLoadingLayout.b();
        }
        if ((objectAnimator2 = this.i) != null) {
            objectAnimator2.cancel();
        }
        if ((sSWebView = this.v) != null) {
            aa.a((WebView)sSWebView.getWebView());
        }
        this.v = null;
        x x2 = this.u;
        if (x2 != null) {
            x2.m();
        }
        if ((j2 = this.G) != null) {
            j2.c(true);
        }
        if (!TextUtils.isEmpty((CharSequence)this.L) && this.H) {
            c.a.a(this.O, this.N, this.g);
        }
        com.bytedance.sdk.openadsdk.d.b.a().a(this.M);
    }

    public void f() {
        j j2;
        x x2 = this.u;
        if (x2 != null) {
            x2.k();
        }
        if ((j2 = this.G) != null) {
            j2.g();
        }
    }

    public void g() {
        j j2 = this.G;
        if (j2 != null) {
            j2.h();
        }
    }

    public void h() {
        x x2 = this.u;
        if (x2 != null) {
            x2.l();
        }
    }

}

