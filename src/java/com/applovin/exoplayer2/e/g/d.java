/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.ai;

final class d {
    public static a a(int n2, long[] arrl, int[] arrn, long l2) {
        int n3 = 8192 / n2;
        int n4 = arrn.length;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n4; ++i2) {
            n6 += ai.a(arrn[i2], n3);
        }
        long[] arrl2 = new long[n6];
        int[] arrn2 = new int[n6];
        long[] arrl3 = new long[n6];
        int[] arrn3 = new int[n6];
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        while (n5 < arrn.length) {
            int n10 = arrn[n5];
            long l3 = arrl[n5];
            while (n10 > 0) {
                int n11 = Math.min((int)n3, (int)n10);
                arrl2[n8] = l3;
                arrn2[n8] = n2 * n11;
                n9 = Math.max((int)n9, (int)arrn2[n8]);
                arrl3[n8] = l2 * (long)n7;
                arrn3[n8] = 1;
                l3 += (long)arrn2[n8];
                n7 += n11;
                n10 -= n11;
                ++n8;
            }
            ++n5;
        }
        long l4 = l2 * (long)n7;
        a a2 = new a(arrl2, arrn2, n9, arrl3, arrn3, l4);
        return a2;
    }

    public static final class a {
        public final long[] a;
        public final int[] b;
        public final int c;
        public final long[] d;
        public final int[] e;
        public final long f;

        private a(long[] arrl, int[] arrn, int n2, long[] arrl2, int[] arrn2, long l2) {
            this.a = arrl;
            this.b = arrn;
            this.c = n2;
            this.d = arrl2;
            this.e = arrn2;
            this.f = l2;
        }
    }

}

