/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.d
 *  com.applovin.exoplayer2.c.f
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.c.i
 *  com.applovin.exoplayer2.l.a
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayDeque
 */
package com.applovin.exoplayer2.c;

import com.applovin.exoplayer2.c.d;
import com.applovin.exoplayer2.c.f;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.c.i;
import com.applovin.exoplayer2.l.a;
import java.util.ArrayDeque;

public abstract class j<I extends g, O extends i, E extends f>
implements d<I, O, E> {
    private final Thread a;
    private final Object b = new Object();
    private final ArrayDeque<I> c = new ArrayDeque();
    private final ArrayDeque<O> d = new ArrayDeque();
    private final I[] e;
    private final O[] f;
    private int g;
    private int h;
    private I i;
    private E j;
    private boolean k;
    private boolean l;
    private int m;

    protected j(I[] arrI, O[] arrO) {
        Thread thread;
        this.e = arrI;
        this.g = arrI.length;
        int n2 = 0;
        for (int i2 = 0; i2 < this.g; ++i2) {
            this.e[i2] = this.g();
        }
        this.f = arrO;
        this.h = arrO.length;
        while (n2 < this.h) {
            this.f[n2] = this.h();
            ++n2;
        }
        this.a = thread = new Thread("ExoPlayer:SimpleDecoder"){

            public void run() {
                j.this.k();
            }
        };
        thread.start();
    }

    private void b(I i2) {
        i2.a();
        I[] arrI = this.e;
        int n2 = this.g;
        this.g = n2 + 1;
        arrI[n2] = i2;
    }

    private void b(O o2) {
        o2.a();
        O[] arrO = this.f;
        int n2 = this.h;
        this.h = n2 + 1;
        arrO[n2] = o2;
    }

    private void i() throws f {
        E e2 = this.j;
        if (e2 == null) {
            return;
        }
        throw e2;
    }

    private void j() {
        if (this.m()) {
            this.b.notify();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k() {
        try {
            do {
                boolean bl = this.l();
                if (!bl) return;
            } while (true);
        }
        catch (InterruptedException interruptedException) {
            IllegalStateException illegalStateException = new IllegalStateException((Throwable)interruptedException);
            throw illegalStateException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private boolean l() throws InterruptedException {
        int n2;
        Object object2;
        Object object;
        Object object3 = object2 = this.b;
        // MONITORENTER : object3
        while (!this.l && !this.m()) {
            this.b.wait();
        }
        if (this.l) {
            // MONITOREXIT : object3
            return false;
        }
        g g2 = (g)this.c.removeFirst();
        O[] arrO = this.f;
        this.h = n2 = this.h - 1;
        O o2 = arrO[n2];
        boolean bl = this.k;
        this.k = false;
        // MONITOREXIT : object3
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object3
                throw throwable;
            }
        }
        if (g2.c()) {
            o2.b(4);
        } else {
            E e2;
            if (g2.b()) {
                o2.b(Integer.MIN_VALUE);
            }
            try {
                e2 = this.a((I)g2, o2, bl);
            }
            catch (OutOfMemoryError outOfMemoryError) {
                e2 = this.a(outOfMemoryError);
            }
            catch (RuntimeException runtimeException) {
                e2 = this.a(runtimeException);
            }
            if (e2 != null) {
                Object object4;
                Object object5 = object4 = this.b;
                // MONITORENTER : object5
                this.j = e2;
                // MONITOREXIT : object5
                return false;
            }
        }
        Object object6 = object = this.b;
        // MONITORENTER : object6
        if (this.k) {
            o2.f();
        } else if (o2.b()) {
            this.m = 1 + this.m;
            o2.f();
        } else {
            ((i)o2).b = this.m;
            this.m = 0;
            this.d.addLast(o2);
        }
        this.b((O)g2);
        // MONITOREXIT : object6
        return true;
    }

    private boolean m() {
        return !this.c.isEmpty() && this.h > 0;
    }

    protected abstract E a(I var1, O var2, boolean var3);

    protected abstract E a(Throwable var1);

    public /* synthetic */ Object a() throws f {
        return this.e();
    }

    protected final void a(int n2) {
        int n3 = this.g;
        int n4 = this.e.length;
        boolean bl = n3 == n4;
        a.b((boolean)bl);
        I[] arrI = this.e;
        int n5 = arrI.length;
        for (int i2 = 0; i2 < n5; ++i2) {
            arrI[i2].f(n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(I i2) throws f {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.i();
            boolean bl = i2 == this.i;
            a.a((boolean)bl);
            this.c.addLast(i2);
            this.j();
            this.i = null;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void a(O o2) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.b(o2);
            this.j();
            return;
        }
    }

    public /* synthetic */ Object b() throws f {
        return this.f();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.k = true;
            this.m = 0;
            I i2 = this.i;
            if (i2 != null) {
                this.b((O)i2);
                this.i = null;
            }
            do {
                if (this.c.isEmpty()) {
                    while (!this.d.isEmpty()) {
                        ((i)this.d.removeFirst()).f();
                    }
                    return;
                }
                this.b((O)((g)this.c.removeFirst()));
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
            return;
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final I e() throws f {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            I i2;
            this.i();
            boolean bl = this.i == null;
            a.b((boolean)bl);
            int n2 = this.g;
            if (n2 == 0) {
                i2 = null;
            } else {
                int n3;
                I[] arrI = this.e;
                this.g = n3 = n2 - 1;
                i2 = arrI[n3];
            }
            this.i = i2;
            return i2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final O f() throws f {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.i();
            if (this.d.isEmpty()) {
                return null;
            }
            i i2 = (i)this.d.removeFirst();
            return (O)i2;
        }
    }

    protected abstract I g();

    protected abstract O h();

}

