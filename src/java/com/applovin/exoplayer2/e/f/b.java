/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.r
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.e.f.e;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.r;

final class b
implements e {
    private final long a;
    private final r b;
    private final r c;
    private long d;

    public b(long l2, long l3, long l4) {
        r r2;
        r r3;
        this.d = l2;
        this.a = l4;
        this.b = r2 = new r();
        this.c = r3 = new r();
        r2.a(0L);
        r3.a(l3);
    }

    public v.a a(long l2) {
        int n2 = ai.a((r)this.b, (long)l2, (boolean)true, (boolean)true);
        w w2 = new w(this.b.a(n2), this.c.a(n2));
        if (w2.b != l2 && n2 != this.b.a() - 1) {
            r r2 = this.b;
            int n3 = n2 + 1;
            return new v.a(w2, new w(r2.a(n3), this.c.a(n3)));
        }
        return new v.a(w2);
    }

    public void a(long l2, long l3) {
        if (this.b(l2)) {
            return;
        }
        this.b.a(l2);
        this.c.a(l3);
    }

    public boolean a() {
        return true;
    }

    public long b() {
        return this.d;
    }

    public boolean b(long l2) {
        r r2 = this.b;
        return l2 - r2.a(r2.a() - 1) < 100000L;
    }

    @Override
    public long c() {
        return this.a;
    }

    @Override
    public long c(long l2) {
        int n2 = ai.a((r)this.c, (long)l2, (boolean)true, (boolean)true);
        return this.b.a(n2);
    }

    void d(long l2) {
        this.d = l2;
    }
}

