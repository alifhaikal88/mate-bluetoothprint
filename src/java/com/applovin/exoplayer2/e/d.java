/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;

public class d
implements v {
    private final long a;
    private final long b;
    private final int c;
    private final long d;
    private final int e;
    private final long f;
    private final boolean g;

    public d(long l2, long l3, int n2, int n3, boolean bl) {
        this.a = l2;
        this.b = l3;
        if (n3 == -1) {
            n3 = 1;
        }
        this.c = n3;
        this.e = n2;
        this.g = bl;
        if (l2 == -1L) {
            this.d = -1L;
            this.f = -9223372036854775807L;
            return;
        }
        this.d = l2 - l3;
        this.f = d.a(l2, l3, n2);
    }

    private static long a(long l2, long l3, int n2) {
        return 1000000L * (8L * Math.max((long)0L, (long)(l2 - l3))) / (long)n2;
    }

    private long c(long l2) {
        long l3 = l2 * (long)this.e / 8000000L;
        int n2 = this.c;
        long l4 = l3 / (long)n2 * (long)n2;
        long l5 = this.d;
        if (l5 != -1L) {
            l4 = Math.min((long)l4, (long)(l5 - (long)n2));
        }
        return Math.max((long)l4, (long)0L) + this.b;
    }

    public v.a a(long l2) {
        int n2;
        if (this.d == -1L && !this.g) {
            return new v.a(new w(0L, this.b));
        }
        long l3 = this.c(l2);
        long l4 = this.b(l3);
        w w2 = new w(l4, l3);
        if (this.d != -1L && l4 < l2 && l3 + (long)(n2 = this.c) < this.a) {
            long l5 = l3 + (long)n2;
            return new v.a(w2, new w(this.b(l5), l5));
        }
        return new v.a(w2);
    }

    public boolean a() {
        return this.d != -1L || this.g;
        {
        }
    }

    public long b() {
        return this.f;
    }

    public long b(long l2) {
        return d.a(l2, this.b, this.e);
    }
}

