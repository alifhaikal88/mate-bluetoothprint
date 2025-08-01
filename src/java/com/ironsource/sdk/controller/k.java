/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.sdk.g.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  java.util.Map
 */
package com.ironsource.sdk.controller;

import android.text.TextUtils;
import com.ironsource.sdk.b;
import com.ironsource.sdk.g.c;
import com.ironsource.sdk.g.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class k {
    private final Map<String, c> a = new LinkedHashMap();
    private final Map<String, c> b = new LinkedHashMap();
    private final Map<String, c> c = new LinkedHashMap();

    private void a(d.e e2, String string, c c2) {
        Map<String, c> map;
        if (!TextUtils.isEmpty((CharSequence)string) && (map = this.a(e2)) != null) {
            map.put((Object)string, (Object)c2);
        }
    }

    public final c a(d.e e2, b b2) {
        c c2 = new c(b2);
        this.a(e2, b2.b, c2);
        return c2;
    }

    public final c a(d.e e2, String string) {
        Map<String, c> map;
        if (!TextUtils.isEmpty((CharSequence)string) && (map = this.a(e2)) != null) {
            return (c)map.get((Object)string);
        }
        return null;
    }

    Map<String, c> a(d.e e2) {
        if (e2.name().equalsIgnoreCase(d.e.e.name())) {
            return this.a;
        }
        if (e2.name().equalsIgnoreCase(d.e.c.name())) {
            return this.b;
        }
        if (e2.name().equalsIgnoreCase(d.e.a.name())) {
            return this.c;
        }
        return null;
    }

    public final Collection<c> b(d.e e2) {
        Map<String, c> map = this.a(e2);
        if (map != null) {
            return map.values();
        }
        return new ArrayList();
    }
}

