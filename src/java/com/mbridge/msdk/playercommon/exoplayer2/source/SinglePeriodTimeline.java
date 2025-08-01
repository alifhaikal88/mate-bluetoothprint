/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public final class SinglePeriodTimeline
extends Timeline {
    private static final Object UID = new Object();
    private final boolean isDynamic;
    private final boolean isSeekable;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final Object tag;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    public SinglePeriodTimeline(long l2, long l3, long l4, long l5, long l6, long l7, boolean bl, boolean bl2, Object object) {
        this.presentationStartTimeMs = l2;
        this.windowStartTimeMs = l3;
        this.periodDurationUs = l4;
        this.windowDurationUs = l5;
        this.windowPositionInPeriodUs = l6;
        this.windowDefaultStartPositionUs = l7;
        this.isSeekable = bl;
        this.isDynamic = bl2;
        this.tag = object;
    }

    public SinglePeriodTimeline(long l2, long l3, long l4, long l5, boolean bl, boolean bl2, Object object) {
        this(-9223372036854775807L, -9223372036854775807L, l2, l3, l4, l5, bl, bl2, object);
    }

    public SinglePeriodTimeline(long l2, boolean bl, boolean bl2) {
        this(l2, bl, bl2, null);
    }

    public SinglePeriodTimeline(long l2, boolean bl, boolean bl2, Object object) {
        this(l2, l2, 0L, 0L, bl, bl2, object);
    }

    @Override
    public final int getIndexOfPeriod(Object object) {
        if (UID.equals(object)) {
            return 0;
        }
        return -1;
    }

    @Override
    public final Timeline.Period getPeriod(int n2, Timeline.Period period, boolean bl) {
        Assertions.checkIndex((int)n2, (int)0, (int)1);
        Object object = bl ? UID : null;
        return period.set(null, object, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    }

    @Override
    public final int getPeriodCount() {
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final Timeline.Window getWindow(int n2, Timeline.Window window, boolean bl, long l2) {
        long l3;
        long l4;
        Assertions.checkIndex((int)n2, (int)0, (int)1);
        Object object = bl ? this.tag : null;
        Object object2 = object;
        long l5 = this.windowDefaultStartPositionUs;
        boolean bl2 = this.isDynamic;
        if (bl2 && l2 != 0L && ((l4 = this.windowDurationUs) == -9223372036854775807L || (l5 += l2) > l4)) {
            l3 = -9223372036854775807L;
            return window.set(object2, this.presentationStartTimeMs, this.windowStartTimeMs, this.isSeekable, bl2, l3, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
        }
        l3 = l5;
        return window.set(object2, this.presentationStartTimeMs, this.windowStartTimeMs, this.isSeekable, bl2, l3, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
    }

    @Override
    public final int getWindowCount() {
        return 1;
    }
}

