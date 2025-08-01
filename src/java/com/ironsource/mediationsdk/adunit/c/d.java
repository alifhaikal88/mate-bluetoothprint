/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.AsyncTask
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.e.c
 *  com.ironsource.mediationsdk.h
 *  com.ironsource.mediationsdk.h$a
 *  com.ironsource.mediationsdk.impressionData.ImpressionData
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.utils.a
 *  com.ironsource.mediationsdk.utils.c
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.mediationsdk.utils.j
 *  com.ironsource.mediationsdk.utils.l
 *  com.ironsource.mediationsdk.utils.m
 *  com.ironsource.mediationsdk.utils.m$a
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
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
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.S;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.e;
import com.ironsource.mediationsdk.adunit.b.i;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.c.b.c;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.b;
import com.ironsource.mediationsdk.bidding.d;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.g;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.k;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.q;
import com.ironsource.mediationsdk.r;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.l;
import com.ironsource.mediationsdk.utils.m;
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
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public abstract class d<Smash extends com.ironsource.mediationsdk.adunit.d.a.c<?>, Listener extends AdapterAdListener>
implements com.ironsource.environment.j,
S,
com.ironsource.mediationsdk.adunit.b.c,
c,
com.ironsource.mediationsdk.adunit.e.d,
b,
com.ironsource.mediationsdk.bidding.b,
com.ironsource.mediationsdk.d {
    private Boolean A;
    private com.ironsource.mediationsdk.d.c B;
    private a.a C = MediationServices.getEditor().getSessionDepthServiceEditor();
    private boolean D;
    private com.ironsource.mediationsdk.testSuite.c E;
    private AtomicBoolean F = new AtomicBoolean(false);
    private h a;
    protected com.ironsource.mediationsdk.adunit.e.c<Smash> b;
    protected ConcurrentHashMap<String, com.ironsource.mediationsdk.adunit.a.a> c;
    protected ConcurrentHashMap<String, h.a> d;
    protected f e;
    protected int f;
    protected String g = "";
    protected JSONObject h;
    protected Placement i;
    protected boolean j = false;
    protected com.ironsource.mediationsdk.utils.d k;
    protected com.ironsource.mediationsdk.adunit.c.a.a l;
    protected a m;
    protected com.ironsource.mediationsdk.adunit.c.a n;
    protected r o;
    protected com.ironsource.mediationsdk.adunit.b.d p;
    protected com.ironsource.mediationsdk.adunit.c.d.a q;
    protected final Object r = new Object();
    final com.ironsource.mediationsdk.services.a s = MediationServices.getProvider().getSessionDepthService();
    private com.ironsource.mediationsdk.adunit.a.a t;
    private NetworkStateReceiver u;
    private m v;
    private com.ironsource.mediationsdk.utils.d w;
    private com.ironsource.mediationsdk.utils.a x;
    private IronSourceSegment y;
    private long z = 0L;

    public d(com.ironsource.mediationsdk.adunit.c.a.a a2, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("adUnit = ");
        stringBuilder.append((Object)a2.a());
        stringBuilder.append(", loading mode = ");
        stringBuilder.append((Object)a2.h().a);
        ironLog.verbose(stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append((Object)a2.a());
        stringBuilder2.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(stringBuilder2.toString());
        com.ironsource.mediationsdk.utils.d d2 = new com.ironsource.mediationsdk.utils.d();
        this.y = ironSourceSegment;
        this.l = a2;
        this.p = new com.ironsource.mediationsdk.adunit.b.d(a2.a(), d.b.a, this);
        this.q = this.b();
        this.n = new com.ironsource.mediationsdk.adunit.c.a(this.l.h(), this);
        this.a(a.a);
        this.B = c2;
        this.b = new com.ironsource.mediationsdk.adunit.e.c((List)this.l.d().k, this.l.d().e, (com.ironsource.mediationsdk.adunit.e.d)this);
        this.p.b.a(this.e(), this.l.h().a.toString());
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
        this.i = null;
        this.k();
        this.h = new JSONObject();
        if (this.l.m()) {
            this.e = new f(new g(this.l.d(), bl, IronSourceUtils.getSessionId()));
        }
        this.a = new h(this.l.c(), this.l.d().d);
        this.t();
        this.u();
        this.w = new com.ironsource.mediationsdk.utils.d();
        this.a(a.b);
        this.o = new r(a2.g(), this);
        this.x = new com.ironsource.mediationsdk.utils.a();
        this.p.b.a(com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)d2));
        if (this.l.h().b()) {
            IronLog.INTERNAL.verbose("first automatic load");
            this.i();
        }
    }

    private void A() {
        IronLog.INTERNAL.verbose(this.a((String)null));
        AsyncTask.execute((Runnable)new Runnable(this){
            private /* synthetic */ d a;
            {
                this.a = d2;
            }

            public final void run() {
                this.a.h = new JSONObject();
                this.a.p.e.a();
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                StringBuilder stringBuilder = new StringBuilder();
                ArrayList arrayList2 = new ArrayList();
                d.a(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                if (this.a.l.i()) {
                    d.b(this.a, (Map)hashMap, (List)arrayList, stringBuilder, (List)arrayList2);
                    return;
                }
                this.a.a((Map<String, Object>)((Map)hashMap), (List<String>)((List)arrayList), stringBuilder.toString());
            }
        });
    }

    private void B() {
        this.x.a(this.l.a(), false);
    }

    private static String C() {
        StringBuilder stringBuilder = new StringBuilder("fallback_");
        stringBuilder.append(System.currentTimeMillis());
        return stringBuilder.toString();
    }

    private static BaseAdAdapter<?, Listener> a(NetworkSettings networkSettings, IronSource.AD_UNIT aD_UNIT) {
        BaseAdAdapter<?, ?> baseAdAdapter = com.ironsource.mediationsdk.c.a().b(networkSettings, aD_UNIT);
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    private Smash a(com.ironsource.mediationsdk.adunit.a.a a2, String string2) {
        NetworkSettings networkSettings = this.l.a(a2.a());
        if (networkSettings != null) {
            com.ironsource.mediationsdk.c.a().a(networkSettings, this.l.a());
            BaseAdAdapter<?, Listener> baseAdAdapter = d.a(networkSettings, this.l.a());
            if (baseAdAdapter != null) {
                Smash Smash = this.a(networkSettings, baseAdAdapter, this.s.a(this.l.a()), string2);
                this.c.put((Object)((com.ironsource.mediationsdk.adunit.d.a.c)Smash).n(), (Object)a2);
                this.d.put((Object)a2.a(), (Object)h.a.a);
                return Smash;
            }
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("addSmashToWaterfall - could not load ad adapter for ");
            stringBuilder.append(networkSettings.getProviderInstanceName());
            ironLog.error(this.a(stringBuilder.toString()));
        } else {
            StringBuilder stringBuilder = new StringBuilder("could not find matching provider settings for auction response item - item = ");
            stringBuilder.append(a2.a());
            stringBuilder.append(" state = ");
            stringBuilder.append((Object)this.m);
            String string3 = stringBuilder.toString();
            IronLog.INTERNAL.error(this.a(string3));
            this.p.g.a(string3);
        }
        return null;
    }

    private static String a(com.ironsource.mediationsdk.adunit.a.a a2, int n2) {
        Object[] arrobject = new Object[]{n2, a2.a()};
        return String.format((String)"%s%s", (Object[])arrobject);
    }

    private String a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("waterfall.size() = ");
        stringBuilder.append(list.size());
        ironLog.verbose(this.a(stringBuilder.toString()));
        this.c.clear();
        this.d.clear();
        StringBuilder stringBuilder2 = new StringBuilder();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            com.ironsource.mediationsdk.adunit.a.a a2 = (com.ironsource.mediationsdk.adunit.a.a)list.get(i2);
            Smash Smash = this.a(a2, string2);
            if (Smash != null) {
                copyOnWriteArrayList.add(Smash);
                stringBuilder2.append(d.a(a2, ((com.ironsource.mediationsdk.adunit.d.a.c)Smash).l()));
            }
            if (i2 == -1 + list.size()) continue;
            stringBuilder2.append(",");
        }
        this.b.a(this.l.h().a, copyOnWriteArrayList, string2);
        StringBuilder stringBuilder3 = new StringBuilder("updateWaterfall() - next waterfall is ");
        stringBuilder3.append((Object)stringBuilder2);
        String string3 = stringBuilder3.toString();
        IronLog.INTERNAL.verbose(this.a(string3));
        return stringBuilder2.toString();
    }

    static /* synthetic */ void a(d d2, NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        Object[] arrobject = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
        ironLog.verbose(d2.a(String.format((String)"Start initializing provider %s on thread %s", (Object[])arrobject)));
        AdData adData = d2.a(networkSettings, d2.l.b());
        AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, d2.l.a());
        if (adapterBaseInterface != null) {
            try {
                adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
            }
            catch (Exception exception) {
                j j2 = d2.p.g;
                StringBuilder stringBuilder = new StringBuilder("initProvider - exception while calling networkAdapter.init with ");
                stringBuilder.append(networkSettings.getProviderName());
                stringBuilder.append(" - ");
                stringBuilder.append((Object)exception);
                j2.n(stringBuilder.toString());
            }
        }
        IronLog ironLog2 = IronLog.INTERNAL;
        Object[] arrobject2 = new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()};
        ironLog2.verbose(d2.a(String.format((String)"Done initializing provider %s on thread %s", (Object[])arrobject2)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(d d2, Map map, List list, StringBuilder stringBuilder, List list2) {
        Iterator iterator = d2.l.c().iterator();
        while (iterator.hasNext()) {
            l l2;
            NetworkSettings networkSettings = (NetworkSettings)iterator.next();
            com.ironsource.mediationsdk.testSuite.c c2 = d2.E;
            if (c2 != null && !c2.a(networkSettings, d2.l.a()) || d2.v.b((m.a)(l2 = new l(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(d2.l.a())))) || !d2.c(networkSettings)) continue;
            AdData adData = d2.a(networkSettings, (String)null);
            if (networkSettings.isBidder(d2.l.a())) {
                String string2;
                j j2;
                AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, d2.l.a());
                if (adapterBaseInterface instanceof com.ironsource.mediationsdk.bidding.c) {
                    if (d2.l.i()) {
                        com.ironsource.mediationsdk.bidding.a a2 = new com.ironsource.mediationsdk.bidding.a(networkSettings.getInstanceType(d2.l.a()), networkSettings.getProviderInstanceName(), adData, (com.ironsource.mediationsdk.bidding.c)adapterBaseInterface, d2, networkSettings);
                        list2.add((Object)a2);
                        continue;
                    }
                    try {
                        Map<String, Object> map2 = ((com.ironsource.mediationsdk.bidding.c)adapterBaseInterface).a(adData);
                        if (map2 != null) {
                            map.put((Object)networkSettings.getProviderInstanceName(), map2);
                            stringBuilder.append(networkSettings.getInstanceType(d2.l.a()));
                            stringBuilder.append(networkSettings.getProviderInstanceName());
                            stringBuilder.append(",");
                            continue;
                        }
                        Map<String, Object> map3 = d2.a(networkSettings, adapterBaseInterface);
                        d2.p.g.a(map3, "Missing bidding data");
                        continue;
                    }
                    catch (Exception exception) {
                        j2 = d2.p.g;
                        StringBuilder stringBuilder2 = new StringBuilder("prepareAuctionCandidates - exception for ");
                        stringBuilder2.append(networkSettings.getProviderName());
                        stringBuilder2.append(" while calling networkAdapter.getBiddingData - ");
                        stringBuilder2.append((Object)exception);
                        string2 = stringBuilder2.toString();
                    }
                } else {
                    StringBuilder stringBuilder3;
                    String string3;
                    if (adapterBaseInterface == null) {
                        stringBuilder3 = new StringBuilder("prepareAuctionCandidates - could not load network adapter ");
                        string3 = networkSettings.getProviderName();
                    } else {
                        stringBuilder3 = new StringBuilder("network adapter ");
                        stringBuilder3.append(networkSettings.getProviderName());
                        string3 = " does not implementing BiddingDataInterface";
                    }
                    stringBuilder3.append(string3);
                    string2 = stringBuilder3.toString();
                    j2 = d2.p.g;
                }
                j2.n(string2);
                continue;
            }
            list.add((Object)networkSettings.getProviderInstanceName());
            stringBuilder.append(networkSettings.getInstanceType(d2.l.a()));
            stringBuilder.append(networkSettings.getProviderInstanceName());
            stringBuilder.append(",");
        }
        return;
    }

    private void a(Smash Smash) {
        IronLog.INTERNAL.verbose(this.a((String)null));
        com.ironsource.mediationsdk.adunit.a.a a2 = this.c((com.ironsource.mediationsdk.adunit.d.a.c<?>)Smash);
        if (a2 != null) {
            String string2 = a2.b();
            Map<String, Object> map = com.ironsource.mediationsdk.d.c.a(a2.c());
            map.put((Object)"adUnit", (Object)this.l.a());
            ((com.ironsource.mediationsdk.adunit.d.a.c)Smash).a(string2);
            ((com.ironsource.mediationsdk.adunit.d.a.c)Smash).b(string2, map);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("loadSmash - missing auctionResponseItem for ");
        stringBuilder.append(((com.ironsource.mediationsdk.adunit.d.a.c)Smash).n());
        stringBuilder.append(" state = ");
        stringBuilder.append((Object)this.m);
        String string3 = stringBuilder.toString();
        com.ironsource.mediationsdk.adunit.b.d d2 = this.p;
        if (d2 != null) {
            d2.g.n(string3);
        }
    }

    private void a(Map<String, Object> map, List<String> list, String string2) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("auction waterfallString = ");
        stringBuilder.append(string2);
        ironLog.verbose(this.a(stringBuilder.toString()));
        if (map.size() == 0 && list.size() == 0) {
            IronLog.INTERNAL.verbose(this.a("auction failed - no candidates"));
            this.p.e.a(0L, 1005, "No candidates available for auctioning");
            this.a(com.ironsource.mediationsdk.adunit.a.a.d(this.l.a()), "no available ad to load", false);
            return;
        }
        this.p.e.a(string2);
        if (this.e != null) {
            int n2 = this.s.a(this.l.a());
            k k2 = new k(this.l.a());
            k2.b(IronSourceUtils.isEncryptedResponse());
            k2.a(map);
            k2.a(list);
            k2.a(this.a);
            k2.a(n2);
            k2.a(this.y);
            k2.d(this.D);
            com.ironsource.mediationsdk.testSuite.c c2 = this.E;
            boolean bl = false;
            if (c2 != null) {
                boolean bl2 = c2.a();
                bl = false;
                if (bl2) {
                    bl = true;
                }
            }
            k2.e(bl);
            this.a(ContextProvider.getInstance().getApplicationContext(), k2, this);
            return;
        }
        IronLog.INTERNAL.error(this.a("mAuctionHandler is null"));
    }

    private void b(com.ironsource.mediationsdk.adunit.a.a a2, String string2) {
        if (a2 != null) {
            ImpressionData impressionData = a2.a(string2);
            if (impressionData != null) {
                for (ImpressionDataListener impressionDataListener : new HashSet(this.B.b())) {
                    IronLog ironLog = IronLog.CALLBACK;
                    StringBuilder stringBuilder = new StringBuilder("onImpressionSuccess ");
                    stringBuilder.append(impressionDataListener.getClass().getSimpleName());
                    stringBuilder.append(": ");
                    stringBuilder.append((Object)impressionData);
                    ironLog.info(this.a(stringBuilder.toString()));
                    impressionDataListener.onImpressionSuccess(impressionData);
                }
            }
            return;
        }
        IronLog.INTERNAL.verbose(this.a("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
        com.ironsource.mediationsdk.adunit.b.d d2 = this.p;
        if (d2 != null) {
            d2.g.n("reportImpressionDataToPublisher - no auctionResponseItem or listener");
        }
    }

    static /* synthetic */ void b(d d2, Map map, List list, StringBuilder stringBuilder, List list2) {
        if (list2.isEmpty()) {
            d2.a((Map<String, Object>)map, (List<String>)list, stringBuilder.toString());
            return;
        }
        com.ironsource.mediationsdk.bidding.d d3 = new com.ironsource.mediationsdk.bidding.d();
        d.a a2 = new d.a(d2, map, stringBuilder, list){
            private /* synthetic */ Map a;
            private /* synthetic */ StringBuilder b;
            private /* synthetic */ List c;
            private /* synthetic */ d d;
            {
                this.d = d2;
                this.a = map;
                this.b = stringBuilder;
                this.c = list;
            }

            @Override
            public final void a(String string2) {
                this.d.p.d.a(string2);
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b.toString());
            }

            @Override
            public final void a(List<com.ironsource.mediationsdk.utils.j> list, long l2, List<String> list2) {
                this.d.p.d.a(l2);
                for (com.ironsource.mediationsdk.utils.j j2 : list) {
                    NetworkSettings networkSettings = this.d.l.a(j2.b());
                    AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, this.d.l.a());
                    Map<String, Object> map = this.d.a(networkSettings, adapterBaseInterface);
                    if (j2.c() != null) {
                        this.a.put((Object)j2.b(), (Object)j2.c());
                        StringBuilder stringBuilder = this.b;
                        stringBuilder.append(j2.a());
                        stringBuilder.append(j2.b());
                        stringBuilder.append(",");
                        this.d.p.d.a(map, j2.d());
                        continue;
                    }
                    this.d.p.d.a(map, j2.d(), j2.e());
                }
                for (String string2 : list2) {
                    NetworkSettings networkSettings = this.d.l.a(string2);
                    AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, this.d.l.a());
                    Map<String, Object> map = this.d.a(networkSettings, adapterBaseInterface);
                    this.d.p.d.b(map, l2);
                }
                this.d.a((Map<String, Object>)this.a, (List<String>)this.c, this.b.toString());
            }
        };
        d2.p.d.a();
        d3.a((List<com.ironsource.mediationsdk.bidding.a>)list2, a2, d2.l.j(), TimeUnit.MILLISECONDS);
    }

    private void b(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        if (!this.l.m()) {
            return;
        }
        com.ironsource.mediationsdk.adunit.a.a a2 = this.c(c2);
        if (a2 != null) {
            com.ironsource.mediationsdk.adunit.e.c<Smash> c3 = this.b;
            c3.a(c3.b, a2.a(this.n()));
        }
    }

    private com.ironsource.mediationsdk.adunit.a.a c(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        return (com.ironsource.mediationsdk.adunit.a.a)this.c.get((Object)c2.n());
    }

    private boolean c(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, this.l.a());
        if (adapterBaseInterface instanceof AdapterSettingsInterface) {
            return this.b.a(this.l.h().a, networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), ((AdapterSettingsInterface)adapterBaseInterface).getLoadWhileShowSupportedState(networkSettings), adapterBaseInterface, this.l.a());
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean q() {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m != a.d) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean r() {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m != a.c) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean s() {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m == a.d) return true;
            if (this.m != a.e) return false;
            return true;
        }
    }

    private void t() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.l.c()) {
            arrayList.add((Object)new l(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.l.a())));
        }
        this.v = new m((List)arrayList);
    }

    private void u() {
        IronLog.INTERNAL.verbose(this.a((String)null));
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.l.c()) {
            boolean bl = !com.ironsource.mediationsdk.adunit.e.c.a((AdapterBaseInterface)com.ironsource.mediationsdk.c.a().a(networkSettings, this.l.a()), (IronSource.AD_UNIT)this.l.a(), (String)networkSettings.getProviderInstanceName()) && (networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.l.a()));
            if (!bl) continue;
            arrayList.add((Object)new Runnable(this, networkSettings){
                private /* synthetic */ NetworkSettings a;
                private /* synthetic */ d b;
                {
                    this.b = d2;
                    this.a = networkSettings;
                }

                public final void run() {
                    d.a(this.b, this.a);
                }
            });
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.l.k(), this.l.l(), (List<? extends Runnable>)arrayList);
    }

    private void v() {
        IronLog.INTERNAL.verbose(this.a((String)null));
        this.a(this.w(), d.C());
    }

    private List<com.ironsource.mediationsdk.adunit.a.a> w() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.l.c()) {
            l l2;
            if (networkSettings.isBidder(this.l.a()) || !this.c(networkSettings) || this.v.b((m.a)(l2 = new l(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.l.a()))))) continue;
            copyOnWriteArrayList.add((Object)new com.ironsource.mediationsdk.adunit.a.a(l2.n()));
        }
        return copyOnWriteArrayList;
    }

    private void x() {
        com.ironsource.mediationsdk.adunit.e.g<Smash> g2 = this.y();
        if (g2.a()) {
            this.a(509, "Mediation No fill", false);
        }
        Iterator iterator = g2.c().iterator();
        while (iterator.hasNext()) {
            this.a((com.ironsource.mediationsdk.adunit.d.a.c)iterator.next());
        }
    }

    private com.ironsource.mediationsdk.adunit.e.g<Smash> y() {
        IronLog.INTERNAL.verbose();
        List list = this.b.a();
        return new com.ironsource.mediationsdk.adunit.e.f(this.l).c(list, (Map<String, com.ironsource.mediationsdk.adunit.a.a>)this.c);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z() {
        Object object;
        IronLog.INTERNAL.verbose(this.a((String)null));
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m == a.c) {
                return;
            }
            this.a(a.c);
        }
        this.F.set(false);
        long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.w);
        long l3 = this.l.d().g - l2;
        if (l3 > 0L) {
            new Timer().schedule(new TimerTask(this){
                private /* synthetic */ d a;
                {
                    this.a = d2;
                }

                public final void run() {
                    this.a.A();
                }
            }, l3);
            return;
        }
        this.A();
    }

    protected AdData a(NetworkSettings networkSettings, String string2) {
        return AdData.createAdDataForNetworkAdapter(this.a(networkSettings), this.l.a(), string2);
    }

    protected abstract Smash a(NetworkSettings var1, BaseAdAdapter<?, Listener> var2, int var3, String var4);

    protected final String a(String string2) {
        String string3 = this.l.a().name();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string3;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" - ");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    @Override
    public Map<String, Object> a(com.ironsource.mediationsdk.adunit.b.b b2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"provider", (Object)"Mediation");
        int n2 = 1;
        hashMap.put((Object)"programmatic", (Object)n2);
        JSONObject jSONObject = this.h;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put((Object)"genericParams", (Object)this.h);
        }
        hashMap.put((Object)"sessionDepth", (Object)this.s.a(this.l.a()));
        boolean bl = b2 == com.ironsource.mediationsdk.adunit.b.b.g || b2 == com.ironsource.mediationsdk.adunit.b.b.i || b2 == com.ironsource.mediationsdk.adunit.b.b.j || b2 == com.ironsource.mediationsdk.adunit.b.b.M || b2 == com.ironsource.mediationsdk.adunit.b.b.L || b2 == com.ironsource.mediationsdk.adunit.b.b.R;
        if (bl) {
            hashMap.put((Object)"auctionTrials", (Object)this.f);
            if (!TextUtils.isEmpty((CharSequence)this.g)) {
                hashMap.put((Object)"auctionFallback", (Object)this.g);
            }
        }
        if (b2 == com.ironsource.mediationsdk.adunit.b.b.a || b2 == com.ironsource.mediationsdk.adunit.b.b.e || b2 == com.ironsource.mediationsdk.adunit.b.b.K || b2 == com.ironsource.mediationsdk.adunit.b.b.N || b2 == com.ironsource.mediationsdk.adunit.b.b.D || b2 == com.ironsource.mediationsdk.adunit.b.b.E || b2 == com.ironsource.mediationsdk.adunit.b.b.F || b2 == com.ironsource.mediationsdk.adunit.b.b.G || b2 == com.ironsource.mediationsdk.adunit.b.b.H || b2 == com.ironsource.mediationsdk.adunit.b.b.I || b2 == com.ironsource.mediationsdk.adunit.b.b.J) {
            n2 = 0;
        }
        if (n2 != 0 && !TextUtils.isEmpty((CharSequence)this.b.b)) {
            hashMap.put((Object)"auctionId", (Object)this.b.b);
        }
        return hashMap;
    }

    Map<String, Object> a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put((Object)"provider", (Object)networkSettings.getProviderDefaultInstance());
            hashMap.put((Object)"providerAdapterVersion", (Object)adapterBaseInterface.getAdapterVersion());
            hashMap.put((Object)"providerSDKVersion", (Object)adapterBaseInterface.getNetworkSDKVersion());
            hashMap.put((Object)"spId", (Object)networkSettings.getSubProviderId());
            hashMap.put((Object)"instanceType", (Object)networkSettings.getInstanceType(this.l.a()));
            hashMap.put((Object)"programmatic", (Object)1);
            return hashMap;
        }
        catch (Exception exception) {
            IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("getProviderEventData ");
            stringBuilder.append(networkSettings.getProviderDefaultInstance());
            ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
            return hashMap;
        }
    }

    protected abstract JSONObject a(NetworkSettings var1);

    @Override
    public final void a() {
        if (this.l.h().b()) {
            this.a(a.b);
            this.a(false, true);
            this.i();
        }
    }

    @Override
    public final void a(int n2) {
        j j2 = this.p.g;
        StringBuilder stringBuilder = new StringBuilder("waterfalls hold too many with size = ");
        stringBuilder.append(n2);
        j2.o(stringBuilder.toString());
    }

    @Override
    public final void a(int n2, String string2, int n3, String string3, long l2) {
        IronLog.INTERNAL.verbose(this.a((String)null));
        if (this.r()) {
            StringBuilder stringBuilder = new StringBuilder("Auction failed | moving to fallback waterfall (error ");
            stringBuilder.append(n2);
            stringBuilder.append(" - ");
            stringBuilder.append(string2);
            stringBuilder.append(")");
            String string4 = stringBuilder.toString();
            IronLog.INTERNAL.verbose(this.a(string4));
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.f());
            stringBuilder2.append(": ");
            stringBuilder2.append(string4);
            IronSourceUtils.sendAutomationLog(stringBuilder2.toString());
            this.f = n3;
            this.g = string3;
            this.h = new JSONObject();
            this.v();
            this.p.e.a(l2, n2, string2);
            this.a(a.d);
            this.x();
            return;
        }
        j j2 = this.p.g;
        StringBuilder stringBuilder = new StringBuilder("unexpected auction fail - error = ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        stringBuilder.append(" state = ");
        stringBuilder.append((Object)((Object)this.m));
        j2.e(stringBuilder.toString());
    }

    protected void a(int n2, String string2, boolean bl) {
        this.a(a.b);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("errorCode = ");
        stringBuilder.append(n2);
        stringBuilder.append(", errorReason = ");
        stringBuilder.append(string2);
        ironLog.verbose(this.a(stringBuilder.toString()));
        if (this.l.h().a()) {
            if (!bl) {
                long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.k);
                this.p.c.a(l2, n2, string2);
            }
            this.a(new IronSourceError(n2, string2), false);
        } else {
            if (!bl) {
                this.p.g.a(n2, string2);
            }
            this.a(false, false);
        }
        com.ironsource.mediationsdk.adunit.c.a a2 = this.n;
        if (a2.a.b()) {
            IronLog.INTERNAL.verbose();
            a2.a(a2.a.c);
        }
    }

    protected void a(Context context, k k2, com.ironsource.mediationsdk.d d2) {
        f f2 = this.e;
        if (f2 != null) {
            f2.a(context, k2, d2);
            return;
        }
        IronLog.INTERNAL.error(this.a("mAuctionHandler is null"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Context context, boolean bl) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("track = ");
        stringBuilder.append(bl);
        ironLog.verbose(this.a(stringBuilder.toString()));
        try {
            this.j = bl;
            if (bl) {
                if (this.u == null) {
                    this.u = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver((BroadcastReceiver)this.u, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                return;
            }
            if (this.u != null) {
                context.getApplicationContext().unregisterReceiver((BroadcastReceiver)this.u);
            }
            return;
        }
        catch (Exception exception) {
            IronLog ironLog2 = IronLog.INTERNAL;
            StringBuilder stringBuilder2 = new StringBuilder("Got an error from receiver with message: ");
            stringBuilder2.append(exception.getMessage());
            ironLog2.error(stringBuilder2.toString());
            return;
        }
    }

    public final void a(IronSourceSegment ironSourceSegment) {
        this.y = ironSourceSegment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void a(a a2) {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            this.m = a2;
            return;
        }
    }

    protected final void a(com.ironsource.mediationsdk.adunit.c.d.a a2) {
        this.q = a2;
    }

    protected void a(com.ironsource.mediationsdk.adunit.d.a.c<?> c2, AdInfo adInfo) {
        this.q.a(adInfo);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void a(IronSourceError ironSourceError, com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        Smash Smash;
        com.ironsource.mediationsdk.adunit.e.g<Smash> g2;
        Object object;
        block13 : {
            Object object2;
            Object object3 = object2 = this.r;
            // MONITORENTER : object3
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(c2.o());
            stringBuilder.append(" - error = ");
            stringBuilder.append((Object)ironSourceError);
            ironLog.verbose(this.a(stringBuilder.toString()));
            if (c2.q().equals((Object)this.b.b) && this.m != a.c) {
                this.d.put((Object)c2.n(), (Object)h.a.b);
                if (!this.q()) {
                    if (!this.j()) return;
                }
                if ((g2 = this.y()).a()) {
                    this.a(509, "Mediation No fill", false);
                    // MONITOREXIT : object3
                    return;
                }
                // MONITOREXIT : object3
                break block13;
            }
            StringBuilder stringBuilder2 = new StringBuilder("onAdLoadFailed was invoked from ");
            stringBuilder2.append(c2.n());
            stringBuilder2.append(" with state =");
            stringBuilder2.append((Object)((Object)this.m));
            stringBuilder2.append(" auctionId: ");
            stringBuilder2.append(c2.q());
            stringBuilder2.append(" and the current id is ");
            stringBuilder2.append(this.b.b);
            String string2 = stringBuilder2.toString();
            IronLog.INTERNAL.verbose(string2);
            this.p.g.h(string2);
            // MONITOREXIT : object3
            return;
        }
        if (g2 == null) {
            return;
        }
        Object object4 = object = this.r;
        // MONITORENTER : object4
        if (g2.b() && this.s() && (Smash = new com.ironsource.mediationsdk.adunit.e.f<Smash>(this.l).b(this.b.a(), (Map<String, com.ironsource.mediationsdk.adunit.a.a>)this.c)) != null) {
            this.i((com.ironsource.mediationsdk.adunit.d.a.c<?>)Smash);
        }
        // MONITOREXIT : object4
        Iterator iterator = g2.c().iterator();
        while (iterator.hasNext()) {
            this.a((com.ironsource.mediationsdk.adunit.d.a.c)iterator.next());
        }
    }

    protected void a(IronSourceError ironSourceError, boolean bl) {
        q.a().a(this.l.a(), ironSourceError, bl);
    }

    public final void a(com.ironsource.mediationsdk.testSuite.c c2) {
        this.E = c2;
        boolean bl = c2 != null;
        this.D = bl;
        this.A = null;
    }

    @Override
    public final void a(List<com.ironsource.mediationsdk.adunit.a.a> list, String string2, com.ironsource.mediationsdk.adunit.a.a a2, JSONObject jSONObject, JSONObject jSONObject2, int n2, long l2, int n3, String string3) {
        IronLog.INTERNAL.verbose(this.a((String)null));
        if (this.r()) {
            this.g = "";
            this.f = n2;
            this.t = a2;
            this.h = jSONObject;
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                this.p.g.b(n3, string3);
            }
            boolean bl = false;
            if (jSONObject2 != null) {
                bl = jSONObject2.optBoolean("isAdUnitCapped", false);
            }
            this.x.a(this.l.a(), bl);
            if (this.x.a(this.l.a())) {
                this.p.e.c(string2);
                this.a(525, "Ad unit is capped", true);
                return;
            }
            String string4 = this.a(list, string2);
            this.p.e.a(l2);
            this.p.e.b(string4);
            this.a(a.d);
            this.x();
            return;
        }
        j j2 = this.p.g;
        StringBuilder stringBuilder = new StringBuilder("unexpected auction success for auctionId - ");
        stringBuilder.append(string2);
        stringBuilder.append(" state = ");
        stringBuilder.append((Object)((Object)this.m));
        j2.d(stringBuilder.toString());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void a(boolean bl) {
        if (!this.j) return;
        if (this.l.h().a()) {
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("network availability changed to - ");
        stringBuilder.append(bl);
        ironLog.verbose(stringBuilder.toString());
        Boolean bl2 = this.A;
        if (bl2 == null) {
            return;
        }
        boolean bl3 = true;
        if (!bl || bl2.booleanValue() || !this.g()) {
            if (bl) return;
            if (this.A == false) return;
        }
        if (!bl3) return;
        this.a(bl, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void a(boolean bl, boolean bl2) {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            Boolean bl3 = this.A;
            if (bl3 == null || bl3 != bl) {
                this.A = bl;
                long l2 = this.z;
                long l3 = 0L;
                if (l2 != l3) {
                    l3 = new Date().getTime() - this.z;
                }
                this.z = new Date().getTime();
                this.p.c.a(bl, l3, bl2);
                com.ironsource.mediationsdk.adunit.c.d.a a2 = this.q;
                com.ironsource.mediationsdk.adunit.e.c<Smash> c2 = this.b;
                a2.a(bl, c2.a(c2.b));
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final boolean a(a a2, a a3) {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m != a2) return false;
            boolean bl = true;
            this.m = a3;
            return bl;
        }
    }

    protected abstract com.ironsource.mediationsdk.adunit.c.d.a b();

    @Override
    public final void b(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterface = com.ironsource.mediationsdk.c.a().a(networkSettings, this.l.a());
        if (adapterBaseInterface != null) {
            Map<String, Object> map = this.a(networkSettings, adapterBaseInterface);
            this.p.d.a(map);
        }
    }

    protected abstract boolean c();

    @Override
    public void d() {
        IronLog.INTERNAL.verbose(this.a((String)null));
        this.i();
    }

    protected void d(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        this.q.c(this.b.a(c2.q()));
    }

    abstract String e();

    protected void e(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        if (this.l.h().a()) {
            this.a(c2, this.b.a(c2.q()));
            return;
        }
        this.a(true, false);
    }

    protected abstract String f();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void f(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        Object object;
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        if (!c2.q().equals((Object)this.b.b)) {
            StringBuilder stringBuilder = new StringBuilder("invoked from ");
            stringBuilder.append(c2.n());
            stringBuilder.append(" with state = ");
            stringBuilder.append((Object)((Object)this.m));
            stringBuilder.append(" auctionId: ");
            stringBuilder.append(c2.q());
            stringBuilder.append(" and the current id is ");
            stringBuilder.append(this.b.b);
            String string2 = stringBuilder.toString();
            IronLog.INTERNAL.verbose(string2);
            this.p.g.f(string2);
            return;
        }
        List list = this.b.a();
        com.ironsource.mediationsdk.adunit.e.f<Smash> f2 = new com.ironsource.mediationsdk.adunit.e.f<Smash>(this.l);
        boolean bl = f2.a(c2, list, (Map<String, com.ironsource.mediationsdk.adunit.a.a>)this.c);
        Object object2 = object = this.r;
        synchronized (object2) {
            if (bl && this.s()) {
                this.i(c2);
                this.b(c2);
            } else if (f2.a(list)) {
                Smash Smash = f2.b(list, (Map<String, com.ironsource.mediationsdk.adunit.a.a>)this.c);
                this.i((com.ironsource.mediationsdk.adunit.d.a.c<?>)Smash);
                this.b((com.ironsource.mediationsdk.adunit.d.a.c<?>)Smash);
            }
        }
        this.d.put((Object)c2.n(), (Object)h.a.c);
        if (this.a(a.d, a.e)) {
            long l2 = com.ironsource.mediationsdk.utils.d.a((com.ironsource.mediationsdk.utils.d)this.k);
            if (this.c()) {
                this.p.c.a(l2);
            } else {
                this.p.c.a(l2, this.p());
            }
            if (this.l.h().b()) {
                this.o.a(0L);
            }
            this.e(c2);
        }
    }

    @Override
    public final void g(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        this.p.f.b(this.n());
        this.b.a(c2);
        this.v.a(c2);
        if (this.v.b(c2)) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(c2.n());
            stringBuilder.append(" was session capped");
            ironLog.verbose(this.a(stringBuilder.toString()));
            c2.i();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(c2.n());
            stringBuilder2.append(" was session capped");
            IronSourceUtils.sendAutomationLog(stringBuilder2.toString());
        }
        com.ironsource.mediationsdk.utils.j.b((Context)ContextProvider.getInstance().getApplicationContext(), (String)this.n(), (IronSource.AD_UNIT)this.l.a());
        if (com.ironsource.mediationsdk.utils.j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)this.n(), (IronSource.AD_UNIT)this.l.a())) {
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("placement ");
            stringBuilder.append(this.n());
            stringBuilder.append(" is capped");
            ironLog.verbose(this.a(stringBuilder.toString()));
            this.p.f.j(this.n());
        }
        this.C.b(this.l.a());
        if (this.l.m()) {
            com.ironsource.mediationsdk.adunit.a.a a2 = this.c(c2);
            if (a2 != null) {
                this.b(c2);
                f.a(a2, c2.l(), this.t, this.n());
                this.d.put((Object)c2.n(), (Object)h.a.e);
                if (this.l()) {
                    this.b(a2, this.n());
                }
            } else {
                String string2 = c2.n();
                StringBuilder stringBuilder = new StringBuilder("showing instance missing from waterfall - ");
                stringBuilder.append(string2);
                String string3 = stringBuilder.toString();
                IronLog.INTERNAL.verbose(this.a(string3));
                this.p.g.a(1011, string3, string2);
            }
        }
        this.d(c2);
        if (this.l.h().b()) {
            this.a(false, false);
        }
        com.ironsource.mediationsdk.adunit.c.a a3 = this.n;
        if (a3.a.a == a.a.d) {
            IronLog.INTERNAL.verbose();
            a3.a(a3.a.b);
        }
    }

    protected boolean g() {
        return false;
    }

    @Override
    public final void h(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        IronLog.INTERNAL.verbose(this.a(c2.o()));
        this.p.f.c(this.n());
        this.q.a(this.i, this.b.a(c2.q()));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void i() {
        Object object;
        IronLog.INTERNAL.verbose(this.a((String)null));
        Object object2 = object = this.r;
        // MONITORENTER : object2
        if (this.l.h().b() && this.v.a()) {
            IronLog.INTERNAL.verbose(this.a("all smashes are capped"));
            this.a(com.ironsource.mediationsdk.adunit.a.a.e(this.l.a()), "all smashes are capped", false);
            // MONITOREXIT : object2
            return;
        }
        if (this.l.h().a != a.a.d && this.m == a.f) {
            IronLog.API.error(this.a("load cannot be invoked while showing an ad"));
            IronSourceError ironSourceError = new IronSourceError(com.ironsource.mediationsdk.adunit.a.a.c(this.l.a()), "load cannot be invoked while showing an ad");
            if (this.l.h().a()) {
                this.a(ironSourceError, this.c());
                return;
            }
            this.q.a(false, null);
            // MONITOREXIT : object2
            return;
        }
        if (this.l.h().a != a.a.d && (this.m != a.b && this.m != a.e || q.a().a(this.l.a()))) {
            IronLog.API.error(this.a("load is already in progress"));
            // MONITOREXIT : object2
            return;
        }
        this.h = new JSONObject();
        this.B();
        if (this.c()) {
            this.p.c.a();
        } else {
            this.p.c.a(this.p());
        }
        this.k = new com.ironsource.mediationsdk.utils.d();
        if (this.l.m()) {
            if (!this.d.isEmpty()) {
                this.a.a(this.d);
                this.d.clear();
            }
            this.z();
        } else {
            this.a(a.d);
        }
        // MONITOREXIT : object2
        if (this.l.m()) return;
        IronLog.INTERNAL.verbose(this.a("auction disabled"));
        this.v();
        this.x();
    }

    protected final void i(com.ironsource.mediationsdk.adunit.d.a.c<?> c2) {
        if (this.l.m() && this.F.compareAndSet(false, true)) {
            com.ironsource.mediationsdk.adunit.a.a a2 = this.c(c2);
            if (a2 != null) {
                f.a(a2, c2.l(), this.t);
                ArrayList arrayList = new ArrayList();
                Iterator iterator = this.b.a().iterator();
                while (iterator.hasNext()) {
                    arrayList.add((Object)((com.ironsource.mediationsdk.adunit.d.a.c)iterator.next()).n());
                }
                f.a((ArrayList<String>)arrayList, this.c, c2.l(), this.t, a2);
                return;
            }
            String string2 = c2.n();
            StringBuilder stringBuilder = new StringBuilder("winner instance missing from waterfall - ");
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            IronLog.INTERNAL.verbose(this.a(string3));
            this.p.g.a(1010, string3, string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final boolean j() {
        Object object;
        Object object2 = object = this.r;
        synchronized (object2) {
            if (this.m != a.e) return false;
            return true;
        }
    }

    protected void k() {
        q.a().a(this.l.a(), this.l.f());
    }

    protected boolean l() {
        return true;
    }

    protected final String m() {
        return this.a((String)null);
    }

    protected final String n() {
        Placement placement = this.i;
        if (placement == null) {
            return "";
        }
        return placement.getPlacementName();
    }

    public final void o() {
        for (NetworkSettings networkSettings : this.l.c()) {
            com.ironsource.mediationsdk.c.a().a(networkSettings, this.l.a());
        }
    }

    protected boolean p() {
        return false;
    }

    public static final class a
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
            a = a5 = new a();
            b = a3 = new a();
            c = a7 = new a();
            d = a4 = new a();
            e = a6 = new a();
            f = a2 = new a();
            g = new a[]{a5, a3, a7, a4, a6, a2};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])g.clone();
        }
    }

}

