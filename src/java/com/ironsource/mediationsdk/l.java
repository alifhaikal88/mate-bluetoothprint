/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.AsyncTask
 *  android.text.TextUtils
 *  android.util.Log
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.h$a
 *  com.ironsource.mediationsdk.impressionData.ImpressionData
 *  com.ironsource.mediationsdk.impressionData.ImpressionDataListener
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.h
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  com.ironsource.mediationsdk.utils.a
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.j
 *  com.ironsource.mediationsdk.utils.m
 *  com.ironsource.mediationsdk.utils.m$a
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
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
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.M;
import com.ironsource.mediationsdk.N;
import com.ironsource.mediationsdk.O;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.bidding.b;
import com.ironsource.mediationsdk.bidding.d;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.events.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.o;
import com.ironsource.mediationsdk.q;
import com.ironsource.mediationsdk.s;
import com.ironsource.mediationsdk.services.IMediationServiceEditor;
import com.ironsource.mediationsdk.services.IMediationServiceProvider;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.u;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.c;
import com.ironsource.mediationsdk.utils.j;
import com.ironsource.mediationsdk.utils.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

final class L
extends o
implements M,
d,
s {
    private final com.ironsource.mediationsdk.services.a A;
    private final a.a B;
    final ConcurrentHashMap<String, N> d;
    String e;
    JSONObject f;
    final boolean g;
    long h;
    long i;
    private m j;
    private a k;
    private CopyOnWriteArrayList<N> l;
    private ConcurrentHashMap<String, com.ironsource.mediationsdk.adunit.a.a> m;
    private ConcurrentHashMap<String, h.a> n;
    private com.ironsource.mediationsdk.adunit.a.a o;
    private String p;
    private int q;
    private boolean r;
    private final long s;
    private boolean t;
    private f u;
    private h v;
    private long w;
    private int x;
    private String y = "";
    private boolean z = false;

    private L(IMediationServiceProvider iMediationServiceProvider, IMediationServiceEditor iMediationServiceEditor, List<NetworkSettings> list, com.ironsource.mediationsdk.model.h h2, String string, String string2, int n2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        ConcurrentHashMap concurrentHashMap;
        super(hashSet, ironSourceSegment);
        this.A = iMediationServiceProvider.getSessionDepthService();
        this.B = iMediationServiceEditor.getSessionDepthServiceEditor();
        long l2 = new Date().getTime();
        this.a(82312, new Object[][]{{"ext1", "Prog_IS"}});
        this.a(a.a);
        this.d = concurrentHashMap = new ConcurrentHashMap();
        this.l = new CopyOnWriteArrayList();
        this.m = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.p = "";
        this.e = "";
        this.f = null;
        this.q = h2.c;
        this.r = h2.d;
        this.g = h2.i;
        this.s = h2.j;
        q.a().a(IronSource.AD_UNIT.INTERSTITIAL, n2);
        c c2 = h2.g;
        this.i = c2.g;
        boolean bl = c2.c > 0;
        this.t = bl;
        if (bl) {
            this.u = new f(IronSource.AD_UNIT.INTERSTITIAL, c2, this);
        }
        this.a(list, h2, string, string2);
        this.v = new h(list, c2.d);
        this.j = new m((List)new ArrayList(concurrentHashMap.values()));
        for (N n3 : concurrentHashMap.values()) {
            if (!n3.j()) continue;
            n3.a();
        }
        this.h = new Date().getTime();
        this.a(a.b);
        long l3 = new Date().getTime() - l2;
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"duration", l3};
        arrobject[0] = arrobject2;
        this.a(82313, arrobject);
    }

    public L(List<NetworkSettings> list, com.ironsource.mediationsdk.model.h h2, String string, String string2, int n2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(MediationServices.getProvider(), MediationServices.getEditor(), list, h2, string, string2, n2, hashSet, ironSourceSegment);
    }

    private String a(com.ironsource.mediationsdk.adunit.a.a a2) {
        N n2 = (N)this.d.get((Object)a2.a());
        String string = n2 != null ? Integer.toString((int)n2.l()) : (TextUtils.isEmpty((CharSequence)a2.b()) ? "1" : "2");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(a2.a());
        return stringBuilder.toString();
    }

    private void a(int n2, N n3) {
        this.a(n2, n3, null, false);
    }

    private void a(int n2, N n3, Object[][] arrobject, boolean bl) {
        JSONObject jSONObject;
        Map<String, Object> map = n3.q();
        if (!TextUtils.isEmpty((CharSequence)this.e)) {
            map.put((Object)"auctionId", (Object)this.e);
        }
        if ((jSONObject = this.f) != null && jSONObject.length() > 0) {
            map.put((Object)"genericParams", (Object)this.f);
        }
        if (bl && !TextUtils.isEmpty((CharSequence)this.p)) {
            map.put((Object)"placement", (Object)this.p);
        }
        if (L.a(n2)) {
            e.d();
            e.a(map, (int)this.x, (String)this.y);
        }
        if (arrobject != null) {
            int n4 = arrobject.length;
            for (int i2 = 0; i2 < n4; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    map.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("IS sendProviderEvent ");
                    stringBuilder.append(Log.getStackTraceString((Throwable)exception));
                    ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 3);
                    break;
                }
                continue;
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, new JSONObject(map));
        e.d().a(a2);
    }

    private void a(int n2, Object[][] arrobject) {
        this.a(n2, arrobject, false);
    }

    private void a(int n2, Object[][] arrobject, boolean bl) {
        JSONObject jSONObject;
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"provider", (Object)"Mediation");
        hashMap.put((Object)"programmatic", (Object)1);
        if (!TextUtils.isEmpty((CharSequence)this.e)) {
            hashMap.put((Object)"auctionId", (Object)this.e);
        }
        if ((jSONObject = this.f) != null && jSONObject.length() > 0) {
            hashMap.put((Object)"genericParams", (Object)this.f);
        }
        if (bl && !TextUtils.isEmpty((CharSequence)this.p)) {
            hashMap.put((Object)"placement", (Object)this.p);
        }
        if (L.a(n2)) {
            e.d();
            e.a((Map)hashMap, (int)this.x, (String)this.y);
        }
        if (arrobject != null) {
            int n3 = arrobject.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    Object[] arrobject2 = arrobject[i2];
                    hashMap.put((Object)arrobject2[0].toString(), arrobject2[1]);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder("sendMediationEvent ");
                    stringBuilder.append(exception.getMessage());
                    L.b(stringBuilder.toString());
                    break;
                }
                continue;
            }
        }
        com.ironsource.environment.c.a a2 = new com.ironsource.environment.c.a(n2, new JSONObject((Map)hashMap));
        e.d().a(a2);
    }

    private void a(a a2) {
        this.k = a2;
        StringBuilder stringBuilder = new StringBuilder("state=");
        stringBuilder.append((Object)a2);
        L.b(stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static /* synthetic */ void a(L var0, Map var1_1, List var2_2, StringBuilder var3_3, List var4_4) {
        var5_5 = var0.d.values().iterator();
        while (var5_5.hasNext() != false) {
            var6_6 = (N)var5_5.next();
            if (!var0.g(var6_6)) continue;
            if (!var6_6.h()) ** GOTO lbl17
            if (var0.g) {
                var13_8 = new com.ironsource.mediationsdk.bidding.a(var6_6.l(), var6_6.n(), null, var6_6, null, null);
                var4_4.add((Object)var13_8);
                continue;
            }
            var15_9 = var6_6.a((AdData)null);
            if (var15_9 != null) {
                var1_1.put((Object)var6_6.n(), var15_9);
                var8_7 = new StringBuilder();
            } else {
                var0.a(82041, var6_6, new Object[][]{{"reason", "Missing bidding data"}});
                continue;
lbl17: // 1 sources:
                var2_2.add((Object)var6_6.n());
                var8_7 = new StringBuilder();
            }
            var8_7.append(var6_6.l());
            var8_7.append(var6_6.n());
            var8_7.append(",");
            var3_3.append(var8_7.toString());
        }
    }

    private static void a(N n2, String string) {
        StringBuilder stringBuilder = new StringBuilder("ProgIsManager ");
        stringBuilder.append(n2.n());
        stringBuilder.append(" : ");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, string2, 0);
    }

    private static void a(String string) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, string, 3);
    }

    private void a(List<com.ironsource.mediationsdk.adunit.a.a> list) {
        this.l.clear();
        this.m.clear();
        this.n.clear();
        StringBuilder stringBuilder = new StringBuilder();
        for (com.ironsource.mediationsdk.adunit.a.a a2 : list) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.a(a2));
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
            N n2 = (N)this.d.get((Object)a2.a());
            if (n2 != null) {
                n2.e = true;
                this.l.add((Object)n2);
                this.m.put((Object)n2.n(), (Object)a2);
                this.n.put((Object)a2.a(), (Object)h.a.a);
                continue;
            }
            StringBuilder stringBuilder3 = new StringBuilder("updateWaterfall() - could not find matching smash for auction response item ");
            stringBuilder3.append(a2.a());
            L.b(stringBuilder3.toString());
        }
        StringBuilder stringBuilder4 = new StringBuilder("updateWaterfall() - next waterfall is ");
        stringBuilder4.append(stringBuilder.toString());
        L.b(stringBuilder4.toString());
        if (stringBuilder.length() == 0) {
            L.b("Updated waterfall is empty");
        }
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"ext1", stringBuilder.toString()};
        arrobject[0] = arrobject2;
        this.a(2311, arrobject);
    }

    private void a(List<NetworkSettings> list, com.ironsource.mediationsdk.model.h h2, String string, String string2) {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : list) {
            Runnable runnable = new Runnable(this, networkSettings, h2, string, string2){
                private /* synthetic */ NetworkSettings a;
                private /* synthetic */ com.ironsource.mediationsdk.model.h b;
                private /* synthetic */ String c;
                private /* synthetic */ String d;
                private /* synthetic */ L e;
                {
                    this.e = l2;
                    this.a = networkSettings;
                    this.b = h2;
                    this.c = string;
                    this.d = string2;
                }

                public final void run() {
                    L l2 = this.e;
                    NetworkSettings networkSettings = this.a;
                    com.ironsource.mediationsdk.model.h h2 = this.b;
                    String string = this.c;
                    String string2 = this.d;
                    IronLog ironLog = IronLog.INTERNAL;
                    Object[] arrobject = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
                    ironLog.verbose(String.format((String)"Start initializing provider %s on thread %s", (Object[])arrobject));
                    AbstractAdapter abstractAdapter = com.ironsource.mediationsdk.c.a().a(networkSettings, networkSettings.getInterstitialSettings(), false, false);
                    if (abstractAdapter != null) {
                        N n2 = new N(string, string2, networkSettings, l2, h2.e, abstractAdapter);
                        String string3 = n2.n();
                        l2.d.put((Object)string3, (Object)n2);
                    }
                    IronLog ironLog2 = IronLog.INTERNAL;
                    Object[] arrobject2 = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
                    ironLog2.verbose(String.format((String)"Done initializing provider %s on thread %s", (Object[])arrobject2));
                }
            };
            arrayList.add((Object)runnable);
        }
        IronSourceThreadManager.INSTANCE.executeTasks(h2.k, h2.l, (List<? extends Runnable>)arrayList);
    }

    private void a(Map<String, Object> map, List<String> list, String string) {
        if (map.size() == 0 && list.size() == 0) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 1005};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"duration", 0};
            arrobject[1] = arrobject3;
            this.a(2300, arrobject, false);
            L.b("makeAuction() failed - No candidates available for auctioning");
            q.a().a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(1005, "No candidates available for auctioning"));
            Object[][] arrobject4 = new Object[1][];
            Object[] arrobject5 = new Object[]{"errorCode", 1005};
            arrobject4[0] = arrobject5;
            this.a(2110, arrobject4, false);
            this.a(a.b);
            return;
        }
        this.a(2310, new Object[][]{{"ext1", string}}, false);
        int n2 = this.A.a(IronSource.AD_UNIT.INTERSTITIAL);
        f f2 = this.u;
        if (f2 != null) {
            f2.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.v, n2, this.b);
        }
    }

    private static boolean a(int n2) {
        return n2 == 2002 || n2 == 2003 || n2 == 2200 || n2 == 2213 || n2 == 2005 || n2 == 2204 || n2 == 2201 || n2 == 2203 || n2 == 2006 || n2 == 2004 || n2 == 2110 || n2 == 2301 || n2 == 2300 || n2 == 2303;
        {
        }
    }

    private void b(int n2, N n3) {
        this.a(n2, n3, null, true);
    }

    private void b(int n2, N n3, Object[][] arrobject) {
        this.a(n2, n3, arrobject, true);
    }

    private void b(int n2, Object[][] arrobject) {
        this.a(n2, arrobject, true);
    }

    static /* synthetic */ void b(L l2, Map map, List list, StringBuilder stringBuilder, List list2) {
        if (list2.isEmpty()) {
            l2.a((Map<String, Object>)map, (List<String>)list, stringBuilder.toString());
            return;
        }
        com.ironsource.mediationsdk.bidding.d d2 = new com.ironsource.mediationsdk.bidding.d();
        d.a a2 = new d.a(l2, map, stringBuilder, list){
            private /* synthetic */ Map a;
            private /* synthetic */ StringBuilder b;
            private /* synthetic */ List c;
            private /* synthetic */ L d;
            {
                this.d = l2;
                this.a = map;
                this.b = stringBuilder;
                this.c = list;
            }

            @Override
            public final void a(String string) {
                this.d.a(2322, new Object[][]{{"reason", string}}, false);
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b.toString());
            }

            @Override
            public final void a(List<j> list, long l2, List<String> list2) {
                L l3 = this.d;
                Object[][] arrobject = new Object[1][];
                Object[] arrobject2 = new Object[]{"duration", l2};
                arrobject[0] = arrobject2;
                l3.a(2321, arrobject, false);
                for (j j2 : list) {
                    if (j2.c() != null) {
                        this.a.put((Object)j2.b(), (Object)j2.c());
                        StringBuilder stringBuilder = this.b;
                        stringBuilder.append(j2.a());
                        stringBuilder.append(j2.b());
                        stringBuilder.append(",");
                        L l4 = this.d;
                        N n2 = (N)l4.d.get((Object)j2.b());
                        Object[][] arrobject3 = new Object[1][];
                        Object[] arrobject4 = new Object[]{"duration", j2.d()};
                        arrobject3[0] = arrobject4;
                        l4.a(2021, n2, arrobject3);
                        continue;
                    }
                    L l5 = this.d;
                    N n3 = (N)l5.d.get((Object)j2.b());
                    Object[][] arrobject5 = new Object[2][];
                    Object[] arrobject6 = new Object[]{"duration", j2.d()};
                    arrobject5[0] = arrobject6;
                    Object[] arrobject7 = new Object[]{"reason", j2.e()};
                    arrobject5[1] = arrobject7;
                    l5.a(2022, n3, arrobject5);
                }
                for (String string : list2) {
                    L l6 = this.d;
                    N n4 = (N)l6.d.get((Object)string);
                    Object[][] arrobject8 = new Object[1][];
                    Object[] arrobject9 = new Object[]{"duration", l2};
                    arrobject8[0] = arrobject9;
                    l6.a(2023, n4, arrobject8);
                }
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b.toString());
            }
        };
        l2.a(2320, null, false);
        d2.a((List<com.ironsource.mediationsdk.bidding.a>)list2, a2, l2.s, TimeUnit.MILLISECONDS);
    }

    private static void b(String string) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ProgIsManager ");
        stringBuilder.append(string);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 0);
    }

    private void f() {
        List<com.ironsource.mediationsdk.adunit.a.a> list = this.g();
        this.e = L.c();
        this.a(list);
    }

    private List<com.ironsource.mediationsdk.adunit.a.a> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (N n2 : this.d.values()) {
            if (n2.h() || !this.g(n2)) continue;
            copyOnWriteArrayList.add((Object)new com.ironsource.mediationsdk.adunit.a.a(n2.n()));
        }
        return copyOnWriteArrayList;
    }

    private boolean g(N n2) {
        IronLog.INTERNAL.verbose();
        if (n2 == null) {
            return false;
        }
        return !n2.k() && !this.j.b((m.a)n2);
    }

    private void h() {
        boolean bl = this.l.isEmpty();
        if (bl) {
            this.a(a.b);
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", 1035};
            arrobject[0] = arrobject2;
            arrobject[1] = new Object[]{"reason", "Empty waterfall"};
            this.a(2110, arrobject, false);
            q.a().a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(1035, "Empty waterfall"));
            return;
        }
        this.a(a.d);
        int n2 = 0;
        for (int i2 = 0; i2 < this.l.size() && n2 < this.q; ++i2) {
            N n3 = (N)this.l.get(i2);
            if (!n3.e) continue;
            if (this.r && n3.h()) {
                if (n2 == 0) {
                    StringBuilder stringBuilder = new StringBuilder("Advanced Loading: Starting to load bidder ");
                    stringBuilder.append(n3.n());
                    stringBuilder.append(". No other instances will be loaded at the same time.");
                    String string = stringBuilder.toString();
                    L.b(string);
                    IronSourceUtils.sendAutomationLog(string);
                    this.h(n3);
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder("Advanced Loading: Won't start loading bidder ");
                stringBuilder.append(n3.n());
                stringBuilder.append(" as a non bidder is being loaded");
                String string = stringBuilder.toString();
                L.b(string);
                IronSourceUtils.sendAutomationLog(string);
                return;
            }
            this.h(n3);
            ++n2;
        }
    }

    private void h(N n2) {
        String string = ((com.ironsource.mediationsdk.adunit.a.a)this.m.get((Object)n2.n())).b();
        JSONObject jSONObject = ((com.ironsource.mediationsdk.adunit.a.a)this.m.get((Object)n2.n())).c();
        n2.a(string);
        this.a(2002, n2);
        n2.a(string, jSONObject);
    }

    void a() {
        this.a(a.c);
        AsyncTask.execute((Runnable)new Runnable(this){
            private /* synthetic */ L a;
            {
                this.a = l2;
            }

            public final void run() {
                boolean bl;
                this.a.e = "";
                this.a.f = null;
                L l2 = this.a;
                long l3 = new Date().getTime() - l2.h;
                long l4 = l2.i - l3;
                if (l4 > 0L) {
                    IronLog ironLog = IronLog.INTERNAL;
                    StringBuilder stringBuilder = new StringBuilder("delaying auction by ");
                    stringBuilder.append(l4);
                    ironLog.verbose(stringBuilder.toString());
                    IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(l2){
                        private /* synthetic */ L a;
                        {
                            this.a = l2;
                        }

                        public final void run() {
                            this.a.a();
                        }
                    }, l4);
                    bl = true;
                } else {
                    bl = false;
                }
                if (bl) {
                    return;
                }
                this.a.a(2000, null, false);
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                StringBuilder stringBuilder = new StringBuilder();
                ArrayList arrayList2 = new ArrayList();
                L.a(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                if (this.a.g) {
                    L.b(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                    return;
                }
                L.a(this.a, (Map)hashMap, (List)arrayList, stringBuilder.toString());
            }
        });
    }

    void a(int n2, N n3, Object[][] arrobject) {
        this.a(n2, n3, arrobject, false);
    }

    @Override
    public final void a(int n2, String string, int n3, String string2, long l2) {
        StringBuilder stringBuilder = new StringBuilder("Auction failed | moving to fallback waterfall (error ");
        stringBuilder.append(n2);
        stringBuilder.append(" - ");
        stringBuilder.append(string);
        stringBuilder.append(")");
        String string3 = stringBuilder.toString();
        L.b(string3);
        StringBuilder stringBuilder2 = new StringBuilder("IS: ");
        stringBuilder2.append(string3);
        IronSourceUtils.sendAutomationLog(stringBuilder2.toString());
        this.x = n3;
        this.y = string2;
        this.f = null;
        this.f();
        if (TextUtils.isEmpty((CharSequence)string)) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", n2};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"duration", l2};
            arrobject[1] = arrobject3;
            this.a(2300, arrobject);
        } else {
            Object[][] arrobject = new Object[3][];
            Object[] arrobject4 = new Object[]{"errorCode", n2};
            arrobject[0] = arrobject4;
            arrobject[1] = new Object[]{"reason", string};
            Object[] arrobject5 = new Object[]{"duration", l2};
            arrobject[2] = arrobject5;
            this.a(2300, arrobject);
        }
        this.h();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, String string) {
        L l2 = this;
        synchronized (l2) {
            Object[][] arrarrobject;
            block12 : {
                block11 : {
                    if (this.k == a.f) {
                        L.a("showInterstitial error: can't show ad while an ad is already showing");
                        IronSourceError ironSourceError = new IronSourceError(1036, "showInterstitial error: can't show ad while an ad is already showing");
                        u.a().a(ironSourceError, this.c);
                        Object[][] arrobject = new Object[2][];
                        Object[] arrobject2 = new Object[]{"errorCode", 1036};
                        arrobject[0] = arrobject2;
                        arrobject[1] = new Object[]{"reason", "showInterstitial error: can't show ad while an ad is already showing"};
                        this.a(2111, arrobject, false);
                        return;
                    }
                    if (this.k != a.e) {
                        StringBuilder stringBuilder = new StringBuilder("showInterstitial() error state=");
                        stringBuilder.append(this.k.toString());
                        L.b(stringBuilder.toString());
                        L.a("showInterstitial error: show called while no ads are available");
                        IronSourceError ironSourceError = new IronSourceError(509, "showInterstitial error: show called while no ads are available");
                        u.a().a(ironSourceError, this.c);
                        Object[][] arrobject = new Object[2][];
                        Object[] arrobject3 = new Object[]{"errorCode", 509};
                        arrobject[0] = arrobject3;
                        arrobject[1] = new Object[]{"reason", "showInterstitial error: show called while no ads are available"};
                        this.a(2111, arrobject);
                        return;
                    }
                    if (string == null) {
                        L.a("showInterstitial error: empty default placement");
                        IronSourceError ironSourceError = new IronSourceError(1020, "showInterstitial error: empty default placement");
                        u.a().a(ironSourceError, this.c);
                        Object[][] arrobject = new Object[2][];
                        Object[] arrobject4 = new Object[]{"errorCode", 1020};
                        arrobject[0] = arrobject4;
                        arrobject[1] = new Object[]{"reason", "showInterstitial error: empty default placement"};
                        this.a(2111, arrobject);
                        return;
                    }
                    this.p = string;
                    if (activity == null) break block11;
                    arrarrobject = new Object[][]{{"ext1", "init_context_flow"}};
                    break block12;
                }
                arrarrobject = null;
            }
            this.b(2100, arrarrobject);
            if (j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)string)) {
                StringBuilder stringBuilder = new StringBuilder("placement ");
                stringBuilder.append(this.p);
                stringBuilder.append(" is capped");
                String string2 = stringBuilder.toString();
                L.a(string2);
                IronSourceError ironSourceError = new IronSourceError(524, string2);
                u.a().a(ironSourceError, this.c);
                Object[][] arrobject = new Object[2][];
                Object[] arrobject5 = new Object[]{"errorCode", 524};
                arrobject[0] = arrobject5;
                arrobject[1] = new Object[]{"reason", string2};
                this.b(2111, arrobject);
                return;
            }
            Iterator iterator = this.l.iterator();
            do {
                if (!iterator.hasNext()) {
                    u.a().a(ErrorBuilder.buildNoAdsToShowError("Interstitial"), this.c);
                    Object[][] arrobject = new Object[2][];
                    Object[] arrobject6 = new Object[]{"errorCode", 509};
                    arrobject[0] = arrobject6;
                    arrobject[1] = new Object[]{"reason", "Show Fail - No ads to show"};
                    this.b(2111, arrobject);
                    return;
                }
                N n2 = (N)iterator.next();
                if (n2.g()) {
                    this.a(a.f);
                    n2.b();
                    this.b(2201, n2);
                    this.j.a((m.a)n2);
                    if (this.j.b((m.a)n2)) {
                        this.a(2401, n2);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n2.n());
                        stringBuilder.append(" was session capped");
                        IronSourceUtils.sendAutomationLog(stringBuilder.toString());
                    }
                    j.d((Context)ContextProvider.getInstance().getApplicationContext(), (String)string);
                    if (!j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)string)) return;
                    this.a(2400, null, true);
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder("showInterstitial ");
                stringBuilder.append(n2.n());
                stringBuilder.append(" isReadyToShow() == false");
                L.b(stringBuilder.toString());
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(N n2) {
        L l2 = this;
        synchronized (l2) {
            L.a(n2, "onInterstitialAdOpened");
            this.b(2005, n2);
            if (this.t) {
                com.ironsource.mediationsdk.adunit.a.a a2 = (com.ironsource.mediationsdk.adunit.a.a)this.m.get((Object)n2.n());
                if (a2 != null) {
                    this.a(a2.a(this.p));
                    f.a(a2, n2.l(), this.o, this.p);
                    this.n.put((Object)n2.n(), (Object)h.a.e);
                    this.a(a2, this.p);
                } else {
                    String string = n2.n();
                    StringBuilder stringBuilder = new StringBuilder("onInterstitialAdOpened showing instance ");
                    stringBuilder.append(string);
                    stringBuilder.append(" missing from waterfall");
                    L.b(stringBuilder.toString());
                    Object[][] arrobject = new Object[3][];
                    Object[] arrobject2 = new Object[]{"errorCode", 1011};
                    arrobject[0] = arrobject2;
                    Object[] arrobject3 = new Object[2];
                    arrobject3[0] = "reason";
                    StringBuilder stringBuilder2 = new StringBuilder("Showing missing ");
                    stringBuilder2.append((Object)this.k);
                    arrobject3[1] = stringBuilder2.toString();
                    arrobject[1] = arrobject3;
                    arrobject[2] = new Object[]{"ext1", string};
                    this.a(82317, arrobject);
                }
            }
            u.a().b(this.c);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(N n2, long l2) {
        L l3 = this;
        synchronized (l3) {
            L.a(n2, "onInterstitialAdReady");
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"duration", l2};
            arrobject[0] = arrobject2;
            this.a(2003, n2, arrobject);
            if (this.n.containsKey((Object)n2.n())) {
                this.n.put((Object)n2.n(), (Object)h.a.c);
            }
            if (this.k == a.d) {
                this.a(a.e);
                long l4 = new Date().getTime() - this.w;
                Object[][] arrobject3 = new Object[1][];
                Object[] arrobject4 = new Object[]{"duration", l4};
                arrobject3[0] = arrobject4;
                this.a(2004, arrobject3);
                if (this.t) {
                    com.ironsource.mediationsdk.adunit.a.a a2 = (com.ironsource.mediationsdk.adunit.a.a)this.m.get((Object)n2.n());
                    if (a2 != null) {
                        this.a(a2.a(""));
                        f.a(a2, n2.l(), this.o);
                        this.u.a(this.l, this.m, n2.l(), this.o, a2);
                    } else {
                        String string = n2.n();
                        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdReady winner instance ");
                        stringBuilder.append(string);
                        stringBuilder.append(" missing from waterfall");
                        L.b(stringBuilder.toString());
                        Object[][] arrobject5 = new Object[3][];
                        Object[] arrobject6 = new Object[]{"errorCode", 1010};
                        arrobject5[0] = arrobject6;
                        arrobject5[1] = new Object[]{"reason", "Loaded missing"};
                        arrobject5[2] = new Object[]{"ext1", string};
                        this.a(82317, arrobject5);
                    }
                }
                u.a().a(this.c);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void a(IronSourceError ironSourceError, N n2) {
        L l2 = this;
        synchronized (l2) {
            com.ironsource.mediationsdk.adunit.a.a a2;
            if (this.t && (a2 = (com.ironsource.mediationsdk.adunit.a.a)this.m.get((Object)n2.n())) != null) {
                this.a(a2.a(this.p));
            }
            StringBuilder stringBuilder = new StringBuilder("onInterstitialAdShowFailed error=");
            stringBuilder.append(ironSourceError.getErrorMessage());
            L.a(n2, stringBuilder.toString());
            u.a().a(ironSourceError, this.c);
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"reason", ironSourceError.getErrorMessage()};
            arrobject[1] = arrobject3;
            this.b(2203, n2, arrobject);
            this.n.put((Object)n2.n(), (Object)h.a.d);
            this.a(a.b);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void a(IronSourceError ironSourceError, N n2, long l2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        L l3 = this;
        // MONITORENTER : l3
        StringBuilder stringBuilder = new StringBuilder("onInterstitialAdLoadFailed error=");
        stringBuilder.append(ironSourceError.getErrorMessage());
        stringBuilder.append(" state=");
        stringBuilder.append(this.k.name());
        L.a(n2, stringBuilder.toString());
        if (ironSourceError.getErrorCode() == 1158) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[0] = arrobject2;
            Object[] arrobject3 = new Object[]{"duration", l2};
            arrobject[1] = arrobject3;
            this.a(2213, n2, arrobject);
        } else {
            Object[][] arrobject = new Object[3][];
            Object[] arrobject4 = new Object[]{"errorCode", ironSourceError.getErrorCode()};
            arrobject[0] = arrobject4;
            Object[] arrobject5 = new Object[]{"reason", ironSourceError.getErrorMessage()};
            arrobject[1] = arrobject5;
            Object[] arrobject6 = new Object[]{"duration", l2};
            arrobject[2] = arrobject6;
            this.a(2200, n2, arrobject);
        }
        if (n2 != null && this.n.containsKey((Object)n2.n())) {
            this.n.put((Object)n2.n(), (Object)h.a.b);
        }
        Iterator iterator = this.l.iterator();
        boolean bl = false;
        boolean bl2 = false;
        while (iterator.hasNext()) {
            block14 : {
                N n3;
                boolean bl3;
                block17 : {
                    block16 : {
                        block15 : {
                            block13 : {
                                block11 : {
                                    block12 : {
                                        n3 = (N)iterator.next();
                                        if (!n3.e) break block11;
                                        if (!this.r || !n3.h()) break block12;
                                        if (bl || bl2) break block13;
                                        StringBuilder stringBuilder2 = new StringBuilder("Advanced Loading: Starting to load bidder ");
                                        stringBuilder2.append(n3.n());
                                        stringBuilder2.append(". No other instances will be loaded at the same time.");
                                        String string = stringBuilder2.toString();
                                        L.b(string);
                                        IronSourceUtils.sendAutomationLog(string);
                                    }
                                    copyOnWriteArrayList.add((Object)n3);
                                    if (!this.r || !n2.h() || n3.h() || copyOnWriteArrayList.size() >= this.q) break;
                                    break block14;
                                }
                                if (n3.a != N.a.b && n3.a != N.a.d) break block15;
                                break block16;
                            }
                            String string = bl ? "a non bidder is being loaded" : "a non bidder was already loaded successfully";
                            StringBuilder stringBuilder3 = new StringBuilder("Advanced Loading: Won't start loading bidder ");
                            stringBuilder3.append(n3.n());
                            stringBuilder3.append(" as ");
                            stringBuilder3.append(string);
                            String string2 = stringBuilder3.toString();
                            L.b(string2);
                            IronSourceUtils.sendAutomationLog(string2);
                            break;
                        }
                        bl3 = false;
                        break block17;
                    }
                    bl3 = true;
                }
                if (!bl3) {
                    if (!n3.g()) continue;
                    bl2 = true;
                    continue;
                }
            }
            bl = true;
        }
        if (copyOnWriteArrayList.size() == 0 && this.k == a.d && !bl) {
            q.a().a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(509, "No ads to show"));
            Object[][] arrobject = new Object[1][];
            Object[] arrobject7 = new Object[]{"errorCode", 509};
            arrobject[0] = arrobject7;
            this.a(2110, arrobject);
            this.a(a.b);
        }
        // MONITOREXIT : l3
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder4 = new StringBuilder("smashesToLoad.size() = ");
        stringBuilder4.append(copyOnWriteArrayList.size());
        ironLog.verbose(stringBuilder4.toString());
        Iterator iterator2 = copyOnWriteArrayList.iterator();
        while (iterator2.hasNext()) {
            this.h((N)iterator2.next());
        }
        return;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : l3
                throw throwable;
            }
        }
    }

    @Override
    public final void a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string, com.ironsource.mediationsdk.adunit.a.a a2, JSONObject jSONObject, JSONObject jSONObject2, int n2, long l2, int n3, String string2) {
        this.e = string;
        this.o = a2;
        this.f = jSONObject;
        this.x = n2;
        this.y = "";
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            Object[][] arrobject = new Object[2][];
            Object[] arrobject2 = new Object[]{"errorCode", n3};
            arrobject[0] = arrobject2;
            arrobject[1] = new Object[]{"reason", string2};
            this.a(88002, arrobject, false);
        }
        this.a(jSONObject2, IronSource.AD_UNIT.INTERSTITIAL);
        if (this.a.a(IronSource.AD_UNIT.INTERSTITIAL)) {
            this.a(2303, new Object[][]{{"auctionId", string}}, false);
            this.a(a.b);
            q.a().a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(525, "Ad unit is capped"));
            return;
        }
        Object[][] arrobject = new Object[1][];
        Object[] arrobject3 = new Object[]{"duration", l2};
        arrobject[0] = arrobject3;
        this.a(2301, arrobject, false);
        this.a(list);
        this.h();
    }

    final void a(boolean bl) {
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("Should Track Network State: ");
        stringBuilder.append(bl);
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 0);
        this.z = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void b(N n2) {
        L l2 = this;
        synchronized (l2) {
            L.a(n2, "onInterstitialAdClosed");
            int n3 = this.A.a(IronSource.AD_UNIT.INTERSTITIAL);
            Object[][] arrobject = new Object[1][];
            Object[] arrobject2 = new Object[]{"sessionDepth", n3};
            arrobject[0] = arrobject2;
            this.b(2204, n2, arrobject);
            this.B.b(IronSource.AD_UNIT.INTERSTITIAL);
            u.a().c(this.c);
            this.a(a.b);
            return;
        }
    }

    @Override
    public final void b(IronSourceError ironSourceError, N n2) {
        Object[][] arrobject = new Object[1][];
        Object[] arrobject2 = new Object[]{"reason", ironSourceError.getErrorMessage()};
        arrobject[0] = arrobject2;
        this.a(2206, n2, arrobject);
    }

    @Override
    public final void c(N n2) {
        L.a(n2, "onInterstitialAdShowSucceeded");
        u.a().d(this.c);
        this.b(2202, n2);
    }

    public final void d() {
        L l2 = this;
        synchronized (l2) {
            if (this.k == a.f) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "loadInterstitial: load cannot be invoked while showing an ad", 3);
                IronSourceError ironSourceError = new IronSourceError(1037, "loadInterstitial: load cannot be invoked while showing an ad");
                u.a().a(ironSourceError);
                return;
            }
            if (this.k != a.b && this.k != a.e || q.a().a(IronSource.AD_UNIT.INTERSTITIAL)) {
                L.b("loadInterstitial: load is already in progress");
                return;
            }
            this.e = "";
            this.p = "";
            this.f = null;
            this.a(IronSource.AD_UNIT.INTERSTITIAL);
            this.a_();
            this.a(2001, null, false);
            this.w = new Date().getTime();
            if (this.t) {
                if (!this.n.isEmpty()) {
                    this.v.a(this.n);
                    this.n.clear();
                }
                this.a();
                return;
            }
            this.f();
            this.h();
            return;
        }
    }

    @Override
    public final void d(N n2) {
        L.a(n2, "onInterstitialAdClicked");
        u.a().e(this.c);
        this.b(2006, n2);
    }

    @Override
    public final void e(N n2) {
        L.a(n2, "onInterstitialAdVisible");
    }

    public final boolean e() {
        L l2 = this;
        synchronized (l2) {
            block5 : {
                a a2;
                a a3;
                if ((!this.z || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && (a3 = this.k) == (a2 = a.e)) break block5;
                return false;
            }
            try {
                Iterator iterator = this.l.iterator();
                while (iterator.hasNext()) {
                    boolean bl = ((N)iterator.next()).g();
                    if (!bl) continue;
                }
            }
            catch (Throwable throwable) {}
            {
                throw throwable;
            }
            return true;
            return false;
        }
    }

    @Override
    public final void f(N n2) {
        this.a(2205, n2);
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        private static final /* synthetic */ a[] g;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a = a6 = new a();
            b = a4 = new a();
            c = a7 = new a();
            d = a2 = new a();
            e = a3 = new a();
            f = a5 = new a();
            g = new a[]{a6, a4, a7, a2, a3, a5};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])g.clone();
        }
    }

}

