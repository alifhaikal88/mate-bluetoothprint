/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.h
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.i.b
 *  com.applovin.exoplayer2.e.i.j
 *  com.applovin.exoplayer2.e.i.q
 *  com.applovin.exoplayer2.e.i.u
 *  com.applovin.exoplayer2.e.i.v
 *  com.applovin.exoplayer2.e.i.w$
 *  com.applovin.exoplayer2.e.i.w$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  com.applovin.exoplayer2.l.ag
 *  com.applovin.exoplayer2.l.x
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.i;

import android.util.SparseArray;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.b;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.k;
import com.applovin.exoplayer2.e.i.q;
import com.applovin.exoplayer2.e.i.w$;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

public final class w
implements h {
    public static final l a = $ExternalSyntheticLambda0.INSTANCE;
    private final ag b;
    private final SparseArray<a> c;
    private final y d;
    private final com.applovin.exoplayer2.e.i.v e;
    private boolean f;
    private boolean g;
    private boolean h;
    private long i;
    private com.applovin.exoplayer2.e.i.u j;
    private com.applovin.exoplayer2.e.j k;
    private boolean l;

    public static /* synthetic */ h[] $r8$lambda$klfPWfOfqHUpfVcSre9mrZYpjSs() {
        return arrh = new h[]{new w()};
    }

    public w() {
        this(new ag(0L));
    }

    public w(ag ag2) {
        this.b = ag2;
        this.d = new y(4096);
        this.c = new SparseArray();
        this.e = new com.applovin.exoplayer2.e.i.v();
    }

    private void a(long l2) {
        if (!this.l) {
            this.l = true;
            if (this.e.c() != -9223372036854775807L) {
                com.applovin.exoplayer2.e.i.u u2;
                this.j = u2 = new com.applovin.exoplayer2.e.i.u(this.e.b(), this.e.c(), l2);
                this.k.a(u2.a());
                return;
            }
            this.k.a((v)new v.b(this.e.c()));
        }
    }

    public int a(i i2, u u2) throws IOException {
        com.applovin.exoplayer2.l.a.a(this.k);
        long l2 = i2.d();
        boolean bl = l2 != -1L;
        if (bl && !this.e.a()) {
            return this.e.a(i2, u2);
        }
        this.a(l2);
        com.applovin.exoplayer2.e.i.u u3 = this.j;
        if (u3 != null && u3.b()) {
            return this.j.a(i2, u2);
        }
        i2.a();
        long l3 = l2 != -1L ? l2 - i2.b() : -1L;
        if (l3 != -1L && l3 < 4L) {
            return -1;
        }
        if (!i2.b(this.d.d(), 0, 4, true)) {
            return -1;
        }
        this.d.d(0);
        int n2 = this.d.q();
        if (n2 == 441) {
            return -1;
        }
        if (n2 == 442) {
            i2.d(this.d.d(), 0, 10);
            this.d.d(9);
            i2.b(14 + (7 & this.d.h()));
            return 0;
        }
        if (n2 == 443) {
            i2.d(this.d.d(), 0, 2);
            this.d.d(0);
            i2.b(6 + this.d.i());
            return 0;
        }
        if ((n2 & -256) >> 8 != 1) {
            i2.b(1);
            return 0;
        }
        int n3 = n2 & 255;
        a a2 = (a)this.c.get(n3);
        if (!this.f) {
            if (a2 == null) {
                Object object;
                if (n3 == 189) {
                    object = new b();
                    this.g = true;
                    this.i = i2.c();
                } else if ((n3 & 224) == 192) {
                    object = new q();
                    this.g = true;
                    this.i = i2.c();
                } else {
                    int n4 = n3 & 240;
                    object = null;
                    if (n4 == 224) {
                        object = new k();
                        this.h = true;
                        this.i = i2.c();
                    }
                }
                if (object != null) {
                    ad.d d2 = new ad.d(n3, 256);
                    object.a(this.k, d2);
                    a2 = new a((j)object, this.b);
                    this.c.put(n3, (Object)a2);
                }
            }
            long l4 = this.g && this.h ? 8192L + this.i : 0x100000L;
            if (i2.c() > l4) {
                this.f = true;
                this.k.a();
            }
        }
        i2.d(this.d.d(), 0, 2);
        this.d.d(0);
        int n5 = 6 + this.d.i();
        if (a2 == null) {
            i2.b(n5);
            return 0;
        }
        this.d.a(n5);
        i2.b(this.d.d(), 0, n5);
        this.d.d(6);
        a2.a(this.d);
        y y2 = this.d;
        y2.c(y2.e());
        return 0;
    }

    public void a(long l2, long l3) {
        long l4 = this.b.c();
        boolean bl = true;
        boolean bl2 = l4 == -9223372036854775807L;
        if (!bl2) {
            long l5 = this.b.a();
            if (l5 == -9223372036854775807L || l5 == 0L || l5 == l3) {
                bl = false;
            }
            bl2 = bl;
        }
        if (bl2) {
            this.b.a(l3);
        }
        com.applovin.exoplayer2.e.i.u u2 = this.j;
        int n2 = 0;
        if (u2 != null) {
            u2.a(l3);
        }
        while (n2 < this.c.size()) {
            ((a)this.c.valueAt(n2)).a();
            ++n2;
        }
    }

    public void a(com.applovin.exoplayer2.e.j j2) {
        this.k = j2;
    }

    public boolean a(i i2) throws IOException {
        byte[] arrby = new byte[14];
        i2.d(arrby, 0, 14);
        if (442 != ((255 & arrby[0]) << 24 | (255 & arrby[1]) << 16 | (255 & arrby[2]) << 8 | 255 & arrby[3])) {
            return false;
        }
        if ((196 & arrby[4]) != 68) {
            return false;
        }
        if ((4 & arrby[6]) != 4) {
            return false;
        }
        if ((4 & arrby[8]) != 4) {
            return false;
        }
        if ((1 & arrby[9]) != 1) {
            return false;
        }
        if ((3 & arrby[12]) != 3) {
            return false;
        }
        i2.c(7 & arrby[13]);
        i2.d(arrby, 0, 3);
        int n2 = (255 & arrby[0]) << 16 | (255 & arrby[1]) << 8 | 255 & arrby[2];
        boolean bl = false;
        if (1 == n2) {
            bl = true;
        }
        return bl;
    }

    public void c() {
    }

    private static final class a {
        private final j a;
        private final ag b;
        private final x c;
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(j j2, ag ag2) {
            this.a = j2;
            this.b = ag2;
            this.c = new x(new byte[64]);
        }

        private void b() {
            this.c.b(8);
            this.d = this.c.e();
            this.e = this.c.e();
            this.c.b(6);
            this.g = this.c.c(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.c.b(4);
                long l2 = (long)this.c.c(3) << 30;
                this.c.b(1);
                long l3 = l2 | (long)(this.c.c(15) << 15);
                this.c.b(1);
                long l4 = l3 | (long)this.c.c(15);
                this.c.b(1);
                if (!this.f && this.e) {
                    this.c.b(4);
                    long l5 = (long)this.c.c(3) << 30;
                    this.c.b(1);
                    long l6 = l5 | (long)(this.c.c(15) << 15);
                    this.c.b(1);
                    long l7 = l6 | (long)this.c.c(15);
                    this.c.b(1);
                    this.b.b(l7);
                    this.f = true;
                }
                this.h = this.b.b(l4);
            }
        }

        public void a() {
            this.f = false;
            this.a.a();
        }

        public void a(y y2) throws ai {
            y2.a(this.c.a, 0, 3);
            this.c.a(0);
            this.b();
            y2.a(this.c.a, 0, this.g);
            this.c.a(0);
            this.c();
            this.a.a(this.h, 4);
            this.a.a(y2);
            this.a.b();
        }
    }

}

