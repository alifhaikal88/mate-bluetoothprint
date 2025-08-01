/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Bundle
 *  android.os.SystemClock
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.Queue
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.f;
import com.applovin.impl.sdk.utils.t;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.impl.sdk.z;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class e
extends d {
    private static final AtomicBoolean a = new AtomicBoolean();
    private final String b;
    private final MaxAdFormat c;
    private final JSONObject d;
    private final a.a e;
    private final WeakReference<Context> i;
    private final Queue<com.applovin.impl.mediation.a.a> j = new LinkedList();
    private final Object k = new Object();
    private final Queue<com.applovin.impl.mediation.a.a> l = new LinkedList();
    private final Object m = new Object();
    private final int n;
    private long o;
    private final List<MaxNetworkResponseInfo> p;
    private final AtomicBoolean q = new AtomicBoolean();
    private final AtomicBoolean r = new AtomicBoolean();
    private final AtomicBoolean s = new AtomicBoolean();
    private com.applovin.impl.mediation.a.a t;
    private t u;

    public e(String string2, MaxAdFormat maxAdFormat, Map<String, Object> map, JSONObject jSONObject, Context context, o o2, a.a a2) {
        int n2;
        super("TaskProcessMediationWaterfallV2", o2, string2);
        this.b = string2;
        this.c = maxAdFormat;
        this.d = jSONObject;
        this.e = a2;
        this.i = new WeakReference((Object)context);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ads", new JSONArray());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            com.applovin.impl.mediation.a.a a3 = com.applovin.impl.mediation.a.a.a(i2, map, JsonUtils.getJSONObject(jSONArray, i2, null), jSONObject, o2);
            if (a3.q()) {
                this.l.add((Object)a3);
                continue;
            }
            this.j.add((Object)a3);
        }
        this.n = n2 = this.j.size() + this.l.size();
        this.p = new ArrayList(n2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private com.applovin.impl.mediation.a.a a(b var1_1, boolean var2_2) {
        if (var1_1 == b.a) {
            var11_4 = var7_3 = this.m;
            // MONITORENTER : var11_4
            var9_5 = var2_2 != false ? this.l.peek() : this.l.poll();
            return (com.applovin.impl.mediation.a.a)var9_5;
        }
        var12_8 = var3_7 = this.k;
        // MONITORENTER : var12_8
        if (!var2_2) ** GOTO lbl12
        var5_9 = this.j.peek();
        return (com.applovin.impl.mediation.a.a)var5_9;
lbl12: // 1 sources:
        var5_9 = this.j.poll();
        return (com.applovin.impl.mediation.a.a)var5_9;
    }

    private void a() {
        this.a(this.j);
        this.a(this.l);
    }

    private void a(com.applovin.impl.mediation.a.a a2) {
        this.a(a2, null);
    }

    private void a(com.applovin.impl.mediation.a.a a2, com.applovin.impl.mediation.a.a a3) {
        if (!this.s.compareAndSet(false, true)) {
            return;
        }
        this.b();
        this.a();
        this.f.aq().a(a2, a3);
        long l2 = SystemClock.elapsedRealtime() - this.o;
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Waterfall loaded in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms from ");
            stringBuilder.append(a2.ac());
            stringBuilder.append(" for ");
            stringBuilder.append((Object)this.c);
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            y2.c(string2, stringBuilder.toString());
        }
        a2.a(new MaxAdWaterfallInfoImpl(a2, l2, this.p));
        com.applovin.impl.sdk.utils.o.a(this.e, (MaxAd)a2);
    }

    private void a(com.applovin.impl.mediation.a.a a2, MaxNetworkResponseInfo.AdLoadState adLoadState, long l2, MaxError maxError) {
        boolean bl = a2.q();
        MaxMediatedNetworkInfoImpl maxMediatedNetworkInfoImpl = new MaxMediatedNetworkInfoImpl(c.a(a2.ab(), this.f));
        MaxNetworkResponseInfoImpl maxNetworkResponseInfoImpl = new MaxNetworkResponseInfoImpl(adLoadState, maxMediatedNetworkInfoImpl, a2.o(), bl, l2, maxError);
        this.p.add((Object)maxNetworkResponseInfoImpl);
    }

    private void a(MaxError maxError) {
        AtomicBoolean atomicBoolean = this.s;
        int n2 = 0;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        if (maxError.getCode() == 204) {
            this.f.J().a(com.applovin.impl.sdk.d.f.r);
        } else if (maxError.getCode() == -5001) {
            this.f.J().a(com.applovin.impl.sdk.d.f.s);
        } else {
            this.f.J().a(com.applovin.impl.sdk.d.f.t);
        }
        ArrayList arrayList = new ArrayList(this.p.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.p) {
            if (maxNetworkResponseInfo.getAdLoadState() != MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) continue;
            arrayList.add((Object)maxNetworkResponseInfo);
        }
        if (arrayList.size() > 0) {
            StringBuilder stringBuilder = new StringBuilder("======FAILED AD LOADS======");
            stringBuilder.append("\n");
            while (n2 < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo = (MaxNetworkResponseInfo)arrayList.get(n2);
                stringBuilder.append(++n2);
                stringBuilder.append(") ");
                stringBuilder.append(maxNetworkResponseInfo.getMediatedNetwork().getName());
                stringBuilder.append("\n");
                stringBuilder.append("..code: ");
                stringBuilder.append(maxNetworkResponseInfo.getError().getCode());
                stringBuilder.append("\n");
                stringBuilder.append("..message: ");
                stringBuilder.append(maxNetworkResponseInfo.getError().getMessage());
                stringBuilder.append("\n");
            }
            ((MaxErrorImpl)maxError).setAdLoadFailureInfo(stringBuilder.toString());
        }
        long l2 = SystemClock.elapsedRealtime() - this.o;
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Waterfall failed in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms for ");
            stringBuilder.append((Object)this.c);
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxError);
            y2.c(string2, stringBuilder.toString());
        }
        MaxErrorImpl maxErrorImpl = (MaxErrorImpl)maxError;
        MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.d, "waterfall_name", ""), JsonUtils.getString(this.d, "waterfall_test_name", ""), l2, this.p);
        maxErrorImpl.setWaterfall(maxAdWaterfallInfoImpl);
        com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.e, this.b, maxError);
    }

    private void a(Queue<com.applovin.impl.mediation.a.a> queue) {
        Iterator iterator = queue.iterator();
        while (iterator.hasNext()) {
            this.a((com.applovin.impl.mediation.a.a)iterator.next(), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
        }
    }

    private boolean a(b b2) {
        com.applovin.impl.mediation.a.a a2 = this.c(b2);
        if (a2 == null) {
            this.d(b2);
            return false;
        }
        a a3 = new a(a2, b2);
        this.f.G().a(a3, r.b.k);
        return true;
    }

    private com.applovin.impl.mediation.a.a b(b b2) {
        return this.a(b2, true);
    }

    private void b() {
        t t2 = this.u;
        if (t2 == null) {
            return;
        }
        t2.d();
        this.u = null;
    }

    private com.applovin.impl.mediation.a.a c(b b2) {
        return this.a(b2, false);
    }

    private void d(b b2) {
        if (b.a == b2) {
            this.q.compareAndSet(false, true);
            return;
        }
        if (b.b == b2) {
            this.r.compareAndSet(false, true);
        }
    }

    public void run() {
        this.o = SystemClock.elapsedRealtime();
        if (this.d.optBoolean("is_testing", false) && !this.f.as().a() && a.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    w.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", (Context)e.this.f.at());
                }
            });
        }
        if (this.n == 0) {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No ads were returned from the server for ");
                stringBuilder.append(this.c.getLabel());
                stringBuilder.append(" ad unit ");
                stringBuilder.append(this.b);
                y2.d(string2, stringBuilder.toString());
            }
            w.a(this.b, this.c, this.d, this.f);
            JSONObject jSONObject = JsonUtils.getJSONObject(this.d, "settings", new JSONObject());
            long l2 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
            final MaxErrorImpl maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device.");
            if (l2 > 0L) {
                long l3 = TimeUnit.SECONDS.toMillis(l2);
                Runnable runnable = new Runnable(){

                    public void run() {
                        e.this.a(maxErrorImpl);
                    }
                };
                if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", false).booleanValue()) {
                    f.a(l3, this.f, runnable);
                    return;
                }
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l3);
                return;
            }
            this.a(maxErrorImpl);
            return;
        }
        if (y.a()) {
            y y3 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting waterfall for ");
            stringBuilder.append(this.c.getLabel());
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            stringBuilder.append(" with ");
            stringBuilder.append(this.n);
            stringBuilder.append(" ad(s)...");
            y3.b(string3, stringBuilder.toString());
        }
        this.a(b.b);
        this.a(b.a);
    }

    private class a
    extends d {
        private final String b;
        private final long c;
        private final com.applovin.impl.mediation.a.a d;
        private final b e;
        private final int i;

        private a(com.applovin.impl.mediation.a.a a2, b b2) {
            super(e.this.g, e.this.f, e.this.b);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.g);
            stringBuilder.append(":");
            stringBuilder.append((Object)b2);
            this.b = stringBuilder.toString();
            this.c = SystemClock.elapsedRealtime();
            this.d = a2;
            this.e = b2;
            this.i = 1 + a2.H();
        }

        private boolean a(com.applovin.impl.mediation.a.a a2) {
            if (e.this.t == null) {
                return false;
            }
            if (a2 == null) {
                return true;
            }
            double d2 = e.this.t.e();
            double d3 = a2.e();
            if (!(d2 < 0.0) && !(d3 < 0.0)) {
                double d4 = d2 DCMPL d3;
                boolean bl = false;
                if (d4 > 0) {
                    bl = true;
                }
                return bl;
            }
            int n2 = e.this.t.H();
            int n3 = a2.H();
            boolean bl = false;
            if (n2 < n3) {
                bl = true;
            }
            return bl;
        }

        private void b(String string2) {
        }

        public void run() {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading ad ");
                stringBuilder.append(this.i);
                stringBuilder.append(" of ");
                stringBuilder.append(e.this.n);
                stringBuilder.append(" from ");
                stringBuilder.append(this.d.ac());
                stringBuilder.append(" for ");
                stringBuilder.append((Object)e.this.c);
                stringBuilder.append(" ad unit ");
                stringBuilder.append(e.this.b);
                y2.b(string2, stringBuilder.toString());
            }
            this.b("started to load ad");
            Context context = (Context)e.this.i.get();
            Activity activity = context instanceof Activity ? (Activity)context : this.f.at();
            this.f.am().loadThirdPartyMediatedAd(e.this.b, this.d, activity, new com.applovin.impl.mediation.d.a(e.this.e){

                @Override
                public void onAdLoadFailed(String string2, MaxError maxError) {
                    com.applovin.impl.mediation.a.a a2;
                    long l2 = SystemClock.elapsedRealtime() - a.this.c;
                    a.this.h;
                    if (y.a()) {
                        y y2 = a.this.h;
                        String string3 = a.this.b;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad (");
                        stringBuilder.append(a.this.i);
                        stringBuilder.append(") failed to load in ");
                        stringBuilder.append(l2);
                        stringBuilder.append("ms for ");
                        stringBuilder.append((Object)e.this.c);
                        stringBuilder.append(" ad unit ");
                        stringBuilder.append(string2);
                        stringBuilder.append(" with error: ");
                        stringBuilder.append((Object)maxError);
                        y2.b(string3, stringBuilder.toString());
                    }
                    a a3 = a.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("failed to load ad: ");
                    stringBuilder.append(maxError.getCode());
                    a3.b(stringBuilder.toString());
                    e.this.a(a.this.d, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, l2, maxError);
                    if (e.this.s.get()) {
                        return;
                    }
                    if (e.this.t != null && a.this.a(a2 = e.this.b(a.this.e))) {
                        e.this.a(e.this.t);
                        return;
                    }
                    if (true ^ e.this.a(a.this.e) && e.this.r.get() && e.this.q.get()) {
                        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info.");
                        e.this.a(maxErrorImpl);
                    }
                }

                @Override
                public void onAdLoaded(MaxAd maxAd) {
                    long l2;
                    com.applovin.impl.mediation.a.a a2;
                    boolean bl;
                    a.this.b("loaded ad");
                    com.applovin.impl.mediation.a.a a3 = (com.applovin.impl.mediation.a.a)maxAd;
                    long l3 = SystemClock.elapsedRealtime() - a.this.c;
                    a.this.h;
                    if (y.a()) {
                        y y2 = a.this.h;
                        String string2 = a.this.b;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad (");
                        stringBuilder.append(a.this.i);
                        stringBuilder.append(") loaded in ");
                        stringBuilder.append(l3);
                        stringBuilder.append("ms for ");
                        stringBuilder.append((Object)e.this.c);
                        stringBuilder.append(" ad unit ");
                        stringBuilder.append(e.this.b);
                        y2.b(string2, stringBuilder.toString());
                    }
                    e e2 = e.this;
                    MaxNetworkResponseInfo.AdLoadState adLoadState = MaxNetworkResponseInfo.AdLoadState.AD_LOADED;
                    e2.a(a3, adLoadState, l3, null);
                    e.this.d(a.this.e);
                    if (b.a == a.this.e) {
                        bl = e.this.r.get();
                        l2 = a3.c();
                    } else {
                        bl = e.this.q.get();
                        l2 = a3.b();
                    }
                    if (!bl && l2 != 0L) {
                        e.this.t = a3;
                        if (l2 < 0L) {
                            return;
                        }
                        e.this.u = t.a(l2, a.this.f, new Runnable(){

                            public void run() {
                                e.this.a(e.this.t);
                            }
                        });
                        return;
                    }
                    if (a.this.a(a3)) {
                        com.applovin.impl.mediation.a.a a4 = e.this.t;
                        a2 = a3;
                        a3 = a4;
                    } else {
                        a2 = e.this.t;
                    }
                    e.this.a(a3, a2);
                }

            });
        }

    }

    private static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        private static final /* synthetic */ b[] c;

        static {
            b b2;
            b b3;
            a = b2 = new b();
            b = b3 = new b();
            c = new b[]{b2, b3};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])c.clone();
        }
    }

}

