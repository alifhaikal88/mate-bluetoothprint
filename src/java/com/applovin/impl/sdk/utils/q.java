/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.RandomAccess
 *  java.util.Set
 */
package com.applovin.impl.sdk.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

public class q<T extends Comparable<? super T>>
implements RandomAccess,
Set<T> {
    private final ArrayList<T> a = new ArrayList();
    private final HashSet<T> b = new HashSet();

    public T a() {
        return (T)((Comparable)this.a.get(-1 + this.size()));
    }

    public T a(int n2) {
        return (T)((Comparable)this.a.get(n2));
    }

    public void a(int n2, T t2) {
        Comparable comparable = (Comparable)this.a.get(n2);
        this.b.remove((Object)comparable);
        this.a.set(n2, t2);
        this.b.add(t2);
    }

    public boolean a(T t2) {
        if (this.contains(t2)) {
            return false;
        }
        if (!this.isEmpty() && t2.compareTo(this.a()) <= 0) {
            this.a.add(this.c(t2), t2);
        } else {
            this.a.add(t2);
        }
        return this.b.add(t2);
    }

    public /* synthetic */ boolean add(Object object) {
        return this.a((T)((Comparable)object));
    }

    public boolean addAll(Collection<? extends T> collection) {
        boolean bl;
        Iterator iterator = collection.iterator();
        block0 : do {
            bl = false;
            while (iterator.hasNext()) {
                if (!this.a((T)((Comparable)iterator.next())) && !bl) continue block0;
                bl = true;
            }
            break;
        } while (true);
        return bl;
    }

    public int b(T t2) {
        if (t2 != null && this.contains(t2)) {
            return this.c(t2);
        }
        return -1;
    }

    public T b(int n2) {
        Comparable comparable = (Comparable)this.a.remove(n2);
        this.b.remove((Object)comparable);
        return (T)comparable;
    }

    public int c(T t2) {
        int n2 = Collections.binarySearch(this.a, t2);
        if (n2 < 0) {
            return ~n2;
        }
        T t3 = this.a(n2);
        while (n2 >= 0 && t3 == this.a(n2)) {
            --n2;
        }
        return n2 + 1;
    }

    public void clear() {
        this.a.clear();
        this.b.clear();
    }

    public boolean contains(Object object) {
        return this.b.contains(object);
    }

    public boolean containsAll(Collection<?> collection) {
        return this.b.containsAll(collection);
    }

    public int d(T t2) {
        int n2 = Collections.binarySearch(this.a, t2);
        if (n2 < 0) {
            return ~n2;
        }
        T t3 = this.a(n2);
        while (n2 < this.size() && t3 == this.a(n2)) {
            ++n2;
        }
        return n2;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public Iterator<T> iterator() {
        return this.a.iterator();
    }

    public boolean remove(Object object) {
        int n2 = this.b((T)((Comparable)object));
        if (n2 == -1) {
            return false;
        }
        this.a.remove(n2);
        return this.b.remove(object);
    }

    public boolean removeAll(Collection<?> collection) {
        Iterator iterator = collection.iterator();
        block0 : do {
            boolean bl = false;
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (!bl && !this.remove(object)) continue block0;
                bl = true;
            }
            break;
        } while (true);
        return false;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean bl = false;
        for (int i2 = this.size() - 1; i2 >= 0; --i2) {
            Comparable comparable = (Comparable)this.a.get(i2);
            if (collection.contains((Object)comparable)) continue;
            this.a.remove(i2);
            this.b.remove((Object)comparable);
            bl = true;
        }
        return bl;
    }

    public int size() {
        return this.a.size();
    }

    public Object[] toArray() {
        return this.a.toArray();
    }

    public <T1> T1[] toArray(T1[] arrT1) {
        return this.a.toArray((Object[])arrT1);
    }
}

