/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.exoplayer2.l;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class i<E>
implements Iterable<E> {
    private final Object a = new Object();
    private final Map<E, Integer> b = new HashMap();
    private Set<E> c = Collections.emptySet();
    private List<E> d = Collections.emptyList();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Set<E> a() {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            return this.c;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(E e2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.add(e2);
            this.d = Collections.unmodifiableList((List)arrayList);
            Integer n2 = (Integer)this.b.get(e2);
            if (n2 == null) {
                HashSet hashSet = new HashSet(this.c);
                hashSet.add(e2);
                this.c = Collections.unmodifiableSet((Set)hashSet);
            }
            Map<E, Integer> map = this.b;
            int n3 = 1;
            if (n2 != null) {
                n3 += n2.intValue();
            }
            map.put(e2, (Object)n3);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(E e2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            Integer n2 = (Integer)this.b.get(e2);
            if (n2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(e2);
            this.d = Collections.unmodifiableList((List)arrayList);
            if (n2 == 1) {
                this.b.remove(e2);
                HashSet hashSet = new HashSet(this.c);
                hashSet.remove(e2);
                this.c = Collections.unmodifiableSet((Set)hashSet);
            } else {
                this.b.put(e2, (Object)(n2 - 1));
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int c(E e2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            if (!this.b.containsKey(e2)) return 0;
            return (Integer)this.b.get(e2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Iterator<E> iterator() {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            return this.d.iterator();
        }
    }
}

