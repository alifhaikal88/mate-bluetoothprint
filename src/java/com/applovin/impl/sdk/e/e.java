/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.c
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

class e
extends d {
    e(o o2) {
        super("TaskApiSubmitData", o2);
    }

    private void a(Map<String, String> map, JSONObject jSONObject) {
        x<JSONObject> x2 = new x<JSONObject>(com.applovin.impl.sdk.network.c.a(this.f).a(i.a((String)"2.0/device", (o)this.f)).c(i.b((String)"2.0/device", (o)this.f)).a(map).a(jSONObject).b("POST").f((Boolean)this.f.a(b.fY)).a(new JSONObject()).a((JSONObject)((Integer)this.f.a(b.dC))).a((JSONObject)r.a.a((Integer)this.f.a(b.fJ))).a(), this.f){

            public void a(int n2, String string2, JSONObject jSONObject) {
                i.a((int)n2, (o)this.f);
            }

            public void a(JSONObject jSONObject, int n2) {
                e.this.a(jSONObject);
            }
        };
        x2.a(b.bj);
        x2.b(b.bk);
        this.f.G().a((d)x2);
    }

    private void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        this.f.H().a(b.ad, (Object)JsonUtils.getString(jSONObject2, "device_id", ""));
        this.f.H().a(b.ag, (Object)JsonUtils.getString(jSONObject2, "device_token", ""));
        this.f.H().a(b.ah, (Object)JsonUtils.getLong(jSONObject2, "publisher_id", 0L));
        i.e((JSONObject)jSONObject2, (o)this.f);
        i.f((JSONObject)jSONObject2, (o)this.f);
        String string2 = JsonUtils.getString(jSONObject2, "latest_version", "");
        if (StringUtils.isValidString(string2) && !AppLovinSdk.VERSION.equals((Object)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Current SDK version (");
            stringBuilder.append(AppLovinSdk.VERSION);
            stringBuilder.append(") is outdated. Please integrate the latest version of the AppLovin SDK (");
            stringBuilder.append(string2);
            stringBuilder.append("). Doing so will improve your CPMs and ensure you have access to the latest revenue earning features.");
            String string3 = stringBuilder.toString();
            if (JsonUtils.valueExists(jSONObject2, "sdk_update_message")) {
                string3 = JsonUtils.getString(jSONObject2, "sdk_update_message", string3);
            }
            y.h("AppLovinSdk", string3);
        }
        this.f.J().b();
    }

    private void b(JSONObject jSONObject) {
        Map<String, Object> map;
        Map<String, Object> map2;
        if (this.f.M() != null) {
            q q2 = this.f.M();
            map = q2.b();
            map2 = q2.e();
        } else {
            p p2 = this.f.K();
            map = p2.d();
            map2 = p2.h();
        }
        w.a((String)"platform", (String)"type", map);
        w.a((String)"api_level", (String)"sdk_version", map);
        JsonUtils.putObject(jSONObject, "device_info", (Object)new JSONObject(map));
        w.a((String)"sdk_version", (String)"applovin_sdk_version", map2);
        w.a((String)"ia", (String)"installed_at", map2);
        JsonUtils.putObject(jSONObject, "app_info", (Object)new JSONObject(map2));
    }

    private void c(JSONObject jSONObject) {
        if (((Boolean)this.f.a(b.eX)).booleanValue()) {
            JsonUtils.putJSONObjectIfValid(jSONObject, "stats", this.f.J().c());
        }
    }

    public void run() {
        if (y.a()) {
            this.h.c(this.g, "Submitting user data...");
        }
        Map map = i.e((o)this.f);
        JSONObject jSONObject = new JSONObject();
        this.b(jSONObject);
        this.c(jSONObject);
        if (((Boolean)this.f.a(b.fR)).booleanValue() || ((Boolean)this.f.a(b.fL)).booleanValue()) {
            JsonUtils.putAll(jSONObject, map);
            map = null;
        }
        this.a((Map<String, String>)map, jSONObject);
    }

}

