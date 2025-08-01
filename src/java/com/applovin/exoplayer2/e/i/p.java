/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.l.x
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Collections;
import java.util.List;

public final class p
implements j {
    private final String a;
    private final y b;
    private final com.applovin.exoplayer2.l.x c;
    private x d;
    private String e;
    private v f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;
    private String u;

    public p(String string) {
        y y2;
        this.a = string;
        this.b = y2 = new y(1024);
        this.c = new com.applovin.exoplayer2.l.x(y2.d());
        this.k = -9223372036854775807L;
    }

    private void a(int n2) {
        this.b.a(n2);
        this.c.a(this.b.d());
    }

    private void a(com.applovin.exoplayer2.l.x x2) throws ai {
        if (!x2.e()) {
            this.l = true;
            this.b(x2);
        } else if (!this.l) {
            return;
        }
        if (this.m == 0) {
            if (this.n == 0) {
                this.a(x2, this.e(x2));
                if (this.p) {
                    x2.b((int)this.q);
                }
                return;
            }
            throw ai.b(null, null);
        }
        throw ai.b(null, null);
    }

    private void a(com.applovin.exoplayer2.l.x x2, int n2) {
        int n3 = x2.b();
        if ((n3 & 7) == 0) {
            this.b.d(n3 >> 3);
        } else {
            x2.a(this.b.d(), 0, n2 * 8);
            this.b.d(0);
        }
        this.d.a(this.b, n2);
        long l2 = this.k;
        if (l2 != -9223372036854775807L) {
            this.d.a(l2, 1, n2, 0, null);
            this.k += this.s;
        }
    }

    private void b(com.applovin.exoplayer2.l.x x2) throws ai {
        ai ai2;
        int n2 = x2.c(1);
        int n3 = n2 == 1 ? x2.c(1) : 0;
        this.m = n3;
        if (n3 == 0) {
            if (n2 == 1) {
                p.f(x2);
            }
            if (x2.e()) {
                this.n = x2.c(6);
                int n4 = x2.c(4);
                int n5 = x2.c(3);
                if (n4 == 0 && n5 == 0) {
                    boolean bl;
                    if (n2 == 0) {
                        int n6 = x2.b();
                        int n7 = this.d(x2);
                        x2.a(n6);
                        byte[] arrby = new byte[(n7 + 7) / 8];
                        x2.a(arrby, 0, n7);
                        v v2 = new v.a().a(this.e).f("audio/mp4a-latm").d(this.u).k(this.t).l(this.r).a((List<byte[]>)Collections.singletonList((Object)arrby)).c(this.a).a();
                        if (!v2.equals(this.f)) {
                            this.f = v2;
                            this.s = 1024000000L / (long)v2.z;
                            this.d.a(v2);
                        }
                    } else {
                        x2.b((int)p.f(x2) - this.d(x2));
                    }
                    this.c(x2);
                    this.p = bl = x2.e();
                    this.q = 0L;
                    if (bl) {
                        if (n2 == 1) {
                            this.q = p.f(x2);
                        } else {
                            boolean bl2;
                            do {
                                bl2 = x2.e();
                                this.q = (this.q << 8) + (long)x2.c(8);
                            } while (bl2);
                        }
                    }
                    if (x2.e()) {
                        x2.b(8);
                    }
                    return;
                }
                throw ai.b(null, null);
            }
            throw ai.b(null, null);
        }
        ai2 = ai.b(null, null);
        throw ai2;
    }

    private void c(com.applovin.exoplayer2.l.x x2) {
        int n2;
        this.o = n2 = x2.c(3);
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 3 && n2 != 4 && n2 != 5) {
                    if (n2 != 6 && n2 != 7) {
                        throw new IllegalStateException();
                    }
                    x2.b(1);
                    return;
                }
                x2.b(6);
                return;
            }
            x2.b(9);
            return;
        }
        x2.b(8);
    }

    private int d(com.applovin.exoplayer2.l.x x2) throws ai {
        int n2 = x2.a();
        a.a a2 = com.applovin.exoplayer2.b.a.a(x2, true);
        this.u = a2.c;
        this.r = a2.a;
        this.t = a2.b;
        return n2 - x2.a();
    }

    private int e(com.applovin.exoplayer2.l.x x2) throws ai {
        ai ai2;
        if (this.o == 0) {
            int n2;
            int n3 = 0;
            do {
                n2 = x2.c(8);
                n3 += n2;
            } while (n2 == 255);
            return n3;
        }
        ai2 = ai.b(null, null);
        throw ai2;
    }

    private static long f(com.applovin.exoplayer2.l.x x2) {
        return x2.c(8 * (1 + x2.c(2)));
    }

    @Override
    public void a() {
        this.g = 0;
        this.k = -9223372036854775807L;
        this.l = false;
    }

    @Override
    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.k = l2;
        }
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        d2.a();
        this.d = j2.a(d2.b(), 1);
        this.e = d2.c();
    }

    @Override
    public void a(y y2) throws ai {
        a.a(this.d);
        while (y2.a() > 0) {
            int n2 = this.g;
            if (n2 != 0) {
                if (n2 != 1) {
                    int n3;
                    if (n2 != 2) {
                        if (n2 == 3) {
                            int n4;
                            int n5 = Math.min((int)y2.a(), (int)(this.i - this.h));
                            y2.a(this.c.a, this.h, n5);
                            this.h = n4 = n5 + this.h;
                            if (n4 != this.i) continue;
                            this.c.a(0);
                            this.a(this.c);
                            this.g = 0;
                            continue;
                        }
                        throw new IllegalStateException();
                    }
                    this.i = n3 = (-225 & this.j) << 8 | y2.h();
                    if (n3 > this.b.d().length) {
                        this.a(this.i);
                    }
                    this.h = 0;
                    this.g = 3;
                    continue;
                }
                int n6 = y2.h();
                if ((n6 & 224) == 224) {
                    this.j = n6;
                    this.g = 2;
                    continue;
                }
                if (n6 == 86) continue;
                this.g = 0;
                continue;
            }
            if (y2.h() != 86) continue;
            this.g = 1;
        }
    }

    @Override
    public void b() {
    }
}

