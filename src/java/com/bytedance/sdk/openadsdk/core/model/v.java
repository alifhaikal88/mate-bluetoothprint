/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.ab;

public class v {
    public boolean a;
    public long b;
    private ab c = ab.b();
    private ab d = ab.b();
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private int k;

    public ab a() {
        return this.c;
    }

    public void a(int n2) {
        this.k = n2;
    }

    public void a(long l2) {
        this.j = l2;
    }

    public void a(ab ab2) {
        this.c = ab2;
    }

    public void a(ab ab2, ab ab3, int n2, ab ab4) {
        this.e = ab2.a(this.c);
        this.f = ab3.a(ab2);
        this.g = n2;
        this.h = ab4.a(ab3);
    }

    public long b() {
        return this.e;
    }

    public void b(ab ab2) {
        this.d = ab2;
        this.i = ab2.a(this.c);
    }

    public long c() {
        return this.f;
    }

    public long d() {
        return this.g;
    }

    public long e() {
        return this.h;
    }

    public long f() {
        return this.i;
    }

    public long g() {
        return this.j;
    }

    public int h() {
        return this.k;
    }
}

