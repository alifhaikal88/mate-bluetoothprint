/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.d.h
 *  com.applovin.exoplayer2.d.h$a
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.u
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.h;

import android.os.Looper;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.e.x$-CC;
import com.applovin.exoplayer2.h.ab;
import com.applovin.exoplayer2.h.w$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.h;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.IOException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class w
implements x {
    private boolean A;
    private v B;
    private v C;
    private int D;
    private boolean E;
    private boolean F;
    private long G;
    private boolean H;
    private final com.applovin.exoplayer2.h.v a;
    private final a b;
    private final ab<b> c;
    private final com.applovin.exoplayer2.d.h d;
    private final g.a e;
    private final Looper f;
    private c g;
    private v h;
    private f i;
    private int j;
    private int[] k;
    private long[] l;
    private int[] m;
    private int[] n;
    private long[] o;
    private x.a[] p;
    private int q;
    private int r;
    private int s;
    private int t;
    private long u;
    private long v;
    private long w;
    private boolean x;
    private boolean y;
    private boolean z;

    public static /* synthetic */ void $r8$lambda$OOsuOr7O-BuLRvcnBo2Qfo7yXvQ(b b2) {
        b2.b.release();
    }

    protected w(com.applovin.exoplayer2.k.b b2, Looper looper, com.applovin.exoplayer2.d.h h2, g.a a2) {
        this.f = looper;
        this.d = h2;
        this.e = a2;
        this.a = new com.applovin.exoplayer2.h.v(b2);
        this.b = new a();
        this.j = 1000;
        this.k = new int[1000];
        this.l = new long[1000];
        this.o = new long[1000];
        this.n = new int[1000];
        this.m = new int[1000];
        this.p = new x.a[1000];
        this.c = new ab(w$$ExternalSyntheticLambda0.INSTANCE);
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = true;
        this.y = true;
    }

    private int a(int n2, int n3, long l2, boolean bl) {
        long[] arrl;
        int n4 = -1;
        for (int i2 = 0; i2 < n3 && (arrl = this.o)[n2] <= l2; ++i2) {
            if (!bl || (1 & this.n[n2]) != 0) {
                if (arrl[n2] == l2) {
                    return i2;
                }
                n4 = i2;
            }
            if (++n2 != this.j) continue;
            n2 = 0;
        }
        return n4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(com.applovin.exoplayer2.w w2, com.applovin.exoplayer2.c.g g2, boolean bl, boolean bl2, a a2) {
        w w3 = this;
        synchronized (w3) {
            g2.c = false;
            if (!this.o()) {
                if (!bl2 && !this.x) {
                    v v2 = this.C;
                    if (v2 != null && (bl || v2 != this.h)) {
                        this.a(com.applovin.exoplayer2.l.a.b(v2), w2);
                        return -5;
                    }
                    return -3;
                }
                g2.a_(4);
                return -4;
            }
            v v3 = this.c.a((int)this.f()).a;
            if (!bl && v3 == this.h) {
                int n2 = this.f(this.t);
                if (!this.c(n2)) {
                    g2.c = true;
                    return -3;
                }
                g2.a_(this.n[n2]);
                g2.d = this.o[n2];
                if (g2.d < this.u) {
                    g2.b(Integer.MIN_VALUE);
                }
                a2.a = this.m[n2];
                a2.b = this.l[n2];
                a2.c = this.p[n2];
                return -4;
            }
            this.a(v3, w2);
            return -5;
        }
    }

    public static w a(com.applovin.exoplayer2.k.b b2, Looper looper, com.applovin.exoplayer2.d.h h2, g.a a2) {
        return new w(b2, com.applovin.exoplayer2.l.a.b(looper), com.applovin.exoplayer2.l.a.b(h2), com.applovin.exoplayer2.l.a.b(a2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(long l2, int n2, long l3, int n3, x.a a2) {
        w w2 = this;
        synchronized (w2) {
            int n4;
            int n5 = this.q;
            if (n5 > 0) {
                int n6 = this.f(n5 - 1);
                boolean bl = this.l[n6] + (long)this.m[n6] <= l3;
                com.applovin.exoplayer2.l.a.a(bl);
            }
            boolean bl = (536870912 & n2) != 0;
            this.x = bl;
            this.w = Math.max((long)this.w, (long)l2);
            int n7 = this.f(this.q);
            this.o[n7] = l2;
            this.l[n7] = l3;
            this.m[n7] = n3;
            this.n[n7] = n2;
            this.p[n7] = a2;
            this.k[n7] = this.D;
            if (this.c.c() || !this.c.a().a.equals(this.C)) {
                com.applovin.exoplayer2.d.h h2 = this.d;
                h.a a3 = h2 != null ? h2.a(com.applovin.exoplayer2.l.a.b(this.f), this.e, this.C) : h.a.b;
                this.c.a(this.c(), new b(com.applovin.exoplayer2.l.a.b(this.C), a3));
            }
            this.q = n4 = 1 + this.q;
            int n8 = this.j;
            if (n4 == n8) {
                int n9 = n8 + 1000;
                int[] arrn = new int[n9];
                long[] arrl = new long[n9];
                long[] arrl2 = new long[n9];
                int[] arrn2 = new int[n9];
                int[] arrn3 = new int[n9];
                x.a[] arra = new x.a[n9];
                int n10 = this.s;
                int n11 = n8 - n10;
                System.arraycopy((Object)this.l, (int)n10, (Object)arrl, (int)0, (int)n11);
                System.arraycopy((Object)this.o, (int)this.s, (Object)arrl2, (int)0, (int)n11);
                System.arraycopy((Object)this.n, (int)this.s, (Object)arrn2, (int)0, (int)n11);
                System.arraycopy((Object)this.m, (int)this.s, (Object)arrn3, (int)0, (int)n11);
                System.arraycopy((Object)this.p, (int)this.s, (Object)arra, (int)0, (int)n11);
                System.arraycopy((Object)this.k, (int)this.s, (Object)arrn, (int)0, (int)n11);
                int n12 = this.s;
                System.arraycopy((Object)this.l, (int)0, (Object)arrl, (int)n11, (int)n12);
                System.arraycopy((Object)this.o, (int)0, (Object)arrl2, (int)n11, (int)n12);
                System.arraycopy((Object)this.n, (int)0, (Object)arrn2, (int)n11, (int)n12);
                System.arraycopy((Object)this.m, (int)0, (Object)arrn3, (int)n11, (int)n12);
                System.arraycopy((Object)this.p, (int)0, (Object)arra, (int)n11, (int)n12);
                System.arraycopy((Object)this.k, (int)0, (Object)arrn, (int)n11, (int)n12);
                this.l = arrl;
                this.o = arrl2;
                this.n = arrn2;
                this.m = arrn3;
                this.p = arra;
                this.k = arrn;
                this.s = 0;
                this.j = n9;
            }
            return;
        }
    }

    private void a(v v2, com.applovin.exoplayer2.w w2) {
        f f2;
        v v3 = this.h;
        boolean bl = v3 == null;
        e e2 = bl ? null : v3.o;
        this.h = v2;
        e e3 = v2.o;
        com.applovin.exoplayer2.d.h h2 = this.d;
        v v4 = h2 != null ? v2.a(h2.a(v2)) : v2;
        w2.b = v4;
        w2.a = this.i;
        if (this.d == null) {
            return;
        }
        if (!bl && ai.a(e2, (Object)e3)) {
            return;
        }
        f f3 = this.i;
        this.i = f2 = this.d.b(com.applovin.exoplayer2.l.a.b(this.f), this.e, v2);
        w2.a = f2;
        if (f3 != null) {
            f3.b(this.e);
        }
    }

    private long b(int n2) {
        int n3;
        int n4 = this.c() - n2;
        boolean bl = n4 >= 0 && n4 <= this.q - this.t;
        com.applovin.exoplayer2.l.a.a(bl);
        this.q = n3 = this.q - n4;
        this.w = Math.max((long)this.v, (long)this.e(n3));
        boolean bl2 = false;
        if (n4 == 0) {
            boolean bl3 = this.x;
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        this.x = bl2;
        this.c.c(n2);
        int n5 = this.q;
        if (n5 != 0) {
            int n6 = this.f(n5 - 1);
            return this.l[n6] + (long)this.m[n6];
        }
        return 0L;
    }

    private long b(long l2, boolean bl, boolean bl2) {
        w w2 = this;
        synchronized (w2) {
            block7 : {
                int n2;
                block9 : {
                    int n3;
                    int n4;
                    block8 : {
                        n4 = this.q;
                        if (n4 == 0) break block7;
                        long[] arrl = this.o;
                        n3 = this.s;
                        if (l2 < arrl[n3]) break block7;
                        if (!bl2) break block8;
                        int n5 = this.t;
                        if (n5 == n4) break block8;
                        n4 = n5 + 1;
                    }
                    n2 = this.a(n3, n4, l2, bl);
                    if (n2 != -1) break block9;
                    return -1L;
                }
                long l3 = this.d(n2);
                return l3;
            }
            return -1L;
        }
    }

    private boolean b(long l2) {
        w w2 = this;
        synchronized (w2) {
            boolean bl;
            block8 : {
                block6 : {
                    block7 : {
                        int n2 = this.q;
                        bl = true;
                        if (n2 != 0) break block6;
                        long l3 = this.v;
                        if (l2 > l3) break block7;
                        bl = false;
                    }
                    return bl;
                }
                long l4 = this.i();
                if (l4 < l2) break block8;
                return false;
            }
            this.b(this.c(l2) + this.r);
            return bl;
        }
    }

    private int c(long l2) {
        int n2;
        int n3 = this.f(n2 - 1);
        for (n2 = this.q; n2 > this.t && this.o[n3] >= l2; --n2) {
            if (--n3 != -1) continue;
            n3 = -1 + this.j;
        }
        return n2;
    }

    private boolean c(int n2) {
        f f2 = this.i;
        return f2 == null || f2.c() == 4 || (1073741824 & this.n[n2]) == 0 && this.i.d();
        {
        }
    }

    private boolean c(v v2) {
        w w2 = this;
        synchronized (w2) {
            block4 : {
                this.z = false;
                boolean bl = ai.a(v2, (Object)this.C);
                if (!bl) break block4;
                return false;
            }
            this.C = !this.c.c() && this.c.a().a.equals(v2) ? this.c.a().a : v2;
            this.E = u.a((String)this.C.l, (String)this.C.i);
            this.F = false;
            return true;
        }
    }

    private long d(int n2) {
        int n3;
        int n4;
        int n5;
        this.v = Math.max((long)this.v, (long)this.e(n2));
        this.q -= n2;
        this.r = n4 = n2 + this.r;
        this.s = n5 = n2 + this.s;
        int n6 = this.j;
        if (n5 >= n6) {
            this.s = n5 - n6;
        }
        this.t = n3 = this.t - n2;
        if (n3 < 0) {
            this.t = 0;
        }
        this.c.b(n4);
        if (this.q == 0) {
            int n7 = this.s;
            if (n7 == 0) {
                n7 = this.j;
            }
            int n8 = n7 - 1;
            return this.l[n8] + (long)this.m[n8];
        }
        return this.l[this.s];
    }

    private long e(int n2) {
        long l2 = Long.MIN_VALUE;
        if (n2 == 0) {
            return l2;
        }
        int n3 = this.f(n2 - 1);
        for (int i2 = 0; i2 < n2; ++i2) {
            l2 = Math.max((long)l2, (long)this.o[n3]);
            if ((1 & this.n[n3]) != 0) {
                return l2;
            }
            if (--n3 != -1) continue;
            n3 = -1 + this.j;
        }
        return l2;
    }

    private int f(int n2) {
        int n3 = n2 + this.s;
        int n4 = this.j;
        if (n3 < n4) {
            return n3;
        }
        return n3 - n4;
    }

    private void l() {
        w w2 = this;
        synchronized (w2) {
            this.t = 0;
            this.a.b();
            return;
        }
    }

    private long m() {
        w w2 = this;
        synchronized (w2) {
            int n2;
            block4 : {
                n2 = this.q;
                if (n2 != 0) break block4;
                return -1L;
            }
            long l2 = this.d(n2);
            return l2;
        }
    }

    private void n() {
        f f2 = this.i;
        if (f2 != null) {
            f2.b(this.e);
            this.i = null;
            this.h = null;
        }
    }

    private boolean o() {
        return this.t != this.q;
    }

    @Override
    public /* synthetic */ int a(g g2, int n2, boolean bl) {
        return x$-CC.$default$a(this, g2, n2, bl);
    }

    @Override
    public final int a(g g2, int n2, boolean bl, int n3) throws IOException {
        return this.a.a(g2, n2, bl);
    }

    public int a(com.applovin.exoplayer2.w w2, com.applovin.exoplayer2.c.g g2, int n2, boolean bl) {
        boolean bl2 = (n2 & 2) != 0;
        int n3 = this.a(w2, g2, bl2, bl, this.b);
        if (n3 == -4 && !g2.c()) {
            int n4 = n2 & 1;
            boolean bl3 = false;
            if (n4 != 0) {
                bl3 = true;
            }
            if ((n2 & 4) == 0) {
                if (bl3) {
                    this.a.b(g2, this.b);
                } else {
                    this.a.a(g2, this.b);
                }
            }
            if (!bl3) {
                this.t = 1 + this.t;
            }
        }
        return n3;
    }

    public void a() {
        this.a(true);
        this.n();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(int n2) {
        w w2 = this;
        synchronized (w2) {
            boolean bl;
            block5 : {
                block4 : {
                    if (n2 >= 0) {
                        try {
                            if (n2 + this.t > this.q) break block4;
                            bl = true;
                            break block5;
                        }
                        catch (Throwable throwable) {}
                        throw throwable;
                    }
                }
                bl = false;
            }
            com.applovin.exoplayer2.l.a.a(bl);
            this.t = n2 + this.t;
            return;
        }
    }

    public final void a(long l2) {
        this.u = l2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    public void a(long var1_1, int var3_2, int var4_3, int var5_4, x.a var6_5) {
        if (this.A) {
            this.a(com.applovin.exoplayer2.l.a.a(this.B));
        }
        var8_7 = (var7_6 = var3_2 & 1) != 0;
        if (this.y) {
            if (!var8_7) {
                return;
            }
            this.y = false;
        }
        var9_8 = var1_1 + this.G;
        if (!this.E) ** GOTO lbl-1000
        if (var9_8 < this.u) {
            return;
        }
        if (var7_6 == 0) {
            if (!this.F) {
                var14_9 = new StringBuilder();
                var14_9.append("Overriding unexpected non-sync sample for format: ");
                var14_9.append((Object)this.C);
                q.c((String)"SampleQueue", (String)var14_9.toString());
                this.F = true;
            }
            var11_10 = var3_2 | 1;
        } else lbl-1000: // 2 sources:
        {
            var11_10 = var3_2;
        }
        if (this.H) {
            if (var8_7 == false) return;
            if (!this.b(var9_8)) {
                return;
            }
            this.H = false;
        }
        var12_11 = this.a.c() - (long)var4_3 - (long)var5_4;
        this.a(var9_8, var11_10, var12_11, var4_3, var6_5);
    }

    public final void a(long l2, boolean bl, boolean bl2) {
        this.a.a(this.b(l2, bl, bl2));
    }

    public final void a(c c2) {
        this.g = c2;
    }

    @Override
    public /* synthetic */ void a(y y2, int n2) {
        x$-CC.$default$a(this, y2, n2);
    }

    @Override
    public final void a(y y2, int n2, int n3) {
        this.a.a(y2, n2);
    }

    @Override
    public final void a(v v2) {
        v v3 = this.b(v2);
        this.A = false;
        this.B = v2;
        boolean bl = this.c(v3);
        c c2 = this.g;
        if (c2 != null && bl) {
            c2.a(v3);
        }
    }

    public void a(boolean bl) {
        this.a.a();
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.y = true;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.x = false;
        this.c.b();
        if (bl) {
            this.B = null;
            this.C = null;
            this.z = true;
        }
    }

    public final boolean a(long l2, boolean bl) {
        w w2 = this;
        synchronized (w2) {
            block5 : {
                int n2;
                block6 : {
                    this.l();
                    int n3 = this.f(this.t);
                    if (!this.o() || l2 < this.o[n3] || l2 > this.w && !bl) break block5;
                    n2 = this.a(n3, this.q - this.t, l2, true);
                    if (n2 != -1) break block6;
                    return false;
                }
                this.u = l2;
                this.t = n2 + this.t;
                return true;
            }
            return false;
        }
    }

    public final int b(long l2, boolean bl) {
        w w2 = this;
        synchronized (w2) {
            block5 : {
                int n2;
                block7 : {
                    int n3;
                    block6 : {
                        n3 = this.f(this.t);
                        if (!this.o() || l2 < this.o[n3]) break block5;
                        if (l2 <= this.w || !bl) break block6;
                        int n4 = this.q;
                        int n5 = this.t;
                        int n6 = n4 - n5;
                        return n6;
                    }
                    n2 = this.a(n3, this.q - this.t, l2, true);
                    if (n2 != -1) break block7;
                    return 0;
                }
                return n2;
            }
            return 0;
        }
    }

    protected v b(v v2) {
        if (this.G != 0L && v2.p != Long.MAX_VALUE) {
            v2 = v2.a().a(v2.p + this.G).a();
        }
        return v2;
    }

    public final void b() {
        this.a(false);
    }

    public boolean b(boolean bl) {
        w w2 = this;
        synchronized (w2) {
            block10 : {
                boolean bl2;
                block7 : {
                    block8 : {
                        block9 : {
                            boolean bl3 = this.o();
                            bl2 = true;
                            if (bl3) break block7;
                            if (bl) break block8;
                            if (this.x) break block8;
                            v v2 = this.C;
                            if (v2 == null) break block9;
                            v v3 = this.h;
                            if (v2 != v3) break block8;
                        }
                        bl2 = false;
                    }
                    return bl2;
                }
                v v4 = this.c.a((int)this.f()).a;
                v v5 = this.h;
                if (v4 == v5) break block10;
                return bl2;
            }
            boolean bl4 = this.c(this.f(this.t));
            return bl4;
        }
    }

    public final int c() {
        return this.r + this.q;
    }

    public void d() {
        this.k();
        this.n();
    }

    public void e() throws IOException {
        f f2 = this.i;
        if (f2 != null) {
            if (f2.c() != 1) {
                return;
            }
            throw com.applovin.exoplayer2.l.a.b(this.i.e());
        }
    }

    public final int f() {
        return this.r + this.t;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final v g() {
        w w2 = this;
        synchronized (w2) {
            block4 : {
                if (!this.z) break block4;
                return null;
            }
            return this.C;
        }
    }

    public final long h() {
        w w2 = this;
        synchronized (w2) {
            long l2 = this.w;
            return l2;
        }
    }

    public final long i() {
        w w2 = this;
        synchronized (w2) {
            long l2 = Math.max((long)this.v, (long)this.e(this.t));
            return l2;
        }
    }

    public final boolean j() {
        w w2 = this;
        synchronized (w2) {
            boolean bl = this.x;
            return bl;
        }
    }

    public final void k() {
        this.a.a(this.m());
    }

    static final class a {
        public int a;
        public long b;
        public x.a c;

        a() {
        }
    }

    private static final class b {
        public final v a;
        public final h.a b;

        private b(v v2, h.a a2) {
            this.a = v2;
            this.b = a2;
        }
    }

    public static interface c {
        public void a(v var1);
    }

}

