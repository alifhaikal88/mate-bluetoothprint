/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.b.r$a
 *  com.applovin.exoplayer2.e.f.d$
 *  com.applovin.exoplayer2.e.f.d$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.f.d$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.e.g
 *  com.applovin.exoplayer2.e.h
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.j
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.e.r
 *  com.applovin.exoplayer2.e.s
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.g.a
 *  com.applovin.exoplayer2.g.a$a
 *  com.applovin.exoplayer2.g.e.g
 *  com.applovin.exoplayer2.g.e.g$a
 *  com.applovin.exoplayer2.g.e.j
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.y
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.e.f.a;
import com.applovin.exoplayer2.e.f.b;
import com.applovin.exoplayer2.e.f.c;
import com.applovin.exoplayer2.e.f.d$;
import com.applovin.exoplayer2.e.f.e;
import com.applovin.exoplayer2.e.f.f;
import com.applovin.exoplayer2.e.f.g;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.r;
import com.applovin.exoplayer2.e.s;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.e.g;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.EOFException;
import java.io.IOException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class d
implements com.applovin.exoplayer2.e.h {
    public static final l a = $ExternalSyntheticLambda0.INSTANCE;
    private static final g.a b = $ExternalSyntheticLambda1.INSTANCE;
    private final int c;
    private final long d;
    private final y e;
    private final r.a f;
    private final r g;
    private final s h;
    private final x i;
    private j j;
    private x k;
    private x l;
    private int m;
    private com.applovin.exoplayer2.g.a n;
    private long o;
    private long p;
    private long q;
    private int r;
    private e s;
    private boolean t;
    private boolean u;
    private long v;

    public static /* synthetic */ com.applovin.exoplayer2.e.h[] $r8$lambda$IcarndPxZ09RJP2IWwFxAyPP4_E() {
        return arrh = new com.applovin.exoplayer2.e.h[]{new d()};
    }

    public static /* synthetic */ boolean $r8$lambda$m0UxwZjCgx1Uc--Acj9qDmrDy_0(int n2, int n3, int n4, int n5, int n6) {
        return d.a(n2, n3, n4, n5, n6);
    }

    public d() {
        this(0);
    }

    public d(int n2) {
        this(n2, -9223372036854775807L);
    }

    public d(int n2, long l2) {
        if ((n2 & 2) != 0) {
            n2 |= 1;
        }
        this.c = n2;
        this.d = l2;
        this.e = new y(10);
        this.f = new r.a();
        this.g = new r();
        this.o = -9223372036854775807L;
        this.h = new s();
        com.applovin.exoplayer2.e.g g2 = new com.applovin.exoplayer2.e.g();
        this.i = g2;
        this.l = g2;
    }

    private static int a(y y2, int n2) {
        if (y2.b() >= n2 + 4) {
            y2.d(n2);
            int n3 = y2.q();
            if (n3 == 1483304551 || n3 == 1231971951) {
                return n3;
            }
        }
        if (y2.b() >= 40) {
            y2.d(36);
            if (y2.q() == 1447187017) {
                return 1447187017;
            }
        }
        return 0;
    }

    private long a(long l2) {
        return this.o + l2 * 1000000L / (long)this.f.d;
    }

    private static long a(com.applovin.exoplayer2.g.a a2) {
        if (a2 != null) {
            int n2 = a2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                a.a a3 = a2.a(i2);
                if (!(a3 instanceof com.applovin.exoplayer2.g.e.l)) continue;
                com.applovin.exoplayer2.g.e.l l2 = (com.applovin.exoplayer2.g.e.l)a3;
                if (!l2.f.equals((Object)"TLEN")) continue;
                return h.b((long)Long.parseLong((String)l2.b));
            }
        }
        return -9223372036854775807L;
    }

    private static c a(com.applovin.exoplayer2.g.a a2, long l2) {
        if (a2 != null) {
            int n2 = a2.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                a.a a3 = a2.a(i2);
                if (!(a3 instanceof com.applovin.exoplayer2.g.e.j)) continue;
                return c.a(l2, (com.applovin.exoplayer2.g.e.j)a3, d.a(a2));
            }
        }
        return null;
    }

    private static /* synthetic */ boolean a(int n2, int n3, int n4, int n5, int n6) {
        return n3 == 67 && n4 == 79 && n5 == 77 && (n6 == 77 || n2 == 2) || n3 == 77 && n4 == 76 && n5 == 76 && (n6 == 84 || n2 == 2);
    }

    private static boolean a(int n2, long l2) {
        return (long)(n2 & -128000) == (l2 & -128000L);
    }

    private boolean a(i i2, boolean bl) throws IOException {
        int n2;
        int n3;
        int n4 = bl ? 32768 : 131072;
        i2.a();
        if (i2.c() == 0L) {
            com.applovin.exoplayer2.g.a a2;
            boolean bl2 = (8 & this.c) == 0;
            g.a a3 = bl2 ? null : b;
            this.n = a2 = this.h.a(i2, a3);
            if (a2 != null) {
                this.g.a(a2);
            }
            n3 = (int)i2.b();
            if (!bl) {
                i2.b(n3);
            }
            n2 = 0;
        } else {
            n2 = 0;
            n3 = 0;
        }
        int n5 = 0;
        int n6 = 0;
        do {
            int n7;
            block20 : {
                block18 : {
                    block19 : {
                        block17 : {
                            if (!this.d(i2)) break block17;
                            if (n5 <= 0) {
                                throw new EOFException();
                            }
                            break block18;
                        }
                        this.e.d(0);
                        int n8 = this.e.q();
                        if (n2 != 0 && !d.a(n8, (long)n2) || (n7 = com.applovin.exoplayer2.b.r.a((int)n8)) == -1) {
                            int n9 = n6 + 1;
                            if (n6 == n4) {
                                if (bl) {
                                    return false;
                                }
                                throw ai.b((String)"Searched too many bytes.", null);
                            }
                            if (bl) {
                                i2.a();
                                i2.c(n3 + n9);
                            } else {
                                i2.b(1);
                            }
                            n6 = n9;
                            n2 = 0;
                            n5 = 0;
                            continue;
                        }
                        if (++n5 != 1) break block19;
                        this.f.a(n8);
                        n2 = n8;
                        break block20;
                    }
                    if (n5 != 4) break block20;
                }
                if (bl) {
                    i2.b(n3 + n6);
                } else {
                    i2.a();
                }
                this.m = n2;
                return true;
            }
            i2.c(n7 - 4);
        } while (true);
    }

    private int b(i i2) throws IOException {
        long l2;
        long l3;
        if (this.m == 0) {
            try {
                this.a(i2, false);
            }
            catch (EOFException eOFException) {
                return -1;
            }
        }
        if (this.s == null) {
            e e2;
            this.s = e2 = this.e(i2);
            this.j.a((v)e2);
            x x2 = this.l;
            v.a a2 = new v.a().f(this.f.b).f(4096).k(this.f.e).l(this.f.d).n(this.g.a).o(this.g.b);
            com.applovin.exoplayer2.g.a a3 = (8 & this.c) != 0 ? null : this.n;
            x2.a(a2.a(a3).a());
            this.q = i2.c();
        } else if (this.q != 0L && (l2 = i2.c()) < (l3 = this.q)) {
            i2.b((int)(l3 - l2));
        }
        return this.c(i2);
    }

    private e b(i i2, boolean bl) throws IOException {
        i2.d(this.e.d(), 0, 4);
        this.e.d(0);
        this.f.a(this.e.q());
        a a2 = new a(i2.d(), i2.c(), this.f, bl);
        return a2;
    }

    private void b() {
        com.applovin.exoplayer2.l.a.a((Object)this.k);
        com.applovin.exoplayer2.l.ai.a((Object)this.j);
    }

    private int c(i i2) throws IOException {
        int n2;
        int n3;
        if (this.r == 0) {
            i2.a();
            if (this.d(i2)) {
                return -1;
            }
            this.e.d(0);
            int n4 = this.e.q();
            if (d.a(n4, (long)this.m) && com.applovin.exoplayer2.b.r.a((int)n4) != -1) {
                this.f.a(n4);
                if (this.o == -9223372036854775807L) {
                    this.o = this.s.c(i2.c());
                    if (this.d != -9223372036854775807L) {
                        long l2 = this.s.c(0L);
                        this.o += this.d - l2;
                    }
                }
                this.r = this.f.c;
                e e2 = this.s;
                if (e2 instanceof b) {
                    b b2 = (b)e2;
                    b2.a(this.a(this.p + (long)this.f.g), i2.c() + (long)this.f.c);
                    if (this.u && b2.b(this.v)) {
                        this.u = false;
                        this.l = this.k;
                    }
                }
            } else {
                i2.b(1);
                this.m = 0;
                return 0;
            }
        }
        if ((n2 = this.l.a((com.applovin.exoplayer2.k.g)i2, this.r, true)) == -1) {
            return -1;
        }
        this.r = n3 = this.r - n2;
        if (n3 > 0) {
            return 0;
        }
        this.l.a(this.a(this.p), 1, this.f.c, 0, null);
        this.p += (long)this.f.g;
        this.r = 0;
        return 0;
    }

    private boolean d(i i2) throws IOException {
        long l2;
        boolean bl;
        e e2 = this.s;
        if (e2 != null && (l2 = e2.c()) != -1L && i2.b() > l2 - 4L) {
            return true;
        }
        try {
            bl = i2.b(this.e.d(), 0, 4, true);
        }
        catch (EOFException eOFException) {
            return true;
        }
        return bl ^ true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private e e(i var1_1) throws IOException {
        block9 : {
            block7 : {
                block8 : {
                    var2_2 = this.f(var1_1);
                    var3_3 = d.a(this.n, var1_1.c());
                    if (this.t) {
                        return new e.a();
                    }
                    if ((4 & this.c) == 0) break block7;
                    if (var3_3 == null) break block8;
                    var11_4 = var3_3.b();
                    var13_5 = var3_3.c();
                    ** GOTO lbl14
                }
                if (var2_2 != null) {
                    var11_4 = var2_2.b();
                    var13_5 = var2_2.c();
lbl14: // 2 sources:
                    var7_6 = var13_5;
                    var5_7 = var11_4;
                } else {
                    var5_7 = d.a(this.n);
                    var7_6 = -1L;
                }
                var9_8 = var1_1.c();
                var2_2 = new b(var5_7, var9_8, var7_6);
                break block9;
            }
            if (var3_3 != null) {
                var2_2 = var3_3;
            } else if (var2_2 == null) {
                var2_2 = null;
            }
        }
        var4_9 = true;
        if (var2_2 != null) {
            if (var2_2.a() != false) return var2_2;
            if ((var4_9 & this.c) == 0) return var2_2;
        }
        if ((2 & this.c) != 0) return this.b(var1_1, var4_9);
        var4_9 = false;
        return this.b(var1_1, var4_9);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private e f(i var1_1) throws IOException {
        block6 : {
            block5 : {
                var2_2 = new y(this.f.c);
                var1_1.d(var2_2.d(), 0, this.f.c);
                if ((1 & this.f.a) == 0) break block5;
                if (this.f.e == 1) ** GOTO lbl-1000
                var3_3 = 36;
                break block6;
            }
            if (this.f.e != 1) lbl-1000: // 2 sources:
            {
                var3_3 = 21;
            } else {
                var3_3 = 13;
            }
        }
        var4_4 = d.a(var2_2, var3_3);
        if (var4_4 != 1483304551 && var4_4 != 1231971951) {
            if (var4_4 == 1447187017) {
                var7_5 = f.a(var1_1.d(), var1_1.c(), this.f, var2_2);
                var1_1.b(this.f.c);
                return var7_5;
            }
            var1_1.a();
            return null;
        }
        var5_6 = g.a(var1_1.d(), var1_1.c(), this.f, var2_2);
        if (var5_6 != null && !this.g.a()) {
            var1_1.a();
            var1_1.c(var3_3 + 141);
            var1_1.d(this.e.d(), 0, 3);
            this.e.d(0);
            this.g.a(this.e.m());
        }
        var1_1.b(this.f.c);
        if (var5_6 == null) return var5_6;
        if (var5_6.a() != false) return var5_6;
        if (var4_4 != 1231971951) return var5_6;
        return this.b(var1_1, false);
    }

    public int a(i i2, u u2) throws IOException {
        this.b();
        int n2 = this.b(i2);
        if (n2 == -1 && this.s instanceof b) {
            long l2 = this.a(this.p);
            if (this.s.b() != l2) {
                ((b)this.s).d(l2);
                this.j.a((v)this.s);
            }
        }
        return n2;
    }

    public void a() {
        this.t = true;
    }

    public void a(long l2, long l3) {
        this.m = 0;
        this.o = -9223372036854775807L;
        this.p = 0L;
        this.r = 0;
        this.v = l3;
        e e2 = this.s;
        if (e2 instanceof b && !((b)e2).b(l3)) {
            this.u = true;
            this.l = this.i;
        }
    }

    public void a(j j2) {
        x x2;
        this.j = j2;
        this.k = x2 = j2.a(0, 1);
        this.l = x2;
        this.j.a();
    }

    public boolean a(i i2) throws IOException {
        return this.a(i2, true);
    }

    public void c() {
    }
}

