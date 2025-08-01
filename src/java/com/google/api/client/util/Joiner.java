/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.util;

public final class Joiner {
    private final com.google.common.base.Joiner wrapped;

    private Joiner(com.google.common.base.Joiner joiner) {
        this.wrapped = joiner;
    }

    public static Joiner on(char c2) {
        return new Joiner(com.google.common.base.Joiner.on((char)c2));
    }

    public final String join(Iterable<?> iterable) {
        return this.wrapped.join(iterable);
    }
}

