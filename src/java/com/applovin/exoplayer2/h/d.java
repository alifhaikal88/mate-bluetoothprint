/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  com.applovin.exoplayer2.w
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.h.y;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.io.IOException;

public final class d
implements n,
n.a {
    public final n a;
    long b;
    long c;
    private n.a d;
    private a[] e;
    private long f;

    public d(n n2, boolean bl, long l2, long l3) {
        this.a = n2;
        this.e = new a[0];
        long l4 = bl ? l2 : -9223372036854775807L;
        this.f = l4;
        this.b = l2;
        this.c = l3;
    }

    private static boolean a(long l2, com.applovin.exoplayer2.j.d[] arrd) {
        if (l2 != 0L) {
            for (com.applovin.exoplayer2.j.d d2 : arrd) {
                if (d2 == null) continue;
                v v2 = d2.f();
                if (u.a((String)v2.l, (String)v2.i)) continue;
                return true;
            }
        }
        return false;
    }

    private av b(long l2, av av2) {
        long l3 = ai.a((long)av2.f, (long)0L, (long)(l2 - this.b));
        long l4 = av2.g;
        long l5 = this.c;
        long l6 = l5 == Long.MIN_VALUE ? Long.MAX_VALUE : l5 - l2;
        long l7 = ai.a((long)l4, (long)0L, (long)l6);
        if (l3 == av2.f && l7 == av2.g) {
            return av2;
        }
        return new av(l3, l7);
    }

    @Override
    public long a(long l2, av av2) {
        long l3 = this.b;
        if (l2 == l3) {
            return l3;
        }
        av av3 = this.b(l2, av2);
        return this.a.a(l2, av3);
    }

    @Override
    public long a(com.applovin.exoplayer2.j.d[] arrd, boolean[] arrbl, x[] arrx, boolean[] arrbl2, long l2) {
        long l3;
        long l4;
        this.e = new a[arrx.length];
        x[] arrx2 = new x[arrx.length];
        int n2 = 0;
        for (int i2 = 0; i2 < arrx.length; ++i2) {
            a[] arra = this.e;
            arra[i2] = (a)arrx[i2];
            a a2 = arra[i2];
            x x2 = null;
            if (a2 != null) {
                x2 = arra[i2].a;
            }
            arrx2[i2] = x2;
        }
        long l5 = this.a.a(arrd, arrbl, arrx2, arrbl2, l2);
        long l6 = this.g() && l2 == (l3 = this.b) && d.a(l3, arrd) ? l5 : -9223372036854775807L;
        this.f = l6;
        boolean bl = l5 == l2 || l5 >= this.b && ((l4 = this.c) == Long.MIN_VALUE || l5 <= l4);
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        while (n2 < arrx.length) {
            if (arrx2[n2] == null) {
                this.e[n2] = null;
            } else {
                a[] arra = this.e;
                if (arra[n2] == null || arra[n2].a != arrx2[n2]) {
                    this.e[n2] = new a(arrx2[n2]);
                }
            }
            arrx[n2] = this.e[n2];
            ++n2;
        }
        return l5;
    }

    @Override
    public void a(long l2) {
        this.a.a(l2);
    }

    public void a(long l2, long l3) {
        this.b = l2;
        this.c = l3;
    }

    @Override
    public void a(long l2, boolean bl) {
        this.a.a(l2, bl);
    }

    @Override
    public void a(n.a a2, long l2) {
        this.d = a2;
        this.a.a(this, l2);
    }

    @Override
    public void a(n n2) {
        ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.d)).a(this);
    }

    @Override
    public /* synthetic */ void a(y y2) {
        this.b((n)y2);
    }

    @Override
    public long b(long l2) {
        long l3;
        boolean bl;
        block4 : {
            block3 : {
                this.f = -9223372036854775807L;
                for (a a2 : this.e) {
                    if (a2 == null) continue;
                    a2.a();
                }
                l3 = this.a.b(l2);
                if (l3 == l2) break block3;
                long l4 = l3 LCMP this.b;
                bl = false;
                if (l4 < 0) break block4;
                long l5 = this.c;
                if (l5 == Long.MIN_VALUE) break block3;
                long l6 = l3 LCMP l5;
                bl = false;
                if (l6 > 0) break block4;
            }
            bl = true;
        }
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        return l3;
    }

    @Override
    public ad b() {
        return this.a.b();
    }

    public void b(n n2) {
        ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.d)).a((y)this);
    }

    @Override
    public long c() {
        if (this.g()) {
            long l2 = this.f;
            this.f = -9223372036854775807L;
            long l3 = this.c();
            if (l3 != -9223372036854775807L) {
                l2 = l3;
            }
            return l2;
        }
        long l4 = this.a.c();
        if (l4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long l5 = this.b;
        boolean bl = true;
        boolean bl2 = l4 >= l5;
        com.applovin.exoplayer2.l.a.b((boolean)bl2);
        long l6 = this.c;
        if (l6 != Long.MIN_VALUE && l4 > l6) {
            bl = false;
        }
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        return l4;
    }

    @Override
    public boolean c(long l2) {
        return this.a.c(l2);
    }

    @Override
    public long d() {
        long l2 = this.a.d();
        if (l2 != Long.MIN_VALUE) {
            long l3 = this.c;
            if (l3 != Long.MIN_VALUE && l2 >= l3) {
                return Long.MIN_VALUE;
            }
            return l2;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public long e() {
        long l2 = this.a.e();
        if (l2 != Long.MIN_VALUE) {
            long l3 = this.c;
            if (l3 != Long.MIN_VALUE && l2 >= l3) {
                return Long.MIN_VALUE;
            }
            return l2;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public void e_() throws IOException {
        this.a.e_();
    }

    @Override
    public boolean f() {
        return this.a.f();
    }

    boolean g() {
        return this.f != -9223372036854775807L;
    }

    private final class a
    implements x {
        public final x a;
        private boolean c;

        public a(x x2) {
            this.a = x2;
        }

        @Override
        public int a(long l2) {
            if (d.this.g()) {
                return -3;
            }
            return this.a.a(l2);
        }

        @Override
        public int a(w w2, g g2, int n2) {
            if (d.this.g()) {
                return -3;
            }
            if (this.c) {
                g2.a_(4);
                return -4;
            }
            int n3 = this.a.a(w2, g2, n2);
            if (n3 == -5) {
                v v2 = (v)com.applovin.exoplayer2.l.a.b((Object)w2.b);
                if (v2.B != 0 || v2.C != 0) {
                    int n4 = d.this.b != 0L ? 0 : v2.B;
                    int n5 = d.this.c != Long.MIN_VALUE ? 0 : v2.C;
                    w2.b = v2.a().n(n4).o(n5).a();
                }
                return -5;
            }
            if (d.this.c != Long.MIN_VALUE && (n3 == -4 && g2.d >= d.this.c || n3 == -3 && d.this.d() == Long.MIN_VALUE && !g2.c)) {
                g2.a();
                g2.a_(4);
                this.c = true;
                return -4;
            }
            return n3;
        }

        public void a() {
            this.c = false;
        }

        @Override
        public boolean b() {
            return !d.this.g() && this.a.b();
        }

        @Override
        public void c() throws IOException {
            this.a.c();
        }
    }

}

