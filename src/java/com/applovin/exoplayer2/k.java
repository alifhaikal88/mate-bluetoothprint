/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$e
 *  com.applovin.exoplayer2.common.b.d
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2;

import android.os.SystemClock;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.common.b.d;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.z;

public final class k
implements z {
    private final float a;
    private final float b;
    private final long c;
    private final float d;
    private final long e;
    private final long f;
    private final float g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private float n;
    private float o;
    private float p;
    private long q;
    private long r;
    private long s;

    private k(float f2, float f3, long l2, float f4, long l3, long l4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = l2;
        this.d = f4;
        this.e = l3;
        this.f = l4;
        this.g = f5;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = f2;
        this.n = f3;
        this.p = 1.0f;
        this.q = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
    }

    private static long a(long l2, long l3, float f2) {
        return (long)(f2 * (float)l2 + (1.0f - f2) * (float)l3);
    }

    private void b(long l2) {
        long l3;
        long l4 = this.r + 3L * this.s;
        if (this.m > l4) {
            long l5 = h.b(this.c);
            float f2 = this.p - 1.0f;
            float f3 = l5;
            long l6 = (long)(f2 * f3) + (long)(f3 * (this.n - 1.0f));
            long[] arrl = new long[]{l4, this.j, this.m - l6};
            this.m = d.a((long[])arrl);
            return;
        }
        this.m = l3 = ai.a(l2 - (long)(Math.max((float)0.0f, (float)(this.p - 1.0f)) / this.d), this.m, l4);
        long l7 = this.l;
        if (l7 != -9223372036854775807L && l3 > l7) {
            this.m = l7;
        }
    }

    private void b(long l2, long l3) {
        long l4;
        long l5 = l2 - l3;
        long l6 = this.r;
        if (l6 == -9223372036854775807L) {
            this.r = l5;
            this.s = 0L;
            return;
        }
        this.r = l4 = Math.max((long)l5, (long)k.a(l6, l5, this.g));
        long l7 = Math.abs((long)(l5 - l4));
        this.s = k.a(this.s, l7, this.g);
    }

    private void c() {
        long l2 = this.h;
        if (l2 != -9223372036854775807L) {
            long l3;
            long l4;
            long l5 = this.i;
            if (l5 != -9223372036854775807L) {
                l2 = l5;
            }
            if ((l4 = this.k) != -9223372036854775807L && l2 < l4) {
                l2 = l4;
            }
            if ((l3 = this.l) != -9223372036854775807L && l2 > l3) {
                l2 = l3;
            }
        } else {
            l2 = -9223372036854775807L;
        }
        if (this.j == l2) {
            return;
        }
        this.j = l2;
        this.m = l2;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.q = -9223372036854775807L;
    }

    @Override
    public float a(long l2, long l3) {
        if (this.h == -9223372036854775807L) {
            return 1.0f;
        }
        this.b(l2, l3);
        if (this.q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.q < this.c) {
            return this.p;
        }
        this.q = SystemClock.elapsedRealtime();
        this.b(l2);
        long l4 = l2 - this.m;
        this.p = Math.abs((long)l4) < this.e ? 1.0f : ai.a(1.0f + this.d * (float)l4, this.o, this.n);
        return this.p;
    }

    @Override
    public void a() {
        long l2;
        long l3 = this.m;
        if (l3 == -9223372036854775807L) {
            return;
        }
        this.m = l2 = l3 + this.f;
        long l4 = this.l;
        if (l4 != -9223372036854775807L && l2 > l4) {
            this.m = l4;
        }
        this.q = -9223372036854775807L;
    }

    @Override
    public void a(long l2) {
        this.i = l2;
        this.c();
    }

    @Override
    public void a(ab.e e2) {
        this.h = h.b(e2.b);
        this.k = h.b(e2.c);
        this.l = h.b(e2.d);
        float f2 = e2.e != -3.4028235E38f ? e2.e : this.a;
        this.o = f2;
        float f3 = e2.f != -3.4028235E38f ? e2.f : this.b;
        this.n = f3;
        this.c();
    }

    @Override
    public long b() {
        return this.m;
    }

    public static final class a {
        private float a = 0.97f;
        private float b = 1.03f;
        private long c = 1000L;
        private float d = 1.0E-7f;
        private long e = h.b(20L);
        private long f = h.b(500L);
        private float g = 0.999f;

        public k a() {
            k k2 = new k(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            return k2;
        }
    }

}

