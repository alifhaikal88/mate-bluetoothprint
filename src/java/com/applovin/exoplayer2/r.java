/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.util.Pair
 *  android.view.SurfaceView
 *  android.view.TextureView
 *  com.applovin.exoplayer2.aa
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ac$a
 *  com.applovin.exoplayer2.ag
 *  com.applovin.exoplayer2.ah
 *  com.applovin.exoplayer2.ah$c
 *  com.applovin.exoplayer2.ak
 *  com.applovin.exoplayer2.al
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.an
 *  com.applovin.exoplayer2.an$a
 *  com.applovin.exoplayer2.an$a$a
 *  com.applovin.exoplayer2.an$b
 *  com.applovin.exoplayer2.an$c
 *  com.applovin.exoplayer2.an$d
 *  com.applovin.exoplayer2.an$e
 *  com.applovin.exoplayer2.ao
 *  com.applovin.exoplayer2.ao$a
 *  com.applovin.exoplayer2.ao$b
 *  com.applovin.exoplayer2.ap
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.h.l
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.j.j
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.q
 *  com.applovin.exoplayer2.q$a
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArraySet
 */
package com.applovin.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.aa;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ag;
import com.applovin.exoplayer2.ah;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.al;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.ao;
import com.applovin.exoplayer2.ap;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.l;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.z;
import com.applovin.exoplayer2.j.g;
import com.applovin.exoplayer2.j.j;
import com.applovin.exoplayer2.j.k;
import com.applovin.exoplayer2.k.d;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.m;
import com.applovin.exoplayer2.l.o;
import com.applovin.exoplayer2.l.p;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.q;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda1;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda10;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda11;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda12;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda13;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda14;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda15;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda16;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda17;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda18;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda19;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda2;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda20;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda21;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda22;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda3;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda4;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda5;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda6;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda7;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda8;
import com.applovin.exoplayer2.r$$ExternalSyntheticLambda9;
import com.applovin.exoplayer2.s;
import com.applovin.exoplayer2.t;
import com.applovin.exoplayer2.u;
import com.applovin.exoplayer2.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class r
extends com.applovin.exoplayer2.d {
    private av A;
    private z B;
    private boolean C;
    private an.a D;
    private ac E;
    private ac F;
    private al G;
    private int H;
    private int I;
    private long J;
    final k b;
    final an.a c;
    private final ar[] d;
    private final j e;
    private final o f;
    private final s.e g;
    private final com.applovin.exoplayer2.s h;
    private final p<an.b> i;
    private final CopyOnWriteArraySet<q.a> j;
    private final ba.a k;
    private final List<a> l;
    private final boolean m;
    private final com.applovin.exoplayer2.h.r n;
    private final com.applovin.exoplayer2.a.a o;
    private final Looper p;
    private final d q;
    private final long r;
    private final long s;
    private final com.applovin.exoplayer2.l.d t;
    private int u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private int z;

    public static /* synthetic */ void $r8$lambda$9Jiqxvb38IwYbyVh29CEul9UONk(int n2, an.e e2, an.e e3, an.b b2) {
        r.a(n2, e2, e3, b2);
    }

    public static /* synthetic */ void $r8$lambda$Bk6Crx_Ve_BhVyTLS-b3QfKHFTk(r r2, s.d d2) {
        r2.c(d2);
    }

    public static /* synthetic */ void $r8$lambda$C0v7-KhDfMwxO5eSDXzx3yVEFJ4(r r2, an.b b2) {
        r2.c(b2);
    }

    public static /* synthetic */ void $r8$lambda$DCbHEgMjHalWleGqJ9FZfdZe9eQ(al al2, int n2, an.b b2) {
        b2.a(al2.a, n2);
    }

    public static /* synthetic */ void $r8$lambda$DwXlICNEyQ2z2R_Vl_Aa1Zra6ak(al al2, an.b b2) {
        b2.b(al2.e);
    }

    public static /* synthetic */ void $r8$lambda$FOXmqUgjdeVxggYwI4sb-CG79zo(int n2, an.b b2) {
        b2.d(n2);
    }

    public static /* synthetic */ void $r8$lambda$H1Tqpdv69znGgQtU7ReBCNSYpQE(boolean bl, an.b b2) {
        b2.e(bl);
    }

    public static /* synthetic */ void $r8$lambda$JDflWdBDH7ef4urTUhf23PJuIAg(al al2, an.b b2) {
        b2.d(r.c(al2));
    }

    public static /* synthetic */ void $r8$lambda$PiSLG_8FeIQPSRS9rkPfhQK6jsA(al al2, an.b b2) {
        b2.a(al2.l, al2.e);
    }

    public static /* synthetic */ void $r8$lambda$SWAtaITTObwPaQN2WIcX8c2YT3M(al al2, an.b b2) {
        b2.a((ak)al2.f);
    }

    public static /* synthetic */ void $r8$lambda$ScTkirKEi_o8n4Oh13kZ5zr2A-k(ac ac2, an.b b2) {
        b2.a(ac2);
    }

    public static /* synthetic */ void $r8$lambda$ZpaM36UtYXd_VZS8rjS21l4c69I(an an2, an.b b2, m m2) {
        b2.a(an2, new an.c(m2));
    }

    public static /* synthetic */ void $r8$lambda$g64VUC6b1hg0JTUkhrDlw92Bq4Y(al al2, an.b b2) {
        b2.c(al2.m);
    }

    public static /* synthetic */ void $r8$lambda$h7QVLAUIywtxGMpFVCpPxxuyPxc(al al2, an.b b2) {
        b2.a(al2.n);
    }

    public static /* synthetic */ void $r8$lambda$haXu3EKQKxPPJvGSEEIB_8p0IO4(al al2, an.b b2) {
        r.f(al2, b2);
    }

    public static /* synthetic */ void $r8$lambda$n8-t204z7eV3XoDpz7vOwqcdMgg(ab ab2, int n2, an.b b2) {
        b2.a(ab2, n2);
    }

    public static /* synthetic */ void $r8$lambda$oUZgmoVpFlmisYeZL-tVfXKalfw(al al2, an.b b2) {
        b2.b((ak)al2.f);
    }

    public static /* synthetic */ void $r8$lambda$oi7qhUSswBmhWhBaffuReW1IkuI(r r2, s.d d2) {
        r2.b(d2);
    }

    public static /* synthetic */ void $r8$lambda$pa86gNqIFlq3CRHe8eL_HnXdcZk(al al2, int n2, an.b b2) {
        b2.b(al2.l, n2);
    }

    public static /* synthetic */ void $r8$lambda$pzyGE_qRZmy3LGTAO15KVm4hnA0(an.b b2) {
        b2.a((ak)com.applovin.exoplayer2.p.a(new u(1), 1003));
    }

    public static /* synthetic */ void $r8$lambda$ra3KCOndL3ZLL5sMfHBvrJiwrlA(r r2, an.b b2) {
        r2.d(b2);
    }

    public static /* synthetic */ void $r8$lambda$yq8-jcyIWaInIfQuDuh-J-D7RJo(al al2, com.applovin.exoplayer2.j.h h2, an.b b2) {
        b2.a(al2.h, h2);
    }

    public r(ar[] arrar, j j2, com.applovin.exoplayer2.h.r r2, aa aa2, d d2, com.applovin.exoplayer2.a.a a2, boolean bl, av av2, long l2, long l3, com.applovin.exoplayer2.z z2, long l4, boolean bl2, com.applovin.exoplayer2.l.d d3, Looper looper, an an2, an.a a3) {
        com.applovin.exoplayer2.s s2;
        an.a a4;
        k k2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Init ");
        stringBuilder.append(Integer.toHexString((int)System.identityHashCode((Object)this)));
        stringBuilder.append(" [");
        stringBuilder.append("ExoPlayerLib/2.15.1");
        stringBuilder.append("] [");
        stringBuilder.append(ai.e);
        stringBuilder.append("]");
        q.b((String)"ExoPlayerImpl", (String)stringBuilder.toString());
        boolean bl3 = arrar.length > 0;
        com.applovin.exoplayer2.l.a.b(bl3);
        this.d = com.applovin.exoplayer2.l.a.b(arrar);
        this.e = com.applovin.exoplayer2.l.a.b(j2);
        this.n = r2;
        this.q = d2;
        this.o = a2;
        this.m = bl;
        this.A = av2;
        this.r = l2;
        this.s = l3;
        this.C = bl2;
        this.p = looper;
        this.t = d3;
        this.u = 0;
        Object object = an2 != null ? an2 : this;
        this.i = new p(looper, d3, new r$$ExternalSyntheticLambda12((an)object));
        this.j = new CopyOnWriteArraySet();
        this.l = new ArrayList();
        this.B = new z.a(0);
        this.b = k2 = new k(new at[arrar.length], new com.applovin.exoplayer2.j.d[arrar.length], null);
        this.k = new ba.a();
        this.c = a4 = new an.a.a().a(new int[]{1, 2, 12, 13, 14, 15, 16, 17, 18, 19}).a(28, j2.a()).a(a3).a();
        this.D = new an.a.a().a(a4).a(3).a(9).a();
        this.E = ac.a;
        this.F = ac.a;
        this.H = -1;
        this.f = d3.a(looper, null);
        r$$ExternalSyntheticLambda13 r$$ExternalSyntheticLambda13 = new r$$ExternalSyntheticLambda13(this);
        this.g = r$$ExternalSyntheticLambda13;
        this.G = al.a((k)k2);
        if (a2 != null) {
            a2.a((an)object, looper);
            this.a(a2);
            d2.a(new Handler(looper), a2);
        }
        this.h = s2 = new com.applovin.exoplayer2.s(arrar, j2, k2, aa2, d2, this.u, this.v, a2, av2, z2, l4, bl2, looper, d3, r$$ExternalSyntheticLambda13);
    }

    private int W() {
        if (this.G.a.d()) {
            return this.H;
        }
        return this.G.a.a((Object)this.G.b.a, (ba.a)this.k).c;
    }

    private void X() {
        an.a a2;
        an.a a3 = this.D;
        this.D = a2 = this.a(this.c);
        if (!a2.equals((Object)a3)) {
            this.i.a(13, new r$$ExternalSyntheticLambda6(this));
        }
    }

    private ba Y() {
        return new ap(this.l, this.B);
    }

    private long a(al al2) {
        if (al2.a.d()) {
            return h.b(this.J);
        }
        if (al2.b.a()) {
            return al2.s;
        }
        return this.a(al2.a, al2.b, al2.s);
    }

    private long a(ba ba2, p.a a2, long l2) {
        ba2.a(a2.a, this.k);
        return l2 + this.k.c();
    }

    private Pair<Boolean, Integer> a(al al2, al al3, boolean bl, int n2, boolean bl2) {
        Boolean bl3;
        Integer n3;
        block6 : {
            block10 : {
                int n4;
                block8 : {
                    block9 : {
                        block7 : {
                            ba ba2 = al3.a;
                            ba ba3 = al2.a;
                            boolean bl4 = ba3.d();
                            n3 = -1;
                            bl3 = false;
                            if (bl4 && ba2.d()) {
                                return new Pair((Object)bl3, (Object)n3);
                            }
                            boolean bl5 = ba3.d();
                            boolean bl6 = ba2.d();
                            n4 = 3;
                            if (bl5 != bl6) {
                                return new Pair((Object)true, (Object)n4);
                            }
                            if (ba2.a((int)ba2.a((Object)al3.b.a, (ba.a)this.k).c, (ba.c)this.a).b.equals(ba3.a((int)ba3.a((Object)al2.b.a, (ba.a)this.k).c, (ba.c)this.a).b)) break block6;
                            if (!bl || n2 != 0) break block7;
                            n4 = 1;
                            break block8;
                        }
                        if (!bl || n2 != 1) break block9;
                        n4 = 2;
                        break block8;
                    }
                    if (!bl2) break block10;
                }
                return new Pair((Object)true, (Object)n4);
            }
            throw new IllegalStateException();
        }
        if (bl && n2 == 0 && al3.b.d < al2.b.d) {
            return new Pair((Object)true, (Object)0);
        }
        return new Pair((Object)bl3, (Object)n3);
    }

    private Pair<Object, Long> a(ba ba2, int n2, long l2) {
        if (ba2.d()) {
            this.H = n2;
            if (l2 == -9223372036854775807L) {
                l2 = 0L;
            }
            this.J = l2;
            this.I = 0;
            return null;
        }
        if (n2 == -1 || n2 >= ba2.b()) {
            n2 = ba2.b(this.v);
            l2 = ba2.a(n2, this.a).a();
        }
        int n3 = n2;
        return ba2.a(this.a, this.k, n3, h.b(l2));
    }

    private Pair<Object, Long> a(ba ba2, ba ba3) {
        long l2 = this.N();
        boolean bl = ba2.d();
        int n2 = -1;
        if (!bl && !ba3.d()) {
            int n3 = this.G();
            Pair pair = ba2.a(this.a, this.k, n3, h.b(l2));
            Object object = ai.a(pair).first;
            if (ba3.c(object) != n2) {
                return pair;
            }
            Object object2 = com.applovin.exoplayer2.s.a(this.a, this.k, this.u, this.v, object, ba2, ba3);
            if (object2 != null) {
                ba3.a(object2, this.k);
                return this.a(ba3, this.k.c, ba3.a(this.k.c, this.a).a());
            }
            return this.a(ba3, n2, -9223372036854775807L);
        }
        boolean bl2 = !ba2.d() && ba3.d();
        if (!bl2) {
            n2 = this.W();
        }
        if (bl2) {
            l2 = -9223372036854775807L;
        }
        return this.a(ba3, n2, l2);
    }

    private al a(int n2, int n3) {
        boolean bl = n2 >= 0 && n3 >= n2 && n3 <= this.l.size();
        com.applovin.exoplayer2.l.a.a(bl);
        int n4 = this.G();
        ba ba2 = this.S();
        int n5 = this.l.size();
        this.w = 1 + this.w;
        this.b(n2, n3);
        ba ba3 = this.Y();
        al al2 = this.a(this.G, ba3, this.a(ba2, ba3));
        int n6 = al2.e;
        boolean bl2 = false;
        if (n6 != 1) {
            int n7 = al2.e;
            bl2 = false;
            if (n7 != 4) {
                bl2 = false;
                if (n2 < n3) {
                    bl2 = false;
                    if (n3 == n5) {
                        int n8 = al2.a.b();
                        bl2 = false;
                        if (n4 >= n8) {
                            bl2 = true;
                        }
                    }
                }
            }
        }
        if (bl2) {
            al2 = al2.a(4);
        }
        this.h.a(n2, n3, this.B);
        return al2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private al a(al al2, ba ba2, Pair<Object, Long> pair) {
        boolean bl = ba2.d() || pair != null;
        com.applovin.exoplayer2.l.a.a(bl);
        ba ba3 = al2.a;
        al al3 = al2.a(ba2);
        if (ba2.d()) {
            p.a a2 = al.a();
            long l2 = h.b(this.J);
            al al4 = al3.a(a2, l2, l2, l2, 0L, ad.a, this.b, s.g()).a(a2);
            al4.q = al4.s;
            return al4;
        }
        Object object = al3.b.a;
        boolean bl2 = true ^ object.equals(ai.a(pair).first);
        p.a a3 = bl2 ? new p.a(pair.first) : al3.b;
        p.a a4 = a3;
        long l3 = (Long)pair.second;
        long l4 = h.b(this.N());
        if (!ba3.d()) {
            l4 -= ba3.a(object, this.k).c();
        }
        if (!bl2 && l3 >= l4) {
            if (l3 == l4) {
                int n2 = ba2.c(al3.k.a);
                if (n2 == -1 || ba2.a((int)n2, (ba.a)this.k).c != ba2.a((Object)a4.a, (ba.a)this.k).c) {
                    ba2.a(a4.a, this.k);
                    long l5 = a4.a() ? this.k.b(a4.b, a4.c) : this.k.d;
                    al3 = al3.a(a4, al3.s, al3.s, al3.d, l5 - al3.s, al3.h, al3.i, al3.j).a(a4);
                    al3.q = l5;
                }
                do {
                    return al3;
                    break;
                } while (true);
            }
            com.applovin.exoplayer2.l.a.b(true ^ a4.a());
            long l6 = Math.max((long)0L, (long)(al3.r - (l3 - l4)));
            long l7 = al3.q;
            if (al3.k.equals(al3.b)) {
                l7 = l3 + l6;
            }
            al3 = al3.a(a4, l3, l3, l3, l6, al3.h, al3.i, al3.j);
            al3.q = l7;
            return al3;
        }
        com.applovin.exoplayer2.l.a.b(true ^ a4.a());
        ad ad2 = bl2 ? ad.a : al3.h;
        ad ad3 = ad2;
        k k2 = bl2 ? this.b : al3.i;
        k k3 = k2;
        List list = bl2 ? s.g() : al3.j;
        al al5 = al3.a(a4, l3, l3, l3, 0L, ad3, k3, list).a(a4);
        al5.q = l3;
        return al5;
    }

    private an.e a(int n2, al al2, int n3) {
        ab ab2;
        int n4;
        Object object;
        Object object2;
        int n5;
        long l2;
        long l3;
        ba.a a2 = new ba.a();
        if (!al2.a.d()) {
            Object object3 = al2.b.a;
            al2.a.a(object3, a2);
            int n6 = a2.c;
            int n7 = al2.a.c(object3);
            Object object4 = al2.a.a((int)n6, (ba.c)this.a).b;
            ab ab3 = this.a.d;
            n5 = n6;
            object = object3;
            n4 = n7;
            object2 = object4;
            ab2 = ab3;
        } else {
            n5 = n3;
            object2 = null;
            ab2 = null;
            object = null;
            n4 = -1;
        }
        if (n2 == 0) {
            l2 = a2.e + a2.d;
            if (al2.b.a()) {
                l2 = a2.b(al2.b.b, al2.b.c);
                l3 = r.b(al2);
            } else {
                if (al2.b.e != -1 && this.G.b.a()) {
                    l2 = r.b(this.G);
                }
                l3 = l2;
            }
        } else if (al2.b.a()) {
            l2 = al2.s;
            l3 = r.b(al2);
        } else {
            l2 = l3 = a2.e + al2.s;
        }
        an.e e2 = new an.e(object2, n5, ab2, object, n4, h.a(l2), h.a(l3), al2.b.b, al2.b.c);
        return e2;
    }

    private List<ah.c> a(int n2, List<com.applovin.exoplayer2.h.p> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            ah.c c2 = new ah.c((com.applovin.exoplayer2.h.p)list.get(i2), this.m);
            arrayList.add((Object)c2);
            this.l.add(i2 + n2, (Object)new a(c2.b, c2.a.f()));
        }
        this.B = this.B.a(n2, arrayList.size());
        return arrayList;
    }

    private static /* synthetic */ void a(int n2, an.e e2, an.e e3, an.b b2) {
        b2.e(n2);
        b2.a(e2, e3, n2);
    }

    private void a(al al2, int n2, int n3, boolean bl, boolean bl2, int n4, long l2, int n5) {
        al al3 = this.G;
        this.G = al2;
        Pair<Boolean, Integer> pair = this.a(al2, al3, bl2, n4, true ^ al3.a.equals((Object)al2.a));
        boolean bl3 = (Boolean)pair.first;
        int n6 = (Integer)pair.second;
        ac ac2 = this.E;
        ab ab2 = null;
        if (bl3) {
            boolean bl4 = al2.a.d();
            ab2 = null;
            if (!bl4) {
                int n7 = al2.a.a((Object)al2.b.a, (ba.a)this.k).c;
                ab2 = al2.a.a((int)n7, (ba.c)this.a).d;
            }
            ac2 = ab2 != null ? ab2.e : ac.a;
        }
        if (!al3.j.equals((Object)al2.j)) {
            ac2 = ac2.a().a(al2.j).a();
        }
        boolean bl5 = true ^ ac2.equals((Object)this.E);
        this.E = ac2;
        if (!al3.a.equals((Object)al2.a)) {
            this.i.a(0, new r$$ExternalSyntheticLambda3(al2, n2));
        }
        if (bl2) {
            an.e e2 = this.a(n4, al3, n5);
            an.e e3 = this.c(l2);
            this.i.a(11, new r$$ExternalSyntheticLambda11(n4, e2, e3));
        }
        if (bl3) {
            this.i.a(1, new r$$ExternalSyntheticLambda15(ab2, n6));
        }
        if (al3.f != al2.f) {
            this.i.a(10, new r$$ExternalSyntheticLambda2(al2));
            if (al2.f != null) {
                this.i.a(10, new r$$ExternalSyntheticLambda20(al2));
            }
        }
        if (al3.i != al2.i) {
            this.e.a(al2.i.d);
            com.applovin.exoplayer2.j.h h2 = new com.applovin.exoplayer2.j.h((g[])al2.i.c);
            this.i.a(2, new r$$ExternalSyntheticLambda5(al2, h2));
        }
        if (bl5) {
            ac ac3 = this.E;
            this.i.a(14, new r$$ExternalSyntheticLambda16(ac3));
        }
        if (al3.g != al2.g) {
            this.i.a(3, new r$$ExternalSyntheticLambda1(al2));
        }
        if (al3.e != al2.e || al3.l != al2.l) {
            this.i.a(-1, new r$$ExternalSyntheticLambda19(al2));
        }
        if (al3.e != al2.e) {
            this.i.a(4, new r$$ExternalSyntheticLambda17(al2));
        }
        if (al3.l != al2.l) {
            this.i.a(5, new r$$ExternalSyntheticLambda4(al2, n3));
        }
        if (al3.m != al2.m) {
            this.i.a(6, new r$$ExternalSyntheticLambda21(al2));
        }
        if (r.c(al3) != r.c(al2)) {
            this.i.a(7, new r$$ExternalSyntheticLambda18(al2));
        }
        if (!al3.n.equals((Object)al2.n)) {
            this.i.a(12, new r$$ExternalSyntheticLambda22(al2));
        }
        if (bl) {
            this.i.a(-1, r$$ExternalSyntheticLambda10.INSTANCE);
        }
        this.X();
        this.i.a();
        if (al3.o != al2.o) {
            Iterator iterator = this.j.iterator();
            while (iterator.hasNext()) {
                ((q.a)iterator.next()).a(al2.o);
            }
        }
        if (al3.p != al2.p) {
            Iterator iterator = this.j.iterator();
            while (iterator.hasNext()) {
                ((q.a)iterator.next()).b(al2.p);
            }
        }
    }

    private void a(s.d d2) {
        this.w -= d2.b;
        boolean bl = d2.c;
        boolean bl2 = true;
        if (bl) {
            this.x = d2.d;
            this.y = bl2;
        }
        if (d2.e) {
            this.z = d2.f;
        }
        if (this.w == 0) {
            long l2;
            boolean bl3;
            ba ba2 = d2.a.a;
            if (!this.G.a.d() && ba2.d()) {
                this.H = -1;
                this.J = 0L;
                this.I = 0;
            }
            if (!ba2.d()) {
                List list = ((ap)ba2).a();
                boolean bl4 = list.size() == this.l.size();
                com.applovin.exoplayer2.l.a.b(bl4);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    ((a)this.l.get(i2)).b = (ba)list.get(i2);
                }
            }
            long l3 = -9223372036854775807L;
            if (this.y) {
                if (d2.a.b.equals(this.G.b) && d2.a.d == this.G.s) {
                    bl2 = false;
                }
                if (bl2) {
                    l3 = !ba2.d() && !d2.a.b.a() ? this.a(ba2, d2.a.b, d2.a.d) : d2.a.d;
                }
                l2 = l3;
                bl3 = bl2;
            } else {
                l2 = l3;
                bl3 = false;
            }
            this.y = false;
            this.a(d2.a, 1, this.z, false, bl3, this.x, l2, -1);
        }
    }

    private void a(List<com.applovin.exoplayer2.h.p> list, int n2, long l2, boolean bl) {
        long l3;
        int n3;
        int n4 = this.W();
        long l4 = this.I();
        int n5 = this.w;
        int n6 = 1;
        this.w = n5 + n6;
        if (!this.l.isEmpty()) {
            this.b(0, this.l.size());
        }
        List<ah.c> list2 = this.a(0, list);
        ba ba2 = this.Y();
        if (!ba2.d() && n2 >= ba2.b()) {
            throw new y(ba2, n2, l2);
        }
        if (bl) {
            int n7 = ba2.b(this.v);
            l3 = -9223372036854775807L;
            n3 = n7;
        } else if (n2 == -1) {
            n3 = n4;
            l3 = l4;
        } else {
            n3 = n2;
            l3 = l2;
        }
        al al2 = this.a(this.G, ba2, this.a(ba2, n3, l3));
        int n8 = al2.e;
        if (n3 != -1 && al2.e != n6) {
            n8 = !ba2.d() && n3 < ba2.b() ? 2 : 4;
        }
        al al3 = al2.a(n8);
        this.h.a(list2, n3, h.b(l3), this.B);
        if (this.G.b.a.equals(al3.b.a) || this.G.a.d()) {
            n6 = 0;
        }
        this.a(al3, 0, 1, false, (boolean)n6, 4, this.a(al3), -1);
    }

    private static long b(al al2) {
        ba.c c2 = new ba.c();
        ba.a a2 = new ba.a();
        al2.a.a(al2.b.a, a2);
        if (al2.c == -9223372036854775807L) {
            return al2.a.a(a2.c, c2).b();
        }
        return a2.c() + al2.c;
    }

    private void b(int n2, int n3) {
        for (int i2 = n3 - 1; i2 >= n2; --i2) {
            this.l.remove(i2);
        }
        this.B = this.B.b(n2, n3);
    }

    private /* synthetic */ void b(s.d d2) {
        this.f.a(new r$$ExternalSyntheticLambda14(this, d2));
    }

    private an.e c(long l2) {
        ab ab2;
        Object object;
        int n2;
        int n3 = this.G();
        boolean bl = this.G.a.d();
        Object object2 = null;
        if (!bl) {
            Object object3 = this.G.b.a;
            this.G.a.a(object3, this.k);
            int n4 = this.G.a.c(object3);
            Object object4 = this.G.a.a((int)n3, (ba.c)this.a).b;
            ab ab3 = this.a.d;
            n2 = n4;
            object2 = object4;
            ab2 = ab3;
            object = object3;
        } else {
            ab2 = null;
            object = null;
            n2 = -1;
        }
        long l3 = h.a(l2);
        long l4 = this.G.b.a() ? h.a(r.b(this.G)) : l3;
        an.e e2 = new an.e(object2, n3, ab2, object, n2, l3, l4, this.G.b.b, this.G.b.c);
        return e2;
    }

    private /* synthetic */ void c(an.b b2) {
        b2.a(this.D);
    }

    private /* synthetic */ void c(s.d d2) {
        this.a(d2);
    }

    private static boolean c(al al2) {
        return al2.e == 3 && al2.l && al2.m == 0;
    }

    private /* synthetic */ void d(an.b b2) {
        b2.a(this.E);
    }

    private static /* synthetic */ void f(al al2, an.b b2) {
        b2.c(al2.g);
        b2.b_(al2.g);
    }

    public long A() {
        return this.r;
    }

    public long B() {
        return this.s;
    }

    public long C() {
        return 3000L;
    }

    public am D() {
        return this.G.n;
    }

    public void E() {
        al al2;
        al al3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Release ");
        stringBuilder.append(Integer.toHexString((int)System.identityHashCode((Object)this)));
        stringBuilder.append(" [");
        stringBuilder.append("ExoPlayerLib/2.15.1");
        stringBuilder.append("] [");
        stringBuilder.append(ai.e);
        stringBuilder.append("] [");
        stringBuilder.append(t.a());
        stringBuilder.append("]");
        q.b((String)"ExoPlayerImpl", (String)stringBuilder.toString());
        if (!this.h.c()) {
            this.i.b(10, r$$ExternalSyntheticLambda9.INSTANCE);
        }
        this.i.b();
        this.f.a((Object)null);
        com.applovin.exoplayer2.a.a a2 = this.o;
        if (a2 != null) {
            this.q.a(a2);
        }
        this.G = al3 = this.G.a(1);
        this.G = al2 = al3.a(al3.b);
        al2.q = al2.s;
        this.G.r = 0L;
    }

    public int F() {
        if (this.G.a.d()) {
            return this.I;
        }
        return this.G.a.c(this.G.b.a);
    }

    public int G() {
        int n2 = this.W();
        if (n2 == -1) {
            n2 = 0;
        }
        return n2;
    }

    public long H() {
        if (this.K()) {
            p.a a2 = this.G.b;
            this.G.a.a(a2.a, this.k);
            return h.a(this.k.b(a2.b, a2.c));
        }
        return this.p();
    }

    public long I() {
        return h.a(this.a(this.G));
    }

    public long J() {
        return h.a(this.G.r);
    }

    public boolean K() {
        return this.G.b.a();
    }

    public int L() {
        if (this.K()) {
            return this.G.b.b;
        }
        return -1;
    }

    public int M() {
        if (this.K()) {
            return this.G.b.c;
        }
        return -1;
    }

    public long N() {
        if (this.K()) {
            this.G.a.a(this.G.b.a, this.k);
            if (this.G.c == -9223372036854775807L) {
                return this.G.a.a(this.G(), this.a).a();
            }
            return this.k.b() + h.a(this.G.c);
        }
        return this.I();
    }

    public long O() {
        if (this.G.a.d()) {
            return this.J;
        }
        if (this.G.k.d != this.G.b.d) {
            return this.G.a.a(this.G(), this.a).c();
        }
        long l2 = this.G.q;
        if (this.G.k.a()) {
            ba.a a2 = this.G.a.a(this.G.k.a, this.k);
            long l3 = a2.a(this.G.k.b);
            l2 = l3 == Long.MIN_VALUE ? a2.d : l3;
        }
        return h.a(this.a(this.G.a, this.G.k, l2));
    }

    public ad P() {
        return this.G.h;
    }

    public com.applovin.exoplayer2.j.h Q() {
        return new com.applovin.exoplayer2.j.h((g[])this.G.i.c);
    }

    public ac R() {
        return this.E;
    }

    public ba S() {
        return this.G.a;
    }

    public com.applovin.exoplayer2.m.o T() {
        return com.applovin.exoplayer2.m.o.a;
    }

    public s<com.applovin.exoplayer2.i.a> U() {
        return s.g();
    }

    public /* synthetic */ List V() {
        return this.U();
    }

    public ao a(ao.b b2) {
        ao ao2 = new ao((ao.a)this.h, b2, this.G.a, this.G(), this.t, this.h.d());
        return ao2;
    }

    public void a(int n2, long l2) {
        ba ba2 = this.G.a;
        if (n2 >= 0 && (ba2.d() || n2 < ba2.b())) {
            int n3 = this.w;
            int n4 = 1;
            this.w = n3 + n4;
            if (this.K()) {
                q.c((String)"ExoPlayerImpl", (String)"seekTo ignored because an ad is playing");
                s.d d2 = new s.d(this.G);
                d2.a(n4);
                this.g.onPlaybackInfoUpdate(d2);
                return;
            }
            if (this.t() != n4) {
                n4 = 2;
            }
            int n5 = this.G();
            al al2 = this.a(this.G.a(n4), ba2, this.a(ba2, n2, l2));
            this.h.a(ba2, n2, h.b(l2));
            this.a(al2, 0, 1, true, true, 1, this.a(al2), n5);
            return;
        }
        throw new y(ba2, n2, l2);
    }

    public void a(SurfaceView surfaceView) {
    }

    public void a(TextureView textureView) {
    }

    public void a(an.b b2) {
        this.i.a(b2);
    }

    public void a(an.d d2) {
        this.a((an.b)d2);
    }

    public void a(com.applovin.exoplayer2.g.a a2) {
        ac ac2 = this.E.a().a(a2).a();
        if (ac2.equals((Object)this.E)) {
            return;
        }
        this.E = ac2;
        this.i.b(14, new r$$ExternalSyntheticLambda7(this));
    }

    public void a(com.applovin.exoplayer2.h.p p2) {
        this.a((List<com.applovin.exoplayer2.h.p>)Collections.singletonList((Object)p2));
    }

    public void a(q.a a2) {
        this.j.add((Object)a2);
    }

    public void a(List<com.applovin.exoplayer2.h.p> list) {
        this.a(list, true);
    }

    public void a(List<com.applovin.exoplayer2.h.p> list, boolean bl) {
        this.a(list, -1, -9223372036854775807L, bl);
    }

    public void a(boolean bl) {
        this.a(bl, 0, 1);
    }

    public void a(boolean bl, int n2, int n3) {
        if (this.G.l == bl && this.G.m == n2) {
            return;
        }
        this.w = 1 + this.w;
        al al2 = this.G.a(bl, n2);
        this.h.a(bl, n2);
        this.a(al2, 0, n3, false, false, 5, -9223372036854775807L, -1);
    }

    public void a(boolean bl, com.applovin.exoplayer2.p p2) {
        al al2;
        if (bl) {
            al2 = this.a(0, this.l.size()).a(null);
        } else {
            al al3 = this.G;
            al2 = al3.a(al3.b);
            al2.q = al2.s;
            al2.r = 0L;
        }
        al al4 = al2.a(1);
        if (p2 != null) {
            al4 = al4.a(p2);
        }
        al al5 = al4;
        this.w = 1 + this.w;
        this.h.b();
        boolean bl2 = al5.a.d() && !this.G.a.d();
        this.a(al5, 0, 1, false, bl2, 4, this.a(al5), -1);
    }

    public void b(long l2) {
        this.h.a(l2);
    }

    public void b(SurfaceView surfaceView) {
    }

    public void b(TextureView textureView) {
    }

    public void b(an.b b2) {
        this.i.b(b2);
    }

    public void b(an.d d2) {
        this.b((an.b)d2);
    }

    public void b(boolean bl) {
        if (this.v != bl) {
            this.v = bl;
            this.h.a(bl);
            this.i.a(9, new r$$ExternalSyntheticLambda8(bl));
            this.X();
            this.i.a();
        }
    }

    public void c(int n2) {
        if (this.u != n2) {
            this.u = n2;
            this.h.a(n2);
            this.i.a(8, new r$$ExternalSyntheticLambda0(n2));
            this.X();
            this.i.a();
        }
    }

    public /* synthetic */ ak e() {
        return this.v();
    }

    public boolean q() {
        return this.G.p;
    }

    public Looper r() {
        return this.p;
    }

    public an.a s() {
        return this.D;
    }

    public int t() {
        return this.G.e;
    }

    public int u() {
        return this.G.m;
    }

    public com.applovin.exoplayer2.p v() {
        return this.G.f;
    }

    public void w() {
        if (this.G.e != 1) {
            return;
        }
        al al2 = this.G.a(null);
        int n2 = al2.a.d() ? 4 : 2;
        al al3 = al2.a(n2);
        this.w = 1 + this.w;
        this.h.a();
        this.a(al3, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public boolean x() {
        return this.G.l;
    }

    public int y() {
        return this.u;
    }

    public boolean z() {
        return this.v;
    }

    private static final class a
    implements ag {
        private final Object a;
        private ba b;

        public a(Object object, ba ba2) {
            this.a = object;
            this.b = ba2;
        }

        public Object a() {
            return this.a;
        }

        public ba b() {
            return this.b;
        }
    }

}

