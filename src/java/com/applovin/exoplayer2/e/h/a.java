/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.h.e
 *  com.applovin.exoplayer2.e.h.f
 *  com.applovin.exoplayer2.e.h.h
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.h;

import com.applovin.exoplayer2.e.h.e;
import com.applovin.exoplayer2.e.h.f;
import com.applovin.exoplayer2.e.h.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.k;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.IOException;

final class a
implements f {
    private final e a;
    private final long b;
    private final long c;
    private final h d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    public a(h h2, long l2, long l3, long l4, long l5, boolean bl) {
        boolean bl2 = l2 >= 0L && l3 > l2;
        com.applovin.exoplayer2.l.a.a(bl2);
        this.d = h2;
        this.b = l2;
        this.c = l3;
        if (l4 != l3 - l2 && !bl) {
            this.e = 0;
        } else {
            this.f = l5;
            this.e = 4;
        }
        this.a = new e();
    }

    private long c(i i2) throws IOException {
        if (this.i == this.j) {
            return -1L;
        }
        long l2 = i2.c();
        if (!this.a.a(i2, this.j)) {
            long l3 = this.i;
            if (l3 != l2) {
                return l3;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.a(i2, false);
        i2.a();
        long l4 = this.h - this.a.c;
        int n2 = this.a.h + this.a.i;
        if (0L <= l4 && l4 < 72000L) {
            return -1L;
        }
        if (l4 < 0L) {
            this.j = l2;
            this.l = this.a.c;
        } else {
            this.i = i2.c() + (long)n2;
            this.k = this.a.c;
        }
        long l5 = this.j;
        long l6 = this.i;
        if (l5 - l6 < 100000L) {
            this.j = l6;
            return l6;
        }
        long l7 = n2;
        long l8 = l4 <= 0L ? 2L : 1L;
        long l9 = l7 * l8;
        long l10 = i2.c() - l9;
        long l11 = this.j;
        long l12 = this.i;
        return ai.a(l10 + l4 * (l11 - l12) / (this.l - this.k), l12, l11 - 1L);
    }

    private void d(i i2) throws IOException {
        do {
            this.a.a(i2);
            this.a.a(i2, false);
            if (this.a.c > this.h) {
                i2.a();
                return;
            }
            i2.b(this.a.h + this.a.i);
            this.i = i2.c();
            this.k = this.a.c;
        } while (true);
    }

    public long a(i i2) throws IOException {
        int n2 = this.e;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 == 4) {
                            return -1L;
                        }
                        throw new IllegalStateException();
                    }
                } else {
                    long l2 = this.c(i2);
                    if (l2 != -1L) {
                        return l2;
                    }
                    this.e = 3;
                }
                this.d(i2);
                this.e = 4;
                return -(2L + this.k);
            }
        } else {
            long l3;
            this.g = l3 = i2.c();
            this.e = 1;
            long l4 = this.c - 65307L;
            if (l4 > l3) {
                return l4;
            }
        }
        this.f = this.b(i2);
        this.e = 4;
        return this.g;
    }

    public a a() {
        long l2 = this.f LCMP 0L;
        a a2 = null;
        if (l2 != false) {
            a2 = new a();
        }
        return a2;
    }

    public void a(long l2) {
        this.h = ai.a(l2, 0L, this.f - 1L);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }

    long b(i i2) throws IOException {
        EOFException eOFException;
        this.a.a();
        if (this.a.a(i2)) {
            this.a.a(i2, false);
            i2.b(this.a.h + this.a.i);
            long l2 = this.a.c;
            while ((4 & this.a.b) != 4 && this.a.a(i2) && i2.c() < this.c && this.a.a(i2, true)) {
                if (!k.a(i2, this.a.h + this.a.i)) {
                    return l2;
                }
                l2 = this.a.c;
            }
            return l2;
        }
        eOFException = new EOFException();
        throw eOFException;
    }

    public /* synthetic */ v b() {
        return this.a();
    }

    private final class a
    implements v {
        private a() {
        }

        @Override
        public v.a a(long l2) {
            long l3 = a.this.d.b(l2);
            return new v.a(new w(l2, ai.a(a.this.b + l3 * (a.this.c - a.this.b) / a.this.f - 30000L, a.this.b, a.this.c - 1L)));
        }

        @Override
        public boolean a() {
            return true;
        }

        @Override
        public long b() {
            return a.this.d.a(a.this.f);
        }
    }

}

