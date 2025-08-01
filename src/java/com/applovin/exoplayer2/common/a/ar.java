/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.w
 *  com.applovin.exoplayer2.common.a.y
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Iterator
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.ax;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.common.a.y;
import com.applovin.exoplayer2.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.Iterator;

final class ar<E>
extends w<E> {
    final transient E a;
    @LazyInit
    private transient int b;

    ar(E e2) {
        this.a = Preconditions.checkNotNull(e2);
    }

    ar(E e2, int n2) {
        this.a = e2;
        this.b = n2;
    }

    int a(Object[] arrobject, int n2) {
        arrobject[n2] = this.a;
        return n2 + 1;
    }

    public ax<E> a() {
        return y.a(this.a);
    }

    public boolean contains(Object object) {
        return this.a.equals(object);
    }

    boolean f() {
        return false;
    }

    boolean h() {
        return this.b != 0;
    }

    public final int hashCode() {
        int n2 = this.b;
        if (n2 == 0) {
            this.b = n2 = this.a.hashCode();
        }
        return n2;
    }

    s<E> i() {
        return s.a(this.a);
    }

    public /* synthetic */ Iterator iterator() {
        return this.a();
    }

    public int size() {
        return 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('[');
        stringBuilder.append(this.a.toString());
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}

