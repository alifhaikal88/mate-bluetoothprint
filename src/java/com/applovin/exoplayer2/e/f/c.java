/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.g.e.j
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Double
 *  java.lang.Long
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.f;

import android.util.Pair;
import com.applovin.exoplayer2.e.f.e;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.g.e.j;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;

final class c
implements e {
    private final long[] a;
    private final long[] b;
    private final long c;

    private c(long[] arrl, long[] arrl2, long l2) {
        this.a = arrl;
        this.b = arrl2;
        if (l2 == -9223372036854775807L) {
            l2 = h.b((long)arrl2[-1 + arrl2.length]);
        }
        this.c = l2;
    }

    private static Pair<Long, Long> a(long l2, long[] arrl, long[] arrl2) {
        double d2;
        int n2 = ai.a((long[])arrl, (long)l2, (boolean)true, (boolean)true);
        long l3 = arrl[n2];
        long l4 = arrl2[n2];
        int n3 = n2 + 1;
        if (n3 == arrl.length) {
            return Pair.create((Object)l3, (Object)l4);
        }
        long l5 = arrl[n3];
        long l6 = arrl2[n3];
        if (l5 == l3) {
            d2 = 0.0;
        } else {
            double d3 = l2;
            double d4 = l3;
            Double.isNaN((double)d3);
            Double.isNaN((double)d4);
            double d5 = d3 - d4;
            double d6 = l5 - l3;
            Double.isNaN((double)d6);
            d2 = d5 / d6;
        }
        double d7 = l6 - l4;
        Double.isNaN((double)d7);
        long l7 = l4 + (long)(d2 * d7);
        return Pair.create((Object)l2, (Object)l7);
    }

    public static c a(long l2, j j2, long l3) {
        long l4;
        int n2 = j2.d.length;
        int n3 = n2 + 1;
        long[] arrl = new long[n3];
        long[] arrl2 = new long[n3];
        arrl[0] = l2;
        arrl2[0] = l4 = 0L;
        for (int i2 = 1; i2 <= n2; ++i2) {
            int n4 = j2.b;
            int[] arrn = j2.d;
            int n5 = i2 - 1;
            arrl[i2] = l2 += (long)(n4 + arrn[n5]);
            arrl2[i2] = l4 += (long)(j2.c + j2.e[n5]);
        }
        return new c(arrl, arrl2, l3);
    }

    public v.a a(long l2) {
        Pair<Long, Long> pair = c.a(h.a((long)ai.a((long)l2, (long)0L, (long)this.c)), this.b, this.a);
        return new v.a(new w(h.b((long)((Long)pair.first)), ((Long)pair.second).longValue()));
    }

    public boolean a() {
        return true;
    }

    public long b() {
        return this.c;
    }

    @Override
    public long c() {
        return -1L;
    }

    @Override
    public long c(long l2) {
        return h.b((long)((Long)c.a((long)l2, (long[])this.a, (long[])this.b).second));
    }
}

