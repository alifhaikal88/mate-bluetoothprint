/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.preference.PreferenceManager
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.c.e
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.b.b.b;
import com.applovin.impl.b.b.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class c {
    private final int a;
    private final String b;
    private final List<Integer> c;
    private final List<Integer> d;
    private final List<Integer> e;
    private boolean f;
    private boolean g;
    private final List<d> h = new ArrayList();

    public c(JSONObject jSONObject) {
        this.a = JsonUtils.getInt((JSONObject)jSONObject, (String)"id", (int)-1);
        this.b = JsonUtils.getString((JSONObject)jSONObject, (String)"name", (String)"");
        this.c = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"personalizedAdPurposes", (List)new ArrayList());
        this.d = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"nonPersonalizedAdPurposes", (List)new ArrayList());
        this.e = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"limitedAdPurposes", (List)new ArrayList());
        List list = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"purposes", (List)new ArrayList());
        List list2 = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"legIntPurposes", (List)new ArrayList());
        List list3 = JsonUtils.getIntegerList((JSONObject)jSONObject, (String)"flexiblePurposes", (List)new ArrayList());
        for (b.b b2 : b.b.values()) {
            b.e e2 = b.e.a;
            if (list3.contains((Object)b2.l)) {
                e2 = b.e.d;
            } else if (list.contains((Object)b2.l)) {
                e2 = b.e.b;
            } else if (list2.contains((Object)b2.l)) {
                e2 = b.e.c;
            }
            this.h.add((Object)new d(b2, this.a, e2));
        }
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)o.au());
        String string2 = (String)e.a((String)com.applovin.impl.sdk.c.d.A.a(), null, String.class, (SharedPreferences)sharedPreferences);
        String string3 = (String)e.a((String)com.applovin.impl.sdk.c.d.B.a(), null, String.class, (SharedPreferences)sharedPreferences);
        this.a(string2);
        this.b(string3);
    }

    public b.a a() {
        ArrayList arrayList = new ArrayList();
        for (d d2 : this.h) {
            if (!d2.a(this.f, this.g)) continue;
            arrayList.add((Object)d2.d().l);
        }
        if (arrayList.containsAll(this.c)) {
            return b.a.a;
        }
        if (arrayList.containsAll(this.d)) {
            return b.a.b;
        }
        if (arrayList.containsAll(this.e)) {
            return b.a.c;
        }
        return b.a.d;
    }

    public b.a a(int n2) {
        if (this.e.contains((Object)n2)) {
            return b.a.c;
        }
        if (this.d.contains((Object)n2)) {
            return b.a.b;
        }
        if (this.c.contains((Object)n2)) {
            return b.a.a;
        }
        return b.a.d;
    }

    public void a(int n2, String string2) {
        d d2 = this.e(n2);
        if (d2 != null) {
            d2.a(string2);
        }
    }

    public void a(String string2) {
        this.f = b.a(string2, -1 + this.a);
    }

    public b.e b(int n2) {
        d d2 = this.e(n2);
        if (d2 != null) {
            return d2.e();
        }
        return b.e.a;
    }

    public void b() {
        this.f = false;
        this.g = false;
        Iterator iterator = this.h.iterator();
        while (iterator.hasNext()) {
            ((d)iterator.next()).c();
        }
    }

    public void b(String string2) {
        this.g = b.a(string2, -1 + this.a);
    }

    public b.d c(int n2) {
        d d2 = this.e(n2);
        if (d2 != null) {
            return b.d.a(d2.a(), d2.b());
        }
        return b.d.d;
    }

    public String c() {
        return this.b;
    }

    public void c(String string2) {
        Iterator iterator = this.h.iterator();
        while (iterator.hasNext()) {
            ((d)iterator.next()).b(string2);
        }
    }

    public void d(String string2) {
        Iterator iterator = this.h.iterator();
        while (iterator.hasNext()) {
            ((d)iterator.next()).c(string2);
        }
    }

    public boolean d() {
        return this.f;
    }

    public boolean d(int n2) {
        d d2 = this.e(n2);
        if (d2 != null) {
            return d2.a(this.f, this.g);
        }
        return false;
    }

    public d e(int n2) {
        if (b.b.a.l <= n2 && n2 <= b.b.values().length) {
            return (d)this.h.get(n2 - 1);
        }
        return null;
    }

    public boolean e() {
        return this.g;
    }
}

