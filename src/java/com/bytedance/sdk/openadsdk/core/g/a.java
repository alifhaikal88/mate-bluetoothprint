/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.j
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.b;
import com.bytedance.sdk.openadsdk.core.g.c;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.g.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    d a = new d(this);
    b b;
    c c;
    private String d;
    private String e;
    private String f;
    private String g;
    private double h;
    private int i;
    private int j;
    private String k;
    private final Set<j> l = new HashSet();
    private String m = "VAST_ACTION_BUTTON";
    private boolean n = false;
    private String o;

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a a2 = new a();
        a2.a.a(jSONObject.optJSONObject("videoTrackers"));
        a2.b = b.a(jSONObject.optJSONObject("vastIcon"));
        a2.c = c.b(jSONObject.optJSONObject("endCard"));
        a2.d = jSONObject.optString("title");
        a2.e = jSONObject.optString("description");
        a2.f = jSONObject.optString("clickThroughUrl");
        a2.g = jSONObject.optString("videoUrl");
        a2.h = jSONObject.optDouble("videDuration");
        a2.k = jSONObject.optString("tag");
        a2.i = jSONObject.optInt("videoWidth");
        a2.i = jSONObject.optInt("videoHeight");
        a2.l.addAll((Collection)j.a((JSONArray)jSONObject.optJSONArray("viewabilityVendor")));
        return a2;
    }

    private JSONArray p() {
        JSONArray jSONArray = new JSONArray();
        for (j j2 : this.l) {
            if (j2 == null) continue;
            jSONArray.put((Object)j2.d());
        }
        return jSONArray;
    }

    public d a() {
        return this.a;
    }

    public void a(double d2) {
        this.h = d2;
    }

    public void a(int n2) {
        this.i = n2;
    }

    public void a(b b2) {
        if (b2 != null) {
            b2.a(this.g);
        }
        this.b = b2;
    }

    public void a(c c2) {
        if (c2 != null) {
            c2.a(this.g);
        }
        this.c = c2;
    }

    public void a(q q2) {
        c c2;
        this.a.a(q2);
        b b2 = this.b;
        if (b2 != null) {
            b2.a(q2);
        }
        if ((c2 = this.c) != null) {
            c2.a(q2);
        }
    }

    public void a(String string) {
        this.d = string;
    }

    public void a(Set<j> set) {
        if (set != null && set.size() > 0) {
            this.l.addAll(set);
        }
    }

    public b b() {
        return this.b;
    }

    public void b(int n2) {
        this.j = n2;
    }

    public void b(String string) {
        this.e = string;
    }

    public c c() {
        return this.c;
    }

    public void c(String string) {
        this.f = string;
    }

    public String d() {
        return this.d;
    }

    public void d(String string) {
        this.g = string;
    }

    public String e() {
        return this.e;
    }

    public void e(String string) {
        this.m = string;
    }

    public String f() {
        return this.f;
    }

    public void f(String string) {
        this.k = string;
        this.a.a(string);
    }

    public String g() {
        return this.g;
    }

    public void g(String string) {
        this.o = string;
    }

    public double h() {
        return this.h;
    }

    public String i() {
        String string = this.f;
        if (!TextUtils.isEmpty((CharSequence)this.o)) {
            String string2 = this.o;
            this.o = null;
            return string2;
        }
        String string3 = this.m;
        string3.hashCode();
        if (!string3.equals((Object)"VAST_ICON")) {
            c c2;
            if (string3.equals((Object)"VAST_END_CARD") && (c2 = this.c) != null && !TextUtils.isEmpty((CharSequence)c2.h)) {
                string = this.c.h;
            }
        } else {
            b b2 = this.b;
            if (b2 != null && !TextUtils.isEmpty((CharSequence)b2.h)) {
                string = this.b.h;
            }
        }
        this.m = "VAST_ACTION_BUTTON";
        return string;
    }

    public JSONObject j() throws JSONException {
        c c2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", (Object)this.a.a());
        b b2 = this.b;
        if (b2 != null) {
            jSONObject.put("vastIcon", (Object)b2.a());
        }
        if ((c2 = this.c) != null) {
            jSONObject.put("endCard", (Object)c2.a());
        }
        jSONObject.put("title", (Object)this.d);
        jSONObject.put("description", (Object)this.e);
        jSONObject.put("clickThroughUrl", (Object)this.f);
        jSONObject.put("videoUrl", (Object)this.g);
        jSONObject.put("videDuration", this.h);
        jSONObject.put("tag", (Object)this.k);
        jSONObject.put("videoWidth", this.i);
        jSONObject.put("videoHeight", this.j);
        jSONObject.put("viewabilityVendor", (Object)this.p());
        return jSONObject;
    }

    public String k() {
        return this.k;
    }

    public int l() {
        return this.i;
    }

    public int m() {
        return this.j;
    }

    public Set<j> n() {
        return this.l;
    }

    public void o() {
        this.n = true;
    }
}

