/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.UnsupportedOperationException
 *  java.util.Iterator
 */
package com.applovin.exoplayer2.common.a;

import java.util.Iterator;

public abstract class ax<E>
implements Iterator<E> {
    protected ax() {
    }

    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

