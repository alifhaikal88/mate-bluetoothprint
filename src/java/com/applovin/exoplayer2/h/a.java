/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.d.g$a
 *  com.applovin.exoplayer2.h.p$-CC
 *  com.applovin.exoplayer2.h.q
 *  com.applovin.exoplayer2.h.q$a
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.l.a
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.HashSet
 *  java.util.Iterator
 */
package com.applovin.exoplayer2.h;

import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.k.aa;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public abstract class a
implements p {
    private final ArrayList<p.b> a = new ArrayList(1);
    private final HashSet<p.b> b = new HashSet(1);
    private final q.a c = new q.a();
    private final g.a d = new g.a();
    private Looper e;
    private ba f;

    protected final g.a a(int n2, p.a a2) {
        return this.d.a(n2, a2);
    }

    protected final q.a a(int n2, p.a a2, long l2) {
        return this.c.a(n2, a2, l2);
    }

    protected final q.a a(p.a a2) {
        return this.c.a(0, a2, 0L);
    }

    protected void a() {
    }

    @Override
    public final void a(Handler handler, g g2) {
        com.applovin.exoplayer2.l.a.b((Object)handler);
        com.applovin.exoplayer2.l.a.b((Object)g2);
        this.d.a(handler, g2);
    }

    @Override
    public final void a(Handler handler, q q2) {
        com.applovin.exoplayer2.l.a.b((Object)handler);
        com.applovin.exoplayer2.l.a.b((Object)q2);
        this.c.a(handler, q2);
    }

    protected final void a(ba ba2) {
        this.f = ba2;
        Iterator iterator = this.a.iterator();
        while (iterator.hasNext()) {
            ((p.b)iterator.next()).onSourceInfoRefreshed(this, ba2);
        }
    }

    @Override
    public final void a(g g2) {
        this.d.a(g2);
    }

    @Override
    public final void a(p.b b2) {
        com.applovin.exoplayer2.l.a.b((Object)this.e);
        boolean bl = this.b.isEmpty();
        this.b.add((Object)b2);
        if (bl) {
            this.a();
        }
    }

    @Override
    public final void a(p.b b2, aa aa2) {
        Looper looper = Looper.myLooper();
        Looper looper2 = this.e;
        boolean bl = looper2 == null || looper2 == looper;
        com.applovin.exoplayer2.l.a.a((boolean)bl);
        ba ba2 = this.f;
        this.a.add((Object)b2);
        if (this.e == null) {
            this.e = looper;
            this.b.add((Object)b2);
            this.a(aa2);
            return;
        }
        if (ba2 != null) {
            this.a(b2);
            b2.onSourceInfoRefreshed(this, ba2);
        }
    }

    @Override
    public final void a(q q2) {
        this.c.a(q2);
    }

    protected abstract void a(aa var1);

    protected final g.a b(p.a a2) {
        return this.d.a(0, a2);
    }

    protected void b() {
    }

    @Override
    public final void b(p.b b2) {
        boolean bl = true ^ this.b.isEmpty();
        this.b.remove((Object)b2);
        if (bl && this.b.isEmpty()) {
            this.b();
        }
    }

    protected abstract void c();

    @Override
    public final void c(p.b b2) {
        this.a.remove((Object)b2);
        if (this.a.isEmpty()) {
            this.e = null;
            this.f = null;
            this.b.clear();
            this.c();
            return;
        }
        this.b(b2);
    }

    protected final boolean d() {
        return true ^ this.b.isEmpty();
    }

    @Override
    public /* synthetic */ ba h() {
        return p.-CC.$default$h((p)this);
    }

    @Override
    public /* synthetic */ boolean i() {
        return p.-CC.$default$i((p)this);
    }
}

