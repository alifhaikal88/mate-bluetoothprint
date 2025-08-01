/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.util.Log
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.g0
 *  com.adcolony.sdk.s0
 *  java.io.File
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Objects
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ScheduledExecutorService
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyCustomMessageListener;
import com.adcolony.sdk.AdColonyEventTracker;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyReward;
import com.adcolony.sdk.AdColonyRewardListener;
import com.adcolony.sdk.AdColonyZone;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.g0;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k0;
import com.adcolony.sdk.m0;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o;
import com.adcolony.sdk.o0;
import com.adcolony.sdk.s;
import com.adcolony.sdk.s0;
import com.adcolony.sdk.t0;
import com.adcolony.sdk.v;
import com.adcolony.sdk.v0;
import com.adcolony.sdk.x0;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.Partner;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;

class k {
    static String Z = "https://adc3-launch.adcolony.com/v4/launch";
    private static volatile String a0 = "";
    private boolean A;
    private boolean B;
    private boolean C;
    private com.adcolony.sdk.f D = new com.adcolony.sdk.f();
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private int M;
    private int N = 1;
    private Application.ActivityLifecycleCallbacks O;
    private Partner P = null;
    private f1 Q = new f1();
    private long R = 500L;
    private long S = 500L;
    private boolean T;
    private long U = 20000L;
    private long V = 300000L;
    private long W = 15000L;
    private int X;
    private boolean Y = false;
    private i0 a;
    private com.adcolony.sdk.t b;
    private t0 c;
    private com.adcolony.sdk.d d;
    private com.adcolony.sdk.r e;
    private com.adcolony.sdk.w f;
    private x0 g;
    private v0 h;
    private g0 i;
    private com.adcolony.sdk.q j;
    private m0 k;
    private com.adcolony.sdk.c l;
    private com.adcolony.sdk.z m;
    private AdColonyAdView n;
    private AdColonyInterstitial o;
    private AdColonyRewardListener p;
    private HashMap<String, AdColonyCustomMessageListener> q = new HashMap();
    private AdColonyAppOptions r;
    private h0 s;
    private f1 t;
    private HashMap<String, AdColonyZone> u = new HashMap();
    private HashMap<Integer, c1> v = new HashMap();
    private String w;
    private String x;
    private String y;
    private String z = "";

    k() {
    }

    private void K() {
        new Thread(new Runnable(){

            public void run() {
                f1 f12 = c0.b();
                c0.a(f12, "url", k.Z);
                c0.a(f12, "content_type", "application/json");
                c0.a(f12, "content", k.this.n().t().toString());
                c0.a(f12, "url", k.Z);
                if (k.this.Y) {
                    f1 f13 = c0.b();
                    c0.a(f13, "request", "la-req-01");
                    c0.a(f13, "response", "la-res-01");
                    c0.a(f12, "dictionaries_mapping", f13);
                }
                k.this.b.a(new com.adcolony.sdk.s(new h0("WebServices.post", 0, f12), new s.a(){

                    @Override
                    public void a(com.adcolony.sdk.s s2, h0 h02, Map<String, List<String>> map) {
                        k.this.a(s2);
                    }
                }));
            }

        }).start();
    }

    private boolean L() {
        this.a.a();
        return true;
    }

    private void M() {
        f1 f12 = c0.b();
        c0.a(f12, "type", "AdColony.on_configuration_completed");
        e1 e12 = new e1();
        Iterator iterator = this.C().keySet().iterator();
        while (iterator.hasNext()) {
            e12.b((String)iterator.next());
        }
        f1 f13 = c0.b();
        c0.a(f13, "zone_ids", e12);
        c0.a(f12, "message", f13);
        new h0("CustomMessage.controller_send", 0, f12).c();
    }

