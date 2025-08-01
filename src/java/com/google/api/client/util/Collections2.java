/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.util.Collection
 */
package com.google.api.client.util;

import java.util.Collection;

@Deprecated
public final class Collections2 {
    private Collections2() {
    }

    static <T> Collection<T> cast(Iterable<T> iterable) {
        return (Collection)iterable;
    }
}

