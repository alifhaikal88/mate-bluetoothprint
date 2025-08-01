/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;

public final class t
implements v {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final boolean d;

    public t(long[] arrl, long[] arrl2, long l2) {
        boolean bl = arrl.length == arrl2.length;
        a.a(bl);
        int n2 = arrl2.length;
        boolean bl2 = n2 > 0;
        this.d = bl2;
        if (bl2 && arrl2[0] > 0L) {
            int n3 = n2 + 1;
            long[] arrl3 = new long[n3];
            this.a = arrl3;
            long[] arrl4 = new long[n3];
            this.b = arrl4;
            System.arraycopy((Object)arrl, (int)0, (Object)arrl3, (int)1, (int)n2);
            System.arraycopy((Object)arrl2, (int)0, (Object)arrl4, (int)1, (int)n2);
        } else {
            this.a = arrl;
            this.b = arrl2;
        }
        this.c = l2;
    }

    public v.a a(long l2) {
        if (!this.d) {
            return new v.a(w.a);
        }
        int n2 = ai.a(this.b, l2, true, true);
        w w2 = new w(this.b[n2], this.a[n2]);
        if (w2.b != l2 && n2 != this.b.length - 1) {
            long[] arrl = this.b;
            int n3 = n2 + 1;
            return new v.a(w2, new w(arrl[n3], this.a[n3]));
        }
        return new v.a(w2);
    }

    public boolean a() {
        return this.d;
    }

    public long b() {
        return this.c;
    }
}

