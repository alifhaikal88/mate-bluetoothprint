/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.aa
 *  com.applovin.exoplayer2.common.a.ah
 *  com.applovin.exoplayer2.common.a.ak
 *  com.applovin.exoplayer2.common.a.ax
 *  com.applovin.exoplayer2.common.a.ay
 *  com.applovin.exoplayer2.common.a.q
 *  com.applovin.exoplayer2.common.a.q$a
 *  com.applovin.exoplayer2.common.a.x
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.Deprecated
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.UnsupportedOperationException
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.Iterator
 *  java.util.List
 *  java.util.ListIterator
 *  java.util.RandomAccess
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.aa;
import com.applovin.exoplayer2.common.a.ah;
import com.applovin.exoplayer2.common.a.ak;
import com.applovin.exoplayer2.common.a.ax;
import com.applovin.exoplayer2.common.a.ay;
import com.applovin.exoplayer2.common.a.q;
import com.applovin.exoplayer2.common.a.x;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public abstract class s<E>
extends q<E>
implements List<E>,
RandomAccess {
    private static final ay<Object> a = new b<Object>(ak.a, 0);

    s() {
    }

    public static <E> s<E> a(E e2) {
        return s.c(e2);
    }

    public static <E> s<E> a(E e2, E e3) {
        return s.c(e2, e3);
    }

    public static <E> s<E> a(E e2, E e3, E e4, E e5, E e6) {
        return s.c(e2, e3, e4, e5, e6);
    }

    public static <E> s<E> a(E e2, E e3, E e4, E e5, E e6, E e7) {
        return s.c(e2, e3, e4, e5, e6, e7);
    }

    public static <E> s<E> a(Collection<? extends E> collection) {
        if (collection instanceof q) {
            s<E> s2 = ((q)collection).e();
            if (s2.f()) {
                s2 = s.b(s2.toArray());
            }
            return s2;
        }
        return s.c(collection.toArray());
    }

    public static <E> s<E> a(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Preconditions.checkNotNull(comparator);
        Object[] arrobject = x.b(iterable);
        ah.a((Object[])arrobject);
        Arrays.sort((Object[])arrobject, comparator);
        return s.b(arrobject);
    }

    public static <E> s<E> a(E[] arrE) {
        if (arrE.length == 0) {
            return s.g();
        }
        return s.c((Object[])arrE.clone());
    }

    static <E> s<E> b(Object[] arrobject) {
        return s.b(arrobject, arrobject.length);
    }

    static <E> s<E> b(Object[] arrobject, int n2) {
        if (n2 == 0) {
            return s.g();
        }
        return new ak(arrobject, n2);
    }

    private static /* varargs */ <E> s<E> c(Object ... arrobject) {
        return s.b(ah.a((Object[])arrobject));
    }

    public static <E> s<E> g() {
        return ak.a;
    }

    public static <E> a<E> i() {
        return new a();
    }

    int a(Object[] arrobject, int n2) {
        int n3 = this.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            arrobject[n2 + i2] = this.get(i2);
        }
        return n2 + n3;
    }

    public ax<E> a() {
        return this.h();
    }

    public ay<E> a(int n2) {
        Preconditions.checkPositionIndex((int)n2, (int)this.size());
        if (this.isEmpty()) {
            return a;
        }
        return new b(this, n2);
    }

    public s<E> a(int n2, int n3) {
        Preconditions.checkPositionIndexes((int)n2, (int)n3, (int)this.size());
        int n4 = n3 - n2;
        if (n4 == this.size()) {
            return this;
        }
        if (n4 == 0) {
            return s.g();
        }
        return this.b(n2, n3);
    }

    @Deprecated
    public final void add(int n2, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean addAll(int n2, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    s<E> b(int n2, int n3) {
        return new c(n2, n3 - n2);
    }

    public boolean contains(Object object) {
        return this.indexOf(object) >= 0;
    }

    public final s<E> e() {
        return this;
    }

    public boolean equals(Object object) {
        return aa.a((List)this, (Object)object);
    }

    public ay<E> h() {
        return this.a(0);
    }

    public int hashCode() {
        int n2 = this.size();
        int n3 = 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 = -1 ^ (-1 ^ n3 * 31 + this.get(i2).hashCode());
        }
        return n3;
    }

    public int indexOf(Object object) {
        if (object == null) {
            return -1;
        }
        return aa.b((List)this, (Object)object);
    }

    public /* synthetic */ Iterator iterator() {
        return this.a();
    }

    public int lastIndexOf(Object object) {
        if (object == null) {
            return -1;
        }
        return aa.c((List)this, (Object)object);
    }

    public /* synthetic */ ListIterator listIterator() {
        return this.h();
    }

    public /* synthetic */ ListIterator listIterator(int n2) {
        return this.a(n2);
    }

    @Deprecated
    public final E remove(int n2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final E set(int n2, E e2) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ List subList(int n2, int n3) {
        return this.a(n2, n3);
    }

    public static final class a<E>
    extends q.a<E> {
        public a() {
            this(4);
        }

        a(int n2) {
            super(n2);
        }

        public /* synthetic */ q.a a(Object object) {
            return this.b(object);
        }

        public s<E> a() {
            this.c = true;
            return s.b(this.a, this.b);
        }

        public a<E> b(E e2) {
            super.a(e2);
            return this;
        }
    }

    static class b<E>
    extends com.applovin.exoplayer2.common.a.a<E> {
        private final s<E> a;

        b(s<E> s2, int n2) {
            super(s2.size(), n2);
            this.a = s2;
        }

        @Override
        protected E a(int n2) {
            return (E)this.a.get(n2);
        }
    }

    class c
    extends s<E> {
        final transient int a;
        final transient int b;

        c(int n2, int n3) {
            this.a = n2;
            this.b = n3;
        }

        @Override
        public s<E> a(int n2, int n3) {
            Preconditions.checkPositionIndexes((int)n2, (int)n3, (int)this.b);
            s s2 = s.this;
            int n4 = this.a;
            return s2.a(n2 + n4, n3 + n4);
        }

        Object[] b() {
            return s.this.b();
        }

        int c() {
            return s.this.c() + this.a;
        }

        int d() {
            return s.this.c() + this.a + this.b;
        }

        boolean f() {
            return true;
        }

        public E get(int n2) {
            Preconditions.checkElementIndex((int)n2, (int)this.b);
            return (E)s.this.get(n2 + this.a);
        }

        @Override
        public /* synthetic */ Iterator iterator() {
            return super.a();
        }

        @Override
        public /* synthetic */ ListIterator listIterator() {
            return super.h();
        }

        @Override
        public /* synthetic */ ListIterator listIterator(int n2) {
            return super.a(n2);
        }

        public int size() {
            return this.b;
        }

        @Override
        public /* synthetic */ List subList(int n2, int n3) {
            return this.a(n2, n3);
        }
    }

}

