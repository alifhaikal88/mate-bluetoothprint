/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.g.l;
import com.applovin.exoplayer2.v;

public final class k {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final v f;
    public final int g;
    public final long[] h;
    public final long[] i;
    public final int j;
    private final l[] k;

    public k(int n2, int n3, long l2, long l3, long l4, v v2, int n4, l[] arrl, int n5, long[] arrl2, long[] arrl3) {
        this.a = n2;
        this.b = n3;
        this.c = l2;
        this.d = l3;
        this.e = l4;
        this.f = v2;
        this.g = n4;
        this.k = arrl;
        this.j = n5;
        this.h = arrl2;
        this.i = arrl3;
    }

    public l a(int n2) {
        l[] arrl = this.k;
        if (arrl == null) {
            return null;
        }
        return arrl[n2];
    }
}

