/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$a
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Collections;
import java.util.List;

public final class i
implements j {
    private final List<ad.a> a;
    private final x[] b;
    private boolean c;
    private int d;
    private int e;
    private long f;

    public i(List<ad.a> list) {
        this.a = list;
        this.b = new x[list.size()];
        this.f = -9223372036854775807L;
    }

    private boolean a(y y2, int n2) {
        if (y2.a() == 0) {
            return false;
        }
        if (y2.h() != n2) {
            this.c = false;
        }
        this.d = -1 + this.d;
        return this.c;
    }

    @Override
    public void a() {
        this.c = false;
        this.f = -9223372036854775807L;
    }

    @Override
    public void a(long l2, int n2) {
        if ((n2 & 4) == 0) {
            return;
        }
        this.c = true;
        if (l2 != -9223372036854775807L) {
            this.f = l2;
        }
        this.e = 0;
        this.d = 2;
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        for (int i2 = 0; i2 < this.b.length; ++i2) {
            ad.a a2 = (ad.a)this.a.get(i2);
            d2.a();
            x x2 = j2.a(d2.b(), 3);
            x2.a(new v.a().a(d2.c()).f("application/dvbsubs").a((List<byte[]>)Collections.singletonList((Object)a2.c)).c(a2.a).a());
            this.b[i2] = x2;
        }
    }

    @Override
    public void a(y y2) {
        if (this.c) {
            if (this.d == 2 && !this.a(y2, 32)) {
                return;
            }
            int n2 = this.d;
            if (n2 == 1 && !this.a(y2, 0)) {
                return;
            }
            int n3 = y2.c();
            int n4 = y2.a();
            for (x x2 : this.b) {
                y2.d(n3);
                x2.a(y2, n4);
            }
            this.e = n4 + this.e;
        }
    }

    @Override
    public void b() {
        if (this.c) {
            if (this.f != -9223372036854775807L) {
                x[] arrx = this.b;
                int n2 = arrx.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    arrx[i2].a(this.f, 1, this.e, 0, null);
                }
            }
            this.c = false;
        }
    }
}

