/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package io.opencensus.common;

import io.opencensus.common.Duration;

final class AutoValue_Duration
extends Duration {
    private final int nanos;
    private final long seconds;

    AutoValue_Duration(long l2, int n2) {
        this.seconds = l2;
        this.nanos = n2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof Duration) {
            Duration duration = (Duration)object;
            return this.seconds == duration.getSeconds() && this.nanos == duration.getNanos();
        }
        return false;
    }

    @Override
    public int getNanos() {
        return this.nanos;
    }

    @Override
    public long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        long l2 = 1000003;
        long l3 = this.seconds;
        return 1000003 * (int)(l2 ^ (l3 ^ l3 >>> 32)) ^ this.nanos;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Duration{seconds=");
        stringBuilder.append(this.seconds);
        stringBuilder.append(", nanos=");
        stringBuilder.append(this.nanos);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

