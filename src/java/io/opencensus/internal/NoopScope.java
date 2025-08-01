/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.Scope
 *  java.lang.Object
 */
package io.opencensus.internal;

import io.opencensus.common.Scope;

public final class NoopScope
implements Scope {
    private static final Scope INSTANCE = new NoopScope();

    private NoopScope() {
    }

    public static Scope getInstance() {
        return INSTANCE;
    }

    public void close() {
    }
}

