/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public final class TimestampAdjuster {
    public static final long DO_NOT_OFFSET = Long.MAX_VALUE;
    private static final long MAX_PTS_PLUS_ONE = 0x200000000L;
    private long firstSampleTimestampUs;
    private volatile long lastSampleTimestampUs = -9223372036854775807L;
    private long timestampOffsetUs;

    public TimestampAdjuster(long l2) {
        this.setFirstSampleTimestampUs(l2);
    }

    public static long ptsToUs(long l2) {
        return l2 * 1000000L / 90000L;
    }

    public static long usToPts(long l2) {
        return l2 * 90000L / 1000000L;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long adjustSampleTimestamp(long l2) {
        if (l2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.lastSampleTimestampUs != -9223372036854775807L) {
            this.lastSampleTimestampUs = l2;
            return l2 + this.timestampOffsetUs;
        }
        long l3 = this.firstSampleTimestampUs;
        if (l3 != Long.MAX_VALUE) {
            this.timestampOffsetUs = l3 - l2;
        }
        TimestampAdjuster timestampAdjuster = this;
        synchronized (timestampAdjuster) {
            this.lastSampleTimestampUs = l2;
            this.notifyAll();
            return l2 + this.timestampOffsetUs;
        }
    }

    public final long adjustTsTimestamp(long l2) {
        long l3;
        long l4;
        long l5;
        if (l2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.lastSampleTimestampUs != -9223372036854775807L && Math.abs((long)((l3 = l2 + 0x200000000L * ((l5 = (0x100000000L + (l4 = TimestampAdjuster.usToPts(this.lastSampleTimestampUs))) / 0x200000000L) - 1L)) - l4)) < Math.abs((long)((l2 += l5 * 0x200000000L) - l4))) {
            l2 = l3;
        }
        return this.adjustSampleTimestamp(TimestampAdjuster.ptsToUs(l2));
    }

    public final long getFirstSampleTimestampUs() {
        return this.firstSampleTimestampUs;
    }

    public final long getLastAdjustedTimestampUs() {
        long l2 = this.lastSampleTimestampUs;
        long l3 = -9223372036854775807L;
        if (l2 != l3) {
            return this.lastSampleTimestampUs + this.timestampOffsetUs;
        }
        long l4 = this.firstSampleTimestampUs;
        if (l4 != Long.MAX_VALUE) {
            l3 = l4;
        }
        return l3;
    }

    public final long getTimestampOffsetUs() {
        if (this.firstSampleTimestampUs == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.lastSampleTimestampUs == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.timestampOffsetUs;
    }

    public final void reset() {
        this.lastSampleTimestampUs = -9223372036854775807L;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void setFirstSampleTimestampUs(long l2) {
        TimestampAdjuster timestampAdjuster = this;
        synchronized (timestampAdjuster) {
            boolean bl = this.lastSampleTimestampUs == -9223372036854775807L;
            Assertions.checkState((boolean)bl);
            this.firstSampleTimestampUs = l2;
            return;
        }
    }

    public final void waitUntilInitialized() throws InterruptedException {
        TimestampAdjuster timestampAdjuster = this;
        synchronized (timestampAdjuster) {
            try {
                while (this.lastSampleTimestampUs == -9223372036854775807L) {
                    this.wait();
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }
}

