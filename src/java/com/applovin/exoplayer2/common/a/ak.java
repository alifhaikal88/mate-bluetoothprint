/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.base.Preconditions;

class ak<E>
extends s<E> {
    static final s<Object> a = new ak<Object>(new Object[0], 0);
    final transient Object[] b;
    private final transient int c;

    ak(Object[] arrobject, int n2) {
        this.b = arrobject;
        this.c = n2;
    }

    @Override
    int a(Object[] arrobject, int n2) {
        System.arraycopy((Object)this.b, (int)0, (Object)arrobject, (int)n2, (int)this.c);
        return n2 + this.c;
    }

    Object[] b() {
        return this.b;
    }

    int c() {
        return 0;
    }

    int d() {
        return this.c;
    }

    boolean f() {
        return false;
    }

    public E get(int n2) {
        Preconditions.checkElementIndex((int)n2, (int)this.c);
        return (E)this.b[n2];
    }

    public int size() {
        return this.c;
    }
}

