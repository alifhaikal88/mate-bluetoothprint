/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.UUID
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public abstract class k
extends d {
    protected final com.applovin.impl.sdk.ad.d a;

    public k(com.applovin.impl.sdk.ad.d d2, String string2, o o2) {
        super(string2, o2);
        this.a = d2;
    }

    private void a(g g2) {
        long l2 = g2.b(f.d);
        long l3 = System.currentTimeMillis();
        if (l3 - l2 > TimeUnit.MINUTES.toMillis((long)((Integer)this.f.a(b.dV)).intValue())) {
            g2.b(f.d, l3);
            g2.c(f.e);
            g2.c(f.f);
        }
    }

    private Map<String, String> i() {
        HashMap hashMap = new HashMap(3);
        hashMap.put((Object)"AppLovin-Zone-Id", (Object)this.a.a());
        if (this.a.c() != null) {
            hashMap.put((Object)"AppLovin-Ad-Size", (Object)this.a.c().getLabel());
        }
        if (this.a.d() != null) {
            hashMap.put((Object)"AppLovin-Ad-Type", (Object)this.a.d().getLabel());
        }
        return hashMap;
    }

    protected abstract d a(JSONObject var1);

    protected Map<String, String> a() {
        HashMap hashMap = new HashMap(4);
        hashMap.put((Object)"zone_id", (Object)this.a.a());
        if (this.a.c() != null) {
            hashMap.put((Object)"size", (Object)this.a.c().getLabel());
        }
        if (this.a.d() != null) {
            hashMap.put((Object)"require", (Object)this.a.d().getLabel());
        }
        return hashMap;
    }

    protected void a(int n2, String string2) {
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to fetch ");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(" ad: server returned ");
            stringBuilder.append(n2);
            y2.e(string3, stringBuilder.toString());
        }
        if (n2 == -800) {
            this.f.J().a(f.j);
        }
    }

    protected abstract String b();

    protected void b(JSONObject jSONObject) {
        i.e(jSONObject, this.f);
        i.d(jSONObject, this.f);
        i.f(jSONObject, this.f);
        com.applovin.impl.sdk.ad.d.a(jSONObject);
        this.f.G().a(this.a(jSONObject));
    }

    protected abstract String c();

    protected com.applovin.impl.sdk.ad.b h() {
        if (this.a.e()) {
            return com.applovin.impl.sdk.ad.b.b;
        }
        return com.applovin.impl.sdk.ad.b.c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        g g2;
        String string2;
        r.a a2;
        JSONObject jSONObject;
        Map<String, String> map;
        block15 : {
            r.a a3;
            Map<String, String> map2;
            block14 : {
                block13 : {
                    JSONObject jSONObject2;
                    block12 : {
                        if (y.a()) {
                            y y2 = this.h;
                            String string3 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Fetching next ad of zone: ");
                            stringBuilder.append((Object)this.a);
                            y2.b(string3, stringBuilder.toString());
                        }
                        if (((Boolean)this.f.a(b.eu)).booleanValue() && w.d() && y.a()) {
                            this.h.b(this.g, "User is connected to a VPN");
                        }
                        g2 = this.f.J();
                        g2.a(f.a);
                        if (g2.b(f.d) == 0L) {
                            g2.b(f.d, System.currentTimeMillis());
                        }
                        try {
                            jSONObject = this.f.v().getAndResetCustomPostBody();
                            boolean bl = (Boolean)this.f.a(b.dL);
                            string2 = "POST";
                            if (bl) {
                                a2 = r.a.a((Integer)this.f.a(b.fG));
                                Map<String, Object> map3 = this.f.M() != null ? this.f.M().a(this.a(), false, true) : this.f.K().a(this.a(), false, true);
                                jSONObject2 = new JSONObject(map3);
                                map = new Map<String, String>();
                                if (!((Boolean)this.f.a(b.fP)).booleanValue() && !((Boolean)this.f.a(b.fL)).booleanValue()) {
                                    map.put((Object)"rid", (Object)UUID.randomUUID().toString());
                                }
                                if (!((Boolean)this.f.a(b.fx)).booleanValue()) {
                                    map.put((Object)"sdk_key", (Object)this.f.ax());
                                }
                                if (jSONObject != null) {
                                    JsonUtils.putAll(jSONObject2, jSONObject);
                                }
                                break block12;
                            }
                            a3 = r.a.a((Integer)this.f.a(b.fH));
                            Map<String, Object> map4 = this.f.M() != null ? this.f.M().a(this.a(), false, false) : this.f.K().a(this.a(), false, false);
                            map2 = w.a(map4);
                            if (jSONObject == null) break block13;
                            break block14;
                        }
                        catch (Throwable throwable) {
                            if (y.a()) {
                                y y3 = this.h;
                                String string4 = this.g;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Unable to fetch ad ");
                                stringBuilder.append((Object)this.a);
                                y3.b(string4, stringBuilder.toString(), throwable);
                            }
                            this.a(0, throwable.getMessage());
                            return;
                        }
                    }
                    jSONObject = jSONObject2;
                    break block15;
                }
                jSONObject = null;
                string2 = "GET";
            }
            a2 = a3;
            map = map2;
        }
        if (w.g(this.f())) {
            map.putAll(this.f.v().getAndResetCustomQueryParams());
        }
        this.a(g2);
        c.a<JSONObject> a4 = c.a(this.f).a(this.b()).c(this.c()).a(map).b(string2).b(this.i()).a(new JSONObject()).a((JSONObject)((Integer)this.f.a(b.dz))).a((Boolean)this.f.a(b.dA)).b((Boolean)this.f.a(b.dB)).b((Integer)this.f.a(b.dy)).a((JSONObject)a2).e(true);
        if (jSONObject != null) {
            a4.a(jSONObject);
            a4.f((Boolean)this.f.a(b.fZ));
        }
        x<JSONObject> x2 = new x<JSONObject>(a4.a(), this.f){

            @Override
            public void a(int n2, String string2, JSONObject jSONObject) {
                k.this.a(n2, string2);
            }

            @Override
            public void a(JSONObject jSONObject, int n2) {
                if (n2 == 200) {
                    JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.e.a());
                    JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.e.b());
                    k.this.b(jSONObject);
                    return;
                }
                k.this.a(n2, MaxAdapterError.NO_FILL.getErrorMessage());
            }
        };
        x2.a(b.bh);
        x2.b(b.bi);
        this.f.G().a((d)x2);
    }

}

