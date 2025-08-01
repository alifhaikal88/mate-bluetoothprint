/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.b.r$a
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class q
implements j {
    private final y a;
    private final r.a b;
    private final String c;
    private x d;
    private String e;
    private int f = 0;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public q() {
        this(null);
    }

    public q(String string) {
        y y2;
        this.a = y2 = new y(4);
        y2.d()[0] = -1;
        this.b = new r.a();
        this.l = -9223372036854775807L;
        this.c = string;
    }

    private void b(y y2) {
        byte[] arrby = y2.d();
        int n2 = y2.b();
        for (int i2 = y2.c(); i2 < n2; ++i2) {
            boolean bl = (255 & arrby[i2]) == 255;
            boolean bl2 = this.i && (224 & arrby[i2]) == 224;
            this.i = bl;
            if (!bl2) continue;
            y2.d(i2 + 1);
            this.i = false;
            this.a.d()[1] = arrby[i2];
            this.g = 2;
            this.f = 1;
            return;
        }
        y2.d(n2);
    }

    private void c(y y2) {
        int n2;
        int n3 = Math.min((int)y2.a(), (int)(4 - this.g));
        y2.a(this.a.d(), this.g, n3);
        this.g = n2 = n3 + this.g;
        if (n2 < 4) {
            return;
        }
        this.a.d(0);
        if (!this.b.a(this.a.q())) {
            this.g = 0;
            this.f = 1;
            return;
        }
        this.k = this.b.c;
        if (!this.h) {
            this.j = 1000000L * (long)this.b.g / (long)this.b.d;
            v v2 = new v.a().a(this.e).f(this.b.b).f(4096).k(this.b.e).l(this.b.d).c(this.c).a();
            this.d.a(v2);
            this.h = true;
        }
        this.a.d(0);
        this.d.a(this.a, 4);
        this.f = 2;
    }

    private void d(y y2) {
        int n2;
        int n3 = Math.min((int)y2.a(), (int)(this.k - this.g));
        this.d.a(y2, n3);
        this.g = n2 = n3 + this.g;
        int n4 = this.k;
        if (n2 < n4) {
            return;
        }
        long l2 = this.l;
        if (l2 != -9223372036854775807L) {
            this.d.a(l2, 1, n4, 0, null);
            this.l += this.j;
        }
        this.g = 0;
        this.f = 0;
    }

    @Override
    public void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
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
        this.e = d2.c();
        this.d = j2.a(d2.b(), 1);
    }

    @Override
    public void a(y y2) {
        a.a(this.d);
        while (y2.a() > 0) {
            int n2 = this.f;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        this.d(y2);
                        continue;
                    }
                    throw new IllegalStateException();
                }
                this.c(y2);
                continue;
            }
            this.b(y2);
        }
    }

    @Override
    public void b() {
    }
}

