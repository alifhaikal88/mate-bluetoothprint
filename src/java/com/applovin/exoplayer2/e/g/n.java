/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.g.k;
import com.applovin.exoplayer2.l.a;

final class n {
    public final k a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public n(k k2, long[] arrl, int[] arrn, int n2, long[] arrl2, int[] arrn2, long l2) {
        boolean bl = arrn.length == arrl2.length;
        a.a(bl);
        boolean bl2 = arrl.length == arrl2.length;
        a.a(bl2);
        int n3 = arrn2.length;
        int n4 = arrl2.length;
        boolean bl3 = false;
        if (n3 == n4) {
            bl3 = true;
        }
        a.a(bl3);
        this.a = k2;
        this.c = arrl;
        this.d = arrn;
        this.e = n2;
        this.f = arrl2;
        this.g = arrn2;
        this.h = l2;
        this.b = arrl.length;
        if (arrn2.length > 0) {
            int n5 = arrn2.length - 1;
            arrn2[n5] = 536870912 | arrn2[n5];
        }
    }

    public int a(long l2) {
        for (int i2 = com.applovin.exoplayer2.l.ai.a((long[])this.f, (long)l2, (boolean)true, (boolean)false); i2 >= 0; --i2) {
            if ((1 & this.g[i2]) == 0) continue;
            return i2;
        }
        return -1;
    }

    public int b(long l2) {
        for (int i2 = com.applovin.exoplayer2.l.ai.b((long[])this.f, (long)l2, (boolean)true, (boolean)false); i2 < this.f.length; ++i2) {
            if ((1 & this.g[i2]) == 0) continue;
            return i2;
        }
        return -1;
    }
}

