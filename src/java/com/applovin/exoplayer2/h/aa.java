/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$b
 *  com.applovin.exoplayer2.ab$e
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.l.a;

public final class aa
extends ba {
    private static final Object c = new Object();
    private static final ab d = new ab.b().a("SinglePeriodTimeline").a(Uri.EMPTY).a();
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final Object o;
    private final ab p;
    private final ab.e q;

    public aa(long l2, long l3, long l4, long l5, long l6, long l7, long l8, boolean bl, boolean bl2, boolean bl3, Object object, ab ab2, ab.e e2) {
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = l5;
        this.i = l6;
        this.j = l7;
        this.k = l8;
        this.l = bl;
        this.m = bl2;
        this.n = bl3;
        this.o = object;
        this.p = a.b(ab2);
        this.q = e2;
    }

    public aa(long l2, long l3, long l4, long l5, boolean bl, boolean bl2, boolean bl3, Object object, ab ab2) {
        ab.e e2 = bl3 ? ab2.d : null;
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, l2, l3, l4, l5, bl, bl2, false, object, ab2, e2);
    }

    public aa(long l2, boolean bl, boolean bl2, boolean bl3, Object object, ab ab2) {
        this(l2, l2, 0L, 0L, bl, bl2, bl3, object, ab2);
    }

    public ba.a a(int n2, ba.a a2, boolean bl) {
        a.a(n2, 0, 1);
        Object object = bl ? c : null;
        return a2.a(null, object, 0, this.h, -this.j);
    }

    /*
     * Enabled aggressive block sorting
     */
    public ba.c a(int n2, ba.c c2, long l2) {
        long l3;
        long l4;
        a.a(n2, 0, 1);
        long l5 = this.k;
        if (this.m && !this.n && l2 != 0L && ((l4 = this.i) == -9223372036854775807L || (l5 += l2) > l4)) {
            l3 = -9223372036854775807L;
            return c2.a(ba.c.a, this.p, this.o, this.e, this.f, this.g, this.l, this.m, this.q, l3, this.i, 0, 0, this.j);
        }
        l3 = l5;
        return c2.a(ba.c.a, this.p, this.o, this.e, this.f, this.g, this.l, this.m, this.q, l3, this.i, 0, 0, this.j);
    }

    public Object a(int n2) {
        a.a(n2, 0, 1);
        return c;
    }

    public int b() {
        return 1;
    }

    public int c() {
        return 1;
    }

    public int c(Object object) {
        if (c.equals(object)) {
            return 0;
        }
        return -1;
    }
}

