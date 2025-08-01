/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.res.Configuration
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.view.KeyEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.b.b
 *  com.applovin.impl.sdk.b.b$a
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.adview.activity.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.activity.b.c;
import com.applovin.impl.adview.activity.b.e;
import com.applovin.impl.adview.activity.b.f;
import com.applovin.impl.adview.activity.b.g;
import com.applovin.impl.adview.d;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.o;
import com.applovin.impl.adview.p;
import com.applovin.impl.adview.q;
import com.applovin.impl.adview.v;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.b.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.y;
import com.applovin.impl.sdk.j;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.t;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.utils.x;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class a
implements AppLovinBroadcastManager.Receiver,
b.a {
    private final j.a A;
    private final AtomicBoolean B = new AtomicBoolean();
    private final AtomicBoolean C = new AtomicBoolean();
    private long D;
    private boolean E;
    private int F = 0;
    private final ArrayList<Long> G = new ArrayList();
    private final k H;
    private boolean I = false;
    protected final com.applovin.impl.sdk.ad.e a;
    protected final com.applovin.impl.sdk.o b;
    protected final com.applovin.impl.sdk.y c;
    protected final com.applovin.impl.sdk.d.d d;
    protected Activity e;
    protected AppLovinAdView f;
    protected v g;
    protected final n h;
    protected final n i;
    protected final long j = SystemClock.elapsedRealtime();
    protected long k = -1L;
    protected long l;
    protected boolean m;
    protected int n;
    protected boolean o;
    protected int p = 0;
    protected int q = 0;
    protected int r = com.applovin.impl.sdk.j.a;
    protected boolean s;
    protected AppLovinAdClickListener t;
    protected AppLovinAdDisplayListener u;
    protected AppLovinAdVideoPlaybackListener v;
    protected final com.applovin.impl.sdk.b.b w;
    protected t x;
    private final Handler y = new Handler(Looper.getMainLooper());
    private final com.applovin.impl.sdk.utils.a z;

    a(com.applovin.impl.sdk.ad.e e2, Activity activity, Map<String, Object> map, com.applovin.impl.sdk.o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        n n2;
        p p2;
        com.applovin.impl.sdk.b.b b2;
        com.applovin.impl.sdk.d.d d2;
        this.a = e2;
        this.b = o2;
        this.c = o2.F();
        this.e = activity;
        this.t = appLovinAdClickListener;
        this.u = appLovinAdDisplayListener;
        this.v = appLovinAdVideoPlaybackListener;
        this.w = b2 = new com.applovin.impl.sdk.b.b(activity, o2);
        b2.a((b.a)this);
        this.d = d2 = new com.applovin.impl.sdk.d.d(e2, o2);
        this.H = new k(o2);
        b b3 = new b();
        if (o2.a(com.applovin.impl.sdk.c.b.dd).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        o o3 = new o(o2.aA(), AppLovinAdSize.INTERSTITIAL, (Context)activity);
        this.f = o3;
        o3.setAdClickListener(b3);
        this.f.setAdDisplayListener(new AppLovinAdDisplayListener(){

            @Override
            public void adDisplayed(AppLovinAd appLovinAd) {
                if (com.applovin.impl.sdk.y.a()) {
                    a.this.c.b("AppLovinFullscreenActivity", "Web content rendered");
                }
            }

            @Override
            public void adHidden(AppLovinAd appLovinAd) {
                if (com.applovin.impl.sdk.y.a()) {
                    a.this.c.b("AppLovinFullscreenActivity", "Closing from WebView");
                }
                a.this.h();
            }
        });
        this.f.getController().a(d2);
        if (o2.a(com.applovin.impl.sdk.c.b.ay).booleanValue() && (p2 = new p(map, o2)).c()) {
            this.g = new v(p2, (Context)activity);
        }
        o2.v().trackImpression(e2);
        List<Integer> list = e2.u();
        if (e2.t() < 0L && list == null) {
            this.h = null;
        } else {
            n n3;
            this.h = n3 = new n(e2.v(), activity);
            n3.setVisibility(8);
            n3.setOnClickListener((View.OnClickListener)b3);
        }
        this.i = n2 = new n(j.a.b, activity);
        n2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                a.this.h();
            }
        });
        this.A = e2.aq() ? new j.a(){

            @Override
            public void a(int n2) {
                if (a.this.r != com.applovin.impl.sdk.j.a) {
                    a.this.s = true;
                }
                d d2 = a.this.f.getController().s();
                if (com.applovin.impl.sdk.j.a(n2) && !com.applovin.impl.sdk.j.a(a.this.r)) {
                    d2.a("javascript:al_muteSwitchOn();");
                } else if (n2 == 2) {
                    d2.a("javascript:al_muteSwitchOff();");
                }
                a.this.r = n2;
            }
        } : null;
        if (o2.a(com.applovin.impl.sdk.c.b.gd).booleanValue()) {
            this.z = new com.applovin.impl.sdk.utils.a(){

                @Override
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (!a.this.C.get()) {
                        String string2 = w.b(activity.getApplicationContext());
                        if (activity.getClass().getName().equals((Object)string2)) {
                            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                                public void run() {
                                    com.applovin.impl.sdk.y.j("AppLovinFullscreenActivity", "Dismissing on-screen ad due to app relaunched via launcher.");
                                    try {
                                        a.this.h();
                                        return;
                                    }
                                    catch (Throwable throwable) {
                                        com.applovin.impl.sdk.y.c("AppLovinFullscreenActivity", "Failed to dismiss ad.", throwable);
                                        try {
                                            a.this.o();
                                        }
                                        catch (Throwable throwable2) {}
                                        return;
                                    }
                                }
                            });
                        }
                    }
                }

            };
            return;
        }
        this.z = null;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(com.applovin.impl.sdk.ad.e e2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map<String, Object> map, com.applovin.impl.sdk.o o2, Activity activity, a a2) {
        a a3;
        boolean bl = e2.aO();
        if (e2 instanceof com.applovin.impl.c.a) {
            if (bl) {
                try {
                    a3 = new c(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (com.applovin.impl.sdk.y.a()) {
                        o2.F().a("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", throwable);
                    }
                    try {
                        a3 = new com.applovin.impl.adview.activity.b.d(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    }
                    catch (Throwable throwable2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to create FullscreenVastVideoAdPresenter with sdk: ");
                        stringBuilder.append((Object)o2);
                        stringBuilder.append(" and throwable: ");
                        stringBuilder.append(throwable2.getMessage());
                        a2.a(stringBuilder.toString(), throwable2);
                        return;
                    }
                }
            } else {
                try {
                    a3 = new com.applovin.impl.adview.activity.b.d(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to create FullscreenVastVideoAdPresenter with sdk: ");
                    stringBuilder.append((Object)o2);
                    stringBuilder.append(" and throwable: ");
                    stringBuilder.append(throwable.getMessage());
                    a2.a(stringBuilder.toString(), throwable);
                    return;
                }
            }
        } else if (e2.hasVideoUrl()) {
            if (e2.aR()) {
                try {
                    a3 = new g(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to create FullscreenWebVideoAdPresenter with sdk: ");
                    stringBuilder.append((Object)o2);
                    stringBuilder.append(" and throwable: ");
                    stringBuilder.append(throwable.getMessage());
                    a2.a(stringBuilder.toString(), throwable);
                    return;
                }
            } else if (bl) {
                try {
                    a3 = new e(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (com.applovin.impl.sdk.y.a()) {
                        o2.F().a("AppLovinFullscreenActivity", "Failed to create ExoPlayer presenter to show the ad. Falling back to using native media player presenter.", throwable);
                    }
                    try {
                        a3 = new f(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    }
                    catch (Throwable throwable3) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to create FullscreenVideoAdExoPlayerPresenter with sdk: ");
                        stringBuilder.append((Object)o2);
                        stringBuilder.append(" and throwable: ");
                        stringBuilder.append(throwable3.getMessage());
                        a2.a(stringBuilder.toString(), throwable3);
                        return;
                    }
                }
            } else {
                try {
                    a3 = new f(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to create FullscreenVideoAdPresenter with sdk: ");
                    stringBuilder.append((Object)o2);
                    stringBuilder.append(" and throwable: ");
                    stringBuilder.append(throwable.getMessage());
                    a2.a(stringBuilder.toString(), throwable);
                    return;
                }
            }
        } else {
            a3 = new com.applovin.impl.adview.activity.b.b(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        }
        a.super.c();
        a2.a(a3);
        return;
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to create FullscreenGraphicAdPresenter with sdk: ");
            stringBuilder.append((Object)o2);
            stringBuilder.append(" and throwable: ");
            stringBuilder.append(throwable.getMessage());
            a2.a(stringBuilder.toString(), throwable);
            return;
        }
    }

    static /* synthetic */ int b(a a2) {
        int n2 = a2.F;
        a2.F = n2 + 1;
        return n2;
    }

    private void c() {
        if (this.A != null) {
            this.b.Z().a(this.A);
        }
        if (this.z != null) {
            this.b.E().a(this.z);
        }
    }

    public void a(int n2, KeyEvent keyEvent) {
        if (this.c != null && com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onKeyDown(int, KeyEvent) -  ");
            stringBuilder.append(n2);
            stringBuilder.append(", ");
            stringBuilder.append((Object)keyEvent);
            y2.c("AppLovinFullscreenActivity", stringBuilder.toString());
        }
    }

    protected void a(int n2, boolean bl, boolean bl2, long l2) {
        if (this.B.compareAndSet(false, true)) {
            if (this.a.hasVideoUrl() || this.u()) {
                com.applovin.impl.sdk.utils.o.a(this.v, (AppLovinAd)this.a, n2, bl2);
            }
            if (this.a.hasVideoUrl()) {
                this.d.c(n2);
            }
            long l3 = SystemClock.elapsedRealtime() - this.j;
            this.b.v().trackVideoEnd(this.a, TimeUnit.MILLISECONDS.toSeconds(l3), n2, bl);
            long l4 = this.k;
            long l5 = -1L;
            if (l4 != l5) {
                l5 = SystemClock.elapsedRealtime() - this.k;
            }
            AppLovinAdServiceImpl appLovinAdServiceImpl = this.b.v();
            com.applovin.impl.sdk.ad.e e2 = this.a;
            ArrayList<Long> arrayList = this.G;
            boolean bl3 = this.s;
            int n3 = this.r;
            appLovinAdServiceImpl.trackFullScreenAdClosed(e2, l5, (List<Long>)arrayList, l2, bl3, n3);
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Video ad ended at percent: ");
                stringBuilder.append(n2);
                stringBuilder.append("%, elapsedTime: ");
                stringBuilder.append(l3);
                stringBuilder.append("ms, skipTimeMillis: ");
                stringBuilder.append(l2);
                stringBuilder.append("ms, closeTimeMillis: ");
                stringBuilder.append(l5);
                stringBuilder.append("ms");
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }
    }

    public abstract void a(long var1);

    public void a(Configuration configuration) {
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onConfigurationChanged(Configuration) -  ");
            stringBuilder.append((Object)configuration);
            y2.c("AppLovinFullscreenActivity", stringBuilder.toString());
        }
    }

    public abstract void a(ViewGroup var1);

    protected void a(final n n2, long l2, final Runnable runnable) {
        if (l2 >= this.b.a(com.applovin.impl.sdk.c.b.cK)) {
            return;
        }
        Runnable runnable2 = new Runnable(){

            public void run() {
                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                    public void run() {
                        x.a((View)n2, 400L, new Runnable(){

                            public void run() {
                                n2.bringToFront();
                                runnable.run();
                            }
                        });
                    }

                });
            }

        };
        this.b.G().a(new ac(this.b, "fadeInCloseButton", runnable2), r.b.a, TimeUnit.SECONDS.toMillis(l2), true);
    }

    protected void a(Runnable runnable, long l2) {
        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l2, (Handler)this.y);
    }

    protected void a(String string2) {
        if (this.a.ab()) {
            this.a(string2, 0L);
        }
    }

    protected void a(final String string2, long l2) {
        if (l2 >= 0L) {
            this.a(new Runnable(){

                public void run() {
                    d d2;
                    if (StringUtils.isValidString(string2) && a.this.f != null && (d2 = a.this.f.getController().s()) != null) {
                        d2.a(string2);
                    }
                }
            }, l2);
        }
    }

    protected void a(boolean bl) {
        List<Uri> list = w.a(bl, this.a, this.b, (Context)this.e);
        if (!list.isEmpty()) {
            if (this.b.a(com.applovin.impl.sdk.c.b.gi).booleanValue()) {
                if (com.applovin.impl.sdk.y.a()) {
                    com.applovin.impl.sdk.y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Dismissing ad due to missing resources: ");
                    stringBuilder.append(list);
                    y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
                }
                q.a(this.a, this.u, "Missing ad resources", null, null);
                this.h();
                return;
            }
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y3 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Streaming ad due to missing ad resources: ");
                stringBuilder.append(list);
                y3.e("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.a.a();
        }
    }

    protected void a(boolean bl, long l2) {
        if (this.a.Z()) {
            String string2 = bl ? "javascript:al_mute();" : "javascript:al_unmute();";
            this.a(string2, l2);
        }
    }

    protected void b(long l2) {
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Scheduling report reward in ");
            stringBuilder.append(TimeUnit.MILLISECONDS.toSeconds(l2));
            stringBuilder.append(" seconds...");
            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        this.x = t.a(l2, this.b, new Runnable(){

            public void run() {
                if (!a.this.a.al().getAndSet(true)) {
                    y y2 = new y(a.this.a, a.this.b);
                    a.this.b.G().a(y2, r.b.j);
                }
            }
        });
    }

    protected void b(String string2) {
        this.a(string2, 0L);
    }

    protected void b(boolean bl) {
        this.a(bl, (long)this.b.a(com.applovin.impl.sdk.c.b.da));
        com.applovin.impl.sdk.utils.o.a(this.u, (AppLovinAd)this.a);
        this.b.V().a(this.a);
        if (this.a.hasVideoUrl() || this.u()) {
            com.applovin.impl.sdk.utils.o.a(this.v, (AppLovinAd)this.a);
        }
        new com.applovin.impl.adview.activity.b(this.e).a(this.a);
        this.d.a();
        this.a.setHasShown(true);
    }

    public void c(boolean bl) {
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onWindowFocusChanged(boolean) - ");
            stringBuilder.append(bl);
            y2.c("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:al_onWindowFocusChanged( ");
        stringBuilder.append(bl);
        stringBuilder.append(" );");
        this.a(stringBuilder.toString());
    }

    public abstract void d();

    public abstract void e();

    public void f() {
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "onResume()");
        }
        this.d.d(SystemClock.elapsedRealtime() - this.D);
        this.a("javascript:al_onAppResumed();");
        this.r();
        if (this.w.c()) {
            this.w.a();
        }
    }

    public void g() {
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "onPause()");
        }
        this.D = SystemClock.elapsedRealtime();
        this.a("javascript:al_onAppPaused();");
        if (this.w.c()) {
            this.w.a();
        }
        this.q();
    }

    public void h() {
        com.applovin.impl.sdk.ad.e e2;
        this.E = true;
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "dismiss()");
        }
        if ((e2 = this.a) != null) {
            e2.o().e();
        }
        this.y.removeCallbacksAndMessages(null);
        this.a("javascript:al_onPoststitialDismiss();", (long)this.a.Y());
        this.o();
        this.d.c();
        this.H.a();
        if (this.A != null) {
            this.b.Z().b(this.A);
        }
        if (this.z != null) {
            this.b.E().b(this.z);
        }
        if (this.p()) {
            this.e.finish();
            return;
        }
        this.b.F();
        if (com.applovin.impl.sdk.y.a()) {
            this.b.F().b("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        this.k();
    }

    public boolean i() {
        return this.E;
    }

    public void j() {
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public void k() {
        AppLovinAdView appLovinAdView = this.f;
        if (appLovinAdView != null) {
            ViewParent viewParent = appLovinAdView.getParent();
            this.f.destroy();
            this.f = null;
            if (viewParent instanceof ViewGroup && this.p()) {
                ((ViewGroup)viewParent).removeAllViews();
            }
        }
        this.n();
        this.o();
        this.t = null;
        this.u = null;
        this.v = null;
        this.e = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void l() {
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.I) {
            this.h();
        }
        if (this.a.aa()) {
            this.b("javascript:onBackPressed();");
        }
    }

    protected int m() {
        int n2 = this.a.H();
        if (n2 > 0) {
            return n2;
        }
        if (this.b.a(com.applovin.impl.sdk.c.b.cZ).booleanValue()) {
            n2 = 1 + this.n;
        }
        return n2;
    }

    protected abstract void n();

    protected void o() {
        if (this.C.compareAndSet(false, true)) {
            com.applovin.impl.sdk.utils.o.b(this.u, this.a);
            this.b.V().b(this.a);
        }
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals((Object)intent.getAction()) && !this.m) {
            this.x();
        }
    }

    protected boolean p() {
        return this.e instanceof AppLovinFullscreenActivity;
    }

    protected void q() {
        t t2 = this.x;
        if (t2 != null) {
            t2.b();
        }
    }

    protected void r() {
        t t2 = this.x;
        if (t2 != null) {
            t2.c();
        }
    }

    protected abstract boolean s();

    protected abstract boolean t();

    protected boolean u() {
        return AppLovinAdType.INCENTIVIZED == this.a.getType() || AppLovinAdType.AUTO_INCENTIVIZED == this.a.getType();
        {
        }
    }

    protected abstract void v();

    protected void w() {
        if (this.f != null) {
            if (!this.a.G()) {
                return;
            }
            d d2 = this.f.getController().s();
            if (d2 == null) {
                return;
            }
            this.H.a((View)d2, new k.a(){

                @Override
                public void a(View view) {
                    a.this.b.ag().a(s.a.b, CollectionUtils.map("clcode", a.this.a.getClCode()));
                    if (a.this.b.a(com.applovin.impl.sdk.c.b.gA).booleanValue()) {
                        a.this.h();
                        return;
                    }
                    a a2 = a.this;
                    a2.I = a2.b.a(com.applovin.impl.sdk.c.b.gB);
                    if (a.this.b.a(com.applovin.impl.sdk.c.b.gC).booleanValue() && a.this.h != null) {
                        a.this.h.setVisibility(0);
                    }
                }
            });
        }
    }

    public void x() {
        if (com.applovin.impl.sdk.y.a()) {
            this.c.c("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.m = true;
    }

    public static interface a {
        public void a(a var1);

        public void a(String var1, Throwable var2);
    }

    private class b
    implements View.OnClickListener,
    AppLovinAdClickListener {
        private b() {
        }

        @Override
        public void adClicked(AppLovinAd appLovinAd) {
            if (com.applovin.impl.sdk.y.a()) {
                a.this.c.b("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            com.applovin.impl.sdk.utils.o.a(a.this.t, appLovinAd);
            a.this.d.b();
            a a2 = a.this;
            a2.q = 1 + a2.q;
        }

        public void onClick(View view) {
            if (view == a.this.h && a.this.b.a(com.applovin.impl.sdk.c.b.cL).booleanValue()) {
                a.b(a.this);
                if (a.this.a.aa()) {
                    a a2 = a.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("javascript:al_onCloseButtonTapped(");
                    stringBuilder.append(a.this.F);
                    stringBuilder.append(",");
                    stringBuilder.append(a.this.p);
                    stringBuilder.append(",");
                    stringBuilder.append(a.this.q);
                    stringBuilder.append(");");
                    a2.b(stringBuilder.toString());
                }
                List<Integer> list = a.this.a.u();
                if (com.applovin.impl.sdk.y.a()) {
                    com.applovin.impl.sdk.y y2 = a.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Handling close button tap ");
                    stringBuilder.append(a.this.F);
                    stringBuilder.append(" with multi close delay: ");
                    stringBuilder.append(list);
                    y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
                }
                if (list != null && list.size() > a.this.F) {
                    a.this.G.add((Object)(SystemClock.elapsedRealtime() - a.this.k));
                    List<j.a> list2 = a.this.a.w();
                    if (list2 != null && list2.size() > a.this.F) {
                        a.this.h.a((j.a)list2.get(a.this.F));
                    }
                    if (com.applovin.impl.sdk.y.a()) {
                        com.applovin.impl.sdk.y y3 = a.this.c;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Scheduling next close button with delay: ");
                        stringBuilder.append(list.get(a.this.F));
                        y3.b("AppLovinFullscreenActivity", stringBuilder.toString());
                    }
                    a.this.h.setVisibility(8);
                    a a3 = a.this;
                    a3.a(a3.h, ((Integer)list.get(a.this.F)).intValue(), new Runnable(){

                        public void run() {
                            a.this.k = SystemClock.elapsedRealtime();
                        }
                    });
                    return;
                }
                a.this.h();
                return;
            }
            if (com.applovin.impl.sdk.y.a()) {
                com.applovin.impl.sdk.y y4 = a.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled click on widget: ");
                stringBuilder.append((Object)view);
                y4.e("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }

    }

}

