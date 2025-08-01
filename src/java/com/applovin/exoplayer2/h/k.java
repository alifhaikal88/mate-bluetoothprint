/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.h.y;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.k.b;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;

public final class k
implements n,
n.a {
    public final p.a a;
    private final long b;
    private final b c;
    private p d;
    private n e;
    private n.a f;
    private a g;
    private boolean h;
    private long i;

    public k(p.a a2, b b2, long l2) {
        this.a = a2;
        this.c = b2;
        this.b = l2;
        this.i = -9223372036854775807L;
    }

    private long e(long l2) {
        long l3 = this.i;
        if (l3 != -9223372036854775807L) {
            l2 = l3;
        }
        return l2;
    }

    @Override
    public long a(long l2, av av2) {
        return ((n)ai.a((Object)this.e)).a(l2, av2);
    }

    @Override
    public long a(d[] arrd, boolean[] arrbl, x[] arrx, boolean[] arrbl2, long l2) {
        long l3;
        long l4 = this.i;
        if (l4 != -9223372036854775807L && l2 == this.b) {
            this.i = -9223372036854775807L;
            l3 = l4;
        } else {
            l3 = l2;
        }
        return ((n)ai.a((Object)this.e)).a(arrd, arrbl, arrx, arrbl2, l3);
    }

    @Override
    public void a(long l2) {
        ((n)ai.a((Object)this.e)).a(l2);
    }

    @Override
    public void a(long l2, boolean bl) {
        ((n)ai.a((Object)this.e)).a(l2, bl);
    }

    @Override
    public void a(n.a a2, long l2) {
        this.f = a2;
        n n2 = this.e;
        if (n2 != null) {
            n2.a(this, this.e(this.b));
        }
    }

    @Override
    public void a(n n2) {
        ((n.a)ai.a((Object)this.f)).a(this);
        a a2 = this.g;
        if (a2 != null) {
            a2.a(this.a);
        }
    }

    @Override
    public void a(p.a a2) {
        n n2;
        long l2 = this.e(this.b);
        this.e = n2 = ((p)com.applovin.exoplayer2.l.a.b((Object)this.d)).b(a2, this.c, l2);
        if (this.f != null) {
            n2.a(this, l2);
        }
    }

    @Override
    public void a(p p2) {
        boolean bl = this.d == null;
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        this.d = p2;
    }

    @Override
    public /* synthetic */ void a(y y2) {
        this.b((n)y2);
    }

    @Override
    public long b(long l2) {
        return ((n)ai.a((Object)this.e)).b(l2);
    }

    @Override
    public ad b() {
        return ((n)ai.a((Object)this.e)).b();
    }

    public void b(n n2) {
        ((n.a)ai.a((Object)this.f)).a((y)this);
    }

    @Override
    public long c() {
        return ((n)ai.a((Object)this.e)).c();
    }

    @Override
    public boolean c(long l2) {
        n n2 = this.e;
        return n2 != null && n2.c(l2);
    }

    @Override
    public long d() {
        return ((n)ai.a((Object)this.e)).d();
    }

    public void d(long l2) {
        this.i = l2;
    }

    @Override
    public long e() {
        return ((n)ai.a((Object)this.e)).e();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void e_() throws IOException {
        try {
            n n2 = this.e;
            if (n2 != null) {
                n2.e_();
                return;
            }
            p p2 = this.d;
            if (p2 == null) return;
            p2.e();
            return;
        }
        catch (IOException iOException) {
            a a2 = this.g;
            if (a2 == null) throw iOException;
            if (this.h) return;
            this.h = true;
            a2.a(this.a, iOException);
        }
    }

    @Override
    public boolean f() {
        n n2 = this.e;
        return n2 != null && n2.f();
    }

    public long g() {
        return this.b;
    }

    public long h() {
        return this.i;
    }

    public void i() {
        if (this.e != null) {
            ((p)com.applovin.exoplayer2.l.a.b((Object)this.d)).a(this.e);
        }
    }

    public static interface a {
        public void a(p.a var1);

        public void a(p.a var1, IOException var2);
    }

}

