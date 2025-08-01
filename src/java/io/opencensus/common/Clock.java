/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.Timestamp
 *  java.lang.Object
 */
package io.opencensus.common;

import io.opencensus.common.Timestamp;

public abstract class Clock {
    public abstract Timestamp now();

    public abstract long nowNanos();
}

