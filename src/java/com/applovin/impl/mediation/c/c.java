/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.ads.a
 *  com.applovin.impl.mediation.ads.a$a
 *  com.applovin.impl.mediation.c.e
 *  com.applovin.impl.mediation.d.b
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.mediation.f
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.network.b$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.z
 *  com.applovin.impl.sdk.z$a
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxError
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import android.content.Context;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.e;
import com.applovin.impl.mediation.f;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.impl.sdk.z;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c
extends d {
    private final String a;
    private final MaxAdFormat b;
    private final Map<String, Object> c;
    private final Map<String, Object> d;
    private final Map<String, Object> e;
    private final JSONArray i;
    private final Context j;
    private final a.a k;

    public c(String string2, MaxAdFormat maxAdFormat, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, JSONArray jSONArray, Context context, o o2, a.a a2) {
        super("TaskFetchMediatedAd", o2, string2);
        this.a = string2;
        this.b = maxAdFormat;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.i = jSONArray;
        this.j = context;
        this.k = a2;
    }

    private String a() {
        return com.applovin.impl.mediation.d.b.a((o)this.f);
    }

    private void a(int n2, String string2) {
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to fetch ad for ad unit ");
            stringBuilder.append(this.a);
            stringBuilder.append(": server returned ");
            stringBuilder.append(n2);
            y2.e(string3, stringBuilder.toString());
        }
        if (n2 == -800) {
            this.f.J().a(com.applovin.impl.sdk.d.f.q);
        }
        MaxErrorImpl maxErrorImpl = n2 == -1009 ? new MaxErrorImpl(-1009, string2) : (n2 == -1001 ? new MaxErrorImpl(-1001, string2) : (StringUtils.isValidString(string2) ? new MaxErrorImpl(-1000, string2) : new MaxErrorImpl(-1)));
        com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.k, this.a, (MaxError)maxErrorImpl);
    }

    private void a(com.applovin.impl.sdk.d.g g2) {
        long l2 = g2.b(com.applovin.impl.sdk.d.f.d);
        long l3 = System.currentTimeMillis();
        if (l3 - l2 > TimeUnit.MINUTES.toMillis((long)((Integer)this.f.a(b.dV)).intValue())) {
            g2.b(com.applovin.impl.sdk.d.f.d, l3);
            g2.c(com.applovin.impl.sdk.d.f.e);
            g2.c(com.applovin.impl.sdk.d.f.f);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(JSONObject jSONObject) {
        block4 : {
            String string2;
            try {
                i.e((JSONObject)jSONObject, (o)this.f);
                i.d((JSONObject)jSONObject, (o)this.f);
                i.f((JSONObject)jSONObject, (o)this.f);
                i.g((JSONObject)jSONObject, (o)this.f);
                com.applovin.impl.mediation.d.b.a((JSONObject)jSONObject, (o)this.f);
                com.applovin.impl.mediation.d.b.b((JSONObject)jSONObject, (o)this.f);
                com.applovin.impl.mediation.d.b.c((JSONObject)jSONObject, (o)this.f);
                com.applovin.impl.mediation.d.b.a((JSONObject)jSONObject);
                g.a(this.f);
                MaxAdFormat maxAdFormat = MaxAdFormat.formatFromString((String)JsonUtils.getString(jSONObject, "ad_format", null));
                if (this.b != maxAdFormat) {
                    string2 = maxAdFormat != null ? maxAdFormat.getLabel() : "UNKNOWN";
                }
                break block4;
            }
            catch (Throwable throwable) {
                if (y.a()) {
                    y y2 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to process mediated ad response for ad unit ");
                    stringBuilder.append(this.a);
                    y2.b(string3, stringBuilder.toString(), throwable);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to process ad: ");
                stringBuilder.append((Object)throwable);
                throw new RuntimeException(stringBuilder.toString());
            }
            String string4 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad format requested (");
            stringBuilder.append(this.b.getLabel());
            stringBuilder.append(") does not match ad format for ad unit id ");
            stringBuilder.append(this.a);
            stringBuilder.append(" (");
            stringBuilder.append(string2);
            stringBuilder.append(")");
            y.j(string4, stringBuilder.toString());
        }
        d d2 = this.b(jSONObject);
        this.f.G().a(d2);
    }

    private d b(JSONObject jSONObject) {
        if (this.f.a(a.W, this.b)) {
            com.applovin.impl.mediation.c.e e2 = new com.applovin.impl.mediation.c.e(this.a, this.b, this.c, jSONObject, this.j, this.f, this.k);
            return e2;
        }
        com.applovin.impl.mediation.c.f f2 = new com.applovin.impl.mediation.c.f(this.a, this.b, this.c, jSONObject, this.j, this.f, this.k);
        return f2;
    }

    private String b() {
        return com.applovin.impl.mediation.d.b.b((o)this.f);
    }

    private Map<String, String> c() {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"AppLovin-Ad-Unit-Id", (Object)this.a);
        hashMap.put((Object)"AppLovin-Ad-Format", (Object)this.b.getLabel());
        return hashMap;
    }

    private void c(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", (Object)new JSONArray(this.f.ak().c()));
            jSONObject2.put("installed", (Object)com.applovin.impl.mediation.d.c.a((o)this.f));
            jSONObject2.put("initialized", (Object)this.f.al().c());
            jSONObject2.put("initialized_classnames", (Object)new JSONArray((Collection)this.f.al().b().keySet()));
            jSONObject2.put("loaded_classnames", (Object)new JSONArray(this.f.ak().a()));
            jSONObject2.put("failed_classnames", (Object)new JSONArray(this.f.ak().b()));
            jSONObject.put("adapters_info", (Object)jSONObject2);
            return;
        }
        catch (Exception exception) {
            if (y.a()) {
                this.h.b(this.g, "Failed to populate adapter classNames", exception);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to populate classNames: ");
            stringBuilder.append((Object)exception);
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private void d(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.i;
        if (jSONArray != null) {
            jSONObject.put("signal_data", (Object)jSONArray);
        }
    }

    private void e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", (Object)this.a);
        jSONObject2.put("ad_format", (Object)this.b.getLabel());
        Map map = CollectionUtils.map(this.d);
        z.a a2 = this.f.aq().a(this.a);
        if (a2 != null) {
            if (Boolean.parseBoolean((String)((String)this.f.ay().getExtraParameters().get((Object)"esc")))) {
                map.put((Object)"previous_winning_network", (Object)"APPLOVIN_NETWORK");
                map.put((Object)"previous_winning_network_name", (Object)"AppLovin");
            } else {
                map.put((Object)"previous_winning_network", (Object)a2.b());
                map.put((Object)"previous_winning_network_name", (Object)a2.c());
                CollectionUtils.putStringIfValid((String)"second_previous_winning_network", (String)a2.d(), (Map)map);
                CollectionUtils.putStringIfValid((String)"second_previous_winning_network_name", (String)a2.e(), (Map)map);
            }
        }
        jSONObject2.put("extra_parameters", (Object)CollectionUtils.toJson((Map)map));
        jSONObject.put("ad_info", (Object)jSONObject2);
    }

    private void f(JSONObject jSONObject) {
        JSONObject jSONObject2 = this.f.am().getAndResetCustomPostBodyData();
        if (jSONObject2 != null && w.g((Context)o.au())) {
            JsonUtils.putAll(jSONObject, jSONObject2);
        }
    }

    private void g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", (Object)new JSONObject(this.f.ay().getExtraParameters()));
    }

    private JSONObject h() throws JSONException {
        Map<String, Object> map = this.f.M() != null ? this.f.M().a(null, false, true) : this.f.K().a(null, false, true);
        map.putAll(this.e);
        JSONObject jSONObject = new JSONObject(map);
        this.e(jSONObject);
        this.d(jSONObject);
        this.c(jSONObject);
        this.f(jSONObject);
        this.g(jSONObject);
        return jSONObject;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Fetching next ad for ");
            stringBuilder.append(this.b.getLabel());
            stringBuilder.append(" ad unit ");
            stringBuilder.append(this.a);
            y2.b(string2, stringBuilder.toString());
        }
        com.applovin.impl.sdk.w.a();
        if (((Boolean)this.f.a(b.eu)).booleanValue() && w.d() && y.a()) {
            this.h.b(this.g, "User is connected to a VPN");
        }
        com.applovin.impl.sdk.d.g g2 = this.f.J();
        g2.a(com.applovin.impl.sdk.d.f.p);
        if (g2.b(com.applovin.impl.sdk.d.f.d) == 0L) {
            g2.b(com.applovin.impl.sdk.d.f.d, System.currentTimeMillis());
        }
        try {
            boolean bl;
            JSONObject jSONObject = this.h();
            HashMap hashMap = new HashMap();
            if (!((Boolean)this.f.a(b.fN)).booleanValue() && !((Boolean)this.f.a(b.fL)).booleanValue()) {
                hashMap.put((Object)"rid", (Object)UUID.randomUUID().toString());
            }
            if (!((Boolean)this.f.a(b.fx)).booleanValue()) {
                hashMap.put((Object)"sdk_key", (Object)this.f.ax());
            }
            if (bl = this.f.as().a()) {
                hashMap.put((Object)"test_mode", (Object)"1");
            }
            String string3 = this.f.as().c();
            String string4 = (String)this.f.ay().getExtraParameters().get((Object)"fan");
            boolean bl2 = StringUtils.isValidString(string3);
            if (bl2) {
                hashMap.put((Object)"filter_ad_network", (Object)string3);
                if (!this.f.as().a()) {
                    hashMap.put((Object)"fhkZsVqYC7", (Object)"1");
                }
                if (this.f.as().b()) {
                    hashMap.put((Object)"force_ad_network", (Object)string3);
                }
            } else if (StringUtils.isValidString(string4)) {
                hashMap.put((Object)"filter_ad_network", (Object)string4);
            }
            this.a(g2);
            x<JSONObject> x2 = new x<JSONObject>(com.applovin.impl.sdk.network.c.a(this.f).b("POST").b(this.c()).a(this.a()).c(this.b()).a((Map<String, String>)hashMap).a(jSONObject).f((Boolean)this.f.a(a.aa)).a(new JSONObject()).b(((Long)this.f.a(a.f)).intValue()).a((JSONObject)((Integer)this.f.a(b.dz))).c(((Long)this.f.a(a.e)).intValue()).a((JSONObject)r.a.a((Integer)this.f.a(b.fD))).e(true).a(), this.f){

                @Override
                public void a(int n2, String string2, JSONObject jSONObject) {
                    c.this.a(n2, string2);
                }

                @Override
                public void a(JSONObject jSONObject, int n2) {
                    if (n2 == 200) {
                        JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.e.a());
                        JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.e.b());
                        c.this.a(jSONObject);
                        return;
                    }
                    c.this.a(n2, null);
                }
            };
            x2.a((b<String>)a.c);
            x2.b((b<String>)a.d);
            this.f.G().a((d)x2);
            return;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                y y3 = this.h;
                String string5 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to fetch ad for ad unit ");
                stringBuilder.append(this.a);
                y3.b(string5, stringBuilder.toString(), throwable);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to fetch ad: ");
            stringBuilder.append((Object)throwable);
            throw new RuntimeException(stringBuilder.toString());
        }
    }

}

