/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.i.j
 *  com.applovin.exoplayer2.e.i.r
 *  com.applovin.exoplayer2.e.i.z
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.r;
import com.applovin.exoplayer2.e.i.z;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Collections;
import java.util.List;

public final class n
implements j {
    private final z a;
    private String b;
    private x c;
    private a d;
    private boolean e;
    private final boolean[] f;
    private final r g;
    private final r h;
    private final r i;
    private final r j;
    private final r k;
    private long l;
    private long m;
    private final y n;

    public n(z z2) {
        this.a = z2;
        this.f = new boolean[3];
        this.g = new r(32, 128);
        this.h = new r(33, 128);
        this.i = new r(34, 128);
        this.j = new r(39, 128);
        this.k = new r(40, 128);
        this.m = -9223372036854775807L;
        this.n = new y();
    }

    private static v a(String string, r r2, r r3, r r4) {
        byte[] arrby = new byte[r2.b + r3.b + r4.b];
        System.arraycopy((Object)r2.a, (int)0, (Object)arrby, (int)0, (int)r2.b);
        System.arraycopy((Object)r3.a, (int)0, (Object)arrby, (int)r2.b, (int)r3.b);
        System.arraycopy((Object)r4.a, (int)0, (Object)arrby, (int)(r2.b + r3.b), (int)r4.b);
        com.applovin.exoplayer2.l.z z2 = new com.applovin.exoplayer2.l.z(r3.a, 0, r3.b);
        z2.a(44);
        int n2 = z2.c(3);
        z2.a();
        z2.a(88);
        z2.a(8);
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (z2.b()) {
                n3 += 89;
            }
            if (!z2.b()) continue;
            n3 += 8;
        }
        z2.a(n3);
        if (n2 > 0) {
            z2.a(2 * (8 - n2));
        }
        z2.d();
        int n4 = z2.d();
        if (n4 == 3) {
            z2.a();
        }
        int n5 = z2.d();
        int n6 = z2.d();
        if (z2.b()) {
            int n7 = z2.d();
            int n8 = z2.d();
            int n9 = z2.d();
            int n10 = z2.d();
            int n11 = n4 != 1 && n4 != 2 ? 1 : 2;
            int n12 = n4 == 1 ? 2 : 1;
            n5 -= n11 * (n7 + n8);
            n6 -= n12 * (n9 + n10);
        }
        z2.d();
        z2.d();
        int n13 = z2.d();
        for (int i3 = z2.b() != false ? 0 : n2; i3 <= n2; ++i3) {
            z2.d();
            z2.d();
            z2.d();
        }
        z2.d();
        z2.d();
        z2.d();
        z2.d();
        z2.d();
        z2.d();
        if (z2.b() && z2.b()) {
            n.a(z2);
        }
        z2.a(2);
        if (z2.b()) {
            z2.a(8);
            z2.d();
            z2.d();
            z2.a();
        }
        n.b(z2);
        if (z2.b()) {
            for (int i4 = 0; i4 < z2.d(); ++i4) {
                z2.a(1 + (n13 + 4));
            }
        }
        z2.a(2);
        float f2 = 1.0f;
        if (z2.b()) {
            if (z2.b()) {
                int n14 = z2.c(8);
                if (n14 == 255) {
                    int n15 = z2.c(16);
                    int n16 = z2.c(16);
                    if (n15 != 0 && n16 != 0) {
                        f2 = (float)n15 / (float)n16;
                    }
                } else if (n14 < com.applovin.exoplayer2.l.v.b.length) {
                    f2 = com.applovin.exoplayer2.l.v.b[n14];
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unexpected aspect_ratio_idc value: ");
                    stringBuilder.append(n14);
                    q.c((String)"H265Reader", (String)stringBuilder.toString());
                }
            }
            if (z2.b()) {
                z2.a();
            }
            if (z2.b()) {
                z2.a(4);
                if (z2.b()) {
                    z2.a(24);
                }
            }
            if (z2.b()) {
                z2.d();
                z2.d();
            }
            z2.a();
            if (z2.b()) {
                n6 *= 2;
            }
        }
        z2.a(r3.a, 0, r3.b);
        z2.a(24);
        String string2 = e.a(z2);
        return new v.a().a(string).f("video/hevc").d(string2).g(n5).h(n6).b(f2).a(Collections.singletonList((Object)arrby)).a();
    }

    private void a(long l2, int n2, int n3, long l3) {
        this.d.a(l2, n2, n3, l3, this.e);
        if (!this.e) {
            this.g.a(n3);
            this.h.a(n3);
            this.i.a(n3);
        }
        this.j.a(n3);
        this.k.a(n3);
    }

    private static void a(com.applovin.exoplayer2.l.z z2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            int n2;
            for (int i3 = 0; i3 < 6; i3 += n2) {
                boolean bl = z2.b();
                n2 = 1;
                if (!bl) {
                    z2.d();
                } else {
                    int n3 = Math.min((int)64, (int)(n2 << 4 + (i2 << 1)));
                    if (i2 > n2) {
                        z2.e();
                    }
                    for (int i4 = 0; i4 < n3; ++i4) {
                        z2.e();
                    }
                }
                if (i2 != 3) continue;
                n2 = 3;
            }
        }
    }

    private void a(byte[] arrby, int n2, int n3) {
        this.d.a(arrby, n2, n3);
        if (!this.e) {
            this.g.a(arrby, n2, n3);
            this.h.a(arrby, n2, n3);
            this.i.a(arrby, n2, n3);
        }
        this.j.a(arrby, n2, n3);
        this.k.a(arrby, n2, n3);
    }

    private void b(long l2, int n2, int n3, long l3) {
        this.d.a(l2, n2, this.e);
        if (!this.e) {
            this.g.b(n3);
            this.h.b(n3);
            this.i.b(n3);
            if (this.g.b() && this.h.b() && this.i.b()) {
                this.c.a(n.a(this.b, this.g, this.h, this.i));
                this.e = true;
            }
        }
        if (this.j.b(n3)) {
            int n4 = com.applovin.exoplayer2.l.v.a((byte[])this.j.a, (int)this.j.b);
            this.n.a(this.j.a, n4);
            this.n.e(5);
            this.a.a(l3, this.n);
        }
        if (this.k.b(n3)) {
            int n5 = com.applovin.exoplayer2.l.v.a((byte[])this.k.a, (int)this.k.b);
            this.n.a(this.k.a, n5);
            this.n.e(5);
            this.a.a(l3, this.n);
        }
    }

    private static void b(com.applovin.exoplayer2.l.z z2) {
        int n2 = z2.d();
        boolean bl = false;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 != 0) {
                bl = z2.b();
            }
            if (bl) {
                z2.a();
                z2.d();
                for (int i3 = 0; i3 <= n3; ++i3) {
                    if (!z2.b()) continue;
                    z2.a();
                }
                continue;
            }
            int n4 = z2.d();
            int n5 = z2.d();
            int n6 = n4 + n5;
            for (int i4 = 0; i4 < n4; ++i4) {
                z2.d();
                z2.a();
            }
            for (int i5 = 0; i5 < n5; ++i5) {
                z2.d();
                z2.a();
            }
            n3 = n6;
        }
    }

    private void c() {
        com.applovin.exoplayer2.l.a.a(this.c);
        ai.a((Object)this.d);
    }

    public void a() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        com.applovin.exoplayer2.l.v.a((boolean[])this.f);
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
        this.k.a();
        a a2 = this.d;
        if (a2 != null) {
            a2.a();
        }
    }

    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.m = l2;
        }
    }

    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        x x2;
        d2.a();
        this.b = d2.c();
        this.c = x2 = j2.a(d2.b(), 2);
        this.d = new a(x2);
        this.a.a(j2, d2);
    }

    public void a(y y2) {
        this.c();
        while (y2.a() > 0) {
            int n2 = y2.c();
            int n3 = y2.b();
            byte[] arrby = y2.d();
            this.l += (long)y2.a();
            this.c.a(y2, y2.a());
            while (n2 < n3) {
                int n4 = com.applovin.exoplayer2.l.v.a((byte[])arrby, (int)n2, (int)n3, (boolean[])this.f);
                if (n4 == n3) {
                    this.a(arrby, n2, n3);
                    return;
                }
                int n5 = com.applovin.exoplayer2.l.v.c((byte[])arrby, (int)n4);
                int n6 = n4 - n2;
                if (n6 > 0) {
                    this.a(arrby, n2, n4);
                }
                int n7 = n3 - n4;
                long l2 = this.l - (long)n7;
                int n8 = n6 < 0 ? -n6 : 0;
                this.b(l2, n7, n8, this.m);
                this.a(l2, n7, n5, this.m);
                n2 = n4 + 3;
            }
        }
    }

    public void b() {
    }

    private static final class a {
        private final x a;
        private long b;
        private boolean c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(x x2) {
            this.a = x2;
        }

        private void a(int n2) {
            long l2 = this.l;
            if (l2 == -9223372036854775807L) {
                return;
            }
            int n3 = this.m;
            int n4 = (int)(this.b - this.k);
            this.a.a(l2, n3, n4, n2, null);
        }

        private static boolean b(int n2) {
            return 32 <= n2 && n2 <= 35 || n2 == 39;
        }

        private static boolean c(int n2) {
            return n2 < 32 || n2 == 40;
            {
            }
        }

        public void a() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void a(long l2, int n2, int n3, long l3, boolean bl) {
            boolean bl2;
            block8 : {
                block7 : {
                    this.g = false;
                    this.h = false;
                    this.e = l3;
                    this.d = 0;
                    this.b = l2;
                    if (!a.c(n3)) {
                        if (this.i && !this.j) {
                            if (bl) {
                                this.a(n2);
                            }
                            this.i = false;
                        }
                        if (a.b(n3)) {
                            this.h = true ^ this.j;
                            this.j = true;
                        }
                    }
                    boolean bl3 = n3 >= 16 && n3 <= 21;
                    this.c = bl3;
                    if (bl3) break block7;
                    bl2 = false;
                    if (n3 > 9) break block8;
                }
                bl2 = true;
            }
            this.f = bl2;
        }

        public void a(long l2, int n2, boolean bl) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
                return;
            }
            if (this.h || this.g) {
                if (bl && this.i) {
                    this.a(n2 + (int)(l2 - this.b));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
            }
        }

        public void a(byte[] arrby, int n2, int n3) {
            if (this.f) {
                int n4 = n2 + 2;
                int n5 = this.d;
                int n6 = n4 - n5;
                if (n6 < n3) {
                    boolean bl = (128 & arrby[n6]) != 0;
                    this.g = bl;
                    this.f = false;
                    return;
                }
                this.d = n5 + (n3 - n2);
            }
        }
    }

}

