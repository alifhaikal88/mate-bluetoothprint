/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;

public final class c
implements v {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public c(int[] arrn, long[] arrl, long[] arrl2, long[] arrl3) {
        int n2;
        this.b = arrn;
        this.c = arrl;
        this.d = arrl2;
        this.e = arrl3;
        this.a = n2 = arrn.length;
        if (n2 > 0) {
            this.f = arrl2[n2 - 1] + arrl3[n2 - 1];
            return;
        }
        this.f = 0L;
    }

    public v.a a(long l2) {
        int n2 = this.b(l2);
        w w2 = new w(this.e[n2], this.c[n2]);
        if (w2.b < l2 && n2 != -1 + this.a) {
            long[] arrl = this.e;
            int n3 = n2 + 1;
            return new v.a(w2, new w(arrl[n3], this.c[n3]));
        }
        return new v.a(w2);
    }

    public boolean a() {
        return true;
    }

    public int b(long l2) {
        return ai.a(this.e, l2, true, true);
    }

    public long b() {
        return this.f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChunkIndex(length=");
        stringBuilder.append(this.a);
        stringBuilder.append(", sizes=");
        stringBuilder.append(Arrays.toString((int[])this.b));
        stringBuilder.append(", offsets=");
        stringBuilder.append(Arrays.toString((long[])this.c));
        stringBuilder.append(", timeUs=");
        stringBuilder.append(Arrays.toString((long[])this.e));
        stringBuilder.append(", durationsUs=");
        stringBuilder.append(Arrays.toString((long[])this.d));
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

