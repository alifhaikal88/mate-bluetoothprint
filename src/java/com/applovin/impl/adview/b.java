/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.res.Resources
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.PointF;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.d;
import com.applovin.impl.adview.e;
import com.applovin.impl.adview.g;
import com.applovin.impl.adview.l;
import com.applovin.impl.adview.m;
import com.applovin.impl.adview.p;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.utils.x;
import com.applovin.impl.sdk.utils.z;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class b
implements AppLovinCommunicatorSubscriber {
    private volatile AppLovinAdDisplayListener A;
    private volatile AppLovinAdViewEventListener B;
    private volatile AppLovinAdClickListener C;
    private volatile g D = null;
    private Context a;
    private ViewGroup b;
    private o c;
    private AppLovinAdServiceImpl d;
    private y e;
    private AppLovinCommunicator f;
    private final Map<String, Object> g = Collections.synchronizedMap((Map)new HashMap());
    private AppLovinAdSize h;
    private String i;
    private com.applovin.impl.sdk.d.d j;
    private e k;
    private c l;
    private d m;
    private v n;
    private Runnable o;
    private Runnable p;
    private volatile com.applovin.impl.sdk.ad.e q = null;
    private volatile AppLovinAd r = null;
    private m s = null;
    private m t = null;
    private final AtomicReference<AppLovinAd> u = new AtomicReference();
    private final AtomicBoolean v = new AtomicBoolean();
    private volatile boolean w = false;
    private volatile boolean x = false;
    private volatile boolean y = false;
    private volatile AppLovinAdLoadListener z;

    private void a(AppLovinAdView appLovinAdView, o o2, AppLovinAdSize appLovinAdSize, String string2, Context context) {
        if (appLovinAdView != null) {
            if (o2 != null) {
                if (appLovinAdSize != null) {
                    this.c = o2;
                    this.d = o2.v();
                    this.e = o2.F();
                    this.f = AppLovinCommunicator.getInstance(context);
                    this.h = appLovinAdSize;
                    this.i = string2;
                    if (!(context instanceof AppLovinFullscreenActivity)) {
                        context = context.getApplicationContext();
                    }
                    this.a = context;
                    this.b = appLovinAdView;
                    this.k = new e(this, o2);
                    this.p = new a();
                    this.o = new b();
                    this.l = new c(this, o2);
                    this.a(appLovinAdSize);
                    return;
                }
                throw new IllegalArgumentException("No ad size specified");
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No parent view specified");
    }

    private void a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread((Runnable)runnable);
    }

    private static void b(View view, AppLovinAdSize appLovinAdSize) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        boolean bl = appLovinAdSize.getLabel().equals((Object)AppLovinAdSize.INTERSTITIAL.getLabel());
        int n2 = -1;
        int n3 = bl ? -1 : (appLovinAdSize.getWidth() == n2 ? displayMetrics.widthPixels : (int)TypedValue.applyDimension((int)1, (float)appLovinAdSize.getWidth(), (DisplayMetrics)displayMetrics));
        if (!appLovinAdSize.getLabel().equals((Object)AppLovinAdSize.INTERSTITIAL.getLabel())) {
            n2 = appLovinAdSize.getHeight() == n2 ? displayMetrics.heightPixels : (int)TypedValue.applyDimension((int)1, (float)appLovinAdSize.getHeight(), (DisplayMetrics)displayMetrics);
        }
        if ((layoutParams = view.getLayoutParams()) == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = n3;
        layoutParams.height = n2;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams)layoutParams).addRule(13);
        }
        view.setLayoutParams(layoutParams);
    }

    private void t() {
        if (this.e != null && y.a() && y.a()) {
            this.e.b("AppLovinAdView", "Destroying...");
        }
        z.a(this.m);
        this.m = null;
        this.z = null;
        this.A = null;
        this.C = null;
        this.B = null;
        this.x = true;
    }

    private void u() {
        this.a(new Runnable(){

            public void run() {
                if (b.this.s != null) {
                    b.this.e;
                    if (y.a()) {
                        y y2 = b.this.e;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Detaching expanded ad: ");
                        stringBuilder.append((Object)b.this.s.a());
                        y2.b("AppLovinAdView", stringBuilder.toString());
                    }
                    b b2 = b.this;
                    b2.t = b2.s;
                    b.this.s = null;
                    b b3 = b.this;
                    b3.a(b3.h);
                }
            }
        });
    }

    private void v() {
        this.a(new Runnable(){

            public void run() {
                if (b.this.t != null || b.this.s != null) {
                    com.applovin.impl.sdk.ad.a a2;
                    if (b.this.t != null) {
                        a2 = b.this.t.a();
                        b.this.t.dismiss();
                        b.this.t = null;
                    } else {
                        a2 = b.this.s.a();
                        b.this.s.dismiss();
                        b.this.s = null;
                    }
                    com.applovin.impl.sdk.utils.o.b(b.this.B, (AppLovinAd)a2, (AppLovinAdView)b.this.b);
                }
            }
        });
    }

    private void w() {
        com.applovin.impl.sdk.d.d d2 = this.j;
        if (d2 != null) {
            d2.c();
            this.j = null;
        }
    }

    private void x() {
        com.applovin.impl.sdk.ad.e e2 = this.q;
        com.applovin.impl.sdk.utils.p p2 = new com.applovin.impl.sdk.utils.p();
        p2.a().a(e2).a(this.r());
        if (!w.a(e2.getSize())) {
            p2.a().a("Fullscreen Ad Properties").b(e2);
        }
        p2.a(this.c);
        p2.a();
        if (y.a()) {
            this.e.b("AppLovinAdView", p2.toString());
        }
    }

    public void a() {
        if (this.c != null && this.l != null && this.a != null && this.w) {
            this.d.loadNextAd(this.i, this.h, this.l);
            return;
        }
        y.g("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
    }

    void a(final int n2) {
        if (!this.x) {
            this.a(this.p);
        }
        this.a(new Runnable(){

            public void run() {
                block3 : {
                    try {
                        if (b.this.z != null) {
                            b.this.z.failedToReceiveAd(n2);
                            return;
                        }
                    }
                    catch (Throwable throwable) {
                        y.c("AppLovinAdView", "Exception while running app load callback", throwable);
                        if (b.this.c == null) break block3;
                        b.this.c.ag().a("AppLovinAdView", "notifyAdLoadFailed", throwable);
                    }
                }
            }
        });
    }

    public void a(final PointF pointF) {
        this.a(new Runnable(){

            public void run() {
                if (b.this.s != null) {
                    return;
                }
                if (!(b.this.q instanceof com.applovin.impl.sdk.ad.a)) {
                    return;
                }
                if (b.this.m == null) {
                    return;
                }
                com.applovin.impl.sdk.ad.a a2 = (com.applovin.impl.sdk.ad.a)b.this.q;
                Activity activity = b.this.a instanceof Activity ? (Activity)b.this.a : w.a((View)b.this.m, b.this.c);
                if (activity != null && !activity.isFinishing()) {
                    if (b.this.b != null) {
                        b.this.b.removeView((View)b.this.m);
                    }
                    b.this.s = new m(a2, b.this.m, activity, b.this.c);
                    b.this.s.setOnDismissListener(new DialogInterface.OnDismissListener(){

                        public void onDismiss(DialogInterface dialogInterface) {
                            b.this.k();
                        }
                    });
                    b.this.s.show();
                    com.applovin.impl.sdk.utils.o.a(b.this.B, (AppLovinAd)b.this.q, (AppLovinAdView)b.this.b);
                    if (b.this.j != null) {
                        b.this.j.d();
                    }
                    if (b.this.q.isOpenMeasurementEnabled()) {
                        b.this.q.o().a((View)b.this.s.b());
                        return;
                    }
                } else {
                    y.j("AppLovinAdView", "Unable to expand ad. No Activity found.");
                    Uri uri = a2.j();
                    if (uri != null) {
                        AppLovinAdServiceImpl appLovinAdServiceImpl = b.this.d;
                        AppLovinAdView appLovinAdView = b.this.r();
                        b b2 = b.this;
                        appLovinAdServiceImpl.trackAndLaunchClick(a2, appLovinAdView, b2, uri, pointF, b2.y, false);
                        if (b.this.j != null) {
                            b.this.j.b();
                        }
                    }
                    b.this.m.a("javascript:al_onFailedExpand();");
                }
            }

        });
    }

    public void a(final WebView webView) {
        block6 : {
            if (this.q == null) {
                return;
            }
            this.a(new Runnable(){

                public void run() {
                    webView.setVisibility(0);
                }
            });
            try {
                if (this.q != this.r) {
                    this.r = this.q;
                    if (this.A != null) {
                        this.c.ac().a(this.q);
                        com.applovin.impl.sdk.utils.o.a(this.A, (AppLovinAd)this.q);
                        this.m.a("javascript:al_onAdViewRendered();");
                    }
                    if (w.a(this.h) && this.q.isOpenMeasurementEnabled()) {
                        this.c.G().a(new ac(this.c, "StartOMSDK", new Runnable(){

                            public void run() {
                                b.this.q.o().b(webView);
                                if (b.this.n != null && b.this.n.b()) {
                                    b.this.q.o().a((View)webView, (List<com.applovin.impl.sdk.a.d>)Collections.singletonList((Object)new com.applovin.impl.sdk.a.d(b.this.n, FriendlyObstructionPurpose.NOT_VISIBLE, b.this.n.getIdentifier())));
                                } else {
                                    b.this.q.o().a((View)webView);
                                }
                                b.this.q.o().c();
                                b.this.q.o().d();
                            }
                        }), r.b.a, 500L);
                        return;
                    }
                }
            }
            catch (Throwable throwable) {
                y.c("AppLovinAdView", "Exception while notifying ad display listener", throwable);
                o o2 = this.c;
                if (o2 == null) break block6;
                o2.ag().a("AppLovinAdView", "onAdHtmlLoaded", throwable);
            }
        }
    }

    public void a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String string2, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView != null) {
            if (context == null) {
                y.j("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
                return;
            }
            if (appLovinAdSize == null && (appLovinAdSize = com.applovin.impl.sdk.utils.c.a(attributeSet)) == null) {
                appLovinAdSize = AppLovinAdSize.BANNER;
            }
            AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
            if (appLovinSdk == null) {
                appLovinSdk = AppLovinSdk.getInstance((Context)context);
            }
            if (appLovinSdk != null) {
                this.a(appLovinAdView, appLovinSdk.a(), appLovinAdSize2, string2, context);
                if (com.applovin.impl.sdk.utils.c.b(attributeSet)) {
                    this.a();
                }
            }
            return;
        }
        throw new IllegalArgumentException("No parent view specified");
    }

    public void a(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.B = appLovinAdViewEventListener;
    }

    public void a(g g2) {
        this.D = g2;
    }

    void a(com.applovin.impl.sdk.ad.e e2, AppLovinAdView appLovinAdView, Uri uri, PointF pointF, boolean bl) {
        if (appLovinAdView != null) {
            this.d.trackAndLaunchClick(e2, appLovinAdView, this, uri, pointF, this.y, bl);
        } else if (y.a()) {
            this.e.e("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        }
        com.applovin.impl.sdk.utils.o.a(this.C, (AppLovinAd)e2);
    }

    public void a(com.applovin.impl.sdk.d.d d2) {
        d d3 = this.m;
        if (d3 != null) {
            d3.setStatsManagerHelper(d2);
        }
    }

    public void a(AppLovinAd appLovinAd) {
        this.a(appLovinAd, null);
    }

    public void a(AppLovinAd appLovinAd, String string2) {
        if (appLovinAd != null) {
            w.b(appLovinAd, this.c);
            if (this.w) {
                com.applovin.impl.sdk.ad.e e2 = (com.applovin.impl.sdk.ad.e)w.a(appLovinAd, this.c);
                if (e2 == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to retrieve the loaded ad: ");
                    stringBuilder.append((Object)appLovinAd);
                    y.j("AppLovinAdView", stringBuilder.toString());
                    com.applovin.impl.sdk.utils.o.a(this.A, "Unable to retrieve the loaded ad");
                    return;
                }
                if (e2 == this.q) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Attempting to show ad again: ");
                    stringBuilder.append((Object)e2);
                    y.j("AppLovinAdView", stringBuilder.toString());
                    if (this.c.a(com.applovin.impl.sdk.c.b.cr).booleanValue()) {
                        if (this.A instanceof h) {
                            com.applovin.impl.sdk.utils.o.a(this.A, "Attempting to show ad again");
                            return;
                        }
                        throw new IllegalStateException("Attempting to show ad again");
                    }
                    return;
                }
                if (y.a()) {
                    y y2 = this.e;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rendering ad #");
                    stringBuilder.append(e2.getAdIdNumber());
                    stringBuilder.append(" (");
                    stringBuilder.append((Object)e2.getSize());
                    stringBuilder.append(")");
                    y2.b("AppLovinAdView", stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.b(this.A, this.q);
                if (e2.getSize() != AppLovinAdSize.INTERSTITIAL) {
                    this.w();
                }
                if (this.q != null && this.q.isOpenMeasurementEnabled()) {
                    this.q.o().e();
                }
                this.u.set(null);
                this.r = null;
                this.q = e2;
                if (!this.x && w.a(this.h)) {
                    this.c.v().trackImpression(e2);
                }
                if (this.s != null) {
                    this.u();
                }
                this.a(this.o);
                return;
            }
            y.g("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
            return;
        }
        throw new IllegalArgumentException("No ad specified");
    }

    public void a(AppLovinAdClickListener appLovinAdClickListener) {
        this.C = appLovinAdClickListener;
    }

    public void a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.A = appLovinAdDisplayListener;
    }

    public void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.z = appLovinAdLoadListener;
    }

    protected void a(AppLovinAdSize appLovinAdSize) {
        d d2;
        try {
            this.m = d2 = new d(this.k, this.c, this.a);
        }
        catch (Throwable throwable) {
            y.c("AppLovinAdView", "Failed to initialize AdWebView", throwable);
            this.c.ag().a("AppLovinAdView", "initAdWebView", throwable);
            this.v.set(true);
            return;
        }
        d2.setBackgroundColor(0);
        this.m.setWillNotCacheDrawing(false);
        this.b.setBackgroundColor(0);
        this.b.addView((View)this.m);
        b.b((View)this.m, appLovinAdSize);
        if (!this.w) {
            this.a(this.p);
        }
        this.a(new Runnable(){

            public void run() {
                AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)b.this.m, (String)"/", (String)"<html></html>", (String)"text/html", null, (String)"");
            }
        });
        this.w = true;
    }

    public void a(String string2, Object object) {
        this.g.put((Object)string2, object);
    }

    public AppLovinAdSize b() {
        return this.h;
    }

    void b(final AppLovinAd appLovinAd) {
        if (appLovinAd != null) {
            if (!this.x) {
                this.a(appLovinAd);
            } else {
                this.u.set((Object)appLovinAd);
                if (y.a()) {
                    this.e.b("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            }
            this.a(new Runnable(){

                public void run() {
                    block4 : {
                        if (b.this.v.compareAndSet(true, false)) {
                            b b2 = b.this;
                            b2.a(b2.h);
                        }
                        try {
                            if (b.this.z != null) {
                                b.this.z.adReceived(appLovinAd);
                                return;
                            }
                        }
                        catch (Throwable throwable) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Exception while running ad load callback: ");
                            stringBuilder.append(throwable.getMessage());
                            y.j("AppLovinAdView", stringBuilder.toString());
                            if (b.this.c == null) break block4;
                            b.this.c.ag().a("AppLovinAdView", "notifyAdLoaded", throwable);
                        }
                    }
                }
            });
            return;
        }
        if (y.a()) {
            this.e.e("AppLovinAdView", "No provided when to the view controller");
        }
        this.a(-1);
    }

    public String c() {
        return this.i;
    }

    public void d() {
        if (this.w) {
            if (this.x) {
                return;
            }
            this.x = true;
        }
    }

    public void e() {
        if (!this.w) {
            return;
        }
        AppLovinAd appLovinAd = (AppLovinAd)this.u.getAndSet(null);
        if (appLovinAd != null) {
            this.a(appLovinAd);
        }
        this.x = false;
    }

    public void f() {
        if (this.m != null && this.s != null) {
            this.k();
        }
        this.t();
    }

    public AppLovinAdViewEventListener g() {
        return this.B;
    }

    @Override
    public String getCommunicatorId() {
        return "b";
    }

    public g h() {
        return this.D;
    }

    public void i() {
        if (com.applovin.impl.sdk.utils.c.a((View)this.m)) {
            this.c.J().a(f.o);
        }
    }

    public void j() {
        if (!this.w) {
            return;
        }
        com.applovin.impl.sdk.utils.o.b(this.A, this.q);
        if (this.q != null && this.q.isOpenMeasurementEnabled() && w.a(this.q.getSize())) {
            this.q.o().e();
        }
        if (this.m != null && this.s != null) {
            if (y.a()) {
                this.e.b("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
            }
            this.u();
            return;
        }
        if (y.a()) {
            this.e.b("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
        }
    }

    public void k() {
        this.a(new Runnable(){

            public void run() {
                b.this.v();
                if (b.this.b != null && b.this.m != null && b.this.m.getParent() == null) {
                    b.this.b.addView((View)b.this.m);
                    b.b((View)b.this.m, b.this.q.getSize());
                    if (b.this.q.isOpenMeasurementEnabled()) {
                        b.this.q.o().a((View)b.this.m);
                    }
                }
            }
        });
    }

    public void l() {
        if (this.s == null && this.t == null) {
            if (y.a()) {
                y y2 = this.e;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad: ");
                stringBuilder.append((Object)this.q);
                stringBuilder.append(" closed.");
                y2.b("AppLovinAdView", stringBuilder.toString());
            }
            this.a(this.p);
            com.applovin.impl.sdk.utils.o.b(this.A, this.q);
            this.q = null;
            return;
        }
        this.k();
    }

    public void m() {
        this.y = true;
    }

    public void n() {
        this.y = false;
    }

    public void o() {
        boolean bl;
        if (this.a instanceof l && this.q != null && (bl = this.q.J() == e.a.b)) {
            ((l)this.a).dismiss();
        }
    }

    @Override
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            this.a(new Runnable(){

                public void run() {
                    AppLovinNetworkBridge.webviewLoadUrl((WebView)b.this.s(), (String)"chrome://crash");
                }
            });
        }
    }

    public com.applovin.impl.sdk.ad.e p() {
        return this.q;
    }

    public o q() {
        return this.c;
    }

    public AppLovinAdView r() {
        return (AppLovinAdView)this.b;
    }

    public d s() {
        return this.m;
    }

    private class a
    implements Runnable {
        private a() {
        }

        public void run() {
            if (b.this.m != null) {
                b.this.m.setVisibility(8);
            }
        }
    }

    private class b
    implements Runnable {
        private b() {
        }

        public void run() {
            if (b.this.q != null) {
                if (b.this.m != null) {
                    p p2;
                    b.this.x();
                    b.this.e;
                    if (y.a()) {
                        y y2 = b.this.e;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rendering advertisement ad for #");
                        stringBuilder.append(b.this.q.getAdIdNumber());
                        stringBuilder.append("...");
                        y2.b("AppLovinAdView", stringBuilder.toString());
                    }
                    b.b((View)b.this.m, b.this.q.getSize());
                    if (b.this.n != null) {
                        x.a(b.this.n);
                        b.this.n = null;
                    }
                    if (b.this.c.a(com.applovin.impl.sdk.c.b.ay).booleanValue() && (p2 = new p((Map<String, Object>)b.this.g, b.this.c)).c()) {
                        b.this.n = new v(p2, b.this.a);
                        b.this.n.a(new v.a(){

                            @Override
                            public void a() {
                                b.this.m.addView((View)b.this.n, new ViewGroup.LayoutParams(-1, -1));
                            }

                            @Override
                            public void b() {
                                b.this.e;
                                if (y.a()) {
                                    b.this.e.e("AppLovinAdView", "Watermark failed to render.");
                                }
                            }
                        });
                    }
                    b.this.m.a(b.this.q);
                    if (b.this.q.getSize() != AppLovinAdSize.INTERSTITIAL && !b.this.x) {
                        b b2 = b.this;
                        b2.j = new com.applovin.impl.sdk.d.d(b2.q, b.this.c);
                        b.this.j.a();
                        b.this.m.setStatsManagerHelper(b.this.j);
                        b.this.q.setHasShown(true);
                    }
                    if (b.this.m.getStatsManagerHelper() != null) {
                        long l2 = b.this.q.A() ? 0L : 1L;
                        b.this.m.getStatsManagerHelper().a(l2);
                        return;
                    }
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to render advertisement for ad #");
                    stringBuilder.append(b.this.q.getAdIdNumber());
                    stringBuilder.append(". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                    y.j("AppLovinAdView", stringBuilder.toString());
                    com.applovin.impl.sdk.utils.o.a(b.this.B, (AppLovinAd)b.this.q, null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
                }
            }
        }

    }

    static class c
    implements AppLovinAdLoadListener {
        private final b a;

        c(b b2, o o2) {
            if (b2 != null) {
                if (o2 != null) {
                    this.a = b2;
                    return;
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No view specified");
        }

        private b a() {
            return this.a;
        }

        @Override
        public void adReceived(AppLovinAd appLovinAd) {
            b b2 = this.a();
            if (b2 != null) {
                b2.b(appLovinAd);
                return;
            }
            y.j("AppLovinAdView", "Ad view has been garbage collected by the time an ad was received");
        }

        @Override
        public void failedToReceiveAd(int n2) {
            b b2 = this.a();
            if (b2 != null) {
                b2.a(n2);
            }
        }
    }

}

