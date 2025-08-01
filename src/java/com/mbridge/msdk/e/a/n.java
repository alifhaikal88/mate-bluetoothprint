/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.a.b
 *  com.mbridge.msdk.e.a.h
 *  com.mbridge.msdk.e.a.i
 *  com.mbridge.msdk.e.a.m
 *  com.mbridge.msdk.e.a.q
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.b;
import com.mbridge.msdk.e.a.h;
import com.mbridge.msdk.e.a.i;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class n {
    private final AtomicInteger a = new AtomicInteger();
    private final Set<m<?>> b = new HashSet();
    private final PriorityBlockingQueue<m<?>> c = new PriorityBlockingQueue();
    private final PriorityBlockingQueue<m<?>> d = new PriorityBlockingQueue();
    private final com.mbridge.msdk.e.a.a e;
    private final h f;
    private final q g;
    private final i[] h;
    private b i;
    private final List<a> j = new ArrayList();

    public n(h h2, q q2, int n2, com.mbridge.msdk.e.a.a a2) {
        this.e = a2;
        this.f = h2;
        this.h = new i[n2];
        this.g = q2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final <T> m<T> a(m<T> m2) {
        Set<m<?>> set;
        m2.a(this);
        Set<m<?>> set2 = set = this.b;
        synchronized (set2) {
            this.b.add(m2);
        }
        m2.b(this.a.incrementAndGet());
        this.a(m2, 0);
        if (!m2.o()) {
            this.c(m2);
            return m2;
        }
        this.c.add(m2);
        return m2;
    }

    public final void a() {
        b b2;
        b b3 = this.i;
        if (b3 != null) {
            b3.a();
        }
        i[] arri = this.h;
        int n2 = arri.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            i i3 = arri[i2];
            if (i3 == null) continue;
            i3.a();
        }
        this.i = b2 = new b(this.c, this.d, this.e, this.g);
        b2.start();
        while (n3 < this.h.length) {
            i i4;
            this.h[n3] = i4 = new i(this.d, this.f, this.e, this.g);
            i4.start();
            ++n3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(m<?> m2, int n2) {
        List<a> list;
        List<a> list2 = list = this.j;
        synchronized (list2) {
            Iterator iterator = this.j.iterator();
            while (iterator.hasNext()) {
                ((a)iterator.next()).a(m2, n2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final <T> void b(m<T> m2) {
        Set<m<?>> set;
        Set<m<?>> set2 = set = this.b;
        synchronized (set2) {
            this.b.remove(m2);
        }
        this.a(m2, 5);
    }

    final <T> void c(m<T> m2) {
        this.d.add(m2);
    }

    public static interface a {
        public void a(m<?> var1, int var2);
    }

}

