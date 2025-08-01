/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.NanoClock
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 */
package com.google.api.client.util;

import com.google.api.client.util.BackOff;
import com.google.api.client.util.NanoClock;
import com.google.api.client.util.Preconditions;
import java.io.IOException;

public class ExponentialBackOff
implements BackOff {
    public static final int DEFAULT_INITIAL_INTERVAL_MILLIS = 500;
    public static final int DEFAULT_MAX_ELAPSED_TIME_MILLIS = 900000;
    public static final int DEFAULT_MAX_INTERVAL_MILLIS = 60000;
    public static final double DEFAULT_MULTIPLIER = 1.5;
    public static final double DEFAULT_RANDOMIZATION_FACTOR = 0.5;
    private int currentIntervalMillis;
    private final int initialIntervalMillis;
    private final int maxElapsedTimeMillis;
    private final int maxIntervalMillis;
    private final double multiplier;
    private final NanoClock nanoClock;
    private final double randomizationFactor;
    long startTimeNanos;

    public ExponentialBackOff() {
        this(new Builder());
    }

    protected ExponentialBackOff(Builder builder) {
        int n2;
        double d2;
        int n3;
        int n4;
        double d3;
        this.initialIntervalMillis = n4 = builder.initialIntervalMillis;
        this.randomizationFactor = d3 = builder.randomizationFactor;
        this.multiplier = d2 = builder.multiplier;
        this.maxIntervalMillis = n2 = builder.maxIntervalMillis;
        this.maxElapsedTimeMillis = n3 = builder.maxElapsedTimeMillis;
        this.nanoClock = builder.nanoClock;
        boolean bl = true;
        boolean bl2 = n4 > 0;
        Preconditions.checkArgument((boolean)bl2);
        boolean bl3 = 0.0 <= d3 && d3 < 1.0;
        Preconditions.checkArgument((boolean)bl3);
        boolean bl4 = d2 >= 1.0;
        Preconditions.checkArgument((boolean)bl4);
        boolean bl5 = n2 >= n4;
        Preconditions.checkArgument((boolean)bl5);
        if (n3 <= 0) {
            bl = false;
        }
        Preconditions.checkArgument((boolean)bl);
        this.reset();
    }

    static int getRandomValueFromInterval(double d2, double d3, int n2) {
        double d4 = n2;
        Double.isNaN((double)d4);
        double d5 = d2 * d4;
        Double.isNaN((double)d4);
        double d6 = d4 - d5;
        Double.isNaN((double)d4);
        return (int)(d6 + d3 * (1.0 + (d4 + d5 - d6)));
    }

    private void incrementCurrentInterval() {
        int n2 = this.currentIntervalMillis;
        double d2 = n2;
        int n3 = this.maxIntervalMillis;
        double d3 = n3;
        double d4 = this.multiplier;
        Double.isNaN((double)d3);
        if (d2 >= d3 / d4) {
            this.currentIntervalMillis = n3;
            return;
        }
        double d5 = n2;
        Double.isNaN((double)d5);
        this.currentIntervalMillis = (int)(d5 * d4);
    }

    public final int getCurrentIntervalMillis() {
        return this.currentIntervalMillis;
    }

    public final long getElapsedTimeMillis() {
        return (this.nanoClock.nanoTime() - this.startTimeNanos) / 1000000L;
    }

    public final int getInitialIntervalMillis() {
        return this.initialIntervalMillis;
    }

    public final int getMaxElapsedTimeMillis() {
        return this.maxElapsedTimeMillis;
    }

    public final int getMaxIntervalMillis() {
        return this.maxIntervalMillis;
    }

    public final double getMultiplier() {
        return this.multiplier;
    }

    public final double getRandomizationFactor() {
        return this.randomizationFactor;
    }

    @Override
    public long nextBackOffMillis() throws IOException {
        if (this.getElapsedTimeMillis() > (long)this.maxElapsedTimeMillis) {
            return -1L;
        }
        int n2 = ExponentialBackOff.getRandomValueFromInterval(this.randomizationFactor, Math.random(), this.currentIntervalMillis);
        this.incrementCurrentInterval();
        return n2;
    }

    @Override
    public final void reset() {
        this.currentIntervalMillis = this.initialIntervalMillis;
        this.startTimeNanos = this.nanoClock.nanoTime();
    }

    public static class Builder {
        int initialIntervalMillis = 500;
        int maxElapsedTimeMillis = 900000;
        int maxIntervalMillis = 60000;
        double multiplier = 1.5;
        NanoClock nanoClock = NanoClock.SYSTEM;
        double randomizationFactor = 0.5;

        public ExponentialBackOff build() {
            return new ExponentialBackOff(this);
        }

        public final int getInitialIntervalMillis() {
            return this.initialIntervalMillis;
        }

        public final int getMaxElapsedTimeMillis() {
            return this.maxElapsedTimeMillis;
        }

        public final int getMaxIntervalMillis() {
            return this.maxIntervalMillis;
        }

        public final double getMultiplier() {
            return this.multiplier;
        }

        public final NanoClock getNanoClock() {
            return this.nanoClock;
        }

        public final double getRandomizationFactor() {
            return this.randomizationFactor;
        }

        public Builder setInitialIntervalMillis(int n2) {
            this.initialIntervalMillis = n2;
            return this;
        }

        public Builder setMaxElapsedTimeMillis(int n2) {
            this.maxElapsedTimeMillis = n2;
            return this;
        }

        public Builder setMaxIntervalMillis(int n2) {
            this.maxIntervalMillis = n2;
            return this;
        }

        public Builder setMultiplier(double d2) {
            this.multiplier = d2;
            return this;
        }

        public Builder setNanoClock(NanoClock nanoClock) {
            this.nanoClock = (NanoClock)Preconditions.checkNotNull((Object)nanoClock);
            return this;
        }

        public Builder setRandomizationFactor(double d2) {
            this.randomizationFactor = d2;
            return this;
        }
    }

}

