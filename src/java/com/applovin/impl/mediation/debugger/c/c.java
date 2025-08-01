/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.b.a
 *  com.applovin.impl.mediation.d.b
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.network.b
 *  com.applovin.impl.sdk.network.b$d
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.c;

import android.content.Context;
import com.applovin.impl.mediation.d.b;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.r;
import com.applovin.sdk.AppLovinSdk;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class c
extends d {
    private final b.d<JSONObject> a;

    public c(b.d<JSONObject> d2, o o2) {
        super("TaskFetchMediationDebuggerInfo", o2, true);
        this.a = d2;
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid((JSONObject)jSONObject, (String)"installed_mediation_adapters", (JSONArray)com.applovin.impl.mediation.d.c.a((o)this.f));
        d.a a2 = this.f.M() != null ? this.f.L().d() : this.f.K().l();
        JsonUtils.putStringIfValid((JSONObject)jSONObject, (String)"dnt_code", (String)a2.c().a());
        Boolean bl = com.applovin.impl.b.a.a().a(this.f());
        if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.em)).booleanValue() && !Boolean.TRUE.equals((Object)bl)) {
            JsonUtils.putStringIfValid((JSONObject)jSONObject, (String)"idfa", (String)a2.b());
        }
        return jSONObject;
    }

    protected Map<String, String> a() {
        Map<String, Object> map;
        Map<String, Object> map2;
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"sdk_version", (Object)AppLovinSdk.VERSION);
        if (!((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fx)).booleanValue()) {
            hashMap.put((Object)"sdk_key", (Object)this.f.ax());
        }
        if (this.f.M() != null) {
            map = this.f.M().e();
            map2 = this.f.M().g();
        } else {
            map = this.f.K().h();
            map2 = this.f.K().b();
        }
        hashMap.put((Object)"package_name", (Object)String.valueOf((Object)map.get((Object)"package_name")));
        hashMap.put((Object)"app_version", (Object)String.valueOf((Object)map.get((Object)"app_version")));
        hashMap.put((Object)"platform", (Object)String.valueOf((Object)map2.get((Object)"platform")));
        hashMap.put((Object)"os", (Object)String.valueOf((Object)map2.get((Object)"os")));
        return hashMap;
    }

    public void run() {
        Map<String, String> map = this.a();
        JSONObject jSONObject = this.b();
        if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fO)).booleanValue() || ((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fL)).booleanValue()) {
            JsonUtils.putAll((JSONObject)jSONObject, map);
            map = null;
        }
        x<JSONObject> x2 = new x<JSONObject>(com.applovin.impl.sdk.network.c.a((o)this.f).b("POST").a(b.c((o)this.f)).c(b.d((o)this.f)).a(map).a(jSONObject).a((Object)new JSONObject()).b(((Long)this.f.a(a.g)).intValue()).a(r.a.a((int)((Integer)this.f.a(com.applovin.impl.sdk.c.b.fE)))).a(), this.f, this.g()){

            public void a(int n2, String string, JSONObject jSONObject) {
                c.this.a.a(n2, string, (Object)jSONObject);
            }

            public void a(JSONObject jSONObject, int n2) {
                c.this.a.a((Object)jSONObject, n2);
            }
        };
        x2.a(a.c);
        x2.b(a.d);
        this.f.G().a((d)x2);
    }

}

