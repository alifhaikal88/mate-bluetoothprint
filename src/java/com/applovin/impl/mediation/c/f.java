/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Bundle
 *  android.os.SystemClock
 *  com.applovin.impl.mediation.MaxAdWaterfallInfoImpl
 *  com.applovin.impl.mediation.MaxErrorImpl
 *  com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl
 *  com.applovin.impl.mediation.MaxNetworkResponseInfoImpl
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.mediation.ads.a$a
 *  com.applovin.impl.mediation.d.a
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.f
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.z
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.MaxMediatedNetworkInfo
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class f
extends d {
    private static final AtomicBoolean a = new AtomicBoolean();
    private final String b;
    private final MaxAdFormat c;
    private final JSONObject d;
    private final List<com.applovin.impl.mediation.a.a> e;
    private final a.a i;
    private final WeakReference<Context> j;
    private long k;
    private final List<MaxNetworkResponseInfo> l;

    f(String string, MaxAdFormat maxAdFormat, Map<String, Object> map, JSONObject jSONObject, Context context, o o2, a.a a2) {
        super("TaskProcessMediationWaterfall", o2, string);
        this.b = string;
        this.c = maxAdFormat;
        this.d = jSONObject;
        this.i = a2;
        this.j = new WeakReference((Object)context);
        JSONArray jSONArray = JsonUtils.getJSONArray((JSONObject)jSONObject, (String)"ads", (JSONArray)new JSONArray());
        this.e = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject((JSONArray)jSONArray, (int)i2, null);
            this.e.add((Object)com.applovin.impl.mediation.a.a.a((int)i2, map, (JSONObject)jSONObject2, (JSONObject)jSONObject, (o)o2));
        }
        this.l = new ArrayList(this.e.size());
    }

    private void a(com.applovin.impl.mediation.a.a a2) {
        this.f.aq().a(a2);
        long l2 = SystemClock.elapsedRealtime() - this.k;
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Waterfall loaded in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms from ");
            stringBuilder.append(a2.ac());
            stringBuilder.append(" for ");
            stringBuilder.append(this.c.getLabel());
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            y2.c(string, stringBuilder.toString());
        }
        a2.a((MaxAdWaterfallInfo)new MaxAdWaterfallInfoImpl(a2, l2, this.l));
        com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.i, (MaxAd)a2);
    }

    private void a(MaxError maxError) {
        if (maxError.getCode() == 204) {
            this.f.J().a(com.applovin.impl.sdk.d.f.r);
        } else if (maxError.getCode() == -5001) {
            this.f.J().a(com.applovin.impl.sdk.d.f.s);
        } else {
            this.f.J().a(com.applovin.impl.sdk.d.f.t);
        }
        ArrayList arrayList = new ArrayList(this.l.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.l) {
            if (maxNetworkResponseInfo.getAdLoadState() != MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) continue;
            arrayList.add((Object)maxNetworkResponseInfo);
        }
        if (arrayList.size() > 0) {
            StringBuilder stringBuilder = new StringBuilder("======FAILED AD LOADS======");
            stringBuilder.append("\n");
            int n2 = 0;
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
        long l2 = SystemClock.elapsedRealtime() - this.k;
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Waterfall failed in ");
            stringBuilder.append(l2);
            stringBuilder.append("ms for ");
            stringBuilder.append(this.c.getLabel());
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxError);
            y2.c(string, stringBuilder.toString());
        }
        MaxErrorImpl maxErrorImpl = (MaxErrorImpl)maxError;
        MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = new MaxAdWaterfallInfoImpl(null, JsonUtils.getString((JSONObject)this.d, (String)"waterfall_name", (String)""), JsonUtils.getString((JSONObject)this.d, (String)"waterfall_test_name", (String)""), l2, this.l);
        maxErrorImpl.setWaterfall((MaxAdWaterfallInfo)maxAdWaterfallInfoImpl);
        com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.i, this.b, maxError);
    }

    public void run() {
        this.k = SystemClock.elapsedRealtime();
        if (this.d.optBoolean("is_testing", false) && !this.f.as().a() && a.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    w.a((String)"MAX SDK Not Initialized In Test Mode", (String)"Test ads may not load. Please force close and restart the app if you experience issues.", (Context)f.this.f.at());
                }
            });
        }
        if (this.e.size() > 0) {
            if (y.a()) {
                y y2 = this.h;
                String string = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Starting waterfall for ");
                stringBuilder.append(this.c.getLabel());
                stringBuilder.append(" ad unit ");
                stringBuilder.append(this.b);
                stringBuilder.append(" with ");
                stringBuilder.append(this.e.size());
                stringBuilder.append(" ad(s)...");
                y2.b(string, stringBuilder.toString());
            }
            a a2 = new a(0, this.e);
            this.f.G().a((d)a2);
            return;
        }
        if (y.a()) {
            y y3 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No ads were returned from the server for ");
            stringBuilder.append(this.c.getLabel());
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.b);
            y3.d(string, stringBuilder.toString());
        }
        w.a((String)this.b, (MaxAdFormat)this.c, (JSONObject)this.d, (o)this.f);
        JSONObject jSONObject = JsonUtils.getJSONObject((JSONObject)this.d, (String)"settings", (JSONObject)new JSONObject());
        long l2 = JsonUtils.getLong((JSONObject)jSONObject, (String)"alfdcs", (long)0L);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device.");
        if (l2 > 0L) {
            long l3 = TimeUnit.SECONDS.toMillis(l2);
            Runnable runnable = new Runnable((MaxError)maxErrorImpl){
                final /* synthetic */ MaxError a;
                {
                    this.a = maxError;
                }

                public void run() {
                    f.this.a(this.a);
                }
            };
            if (JsonUtils.getBoolean((JSONObject)jSONObject, (String)"alfdcs_iba", (Boolean)false).booleanValue()) {
                com.applovin.impl.sdk.utils.f.a((long)l3, (o)this.f, (Runnable)runnable);
                return;
            }
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l3);
            return;
        }
        this.a((MaxError)maxErrorImpl);
    }

    private class a
    extends d {
        private final long b;
        private final int c;
        private final com.applovin.impl.mediation.a.a d;
        private final List<com.applovin.impl.mediation.a.a> e;

        a(int n2, List<com.applovin.impl.mediation.a.a> list) {
            super(f.this.g, f.this.f, f.this.b);
            this.b = SystemClock.elapsedRealtime();
            this.c = n2;
            this.d = (com.applovin.impl.mediation.a.a)list.get(n2);
            this.e = list;
        }

        private void a(com.applovin.impl.mediation.a.a a2, MaxNetworkResponseInfo.AdLoadState adLoadState, long l2, MaxError maxError) {
            boolean bl = a2.q();
            MaxMediatedNetworkInfoImpl maxMediatedNetworkInfoImpl = new MaxMediatedNetworkInfoImpl(c.a((String)a2.ab(), (o)this.f));
            MaxNetworkResponseInfoImpl maxNetworkResponseInfoImpl = new MaxNetworkResponseInfoImpl(adLoadState, (MaxMediatedNetworkInfo)maxMediatedNetworkInfoImpl, a2.o(), bl, l2, maxError);
            f.this.l.add((Object)maxNetworkResponseInfoImpl);
        }

        private void b(String string) {
        }

        public void run() {
            if (y.a()) {
                y y2 = this.h;
                String string = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading ad ");
                stringBuilder.append(1 + this.c);
                stringBuilder.append(" of ");
                stringBuilder.append(this.e.size());
                stringBuilder.append(" from ");
                stringBuilder.append(this.d.ac());
                stringBuilder.append(" for ");
                stringBuilder.append(f.this.c.getLabel());
                stringBuilder.append(" ad unit ");
                stringBuilder.append(f.this.b);
                y2.b(string, stringBuilder.toString());
            }
            this.b("started to load ad");
            Context context = (Context)f.this.j.get();
            Activity activity = context instanceof Activity ? (Activity)context : this.f.at();
            this.f.am().loadThirdPartyMediatedAd(f.this.b, this.d, activity, (a.a)new com.applovin.impl.mediation.d.a(f.this.i){

                public void onAdLoadFailed(String string, MaxError maxError) {
                    long l2 = SystemClock.elapsedRealtime() - a.this.b;
                    a.this.h;
                    if (y.a()) {
                        y y2 = a.this.h;
                        String string2 = a.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad failed to load in ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" ms for ");
                        stringBuilder.append(f.this.c.getLabel());
                        stringBuilder.append(" ad unit ");
                        stringBuilder.append(f.this.b);
                        stringBuilder.append(" with error: ");
                        stringBuilder.append((Object)maxError);
                        y2.b(string2, stringBuilder.toString());
                    }
                    a a2 = a.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("failed to load ad: ");
                    stringBuilder.append(maxError.getCode());
                    a2.b(stringBuilder.toString());
                    a a3 = a.this;
                    a3.a(a3.d, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, l2, maxError);
                    if (a.this.c < -1 + a.this.e.size()) {
                        a a4 = new a(1 + a.this.c, (List<com.applovin.impl.mediation.a.a>)a.this.e);
                        r.b b2 = c.a((MaxAdFormat)f.this.c);
                        a.this.f.G().a((d)a4, b2);
                        return;
                    }
                    MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info.");
                    f.this.a((MaxError)maxErrorImpl);
                }

                public void onAdLoaded(MaxAd maxAd) {
                    a.this.b("loaded ad");
                    long l2 = SystemClock.elapsedRealtime() - a.this.b;
                    a.this.h;
                    if (y.a()) {
                        y y2 = a.this.h;
                        String string = a.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad loaded in ");
                        stringBuilder.append(l2);
                        stringBuilder.append("ms for ");
                        stringBuilder.append(f.this.c.getLabel());
                        stringBuilder.append(" ad unit ");
                        stringBuilder.append(f.this.b);
                        y2.b(string, stringBuilder.toString());
                    }
                    a a2 = a.this;
                    com.applovin.impl.mediation.a.a a3 = (com.applovin.impl.mediation.a.a)maxAd;
                    a2.a(a3, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, l2, null);
                    int n2 = a.this.c;
                    while (++n2 < a.this.e.size()) {
                        a a4 = a.this;
                        a4.a((com.applovin.impl.mediation.a.a)a4.e.get(n2), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                    }
                    f.this.a(a3);
                }
            });
        }

    }

}

