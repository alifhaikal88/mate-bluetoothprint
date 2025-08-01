/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.Map;

public abstract class d
implements Runnable {
    private final Context a;
    private String b;
    private boolean c;
    protected final o f;
    protected final String g;
    protected final y h;

    public d(String string, o o2) {
        this(string, o2, false, null);
    }

    public d(String string, o o2, String string2) {
        this(string, o2, false, string2);
    }

    public d(String string, o o2, boolean bl) {
        this(string, o2, bl, null);
    }

    public d(String string, o o2, boolean bl, String string2) {
        this.g = string;
        this.f = o2;
        this.h = o2.F();
        this.a = o.au();
        this.c = bl;
        this.b = string2;
    }

    public void a(String string) {
        this.b = string;
    }

    public void a(Throwable throwable) {
        Map<String, String> map = CollectionUtils.map("source", this.g);
        map.put((Object)"top_main_method", (Object)throwable.toString());
        map.put((Object)"details", (Object)StringUtils.emptyIfNull(this.b));
        this.f.ag().a(s.a.e, map);
    }

    public void a(boolean bl) {
        this.c = bl;
    }

    public o d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public Context f() {
        return this.a;
    }

    public boolean g() {
        return this.c;
    }
}

