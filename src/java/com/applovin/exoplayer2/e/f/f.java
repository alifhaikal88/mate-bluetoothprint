/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.b.r$a
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.y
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
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;

final class f
implements e {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;

    private f(long[] arrl, long[] arrl2, long l2, long l3) {
        this.a = arrl;
        this.b = arrl2;
        this.c = l2;
        this.d = l3;
    }

    public static f a(long l2, long l3, r.a a2, y y2) {
        y2.e(10);
        int n2 = y2.q();
        if (n2 <= 0) {
            return null;
        }
        int n3 = a2.d;
        long l4 = n2;
        int n4 = n3 >= 32000 ? 1152 : 576;
        long l5 = ai.d((long)l4, (long)(1000000L * (long)n4), (long)n3);
        int n5 = y2.i();
        int n6 = y2.i();
        int n7 = y2.i();
        y2.e(2);
        long l6 = l3 + (long)a2.c;
        long[] arrl = new long[n5];
        long[] arrl2 = new long[n5];
        long l7 = l3;
        for (int i2 = 0; i2 < n5; ++i2) {
            int n8;
            int n9 = n6;
            long l8 = l5 * (long)i2;
            long l9 = l6;
            arrl[i2] = l8 / (long)n5;
            arrl2[i2] = Math.max((long)l7, (long)l9);
            if (n7 != 1) {
                if (n7 != 2) {
                    if (n7 != 3) {
                        if (n7 != 4) {
                            return null;
                        }
                        n8 = y2.w();
                    } else {
                        n8 = y2.m();
                    }
                } else {
                    n8 = y2.i();
                }
            } else {
                n8 = y2.h();
            }
            l7 += (long)(n8 * n9);
            l6 = l9;
            n6 = n9;
        }
        if (l2 != -1L && l2 != l7) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("VBRI data size mismatch: ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l7);
            q.c((String)"VbriSeeker", (String)stringBuilder.toString());
        }
        f f2 = new f(arrl, arrl2, l5, l7);
        return f2;
    }

    public v.a a(long l2) {
        int n2 = ai.a((long[])this.a, (long)l2, (boolean)true, (boolean)true);
        w w2 = new w(this.a[n2], this.b[n2]);
        if (w2.b < l2 && n2 != this.a.length - 1) {
            long[] arrl = this.a;
            int n3 = n2 + 1;
            return new v.a(w2, new w(arrl[n3], this.b[n3]));
        }
        return new v.a(w2);
    }

    public boolean a() {
        return true;
    }

    public long b() {
        return this.c;
    }

    @Override
    public long c() {
        return this.d;
    }

    @Override
    public long c(long l2) {
        return this.a[ai.a((long[])this.b, (long)l2, (boolean)true, (boolean)true)];
    }
}

