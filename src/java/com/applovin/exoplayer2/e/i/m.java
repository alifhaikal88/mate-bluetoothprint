/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.l.v$a
 *  com.applovin.exoplayer2.l.v$b
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import android.util.SparseArray;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.r;
import com.applovin.exoplayer2.e.i.z;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class m
implements j {
    private final z a;
    private final boolean b;
    private final boolean c;
    private final r d;
    private final r e;
    private final r f;
    private long g;
    private final boolean[] h;
    private String i;
    private x j;
    private a k;
    private boolean l;
    private long m;
    private boolean n;
    private final y o;

    public m(z z2, boolean bl, boolean bl2) {
        this.a = z2;
        this.b = bl;
        this.c = bl2;
        this.h = new boolean[3];
        this.d = new r(7, 128);
        this.e = new r(8, 128);
        this.f = new r(6, 128);
        this.m = -9223372036854775807L;
        this.o = new y();
    }

    private void a(long l2, int n2, int n3, long l3) {
        if (!this.l || this.k.a()) {
            this.d.b(n3);
            this.e.b(n3);
            if (!this.l) {
                if (this.d.b() && this.e.b()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)Arrays.copyOf((byte[])this.d.a, (int)this.d.b));
                    arrayList.add((Object)Arrays.copyOf((byte[])this.e.a, (int)this.e.b));
                    v.b b2 = com.applovin.exoplayer2.l.v.a((byte[])this.d.a, (int)3, (int)this.d.b);
                    v.a a2 = com.applovin.exoplayer2.l.v.b((byte[])this.e.a, (int)3, (int)this.e.b);
                    String string = e.a(b2.a, b2.b, b2.c);
                    this.j.a(new v.a().a(this.i).f("video/avc").d(string).g(b2.e).h(b2.f).b(b2.g).a((List<byte[]>)arrayList).a());
                    this.l = true;
                    this.k.a(b2);
                    this.k.a(a2);
                    this.d.a();
                    this.e.a();
                }
            } else if (this.d.b()) {
                v.b b3 = com.applovin.exoplayer2.l.v.a((byte[])this.d.a, (int)3, (int)this.d.b);
                this.k.a(b3);
                this.d.a();
            } else if (this.e.b()) {
                v.a a3 = com.applovin.exoplayer2.l.v.b((byte[])this.e.a, (int)3, (int)this.e.b);
                this.k.a(a3);
                this.e.a();
            }
        }
        if (this.f.b(n3)) {
            int n4 = com.applovin.exoplayer2.l.v.a((byte[])this.f.a, (int)this.f.b);
            this.o.a(this.f.a, n4);
            this.o.d(4);
            this.a.a(l3, this.o);
        }
        if (this.k.a(l2, n2, this.l, this.n)) {
            this.n = false;
        }
    }

    private void a(long l2, int n2, long l3) {
        if (!this.l || this.k.a()) {
            this.d.a(n2);
            this.e.a(n2);
        }
        this.f.a(n2);
        this.k.a(l2, n2, l3);
    }

    private void a(byte[] arrby, int n2, int n3) {
        if (!this.l || this.k.a()) {
            this.d.a(arrby, n2, n3);
            this.e.a(arrby, n2, n3);
        }
        this.f.a(arrby, n2, n3);
        this.k.a(arrby, n2, n3);
    }

    private void c() {
        com.applovin.exoplayer2.l.a.a(this.j);
        ai.a(this.k);
    }

    @Override
    public void a() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        com.applovin.exoplayer2.l.v.a((boolean[])this.h);
        this.d.a();
        this.e.a();
        this.f.a();
        a a2 = this.k;
        if (a2 != null) {
            a2.b();
        }
    }

    @Override
    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.m = l2;
        }
        boolean bl = this.n;
        boolean bl2 = (n2 & 2) != 0;
        this.n = bl | bl2;
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        x x2;
        d2.a();
        this.i = d2.c();
        this.j = x2 = j2.a(d2.b(), 2);
        this.k = new a(x2, this.b, this.c);
        this.a.a(j2, d2);
    }

    @Override
    public void a(y y2) {
        this.c();
        int n2 = y2.c();
        int n3 = y2.b();
        byte[] arrby = y2.d();
        this.g += (long)y2.a();
        this.j.a(y2, y2.a());
        do {
            int n4;
            if ((n4 = com.applovin.exoplayer2.l.v.a((byte[])arrby, (int)n2, (int)n3, (boolean[])this.h)) == n3) {
                this.a(arrby, n2, n3);
                return;
            }
            int n5 = com.applovin.exoplayer2.l.v.b((byte[])arrby, (int)n4);
            int n6 = n4 - n2;
            if (n6 > 0) {
                this.a(arrby, n2, n4);
            }
            int n7 = n3 - n4;
            long l2 = this.g - (long)n7;
            int n8 = n6 < 0 ? -n6 : 0;
            this.a(l2, n7, n8, this.m);
            this.a(l2, n5, this.m);
            n2 = n4 + 3;
        } while (true);
    }

    @Override
    public void b() {
    }

    private static final class com.applovin.exoplayer2.e.i.m$a {
        private final x a;
        private final boolean b;
        private final boolean c;
        private final SparseArray<v.b> d;
        private final SparseArray<v.a> e;
        private final com.applovin.exoplayer2.l.z f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private a m;
        private a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        public com.applovin.exoplayer2.e.i.m$a(x x2, boolean bl, boolean bl2) {
            this.a = x2;
            this.b = bl;
            this.c = bl2;
            this.d = new SparseArray();
            this.e = new SparseArray();
            this.m = new a();
            this.n = new a();
            byte[] arrby = new byte[128];
            this.g = arrby;
            this.f = new com.applovin.exoplayer2.l.z(arrby, 0, 0);
            this.b();
        }

        private void a(int n2) {
            long l2 = this.q;
            if (l2 == -9223372036854775807L) {
                return;
            }
            int n3 = this.r;
            int n4 = (int)(this.j - this.p);
            this.a.a(l2, n3, n4, n2, null);
        }

        public void a(long l2, int n2, long l3) {
            this.i = n2;
            this.l = l3;
            this.j = l2;
            if (this.b && n2 == 1 || this.c && (n2 == 5 || n2 == 1 || n2 == 2)) {
                a a2 = this.m;
                this.m = this.n;
                this.n = a2;
                a2.a();
                this.h = 0;
                this.k = true;
            }
        }

        public void a(v.a a2) {
            this.e.append(a2.a, (Object)a2);
        }

        public void a(v.b b2) {
            this.d.append(b2.d, (Object)b2);
        }

        public void a(byte[] arrby, int n2, int n3) {
            int n4;
            int n5;
            int n6;
            int n7;
            v.b b2;
            boolean bl;
            boolean bl2;
            int n8;
            int n9;
            boolean bl3;
            int n10;
            boolean bl4;
            int n11;
            int n12;
            block30 : {
                block31 : {
                    block26 : {
                        block27 : {
                            block28 : {
                                int n13;
                                block29 : {
                                    v.a a2;
                                    block24 : {
                                        int n14;
                                        block25 : {
                                            block22 : {
                                                block23 : {
                                                    block20 : {
                                                        boolean bl5;
                                                        block21 : {
                                                            int n15;
                                                            if (!this.k) {
                                                                return;
                                                            }
                                                            byte[] arrby2 = this.g;
                                                            int n16 = arrby2.length;
                                                            int n17 = this.h;
                                                            int n18 = n3 - n2;
                                                            if (n16 < n17 + n18) {
                                                                this.g = Arrays.copyOf((byte[])arrby2, (int)(2 * (n17 + n18)));
                                                            }
                                                            System.arraycopy((Object)arrby, (int)n2, (Object)this.g, (int)this.h, (int)n18);
                                                            this.h = n15 = n18 + this.h;
                                                            this.f.a(this.g, 0, n15);
                                                            if (!this.f.b(8)) {
                                                                return;
                                                            }
                                                            this.f.a();
                                                            n8 = this.f.c(2);
                                                            this.f.a(5);
                                                            if (!this.f.c()) {
                                                                return;
                                                            }
                                                            this.f.d();
                                                            if (!this.f.c()) {
                                                                return;
                                                            }
                                                            n10 = this.f.d();
                                                            if (!this.c) {
                                                                this.k = false;
                                                                this.n.a(n10);
                                                                return;
                                                            }
                                                            if (!this.f.c()) {
                                                                return;
                                                            }
                                                            n5 = this.f.d();
                                                            if (this.e.indexOfKey(n5) < 0) {
                                                                this.k = false;
                                                                return;
                                                            }
                                                            a2 = (v.a)this.e.get(n5);
                                                            b2 = (v.b)this.d.get(a2.b);
                                                            if (b2.h) {
                                                                if (!this.f.b(2)) {
                                                                    return;
                                                                }
                                                                this.f.a(2);
                                                            }
                                                            if (!this.f.b(b2.j)) {
                                                                return;
                                                            }
                                                            n12 = this.f.c(b2.j);
                                                            if (b2.i) break block20;
                                                            if (!this.f.b(1)) {
                                                                return;
                                                            }
                                                            bl5 = this.f.b();
                                                            if (!bl5) break block21;
                                                            if (!this.f.b(1)) {
                                                                return;
                                                            }
                                                            boolean bl6 = this.f.b();
                                                            bl = bl5;
                                                            bl3 = bl6;
                                                            bl4 = true;
                                                            break block22;
                                                        }
                                                        bl = bl5;
                                                        break block23;
                                                    }
                                                    bl = false;
                                                }
                                                bl4 = false;
                                                bl3 = false;
                                            }
                                            bl2 = this.i == 5;
                                            if (bl2) {
                                                if (!this.f.c()) {
                                                    return;
                                                }
                                                n7 = this.f.d();
                                            } else {
                                                n7 = 0;
                                            }
                                            if (b2.k != 0) break block24;
                                            if (!this.f.b(b2.l)) {
                                                return;
                                            }
                                            n14 = this.f.c(b2.l);
                                            if (!a2.c || bl) break block25;
                                            if (!this.f.c()) {
                                                return;
                                            }
                                            n9 = this.f.e();
                                            n6 = n14;
                                            break block26;
                                        }
                                        n6 = n14;
                                        break block27;
                                    }
                                    if (b2.k != 1 || b2.m) break block28;
                                    if (!this.f.c()) {
                                        return;
                                    }
                                    n13 = this.f.e();
                                    if (!a2.c || bl) break block29;
                                    if (!this.f.c()) {
                                        return;
                                    }
                                    n4 = this.f.e();
                                    n11 = n13;
                                    n6 = 0;
                                    n9 = 0;
                                    break block30;
                                }
                                n11 = n13;
                                n6 = 0;
                                n9 = 0;
                                break block31;
                            }
                            n6 = 0;
                        }
                        n9 = 0;
                    }
                    n11 = 0;
                }
                n4 = 0;
            }
            this.n.a(b2, n8, n10, n12, n5, bl, bl4, bl3, bl2, n7, n6, n9, n11, n4);
            this.k = false;
        }

        public boolean a() {
            return this.c;
        }

        public boolean a(long l2, int n2, boolean bl, boolean bl2) {
            boolean bl3;
            boolean bl4;
            boolean bl5;
            block7 : {
                block6 : {
                    if (this.i == 9 || this.c && this.n.a(this.m)) {
                        if (bl && this.o) {
                            this.a(n2 + (int)(l2 - this.j));
                        }
                        this.p = this.j;
                        this.q = this.l;
                        this.r = false;
                        this.o = true;
                    }
                    if (this.b) {
                        bl2 = this.n.b();
                    }
                    bl4 = this.r;
                    int n3 = this.i;
                    if (n3 == 5) break block6;
                    bl5 = false;
                    if (!bl2) break block7;
                    bl5 = false;
                    if (n3 != 1) break block7;
                }
                bl5 = true;
            }
            this.r = bl3 = bl4 | bl5;
            return bl3;
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        private static final class a {
            private boolean a;
            private boolean b;
            private v.b c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            private boolean a(a a2) {
                boolean bl;
                block6 : {
                    block5 : {
                        int n2;
                        int n3;
                        boolean bl2;
                        if (!this.a) {
                            return false;
                        }
                        if (!a2.a) {
                            return true;
                        }
                        v.b b2 = com.applovin.exoplayer2.l.a.a(this.c);
                        v.b b3 = com.applovin.exoplayer2.l.a.a(a2.c);
                        if (this.f != a2.f || this.g != a2.g || this.h != a2.h || this.i && a2.i && this.j != a2.j || (n2 = this.d) != (n3 = a2.d) && (n2 == 0 || n3 == 0) || b2.k == 0 && b3.k == 0 && (this.m != a2.m || this.n != a2.n) || b2.k == 1 && b3.k == 1 && (this.o != a2.o || this.p != a2.p) || (bl2 = this.k) != a2.k) break block5;
                        bl = false;
                        if (!bl2) break block6;
                        int n4 = this.l;
                        int n5 = a2.l;
                        bl = false;
                        if (n4 == n5) break block6;
                    }
                    bl = true;
                }
                return bl;
            }

            public void a() {
                this.b = false;
                this.a = false;
            }

            public void a(int n2) {
                this.e = n2;
                this.b = true;
            }

            public void a(v.b b2, int n2, int n3, int n4, int n5, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n6, int n7, int n8, int n9, int n10) {
                this.c = b2;
                this.d = n2;
                this.e = n3;
                this.f = n4;
                this.g = n5;
                this.h = bl;
                this.i = bl2;
                this.j = bl3;
                this.k = bl4;
                this.l = n6;
                this.m = n7;
                this.n = n8;
                this.o = n9;
                this.p = n10;
                this.a = true;
                this.b = true;
            }

            public boolean b() {
                int n2;
                return this.b && ((n2 = this.e) == 7 || n2 == 2);
            }
        }

    }

}

