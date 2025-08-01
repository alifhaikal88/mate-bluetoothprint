/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.component.d.c;

import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.g;
import com.bytedance.sdk.component.d.k;
import java.util.Map;

public class d<T>
implements k {
    private String a;
    private String b;
    private T c;
    private T d;
    private int e;
    private int f;
    private Map<String, String> g;
    private boolean h;
    private boolean i;
    private g j;
    private int k;

    public d a(c c2, T t2) {
        this.c = t2;
        this.a = c2.e();
        this.b = c2.a();
        this.e = c2.b();
        this.f = c2.c();
        this.i = c2.n();
        this.j = c2.o();
        this.k = c2.p();
        return this;
    }

    public d a(c c2, T t2, Map<String, String> map, boolean bl) {
        this.g = map;
        this.h = bl;
        return this.a(c2, t2);
    }

    @Override
    public String a() {
        return this.b;
    }

    public void a(Object object) {
        this.d = this.c;
        this.c = object;
    }

    @Override
    public T b() {
        return this.c;
    }

    @Override
    public T c() {
        return this.d;
    }

    @Override
    public Map<String, String> d() {
        return this.g;
    }

    @Override
    public boolean e() {
        return this.i;
    }

    @Override
    public int f() {
        return this.k;
    }
}

