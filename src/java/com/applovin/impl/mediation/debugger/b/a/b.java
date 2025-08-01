/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.a;

import com.applovin.impl.mediation.debugger.b.a.e;
import com.applovin.impl.mediation.debugger.b.a.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private final String a;
    private final String b;
    private final f c;
    private final List<e> d;
    private final List<e> e;
    private boolean f = false;

    b(JSONObject jSONObject, Map<String, com.applovin.impl.mediation.debugger.b.c.b> map, MaxAdFormat maxAdFormat, o o2) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "experiment", null);
        this.c = this.a(jSONObject);
        this.d = this.a("bidders", jSONObject, map, maxAdFormat, o2);
        this.e = this.a("waterfall", jSONObject, map, maxAdFormat, o2);
    }

    private f a(JSONObject jSONObject) {
        return new f(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    private List<e> a(String string2, JSONObject jSONObject, Map<String, com.applovin.impl.mediation.debugger.b.c.b> map, MaxAdFormat maxAdFormat, o o2) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, string2, new JSONArray());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            com.applovin.impl.mediation.debugger.b.c.b b2;
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject2 == null || (b2 = (com.applovin.impl.mediation.debugger.b.c.b)map.get((Object)JsonUtils.getString(jSONObject2, "adapter_class", ""))) == null) continue;
            if (b2.A()) {
                this.f = true;
            }
            arrayList.add((Object)new e(jSONObject2, maxAdFormat, b2, o2));
        }
        return arrayList;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public f c() {
        return this.c;
    }

    public List<e> d() {
        return this.d;
    }

    public List<e> e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }
}

