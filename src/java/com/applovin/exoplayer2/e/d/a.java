/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.g.g
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.e.d.b;
import com.applovin.exoplayer2.e.d.c;
import com.applovin.exoplayer2.e.d.d;
import com.applovin.exoplayer2.e.d.e;
import com.applovin.exoplayer2.e.g.g;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.IOException;

public final class a
implements h {
    private final y a = new y(6);
    private j b;
    private int c;
    private int d;
    private int e;
    private long f = -1L;
    private com.applovin.exoplayer2.g.f.b g;
    private i h;
    private c i;
    private g j;

    private static com.applovin.exoplayer2.g.f.b a(String string2, long l2) throws IOException {
        if (l2 == -1L) {
            return null;
        }
        b b2 = e.a(string2);
        if (b2 == null) {
            return null;
        }
        return b2.a(l2);
    }

    private void a() {
        a.a[] arra = new a.a[]{com.applovin.exoplayer2.l.a.b(this.g)};
        this.a(arra);
        this.c = 5;
    }

    private /* varargs */ void a(a.a ... arra) {
        com.applovin.exoplayer2.l.a.b(this.b).a(1024, 4).a(new v.a().e("image/jpeg").a(new com.applovin.exoplayer2.g.a(arra)).a());
    }

    private int b(i i2) throws IOException {
        this.a.a(2);
        i2.d(this.a.d(), 0, 2);
        return this.a.i();
    }

    private void b() {
        this.a(new a.a[0]);
        com.applovin.exoplayer2.l.a.b(this.b).a();
        this.b.a(new v.b(-9223372036854775807L));
        this.c = 6;
    }

    private void c(i i2) throws IOException {
        this.a.a(2);
        i2.d(this.a.d(), 0, 2);
        i2.c(this.a.i() - 2);
    }

    private void d(i i2) throws IOException {
        int n2;
        this.a.a(2);
        i2.b(this.a.d(), 0, 2);
        this.d = n2 = this.a.i();
        if (n2 == 65498) {
            if (this.f != -1L) {
                this.c = 4;
                return;
            }
            this.b();
            return;
        }
        if ((n2 < 65488 || n2 > 65497) && n2 != 65281) {
            this.c = 1;
        }
    }

    private void e(i i2) throws IOException {
        this.a.a(2);
        i2.b(this.a.d(), 0, 2);
        this.e = this.a.i() - 2;
        this.c = 2;
    }

    private void f(i i2) throws IOException {
        if (this.d == 65505) {
            String string2;
            y y2 = new y(this.e);
            i2.b(y2.d(), 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals((Object)y2.B()) && (string2 = y2.B()) != null) {
                com.applovin.exoplayer2.g.f.b b2;
                this.g = b2 = a.a(string2, i2.d());
                if (b2 != null) {
                    this.f = b2.d;
                }
            }
        } else {
            i2.b(this.e);
        }
        this.c = 0;
    }

    private void g(i i2) throws IOException {
        c c2;
        if (!i2.b(this.a.d(), 0, 1, true)) {
            this.b();
            return;
        }
        i2.a();
        if (this.j == null) {
            this.j = new g();
        }
        this.i = c2 = new c(i2, this.f);
        if (this.j.a((i)c2)) {
            this.j.a((j)new d(this.f, com.applovin.exoplayer2.l.a.b(this.b)));
            this.a();
            return;
        }
        this.b();
    }

    @Override
    public int a(i i2, u u2) throws IOException {
        int n2 = this.c;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    long l2;
                    if (n2 != 4) {
                        int n3;
                        if (n2 != 5) {
                            if (n2 == 6) {
                                return -1;
                            }
                            throw new IllegalStateException();
                        }
                        if (this.i == null || i2 != this.h) {
                            this.h = i2;
                            this.i = new c(i2, this.f);
                        }
                        if ((n3 = com.applovin.exoplayer2.l.a.b(this.j).a((i)this.i, u2)) == 1) {
                            u2.a += this.f;
                        }
                        return n3;
                    }
                    long l3 = i2.c();
                    if (l3 != (l2 = this.f)) {
                        u2.a = l2;
                        return 1;
                    }
                    this.g(i2);
                    return 0;
                }
                this.f(i2);
                return 0;
            }
            this.e(i2);
            return 0;
        }
        this.d(i2);
        return 0;
    }

    @Override
    public void a(long l2, long l3) {
        if (l2 == 0L) {
            this.c = 0;
            this.j = null;
            return;
        }
        if (this.c == 5) {
            com.applovin.exoplayer2.l.a.b(this.j).a(l2, l3);
        }
    }

    @Override
    public void a(j j2) {
        this.b = j2;
    }

    @Override
    public boolean a(i i2) throws IOException {
        int n2;
        if (this.b(i2) != 65496) {
            return false;
        }
        this.d = n2 = this.b(i2);
        if (n2 == 65504) {
            this.c(i2);
            this.d = this.b(i2);
        }
        if (this.d != 65505) {
            return false;
        }
        i2.c(2);
        this.a.a(6);
        i2.d(this.a.d(), 0, 6);
        long l2 = this.a.o() LCMP 1165519206L;
        boolean bl = false;
        if (l2 == false) {
            int n3 = this.a.i();
            bl = false;
            if (n3 == 0) {
                bl = true;
            }
        }
        return bl;
    }

    @Override
    public void c() {
        g g2 = this.j;
        if (g2 != null) {
            g2.c();
        }
    }
}

