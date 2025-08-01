/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.b.r$a
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.y
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.e.f.e;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;

final class g
implements e {
    private final long a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final long[] f;

    private g(long l2, int n2, long l3) {
        this(l2, n2, l3, -1L, null);
    }

    private g(long l2, int n2, long l3, long l4, long[] arrl) {
        this.a = l2;
        this.b = n2;
        this.c = l3;
        this.f = arrl;
        this.d = l4;
        long l5 = -1L;
        if (l4 != l5) {
            l5 = l2 + l4;
        }
        this.e = l5;
    }

    private long a(int n2) {
        return this.c * (long)n2 / 100L;
    }

    public static g a(long l2, long l3, r.a a2, y y2) {
        int n2;
        int n3 = a2.g;
        int n4 = a2.d;
        int n5 = y2.q();
        if ((n5 & 1) == 1 && (n2 = y2.w()) != 0) {
            long l4;
            long l5 = ai.d((long)n2, (long)(1000000L * (long)n3), (long)n4);
            if ((n5 & 6) != 6) {
                g g2 = new g(l3, a2.c, l5);
                return g2;
            }
            long l6 = y2.o();
            long[] arrl = new long[100];
            for (int i2 = 0; i2 < 100; ++i2) {
                arrl[i2] = y2.h();
            }
            if (l2 != -1L && l2 != (l4 = l3 + l6)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("XING data size mismatch: ");
                stringBuilder.append(l2);
                stringBuilder.append(", ");
                stringBuilder.append(l4);
                q.c((String)"XingSeeker", (String)stringBuilder.toString());
            }
            g g3 = new g(l3, a2.c, l5, l6, arrl);
            return g3;
        }
        return null;
    }

    public v.a a(long l2) {
        if (!this.a()) {
            return new v.a(new w(0L, this.a + (long)this.b));
        }
        long l3 = ai.a((long)l2, (long)0L, (long)this.c);
        double d2 = l3;
        Double.isNaN((double)d2);
        double d3 = d2 * 100.0;
        double d4 = this.c;
        Double.isNaN((double)d4);
        double d5 = d3 / d4;
        double d6 = 0.0;
        if (!(d5 <= d6)) {
            if (d5 >= 100.0) {
                d6 = 256.0;
            } else {
                int n2 = (int)d5;
                long[] arrl = (long[])a.a((Object)this.f);
                double d7 = arrl[n2];
                double d8 = n2 == 99 ? 256.0 : (double)arrl[n2 + 1];
                double d9 = n2;
                Double.isNaN((double)d9);
                double d10 = d5 - d9;
                Double.isNaN((double)d7);
                double d11 = d10 * (d8 - d7);
                Double.isNaN((double)d7);
                d6 = d7 + d11;
            }
        }
        double d12 = d6 / 256.0;
        double d13 = this.d;
        Double.isNaN((double)d13);
        return new v.a(new w(l3, ai.a((long)Math.round((double)(d12 * d13)), (long)this.b, (long)(this.d - 1L)) + this.a));
    }

    public boolean a() {
        return this.f != null;
    }

    public long b() {
        return this.c;
    }

    @Override
    public long c() {
        return this.e;
    }

    @Override
    public long c(long l2) {
        long l3 = l2 - this.a;
        if (this.a() && l3 > (long)this.b) {
            double d2;
            long[] arrl = (long[])a.a((Object)this.f);
            double d3 = l3;
            Double.isNaN((double)d3);
            double d4 = d3 * 256.0;
            double d5 = this.d;
            Double.isNaN((double)d5);
            double d6 = d4 / d5;
            int n2 = ai.a((long[])arrl, (long)((long)d6), (boolean)true, (boolean)true);
            long l4 = this.a(n2);
            long l5 = arrl[n2];
            int n3 = n2 + 1;
            long l6 = this.a(n3);
            long l7 = n2 == 99 ? 256L : arrl[n3];
            if (l5 == l7) {
                d2 = 0.0;
            } else {
                double d7 = l5;
                Double.isNaN((double)d7);
                double d8 = d6 - d7;
                double d9 = l7 - l5;
                Double.isNaN((double)d9);
                d2 = d8 / d9;
            }
            double d10 = l6 - l4;
            Double.isNaN((double)d10);
            return l4 + Math.round((double)(d2 * d10));
        }
        return 0L;
    }
}

