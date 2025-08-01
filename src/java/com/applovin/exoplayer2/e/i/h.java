/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.b.o;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class h
implements j {
    private final y a = new y(new byte[18]);
    private final String b;
    private String c;
    private x d;
    private int e = 0;
    private int f;
    private int g;
    private long h;
    private v i;
    private int j;
    private long k = -9223372036854775807L;

    public h(String string) {
        this.b = string;
    }

    private boolean a(y y2, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)y2.a(), (int)(n2 - this.f));
        y2.a(arrby, this.f, n4);
        this.f = n3 = n4 + this.f;
        return n3 == n2;
    }

    private boolean b(y y2) {
        while (y2.a() > 0) {
            int n2;
            int n3;
            this.g = n2 = this.g << 8;
            this.g = n3 = n2 | y2.h();
            if (!o.a(n3)) continue;
            byte[] arrby = this.a.d();
            int n4 = this.g;
            arrby[0] = (byte)(255 & n4 >> 24);
            arrby[1] = (byte)(255 & n4 >> 16);
            arrby[2] = (byte)(255 & n4 >> 8);
            arrby[3] = (byte)(n4 & 255);
            this.f = 4;
            this.g = 0;
            return true;
        }
        return false;
    }

    private void c() {
        byte[] arrby = this.a.d();
        if (this.i == null) {
            v v2;
            this.i = v2 = o.a(arrby, this.c, this.b, null);
            this.d.a(v2);
        }
        this.j = o.b(arrby);
        this.h = (int)(1000000L * (long)o.a(arrby) / (long)this.i.z);
    }

    @Override
    public void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.k = -9223372036854775807L;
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
        this.c = d2.c();
        this.d = j2.a(d2.b(), 1);
    }

    @Override
    public void a(y y2) {
        a.a(this.d);
        while (y2.a() > 0) {
            int n2 = this.e;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        int n3;
                        int n4 = Math.min((int)y2.a(), (int)(this.j - this.f));
                        this.d.a(y2, n4);
                        this.f = n3 = n4 + this.f;
                        int n5 = this.j;
                        if (n3 != n5) continue;
                        long l2 = this.k;
                        if (l2 != -9223372036854775807L) {
                            this.d.a(l2, 1, n5, 0, null);
                            this.k += this.h;
                        }
                        this.e = 0;
                        continue;
                    }
                    throw new IllegalStateException();
                }
                if (!this.a(y2, this.a.d(), 18)) continue;
                this.c();
                this.a.d(0);
                this.d.a(this.a, 18);
                this.e = 2;
                continue;
            }
            if (!this.b(y2)) continue;
            this.e = 1;
        }
    }

    @Override
    public void b() {
    }
}

