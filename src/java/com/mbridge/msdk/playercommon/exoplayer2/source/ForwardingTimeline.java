/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Timeline;

public abstract class ForwardingTimeline
extends Timeline {
    protected final Timeline timeline;

    public ForwardingTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    @Override
    public int getFirstWindowIndex(boolean bl) {
        return this.timeline.getFirstWindowIndex(bl);
    }

    @Override
    public int getIndexOfPeriod(Object object) {
        return this.timeline.getIndexOfPeriod(object);
    }

    @Override
    public int getLastWindowIndex(boolean bl) {
        return this.timeline.getLastWindowIndex(bl);
    }

    @Override
    public int getNextWindowIndex(int n2, int n3, boolean bl) {
        return this.timeline.getNextWindowIndex(n2, n3, bl);
    }

    @Override
    public Timeline.Period getPeriod(int n2, Timeline.Period period, boolean bl) {
        return this.timeline.getPeriod(n2, period, bl);
    }

    @Override
    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    @Override
    public int getPreviousWindowIndex(int n2, int n3, boolean bl) {
        return this.timeline.getPreviousWindowIndex(n2, n3, bl);
    }

    @Override
    public Timeline.Window getWindow(int n2, Timeline.Window window, boolean bl, long l2) {
        return this.timeline.getWindow(n2, window, bl, l2);
    }

    @Override
    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }
}

