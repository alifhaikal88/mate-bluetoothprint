/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.p;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;

public final class o
implements v {
    private final p a;
    private final long b;

    public o(p p2, long l2) {
        this.a = p2;
        this.b = l2;
    }

    private w a(long l2, long l3) {
        return new w(l2 * 1000000L / (long)this.a.e, l3 + this.b);
    }

    public v.a a(long l2) {
        a.a(this.a.k);
        long[] arrl = this.a.k.a;
        long[] arrl2 = this.a.k.b;
        int n2 = ai.a(arrl, this.a.a(l2), true, false);
        long l3 = 0L;
        long l4 = n2 == -1 ? l3 : arrl[n2];
        if (n2 != -1) {
            l3 = arrl2[n2];
        }
        w w2 = this.a(l4, l3);
        if (w2.b != l2 && n2 != arrl.length - 1) {
            int n3 = n2 + 1;
            return new v.a(w2, this.a(arrl[n3], arrl2[n3]));
        }
        return new v.a(w2);
    }

    public boolean a() {
        return true;
    }

    public long b() {
        return this.a.a();
    }
}

