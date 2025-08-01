/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.Object
 *  java.util.Iterator
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Iterator;

abstract class aw<F, T>
implements Iterator<T> {
    final Iterator<? extends F> a;

    aw(Iterator<? extends F> iterator) {
        this.a = (Iterator)Preconditions.checkNotNull(iterator);
    }

    abstract T a(F var1);

    public final boolean hasNext() {
        return this.a.hasNext();
    }

    public final T next() {
        return this.a(this.a.next());
    }

    public final void remove() {
        this.a.remove();
    }
}

