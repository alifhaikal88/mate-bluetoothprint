/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.a;

import com.applovin.impl.mediation.debugger.b.a.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class a
implements Comparable<a> {
    private final String a;
    private final String b;
    private final MaxAdFormat c;
    private final b d;
    private final List<b> e;

    public a(JSONObject jSONObject, Map<String, com.applovin.impl.mediation.debugger.b.c.b> map, o o2) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "display_name", "");
        this.c = MaxAdFormat.formatFromString((String)JsonUtils.getString(jSONObject, "format", null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "waterfalls", new JSONArray());
        this.e = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject2 == null) continue;
            b b2 = new b(jSONObject2, map, this.c, o2);
            this.e.add((Object)b2);
        }
        boolean bl = this.e.isEmpty();
        b b3 = null;
        if (!bl) {
            b3 = (b)this.e.get(0);
        }
        this.d = b3;
    }

    public int a(a a2) {
        return this.b.compareToIgnoreCase(a2.b);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        MaxAdFormat maxAdFormat = this.c;
        if (maxAdFormat != null) {
            return maxAdFormat.getLabel();
        }
        return "Unknown";
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((a)object);
    }

    public MaxAdFormat d() {
        return this.c;
    }

    public b e() {
        return this.d;
    }

    public List<b> f() {
        return this.e;
    }

    public String g() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n---------- ");
        stringBuilder.append(this.b);
        stringBuilder.append(" ----------");
        stringBuilder.append("\nIdentifier - ");
        stringBuilder.append(this.a);
        stringBuilder.append("\nFormat     - ");
        stringBuilder.append(this.c());
        return stringBuilder.toString();
    }
}

