/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.e;

import com.mbridge.msdk.e.a.e;
import com.mbridge.msdk.e.a.k;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.a.r;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.y;
import java.util.HashMap;
import java.util.Map;

public final class u<T>
extends m<T> {
    private Map<String, String> a;
    private m.b b;
    private o.b<T> c;
    private v d;
    private e e;

    public u(String string2, int n2) {
        super(n2, string2);
    }

    public u(String string2, int n2, int n3) {
        super(n2, string2, n3);
    }

    @Override
    protected final o<T> a(k k2) {
        return this.d.a(k2);
    }

    @Override
    public final r a() {
        if (y.a(this.e)) {
            this.e = new e(30000, 5, 1.0f);
        }
        return this.e;
    }

    @Override
    public final void a(m.b b2) {
        this.b = b2;
    }

    @Override
    public final void a(o.b<T> b2) {
        this.c = b2;
    }

    @Override
    public final void a(v v2) {
        this.d = v2;
    }

    @Override
    protected final void a(T t2) {
        o.b<T> b2 = this.c;
        this.c = b2;
        if (b2 != null) {
            b2.a(t2);
        }
    }

    @Override
    public final void a(Map<String, String> map) {
        this.a = map;
    }

    @Override
    protected final Map<String, String> b() {
        return this.a;
    }

    @Override
    public final Map<String, String> c() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"Content-Type", (Object)"application/x-www-form-urlencoded");
        return hashMap;
    }

    @Override
    public final m.b d() {
        return this.b;
    }
}

