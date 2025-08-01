/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.os.AsyncTask
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.lifecycle.a.a
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.h$a
 *  com.ironsource.mediationsdk.impressionData.ImpressionData
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.model.e
 *  com.ironsource.mediationsdk.utils.a
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Date
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Timer
 *  java.util.TimerTask
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.J;
import com.ironsource.mediationsdk.K;
import com.ironsource.mediationsdk.O;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.bidding.b;
import com.ironsource.mediationsdk.bidding.d;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.e;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.o;
import com.ironsource.mediationsdk.q;
import com.ironsource.mediationsdk.services.IMediationServiceEditor;
import com.ironsource.mediationsdk.services.IMediationServiceProvider;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.c;
import com.ironsource.mediationsdk.utils.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class I
extends o
implements J,
d {
    private final Object A = new Object();
    private com.ironsource.mediationsdk.utils.d B;
    private boolean C = false;
    private final long D;
    private final Runnable E;
    com.ironsource.mediationsdk.events.d d;
    com.ironsource.lifecycle.a.a e;
    IronSourceBannerLayout f;
    e g;
    K h;
    int i;
    final ConcurrentHashMap<String, K> j;
    h k;
    ConcurrentHashMap<String, h.a> l;
    long m;
    final boolean n;
    private final com.ironsource.mediationsdk.services.a o;
    private final a.a p;
    private a q = a.a;
    private int r;
    private CopyOnWriteArrayList<K> s;
    private String t;
    private JSONObject u;
    private String v = "";
    private int w;
    private f x;
    private com.ironsource.mediationsdk.adunit.a.a y;
    private ConcurrentHashMap<String, com.ironsource.mediationsdk.adunit.a.a> z;

    private I(IMediationServiceProvider iMediationServiceProvider, IMediationServiceEditor iMediationServiceEditor, List<NetworkSettings> list, com.ironsource.mediationsdk.events.d d2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        com.ironsource.mediationsdk.services.a a2;
        Runnable runnable;
        super(hashSet, ironSourceSegment);
        this.E = runnable = new Runnable(this){
            private /* synthetic */ I a;
            {
                this.a = i2;
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final void run() {
                try {
                    block6 : {
                        var5_1 = this.a.f;
                        if (var5_1 == null) {
                            IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                            var17_2 = this.a;
                            var18_3 = new Object[1][];
                            var19_4 = new Object[]{"errorCode", 622};
                            var18_3[0] = var19_4;
                            var17_2.a(3200, var18_3);
                            return;
                        }
                        var6_5 = this.a;
                        if (var6_5.f.isShown()) break block6;
                        var15_6 = IronLog.INTERNAL;
                        var16_7 = "banner or one of its parents are INVISIBLE or GONE";
                        ** GOTO lbl20
                    }
                    if (!var6_5.f.hasWindowFocus()) {
                        var15_6 = IronLog.INTERNAL;
                        var16_7 = "banner has no window focus";
lbl20: // 2 sources:
                        var15_6.verbose(var16_7);
                        var8_8 = false;
                    } else {
                        var7_9 = new Rect();
                        var8_8 = var6_5.f.getGlobalVisibleRect(var7_9);
                        var9_10 = IronLog.INTERNAL;
                        var10_11 = new StringBuilder("visible = ");
                        var10_11.append(var8_8);
                        var9_10.verbose(var10_11.toString());
                    }
                    if (var8_8) {
                        I.a(this.a);
                        return;
                    }
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    var12_12 = this.a;
                    var13_13 = new Object[1][];
                    var14_14 = new Object[]{"errorCode", 613};
                    var13_13[0] = var14_14;
                    I.a(var12_12, 3200, var13_13);
                    this.a.e.a(TimeUnit.SECONDS.toMillis((long)this.a.d.g()));
                    return;
                }
                catch (Throwable var1_15) {
                    var2_16 = this.a;
                    var3_17 = new Object[1][];
                    var4_18 = new Object[]{"reason", var1_15.getMessage()};
                    var3_17[0] = var4_18;
                    I.a(var2_16, 83513, var3_17);
                    return;
                }
            }
        };
        this.o = a2 = iMediationServiceProvider.getSessionDepthService();
        this.p = iMediationServiceEditor.getSessionDepthServiceEditor();
        long l2 = new Date().getTime();
        this.a(83312, new Object[][]{{"ext1", "Prog_BN"}});
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("isAuctionEnabled = ");
        stringBuilder.append(d2.c());
        ironLog.verbose(stringBuilder.toString());
        this.d = d2;
        this.j = new ConcurrentHashMap();
        this.s = new CopyOnWriteArrayList();
        this.z = new ConcurrentHashMap();
        this.l = new ConcurrentHashMap();
        this.i = a2.a(IronSource.AD_UNIT.BANNER);
        q.a().a(IronSource.AD_UNIT.BANNER, this.d.e());
        if (this.d.c()) {
            this.x = new f(IronSource.AD_UNIT.BANNER, this.d.h(), this);
        }
        this.k = new h(list, this.d.h().d);
        this.a(list, d2);
        this.m = new Date().getTime();
        this.a(a.b);
        this.n = d2.j();
        this.D = d2.k();
        this.e = new com.ironsource.lifecycle.a.a(runnable, com.ironsource.lifecycle.d.a(), new n());
        long l3 = new Date().getTime() - l2;
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"duration", l3};
        arrobject[0] = arrobject2;
        this.a(83313, arrobject);
    }

    public I(List<NetworkSettings> list, com.ironsource.mediationsdk.events.d d2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(MediationServices.getProvider(), MediationServices.getEditor(), list, d2, hashSet, ironSourceSegment);
    }

    /*
     * Enabled aggressive block sorting
     */
    private String a(List<com.ironsource.mediationsdk.adunit.a.a> list) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("waterfall.size() = ");
        stringBuilder.append(list.size());
        ironLog.verbose(stringBuilder.toString());
        this.s.clear();
        this.z.clear();
        this.l.clear();
        StringBuilder stringBuilder2 = new StringBuilder();
        int n2 = 0;
        do {
            int n3;
            int n4;
            if (n2 >= list.size()) {
                StringBuilder stringBuilder3 = new StringBuilder("updateWaterfall() - next waterfall is ");
                stringBuilder3.append(stringBuilder2.toString());
                String string2 = stringBuilder3.toString();
                IronLog.INTERNAL.verbose(string2);
                return stringBuilder2.toString();
            }
            com.ironsource.mediationsdk.adunit.a.a a2 = (com.ironsource.mediationsdk.adunit.a.a)list.get(n2);
            K k2 = (K)this.j.get((Object)a2.a());
            if (k2 != null) {
                AbstractAdapter abstractAdapter = com.ironsource.mediationsdk.c.a().a(k2.d.a);
                if (abstractAdapter != null) {
                    com.ironsource.mediationsdk.events.d d2 = this.d;
                    NetworkSettings networkSettings = k2.d.a;
                    int n5 = this.i;
                    String string3 = this.t;
                    JSONObject jSONObject = this.u;
                    int n6 = this.w;
                    String string4 = this.v;
                    boolean bl = this.d();
                    n4 = n2;
                    n3 = 1;
                    K k3 = new K(d2, this, networkSettings, abstractAdapter, n5, string3, jSONObject, n6, string4, bl);
                    k3.e = n3;
                    this.s.add((Object)k3);
                    this.z.put((Object)k3.n(), (Object)a2);
                    this.l.put((Object)a2.a(), (Object)h.a.a);
                } else {
                    n4 = n2;
                    n3 = 1;
                }
            } else {
                n4 = n2;
                n3 = 1;
                IronLog ironLog2 = IronLog.INTERNAL;
                StringBuilder stringBuilder4 = new StringBuilder("could not find matching smash for auction response item - item = ");
                stringBuilder4.append(a2.a());
                ironLog2.error(stringBuilder4.toString());
            }
            K k4 = (K)this.j.get((Object)a2.a());
            String string5 = "1";
            if (k4 != null ? k4.h() : !TextUtils.isEmpty((CharSequence)a2.b())) {
                string5 = "2";
            }
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(string5);
            stringBuilder5.append(a2.a());
            stringBuilder2.append(stringBuilder5.toString());
            int n7 = list.size() - n3;
            int n8 = n4;
            if (n8 != n7) {
                stringBuilder2.append(",");
            }
            n2 = n8 + 1;
        } while (true);
    }

    static /* synthetic */ void a(I i2) {
        IronLog.INTERNAL.verbose("");
        if (i2.a(a.h, a.c)) {
            i2.a(true);
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("wrong state = ");
        stringBuilder.append((Object)i2.q);
        ironLog.error(stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static /* synthetic */ void a(I var0, Map var1_1, List var2_2, StringBuilder var3_3, List var4_4) {
        if (j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)var0.k()) != false) return;
        var5_5 = var0.j.values().iterator();
        while (var5_5.hasNext() != false) {
            var6_7 = (K)var5_5.next();
            var7_8 = AdData.createAdDataForNetworkAdapter(var6_7.f, IronSource.AD_UNIT.BANNER, null, var0.f);
            if (!var6_7.h()) ** GOTO lbl18
            if (var0.n) {
                var14_10 = new com.ironsource.mediationsdk.bidding.a(var6_7.l(), var6_7.n(), var7_8, var6_7, null, null);
                var4_4.add((Object)var14_10);
                continue;
            }
            var16_6 = var6_7.a(var7_8);
            if (var16_6 != null) {
                var1_1.put((Object)var6_7.n(), var16_6);
                var9_9 = new StringBuilder();
            } else {
                var6_7.a(83041, new Object[][]{{"reason", "Missing bidding data"}});
                continue;
lbl18: // 1 sources:
                if (var6_7.h()) continue;
                var2_2.add((Object)var6_7.n());
                var9_9 = new StringBuilder();
            }
            var9_9.append(var6_7.l());
            var9_9.append(var6_7.n());
            var9_9.append(",");
            var3_3.append(var9_9.toString());
        }
    }

    private void a(K k2, com.ironsource.mediationsdk.adunit.a.a a2) {
        f.a(a2, k2.l(), this.y, this.k());
        this.a((com.ironsource.mediationsdk.adunit.a.a)this.z.get((Object)k2.n()), this.k());
    }

    private void a(List<NetworkSettings> list, com.ironsource.mediationsdk.events.d d2) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)new Runnable(this, (NetworkSettings)iterator.next()){
                private /* synthetic */ NetworkSettings a;
                private /* synthetic */ I b;
                {
                    this.b = i2;
                    this.a = networkSettings;
                }

                public final void run() {
                    I i2 = this.b;
                    NetworkSettings networkSettings = this.a;
                    IronLog ironLog = IronLog.INTERNAL;
                    Object[] arrobject = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
                    ironLog.verbose(String.format((String)"Start initializing provider %s on thread %s", (Object[])arrobject));
                    AbstractAdapter abstractAdapter = com.ironsource.mediationsdk.c.a().a(networkSettings, networkSettings.getBannerSettings(), false, false);
                    if (abstractAdapter != null) {
                        K k2 = new K(i2.d, i2, networkSettings, abstractAdapter, i2.i, i2.d());
                        i2.j.put((Object)k2.n(), (Object)k2);
                    } else {
                        IronLog ironLog2 = IronLog.INTERNAL;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(networkSettings.getProviderInstanceName());
                        stringBuilder.append(" can't load adapter");
                        ironLog2.verbose(stringBuilder.toString());
                    }
                    IronLog ironLog3 = IronLog.INTERNAL;
                    Object[] arrobject2 = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
                    ironLog3.verbose(String.format((String)"Done initializing provider %s on thread %s", (Object[])arrobject2));
                }
            });
        }
        IronSourceThreadManager.INSTANCE.executeTasks(d2.i().m, d2.i().n, (List<? extends Runnable>)arrayList);
    }

    private void a(Map<String, Object> map, List<String> list, StringBuilder stringBuilder) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder2 = new StringBuilder("auction waterfallString = ");
        stringBuilder2.append((Object)stringBuilder);
        ironLog.verbose(stringBuilder2.toString());
        if (map.size() == 0 && list.size() == 0) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 1005};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"duration", 0};
            arrobject[1] = arrobject3;
            this.a(3501, arrobject);
            if (this.a(a.e, a.h)) {
                this.e.a(TimeUnit.SECONDS.toMillis((long)this.d.g()));
                return;
            }
            q.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
            Object[][] arrobject4 = new Object[1][];
            Object[] arrobject5 = new Object[]{"errorCode", 1005};
            arrobject4[0] = arrobject5;
            this.a(3111, arrobject4);
            this.a(a.b);
            return;
        }
        Object[][] arrobject = new Object[1][];
        Object[] arrobject6 = new Object[]{"ext1", stringBuilder.toString()};
        arrobject[0] = arrobject6;
        this.a(3510, arrobject);
        f f2 = this.x;
        if (f2 != null) {
            f2.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.k, this.i, this.b, this.i());
            return;
        }
        IronLog.INTERNAL.error("mAuctionHandler is null");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(JSONObject jSONObject, ISBannerSize iSBannerSize) {
        try {
            String string2 = iSBannerSize.getDescription();
            int n2 = -1;
            switch (string2.hashCode()) {
                case 1999208305: {
                    if (!string2.equals((Object)"CUSTOM")) break;
                    n2 = 4;
                    break;
                }
                case 1951953708: {
                    if (!string2.equals((Object)"BANNER")) break;
                    n2 = 0;
                    break;
                }
                case 79011241: {
                    if (!string2.equals((Object)"SMART")) break;
                    n2 = 3;
                    break;
                }
                case 72205083: {
                    if (!string2.equals((Object)"LARGE")) break;
                    n2 = 1;
                    break;
                }
                case -387072689: {
                    boolean bl = string2.equals((Object)"RECTANGLE");
                    if (!bl) break;
                    n2 = 2;
                    break;
                }
                default: {
                    break;
                }
            }
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 == 4) {
                                jSONObject.put("bannerAdSize", 6);
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(iSBannerSize.getWidth());
                                stringBuilder.append("x");
                                stringBuilder.append(iSBannerSize.getHeight());
                                jSONObject.put("custom_banner_size", (Object)stringBuilder.toString());
                            }
                        } else {
                            jSONObject.put("bannerAdSize", 5);
                        }
                    } else {
                        jSONObject.put("bannerAdSize", 3);
                    }
                } else {
                    jSONObject.put("bannerAdSize", 2);
                }
            } else {
                jSONObject.put("bannerAdSize", 1);
            }
            if (iSBannerSize.isAdaptive()) {
                String string3 = "Adaptive=true";
                if (jSONObject.has("ext1")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(jSONObject.optString("ext1"));
                    stringBuilder.append(" , Adaptive=true");
                    string3 = stringBuilder.toString();
                }
                jSONObject.put("ext1", (Object)string3);
            }
            return;
        }
        catch (Exception exception) {
            IronLog.INTERNAL.error(Log.getStackTraceString((Throwable)exception));
            return;
        }
    }

    private void a(boolean bl) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("current state = ");
        stringBuilder.append((Object)this.q);
        ironLog.verbose(stringBuilder.toString());
        a a2 = this.d.c() ? (bl ? a.e : a.d) : (bl ? a.g : a.f);
        if (this.a(a.c, a2)) {
            this.B = new com.ironsource.mediationsdk.utils.d();
            this.t = "";
            this.u = null;
            this.r = 0;
            this.i = this.o.a(IronSource.AD_UNIT.BANNER);
            int n2 = bl ? 3011 : 3001;
            this.a(n2, null);
            if (this.d.c()) {
                this.a();
                return;
            }
            this.f();
            this.e();
            return;
        }
        IronLog ironLog2 = IronLog.INTERNAL;
        StringBuilder stringBuilder2 = new StringBuilder("wrong state - ");
        stringBuilder2.append((Object)this.q);
        ironLog2.error(stringBuilder2.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(a a2, a a3) {
        Object object;
        Object object2 = object = this.A;
        synchronized (object2) {
            if (this.q != a2) return false;
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("set state from '");
            stringBuilder.append((Object)this.q);
            stringBuilder.append("' to '");
            stringBuilder.append((Object)a3);
            stringBuilder.append("'");
            ironLog.verbose(stringBuilder.toString());
            boolean bl = true;
            this.q = a3;
            return bl;
        }
    }

    static /* synthetic */ void b(I i2, Map map, List list, StringBuilder stringBuilder, List list2) {
        if (list2.isEmpty()) {
            i2.a((Map<String, Object>)map, (List<String>)list, stringBuilder);
            return;
        }
        com.ironsource.mediationsdk.bidding.d d2 = new com.ironsource.mediationsdk.bidding.d();
        d.a a2 = new d.a(i2, map, stringBuilder, list){
            private /* synthetic */ Map a;
            private /* synthetic */ StringBuilder b;
            private /* synthetic */ List c;
            private /* synthetic */ I d;
            {
                this.d = i2;
                this.a = map;
                this.b = stringBuilder;
                this.c = list;
            }

            @Override
            public final void a(String string2) {
                this.d.a(3522, new Object[][]{{"duration", string2}});
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b);
            }

            @Override
            public final void a(List<j> list, long l2, List<String> list2) {
                I i2 = this.d;
                Object[][] arrobject = new Object[1][];
                Object[] arrobject2 = new Object[]{"duration", l2};
                arrobject[0] = arrobject2;
                i2.a(3521, arrobject);
                for (j j2 : list) {
                    if (j2.c() != null) {
                        this.a.put((Object)j2.b(), (Object)j2.c());
                        StringBuilder stringBuilder = this.b;
                        stringBuilder.append(j2.a());
                        stringBuilder.append(j2.b());
                        stringBuilder.append(",");
                        K k2 = (K)this.d.j.get((Object)j2.b());
                        Object[][] arrobject3 = new Object[1][];
                        Object[] arrobject4 = new Object[]{"duration", j2.d()};
                        arrobject3[0] = arrobject4;
                        k2.a(3021, arrobject3);
                        continue;
                    }
                    K k3 = (K)this.d.j.get((Object)j2.b());
                    Object[][] arrobject5 = new Object[2][];
                    Object[] arrobject6 = new Object[]{"duration", j2.d()};
                    arrobject5[0] = arrobject6;
                    Object[] arrobject7 = new Object[]{"reason", j2.e()};
                    arrobject5[1] = arrobject7;
                    k3.a(3022, arrobject5);
                }
                for (String string2 : list2) {
                    K k4 = (K)this.d.j.get((Object)string2);
                    Object[][] arrobject8 = new Object[1][];
                    Object[] arrobject9 = new Object[]{"duration", l2};
                    arrobject8[0] = arrobject9;
                    k4.a(3023, arrobject8);
                }
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b);
            }
        };
        i2.a(3520, null);
        d2.a((List<com.ironsource.mediationsdk.bidding.a>)list2, a2, i2.D, TimeUnit.MILLISECONDS);
    }

    private static boolean b(int n2) {
        return n2 == 3201 || n2 == 3110 || n2 == 3111 || n2 == 3116 || n2 == 3119 || n2 == 3112 || n2 == 3115 || n2 == 3501 || n2 == 3502 || n2 == 3506;
        {
        }
    }

    /*
     * Exception decompiling
     */
    private void e() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 5[UNCONDITIONALDOLOOP]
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

    private void f() {
        List<com.ironsource.mediationsdk.adunit.a.a> list = this.g();
        this.t = I.c();
        this.a(list);
    }

    private void f(K k2) {
        for (K k3 : this.s) {
            if (k3.equals((Object)k2)) continue;
            k3.f();
        }
    }

    private List<com.ironsource.mediationsdk.adunit.a.a> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (K k2 : this.j.values()) {
            if (k2.h() || j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)this.k())) continue;
            copyOnWriteArrayList.add((Object)new com.ironsource.mediationsdk.adunit.a.a(k2.n()));
        }
        return copyOnWriteArrayList;
    }

    private boolean h() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f;
        return ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed();
    }

    private ISBannerSize i() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f;
        if (ironSourceBannerLayout != null && ironSourceBannerLayout.getSize() != null) {
            if (this.f.getSize().isSmart()) {
                if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
                    return ISBannerSize.a;
                }
                return ISBannerSize.BANNER;
            }
            return this.f.getSize();
        }
        return null;
    }

    private ISBannerSize j() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f;
        if (ironSourceBannerLayout != null) {
            return ironSourceBannerLayout.getSize();
        }
        return null;
    }

    private String k() {
        e e2 = this.g;
        if (e2 != null) {
            return e2.getPlacementName();
        }
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean l() {
        Object object;
        Object object2 = object = this.A;
        synchronized (object2) {
            if (this.q == a.f) return true;
            if (this.q != a.g) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m() {
        Object object;
        Object object2 = object = this.A;
        synchronized (object2) {
            if (this.q == a.d) return true;
            if (this.q != a.e) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean n() {
        Object object;
        Object object2 = object = this.A;
        synchronized (object2) {
            if (this.q != a.h) return false;
            return true;
        }
    }

    void a() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute((Runnable)new Runnable(this){
            private /* synthetic */ I a;
            {
                this.a = i2;
            }

            public final void run() {
                boolean bl;
                I i2 = this.a;
                if (!i2.l.isEmpty()) {
                    i2.k.a(i2.l);
                    i2.l.clear();
                }
                I i3 = this.a;
                long l2 = i3.m;
                long l3 = i3.d.d() - (new Date().getTime() - l2);
                if (l3 > 0L) {
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("waiting before auction - timeToWaitBeforeAuction = ");
                    stringBuilder.append(l3);
                    ironLog.verbose(stringBuilder.toString());
                    new Timer().schedule(new TimerTask(i3){
                        private /* synthetic */ I a;
                        {
                            this.a = i2;
                        }

                        public final void run() {
                            this.a.a();
                        }
                    }, l3);
                    bl = true;
                } else {
                    bl = false;
                }
                if (bl) {
                    return;
                }
                this.a.a(3500);
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                StringBuilder stringBuilder = new StringBuilder();
                ArrayList arrayList2 = new ArrayList();
                I.a(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                if (this.a.n) {
                    I.b(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                    return;
                }
                I.a(this.a, (Map)hashMap, (List)arrayList, stringBuilder);
            }
        });
    }

    void a(int n2) {
        this.a(n2, null);
    }

    @Override
    public final void a(int n2, String string2, int n3, String string3, long l2) {
        StringBuilder stringBuilder = new StringBuilder("Auction failed | moving to fallback waterfall (error ");
        stringBuilder.append(n2);
        stringBuilder.append(" - ");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        String string4 = stringBuilder.toString();
        IronLog.INTERNAL.verbose(string4);
        StringBuilder stringBuilder2 = new StringBuilder("BN: ");
        stringBuilder2.append(string4);
        IronSourceUtils.sendAutomationLog(stringBuilder2.toString());
        if (this.m()) {
            this.v = string3;
            this.w = n3;
            this.u = null;
            this.f();
            Object[][] arrobject = new Object[3][];
            Object[] arrobject2 = new Object[]{"duration", l2};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"errorCode", n2};
            arrobject[1] = arrobject3;
            arrobject[2] = new Object[]{"reason", string2};
            this.a(3501, arrobject);
            a a2 = this.q == a.d ? a.f : a.g;
            this.a(a2);
            this.e();
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder3 = new StringBuilder("wrong state - mCurrentState = ");
        stringBuilder3.append((Object)this.q);
        ironLog.warning(stringBuilder3.toString());
    }

    void a(int n2, Object[][] arrobject) {
        this.a(n2, arrobject, this.i);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(int n2, Object[][] arrobject, int n3) {
        JSONObject jSONObject;
        block9 : {
            int n4;
            jSONObject = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            try {
                JSONObject jSONObject2;
                ISBannerSize iSBannerSize = this.j();
                if (iSBannerSize != null) {
                    I.a(jSONObject, iSBannerSize);
                }
                if (this.g != null) {
                    jSONObject.put("placement", (Object)this.k());
                }
                jSONObject.put("sessionDepth", n3);
                if (!TextUtils.isEmpty((CharSequence)this.t)) {
                    jSONObject.put("auctionId", (Object)this.t);
                }
                if ((jSONObject2 = this.u) != null && jSONObject2.length() > 0) {
                    jSONObject.put("genericParams", (Object)this.u);
                }
                if (I.b(n2)) {
                    jSONObject.put("auctionTrials", this.w);
                    if (!TextUtils.isEmpty((CharSequence)this.v)) {
                        jSONObject.put("auctionFallback", (Object)this.v);
                    }
                }
                if (arrobject == null) break block9;
                n4 = arrobject.length;
            }
            catch (Exception exception) {
                IronLog.INTERNAL.error(Log.getStackTraceString((Throwable)exception));
                break block9;
            }
            for (int i2 = 0; i2 < n4; ++i2) {
                Object[] arrobject2 = arrobject[i2];
                jSONObject.put(arrobject2[0].toString(), arrobject2[1]);
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, jSONObject);
        com.ironsource.mediationsdk.events.e.d().a(a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(a a2) {
        Object object;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("from '");
        stringBuilder.append((Object)this.q);
        stringBuilder.append("' to '");
        stringBuilder.append((Object)a2);
        stringBuilder.append("'");
        ironLog.verbose(stringBuilder.toString());
        Object object2 = object = this.A;
        synchronized (object2) {
            this.q = a2;
            return;
        }
    }

    public final void a(IronSourceBannerLayout ironSourceBannerLayout, e e2) {
        IronLog.INTERNAL.verbose();
        this.a(IronSource.AD_UNIT.BANNER);
        this.a_();
        if (this.a(a.b, a.c)) {
            if (!q.a().a(IronSource.AD_UNIT.BANNER)) {
                n.a a2 = new n.a(this, e2, ironSourceBannerLayout){
                    private /* synthetic */ e a;
                    private /* synthetic */ IronSourceBannerLayout b;
                    private /* synthetic */ I c;
                    {
                        this.c = i2;
                        this.a = e2;
                        this.b = ironSourceBannerLayout;
                    }

                    @Override
                    public final void a() {
                        IronLog ironLog = IronLog.INTERNAL;
                        StringBuilder stringBuilder = new StringBuilder("placement = ");
                        stringBuilder.append(this.a.getPlacementName());
                        ironLog.verbose(stringBuilder.toString());
                        this.c.f = this.b;
                        this.c.g = this.a;
                        if (j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)this.a.getPlacementName())) {
                            IronLog.INTERNAL.verbose("placement is capped");
                            q q2 = q.a();
                            IronSource.AD_UNIT aD_UNIT = IronSource.AD_UNIT.BANNER;
                            StringBuilder stringBuilder2 = new StringBuilder("placement ");
                            stringBuilder2.append(this.a.getPlacementName());
                            stringBuilder2.append(" is capped");
                            q2.a(aD_UNIT, new IronSourceError(604, stringBuilder2.toString()));
                            Object[][] arrobject = new Object[1][];
                            Object[] arrobject2 = new Object[]{"errorCode", 604};
                            arrobject[0] = arrobject2;
                            this.c.a(3111, arrobject);
                            this.c.a(a.b);
                            return;
                        }
                        this.c.a(false);
                    }

                    @Override
                    public final void a(String string2) {
                        IronLog ironLog = IronLog.API;
                        StringBuilder stringBuilder = new StringBuilder("can't load banner - errorMessage = ");
                        stringBuilder.append(string2);
                        ironLog.error(stringBuilder.toString());
                    }
                };
                boolean bl = n.a(ironSourceBannerLayout);
                String string2 = null;
                if (!bl) {
                    Object[] arrobject = new Object[1];
                    String string3 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
                    arrobject[0] = string3;
                    string2 = String.format((String)"can't load banner - %s", (Object[])arrobject);
                }
                if (e2 == null || TextUtils.isEmpty((CharSequence)e2.getPlacementName())) {
                    Object[] arrobject = new Object[1];
                    String string4 = e2 == null ? "placement is null" : "placement name is empty";
                    arrobject[0] = string4;
                    string2 = String.format((String)"can't load banner - %s", (Object[])arrobject);
                }
                if (!TextUtils.isEmpty(string2)) {
                    IronLog.INTERNAL.error(string2);
                    a2.a(string2);
                    return;
                }
                a2.a();
                return;
            }
            IronLog.INTERNAL.verbose("can't load banner - already has pending invocation");
            return;
        }
        IronLog.API.error("can't load banner - loadBanner already called and still in progress");
    }

    @Override
    public final void a(K k2) {
        Object[][] arrarrobject;
        IronLog.INTERNAL.verbose(k2.s());
        if (this.h()) {
            l.a().d(this.c);
            arrarrobject = null;
        } else {
            arrarrobject = new Object[][]{{"reason", "banner is destroyed"}};
        }
        this.a(3112, arrarrobject, k2.p());
    }

    @Override
    public final void a(K k2, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("smash = ");
        stringBuilder.append(k2.s());
        ironLog.verbose(stringBuilder.toString());
        if (k2.a != this.t) {
            IronLog ironLog2 = IronLog.INTERNAL;
            StringBuilder stringBuilder2 = new StringBuilder("invoked with auctionId: ");
            stringBuilder2.append(k2.a);
            stringBuilder2.append(" and the current id is ");
            stringBuilder2.append(this.t);
            ironLog2.error(stringBuilder2.toString());
            Object[][] arrobject = new Object[3][];
            Object[] arrobject2 = new Object[]{"errorCode", 2};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[2];
            arrobject3[0] = "reason";
            StringBuilder stringBuilder3 = new StringBuilder("Wrong auction id ");
            stringBuilder3.append(k2.a);
            stringBuilder3.append(" State - ");
            stringBuilder3.append((Object)this.q);
            arrobject3[1] = stringBuilder3.toString();
            arrobject[1] = arrobject3;
            Object[] arrobject4 = new Object[]{"ext1", k2.n()};
            arrobject[2] = arrobject4;
            k2.a(83315, arrobject);
            return;
        }
        if (this.l()) {
            K k3 = this.h;
            if (k3 != null) {
                k3.f();
            }
            this.f(k2);
            this.h = k2;
            IronSourceBannerLayout ironSourceBannerLayout = this.f;
            if (ironSourceBannerLayout != null) {
                n.a(ironSourceBannerLayout, view, layoutParams);
            }
            this.l.put((Object)k2.n(), (Object)h.a.e);
            if (this.d.c()) {
                com.ironsource.mediationsdk.adunit.a.a a2 = (com.ironsource.mediationsdk.adunit.a.a)this.z.get((Object)k2.n());
                if (a2 != null) {
                    this.a(a2.a(this.k()));
                    f.a(a2, k2.l(), this.y);
                    this.x.a(this.s, this.z, k2.l(), this.y, a2);
                    if (!this.d.h().o) {
                        this.a(k2, a2);
                    }
                } else {
                    String string2 = k2.n();
                    IronLog ironLog3 = IronLog.INTERNAL;
                    StringBuilder stringBuilder4 = new StringBuilder("onLoadSuccess winner instance ");
                    stringBuilder4.append(string2);
                    stringBuilder4.append(" missing from waterfall. auctionId = ");
                    stringBuilder4.append(this.t);
                    ironLog3.error(stringBuilder4.toString());
                    Object[][] arrobject = new Object[3][];
                    Object[] arrobject5 = new Object[]{"errorCode", 1010};
                    arrobject[0] = arrobject5;
                    arrobject[1] = new Object[]{"reason", "Loaded missing"};
                    arrobject[2] = new Object[]{"ext1", string2};
                    this.a(83317, arrobject);
                }
            }
            if (this.q == a.f) {
                Object[][] arrobject;
                if (this.h()) {
                    l.a().a(this.c, false);
                    arrobject = new Object[1][];
                    Object[] arrobject6 = new Object[]{"duration", com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.B)};
                    arrobject[0] = arrobject6;
                } else {
                    arrobject = new Object[2][];
                    arrobject[0] = new Object[]{"reason", "banner is destroyed"};
                    Object[] arrobject7 = new Object[]{"duration", com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.B)};
                    arrobject[1] = arrobject7;
                }
                this.a(3110, arrobject);
            } else {
                if (this.h()) {
                    l.a().a(this.c, true);
                }
                IronSourceUtils.sendAutomationLog("bannerReloadSucceeded");
                Object[][] arrobject = new Object[1][];
                Object[] arrobject8 = new Object[]{"duration", com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.B)};
                arrobject[0] = arrobject8;
                this.a(3116, arrobject);
            }
            String string3 = this.k();
            j.f((Context)ContextProvider.getInstance().getApplicationContext(), (String)string3);
            if (j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)string3)) {
                this.a(3400, null);
            }
            this.p.b(IronSource.AD_UNIT.BANNER);
            this.a(a.h);
            this.e.a(TimeUnit.SECONDS.toMillis((long)this.d.g()));
            return;
        }
        IronLog ironLog4 = IronLog.INTERNAL;
        StringBuilder stringBuilder5 = new StringBuilder("wrong state - mCurrentState = ");
        stringBuilder5.append((Object)this.q);
        ironLog4.warning(stringBuilder5.toString());
    }

    @Override
    public final void a(IronSourceError ironSourceError, K k2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(stringBuilder.toString());
        if (k2.a != this.t) {
            IronLog ironLog2 = IronLog.INTERNAL;
            StringBuilder stringBuilder2 = new StringBuilder("invoked with auctionId: ");
            stringBuilder2.append(k2.a);
            stringBuilder2.append(" and the current id is ");
            stringBuilder2.append(this.t);
            ironLog2.error(stringBuilder2.toString());
            Object[][] arrobject = new Object[3][];
            Object[] arrobject2 = new Object[]{"errorCode", 3};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[2];
            arrobject3[0] = "reason";
            StringBuilder stringBuilder3 = new StringBuilder("Wrong auction ");
            stringBuilder3.append(k2.a);
            stringBuilder3.append(" State - ");
            stringBuilder3.append((Object)this.q);
            arrobject3[1] = stringBuilder3.toString();
            arrobject[1] = arrobject3;
            Object[] arrobject4 = new Object[]{"ext1", k2.n()};
            arrobject[2] = arrobject4;
            k2.a(83315, arrobject);
            return;
        }
        if (this.l()) {
            this.l.put((Object)k2.n(), (Object)h.a.b);
            this.e();
            return;
        }
        IronLog ironLog3 = IronLog.INTERNAL;
        StringBuilder stringBuilder4 = new StringBuilder("wrong state - mCurrentState = ");
        stringBuilder4.append((Object)this.q);
        ironLog3.warning(stringBuilder4.toString());
    }

    @Override
    public final void a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string2, com.ironsource.mediationsdk.adunit.a.a a2, JSONObject jSONObject, JSONObject jSONObject2, int n2, long l2, int n3, String string3) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("auctionId = ");
        stringBuilder.append(string2);
        ironLog.verbose(stringBuilder.toString());
        if (this.m()) {
            this.v = "";
            this.t = string2;
            this.w = n2;
            this.y = a2;
            this.u = jSONObject;
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                Object[][] arrobject = new Object[2][];
                Object[] arrobject2 = new Object[]{"errorCode", n3};
                arrobject[0] = arrobject2;
                arrobject[1] = new Object[]{"reason", string3};
                this.a(88002, arrobject);
            }
            this.a(jSONObject2, IronSource.AD_UNIT.BANNER);
            if (this.a.a(IronSource.AD_UNIT.BANNER)) {
                this.a(3506, new Object[][]{{"auctionId", string2}});
                a a3 = this.q;
                this.a(a.b);
                if (a3 == a.d) {
                    IronSourceError ironSourceError = new IronSourceError(525, "Ad unit is capped");
                    q.a().a(IronSource.AD_UNIT.BANNER, ironSourceError);
                }
                return;
            }
            Object[][] arrobject = new Object[1][];
            Object[] arrobject3 = new Object[]{"duration", l2};
            arrobject[0] = arrobject3;
            this.a(3502, arrobject);
            a a4 = this.q == a.d ? a.f : a.g;
            this.a(a4);
            String string4 = this.a(list);
            this.a(3511, new Object[][]{{"ext1", string4}});
            this.e();
            return;
        }
        IronLog ironLog2 = IronLog.INTERNAL;
        StringBuilder stringBuilder2 = new StringBuilder("wrong state - mCurrentState = ");
        stringBuilder2.append((Object)this.q);
        ironLog2.warning(stringBuilder2.toString());
    }

    @Override
    public final void b(K k2) {
        Object[][] arrarrobject;
        IronLog.INTERNAL.verbose(k2.s());
        if (this.h()) {
            l.a().b(this.c);
            arrarrobject = null;
        } else {
            arrarrobject = new Object[][]{{"reason", "banner is destroyed"}};
        }
        this.a(3114, arrarrobject, k2.p());
    }

    @Override
    public final void c(K k2) {
        Object[][] arrarrobject;
        IronLog.INTERNAL.verbose(k2.s());
        if (this.h()) {
            l.a().a(this.c);
            arrarrobject = null;
        } else {
            arrarrobject = new Object[][]{{"reason", "banner is destroyed"}};
        }
        this.a(3113, arrarrobject, k2.p());
    }

    @Override
    public final void d(K k2) {
        Object[][] arrarrobject;
        IronLog.INTERNAL.verbose(k2.s());
        if (this.h()) {
            l.a().c(this.c);
            arrarrobject = null;
        } else {
            arrarrobject = new Object[][]{{"reason", "banner is destroyed"}};
        }
        this.a(3115, arrarrobject, k2.p());
    }

    boolean d() {
        return this.q == a.g || this.q == a.e;
        {
        }
    }

    @Override
    public final void e(K k2) {
        IronLog.INTERNAL.verbose(k2.s());
        if (this.n()) {
            com.ironsource.mediationsdk.adunit.a.a a2;
            if (this.d.c() && this.d.h().o && (a2 = (com.ironsource.mediationsdk.adunit.a.a)this.z.get((Object)k2.n())) != null) {
                this.a(k2, a2);
            }
            this.a(3119, null);
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("wrong state - mCurrentState = ");
        stringBuilder.append((Object)this.q);
        ironLog.warning(stringBuilder.toString());
        String string2 = k2.n();
        Object[][] arrobject = new Object[3][];
        Object[] arrobject2 = new Object[]{"errorCode", 1};
        arrobject[0] = arrobject2;
        Object[] arrobject3 = new Object[2];
        arrobject3[0] = "reason";
        StringBuilder stringBuilder2 = new StringBuilder("Wrong State - ");
        stringBuilder2.append((Object)this.q);
        arrobject3[1] = stringBuilder2.toString();
        arrobject[1] = arrobject3;
        arrobject[2] = new Object[]{"ext1", string2};
        this.a(83315, arrobject);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        public static final /* enum */ a g;
        public static final /* enum */ a h;
        private static final /* synthetic */ a[] i;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a a8;
            a a9;
            a = a4 = new a();
            b = a3 = new a();
            c = a6 = new a();
            d = a5 = new a();
            e = a2 = new a();
            f = a8 = new a();
            g = a7 = new a();
            h = a9 = new a();
            i = new a[]{a4, a3, a6, a5, a2, a8, a7, a9};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])i.clone();
        }
    }

}

