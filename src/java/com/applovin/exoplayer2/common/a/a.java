/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.ay
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.Object
 *  java.util.NoSuchElementException
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.ay;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

abstract class a<E>
extends ay<E> {
    private final int a;
    private int b;

    protected a(int n2, int n3) {
        Preconditions.checkPositionIndex((int)n3, (int)n2);
        this.a = n2;
        this.b = n3;
    }

    protected abstract E a(int var1);

    public final boolean hasNext() {
        return this.b < this.a;
    }

    public final boolean hasPrevious() {
        return this.b > 0;
    }

    public final E next() {
        if (this.hasNext()) {
            int n2 = this.b;
            this.b = n2 + 1;
            return this.a(n2);
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.b;
    }

    public final E previous() {
        if (this.hasPrevious()) {
            int n2;
            this.b = n2 = -1 + this.b;
            return this.a(n2);
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return -1 + this.b;
    }
}

