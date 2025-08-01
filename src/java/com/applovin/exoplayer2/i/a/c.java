/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.f
 *  com.applovin.exoplayer2.c.i
 *  com.applovin.exoplayer2.c.i$a
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.util.ArrayDeque
 *  java.util.PriorityQueue
 */
package com.applovin.exoplayer2.i.a;

import com.applovin.exoplayer2.c.i;
import com.applovin.exoplayer2.i.a.c$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.g;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.ai;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

abstract class c
implements g {
    private final ArrayDeque<a> a = new ArrayDeque();
    private final ArrayDeque<k> b;
    private final PriorityQueue<a> c;
    private a d;
    private long e;
    private long f;

    public c() {
        int n2 = 0;
        for (int i2 = 0; i2 < 10; ++i2) {
            this.a.add((Object)new a());
        }
        this.b = new ArrayDeque();
        while (n2 < 2) {
            this.b.add((Object)new b(new c$$ExternalSyntheticLambda0(this)));
            ++n2;
        }
        this.c = new PriorityQueue();
    }

    private void a(a a2) {
        a2.a();
        this.a.add((Object)a2);
    }

    public /* synthetic */ Object a() throws com.applovin.exoplayer2.c.f {
        return this.h();
    }

    @Override
    public void a(long l2) {
        this.e = l2;
    }

    protected abstract void a(j var1);

    protected void a(k k2) {
        k2.a();
        this.b.add((Object)k2);
    }

    public /* synthetic */ void a(Object object) throws com.applovin.exoplayer2.c.f {
        this.b((j)((Object)object));
    }

    public /* synthetic */ Object b() throws com.applovin.exoplayer2.c.f {
        return this.e();
    }

    public void b(j j2) throws h {
        boolean bl = j2 == this.d;
        com.applovin.exoplayer2.l.a.a(bl);
        a a2 = (a)j2;
        if (a2.b()) {
            this.a(a2);
        } else {
            long l2 = this.f;
            this.f = 1L + l2;
            a2.g = l2;
            this.c.add((Object)((Object)a2));
        }
        this.d = null;
    }

    public void c() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            this.a(ai.a((a)((Object)this.c.poll())));
        }
        a a2 = this.d;
        if (a2 != null) {
            this.a(a2);
            this.d = null;
        }
    }

    public void d() {
    }

    public k e() throws h {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ai.a((a)this.c.peek()).d <= this.e) {
            a a2 = ai.a((a)((Object)this.c.poll()));
            if (a2.c()) {
                k k2 = ai.a((k)this.b.pollFirst());
                k2.b(4);
                this.a(a2);
                return k2;
            }
            this.a((j)a2);
            if (this.f()) {
                f f2 = this.g();
                k k3 = ai.a((k)this.b.pollFirst());
                k3.a(a2.d, f2, Long.MAX_VALUE);
                this.a(a2);
                return k3;
            }
            this.a(a2);
        }
        return null;
    }

    protected abstract boolean f();

    protected abstract f g();

    public j h() throws h {
        a a2;
        boolean bl = this.d == null;
        com.applovin.exoplayer2.l.a.b(bl);
        if (this.a.isEmpty()) {
            return null;
        }
        this.d = a2 = (a)((Object)this.a.pollFirst());
        return a2;
    }

    protected final k j() {
        return (k)this.b.pollFirst();
    }

    protected final long k() {
        return this.e;
    }

    private static final class a
    extends j
    implements Comparable<a> {
        private long g;

        private a() {
        }

        public int a(a a2) {
            if (this.c() != a2.c()) {
                if (this.c()) {
                    return 1;
                }
                return -1;
            }
            long l2 = this.d - a2.d;
            if (l2 == 0L && (l2 = this.g - a2.g) == 0L) {
                return 0;
            }
            if (l2 > 0L) {
                return 1;
            }
            return -1;
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((a)((Object)object));
        }
    }

    private static final class b
    extends k {
        private i.a<b> c;

        public b(i.a<b> a2) {
            this.c = a2;
        }

        public final void f() {
            this.c.releaseOutputBuffer((i)this);
        }
    }

}

