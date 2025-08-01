/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.l;

public final class b
implements l {
    private int a;
    private int b;
    private final int c;
    private int d = 2;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;

    public b() {
        this(30000, 0);
    }

    public b(int n2, int n3) {
        if (n2 <= 0) {
            n2 = 30000;
        }
        this.a = n2;
        this.c = n3;
    }

    public b(int n2, int n3, int n4, int n5, int n6) {
        this.e = Math.max((int)n2, (int)0);
        this.f = Math.max((int)n3, (int)0);
        this.g = Math.max((int)n4, (int)0);
        this.h = Math.max((int)n5, (int)0);
        this.c = Math.max((int)n6, (int)0);
    }

    public b(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.e = Math.max((int)n2, (int)0);
        this.f = Math.max((int)n3, (int)0);
        this.g = Math.max((int)n4, (int)0);
        this.h = Math.max((int)n5, (int)0);
        this.c = Math.max((int)n6, (int)0);
        this.d = n7;
    }

    @Override
    public final int a() {
        return this.c;
    }

    @Override
    public final boolean a(a a2) {
        int n2;
        this.b = n2 = 1 + this.b;
        return n2 <= this.c;
    }

    @Override
    public final int b() {
        return this.a;
    }

    @Override
    public final int c() {
        return this.e;
    }

    @Override
    public final int d() {
        return this.f;
    }

    @Override
    public final int e() {
        return this.g;
    }

    @Override
    public final int f() {
        return this.h;
    }
}

