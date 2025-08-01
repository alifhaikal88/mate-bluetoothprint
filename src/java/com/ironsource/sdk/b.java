/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.ironsource.sdk;

import com.ironsource.sdk.j.a;
import java.util.Map;

public final class b {
    public final boolean a;
    public String b;
    public String c;
    public boolean d;
    public com.ironsource.sdk.a e;
    public Map<String, String> f;
    public a g;
    public boolean h = false;

    b(String string, String string2, boolean bl, boolean bl2, boolean bl3, Map<String, String> map, a a2, com.ironsource.sdk.a a3) {
        this.b = string;
        this.c = string2;
        this.a = bl;
        this.d = bl2;
        this.f = map;
        this.g = a2;
        this.e = a3;
        this.h = bl3;
    }

    public final boolean a() {
        boolean bl;
        com.ironsource.sdk.a a2 = this.e;
        return a2 != null && (bl = a2.b > 0 && a2.a > 0);
    }
}

