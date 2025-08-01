/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  android.util.Pair
 *  com.ironsource.c.a
 *  com.ironsource.c.b
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.environment.g
 *  com.ironsource.environment.h
 *  com.ironsource.mediationsdk.I
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adquality.AdQualityBridge
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
 *  com.ironsource.mediationsdk.demandOnly.e
 *  com.ironsource.mediationsdk.demandOnly.e$a
 *  com.ironsource.mediationsdk.demandOnly.e$b
 *  com.ironsource.mediationsdk.demandOnly.h
 *  com.ironsource.mediationsdk.demandOnly.i
 *  com.ironsource.mediationsdk.demandOnly.n
 *  com.ironsource.mediationsdk.demandOnly.n$a
 *  com.ironsource.mediationsdk.demandOnly.o
 *  com.ironsource.mediationsdk.demandOnly.o$a
 *  com.ironsource.mediationsdk.demandOnly.p
 *  com.ironsource.mediationsdk.demandOnly.p$b
 *  com.ironsource.mediationsdk.demandOnly.p$c
 *  com.ironsource.mediationsdk.demandOnly.r
 *  com.ironsource.mediationsdk.events.b
 *  com.ironsource.mediationsdk.impressionData.ImpressionDataListener
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.model.e
 *  com.ironsource.mediationsdk.model.f
 *  com.ironsource.mediationsdk.model.g
 *  com.ironsource.mediationsdk.model.h
 *  com.ironsource.mediationsdk.model.i
 *  com.ironsource.mediationsdk.model.k
 *  com.ironsource.mediationsdk.model.l
 *  com.ironsource.mediationsdk.model.o
 *  com.ironsource.mediationsdk.model.p
 *  com.ironsource.mediationsdk.model.q
 *  com.ironsource.mediationsdk.model.r
 *  com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
 *  com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
 *  com.ironsource.mediationsdk.sdk.d
 *  com.ironsource.mediationsdk.sdk.e
 *  com.ironsource.mediationsdk.utils.b
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.e
 *  com.ironsource.mediationsdk.utils.f
 *  com.ironsource.mediationsdk.utils.g
 *  com.ironsource.mediationsdk.utils.h
 *  com.ironsource.mediationsdk.utils.i
 *  com.ironsource.mediationsdk.utils.j
 *  com.ironsource.mediationsdk.utils.j$a
 *  com.ironsource.mediationsdk.utils.k
 *  com.ironsource.mediationsdk.utils.k$a
 *  com.ironsource.mediationsdk.utils.n
 *  com.ironsource.mediationsdk.w
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArraySet
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.a;
import com.ironsource.mediationsdk.A;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.E;
import com.ironsource.mediationsdk.H;
import com.ironsource.mediationsdk.I;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.L;
import com.ironsource.mediationsdk.P;
import com.ironsource.mediationsdk.W;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.c;
import com.ironsource.mediationsdk.demandOnly.d;
import com.ironsource.mediationsdk.demandOnly.e;
import com.ironsource.mediationsdk.demandOnly.f;
import com.ironsource.mediationsdk.demandOnly.g;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.n;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.demandOnly.p;
import com.ironsource.mediationsdk.demandOnly.r;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.events.j;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.BasePlacement;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.l;
import com.ironsource.mediationsdk.q;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.t;
import com.ironsource.mediationsdk.u;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.j;
import com.ironsource.mediationsdk.utils.k;
import com.ironsource.mediationsdk.w;
import com.ironsource.sdk.controller.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public final class z
implements com.ironsource.mediationsdk.utils.h {
    private static boolean ao;
    public com.ironsource.mediationsdk.adunit.c.f A;
    public com.ironsource.mediationsdk.adunit.c.h B;
    public com.ironsource.mediationsdk.adunit.c.b C;
    boolean D;
    boolean E;
    boolean F;
    boolean G;
    boolean H;
    boolean I;
    int J;
    f K;
    c L;
    com.ironsource.mediationsdk.impressionData.a M;
    com.ironsource.mediationsdk.b.a N;
    public boolean O = false;
    AdQualityBridge P;
    n<ISDemandOnlyInterstitialListener> Q;
    private final String R = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b7.5.2";
    private AbstractAdapter S;
    private AtomicBoolean T;
    private final Object U = new Object();
    private String V = null;
    private AtomicBoolean W;
    private List<IronSource.AD_UNIT> X;
    private Set<IronSource.AD_UNIT> Y;
    private Set<IronSource.AD_UNIT> Z;
    final String a = this.getClass().getName();
    private boolean aa = true;
    private final String ab = "sessionDepth";
    private boolean ac;
    private boolean ad;
    private Boolean ae;
    private IronSourceBannerLayout af;
    private String ag;
    private InitializationListener ah;
    private AtomicBoolean ai;
    private final ConcurrentHashMap<String, p.c> aj;
    private final ConcurrentHashMap<String, p.b> ak;
    private CopyOnWriteArraySet<String> al;
    private h am;
    private W an;
    private ISErrorListener ap;
    H b;
    IronSourceLoggerManager c = IronSourceLoggerManager.getLogger(0);
    com.ironsource.mediationsdk.sdk.e d;
    com.ironsource.mediationsdk.logger.b e;
    public k f = null;
    public String g = null;
    public String h = "";
    public String i = null;
    public Map<String, String> j = null;
    public String k = null;
    boolean l = false;
    public String m;
    Context n;
    Boolean o = null;
    IronSourceSegment p;
    int q;
    boolean r;
    boolean s;
    boolean t;
    boolean u;
    public boolean v;
    Boolean w = null;
    t x;
    L y;
    I z;

    private z() {
        com.ironsource.mediationsdk.logger.b b2;
        H h2;
        this.e = b2 = new com.ironsource.mediationsdk.logger.b(null, 1);
        this.c.addLogger(b2);
        this.d = new com.ironsource.mediationsdk.sdk.e();
        this.b = h2 = new H();
        h2.b = this.d;
        this.T = new AtomicBoolean();
        this.Y = new HashSet();
        this.Z = new HashSet();
        this.s = false;
        this.r = false;
        this.ac = false;
        this.W = new AtomicBoolean(true);
        this.ai = new AtomicBoolean(false);
        this.q = 0;
        this.t = false;
        this.u = false;
        this.ad = false;
        this.v = false;
        this.m = IronSourceUtils.getSessionId();
        this.ae = Boolean.FALSE;
        this.H = false;
        this.ag = null;
        this.x = null;
        this.y = null;
        this.ah = null;
        this.z = null;
        this.D = false;
        this.aj = new ConcurrentHashMap();
        this.al = new CopyOnWriteArraySet();
        this.ak = new ConcurrentHashMap();
        this.K = null;
        this.am = null;
        this.L = null;
        this.J = 1;
        this.M = new com.ironsource.mediationsdk.impressionData.a();
        this.N = new com.ironsource.mediationsdk.b.a();
        this.an = new W();
        this.ap = new ISErrorListener(this){
            private /* synthetic */ z a;
            {
                this.a = z2;
            }

            @Override
            public final void onError(Throwable throwable) {
                IronLog.INTERNAL.error(throwable.getMessage());
            }
        };
        this.P = null;
        this.Q = new n.a();
    }

    /* synthetic */ z(byte by) {
        this();
    }

    private boolean A() {
        k k2 = this.f;
        return k2 != null && k2.a != null && this.f.a.a != null && this.f.a.a.size() > 0;
    }

    private InterstitialPlacement B() {
        com.ironsource.mediationsdk.model.h h2 = this.f.c.b();
        if (h2 != null) {
            return h2.a();
        }
        return null;
    }

    private boolean C() {
        k k2 = this.f;
        return k2 != null && k2.c != null && this.f.c.b() != null;
    }

    private boolean D() {
        k k2 = this.f;
        return k2 != null && k2.a != null && this.f.a.b != null && this.f.a.b.size() > 0;
    }

    private boolean E() {
        k k2 = this.f;
        return k2 != null && k2.c != null && this.f.c.d() != null;
    }

    private boolean F() {
        boolean bl;
        k k2;
        return this.E() && (bl = (k2 = this.f) != null && k2.a != null && this.f.a.c != null && this.f.a.c.size() > 0);
    }

    private void G() {
        if (this.ah != null && this.ai.compareAndSet(false, true)) {
            IronLog.CALLBACK.verbose("onInitializationCompleted()");
            com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(80514, IronSourceUtils.getMediationAdditionalData(false));
            com.ironsource.mediationsdk.events.i.d().a(a2);
            this.ah.onInitializationComplete();
        }
    }

    private static boolean H() {
        try {
            IronLog.INTERNAL.verbose("AdQuality SDK exist");
            return true;
        }
        catch (Throwable throwable) {
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    private int a(com.ironsource.mediationsdk.model.q q2) {
        boolean bl = !this.F && !this.D && q2.m.j;
        if (bl) {
            return 2;
        }
        return 1;
    }

    private IronSourceError a(E.a a2) {
        if (!this.ad) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.ac) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (a2 == E.a.c) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (a2 == E.a.b && E.a().c()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    private static k a(Context context, String string) {
        if (IronSourceUtils.isInitResponseCached(context)) {
            String string2 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "appKey");
            String string3 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "userId");
            String string4 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "response");
            if (string2.equals((Object)string)) {
                k k2 = new k(context, string2, string3, string4);
                k2.e = k.a.b;
                return k2;
            }
        }
        return null;
    }

    public static z a() {
        return b.a;
    }

    public static String a(Context context) {
        String string = com.ironsource.environment.h.C((Context)context);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        return "";
    }

    private List<NetworkSettings> a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            String string = (String)arrayList.get(i2);
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            arrayList2.add((Object)this.f.b.a(string));
        }
        return arrayList2;
    }

    static void a(int n2, JSONObject jSONObject) {
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
        com.ironsource.mediationsdk.events.i.d().a(a2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(Activity var1_1, p.c var2_2, ISDemandOnlyInterstitialListener var3_3) {
        var21_4 = this;
        // MONITORENTER : var21_4
        var5_5 = var2_2.a();
        var6_6 = IronLog.API;
        var7_7 = new StringBuilder("instanceId=");
        var7_7.append(var5_5);
        var6_6.info(var7_7.toString());
        try {
            if (!this.u) {
                IronLog.API.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
                var3_3.onInterstitialAdLoadFailed(var5_5, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
                // MONITOREXIT : var21_4
                return;
            }
            if (!this.s) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
                var3_3.onInterstitialAdLoadFailed(var5_5, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
                // MONITOREXIT : var21_4
                return;
            }
            var10_8 = TextUtils.isEmpty((CharSequence)var2_2.b()) == false;
            var11_9 = IronSourceUtils.getMediationAdditionalData(true, var10_8, 1);
            if (var1_1 != null) {
                z.c(var1_1);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                z.b(82321, var11_9);
                IronLog.API.error("Interstitial was initialized and loaded without Activity");
                var3_3.onInterstitialAdLoadFailed(var5_5, new IronSourceError(1061, "Interstitial was initialized and loaded without Activity"));
                // MONITOREXIT : var21_4
                return;
            }
            var12_10 = E.a().b();
            if (var12_10 == E.a.c) {
                IronLog.API.error("init() had failed");
                var3_3.onInterstitialAdLoadFailed(var5_5, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                // MONITOREXIT : var21_4
                return;
            }
            var13_11 = var2_2.c();
            if (var13_11 != null) {
                IronLog.API.error(var13_11.toString());
                var3_3.onInterstitialAdLoadFailed(var5_5, var13_11);
                // MONITOREXIT : var21_4
                return;
            }
            if (var12_10 != E.a.b) ** GOTO lbl-1000
            if (E.a().c()) {
                IronLog.API.error("init() had failed");
                var3_3.onInterstitialAdLoadFailed(var5_5, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                // MONITOREXIT : var21_4
                return;
            }
            var22_13 = var18_12 = this.aj;
            // MONITORENTER : var22_13
        }
        catch (Throwable var9_17) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, "loadDemandOnlyInterstitial", var9_17);
            var3_3.onInterstitialAdLoadFailed(var5_5, new IronSourceError(510, var9_17.getMessage()));
            // MONITOREXIT : var21_4
            return;
        }
        this.aj.put((Object)var2_2.a(), (Object)var2_2);
        // MONITOREXIT : var22_13
        if (!TextUtils.isEmpty((CharSequence)var2_2.b())) {
            z.b(83003, var11_9);
        }
        // MONITOREXIT : var21_4
        return;
lbl-1000: // 1 sources:
        {
            if (!this.g()) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "No interstitial configurations found", 3);
                var3_3.onInterstitialAdLoadFailed(var5_5, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                // MONITOREXIT : var21_4
                return;
            }
            var23_15 = var14_14 = this.aj;
            // MONITORENTER : var23_15
        }
        var16_16 = this.K;
        if (var16_16 == null) {
            this.aj.put((Object)var2_2.a(), (Object)var2_2);
            if (!TextUtils.isEmpty((CharSequence)var2_2.b())) {
                z.b(83003, var11_9);
            }
            // MONITOREXIT : var23_15
            // MONITOREXIT : var21_4
            return;
        }
        // MONITOREXIT : var23_15
        var16_16.a(var2_2);
        // MONITOREXIT : var21_4
    }

    private void a(IronSource.AD_UNIT aD_UNIT) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)aD_UNIT);
        stringBuilder.append(" ad unit has already been initialized");
        String string = stringBuilder.toString();
        this.c.log(IronSourceLogger.IronSourceTag.API, string, 3);
        IronSourceUtils.sendAutomationLog(string);
    }

    private void a(IronSource.AD_UNIT aD_UNIT, boolean bl) {
        block22 : {
            block20 : {
                block21 : {
                    block19 : {
                        int n2 = 2.a[aD_UNIT.ordinal()];
                        if (n2 == 1) break block19;
                        if (n2 != 2) {
                            if (n2 != 3) {
                                if (n2 != 4) {
                                    return;
                                }
                                if (this.ac) {
                                    for (p.b b2 : this.ak.values()) {
                                        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = b2.c();
                                        if (iSDemandOnlyBannerLayout == null) continue;
                                        iSDemandOnlyBannerLayout.getListener().a(b2.a(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                                    }
                                    this.ak.clear();
                                    return;
                                }
                                if (this.ae.booleanValue()) {
                                    this.ae = Boolean.FALSE;
                                    q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(602, "init() had failed"));
                                    this.af = null;
                                    this.ag = null;
                                    return;
                                }
                            } else if (bl || this.h() || this.Z.contains((Object)aD_UNIT)) {
                                this.d.onOfferwallAvailable(false);
                                return;
                            }
                        } else {
                            if (this.s) {
                                Iterator iterator = this.aj.values().iterator();
                                while (iterator.hasNext()) {
                                    String string = ((p.c)iterator.next()).a();
                                    ((ISDemandOnlyInterstitialListener)this.Q.a(string)).onInterstitialAdLoadFailed(string, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
                                }
                                this.aj.clear();
                                return;
                            }
                            if (this.H) {
                                this.H = false;
                                q.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                                return;
                            }
                        }
                        break block20;
                    }
                    if (this.r) {
                        for (String string : this.al) {
                            r.a().a(string, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Rewarded Video"));
                        }
                        this.al.clear();
                        return;
                    }
                    if (!this.D) break block21;
                    if (this.E) {
                        this.E = false;
                        q.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                        return;
                    }
                    break block20;
                }
                if (bl || this.z() || this.Z.contains((Object)aD_UNIT)) break block22;
            }
            return;
        }
        P.a().a(false, null);
    }

    static void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        r.a().a = iSDemandOnlyRewardedVideoListener;
    }

    public static void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayInterstitialListener == null) {
            ironLog.info("ISListener is null");
        } else {
            ironLog.info();
        }
        u.a().a(levelPlayInterstitialListener);
    }

    public static void a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayRewardedVideoListener == null) {
            ironLog.info("RVListener is null");
        } else {
            ironLog.info();
        }
        P.a().b = levelPlayRewardedVideoListener;
    }

    private static void a(x x2, Context context, k k2) {
        com.ironsource.mediationsdk.events.i.d().b(x2.e(), context);
        com.ironsource.mediationsdk.events.i.d().a(x2.d(), context);
        com.ironsource.mediationsdk.events.i.d().b(x2.g());
        com.ironsource.mediationsdk.events.i.d().c(x2.h());
        com.ironsource.mediationsdk.events.i.d().a(x2.f());
        com.ironsource.mediationsdk.events.i.d().a(x2.i(), context);
        com.ironsource.mediationsdk.events.i.d().b(x2.j(), context);
        com.ironsource.mediationsdk.events.i.d().c(x2.k(), context);
        com.ironsource.mediationsdk.events.i.d().d(x2.l(), context);
        com.ironsource.mediationsdk.events.i.d().a(k2.c.f().b());
        com.ironsource.mediationsdk.events.i.d().c = x2.b();
        com.ironsource.mediationsdk.events.i.d().d = x2.c();
    }

    public static void a(String string, JSONObject jSONObject) {
        StringBuilder stringBuilder = new StringBuilder("networkKey = ");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        if (jSONObject != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string2);
            stringBuilder2.append(" networkData = ");
            stringBuilder2.append((Object)jSONObject);
            string2 = stringBuilder2.toString();
        }
        IronLog.API.verbose(string2);
        com.ironsource.mediationsdk.c.a().a(string, jSONObject);
    }

    static void a(JSONObject jSONObject, Object[][] arrobject) {
        for (int i2 = 0; i2 <= 0; ++i2) {
            try {
                Object[] arrobject2 = arrobject[0];
                jSONObject.put(arrobject2[0].toString(), arrobject2[1]);
            }
            catch (Exception exception) {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("IronSourceObject addToDictionary: ");
                stringBuilder.append(Log.getStackTraceString((Throwable)exception));
                ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 3);
                break;
            }
            continue;
        }
    }

    public static void a(boolean bl) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("setAdaptersDebug : ");
        stringBuilder.append(bl);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        com.ironsource.mediationsdk.c.a().b(bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(boolean bl, boolean bl2, int n2, JSONObject jSONObject) {
        try {
            StringBuilder stringBuilder;
            block9 : {
                String string;
                block8 : {
                    block7 : {
                        String string2;
                        stringBuilder = new StringBuilder();
                        if (a.1.d()) {
                            stringBuilder.append("appLanguage=Kotlin");
                            string2 = a.1.c();
                        } else {
                            string2 = "appLanguage=Java";
                        }
                        stringBuilder.append(string2);
                        Object[] arrobject = new Object[]{IronSourceUtils.isAndroidXAvailable()};
                        stringBuilder.append(String.format((String)",androidx=%s", (Object[])arrobject));
                        if (!bl2) break block7;
                        Object[] arrobject2 = new Object[1];
                        boolean bl3 = ContextProvider.getInstance().getCurrentActiveActivity() != null;
                        arrobject2[0] = bl3;
                        string = String.format((String)",Activity=%s", (Object[])arrobject2);
                        break block8;
                    }
                    if (bl) break block9;
                    stringBuilder.append(",");
                    string = "init_context_flow";
                }
                stringBuilder.append(string);
            }
            Object[] arrobject = new Object[]{com.ironsource.environment.h.a};
            stringBuilder.append(String.format((String)",cachedUserAgent=%s", (Object[])arrobject));
            jSONObject.put("ext1", (Object)stringBuilder.toString());
            jSONObject.put("sessionDepth", n2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(14, jSONObject);
        com.ironsource.mediationsdk.events.i.d().a(a2);
    }

    /*
     * Exception decompiling
     */
    private /* varargs */ void a(boolean var1_1, boolean var2_2, IronSource.AD_UNIT ... var3_3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 11[UNCONDITIONALDOLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(p.b b2) {
        ConcurrentHashMap<String, p.b> concurrentHashMap;
        ConcurrentHashMap<String, p.b> concurrentHashMap2 = concurrentHashMap = this.ak;
        synchronized (concurrentHashMap2) {
            if (this.L == null) {
                this.ak.put((Object)b2.a(), (Object)b2);
                return true;
            }
            return false;
        }
    }

    static boolean a(k k2) {
        return k2 != null && k2.c();
    }

    private static boolean a(String string, int n2, int n3) {
        return string != null && string.length() >= n2 && string.length() <= n3;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private k b(Context context, String string, a a2) {
        k k2;
        void var6_19;
        block12 : {
            String string2;
            String string4;
            String string3;
            ArrayList arrayList;
            IronSourceSegment ironSourceSegment;
            boolean bl = IronSourceUtils.isNetworkConnected(context);
            k2 = null;
            if (!bl) {
                return null;
            }
            String string5 = z.a(context);
            if (TextUtils.isEmpty((CharSequence)string5)) {
                string5 = com.ironsource.environment.h.x((Context)context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            if ((string4 = HttpFunctions.getStringFromURL(ServerURL.getCPVProvidersURL(context, this.g, string, string3 = string5, string2 = this.k, this.D, (List<Pair<String, String>>)(arrayList = (ironSourceSegment = this.p) != null ? ironSourceSegment.getSegmentData() : null), this.k()), a2)) == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog.INTERNAL.verbose("encrypt");
                String string6 = new JSONObject(string4).optString("response", null);
                if (TextUtils.isEmpty((CharSequence)string6)) {
                    IronLog.INTERNAL.warning("encryptedResponse is empty - return null");
                    return null;
                }
                string4 = IronSourceAES.decode(com.ironsource.mediationsdk.utils.e.a().b(), string6);
                if (TextUtils.isEmpty((CharSequence)string4)) {
                    IronLog.INTERNAL.warning("encoded response invalid - return null");
                    if (ao) return null;
                    ao = true;
                    JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
                    try {
                        jSONObject.put("status", (Object)"false");
                        jSONObject.put("errorCode", 1);
                    }
                    catch (JSONException jSONException) {
                        jSONException.printStackTrace();
                    }
                    com.ironsource.environment.c.a a3 = new com.ironsource.environment.c.a(114, jSONObject);
                    com.ironsource.mediationsdk.events.i.d().a(a3);
                    return null;
                }
            }
            k k3 = new k(context, this.g, string, string4);
            try {
                k3.e = k.a.c;
                if (k3.b()) return k3;
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            }
            catch (Exception exception) {
                k2 = k3;
            }
            break block12;
            catch (Exception exception) {
                // empty catch block
            }
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("exception = ");
        stringBuilder.append((Object)var6_19);
        ironLog.warning(stringBuilder.toString());
        var6_19.printStackTrace();
        return k2;
    }

    private static void b(int n2, JSONObject jSONObject) {
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
        com.ironsource.mediationsdk.events.e.d().a(a2);
    }

    private void b(IronSource.AD_UNIT aD_UNIT) {
        int n2 = 2.a[aD_UNIT.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return;
                    }
                    this.v();
                    return;
                }
                this.b.a(this.g, this.h);
                return;
            }
            this.u();
            return;
        }
        this.n();
    }

    private static void b(x x2, Context context, k k2) {
        com.ironsource.mediationsdk.events.e.d().b(x2.e(), context);
        com.ironsource.mediationsdk.events.e.d().a(x2.d(), context);
        com.ironsource.mediationsdk.events.e.d().b(x2.g());
        com.ironsource.mediationsdk.events.e.d().c(x2.h());
        com.ironsource.mediationsdk.events.e.d().a(x2.f());
        com.ironsource.mediationsdk.events.e.d().a(x2.i(), context);
        com.ironsource.mediationsdk.events.e.d().b(x2.j(), context);
        com.ironsource.mediationsdk.events.e.d().c(x2.k(), context);
        com.ironsource.mediationsdk.events.e.d().d(x2.l(), context);
        com.ironsource.mediationsdk.events.e.d().a(k2.c.f().b());
        com.ironsource.mediationsdk.events.e.d().c = x2.b();
        com.ironsource.mediationsdk.events.e.d().d = x2.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(p.b b2) {
        if (E.a().b() == E.a.b) {
            ConcurrentHashMap<String, p.b> concurrentHashMap;
            ConcurrentHashMap<String, p.b> concurrentHashMap2 = concurrentHashMap = this.ak;
            synchronized (concurrentHashMap2) {
                this.ak.put((Object)b2.a(), (Object)b2);
                return true;
            }
        }
        return false;
    }

    private static void c(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("activity is updated to: ");
        stringBuilder.append(activity.hashCode());
        ironLog.verbose(stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void d(Activity var1_1, String var2_2) {
        block10 : {
            var4_3 = this.n(var2_2);
            if (var4_3 != null) ** GOTO lbl6
            var4_3 = this.y();
lbl6: // 2 sources:
            if (var4_3 == null) {
                this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticRewardedVideo error: empty default placement in response", 3);
                var8_4 = new IronSourceError(1021, "showProgrammaticRewardedVideo error: empty default placement in response");
                P.a().a(var8_4, null);
                return;
            }
            break block10;
            {
                catch (Exception var3_7) {}
            }
            catch (Exception var3_5) {
                var4_3 = null;
                this.c.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo()", (Throwable)var3_6);
            }
        }
        if (var1_1 != null) {
            z.c(var1_1);
        } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showRewardedVideo when initializing SDK with context", 3);
            P.a().a(ErrorBuilder.buildInitFailedError("Activity must be provided in showRewardedVideo when initializing SDK with context", "Rewarded Video"), null);
            return;
        }
        var5_8 = this.B;
        if (var5_8 != null && (this.D || this.F)) {
            var5_8.a(var1_1, var4_3);
            return;
        }
        var6_9 = this.x;
        if (var6_9 != null) {
            var6_9.a(var1_1, var4_3);
            return;
        }
        this.c.log(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet", 3);
        var7_10 = new IronSourceError(1023, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet");
        P.a().a(var7_10, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Activity activity, String string) {
        try {
            InterstitialPlacement interstitialPlacement = this.o(string);
            if (interstitialPlacement == null) {
                interstitialPlacement = this.B();
            }
            if (interstitialPlacement == null) {
                this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                IronSourceError ironSourceError = new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response");
                u.a().a(ironSourceError, null);
                return;
            }
            if (activity != null) {
                z.c(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                u.a().a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), null);
                return;
            }
            if (this.G) {
                this.A.a(activity, new Placement((BasePlacement)interstitialPlacement));
                return;
            }
            this.y.a(activity, interstitialPlacement.getPlacementName());
            return;
        }
        catch (Exception exception) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", exception);
            return;
        }
    }

    private void l() {
        this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.a);
        if (list.size() > 0) {
            A a2 = new A(list, this.f.c.a(), this.g, IronSourceUtils.getUserIdForNetworks(), com.ironsource.mediationsdk.d.c.a().b(), this.p);
            this.x = a2;
            Boolean bl = this.o;
            if (bl != null) {
                a2.a(this.n, bl);
                return;
            }
        } else {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, this.J);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.a(81314, jSONObject);
            this.a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void m() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f.a.a.size(); ++i2) {
            String string = (String)this.f.a.a.get(i2);
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            arrayList.add((Object)this.f.b.a(string));
        }
        if (arrayList.size() <= 0) {
            this.a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        CopyOnWriteArraySet<String> copyOnWriteArraySet2 = copyOnWriteArraySet = this.al;
        // MONITORENTER : copyOnWriteArraySet2
        this.am = new h((List)arrayList, this.f.c.a(), this.g, this.h);
        // MONITOREXIT : copyOnWriteArraySet2
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            this.a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        Iterator iterator = this.al.iterator();
        do {
            if (!iterator.hasNext()) {
                this.al.clear();
                return;
            }
            String string = (String)iterator.next();
            this.am.a(string, null, false);
        } while (true);
    }

    private Placement n(String string) {
        com.ironsource.mediationsdk.model.q q2 = this.f.c.a();
        if (q2 != null) {
            for (Placement placement : q2.a) {
                if (!placement.getPlacementName().equals((Object)string)) continue;
                return placement;
            }
        }
        return null;
    }

    private void n() {
        if (this.r) {
            this.m();
            return;
        }
        com.ironsource.mediationsdk.model.q q2 = this.f.c.a();
        this.F = q2.m.a;
        this.J = this.a(q2);
        if (!this.D && !this.F) {
            this.l();
            return;
        }
        this.o();
    }

    private InterstitialPlacement o(String string) {
        com.ironsource.mediationsdk.model.h h2 = this.f.c.b();
        if (h2 != null) {
            for (InterstitialPlacement interstitialPlacement : h2.a) {
                if (!interstitialPlacement.getPlacementName().equals((Object)string)) continue;
                return interstitialPlacement;
            }
        }
        return null;
    }

    private void o() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.a);
        if (list.size() > 0) {
            com.ironsource.mediationsdk.adunit.c.h h2;
            this.B = h2 = new com.ironsource.mediationsdk.adunit.c.h(list, this.f.c.a(), IronSourceUtils.getUserIdForNetworks(), this.D, com.ironsource.mediationsdk.d.c.a(), this.p, this.f.d());
            Boolean bl = this.o;
            if (bl != null) {
                h2.a(this.n, bl.booleanValue());
            }
            if (this.E && this.D) {
                this.E = false;
                this.B.i();
                return;
            }
        } else {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, this.J);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.a(81314, jSONObject);
            this.a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
        }
    }

    private void p() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.b);
        if (list.size() > 0) {
            com.ironsource.mediationsdk.adunit.c.f f2;
            this.A = f2 = new com.ironsource.mediationsdk.adunit.c.f(list, this.f.c.b(), IronSourceUtils.getUserIdForNetworks(), com.ironsource.mediationsdk.d.c.a(), this.p, this.f.d());
            Boolean bl = this.o;
            if (bl != null) {
                f2.a(this.n, bl.booleanValue());
            }
            if (this.H) {
                this.H = false;
                this.A.i();
                return;
            }
        } else {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.b(82314, jSONObject);
            this.a(IronSource.AD_UNIT.INTERSTITIAL, false);
        }
    }

    private static boolean p(String string) {
        if (string == null) {
            return false;
        }
        return string.matches("^[a-zA-Z0-9]*$");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int q(String string) {
        k k2 = this.f;
        if (k2 == null) return j.a.d;
        if (k2.c == null) return j.a.d;
        if (this.f.c.b() == null) {
            return j.a.d;
        }
        InterstitialPlacement interstitialPlacement = null;
        try {
            interstitialPlacement = this.o(string);
            if (interstitialPlacement == null && (interstitialPlacement = this.B()) == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (interstitialPlacement != null) return com.ironsource.mediationsdk.utils.j.b((Context)ContextProvider.getInstance().getApplicationContext(), (InterstitialPlacement)interstitialPlacement);
        return j.a.d;
    }

    private void q() {
        this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Adunit: Interstitial is now initiated - programmatic mode", 0);
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.b);
        if (list.size() > 0) {
            L l2;
            this.y = l2 = new L(list, this.f.c.b(), this.g, IronSourceUtils.getUserIdForNetworks(), this.f.c.b().f, com.ironsource.mediationsdk.d.c.a().b(), this.p);
            Boolean bl = this.o;
            if (bl != null) {
                l2.a(bl);
            }
            if (this.H) {
                this.H = false;
                this.y.d();
                return;
            }
        } else {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.b(82314, jSONObject);
            this.a(IronSource.AD_UNIT.INTERSTITIAL, false);
        }
    }

    private com.ironsource.mediationsdk.model.e r(String string) {
        com.ironsource.mediationsdk.model.d d2 = this.f.c.d();
        if (d2 == null) {
            return new com.ironsource.mediationsdk.model.g();
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return d2.a();
        }
        com.ironsource.mediationsdk.model.e e2 = d2.a(string);
        if (e2 != null) {
            return e2;
        }
        return d2.a();
    }

    private void r() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.c);
        if (list.size() > 0) {
            this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.z = new I(list, new com.ironsource.mediationsdk.events.d(this.g, IronSourceUtils.getUserIdForNetworks(), this.f.c.d()), com.ironsource.mediationsdk.d.c.a().b(), this.p);
            this.x();
            return;
        }
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"errorCode", 1010};
        arrobject[0] = arrobject2;
        z.a(jSONObject, arrobject);
        z.b(83314, jSONObject);
        this.a(IronSource.AD_UNIT.BANNER, false);
    }

    private void s() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.c);
        if (list.size() > 0) {
            com.ironsource.mediationsdk.adunit.c.b b2;
            this.C = b2 = new com.ironsource.mediationsdk.adunit.c.b(list, this.f.c.d(), IronSourceUtils.getUserIdForNetworks(), com.ironsource.mediationsdk.d.c.a(), this.p, this.f.d());
            this.x();
            return;
        }
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"errorCode", 1010};
        arrobject[0] = arrobject2;
        z.a(jSONObject, arrobject);
        z.b(83314, jSONObject);
        this.a(IronSource.AD_UNIT.BANNER, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t() {
        ConcurrentHashMap<String, p.c> concurrentHashMap;
        this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f.a.b.size(); ++i2) {
            String string = (String)this.f.a.b.get(i2);
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            arrayList.add((Object)this.f.b.a(string));
        }
        if (arrayList.isEmpty()) {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.b(82314, jSONObject);
            this.a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        ConcurrentHashMap<String, p.c> concurrentHashMap2 = concurrentHashMap = this.aj;
        synchronized (concurrentHashMap2) {
            f f2;
            com.ironsource.mediationsdk.model.h h2 = this.f.c.b();
            e.a a2 = new e.a("Mediation");
            if (h2.h) {
                a2.a("isOneFlow", (Object)1);
            }
            this.K = f2 = new f((List<NetworkSettings>)arrayList, h2, com.ironsource.mediationsdk.c.a(), this.Q, this.g, this.h, (e)new e.b((com.ironsource.b.c)((Object)com.ironsource.mediationsdk.events.e.d()), a2));
        }
        Iterator iterator = this.aj.values().iterator();
        do {
            if (!iterator.hasNext()) {
                this.aj.clear();
                return;
            }
            p.c c2 = (p.c)iterator.next();
            this.K.a(c2);
        } while (true);
    }

    private void u() {
        boolean bl;
        if (this.s) {
            this.t();
            return;
        }
        this.G = bl = this.f.c.b().g.a;
        if (bl) {
            this.p();
            return;
        }
        this.q();
    }

    private void v() {
        boolean bl;
        if (this.ac) {
            this.w();
            return;
        }
        this.I = bl = this.f.c.d().i.a;
        if (bl) {
            this.s();
            return;
        }
        this.r();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w() {
        ConcurrentHashMap<String, p.b> concurrentHashMap;
        this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f.a.c.size(); ++i2) {
            String string = (String)this.f.a.c.get(i2);
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            arrayList.add((Object)this.f.b.a(string));
        }
        if (arrayList.isEmpty()) {
            JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"errorCode", 1010};
            arrobject[0] = arrobject2;
            z.a(jSONObject, arrobject);
            z.b(83314, jSONObject);
            this.a(IronSource.AD_UNIT.BANNER, false);
            return;
        }
        ConcurrentHashMap<String, p.b> concurrentHashMap2 = concurrentHashMap = this.ak;
        synchronized (concurrentHashMap2) {
            c c2;
            com.ironsource.mediationsdk.model.d d2 = this.f.c.d();
            e.a a2 = new e.a("Mediation");
            if (d2.j) {
                a2.a("isOneFlow", (Object)1);
            }
            this.L = c2 = new c((List<NetworkSettings>)arrayList, d2, this.g, this.h, (e)new e.b((com.ironsource.b.c)((Object)com.ironsource.mediationsdk.events.e.d()), a2));
        }
        Iterator iterator = this.ak.values().iterator();
        do {
            if (!iterator.hasNext()) {
                this.ak.clear();
                return;
            }
            p.b b2 = (p.b)iterator.next();
            this.L.a(b2.c(), b2.a());
        } while (true);
    }

    private void x() {
        if (this.ae.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.ae = Boolean.FALSE;
            this.a(this.af, this.ag);
            this.af = null;
            this.ag = null;
        }
    }

    private Placement y() {
        com.ironsource.mediationsdk.model.q q2 = this.f.c.a();
        if (q2 != null) {
            return q2.a();
        }
        return null;
    }

    private boolean z() {
        k k2 = this.f;
        return k2 != null && k2.c != null && this.f.c.a() != null;
    }

    public final IronSourceBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        this.c.log(IronSourceLogger.IronSourceTag.API, "createBanner()", 1);
        if (activity == null) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final k a(Context var1_1, String var2_2, a var3_3) {
        block11 : {
            block14 : {
                block13 : {
                    block12 : {
                        var28_5 = var4_4 = this.U;
                        // MONITORENTER : var28_5
                        var6_6 = this.f;
                        if (var6_6 != null) {
                            var7_7 = new k(var6_6);
                            // MONITOREXIT : var28_5
                            return var7_7;
                        }
                        var8_8 = this.b(var1_1, var2_2, var3_3);
                        if (var8_8 == null || !var8_8.b()) {
                            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Null or invalid response. Trying to get cached response", 0);
                            var8_8 = z.a(var1_1, this.g);
                            if (var8_8 != null) {
                                var9_9 = ErrorBuilder.buildUsingCachedConfigurationError(this.g, var2_2);
                                var10_10 = this.c;
                                var11_11 = IronSourceLogger.IronSourceTag.INTERNAL;
                                var12_12 = new StringBuilder();
                                var12_12.append(var9_9.toString());
                                var12_12.append(": ");
                                var12_12.append(var8_8.toString());
                                var10_10.log(var11_11, var12_12.toString(), 1);
                                var16_13 = new com.ironsource.environment.c.a(140, IronSourceUtils.getMediationAdditionalData(false));
                                com.ironsource.mediationsdk.events.i.d().a(var16_13);
                            }
                        }
                        if (var8_8 == null) break block11;
                        this.f = var8_8;
                        IronSourceUtils.saveLastResponse(var1_1, var8_8.toString());
                        var17_14 = this.f;
                        this.e.setDebugLevel(var17_14.c.f().a().a());
                        this.c.setLoggerDebugLevel("console", var17_14.c.f().a().b());
                        var18_15 = this.z() != false ? var17_14.c.a().b.a() : false;
                        var19_16 = this.C() != false ? var17_14.c.b().b.a() : false;
                        var20_17 = this.E() != false ? var17_14.c.d().a.a() : false;
                        var21_18 = this.j() != false ? var17_14.c.e().a().a() : false;
                        var22_19 = this.h() != false ? var17_14.c.c().c.a() : false;
                        var23_20 = var17_14.c.f().h();
                        var24_21 = var23_20.a();
                        if (!var18_15) break block12;
                        var25_22 = var17_14.c.a().b;
                        ** GOTO lbl43
                    }
                    if (var22_19) {
                        var25_22 = var17_14.c.c().c;
lbl43: // 2 sources:
                        z.a(var25_22, var1_1, var17_14);
                    } else {
                        com.ironsource.mediationsdk.events.i.d().g = false;
                    }
                    if (!var19_16) break block13;
                    var26_23 = var17_14.c.b().b;
                    ** GOTO lbl56
                }
                if (!var20_17) break block14;
                var26_23 = var17_14.c.d().a;
                ** GOTO lbl56
            }
            if (var21_18) {
                var26_23 = var17_14.c.e().a();
lbl56: // 3 sources:
                z.b(var26_23, var1_1, var17_14);
            } else {
                com.ironsource.mediationsdk.events.e.d().g = false;
            }
            com.ironsource.mediationsdk.events.h.x.g = var24_21;
            if (var24_21) {
                var27_24 = var23_20.b();
                com.ironsource.mediationsdk.events.h.x.a(var27_24, var1_1);
                com.ironsource.mediationsdk.events.h.x.a(var23_20.e(), var1_1);
                com.ironsource.mediationsdk.events.h.x.b(var23_20.f(), var1_1);
                com.ironsource.mediationsdk.events.h.x.c = var23_20.c();
                com.ironsource.mediationsdk.events.h.x.d = var23_20.d();
            }
            com.ironsource.mediationsdk.events.e.d().a = true;
            com.ironsource.mediationsdk.events.i.d().a = true;
            com.ironsource.mediationsdk.events.h.x.a = true;
        }
        // MONITOREXIT : var28_5
        return var8_8;
    }

    public final void a(Activity activity) {
        if (!this.z()) {
            P.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", "Rewarded Video"), null);
            this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement placement = this.y();
        if (placement == null) {
            this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
            IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement in response");
            P.a().a(ironSourceError, null);
            return;
        }
        this.a(activity, placement.getPlacementName());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String string) {
        z z2 = this;
        synchronized (z2) {
            p.b b2 = new p.b(string);
            b2.a(activity);
            b2.a(iSDemandOnlyBannerLayout);
            IronSourceError ironSourceError = b2.d();
            if (ironSourceError != null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, ironSourceError.getErrorMessage(), 3);
                if (iSDemandOnlyBannerLayout != null) {
                    iSDemandOnlyBannerLayout.getListener().a(string, ironSourceError);
                }
                return;
            }
            IronSourceError ironSourceError2 = this.a(E.a().b());
            if (ironSourceError2 != null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, ironSourceError2.getErrorMessage(), 3);
                iSDemandOnlyBannerLayout.getListener().a(string, ironSourceError2);
                return;
            }
            ContextProvider.getInstance().updateActivity(activity);
            boolean bl = this.b(b2);
            if (bl) {
                return;
            }
            if (!this.F()) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
                iSDemandOnlyBannerLayout.getListener().a(string, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
                return;
            }
            boolean bl2 = this.a(b2);
            if (bl2) {
                return;
            }
            this.L.a(iSDemandOnlyBannerLayout, string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String string, String string2) {
        z z2 = this;
        synchronized (z2) {
            p.b b2 = new p.b(string);
            b2.a(string2);
            b2.a(activity);
            b2.a(iSDemandOnlyBannerLayout);
            IronSourceError ironSourceError = b2.d();
            if (ironSourceError != null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, ironSourceError.getErrorMessage(), 3);
                if (iSDemandOnlyBannerLayout != null) {
                    iSDemandOnlyBannerLayout.getListener().a(string, ironSourceError);
                }
                return;
            }
            IronSourceError ironSourceError2 = this.a(E.a().b());
            if (ironSourceError2 != null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, ironSourceError2.getErrorMessage(), 3);
                iSDemandOnlyBannerLayout.getListener().a(string, ironSourceError2);
                return;
            }
            ContextProvider.getInstance().updateActivity(activity);
            boolean bl = this.b(b2);
            if (bl) {
                return;
            }
            if (!this.F()) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
                iSDemandOnlyBannerLayout.getListener().a(string, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
                return;
            }
            boolean bl2 = this.a(b2);
            if (bl2) {
                return;
            }
            c c2 = this.L;
            d d2 = (d)c2.a.get((Object)string);
            if (d2 == null) {
                c2.b.a(3503, string);
                IronSourceError ironSourceError3 = ErrorBuilder.buildNonExistentInstanceError("Banner");
                IronLog.API.error(ironSourceError3.getErrorMessage());
                iSDemandOnlyBannerLayout.getListener().a(string, ironSourceError3);
                return;
            }
            d2.a(iSDemandOnlyBannerLayout, (o)new o.a(IronSourceAES.decode(com.ironsource.mediationsdk.utils.e.a().b(), string2)));
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, String string) {
        StringBuilder stringBuilder = new StringBuilder("showRewardedVideo(");
        stringBuilder.append(string);
        stringBuilder.append(")");
        String string2 = stringBuilder.toString();
        this.c.log(IronSourceLogger.IronSourceTag.API, string2, 1);
        try {
            boolean bl = this.r;
            if (bl) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                P.a().a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", "Rewarded Video"), null);
                return;
            }
            if (!this.z()) {
                P.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", "Rewarded Video"), null);
                return;
            }
            this.d(activity, string);
            return;
        }
        catch (Exception exception) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, string2, exception);
            P.a().a(new IronSourceError(510, exception.getMessage()), null);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, String string, String string2) {
        z z2 = this;
        synchronized (z2) {
            if (string2 == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "adm cannot be null", 3);
                r.a().a(string, new IronSourceError(510, "adm cannot be null"));
                return;
            }
            this.b(activity, string, string2);
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final /* varargs */ void a(Context var1_1, String var2_2, boolean var3_3, InitializationListener var4_4, IronSource.AD_UNIT ... var5_5) {
        block35 : {
            block36 : {
                block33 : {
                    block34 : {
                        block32 : {
                            block31 : {
                                block29 : {
                                    block30 : {
                                        var54_6 = this;
                                        // MONITORENTER : var54_6
                                        IronLog.INTERNAL.verbose();
                                        if (!com.ironsource.mediationsdk.d.b.a((Object)var1_1, "Init Failed - provided context is null")) {
                                            this.a("Provided context is null");
                                            // MONITOREXIT : var54_6
                                            return;
                                        }
                                        var7_7 = var1_1 instanceof Activity;
                                        if (var7_7) {
                                            z.c((Activity)var1_1);
                                        }
                                        if (var4_4 != null) {
                                            this.ah = var4_4;
                                        }
                                        if ((var8_8 = this.W) == null || !var8_8.compareAndSet(true, false)) break block29;
                                        if (var5_5 == null || var5_5.length == 0) break block30;
                                        var49_9 = var5_5.length;
                                        break block31;
                                    }
                                    var9_12 = IronSource.AD_UNIT.values();
                                    var10_13 = var9_12.length;
                                    break block32;
                                }
                                if (var5_5 != null) {
                                    this.a(var7_7, var3_3, var5_5);
                                    if (E.a().b() != E.a.d || var3_3) return;
                                    {
                                        this.G();
                                        // MONITOREXIT : var54_6
                                        return;
                                    }
                                } else {
                                    this.c.log(IronSourceLogger.IronSourceTag.API, "Multiple calls to init without ad units are not allowed", 3);
                                }
                                // MONITOREXIT : var54_6
                                return;
                            }
                            for (var50_10 = 0; var50_10 < var49_9; ++var50_10) {
                                var51_11 = var5_5[var50_10];
                                this.Y.add((Object)var51_11);
                                this.Z.add((Object)var51_11);
                                if (var51_11.equals((Object)IronSource.AD_UNIT.INTERSTITIAL)) {
                                    this.u = true;
                                }
                                if (var51_11.equals((Object)IronSource.AD_UNIT.BANNER)) {
                                    this.ad = true;
                                }
                                if (var51_11.equals((Object)IronSource.AD_UNIT.NATIVE_AD)) {
                                    this.v = true;
                                }
                                if (!var51_11.equals((Object)IronSource.AD_UNIT.REWARDED_VIDEO)) continue;
                                this.t = true;
                            }
                            ** GOTO lbl57
                        }
                        for (var11_14 = 0; var11_14 < var10_13; ++var11_14) {
                            var12_15 = var9_12[var11_14];
                            this.Y.add((Object)var12_15);
                        }
                        this.t = true;
                        this.u = true;
                        this.ad = true;
                        this.v = true;
lbl57: // 2 sources:
                        var14_16 = IronLog.API;
                        var15_17 = new StringBuilder("init(appKey:");
                        var15_17.append(var2_2);
                        var15_17.append(")");
                        var14_16.info(var15_17.toString());
                        var18_18 = new com.ironsource.d.a();
                        if (var2_2 == null) break block33;
                        if (!z.a(var2_2, 5, 10)) break block34;
                        if (z.p(var2_2)) break block35;
                        var19_19 = ErrorBuilder.buildInvalidCredentialsError("appKey", var2_2, "should contain only english characters and numbers");
                        break block36;
                    }
                    var19_19 = ErrorBuilder.buildInvalidCredentialsError("appKey", var2_2, "length should be between 5-10 characters");
                    break block36;
                }
                var19_19 = new IronSourceError(506, "Init Fail - appKey is missing");
            }
            var18_18.a(var19_19);
        }
        if (var18_18.a()) {
            this.g = var2_2;
        }
        if ((var20_20 = z.a(var1_1, this.g)) != null) {
            var21_21 = var20_20.c.f().f();
            com.ironsource.environment.g.a((boolean)var21_21.a());
            com.ironsource.environment.g.c((boolean)var21_21.b());
            com.ironsource.environment.g.a((int)var21_21.c());
        }
        ContextProvider.getInstance().updateAppContext(var1_1.getApplicationContext());
        var25_22 = var1_1.getApplicationContext();
        var26_23 = TimeUnit.HOURS;
        com.ironsource.environment.h.a((Context)var25_22, (long)var26_23.toMillis((long)com.ironsource.environment.g.d()));
        com.ironsource.environment.c.e.a("medv", IronSourceUtils.getSDKVersion());
        this.N.a(com.ironsource.c.a.a());
        this.N.a(IronSourceUtils.isGooglePlayInstalled(var1_1));
        var28_24 = ContextProvider.getInstance().getApplicationContext();
        var29_25 = IronSourceUtils.isInitResponseCached(var28_24);
        var30_26 = IronSourceUtils.getFirstSessionTimestamp(var28_24);
        if (!var29_25 && var30_26 == -1L) {
            var44_27 = System.currentTimeMillis();
            var46_28 = IronLog.INTERNAL;
            var47_29 = new StringBuilder("get first session timestamp = ");
            var47_29.append(var44_27);
            var46_28.verbose(var47_29.toString());
            IronSourceUtils.saveFirstSessionTimestamp(var28_24, var44_27);
        }
        if ((var32_30 = com.ironsource.mediationsdk.d.c.a().c()).containsKey((Object)"is_deviceid_optout") && !TextUtils.isEmpty((CharSequence)(var41_31 = (String)((List)var32_30.get((Object)"is_deviceid_optout")).get(0)))) {
            var42_32 = MetaDataUtils.getMetaDataBooleanValue(var41_31) == false;
            com.ironsource.environment.g.b((boolean)var42_32);
        }
        if ((var33_33 = this.T) != null && var33_33.compareAndSet(false, true)) {
            j.a().a((Runnable)new com.ironsource.mediationsdk.utils.f(var1_1));
            com.ironsource.mediationsdk.events.e.d().a(var1_1, this.p);
            com.ironsource.mediationsdk.events.i.d().a(var1_1, this.p);
            com.ironsource.mediationsdk.events.h.x.a(var1_1, this.p);
        }
        if (this.g == null) {
            E.a().a(E.a.c);
            if (this.Y.contains((Object)IronSource.AD_UNIT.REWARDED_VIDEO)) {
                P.a().a(false, null);
            }
            if (this.Y.contains((Object)IronSource.AD_UNIT.OFFERWALL)) {
                this.d.a(false, var18_18.b());
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, var18_18.b().toString(), 1);
            // MONITOREXIT : var54_6
            return;
        }
        com.ironsource.environment.c.e.a(var1_1);
        com.ironsource.environment.c.e.a("apky", this.g);
        com.ironsource.environment.c.e.a("sid", this.m);
        com.ironsource.environment.c.e.a("plugin", ConfigFile.getConfigFile().getPluginType());
        if (!this.aa) break block27;
        var34_34 = IronSourceUtils.getMediationAdditionalData(var3_3);
        if (var5_5 == null) ** break block28
        for (IronSource.AD_UNIT var37_37 : var5_5) {
            try {
                var34_34.put(var37_37.toString(), true);
            }
            catch (Exception v0) {}
        }
        {
            block27 : {
                
                this.q = var40_38 = 1 + this.q;
                z.a(var7_7, var3_3, var40_38, var34_34);
                this.aa = false;
            }
            E.a().a(this);
            E.a().a(this.M);
            E.a().a(var1_1, var2_2, this.h);
            // MONITOREXIT : var54_6
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final /* varargs */ void a(Context var1_1, String var2_2, IronSource.AD_UNIT ... var3_3) {
        block29 : {
            var20_4 = this;
            // MONITORENTER : var20_4
            var4_5 = new ArrayList();
            if (var3_3 != null && var3_3.length != 0) {
                var9_6 = var3_3.length;
                var10_7 = 0;
                break block29;
            }
            if (this.t) {
                this.a(IronSource.AD_UNIT.REWARDED_VIDEO);
            } else {
                this.r = true;
                var4_5.add((Object)IronSource.AD_UNIT.REWARDED_VIDEO);
            }
            if (this.u) {
                this.a(IronSource.AD_UNIT.INTERSTITIAL);
            } else {
                this.s = true;
                var4_5.add((Object)IronSource.AD_UNIT.INTERSTITIAL);
            }
            if (this.ad) {
                this.a(IronSource.AD_UNIT.BANNER);
            } else {
                this.ac = true;
                var4_5.add((Object)IronSource.AD_UNIT.BANNER);
            }
            do {
                if (var1_1 != null) {
                    if (var1_1 instanceof Activity) {
                        z.c((Activity)var1_1);
                    }
                    ContextProvider.getInstance().updateAppContext(var1_1.getApplicationContext());
                }
                if (!var4_5.isEmpty()) {
                    this.a(var1_1, var2_2, true, null, (IronSource.AD_UNIT[])var4_5.toArray((Object[])new IronSource.AD_UNIT[var4_5.size()]));
                }
                // MONITOREXIT : var20_4
                return;
                break;
            } while (true);
        }
        do {
            if (var10_7 >= var9_6) ** continue;
            var11_10 = var3_3[var10_7];
            if (var11_10.equals((Object)IronSource.AD_UNIT.OFFERWALL)) {
                var15_11 = this.c;
                var16_8 = IronSourceLogger.IronSourceTag.API;
                var17_9 = new StringBuilder();
                var17_9.append((Object)var11_10);
                var17_9.append(" ad unit cannot be initialized in demand only mode");
                var15_11.log(var16_8, var17_9.toString(), 3);
            } else {
                if (var11_10.equals((Object)IronSource.AD_UNIT.INTERSTITIAL)) {
                    if (this.u) {
                        this.a(var11_10);
                    } else {
                        this.s = true;
                        if (!var4_5.contains((Object)var11_10)) {
                            var4_5.add((Object)var11_10);
                        }
                    }
                }
                if (var11_10.equals((Object)IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    if (this.t) {
                        this.a(var11_10);
                    } else {
                        this.r = true;
                        if (!var4_5.contains((Object)var11_10)) {
                            var4_5.add((Object)var11_10);
                        }
                    }
                }
                if (var11_10.equals((Object)IronSource.AD_UNIT.BANNER)) {
                    if (this.ad) {
                        this.a(var11_10);
                    } else {
                        this.ac = true;
                        if (!var4_5.contains((Object)var11_10)) {
                            var4_5.add((Object)var11_10);
                        }
                    }
                }
            }
            ++var10_7;
        } while (true);
    }

    final void a(AbstractAdapter abstractAdapter) {
        z z2 = this;
        synchronized (z2) {
            this.S = abstractAdapter;
            return;
        }
    }

    public final void a(IronSourceBannerLayout ironSourceBannerLayout, String string) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("placementName = ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        if (this.ac) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            q.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
            return;
        }
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            if (!this.ad) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
                q.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
                return;
            }
            if (ironSourceBannerLayout.getSize().getDescription().equals((Object)"CUSTOM") && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
                q.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
                return;
            }
            E.a a2 = E.a().b();
            if (a2 == E.a.c) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
                return;
            }
            if (a2 == E.a.b) {
                if (E.a().c()) {
                    this.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                    q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(601, "Init() had failed"));
                    return;
                }
                this.af = ironSourceBannerLayout;
                this.ae = Boolean.TRUE;
                this.ag = string;
                return;
            }
            if (!this.F()) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
                q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(615, "the server response does not contain banner data"));
                return;
            }
            I i2 = this.z;
            if (i2 == null && this.C == null) {
                this.af = ironSourceBannerLayout;
                this.ae = Boolean.TRUE;
                this.ag = string;
                return;
            }
            if (this.I) {
                this.C.a(ironSourceBannerLayout, new Placement((BasePlacement)this.r(string)));
                return;
            }
            i2.a(ironSourceBannerLayout, this.r(string));
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder("loadBanner can't be called - ");
        String string2 = ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed";
        stringBuilder2.append(string2);
        String string3 = stringBuilder2.toString();
        this.c.log(IronSourceLogger.IronSourceTag.API, string3, 3);
        q.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(string3));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(LevelPlayRewardedVideoManualListener var1_1) {
        block6 : {
            var5_2 = this;
            // MONITORENTER : var5_2
            if (var1_1 != null) ** GOTO lbl7
            IronLog.API.info("RVListener is null");
            break block6;
lbl7: // 1 sources:
            IronLog.API.info();
        }
        if (!this.t) {
            if (var1_1 == null) {
                this.D = false;
                var3_3 = IronLog.API;
                var4_4 = "Disabling rewarded video manual mode";
            } else {
                this.D = true;
                var3_3 = IronLog.API;
                var4_4 = "Enabling rewarded video manual mode";
            }
            var3_3.info(var4_4);
        }
        P.a().b = var1_1;
        // MONITOREXIT : var5_2
        return;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(RewardedVideoManualListener var1_1) {
        block6 : {
            var5_2 = this;
            // MONITORENTER : var5_2
            if (var1_1 != null) ** GOTO lbl7
            IronLog.API.info("RVListener is null");
            break block6;
lbl7: // 1 sources:
            IronLog.API.info();
        }
        if (!this.t) {
            if (var1_1 == null) {
                this.D = false;
                var3_3 = IronLog.API;
                var4_4 = "Disabling rewarded video manual mode";
            } else {
                this.D = true;
                var3_3 = IronLog.API;
                var4_4 = "Enabling rewarded video manual mode";
            }
            var3_3.info(var4_4);
        }
        this.d.a = var1_1;
        P.a().a = var1_1;
        // MONITOREXIT : var5_2
        return;
    }

    public final void a(String string) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.c;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            StringBuilder stringBuilder = new StringBuilder("onInitFailed(reason:");
            stringBuilder.append(string);
            stringBuilder.append(")");
            ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.d != null) {
                Iterator iterator = this.Y.iterator();
                while (iterator.hasNext()) {
                    this.a((IronSource.AD_UNIT)((Object)iterator.next()), true);
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void a(String string, List<String> list) {
        IronLog ironLog = IronLog.API;
        StringBuilder stringBuilder = new StringBuilder("key = ");
        stringBuilder.append(string);
        stringBuilder.append(", values = ");
        stringBuilder.append(list.toString());
        ironLog.verbose(stringBuilder.toString());
        String string2 = MetaDataUtils.checkMetaDataKeyValidity(string);
        String string3 = MetaDataUtils.checkMetaDataValueValidity(list);
        if (string2.length() > 0) {
            IronLog.API.verbose(string2);
            return;
        }
        if (string3.length() > 0) {
            IronLog.API.verbose(string3);
            return;
        }
        MetaData metaData = MetaDataUtils.formatMetaData(string, list);
        String string4 = metaData.getMetaDataKey();
        List<String> list2 = metaData.getMetaDataValue();
        if (MetaDataUtils.isMediationOnlyKey(string4)) {
            if (E.a().b() == E.a.d && MetaDataUtils.isMediationKeysBeforeInit(string4)) {
                IronLog ironLog2 = IronLog.API;
                StringBuilder stringBuilder2 = new StringBuilder("setMetaData with key = ");
                stringBuilder2.append(string4);
                stringBuilder2.append(" must to be called before init");
                ironLog2.error(stringBuilder2.toString());
            } else {
                com.ironsource.mediationsdk.d.c.a().a(string4, list2);
            }
        } else {
            com.ironsource.mediationsdk.c.a().a(string4, list2);
        }
        try {
            ConcurrentHashMap<String, List<String>> concurrentHashMap = com.ironsource.mediationsdk.c.a().d;
            concurrentHashMap.putAll(com.ironsource.mediationsdk.d.c.a().c());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                jSONObject.put((String)entry.getKey(), entry.getValue());
            }
            com.ironsource.environment.c.e.a("md", (Object)jSONObject);
        }
        catch (JSONException jSONException) {
            IronLog ironLog3 = IronLog.INTERNAL;
            StringBuilder stringBuilder3 = new StringBuilder("got the following error ");
            stringBuilder3.append(jSONException.getMessage());
            ironLog3.error(stringBuilder3.toString());
            jSONException.printStackTrace();
        }
        JSONObject jSONObject = IronSourceUtils.getJsonForMetaData(string, list, list2);
        int n2 = E.a().b() == E.a.d ? 51 : 50;
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
        com.ironsource.mediationsdk.events.i.d().a(a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(List<IronSource.AD_UNIT> list, boolean bl, com.ironsource.mediationsdk.model.f f2) {
        block13 : {
            boolean bl2;
            block14 : {
                IronSource.AD_UNIT[] arraD_UNIT;
                int n2;
                int n3;
                IronLog.INTERNAL.verbose();
                try {
                    this.e.d = f2.f().a().c();
                    this.X = list;
                    this.l = bl2 = true;
                    this.c.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", (int)bl2);
                    IronSourceUtils.sendAutomationLog("init success");
                    if (bl) {
                        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
                        try {
                            jSONObject.put("revived", bl2);
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                        }
                        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(114, jSONObject);
                        com.ironsource.mediationsdk.events.i.d().a(a2);
                    }
                    com.ironsource.mediationsdk.events.e.d().b();
                    com.ironsource.mediationsdk.events.i.d().b();
                    com.ironsource.mediationsdk.c c2 = com.ironsource.mediationsdk.c.a();
                    String string = this.g;
                    String string2 = this.h;
                    c2.b = string;
                    c2.c = string2;
                    arraD_UNIT = IronSource.AD_UNIT.values();
                    n2 = arraD_UNIT.length;
                    n3 = 0;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
                do {
                    if (n3 < n2) {
                        IronSource.AD_UNIT aD_UNIT = arraD_UNIT[n3];
                        if (this.Y.contains((Object)aD_UNIT)) {
                            if (list.contains((Object)aD_UNIT)) {
                                this.b(aD_UNIT);
                            } else {
                                this.a(aD_UNIT, false);
                            }
                        }
                    } else {
                        if (!z.H()) break block13;
                        if (this.P != null || !this.f.c.h().a() || !AdQualityBridge.adQualityAvailable()) break;
                        break block14;
                    }
                    ++n3;
                } while (true);
                bl2 = false;
            }
            if (bl2) {
                AdQualityBridge adQualityBridge;
                this.P = adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), this.g, this.h, this.f.c.f().a().b());
                IronSourceSegment ironSourceSegment = this.p;
                if (ironSourceSegment != null) {
                    adQualityBridge.setSegment(ironSourceSegment);
                }
            }
        }
        this.G();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final AbstractAdapter b(String string) {
        z z2 = this;
        synchronized (z2) {
            try {
                try {
                    AbstractAdapter abstractAdapter = this.S;
                    if (abstractAdapter == null) return null;
                    if (!abstractAdapter.getProviderName().equals((Object)string)) return null;
                    return this.S;
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = this.c;
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("getOfferwallAdapter exception: ");
                    stringBuilder.append((Object)exception);
                    ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
                }
                return null;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    public final com.ironsource.mediationsdk.adunit.c.g b() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> list = this.a((ArrayList<String>)this.f.a.d);
        if (list.size() > 0) {
            com.ironsource.mediationsdk.adunit.c.g g2 = new com.ironsource.mediationsdk.adunit.c.g(list, this.f.c.e(), IronSourceUtils.getUserIdForNetworks(), com.ironsource.mediationsdk.d.c.a(), this.p, this.f.d());
            return g2;
        }
        JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"errorCode", 1010};
        arrobject[0] = arrobject2;
        z.a(jSONObject, arrobject);
        z.b(84314, jSONObject);
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String b(Context context) {
        String string;
        z.a(83005, null);
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            return null;
        }
        E.a a2 = E.a().b();
        if (a2 == E.a.a) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            z.a(83006, null);
            return null;
        }
        if (a2 == E.a.c) {
            IronLog.API.error("bidding data cannot be retrieved, SDK failed to initialize");
            z.a(83006, null);
            return null;
        }
        try {
            com.ironsource.mediationsdk.utils.n n2;
            k k2 = this.f;
            if (k2 == null) {
                k2 = w.a((Context)context);
            }
            if (a2 == E.a.a) {
                com.ironsource.environment.c.e.a(context);
                com.ironsource.environment.c.e.a("medv", IronSourceUtils.getSDKVersion());
                com.ironsource.environment.c.e.a("sid", this.m);
                com.ironsource.environment.c.e.a("plugin", ConfigFile.getConfigFile().getPluginType());
                this.N.a(com.ironsource.c.a.a());
                this.N.a(IronSourceUtils.isGooglePlayInstalled(context));
            }
            if (a2 != E.a.d) {
                E.a().a(k2);
                if (k2 != null) {
                    E.a().a(context, k2);
                }
            }
            if (k2 != null && k2.b()) {
                n2 = k2.c.f().c();
                if (!n2.d) {
                    n2.b = k2.b.a("IronSource");
                }
            } else {
                n2 = new com.ironsource.mediationsdk.utils.n();
            }
            JSONObject jSONObject = W.a(context, n2);
            com.ironsource.mediationsdk.e.a().a(jSONObject, true);
            string = n2.e ? IronSourceAES.compressAndEncrypt(jSONObject.toString()) : IronSourceAES.encrypt(jSONObject.toString());
        }
        catch (Throwable throwable) {
            z.a(83007, null);
            IronLog ironLog = IronLog.API;
            StringBuilder stringBuilder = new StringBuilder("got error during token creation: ");
            stringBuilder.append(throwable.getMessage());
            ironLog.error(stringBuilder.toString());
            string = null;
        }
        if (string == null) {
            z.a(83006, null);
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(Activity activity) {
        this.c.log(IronSourceLogger.IronSourceTag.API, "showInterstitial()", 1);
        try {
            if (this.s) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                u.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), null);
                return;
            }
            if (!this.C()) {
                u.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), null);
                return;
            }
            InterstitialPlacement interstitialPlacement = this.B();
            if (interstitialPlacement != null) {
                this.b(activity, interstitialPlacement.getPlacementName());
                return;
            }
            u.a().a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), null);
            return;
        }
        catch (Exception exception) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", exception);
            u.a().a(new IronSourceError(510, exception.getMessage()), null);
            return;
        }
    }

    public final void b(Activity activity, String string) {
        StringBuilder stringBuilder = new StringBuilder("showInterstitial(");
        stringBuilder.append(string);
        stringBuilder.append(")");
        String string2 = stringBuilder.toString();
        this.c.log(IronSourceLogger.IronSourceTag.API, string2, 1);
        try {
            if (this.s) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                u.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), null);
                return;
            }
            if (!this.C()) {
                u.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), null);
                return;
            }
            this.e(activity, string);
            return;
        }
        catch (Exception exception) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, string2, exception);
            u.a().a(new IronSourceError(510, exception.getMessage()), null);
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void b(Activity var1_1, String var2_2, String var3_3) {
        var19_4 = this;
        // MONITORENTER : var19_4
        var5_5 = this.c;
        var6_6 = IronSourceLogger.IronSourceTag.API;
        var7_7 = new StringBuilder("loadISDemandOnlyRewardedVideo() instanceId=");
        var7_7.append(var2_2);
        var5_5.log(var6_6, var7_7.toString(), 1);
        if (!this.t) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "initISDemandOnly() must be called before loadISDemandOnlyRewardedVideo()", 3);
            r.a().a(var2_2, new IronSourceError(508, "initISDemandOnly() must be called before loadISDemandOnlyRewardedVideo()"));
            // MONITOREXIT : var19_4
            return;
        }
        if (!this.r) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded video was initialized in mediation mode", 3);
            r.a().a(var2_2, new IronSourceError(508, "Rewarded video was initialized in mediation mode"));
            // MONITOREXIT : var19_4
            return;
        }
        if (var1_1 != null) {
            z.c(var1_1);
        } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            var10_8 = var3_3 != null;
            z.a(81321, IronSourceUtils.getMediationAdditionalData(true, var10_8, 1));
            this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded video was initialized and loaded without Activity", 3);
            r.a().a(var2_2, new IronSourceError(1060, "Rewarded video was initialized and loaded without Activity"));
            // MONITOREXIT : var19_4
            return;
        }
        var11_9 = E.a().b();
        if (var11_9 == E.a.c) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            r.a().a(var2_2, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
            // MONITOREXIT : var19_4
            return;
        }
        if (var11_9 != E.a.b) ** GOTO lbl-1000
        if (E.a().c()) {
            this.c.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            r.a().a(var2_2, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
            // MONITOREXIT : var19_4
            return;
        }
        var20_11 = var16_10 = this.al;
        // MONITORENTER : var20_11
        this.al.add((Object)var2_2);
        // MONITOREXIT : var20_11
        if (var3_3 == null) ** GOTO lbl48
        z.a(83002, IronSourceUtils.getMediationAdditionalData(true, true, this.J));
lbl48: // 2 sources:
        // MONITOREXIT : var19_4
        return;
lbl-1000: // 1 sources:
        {
            if (!this.e()) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "No rewarded video configurations found", 3);
                r.a().a(var2_2, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", "Rewarded Video"));
                // MONITOREXIT : var19_4
                return;
            }
            var21_13 = var12_12 = this.al;
            // MONITORENTER : var21_13
        }
        var14_14 = this.am;
        if (var14_14 == null) {
            this.al.add((Object)var2_2);
            if (var3_3 != null) {
                z.a(83002, IronSourceUtils.getMediationAdditionalData(true, true, this.J));
            }
            // MONITOREXIT : var21_13
            // MONITOREXIT : var19_4
            return;
        }
        // MONITOREXIT : var21_13
        if (var3_3 != null) ** GOTO lbl70
        try {
            var14_14.a(var2_2, null, false);
            return;
lbl70: // 1 sources:
            var14_14.a(var2_2, var3_3, true);
            // MONITOREXIT : var19_4
            return;
        }
        catch (Throwable var9_15) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, "loadISDemandOnlyRewardedVideo", var9_15);
            r.a().a(var2_2, new IronSourceError(510, var9_15.getMessage()));
        }
    }

    public final void b(boolean bl) {
        this.w = bl;
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("setConsent : ");
        stringBuilder.append(bl);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        com.ironsource.mediationsdk.c.a().a(bl);
        if (this.S != null) {
            IronSourceLoggerManager ironSourceLoggerManager2 = this.c;
            IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.ADAPTER_API;
            StringBuilder stringBuilder2 = new StringBuilder("Offerwall | setConsent(consent:");
            stringBuilder2.append(bl);
            stringBuilder2.append(")");
            ironSourceLoggerManager2.log(ironSourceTag2, stringBuilder2.toString(), 1);
            this.S.setConsent(bl);
        }
        int n2 = 40;
        if (!bl) {
            n2 = 41;
        }
        com.ironsource.environment.c.e.a("cnst", bl);
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, IronSourceUtils.getMediationAdditionalData(false));
        com.ironsource.mediationsdk.events.i.d().a(a2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void c() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        ConcurrentHashMap<String, p.c> concurrentHashMap;
        ConcurrentHashMap<String, p.b> concurrentHashMap2;
        if (this.ae.booleanValue()) {
            this.ae = Boolean.FALSE;
            q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(603, "init() had failed"));
            this.af = null;
            this.ag = null;
        }
        if (this.H) {
            this.H = false;
            q.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.E) {
            this.E = false;
            q.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
        }
        ConcurrentHashMap<String, p.c> concurrentHashMap3 = concurrentHashMap = this.aj;
        // MONITORENTER : concurrentHashMap3
        Iterator iterator = this.aj.values().iterator();
        while (iterator.hasNext()) {
            String string = ((p.c)iterator.next()).a();
            ((ISDemandOnlyInterstitialListener)this.Q.a(string)).onInterstitialAdLoadFailed(string, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        this.aj.clear();
        // MONITOREXIT : concurrentHashMap3
        CopyOnWriteArraySet<String> copyOnWriteArraySet2 = copyOnWriteArraySet = this.al;
        for (String string : this.al) {
            r.a().a(string, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
        }
        this.al.clear();
        // MONITOREXIT : copyOnWriteArraySet2
        ConcurrentHashMap<String, p.b> concurrentHashMap4 = concurrentHashMap2 = this.ak;
        // MONITORENTER : concurrentHashMap4
        Iterator iterator2 = this.ak.values().iterator();
        do {
            if (!iterator2.hasNext()) {
                this.ak.clear();
                // MONITOREXIT : concurrentHashMap4
                return;
            }
            p.b b2 = (p.b)iterator2.next();
            ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = b2.c();
            if (iSDemandOnlyBannerLayout == null) continue;
            iSDemandOnlyBannerLayout.getListener().a(b2.a(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
        } while (true);
        finally {
            // MONITORENTER : copyOnWriteArraySet2
        }
    }

    public final void c(Activity activity, String string) {
        z z2 = this;
        synchronized (z2) {
            this.a(activity, new p.c(string), (ISDemandOnlyInterstitialListener)this.Q.a(string));
            return;
        }
    }

    public final void c(Activity activity, String string, String string2) {
        z z2 = this;
        synchronized (z2) {
            p.c c2 = new p.c(string);
            c2.a(string2);
            c2.a(true);
            this.a(activity, c2, (ISDemandOnlyInterstitialListener)this.Q.a(string));
            return;
        }
    }

    public final boolean c(String string) {
        com.ironsource.d.a a2;
        block4 : {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.a);
                stringBuilder.append(":setDynamicUserId(dynamicUserId:");
                stringBuilder.append(string);
                stringBuilder.append(")");
                String string2 = stringBuilder.toString();
                this.c.log(IronSourceLogger.IronSourceTag.API, string2, 1);
                a2 = new com.ironsource.d.a();
                if (!z.a(string, 1, 128)) {
                    a2.a(ErrorBuilder.buildInvalidKeyValueError("dynamicUserId", "SupersonicAds", "dynamicUserId is invalid, should be between 1-128 chars in length."));
                }
                if (!a2.a()) break block4;
                this.i = string;
                com.ironsource.environment.c.a a3 = new com.ironsource.environment.c.a(52, IronSourceUtils.getJsonForUserId(true));
                com.ironsource.mediationsdk.events.i.d().a(a3);
                return true;
            }
            catch (Exception exception) {
                IronSourceLoggerManager ironSourceLoggerManager = this.c;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.a);
                stringBuilder.append(":setDynamicUserId(dynamicUserId:");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                return false;
            }
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, a2.b().toString(), 2);
        return false;
    }

    public final void d(String string) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append(":setMediationType(mediationType:");
            stringBuilder.append(string);
            stringBuilder.append(")");
            String string2 = stringBuilder.toString();
            this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, string2, 1);
            if (z.a(string, 1, 64) && z.p(string)) {
                this.k = string;
                com.ironsource.environment.c.e.a("mt", string);
                return;
            }
            this.c.log(IronSourceLogger.IronSourceTag.INTERNAL, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            return;
        }
        catch (Exception exception) {
            IronSourceLoggerManager ironSourceLoggerManager = this.c;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append(":setMediationType(mediationType:");
            stringBuilder.append(string);
            stringBuilder.append(")");
            ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean d() {
        Throwable throwable;
        boolean bl;
        block6 : {
            boolean bl2;
            block7 : {
                block5 : {
                    try {
                        com.ironsource.mediationsdk.adunit.c.h h2;
                        t t2;
                        boolean bl3;
                        if (this.r) {
                            this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead", 3);
                            return false;
                        }
                        if (!(!this.D && !this.F ? (t2 = this.x) != null && t2.b() : (h2 = this.B) != null && (bl3 = h2.g()))) break block5;
                    }
                    catch (Throwable throwable2) {
                        bl = false;
                        break block6;
                    }
                    bl2 = true;
                    break block7;
                }
                bl2 = false;
            }
            try {
                JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false);
                Object[][] arrobject = new Object[1][];
                Object[] arrobject2 = new Object[]{"programmatic", this.J};
                arrobject[0] = arrobject2;
                z.a(jSONObject, arrobject);
                int n2 = bl2 ? 1101 : 1102;
                com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
                com.ironsource.mediationsdk.events.i.d().a(a2);
                IronSourceLoggerManager ironSourceLoggerManager = this.c;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder("isRewardedVideoAvailable():");
                stringBuilder.append(bl2);
                ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
                return bl2;
            }
            catch (Throwable throwable3) {
                bl = bl2;
                throwable = throwable3;
            }
        }
        IronSourceLoggerManager ironSourceLoggerManager = this.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("isRewardedVideoAvailable():");
        stringBuilder.append(bl);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        this.c.logException(IronSourceLogger.IronSourceTag.API, "isRewardedVideoAvailable()", throwable);
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void e(String string) {
        z z2 = this;
        synchronized (z2) {
            h h2;
            block10 : {
                IronSourceLoggerManager ironSourceLoggerManager = this.c;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder("showISDemandOnlyRewardedVideo() instanceId=");
                stringBuilder.append(string);
                ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
                try {
                    if (!this.r) {
                        this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead", 3);
                        r.a().b(string, new IronSourceError(508, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
                        return;
                    }
                    h2 = this.am;
                    if (h2 != null) break block10;
                }
                catch (Exception exception) {
                    this.c.logException(IronSourceLogger.IronSourceTag.API, "showISDemandOnlyRewardedVideo", exception);
                    r.a().b(string, new IronSourceError(510, exception.getMessage()));
                    return;
                }
                this.c.log(IronSourceLogger.IronSourceTag.API, "Rewarded video was not initiated", 3);
                r.a().b(string, new IronSourceError(508, "Rewarded video was not initiated"));
                return;
            }
            if (!h2.a.containsKey((Object)string)) {
                h.a((int)1500, (String)string);
                IronSourceError ironSourceError = ErrorBuilder.buildNonExistentInstanceError("Rewarded Video");
                r.a().b(string, ironSourceError);
                return;
            }
            i i2 = (i)h2.a.get((Object)string);
            h2.a(1201, i2);
            i2.a();
            return;
        }
    }

    boolean e() {
        return this.z() && this.A();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean f() {
        Throwable throwable;
        boolean bl;
        block6 : {
            boolean bl2;
            block7 : {
                block5 : {
                    try {
                        L l2;
                        com.ironsource.mediationsdk.adunit.c.f f2;
                        boolean bl3;
                        if (this.s) {
                            this.c.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead", 3);
                            return false;
                        }
                        if (!(this.G ? (f2 = this.A) != null && f2.g() : (l2 = this.y) != null && (bl3 = l2.e()))) break block5;
                    }
                    catch (Throwable throwable2) {
                        bl = false;
                        break block6;
                    }
                    bl2 = true;
                    break block7;
                }
                bl2 = false;
            }
            try {
                JSONObject jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
                int n2 = bl2 ? 2101 : 2102;
                com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
                com.ironsource.mediationsdk.events.e.d().a(a2);
                IronSourceLoggerManager ironSourceLoggerManager = this.c;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                StringBuilder stringBuilder = new StringBuilder("isInterstitialReady():");
                stringBuilder.append(bl2);
                ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
                return bl2;
            }
            catch (Throwable throwable3) {
                bl = bl2;
                throwable = throwable3;
            }
        }
        IronSourceLoggerManager ironSourceLoggerManager = this.c;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        StringBuilder stringBuilder = new StringBuilder("isInterstitialReady():");
        stringBuilder.append(bl);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 1);
        this.c.logException(IronSourceLogger.IronSourceTag.API, "isInterstitialReady()", throwable);
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean f(String string) {
        z z2 = this;
        synchronized (z2) {
            i i2;
            block6 : {
                h h2 = this.am;
                if (h2 == null) return false;
                if (!h2.a.containsKey((Object)string)) {
                    h.a((int)1500, (String)string);
                    return false;
                }
                i2 = (i)h2.a.get((Object)string);
                if (!i2.c()) break block6;
                h.a((int)1210, (i)i2, null);
                return true;
            }
            h.a((int)1211, (i)i2, null);
            return false;
        }
    }

    boolean g() {
        return this.C() && this.D();
    }

    public final boolean g(String string) {
        z z2 = this;
        synchronized (z2) {
            block7 : {
                boolean bl;
                block9 : {
                    g g2;
                    block8 : {
                        f f2 = this.K;
                        if (f2 == null) break block7;
                        g2 = (g)f2.b.get((Object)string);
                        if (g2 != null) break block8;
                        f2.a.a(2500, string);
                        bl = false;
                        break block9;
                    }
                    bl = g2.d();
                }
                if (bl) {
                    return true;
                }
            }
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h(String string) {
        StringBuilder stringBuilder = new StringBuilder("showOfferwall(");
        stringBuilder.append(string);
        stringBuilder.append(")");
        String string2 = stringBuilder.toString();
        this.c.log(IronSourceLogger.IronSourceTag.API, string2, 1);
        try {
            if (!this.h()) {
                this.d.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", "Offerwall"));
                return;
            }
            l l2 = this.f.c.c().a(string);
            if (l2 == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 3);
                l2 = this.f.c.c().a();
                if (l2 == null) {
                    this.c.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found, please make sure you are using the right placements.", 3);
                    return;
                }
            }
            this.b.a(l2.getPlacementName());
            return;
        }
        catch (Exception exception) {
            this.c.logException(IronSourceLogger.IronSourceTag.API, string2, exception);
            this.d.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", "Offerwall"));
            return;
        }
    }

    boolean h() {
        k k2 = this.f;
        return k2 != null && k2.c != null && this.f.c.c() != null;
    }

    /*
     * Exception decompiling
     */
    public final InterstitialPlacement i(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : ALOAD_2 : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public final boolean i() {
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

    /*
     * Exception decompiling
     */
    public final Placement j(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : ALOAD_2 : trying to set 1 previously set to 0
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

    public boolean j() {
        k k2 = this.f;
        return k2 != null && k2.c != null && this.f.c.e() != null;
    }

    final boolean k() {
        return this.r || this.s || this.ac;
        {
        }
    }

    final boolean k(String string) {
        if (this.s) {
            return false;
        }
        int n2 = this.q(string);
        int n3 = j.a.d;
        boolean bl = false;
        if (n2 != n3) {
            bl = true;
        }
        if (bl) {
            JSONObject jSONObject;
            jSONObject = IronSourceUtils.getMediationAdditionalData(this.s, true, 1);
            try {
                jSONObject.put("placement", (Object)string);
                jSONObject.put("programmatic", 1);
            }
            catch (Exception exception) {}
            com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(2103, jSONObject);
            com.ironsource.mediationsdk.events.e.d().a(a2);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final boolean l(String string) {
        if (!this.E()) {
            return false;
        }
        com.ironsource.mediationsdk.model.e e2 = null;
        try {
            e2 = this.f.c.d().a(string);
            if (e2 == null && (e2 = this.f.c.d().a()) == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (e2 == null) {
            return false;
        }
        return com.ironsource.mediationsdk.utils.j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)e2.getPlacementName());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    int m(String string) {
        k k2 = this.f;
        if (k2 == null) return j.a.d;
        if (k2.c == null) return j.a.d;
        if (this.f.c.a() == null) {
            return j.a.d;
        }
        Placement placement = null;
        try {
            placement = this.n(string);
            if (placement == null && (placement = this.y()) == null) {
                this.c.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (placement != null) return com.ironsource.mediationsdk.utils.j.b((Context)ContextProvider.getInstance().getApplicationContext(), (Placement)placement);
        return j.a.d;
    }

    public static interface a {
        public void a(String var1);
    }

    static final class b {
        static volatile z a = new z(0);
    }

}

