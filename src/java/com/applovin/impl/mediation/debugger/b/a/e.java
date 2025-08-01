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
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.a;

import com.applovin.impl.mediation.debugger.b.a.c;
import com.applovin.impl.mediation.debugger.b.a.d;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class e {
    private final c a;
    private final d b;
    private final List<d> c;

    public e(JSONObject jSONObject, MaxAdFormat maxAdFormat, b b2, o o2) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", null);
        this.b = jSONObject2 != null ? new d(jSONObject2, o2) : null;
        String string2 = JsonUtils.getString(jSONObject, "name", "");
        String string3 = JsonUtils.getString(jSONObject, "display_name", "");
        boolean bl = jSONObject2 != null;
        this.a = new c(string2, string3, bl, b2);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "placements", new JSONArray());
        this.c = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject3 == null) continue;
            this.c.add((Object)new d(jSONObject3, o2));
        }
    }

    public c a() {
        return this.a;
    }

    public d b() {
        return this.b;
    }

    public boolean c() {
        return this.b != null;
    }

    public List<d> d() {
        return this.c;
    }
}