    private void N() {
        if (!this.a(this.x) && !com.adcolony.sdk.l.H) {
            new e0.a().a("Downloaded controller sha1 does not match, retrying.").a(e0.f);
            this.S();
            return;
        }
        if (!this.F && !this.I) {
            z0.b(new Runnable(){

                public void run() {
                    k.this.L();
                }
            });
        }
        if (this.F && this.I) {
            this.Q();
        }
    }

    private void O() {
        Context context = com.adcolony.sdk.a.a();
        if (context != null && this.O == null && Build.VERSION.SDK_INT > 14) {
            this.O = new Application.ActivityLifecycleCallbacks(){
                private final Set<Integer> a = new HashSet();

                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (!k.this.c.f()) {
                        k.this.c.c(true);
                    }
                    com.adcolony.sdk.a.a((Context)activity);
                }

                public void onActivityDestroyed(Activity activity) {
                }

                public void onActivityPaused(Activity activity) {
                    com.adcolony.sdk.a.d = false;
                    k.this.c.d(false);
                }

                public void onActivityResumed(Activity activity) {
                    ScheduledExecutorService scheduledExecutorService;
                    this.a.add((Object)activity.hashCode());
                    com.adcolony.sdk.a.d = true;
                    com.adcolony.sdk.a.a((Context)activity);
                    s0 s02 = k.this.q().a();
                    Context context = com.adcolony.sdk.a.a();
                    if (context != null && k.this.c.e() && context instanceof com.adcolony.sdk.b && !((com.adcolony.sdk.b)context).d) {
                        return;
                    }
                    com.adcolony.sdk.a.a((Context)activity);
                    if (k.this.s != null) {
                        if (!Objects.equals((Object)c0.h(k.this.s.a(), "m_origin"), (Object)"")) {
                            k.this.s.a(k.this.s.a()).c();
                        }
                        k.this.s = null;
                    }
                    k.this.B = false;
                    k.this.c.g(false);
                    if (k.this.E && !k.this.c.f()) {
                        k.this.c.c(true);
                    }
                    k.this.c.d(true);
                    k.this.e.c();
                    if (s02 == null || (scheduledExecutorService = s02.b) == null || scheduledExecutorService.isShutdown() || s02.b.isTerminated()) {
                        AdColony.a((Context)activity, com.adcolony.sdk.a.b().r);
                    }
                }

                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                public void onActivityStarted(Activity activity) {
                    k.this.c.e(true);
                }

                public void onActivityStopped(Activity activity) {
                    this.a.remove((Object)activity.hashCode());
                    if (this.a.isEmpty()) {
                        k.this.c.e(false);
                    }
                }
            };
            Application application = context instanceof Application ? (Application)context : ((Activity)context).getApplication();
            application.registerActivityLifecycleCallbacks(this.O);
        }
    }

    private void S() {
        if (com.adcolony.sdk.a.b().x().f()) {
            int n2;
            this.M = n2 = 1 + this.M;
            this.N = Math.min((int)(n2 * this.N), (int)120);
            z0.a(new Runnable(){

                public void run() {
                    if (com.adcolony.sdk.a.b().x().f()) {
                        k.this.K();
                    }
                }
            }, 1000L * (long)this.N);
            return;
        }
        new e0.a().a("Max launch server download attempts hit, or AdColony is no longer").a(" active.").a(e0.g);
    }

    static /* synthetic */ Partner a(k k2, Partner partner) {
        k2.P = partner;
        return partner;
    }

    private void a(h0 h02) {
        this.a(c0.d(h02.a(), "id"));
    }

    private void a(com.adcolony.sdk.s s2) {
        if (s2.n) {
            f1 f12 = c0.a(s2.m, "Parsing launch response");
            c0.a(f12, "sdkVersion", this.n().I());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.h.a());
            stringBuilder.append("026ae9c9824b3e483fa6c71fa88f57ae27816141");
            c0.j(f12, stringBuilder.toString());
            if (!this.c(f12)) {
                if (!this.F) {
                    new e0.a().a("Incomplete or disabled launch server response. ").a("Disabling AdColony until next launch.").a(e0.h);
                    this.b(true);
                }
                return;
            }
            if (this.a(f12)) {
                f1 f13 = c0.b();
                c0.a(f13, "url", this.w);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.h.a());
                stringBuilder2.append("7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
                c0.a(f13, "filepath", stringBuilder2.toString());
                this.b.a(new com.adcolony.sdk.s(new h0("WebServices.download", 0, f13), new s.a(){

                    @Override
                    public void a(com.adcolony.sdk.s s2, h0 h02, Map<String, List<String>> map) {
                        k.this.N();
                    }
                }));
            }
            this.t = f12;
            return;
        }
        this.S();
    }

    private boolean a(f1 f12) {
        if (!this.F) {
            return true;
        }
        f1 f13 = this.t;
        if (f13 != null && c0.h(c0.f(f13, "controller"), "sha1").equals((Object)c0.h(c0.f(f12, "controller"), "sha1"))) {
            return false;
        }
        new e0.a().a("Controller sha1 does not match, downloading new controller.").a(e0.g);
        return true;
    }

    static /* synthetic */ boolean a(k k2) {
        return k2.L;
    }

    static /* synthetic */ boolean a(k k2, boolean bl) {
        k2.L = bl;
        return bl;
    }

    private boolean a(String string2) {
        Context context = com.adcolony.sdk.a.a();
        if (context != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context.getFilesDir().getAbsolutePath());
            stringBuilder.append("/adc3/");
            stringBuilder.append("7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
            File file = new File(stringBuilder.toString());
            if (file.exists()) {
                return z0.a(string2, file);
            }
        }
        return false;
    }

    private boolean a(boolean bl) {
        return this.a(bl, false);
    }

    private boolean a(boolean bl, boolean bl2) {
        if (!com.adcolony.sdk.a.c()) {
            return false;
        }
        this.I = bl2;
        this.F = bl;
        if (bl && !bl2) {
            if (!this.L()) {
                return false;
            }
            this.I = true;
        }
        this.K();
        return true;
    }

    static /* synthetic */ Partner b(k k2) {
        return k2.P;
    }

    private void b() {
        int n2;
        this.X = n2 = -1 + this.X;
        if (n2 == 0) {
            this.P();
        }
    }

    private void b(f1 f12) {
        if (!com.adcolony.sdk.l.H) {
            f1 f13 = c0.f(f12, "logging");
            g0.h = c0.a(f13, "send_level", 1);
            g0.f = c0.b(f13, "log_private");
            g0.g = c0.a(f13, "print_level", 3);
            this.i.b(c0.a(f13, "modules"));
            this.i.c(c0.e(f13, "included_fields"));
        }
        f1 f14 = c0.f(f12, "metadata");
        this.n().a(f14);
        this.x().a(c0.d(f14, "session_timeout"));
        a0 = c0.h(f12, "pie");
        this.z = c0.h(c0.f(f12, "controller"), "version");
        this.R = c0.a(f14, "signals_timeout", this.R);
        this.S = c0.a(f14, "calculate_odt_timeout", this.S);
        this.T = c0.a(f14, "async_odt_query", this.T);
        this.U = c0.a(f14, "ad_request_timeout", this.U);
        this.V = c0.a(f14, "controller_heartbeat_interval", this.V);
        this.W = c0.a(f14, "controller_heartbeat_timeout", this.W);
        this.Y = c0.a(f14, "enable_compression", false);
        com.adcolony.sdk.v.a().a(f14.n("odt_config"), new com.adcolony.sdk.x<n0>(this){

            @Override
            public void a(n0 n02) {
                o0.c().a(n02);
            }
        });
    }

    private void b(h0 h02) {
        f1 f12 = this.r.b();
        c0.a(f12, "app_id", this.r.a());
        f1 f13 = c0.b();
        c0.a(f13, "options", f12);
        h02.a(f13).c();
    }

    /*
     * Exception decompiling
     */
    private boolean c(f1 var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(final h0 h02) {
        final Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        try {
            int n2 = h02.a().j("id");
            if (n2 > 0) {
                this.a(n2);
            }
            z0.b(new Runnable(){

                public void run() {
                    com.adcolony.sdk.j j2 = com.adcolony.sdk.j.a(context.getApplicationContext(), h02);
                    k.this.v.put((Object)j2.getModuleId(), (Object)j2);
                }
            });
            return true;
        }
        catch (RuntimeException runtimeException) {
            e0.a a2 = new e0.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(runtimeException.toString());
            stringBuilder.append(": during WebView initialization.");
            a2.a(stringBuilder.toString()).a(" Disabling AdColony.").a(e0.h);
            AdColony.disable();
            return false;
        }
    }

    private void f(h0 h02) {
        AdColonyZone adColonyZone;
        if (this.C) {
            return;
        }
        String string2 = c0.h(h02.a(), "zone_id");
        if (this.u.containsKey((Object)string2)) {
            adColonyZone = (AdColonyZone)this.u.get((Object)string2);
        } else {
            AdColonyZone adColonyZone2 = new AdColonyZone(string2);
            this.u.put((Object)string2, (Object)adColonyZone2);
            adColonyZone = adColonyZone2;
        }
        adColonyZone.a(h02);
    }

    x0 A() {
        if (this.g == null) {
            x0 x02;
            this.g = x02 = new x0();
            x02.a();
        }
        return this.g;
    }

    HashMap<Integer, c1> B() {
        return this.v;
    }

    HashMap<String, AdColonyZone> C() {
        return this.u;
    }

    boolean D() {
        return this.r != null;
    }

    boolean E() {
        return this.B;
    }

    boolean F() {
        return this.C;
    }

    boolean G() {
        return this.T;
    }

    boolean H() {
        return this.Y;
    }

    boolean I() {
        return this.D.a();
    }

    boolean J() {
        return this.A;
    }

    void P() {
        this.D.a(false);
        this.d.b();
        Object object = this.r.getOption("force_ad_id");
        if (object instanceof String && !((String)object).isEmpty()) {
            this.R();
        }
        AdColony.a(com.adcolony.sdk.a.a(), this.r);
        this.T();
        this.u.clear();
        this.a.a();
    }

    void Q() {
        this.X = 0;
        for (AdColonyInterstitial adColonyInterstitial : this.d.f().values()) {
            if (!adColonyInterstitial.m()) continue;
            this.X = 1 + this.X;
            adColonyInterstitial.a(new AdColonyInterstitial.f(){

                @Override
                public void a() {
                    k.this.b();
                }
            });
        }
        for (AdColonyAdView adColonyAdView : this.d.d().values()) {
            this.X = 1 + this.X;
            adColonyAdView.setOnDestroyListenerOrCall(new AdColonyAdView.c(){

                @Override
                public void a() {
                    k.this.b();
                }
            });
        }
        if (this.X == 0) {
            this.P();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void R() {
        ConcurrentHashMap<String, AdColonyInterstitial> concurrentHashMap;
        ConcurrentHashMap<String, AdColonyInterstitial> concurrentHashMap2 = concurrentHashMap = this.d.f();
        synchronized (concurrentHashMap2) {
            Iterator iterator = this.d.f().values().iterator();
            do {
                if (!iterator.hasNext()) {
                    this.d.f().clear();
                    return;
                }
                ((AdColonyInterstitial)iterator.next()).p();
            } while (true);
        }
    }

    void T() {
        this.a(1);
        for (k0 k02 : this.v.values()) {
            this.a.b(k02);
        }
        this.v.clear();
    }

    void a() {
        this.d.a();
        this.P();
    }

    void a(long l2) {
        this.D.a(l2);
    }

    void a(AdColonyAdView adColonyAdView) {
        this.n = adColonyAdView;
    }

    void a(AdColonyAppOptions adColonyAppOptions) {
        this.D.a(false);
        this.d.b();
        this.R();
        AdColony.a(com.adcolony.sdk.a.a(), adColonyAppOptions);
        this.T();
        this.u.clear();
        this.r = adColonyAppOptions;
        this.a.a();
        this.a(true, true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    void a(AdColonyAppOptions var1_1, boolean var2_2) {
        block4 : {
            this.C = var2_2;
            this.r = var1_1;
            this.a = new i0();
            new com.adcolony.sdk.m();
            this.j = var4_3 = new com.adcolony.sdk.q();
            var4_3.M();
            this.b = var5_4 = new com.adcolony.sdk.t();
            var5_4.a();
            this.c = var6_5 = new t0();
            var6_5.d();
            this.d = var7_6 = new com.adcolony.sdk.d();
            var7_6.h();
            this.e = new com.adcolony.sdk.r();
            this.f = var8_7 = new com.adcolony.sdk.w();
            var8_7.b();
            this.i = var9_8 = new g0();
            var9_8.c();
            this.h = var10_9 = new v0();
            var10_9.e();
            this.g = var12_10 = new x0();
            var12_10.a();
            this.k = new m0();
            this.m = new com.adcolony.sdk.z();
            this.k.b();
            AdColony.a(com.adcolony.sdk.a.a(), var1_1);
            if (var2_2) break block4;
            var13_11 = new StringBuilder();
            var13_11.append(this.h.a());
            var13_11.append("026ae9c9824b3e483fa6c71fa88f57ae27816141");
            this.G = new File(var13_11.toString()).exists();
            var16_12 = new StringBuilder();
            var16_12.append(this.h.a());
            var16_12.append("7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
            this.H = var19_13 = new File(var16_12.toString()).exists();
            if (!this.G || !var19_13) ** GOTO lbl-1000
            var30_14 = new StringBuilder();
            var30_14.append(this.h.a());
            var30_14.append("026ae9c9824b3e483fa6c71fa88f57ae27816141");
            if (c0.h(c0.c(var30_14.toString()), "sdkVersion").equals((Object)this.j.I())) {
                var20_15 = true;
            } else lbl-1000: // 2 sources:
            {
                var20_15 = false;
            }
            this.F = var20_15;
            com.adcolony.sdk.v.a().a(new v.c(this){

                @Override
                public void a() {
                    o0.c().d();
                }
            });
            if (this.G) {
                var21_16 = new StringBuilder();
                var21_16.append(this.h.a());
                var21_16.append("026ae9c9824b3e483fa6c71fa88f57ae27816141");
                this.t = var24_17 = c0.c(var21_16.toString());
                this.b(var24_17);
            }
            this.a(this.F);
            this.O();
        }
        com.adcolony.sdk.a.a("Module.load", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.c(h02);
            }
        });
        com.adcolony.sdk.a.a("Module.unload", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.a(h02);
            }
        });
        com.adcolony.sdk.a.a("AdColony.on_configured", new j0(){

            @Override
            public void a(h0 h02) {
                Integer n2;
                Integer n3;
                double d2;
                Integer n4;
                s0 s02 = k.this.q().a();
                k.this.D.a(true);
                if (k.this.J) {
                    f1 f12 = c0.b();
                    f1 f13 = c0.b();
                    c0.a(f13, "app_version", z0.c());
                    c0.a(f12, "app_bundle_info", f13);
                    new h0("AdColony.on_update", 1, f12).c();
                    k.this.J = false;
                }
                if (k.this.K) {
                    new h0("AdColony.on_install", 1).c();
                }
                f1 f14 = h02.a();
                if (s02 != null) {
                    s02.f(c0.h(f14, "app_session_id"));
                }
                if (AdColonyEventTracker.a()) {
                    AdColonyEventTracker.b();
                }
                if ((n2 = f14.i("base_download_threads")) != null) {
                    k.this.b.a(n2);
                }
                if ((n3 = f14.i("concurrent_requests")) != null) {
                    k.this.b.b(n3);
                }
                if ((n4 = f14.i("threads_keep_alive_time")) != null) {
                    k.this.b.c(n4);
                }
                if (!Double.isNaN((double)(d2 = f14.h("thread_pool_scaling_factor")))) {
                    k.this.b.a(d2);
                }
                k.this.m.b();
                k.this.M();
            }
        });
        com.adcolony.sdk.a.a("AdColony.get_app_info", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.b(h02);
            }
        });
        com.adcolony.sdk.a.a("AdColony.v4vc_reward", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.e(h02);
            }
        });
        com.adcolony.sdk.a.a("AdColony.zone_info", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.f(h02);
            }
        });
        com.adcolony.sdk.a.a("AdColony.probe_launch_server", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.a(true, true);
            }
        });
        com.adcolony.sdk.a.a("Crypto.sha1", new j0(this){

            @Override
            public void a(h0 h02) {
                f1 f12 = c0.b();
                c0.a(f12, "sha1", z0.b(c0.h(h02.a(), "data")));
                h02.a(f12).c();
            }
        });
        com.adcolony.sdk.a.a("Crypto.crc32", new j0(this){

            @Override
            public void a(h0 h02) {
                f1 f12 = c0.b();
                c0.b(f12, "crc32", z0.a(c0.h(h02.a(), "data")));
                h02.a(f12).c();
            }
        });
        com.adcolony.sdk.a.a("Crypto.uuid", new j0(this){

            @Override
            public void a(h0 h02) {
                int n2 = c0.d(h02.a(), "number");
                f1 f12 = c0.b();
                c0.a(f12, "uuids", z0.a(n2));
                h02.a(f12).c();
            }
        });
        com.adcolony.sdk.a.a("Device.query_advertiser_info", new j0(){

            @Override
            public void a(final h0 h02) {
                k.this.n().a(com.adcolony.sdk.a.a(), new com.adcolony.sdk.y<String>(){

                    @Override
                    public void a(String string2) {
                        f1 f12 = c0.b();
                        c0.a(f12, "advertiser_id", k.this.n().f());
                        c0.b(f12, "limit_ad_tracking", k.this.n().A());
                        h02.a(f12).c();
                    }

                    @Override
                    public void a(Throwable throwable) {
                        new e0.a().a("Device.query_advertiser_info").a(" failed with error: ").a(Log.getStackTraceString((Throwable)throwable)).a(e0.g);
                    }
                });
            }

        });
        com.adcolony.sdk.a.a("AdColony.controller_version", new j0(){

            @Override
            public void a(h0 h02) {
                s0 s02 = k.this.q().a();
                k.this.n().c(c0.h(h02.a(), "version"));
                if (s02 != null) {
                    s02.e(k.this.n().o());
                }
            }
        });
        com.adcolony.sdk.a.a("AdColony.provide_signals", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.Q = c0.f(h02.a(), "signals");
            }
        });
        com.adcolony.sdk.a.a("AdColony.odt_calculate", new j0(){

            @Override
            public void a(final h0 h02) {
                if (k.this.G()) {
                    o0.c().a(new com.adcolony.sdk.x<o.b>(this){

                        @Override
                        public void a(o.b b2) {
                            f1 f12 = c0.b();
                            if (b2 != null) {
                                c0.a(f12, "odt", b2.b());
                            }
                            h02.a(f12).c();
                        }
                    }, k.this.g());
                    return;
                }
                o.b b2 = o0.c().b();
                f1 f12 = c0.b();
                if (b2 != null) {
                    c0.a(f12, "odt", b2.b());
                }
                h02.a(f12).c();
            }

        });
        com.adcolony.sdk.a.a("AdColony.odt_cache", new j0(this){

            @Override
            public void a(h0 h02) {
                o0.c().a();
            }
        });
        com.adcolony.sdk.a.a("AdColony.heartbeat", new j0(){

            @Override
            public void a(h0 h02) {
                k.this.m.a(h02);
            }
        });
        var26_18 = z0.b(this.h);
        var27_19 = var26_18 == 1;
        this.J = var27_19;
        var28_20 = false;
        if (var26_18 == 2) {
            var28_20 = true;
        }
        this.K = var28_20;
        z0.b(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58 : RETURN : trying to set 0 previously set to 1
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
    }

    void a(AdColonyInterstitial adColonyInterstitial) {
        this.o = adColonyInterstitial;
    }

    void a(AdColonyRewardListener adColonyRewardListener) {
        this.p = adColonyRewardListener;
    }

    void a(com.adcolony.sdk.c c2) {
        this.l = c2;
    }

    boolean a(int n2) {
        this.v.remove((Object)n2);
        return this.a.b(n2);
    }

    boolean a(k0 k02) {
        this.v.remove((Object)k02.getModuleId());
        return this.a.b(k02);
    }

    void b(AdColonyAppOptions adColonyAppOptions) {
        this.r = adColonyAppOptions;
    }

    void b(boolean bl) {
        this.D.a(false);
        this.C = bl;
    }

    com.adcolony.sdk.d c() {
        if (this.d == null) {
            com.adcolony.sdk.d d2;
            this.d = d2 = new com.adcolony.sdk.d();
            d2.h();
        }
        return this.d;
    }

    void c(boolean bl) {
        this.B = bl;
    }

    long d() {
        return this.U;
    }

    void d(h0 h02) {
        this.s = h02;
    }

    void d(boolean bl) {
        this.E = bl;
    }

    f1 e() {
        return this.Q;
    }

    void e(boolean bl) {
        this.A = bl;
    }

    boolean e(final h0 h02) {
        if (this.p != null) {
            z0.b(new Runnable(){

                public void run() {
                    k.this.p.onReward(new AdColonyReward(h02));
                }
            });
            return true;
        }
        return false;
    }

    String f() {
        return this.z;
    }

    long g() {
        return this.S;
    }

    long h() {
        return this.V;
    }

    long i() {
        return this.W;
    }

    AdColonyInterstitial j() {
        return this.o;
    }

    AdColonyAdView k() {
        return this.n;
    }

    com.adcolony.sdk.c l() {
        return this.l;
    }

    HashMap<String, AdColonyCustomMessageListener> m() {
        return this.q;
    }

    com.adcolony.sdk.q n() {
        if (this.j == null) {
            com.adcolony.sdk.q q2;
            this.j = q2 = new com.adcolony.sdk.q();
            q2.M();
        }
        return this.j;
    }

    com.adcolony.sdk.r o() {
        if (this.e == null) {
            this.e = new com.adcolony.sdk.r();
        }
        return this.e;
    }

    com.adcolony.sdk.w p() {
        if (this.f == null) {
            com.adcolony.sdk.w w2;
            this.f = w2 = new com.adcolony.sdk.w();
            w2.b();
        }
        return this.f;
    }

    g0 q() {
        if (this.i == null) {
            g0 g02;
            this.i = g02 = new g0();
            g02.c();
        }
        return this.i;
    }

    i0 r() {
        if (this.a == null) {
            i0 i02;
            this.a = i02 = new i0();
            i02.a();
        }
        return this.a;
    }

    m0 s() {
        if (this.k == null) {
            this.k = new m0();
        }
        return this.k;
    }

    Partner t() {
        return this.P;
    }

    AdColonyAppOptions u() {
        if (this.r == null) {
            this.r = new AdColonyAppOptions();
        }
        return this.r;
    }

    String v() {
        return a0;
    }

    AdColonyRewardListener w() {
        return this.p;
    }

    t0 x() {
        if (this.c == null) {
            t0 t02;
            this.c = t02 = new t0();
            t02.d();
        }
        return this.c;
    }

    long y() {
        return this.R;
    }

    v0 z() {
        if (this.h == null) {
            v0 v02;
            this.h = v02 = new v0();
            v02.e();
        }
        return this.h;
    }

}

