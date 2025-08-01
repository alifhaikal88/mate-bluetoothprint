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

import com.applovin.exoplayer2.b.c;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class d
implements j {
    private final com.applovin.exoplayer2.l.x a;
    private final y b;
    private final String c;
    private String d;
    private x e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private v k;
    private int l;
    private long m;

    public d() {
        this(null);
    }

    public d(String string) {
        com.applovin.exoplayer2.l.x x2;
        this.a = x2 = new com.applovin.exoplayer2.l.x(new byte[16]);
        this.b = new y(x2.a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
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
                if (n2 == 172) {
                    bl = true;
                }
                this.h = bl;
                continue;
            }
            int n3 = y2.h();
            boolean bl = n3 == 172;
            this.h = bl;
            if (n3 != 64 && n3 != 65) continue;
            boolean bl2 = false;
            if (n3 == 65) {
                bl2 = true;
            }
            this.i = bl2;
            return true;
        }
        return false;
    }

    private void c() {
        this.a.a(0);
        c.a a2 = c.a(this.a);
        if (this.k == null || a2.c != this.k.y || a2.b != this.k.z || !"audio/ac4".equals((Object)this.k.l)) {
            v v2;
            this.k = v2 = new v.a().a(this.d).f("audio/ac4").k(a2.c).l(a2.b).c(this.c).a();
            this.e.a(v2);
        }
        this.l = a2.d;
        this.j = 1000000L * (long)a2.e / (long)this.k.z;
    }

    @Override
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
    }

    @Override
    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.m = l2;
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
                    int n4 = Math.min((int)y2.a(), (int)(this.l - this.g));
                    this.e.a(y2, n4);
                    this.g = n3 = n4 + this.g;
                    int n5 = this.l;
                    if (n3 != n5) continue;
                    long l2 = this.m;
                    if (l2 != -9223372036854775807L) {
                        this.e.a(l2, 1, n5, 0, null);
                        this.m += this.j;
                    }
                    this.f = 0;
                    continue;
                }
                if (!this.a(y2, this.b.d(), 16)) continue;
                this.c();
                this.b.d(0);
                this.e.a(this.b, 16);
                this.f = 2;
                continue;
            }
            if (!this.b(y2)) continue;
            this.f = 1;
            this.b.d()[0] = -84;
            byte[] arrby = this.b.d();
            int n6 = this.i ? 65 : 64;
            arrby[1] = n6;
            this.g = 2;
        }
    }

    @Override
    public void b() {
    }
}

