/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.c.b$
 *  com.applovin.exoplayer2.e.c.b$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.h
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.e.t
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.e.c.a;
import com.applovin.exoplayer2.e.c.b$;
import com.applovin.exoplayer2.e.c.c;
import com.applovin.exoplayer2.e.c.e;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.t;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

public final class b
implements h {
    public static final l a = $ExternalSyntheticLambda0.INSTANCE;
    private final y b = new y(4);
    private final y c = new y(9);
    private final y d = new y(11);
    private final y e = new y();
    private final c f = new c();
    private j g;
    private int h = 1;
    private boolean i;
    private long j;
    private int k;
    private int l;
    private int m;
    private long n;
    private boolean o;
    private a p;
    private e q;

    public static /* synthetic */ h[] $r8$lambda$qTDikwB8Kcvll7rS7i8UzjaJo3M() {
        return arrh = new h[]{new b()};
    }

    private void a() {
        if (!this.o) {
            this.g.a((v)new v.b(-9223372036854775807L));
            this.o = true;
        }
    }

    private long b() {
        if (this.i) {
            return this.j + this.n;
        }
        if (this.f.a() == -9223372036854775807L) {
            return 0L;
        }
        return this.n;
    }

    private boolean b(i i2) throws IOException {
        if (!i2.a(this.c.d(), 0, 9, true)) {
            return false;
        }
        this.c.d(0);
        this.c.e(4);
        int n2 = this.c.h();
        boolean bl = (n2 & 4) != 0;
        int n3 = n2 & 1;
        boolean bl2 = false;
        if (n3 != 0) {
            bl2 = true;
        }
        if (bl && this.p == null) {
            this.p = new a(this.g.a(8, 1));
        }
        if (bl2 && this.q == null) {
            this.q = new e(this.g.a(9, 2));
        }
        this.g.a();
        this.k = 4 + (this.c.q() - 9);
        this.h = 2;
        return true;
    }

    private void c(i i2) throws IOException {
        i2.b(this.k);
        this.k = 0;
        this.h = 3;
    }

    private boolean d(i i2) throws IOException {
        if (!i2.a(this.d.d(), 0, 11, true)) {
            return false;
        }
        this.d.d(0);
        this.l = this.d.h();
        this.m = this.d.m();
        this.n = this.d.m();
        this.n = 1000L * ((long)(this.d.h() << 24) | this.n);
        this.d.e(3);
        this.h = 4;
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean e(i var1_1) throws IOException {
        block5 : {
            block4 : {
                var2_2 = this.b();
                var4_3 = this.l;
                var5_4 = false;
                if (var4_3 != 8 || this.p == null) break block4;
                this.a();
                var5_4 = this.p.b(this.f(var1_1), var2_2);
                ** GOTO lbl20
            }
            if (var4_3 != 9 || this.q == null) break block5;
            this.a();
            var5_4 = this.q.b(this.f(var1_1), var2_2);
            ** GOTO lbl20
        }
        if (var4_3 == 18 && !this.o) {
            var5_4 = this.f.b(this.f(var1_1), var2_2);
            var9_6 = this.f.a();
            if (var9_6 != -9223372036854775807L) {
                this.g.a((v)new t(this.f.c(), this.f.b(), var9_6));
                this.o = true;
            }
lbl20: // 5 sources:
            var6_5 = true;
        } else {
            var1_1.b(this.m);
            var6_5 = false;
        }
        if (!this.i && var5_4) {
            this.i = true;
            var7_7 = this.f.a() == -9223372036854775807L ? -this.n : 0L;
            this.j = var7_7;
        }
        this.k = 4;
        this.h = 2;
        return var6_5;
    }

    private y f(i i2) throws IOException {
        if (this.m > this.e.e()) {
            y y2 = this.e;
            y2.a(new byte[Math.max((int)(2 * y2.e()), (int)this.m)], 0);
        } else {
            this.e.d(0);
        }
        this.e.c(this.m);
        i2.b(this.e.d(), 0, this.m);
        return this.e;
    }

    public int a(i i2, u u2) throws IOException {
        com.applovin.exoplayer2.l.a.a(this.g);
        do {
            int n2;
            if ((n2 = this.h) != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 == 4) {
                            if (!this.e(i2)) continue;
                            return 0;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.d(i2)) continue;
                    return -1;
                }
                this.c(i2);
                continue;
            }
            if (!this.b(i2)) break;
        } while (true);
        return -1;
    }

    public void a(long l2, long l3) {
        if (l2 == 0L) {
            this.h = 1;
            this.i = false;
        } else {
            this.h = 3;
        }
        this.k = 0;
    }

    public void a(j j2) {
        this.g = j2;
    }

    public boolean a(i i2) throws IOException {
        i2.d(this.b.d(), 0, 3);
        this.b.d(0);
        if (this.b.m() != 4607062) {
            return false;
        }
        i2.d(this.b.d(), 0, 2);
        this.b.d(0);
        if ((250 & this.b.i()) != 0) {
            return false;
        }
        i2.d(this.b.d(), 0, 4);
        this.b.d(0);
        int n2 = this.b.q();
        i2.a();
        i2.c(n2);
        i2.d(this.b.d(), 0, 4);
        this.b.d(0);
        int n3 = this.b.q();
        boolean bl = false;
        if (n3 == 0) {
            bl = true;
        }
        return bl;
    }

    public void c() {
    }
}

