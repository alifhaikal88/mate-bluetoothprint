/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.b.b;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class b
implements j {
    private final com.applovin.exoplayer2.l.x a;
    private final y b;
    private final String c;
    private String d;
    private x e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private v j;
    private int k;
    private long l;

    public b() {
        this(null);
    }

    public b(String string) {
        com.applovin.exoplayer2.l.x x2;
        this.a = x2 = new com.applovin.exoplayer2.l.x(new byte[128]);
        this.b = new y(x2.a);
        this.f = 0;
        this.l = -9223372036854775807L;
        this.c = string;
    }

    private boolean a(y y2, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)y2.a(), (int)(n2 - this.g));
        y2.a(arrby, this.g, n4);
        this.g = n3 = n4 + this.g;
        return n3 == n2;
    }

    private boolean b(y y2) {
        while (y2.a() > 0) {
            if (!this.h) {
                int n2 = y2.h();
                boolean bl = false;
                if (n2 == 11) {
                    bl = true;
                }
                this.h = bl;
                continue;
            }
            int n3 = y2.h();
            if (n3 == 119) {
                this.h = false;
                return true;
            }
            boolean bl = false;
            if (n3 == 11) {
                bl = true;
            }
            this.h = bl;
        }
        return false;
    }

    private void c() {
        this.a.a(0);
        b.a a2 = com.applovin.exoplayer2.b.b.a(this.a);
        if (this.j == null || a2.d != this.j.y || a2.c != this.j.z || !ai.a((Object)a2.a, (Object)this.j.l)) {
            v v2;
            this.j = v2 = new v.a().a(this.d).f(a2.a).k(a2.d).l(a2.c).c(this.c).a();
            this.e.a(v2);
        }
        this.k = a2.e;
        this.i = 1000000L * (long)a2.f / (long)this.j.z;
    }

    @Override
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.l = -9223372036854775807L;
    }

    @Override
    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.l = l2;
        }
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        d2.a();
        this.d = d2.c();
        this.e = j2.a(d2.b(), 1);
    }

    @Override
    public void a(y y2) {
        a.a(this.e);
        while (y2.a() > 0) {
            int n2 = this.f;
            if (n2 != 0) {
                if (n2 != 1) {
                    int n3;
                    if (n2 != 2) continue;
                    int n4 = Math.min((int)y2.a(), (int)(this.k - this.g));
                    this.e.a(y2, n4);
                    this.g = n3 = n4 + this.g;
                    int n5 = this.k;
                    if (n3 != n5) continue;
                    long l2 = this.l;
                    if (l2 != -9223372036854775807L) {
                        this.e.a(l2, 1, n5, 0, null);
                        this.l += this.i;
                    }
                    this.f = 0;
                    continue;
                }
                if (!this.a(y2, this.b.d(), 128)) continue;
                this.c();
                this.b.d(0);
                this.e.a(this.b, 128);
                this.f = 2;
                continue;
            }
            if (!this.b(y2)) continue;
            this.f = 1;
            this.b.d()[0] = 11;
            this.b.d()[1] = 119;
            this.g = 2;
        }
    }

    @Override
    public void b() {
    }
}

