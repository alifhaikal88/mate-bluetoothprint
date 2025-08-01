/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.an
 *  com.applovin.exoplayer2.an$a
 *  com.applovin.exoplayer2.an$a$a
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$c
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2;

import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.ba;

public abstract class d
implements an {
    protected final ba.c a = new ba.c();

    protected d() {
    }

    private void b(long l2) {
        long l3 = l2 + this.I();
        long l4 = this.H();
        if (l4 != -9223372036854775807L) {
            l3 = Math.min((long)l3, (long)l4);
        }
        this.a(Math.max((long)l3, (long)0L));
    }

    private int q() {
        int n2 = this.y();
        if (n2 == 1) {
            n2 = 0;
        }
        return n2;
    }

    protected an.a a(an.a a2) {
        an.a.a a3 = new an.a.a().a(a2);
        boolean bl = this.K();
        boolean bl2 = true;
        an.a.a a4 = a3.a(3, bl ^ bl2);
        boolean bl3 = this.o() && !this.K();
        an.a.a a5 = a4.a(4, bl3);
        boolean bl4 = this.a_() && !this.K();
        an.a.a a6 = a5.a(5, bl4);
        boolean bl5 = !this.S().d() && (this.a_() || !this.n() || this.o()) && !this.K();
        an.a.a a7 = a6.a(6, bl5);
        boolean bl6 = this.h() && !this.K();
        an.a.a a8 = a7.a(7, bl6);
        boolean bl7 = !this.S().d() && (this.h() || this.n() && this.m()) && !this.K();
        an.a.a a9 = a8.a(8, bl7).a(9, bl2 ^ this.K());
        boolean bl8 = this.o() && !this.K();
        an.a.a a10 = a9.a(10, bl8);
        if (!this.o() || this.K()) {
            bl2 = false;
        }
        return a10.a(11, bl2).a();
    }

    public final void a(long l2) {
        this.a(this.G(), l2);
    }

    public final boolean a() {
        return this.t() == 3 && this.x() && this.u() == 0;
    }

    public final boolean a(int n2) {
        return this.s().a(n2);
    }

    public final boolean a_() {
        return this.l() != -1;
    }

    public final void b(int n2) {
        this.a(n2, -9223372036854775807L);
    }

    public final void b_() {
        this.b(this.G());
    }

    public final void c() {
        this.b(-this.A());
    }

    public final void d() {
        this.b(this.B());
    }

    public final void f() {
        int n2 = this.l();
        if (n2 != -1) {
            this.b(n2);
        }
    }

    public final void g() {
        if (!this.S().d()) {
            if (this.K()) {
                return;
            }
            boolean bl = this.a_();
            if (this.n() && !this.o()) {
                if (bl) {
                    this.f();
                    return;
                }
            } else {
                if (bl && this.I() <= this.C()) {
                    this.f();
                    return;
                }
                this.a(0L);
            }
        }
    }

    public final boolean h() {
        return this.k() != -1;
    }

    public final void i() {
        int n2 = this.k();
        if (n2 != -1) {
            this.b(n2);
        }
    }

    public final void j() {
        if (!this.S().d()) {
            if (this.K()) {
                return;
            }
            if (this.h()) {
                this.i();
                return;
            }
            if (this.n() && this.m()) {
                this.b_();
            }
        }
    }

    public final int k() {
        ba ba2 = this.S();
        if (ba2.d()) {
            return -1;
        }
        return ba2.a(this.G(), this.q(), this.z());
    }

    public final int l() {
        ba ba2 = this.S();
        if (ba2.d()) {
            return -1;
        }
        return ba2.b(this.G(), this.q(), this.z());
    }

    public final boolean m() {
        ba ba2 = this.S();
        return !ba2.d() && ba2.a((int)this.G(), (ba.c)this.a).j;
    }

    public final boolean n() {
        ba ba2 = this.S();
        return !ba2.d() && ba2.a(this.G(), this.a).e();
    }

    public final boolean o() {
        ba ba2 = this.S();
        return !ba2.d() && ba2.a((int)this.G(), (ba.c)this.a).i;
    }

    public final long p() {
        ba ba2 = this.S();
        if (ba2.d()) {
            return -9223372036854775807L;
        }
        return ba2.a(this.G(), this.a).c();
    }
}

