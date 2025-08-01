/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$b
 *  com.applovin.exoplayer2.ab$f
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  com.applovin.exoplayer2.d.d
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.d.g$a
 *  com.applovin.exoplayer2.d.h
 *  com.applovin.exoplayer2.d.i
 *  com.applovin.exoplayer2.e.f
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.h.aa
 *  com.applovin.exoplayer2.h.q
 *  com.applovin.exoplayer2.h.q$a
 *  com.applovin.exoplayer2.h.u$a$
 *  com.applovin.exoplayer2.h.u$a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.i$a
 *  com.applovin.exoplayer2.k.r
 *  com.applovin.exoplayer2.k.v
 *  com.applovin.exoplayer2.l.a
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.d.d;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.e.f;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.h.aa;
import com.applovin.exoplayer2.h.c;
import com.applovin.exoplayer2.h.h;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.h.r;
import com.applovin.exoplayer2.h.s;
import com.applovin.exoplayer2.h.t;
import com.applovin.exoplayer2.h.u$a$;
import com.applovin.exoplayer2.k.b;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.v;

public final class u
extends com.applovin.exoplayer2.h.a
implements t.b {
    private final ab a;
    private final ab.f b;
    private final i.a c;
    private final s.a d;
    private final com.applovin.exoplayer2.d.h e;
    private final v f;
    private final int g;
    private boolean h;
    private long i;
    private boolean j;
    private boolean k;
    private com.applovin.exoplayer2.k.aa l;

    private u(ab ab2, i.a a2, s.a a3, com.applovin.exoplayer2.d.h h2, v v2, int n2) {
        this.b = (ab.f)com.applovin.exoplayer2.l.a.b((Object)ab2.c);
        this.a = ab2;
        this.c = a2;
        this.d = a3;
        this.e = h2;
        this.f = v2;
        this.g = n2;
        this.h = true;
        this.i = -9223372036854775807L;
    }

    private void f() {
        long l2 = this.i;
        boolean bl = this.j;
        boolean bl2 = this.k;
        ab ab2 = this.a;
        Object object = new aa(l2, bl, false, bl2, null, ab2);
        if (this.h) {
            object = new h((ba)object){

                @Override
                public ba.a a(int n2, ba.a a2, boolean bl) {
                    super.a(n2, a2, bl);
                    a2.f = true;
                    return a2;
                }

                @Override
                public ba.c a(int n2, ba.c c2, long l2) {
                    super.a(n2, c2, l2);
                    c2.m = true;
                    return c2;
                }
            };
        }
        this.a((ba)object);
    }

    @Override
    public void a(long l2, boolean bl, boolean bl2) {
        if (l2 == -9223372036854775807L) {
            l2 = this.i;
        }
        if (!this.h && this.i == l2 && this.j == bl && this.k == bl2) {
            return;
        }
        this.i = l2;
        this.j = bl;
        this.k = bl2;
        this.h = false;
        this.f();
    }

    @Override
    public void a(n n2) {
        ((t)n2).g();
    }

    @Override
    protected void a(com.applovin.exoplayer2.k.aa aa2) {
        this.l = aa2;
        this.e.a();
        this.f();
    }

    @Override
    public n b(p.a a2, b b2, long l2) {
        i i2 = this.c.a();
        com.applovin.exoplayer2.k.aa aa2 = this.l;
        if (aa2 != null) {
            i2.a(aa2);
        }
        t t2 = new t(this.b.a, i2, this.d.createProgressiveMediaExtractor(), this.e, this.b(a2), this.f, this.a(a2), this, b2, this.b.f, this.g);
        return t2;
    }

    @Override
    protected void c() {
        this.e.b();
    }

    @Override
    public void e() {
    }

    @Override
    public ab g() {
        return this.a;
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class a
    implements r {
        private final i.a a;
        private s.a b;
        private com.applovin.exoplayer2.d.i c;
        private v d;
        private int e;
        private String f;
        private Object g;

        public static /* synthetic */ s $r8$lambda$IcU8yUaBlsCFGEOA-6OLiscgnnc(l l2) {
            return a.a(l2);
        }

        public a(i.a a2) {
            this(a2, (l)new f());
        }

        public a(i.a a2, l l2) {
            this(a2, (s.a)new a$$ExternalSyntheticLambda0(l2));
        }

        public a(i.a a2, s.a a3) {
            this.a = a2;
            this.b = a3;
            this.c = new d();
            this.d = new com.applovin.exoplayer2.k.r();
            this.e = 1048576;
        }

        private static /* synthetic */ s a(l l2) {
            return new c(l2);
        }

        public u a(ab ab2) {
            com.applovin.exoplayer2.l.a.b((Object)ab2.c);
            Object object = ab2.c.h;
            boolean bl = true;
            boolean bl2 = object == null && this.g != null;
            if (ab2.c.f != null || this.f == null) {
                bl = false;
            }
            if (bl2 && bl) {
                ab2 = ab2.a().a(this.g).b(this.f).a();
            } else if (bl2) {
                ab2 = ab2.a().a(this.g).a();
            } else if (bl) {
                ab2 = ab2.a().b(this.f).a();
            }
            ab ab3 = ab2;
            u u2 = new u(ab3, this.a, this.b, this.c.a(ab3), this.d, this.e);
            return u2;
        }
    }

}

