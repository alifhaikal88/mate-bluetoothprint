/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.d.g$a
 *  com.applovin.exoplayer2.d.h
 *  com.applovin.exoplayer2.e.j
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.v$b
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.g.a
 *  com.applovin.exoplayer2.g.a$a
 *  com.applovin.exoplayer2.g.d.b
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.h.ac
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.h.q
 *  com.applovin.exoplayer2.h.q$a
 *  com.applovin.exoplayer2.h.t$
 *  com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda2
 *  com.applovin.exoplayer2.h.w
 *  com.applovin.exoplayer2.h.w$c
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.l
 *  com.applovin.exoplayer2.k.l$a
 *  com.applovin.exoplayer2.k.v
 *  com.applovin.exoplayer2.k.v$a
 *  com.applovin.exoplayer2.k.w
 *  com.applovin.exoplayer2.k.w$a
 *  com.applovin.exoplayer2.k.w$b
 *  com.applovin.exoplayer2.k.w$d
 *  com.applovin.exoplayer2.k.w$e
 *  com.applovin.exoplayer2.k.z
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.g
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.l.y
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  com.applovin.exoplayer2.w
 *  java.io.IOException
 *  java.io.InterruptedIOException
 *  java.lang.Class
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.i;
import com.applovin.exoplayer2.h.j;
import com.applovin.exoplayer2.h.m;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.h.s;
import com.applovin.exoplayer2.h.t$;
import com.applovin.exoplayer2.h.w;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.h.y;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.k.w;
import com.applovin.exoplayer2.k.z;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class t
implements com.applovin.exoplayer2.e.j,
n,
w.c,
w.a<a>,
w.e {
    private static final Map<String, String> b = t.t();
    private static final v c = new v.a().a("icy").f("application/x-icy").a();
    private e A;
    private com.applovin.exoplayer2.e.v B;
    private long C;
    private boolean D;
    private int E;
    private boolean F;
    private boolean G;
    private int H;
    private long I;
    private long J;
    private long K;
    private boolean L;
    private int M;
    private boolean N;
    private boolean O;
    private final Uri d;
    private final com.applovin.exoplayer2.k.i e;
    private final com.applovin.exoplayer2.d.h f;
    private final com.applovin.exoplayer2.k.v g;
    private final q.a h;
    private final g.a i;
    private final b j;
    private final com.applovin.exoplayer2.k.b k;
    private final String l;
    private final long m;
    private final com.applovin.exoplayer2.k.w n;
    private final s o;
    private final com.applovin.exoplayer2.l.g p;
    private final Runnable q;
    private final Runnable r;
    private final Handler s;
    private n.a t;
    private com.applovin.exoplayer2.g.d.b u;
    private com.applovin.exoplayer2.h.w[] v;
    private d[] w;
    private boolean x;
    private boolean y;
    private boolean z;

    public static /* synthetic */ void $r8$lambda$c7NGpmdss2e8z9khP2UK4XZx5AY(t t2, com.applovin.exoplayer2.e.v v2) {
        t2.c(v2);
    }

    public static /* synthetic */ void $r8$lambda$qOPHjcThzK_H2Oapi1ibIWxlKzU(t t2) {
        t2.n();
    }

    public static /* synthetic */ void $r8$lambda$xCiKpehAudTYHfIczMom1eoIeJQ(t t2) {
        t2.u();
    }

    public t(Uri uri, com.applovin.exoplayer2.k.i i2, s s2, com.applovin.exoplayer2.d.h h2, g.a a2, com.applovin.exoplayer2.k.v v2, q.a a3, b b2, com.applovin.exoplayer2.k.b b3, String string2, int n2) {
        this.d = uri;
        this.e = i2;
        this.f = h2;
        this.i = a2;
        this.g = v2;
        this.h = a3;
        this.j = b2;
        this.k = b3;
        this.l = string2;
        this.m = n2;
        this.n = new com.applovin.exoplayer2.k.w("ProgressiveMediaPeriod");
        this.o = s2;
        this.p = new com.applovin.exoplayer2.l.g();
        this.q = new $ExternalSyntheticLambda0(this);
        this.r = new $ExternalSyntheticLambda1(this);
        this.s = com.applovin.exoplayer2.l.ai.a();
        this.w = new d[0];
        this.v = new com.applovin.exoplayer2.h.w[0];
        this.K = -9223372036854775807L;
        this.I = -1L;
        this.C = -9223372036854775807L;
        this.E = 1;
    }

    private com.applovin.exoplayer2.e.x a(d d2) {
        int n2 = this.v.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!d2.equals(this.w[i2])) continue;
            return this.v[i2];
        }
        com.applovin.exoplayer2.h.w w2 = com.applovin.exoplayer2.h.w.a((com.applovin.exoplayer2.k.b)this.k, (Looper)this.s.getLooper(), (com.applovin.exoplayer2.d.h)this.f, (g.a)this.i);
        w2.a((w.c)this);
        Object[] arrobject = this.w;
        int n3 = n2 + 1;
        Object[] arrobject2 = (d[])Arrays.copyOf((Object[])arrobject, (int)n3);
        arrobject2[n2] = d2;
        this.w = (d[])com.applovin.exoplayer2.l.ai.a((Object[])arrobject2);
        Object[] arrobject3 = (com.applovin.exoplayer2.h.w[])Arrays.copyOf((Object[])this.v, (int)n3);
        arrobject3[n2] = w2;
        this.v = (com.applovin.exoplayer2.h.w[])com.applovin.exoplayer2.l.ai.a((Object[])arrobject3);
        return w2;
    }

    static /* synthetic */ com.applovin.exoplayer2.g.d.b a(t t2) {
        return t2.u;
    }

    static /* synthetic */ com.applovin.exoplayer2.g.d.b a(t t2, com.applovin.exoplayer2.g.d.b b2) {
        t2.u = b2;
        return b2;
    }

    private void a(a a2) {
        if (this.I == -1L) {
            this.I = a2.m;
        }
    }

    private boolean a(a a2, int n2) {
        com.applovin.exoplayer2.e.v v2;
        if (this.I == -1L && ((v2 = this.B) == null || v2.b() == -9223372036854775807L)) {
            boolean bl = this.y;
            if (bl && !this.m()) {
                this.L = true;
                return false;
            }
            this.G = this.y;
            this.J = 0L;
            this.M = 0;
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n3 = arrw.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                arrw[i2].b();
            }
            a2.a(0L, 0L);
            return true;
        }
        this.M = n2;
        return true;
    }

    private boolean a(boolean[] arrbl, long l2) {
        int n2 = this.v.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.v[i2].a(l2, false) || !arrbl[i2] && this.z) continue;
            return false;
        }
        return true;
    }

    static /* synthetic */ long b(t t2) {
        return t2.m;
    }

    private void b(com.applovin.exoplayer2.e.v v2) {
        Object object = this.u == null ? v2 : new v.b(-9223372036854775807L);
        this.B = object;
        this.C = v2.b();
        long l2 = this.I;
        int n2 = 1;
        boolean bl = l2 == -1L && v2.b() == -9223372036854775807L;
        this.D = bl;
        if (bl) {
            n2 = 7;
        }
        this.E = n2;
        this.j.a(this.C, v2.a(), this.D);
        if (!this.y) {
            this.n();
        }
    }

    static /* synthetic */ Runnable c(t t2) {
        return t2.r;
    }

    private void c(int n2) {
        this.s();
        boolean[] arrbl = this.A.d;
        if (!arrbl[n2]) {
            v v2 = this.A.a.a(n2).a(0);
            this.h.a(com.applovin.exoplayer2.l.u.e((String)v2.l), v2, 0, null, this.J);
            arrbl[n2] = true;
        }
    }

    private /* synthetic */ void c(com.applovin.exoplayer2.e.v v2) {
        this.b(v2);
    }

    static /* synthetic */ Handler d(t t2) {
        return t2.s;
    }

    private void d(int n2) {
        this.s();
        boolean[] arrbl = this.A.b;
        if (this.L && arrbl[n2]) {
            com.applovin.exoplayer2.h.w w2 = this.v[n2];
            if (w2.b(false)) {
                return;
            }
            this.K = 0L;
            this.L = false;
            this.G = true;
            this.J = 0L;
            this.M = 0;
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n3 = arrw.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                arrw[i2].b();
            }
            ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.t)).a((y)this);
        }
    }

    static /* synthetic */ v k() {
        return c;
    }

    private boolean m() {
        return this.G || this.r();
        {
        }
    }

    private void n() {
        if (!this.O && !this.y && this.x) {
            if (this.B == null) {
                return;
            }
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n2 = arrw.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (arrw[i2].g() != null) continue;
                return;
            }
            this.p.b();
            int n3 = this.v.length;
            ac[] arrac = new ac[n3];
            boolean[] arrbl = new boolean[n3];
            for (int i3 = 0; i3 < n3; ++i3) {
                v v2 = (v)com.applovin.exoplayer2.l.a.b((Object)this.v[i3].g());
                String string2 = v2.l;
                boolean bl = com.applovin.exoplayer2.l.u.a((String)string2);
                boolean bl2 = bl || com.applovin.exoplayer2.l.u.b((String)string2);
                arrbl[i3] = bl2;
                this.z = bl2 | this.z;
                com.applovin.exoplayer2.g.d.b b2 = this.u;
                if (b2 != null) {
                    if (bl || this.w[i3].b) {
                        com.applovin.exoplayer2.g.a a2 = v2.j;
                        com.applovin.exoplayer2.g.a a3 = a2 == null ? new com.applovin.exoplayer2.g.a(new a.a[]{b2}) : a2.a(new a.a[]{b2});
                        v2 = v2.a().a(a3).a();
                    }
                    if (bl && v2.f == -1 && v2.g == -1 && b2.a != -1) {
                        v2 = v2.a().d(b2.a).a();
                    }
                }
                arrac[i3] = new ac(new v[]{v2.a(this.f.a(v2))});
            }
            this.A = new e(new ad(arrac), arrbl);
            this.y = true;
            ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.t)).a(this);
        }
    }

    private void o() {
        a a2 = new a(this.d, this.e, this.o, this, this.p);
        if (this.y) {
            com.applovin.exoplayer2.l.a.b((boolean)this.r());
            long l2 = this.C;
            if (l2 != -9223372036854775807L && this.K > l2) {
                this.N = true;
                this.K = -9223372036854775807L;
                return;
            }
            a2.a(((com.applovin.exoplayer2.e.v)com.applovin.exoplayer2.l.a.b((Object)this.B)).a((long)this.K).a.c, this.K);
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n2 = arrw.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrw[i2].a(this.K);
            }
            this.K = -9223372036854775807L;
        }
        this.M = this.p();
        long l3 = this.n.a((w.d)a2, (w.a)this, this.g.a(this.E));
        l l4 = a2.l;
        q.a a3 = this.h;
        j j2 = new j(a2.b, l4, l3);
        a3.a(j2, 1, -1, null, 0, null, a2.k, this.C);
    }

    private int p() {
        com.applovin.exoplayer2.h.w[] arrw = this.v;
        int n2 = arrw.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 += arrw[i2].c();
        }
        return n3;
    }

    private long q() {
        com.applovin.exoplayer2.h.w[] arrw = this.v;
        int n2 = arrw.length;
        long l2 = Long.MIN_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            l2 = Math.max((long)l2, (long)arrw[i2].h());
        }
        return l2;
    }

    private boolean r() {
        return this.K != -9223372036854775807L;
    }

    private void s() {
        com.applovin.exoplayer2.l.a.b((boolean)this.y);
        com.applovin.exoplayer2.l.a.b((Object)this.A);
        com.applovin.exoplayer2.l.a.b((Object)this.B);
    }

    private static Map<String, String> t() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"Icy-MetaData", (Object)"1");
        return Collections.unmodifiableMap((Map)hashMap);
    }

    private /* synthetic */ void u() {
        if (!this.O) {
            ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.t)).a((y)this);
        }
    }

    int a(int n2, long l2) {
        if (this.m()) {
            return 0;
        }
        this.c(n2);
        com.applovin.exoplayer2.h.w w2 = this.v[n2];
        int n3 = w2.b(l2, this.N);
        w2.a(n3);
        if (n3 == 0) {
            this.d(n2);
        }
        return n3;
    }

    int a(int n2, w w2, com.applovin.exoplayer2.c.g g2, int n3) {
        if (this.m()) {
            return -3;
        }
        this.c(n2);
        int n4 = this.v[n2].a(w2, g2, n3, this.N);
        if (n4 == -3) {
            this.d(n2);
        }
        return n4;
    }

    @Override
    public long a(long l2, av av2) {
        this.s();
        if (!this.B.a()) {
            return 0L;
        }
        v.a a2 = this.B.a(l2);
        return av2.a(l2, a2.a.b, a2.b.b);
    }

    @Override
    public long a(com.applovin.exoplayer2.j.d[] arrd, boolean[] arrbl, x[] arrx, boolean[] arrbl2, long l2) {
        this.s();
        ad ad2 = this.A.a;
        boolean[] arrbl3 = this.A.c;
        int n2 = this.H;
        int n3 = 0;
        for (int i2 = 0; i2 < arrd.length; ++i2) {
            if (arrx[i2] == null || arrd[i2] != null && arrbl[i2]) continue;
            int n4 = ((c)arrx[i2]).b;
            com.applovin.exoplayer2.l.a.b((boolean)arrbl3[n4]);
            --this.H;
            arrbl3[n4] = false;
            arrx[i2] = null;
        }
        boolean bl = this.F ? n2 == 0 : l2 != 0L;
        for (int i3 = 0; i3 < arrd.length; ++i3) {
            if (arrx[i3] != null || arrd[i3] == null) continue;
            com.applovin.exoplayer2.j.d d2 = arrd[i3];
            boolean bl2 = d2.e() == 1;
            com.applovin.exoplayer2.l.a.b((boolean)bl2);
            boolean bl3 = d2.b(0) == 0;
            com.applovin.exoplayer2.l.a.b((boolean)bl3);
            int n5 = ad2.a(d2.d());
            com.applovin.exoplayer2.l.a.b((boolean)(true ^ arrbl3[n5]));
            this.H = 1 + this.H;
            arrbl3[n5] = true;
            arrx[i3] = new c(n5);
            arrbl2[i3] = true;
            if (bl) continue;
            com.applovin.exoplayer2.h.w w2 = this.v[n5];
            bl = !w2.a(l2, true) && w2.f() != 0;
        }
        if (this.H == 0) {
            this.L = false;
            this.G = false;
            if (this.n.c()) {
                com.applovin.exoplayer2.h.w[] arrw = this.v;
                int n6 = arrw.length;
                while (n3 < n6) {
                    arrw[n3].k();
                    ++n3;
                }
                this.n.d();
            } else {
                com.applovin.exoplayer2.h.w[] arrw = this.v;
                int n7 = arrw.length;
                while (n3 < n7) {
                    arrw[n3].b();
                    ++n3;
                }
            }
        } else if (bl) {
            l2 = this.b(l2);
            while (n3 < arrx.length) {
                if (arrx[n3] != null) {
                    arrbl2[n3] = true;
                }
                ++n3;
            }
        }
        this.F = true;
        return l2;
    }

    public com.applovin.exoplayer2.e.x a(int n2, int n3) {
        return this.a(new d(n2, false));
    }

    public w.b a(a a2, long l2, long l3, IOException iOException, int n2) {
        w.b b2;
        this.a(a2);
        z z2 = a2.d;
        j j2 = new j(a2.b, a2.l, z2.e(), (Map<String, List<String>>)z2.f(), l2, l3, z2.d());
        m m2 = new m(1, -1, null, 0, null, h.a((long)a2.k), h.a((long)this.C));
        long l4 = this.g.a(new v.a(j2, m2, iOException, n2));
        if (l4 == -9223372036854775807L) {
            b2 = com.applovin.exoplayer2.k.w.d;
        } else {
            a a3;
            boolean bl;
            int n3 = this.p();
            if (n3 > this.M) {
                a3 = a2;
                bl = true;
            } else {
                bl = false;
                a3 = a2;
            }
            b2 = this.a(a3, n3) ? com.applovin.exoplayer2.k.w.a((boolean)bl, (long)l4) : com.applovin.exoplayer2.k.w.c;
        }
        boolean bl = true ^ b2.a();
        this.h.a(j2, 1, -1, null, 0, null, a2.k, this.C, iOException, bl);
        if (bl) {
            this.g.a(a2.b);
        }
        return b2;
    }

    public void a() {
        this.x = true;
        this.s.post(this.q);
    }

    @Override
    public void a(long l2) {
    }

    @Override
    public void a(long l2, boolean bl) {
        this.s();
        if (this.r()) {
            return;
        }
        boolean[] arrbl = this.A.c;
        int n2 = this.v.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.v[i2].a(l2, bl, arrbl[i2]);
        }
    }

    public void a(com.applovin.exoplayer2.e.v v2) {
        this.s.post((Runnable)new $ExternalSyntheticLambda2(this, v2));
    }

    @Override
    public void a(n.a a2, long l2) {
        this.t = a2;
        this.p.a();
        this.o();
    }

    public void a(a a2, long l2, long l3) {
        com.applovin.exoplayer2.e.v v2;
        if (this.C == -9223372036854775807L && (v2 = this.B) != null) {
            boolean bl = v2.a();
            long l4 = this.q();
            long l5 = l4 == Long.MIN_VALUE ? 0L : l4 + 10000L;
            this.C = l5;
            this.j.a(l5, bl, this.D);
        }
        z z2 = a2.d;
        j j2 = new j(a2.b, a2.l, z2.e(), (Map<String, List<String>>)z2.f(), l2, l3, z2.d());
        this.g.a(a2.b);
        this.h.b(j2, 1, -1, null, 0, null, a2.k, this.C);
        this.a(a2);
        this.N = true;
        ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.t)).a((y)this);
    }

    public void a(a a2, long l2, long l3, boolean bl) {
        z z2 = a2.d;
        j j2 = new j(a2.b, a2.l, z2.e(), (Map<String, List<String>>)z2.f(), l2, l3, z2.d());
        this.g.a(a2.b);
        this.h.c(j2, 1, -1, null, 0, null, a2.k, this.C);
        if (!bl) {
            this.a(a2);
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n2 = arrw.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrw[i2].b();
            }
            if (this.H > 0) {
                ((n.a)com.applovin.exoplayer2.l.a.b((Object)this.t)).a((y)this);
            }
        }
    }

    public void a(v v2) {
        this.s.post(this.q);
    }

    boolean a(int n2) {
        return !this.m() && this.v[n2].b(this.N);
    }

    @Override
    public long b(long l2) {
        int n2;
        this.s();
        boolean[] arrbl = this.A.b;
        if (!this.B.a()) {
            l2 = 0L;
        }
        this.G = false;
        this.J = l2;
        if (this.r()) {
            this.K = l2;
            return l2;
        }
        if (this.E != 7 && this.a(arrbl, l2)) {
            return l2;
        }
        this.L = false;
        this.K = l2;
        this.N = false;
        if (this.n.c()) {
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n3 = arrw.length;
            for (n2 = 0; n2 < n3; ++n2) {
                arrw[n2].k();
            }
            this.n.d();
            return l2;
        }
        this.n.b();
        com.applovin.exoplayer2.h.w[] arrw = this.v;
        int n4 = arrw.length;
        while (n2 < n4) {
            arrw[n2].b();
            ++n2;
        }
        return l2;
    }

    @Override
    public ad b() {
        this.s();
        return this.A.a;
    }

    void b(int n2) throws IOException {
        this.v[n2].e();
        this.i();
    }

    @Override
    public long c() {
        if (this.G && (this.N || this.p() > this.M)) {
            this.G = false;
            return this.J;
        }
        return -9223372036854775807L;
    }

    @Override
    public boolean c(long l2) {
        if (!(this.N || this.n.a() || this.L || this.y && this.H == 0)) {
            boolean bl = this.p.a();
            if (!this.n.c()) {
                this.o();
                bl = true;
            }
            return bl;
        }
        return false;
    }

    @Override
    public long d() {
        long l2;
        this.s();
        boolean[] arrbl = this.A.b;
        if (this.N) {
            return Long.MIN_VALUE;
        }
        if (this.r()) {
            return this.K;
        }
        if (this.z) {
            int n2 = this.v.length;
            l2 = Long.MAX_VALUE;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!arrbl[i2] || this.v[i2].j()) continue;
                l2 = Math.min((long)l2, (long)this.v[i2].h());
            }
        } else {
            l2 = Long.MAX_VALUE;
        }
        if (l2 == Long.MAX_VALUE) {
            l2 = this.q();
        }
        if (l2 == Long.MIN_VALUE) {
            l2 = this.J;
        }
        return l2;
    }

    @Override
    public long e() {
        if (this.H == 0) {
            return Long.MIN_VALUE;
        }
        return this.d();
    }

    @Override
    public void e_() throws IOException {
        this.i();
        if (this.N) {
            if (this.y) {
                return;
            }
            throw ai.b((String)"Loading finished before preparation is complete.", null);
        }
    }

    @Override
    public boolean f() {
        return this.n.c() && this.p.e();
    }

    public void g() {
        if (this.y) {
            com.applovin.exoplayer2.h.w[] arrw = this.v;
            int n2 = arrw.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrw[i2].d();
            }
        }
        this.n.a((w.e)this);
        this.s.removeCallbacksAndMessages(null);
        this.t = null;
        this.O = true;
    }

    public void h() {
        com.applovin.exoplayer2.h.w[] arrw = this.v;
        int n2 = arrw.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrw[i2].a();
        }
        this.o.a();
    }

    void i() throws IOException {
        this.n.a(this.g.a(this.E));
    }

    com.applovin.exoplayer2.e.x j() {
        return this.a(new d(0, true));
    }

    final class a
    implements i.a,
    w.d {
        private final long b;
        private final Uri c;
        private final z d;
        private final s e;
        private final com.applovin.exoplayer2.e.j f;
        private final com.applovin.exoplayer2.l.g g;
        private final u h;
        private volatile boolean i;
        private boolean j;
        private long k;
        private l l;
        private long m;
        private com.applovin.exoplayer2.e.x n;
        private boolean o;

        public a(Uri uri, com.applovin.exoplayer2.k.i i2, s s2, com.applovin.exoplayer2.e.j j2, com.applovin.exoplayer2.l.g g2) {
            this.c = uri;
            this.d = new z(i2);
            this.e = s2;
            this.f = j2;
            this.g = g2;
            this.h = new u();
            this.j = true;
            this.m = -1L;
            this.b = j.a();
            this.l = this.a(0L);
        }

        private l a(long l2) {
            return new l.a().a(this.c).a(l2).b(t.this.l).b(6).a(b).a();
        }

        private void a(long l2, long l3) {
            this.h.a = l2;
            this.k = l3;
            this.j = true;
            this.o = false;
        }

        public void a() {
            this.i = true;
        }

        @Override
        public void a(com.applovin.exoplayer2.l.y y2) {
            long l2 = !this.o ? this.k : Math.max((long)t.this.q(), (long)this.k);
            long l3 = l2;
            int n2 = y2.a();
            com.applovin.exoplayer2.e.x x2 = (com.applovin.exoplayer2.e.x)com.applovin.exoplayer2.l.a.b((Object)this.n);
            x2.a(y2, n2);
            x2.a(l3, 1, n2, 0, null);
            this.o = true;
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public void b() throws IOException {
            var1_1 = 0;
lbl2: // 2 sources:
            do {
                if (var1_1 != 0) return;
                if (this.i != false) return;
                try {
                    var3_2 = this.h.a;
                    this.l = var5_3 = this.a(var3_2);
                    this.m = var6_4 = this.d.a(var5_3);
                    if (var6_4 != -1L) {
                        this.m = var6_4 + var3_2;
                    }
                    t.a(t.this, com.applovin.exoplayer2.g.d.b.a((Map)this.d.b()));
                    var9_6 = this.d;
                    if (t.a(t.this) != null && t.a((t)t.this).f != -1) {
                        var9_7 = new i((com.applovin.exoplayer2.k.i)this.d, t.a((t)t.this).f, this);
                        this.n = var24_17 = t.this.j();
                        var24_17.a(t.k());
                    }
                    var10_8 = var9_5;
                    var11_9 = this.e;
                    var12_10 = this.c;
                    var13_11 = this.d.b();
                    var14_12 = this.m;
                    var16_13 = this.f;
                    var17_14 = var3_2;
                    var11_9.a((g)var10_8, var12_10, (Map<String, List<String>>)var13_11, var3_2, var14_12, var16_13);
                    if (t.a(t.this) != null) {
                        this.e.b();
                    }
                    if (this.j) {
                        this.e.a(var17_14, this.k);
                        this.j = false;
                    }
                    ** GOTO lbl55
                }
                catch (Throwable var2_18) {
                    if (var1_1 != 1 && this.e.c() != -1L) {
                        this.h.a = this.e.c();
                    }
                    com.applovin.exoplayer2.l.ai.a((com.applovin.exoplayer2.k.i)this.d);
                    throw var2_18;
                }
                break;
            } while (true);
lbl-1000: // 2 sources:
            {
                block15 : {
                    block14 : {
                        if (var1_1 != 0 || (var21_16 = this.i)) break block14;
                        try {
                            this.g.c();
                        }
                        catch (InterruptedException v0) {
                            throw new InterruptedIOException();
                        }
                        var1_1 = this.e.a(this.h);
                        var17_14 = this.e.c();
                        if (var17_14 <= var19_15 + t.b(t.this)) continue;
                        this.g.b();
                        t.d(t.this).post(t.c(t.this));
                        break block15;
                    }
                    if (var1_1 == 1) {
                        var1_1 = 0;
                    } else if (this.e.c() != -1L) {
                        this.h.a = this.e.c();
                    }
                    com.applovin.exoplayer2.l.ai.a((com.applovin.exoplayer2.k.i)this.d);
                    ** continue;
                }
                var19_15 = var17_14;
                ** while (true)
            }
        }
    }

    static interface b {
        public void a(long var1, boolean var3, boolean var4);
    }

    private final class c
    implements x {
        private final int b;

        public c(int n2) {
            this.b = n2;
        }

        @Override
        public int a(long l2) {
            return t.this.a(this.b, l2);
        }

        @Override
        public int a(w w2, com.applovin.exoplayer2.c.g g2, int n2) {
            return t.this.a(this.b, w2, g2, n2);
        }

        @Override
        public boolean b() {
            return t.this.a(this.b);
        }

        @Override
        public void c() throws IOException {
            t.this.b(this.b);
        }
    }

    private static final class d {
        public final int a;
        public final boolean b;

        public d(int n2, boolean bl) {
            this.a = n2;
            this.b = bl;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                d d2 = (d)object;
                return this.a == d2.a && this.b == d2.b;
            }
            return false;
        }

        public int hashCode() {
            return 31 * this.a + this.b;
        }
    }

    private static final class e {
        public final ad a;
        public final boolean[] b;
        public final boolean[] c;
        public final boolean[] d;

        public e(ad ad2, boolean[] arrbl) {
            this.a = ad2;
            this.b = arrbl;
            this.c = new boolean[ad2.b];
            this.d = new boolean[ad2.b];
        }
    }

}

