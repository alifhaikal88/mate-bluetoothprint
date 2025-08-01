/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.d.g$-CC
 *  com.applovin.exoplayer2.d.g$a
 *  com.applovin.exoplayer2.h.e$
 *  com.applovin.exoplayer2.h.e$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.h.q
 *  com.applovin.exoplayer2.h.q$a
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.v
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 */
package com.applovin.exoplayer2.h;

import android.os.Handler;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.e$;
import com.applovin.exoplayer2.h.j;
import com.applovin.exoplayer2.h.m;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public abstract class e<T>
extends com.applovin.exoplayer2.h.a {
    private final HashMap<T, b<T>> a = new HashMap();
    private Handler b;
    private aa c;

    public static /* synthetic */ void $r8$lambda$bgejNvT4KPDrTGfUMDilxy6L57I(e e2, Object object, p p2, ba ba2) {
        e2.b(object, p2, ba2);
    }

    protected e() {
    }

    private /* synthetic */ void b(Object object, p p2, ba ba2) {
        this.a(object, p2, ba2);
    }

    protected int a(T t2, int n2) {
        return n2;
    }

    protected long a(T t2, long l2) {
        return l2;
    }

    protected p.a a(T t2, p.a a2) {
        return a2;
    }

    @Override
    protected void a() {
        for (b b2 : this.a.values()) {
            b2.a.a(b2.b);
        }
    }

    @Override
    protected void a(aa aa2) {
        this.c = aa2;
        this.b = ai.a();
    }

    protected final void a(T t2, p p2) {
        com.applovin.exoplayer2.l.a.a((boolean)(true ^ this.a.containsKey(t2)));
        $ExternalSyntheticLambda0 externalSyntheticLambda0 = new $ExternalSyntheticLambda0(this, t2);
        a a2 = new a(t2);
        this.a.put(t2, (Object)new b(p2, (p.b)externalSyntheticLambda0, a2));
        p2.a((Handler)com.applovin.exoplayer2.l.a.b((Object)this.b), a2);
        p2.a((Handler)com.applovin.exoplayer2.l.a.b((Object)this.b), a2);
        p2.a((p.b)externalSyntheticLambda0, this.c);
        if (!this.d()) {
            p2.b((p.b)externalSyntheticLambda0);
        }
    }

    protected abstract void a(T var1, p var2, ba var3);

    @Override
    protected void b() {
        for (b b2 : this.a.values()) {
            b2.a.b(b2.b);
        }
    }

    @Override
    protected void c() {
        for (b b2 : this.a.values()) {
            b2.a.c(b2.b);
            b2.a.a((q)b2.c);
            b2.a.a((g)b2.c);
        }
        this.a.clear();
    }

    @Override
    public void e() throws IOException {
        Iterator iterator = this.a.values().iterator();
        while (iterator.hasNext()) {
            ((b)iterator.next()).a.e();
        }
    }

    private final class a
    implements g,
    q {
        private final T b;
        private q.a c;
        private g.a d;

        public a(T t2) {
            this.c = e.this.a((p.a)null);
            this.d = e.this.b((p.a)null);
            this.b = t2;
        }

        private m a(m m2) {
            long l2 = e.this.a(this.b, m2.f);
            long l3 = e.this.a(this.b, m2.g);
            if (l2 == m2.f && l3 == m2.g) {
                return m2;
            }
            m m3 = new m(m2.a, m2.b, m2.c, m2.d, m2.e, l2, l3);
            return m3;
        }

        private boolean f(int n2, p.a a2) {
            int n3;
            p.a a3;
            if (a2 != null) {
                a3 = e.this.a(this.b, a2);
                if (a3 == null) {
                    return false;
                }
            } else {
                a3 = null;
            }
            if (this.c.a != (n3 = e.this.a(this.b, n2)) || !ai.a((Object)this.c.b, (Object)a3)) {
                this.c = e.this.a(n3, a3, 0L);
            }
            if (this.d.a != n3 || !ai.a((Object)this.d.b, (Object)a3)) {
                this.d = e.this.a(n3, a3);
            }
            return true;
        }

        public void a(int n2, p.a a2) {
            if (this.f(n2, a2)) {
                this.d.a();
            }
        }

        public void a(int n2, p.a a2, int n3) {
            if (this.f(n2, a2)) {
                this.d.a(n3);
            }
        }

        public void a(int n2, p.a a2, j j2, m m2) {
            if (this.f(n2, a2)) {
                this.c.a(j2, this.a(m2));
            }
        }

        public void a(int n2, p.a a2, j j2, m m2, IOException iOException, boolean bl) {
            if (this.f(n2, a2)) {
                this.c.a(j2, this.a(m2), iOException, bl);
            }
        }

        public void a(int n2, p.a a2, m m2) {
            if (this.f(n2, a2)) {
                this.c.a(this.a(m2));
            }
        }

        public void a(int n2, p.a a2, Exception exception) {
            if (this.f(n2, a2)) {
                this.d.a(exception);
            }
        }

        public void b(int n2, p.a a2) {
            if (this.f(n2, a2)) {
                this.d.b();
            }
        }

        public void b(int n2, p.a a2, j j2, m m2) {
            if (this.f(n2, a2)) {
                this.c.b(j2, this.a(m2));
            }
        }

        public void c(int n2, p.a a2) {
            if (this.f(n2, a2)) {
                this.d.c();
            }
        }

        public void c(int n2, p.a a2, j j2, m m2) {
            if (this.f(n2, a2)) {
                this.c.c(j2, this.a(m2));
            }
        }

        public void d(int n2, p.a a2) {
            if (this.f(n2, a2)) {
                this.d.d();
            }
        }

        public /* synthetic */ void e(int n2, p.a a2) {
            g.-CC.$default$e((g)this, (int)n2, (p.a)a2);
        }
    }

    private static final class b<T> {
        public final p a;
        public final p.b b;
        public final e<T> c;

        public b(p p2, p.b b2, e<T> e2) {
            this.a = p2;
            this.b = b2;
            this.c = e2;
        }
    }

}

