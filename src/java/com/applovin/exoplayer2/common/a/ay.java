/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.UnsupportedOperationException
 *  java.util.ListIterator
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.ax;
import java.util.ListIterator;

public abstract class ay<E>
extends ax<E>
implements ListIterator<E> {
    protected ay() {
    }

    @Deprecated
    public final void add(E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void set(E e2) {
        throw new UnsupportedOperationException();
    }
}

