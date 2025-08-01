/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.Message
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.d
 *  com.applovin.exoplayer2.l.m
 *  com.applovin.exoplayer2.l.m$a
 *  com.applovin.exoplayer2.l.o
 *  com.applovin.exoplayer2.l.o$a
 *  com.applovin.exoplayer2.l.p$
 *  com.applovin.exoplayer2.l.p$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.p$$ExternalSyntheticLambda1
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.ArrayDeque
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.concurrent.CopyOnWriteArraySet
 */
package com.applovin.exoplayer2.l;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.l.d;
import com.applovin.exoplayer2.l.m;
import com.applovin.exoplayer2.l.o;
import com.applovin.exoplayer2.l.p$;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class p<T> {
    private final d a;
    private final o b;
    private final b<T> c;
    private final CopyOnWriteArraySet<c<T>> d;
    private final ArrayDeque<Runnable> e;
    private final ArrayDeque<Runnable> f;
    private boolean g;

    public static /* synthetic */ void $r8$lambda$6EvW3a7kOTJmH2A6maK7tbOQkPI(CopyOnWriteArraySet copyOnWriteArraySet, int n2, a a2) {
        p.a(copyOnWriteArraySet, n2, a2);
    }

    public static /* synthetic */ boolean $r8$lambda$s9muZSvqtHWefHOyT6EL_RRvf94(p p2, Message message) {
        return p2.a(message);
    }

    public p(Looper looper, d d2, b<T> b2) {
        this(new CopyOnWriteArraySet(), looper, d2, b2);
    }

    private p(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, d d2, b<T> b2) {
        this.a = d2;
        this.d = copyOnWriteArraySet;
        this.c = b2;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.b = d2.a(looper, (Handler.Callback)new $ExternalSyntheticLambda0(this));
    }

    private static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int n2, a a2) {
        Iterator iterator = copyOnWriteArraySet.iterator();
        while (iterator.hasNext()) {
            ((c)iterator.next()).a(n2, a2);
        }
    }

    private boolean a(Message message) {
        Iterator iterator = this.d.iterator();
        while (iterator.hasNext()) {
            ((c)iterator.next()).b(this.c);
            if (!this.b.a(0)) continue;
        }
        return true;
    }

    public p<T> a(Looper looper, b<T> b2) {
        return new p<T>(this.d, looper, this.a, b2);
    }

    public void a() {
        if (this.f.isEmpty()) {
            return;
        }
        if (!this.b.a(0)) {
            o o2 = this.b;
            o2.a(o2.b(0));
        }
        boolean bl = true ^ this.e.isEmpty();
        this.e.addAll(this.f);
        this.f.clear();
        if (bl) {
            return;
        }
        while (!this.e.isEmpty()) {
            ((Runnable)this.e.peekFirst()).run();
            this.e.removeFirst();
        }
    }

    public void a(int n2, a<T> a2) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.d);
        this.f.add((Object)new $ExternalSyntheticLambda1(copyOnWriteArraySet, n2, a2));
    }

    public void a(T t2) {
        if (this.g) {
            return;
        }
        com.applovin.exoplayer2.l.a.b(t2);
        this.d.add(new c<T>(t2));
    }

    public void b() {
        Iterator iterator = this.d.iterator();
        while (iterator.hasNext()) {
            ((c)iterator.next()).a(this.c);
        }
        this.d.clear();
        this.g = true;
    }

    public void b(int n2, a<T> a2) {
        this.a(n2, a2);
        this.a();
    }

    public void b(T t2) {
        for (c c2 : this.d) {
            if (!c2.a.equals(t2)) continue;
            c2.a(this.c);
            this.d.remove((Object)c2);
        }
    }

    public static interface a<T> {
        public void invoke(T var1);
    }

    public static interface b<T> {
        public void invoke(T var1, m var2);
    }

    private static final class c<T> {
        public final T a;
        private m.a b;
        private boolean c;
        private boolean d;

        public c(T t2) {
            this.a = t2;
            this.b = new m.a();
        }

        public void a(int n2, a<T> a2) {
            if (!this.d) {
                if (n2 != -1) {
                    this.b.a(n2);
                }
                this.c = true;
                a2.invoke(this.a);
            }
        }

        public void a(b<T> b2) {
            this.d = true;
            if (this.c) {
                b2.invoke(this.a, this.b.a());
            }
        }

        public void b(b<T> b2) {
            if (!this.d && this.c) {
                m m2 = this.b.a();
                this.b = new m.a();
                this.c = false;
                b2.invoke(this.a, m2);
            }
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null && this.getClass() == object.getClass()) {
                return this.a.equals(((c)object).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

}

