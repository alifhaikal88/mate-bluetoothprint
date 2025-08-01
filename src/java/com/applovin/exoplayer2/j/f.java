/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.j.j
 *  com.applovin.exoplayer2.l.u
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.j;

import android.util.Pair;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.j.j;
import com.applovin.exoplayer2.j.k;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;

public abstract class f
extends j {
    private a a;

    private static int a(as[] arras, ac ac2, int[] arrn, boolean bl) throws p {
        int n2 = arras.length;
        int n3 = 0;
        boolean bl2 = true;
        for (int i2 = 0; i2 < arras.length; ++i2) {
            as as2 = arras[i2];
            int n4 = 0;
            for (int i3 = 0; i3 < ac2.a; ++i3) {
                n4 = Math.max((int)n4, (int)as.-CC.c((int)as2.a(ac2.a(i3))));
            }
            boolean bl3 = arrn[i2] == 0;
            if (n4 <= n3 && (n4 != n3 || !bl || bl2 || !bl3)) continue;
            n2 = i2;
            bl2 = bl3;
            n3 = n4;
        }
        return n2;
    }

    private static int[] a(as as2, ac ac2) throws p {
        int[] arrn = new int[ac2.a];
        for (int i2 = 0; i2 < ac2.a; ++i2) {
            arrn[i2] = as2.a(ac2.a(i2));
        }
        return arrn;
    }

    private static int[] a(as[] arras) throws p {
        int n2 = arras.length;
        int[] arrn = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrn[i2] = arras[i2].o();
        }
        return arrn;
    }

    protected abstract Pair<at[], d[]> a(a var1, int[][][] var2, int[] var3, p.a var4, ba var5) throws p;

    public final k a(as[] arras, ad ad2, p.a a2, ba ba2) throws p {
        int[] arrn = new int[1 + arras.length];
        int n2 = 1 + arras.length;
        ac[][] arrarrac = new ac[n2][];
        int[][][] arrarrn = new int[1 + arras.length][][];
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrarrac[i2] = new ac[ad2.b];
            arrarrn[i2] = new int[ad2.b][];
        }
        int[] arrn2 = f.a(arras);
        for (int i3 = 0; i3 < ad2.b; ++i3) {
            ac ac2 = ad2.a(i3);
            boolean bl = u.e((String)ac2.a((int)0).l) == 5;
            int n4 = f.a(arras, ac2, arrn, bl);
            int[] arrn3 = n4 == arras.length ? new int[ac2.a] : f.a(arras[n4], ac2);
            int n5 = arrn[n4];
            arrarrac[n4][n5] = ac2;
            arrarrn[n4][n5] = arrn3;
            arrn[n4] = 1 + arrn[n4];
        }
        ad[] arrad = new ad[arras.length];
        String[] arrstring = new String[arras.length];
        int[] arrn4 = new int[arras.length];
        while (n3 < arras.length) {
            int n6 = arrn[n3];
            arrad[n3] = new ad(ai.a(arrarrac[n3], n6));
            arrarrn[n3] = (int[][])ai.a(arrarrn[n3], n6);
            arrstring[n3] = arras[n3].y();
            arrn4[n3] = arras[n3].a();
            ++n3;
        }
        int n7 = arrn[arras.length];
        ad ad3 = new ad(ai.a(arrarrac[arras.length], n7));
        a a3 = new a(arrstring, arrn4, arrad, arrn2, arrarrn, ad3);
        Pair<at[], d[]> pair = this.a(a3, arrarrn, arrn2, a2, ba2);
        return new k((at[])pair.first, (d[])pair.second, a3);
    }

    public final void a(Object object) {
        this.a = (a)object;
    }

    public static final class a {
        private final int a;
        private final String[] b;
        private final int[] c;
        private final ad[] d;
        private final int[] e;
        private final int[][][] f;
        private final ad g;

        a(String[] arrstring, int[] arrn, ad[] arrad, int[] arrn2, int[][][] arrn3, ad ad2) {
            this.b = arrstring;
            this.c = arrn;
            this.d = arrad;
            this.f = arrn3;
            this.e = arrn2;
            this.g = ad2;
            this.a = arrn.length;
        }

        public int a() {
            return this.a;
        }

        public int a(int n2) {
            return this.c[n2];
        }

        public ad b(int n2) {
            return this.d[n2];
        }
    }

}

