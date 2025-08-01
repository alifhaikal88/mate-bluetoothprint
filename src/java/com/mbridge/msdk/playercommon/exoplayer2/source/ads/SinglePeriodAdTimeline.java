/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

final class SinglePeriodAdTimeline
extends ForwardingTimeline {
    private final AdPlaybackState adPlaybackState;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        boolean bl = timeline.getPeriodCount() == 1;
        Assertions.checkState((boolean)bl);
        int n2 = timeline.getWindowCount();
        boolean bl2 = false;
        if (n2 == 1) {
            bl2 = true;
        }
        Assertions.checkState((boolean)bl2);
        this.adPlaybackState = adPlaybackState;
    }

    public final Timeline.Period getPeriod(int n2, Timeline.Period period, boolean bl) {
        this.timeline.getPeriod(n2, period, bl);
        period.set(period.id, period.uid, period.windowIndex, period.durationUs, period.getPositionInWindowUs(), this.adPlaybackState);
        return period;
    }

    public final Timeline.Window getWindow(int n2, Timeline.Window window, boolean bl, long l2) {
        Timeline.Window window2 = super.getWindow(n2, window, bl, l2);
        if (window2.durationUs == -9223372036854775807L) {
            window2.durationUs = this.adPlaybackState.contentDurationUs;
        }
        return window2;
    }
}

