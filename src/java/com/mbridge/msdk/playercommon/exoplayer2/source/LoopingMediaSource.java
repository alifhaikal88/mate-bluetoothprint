/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
 *  com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Void
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public final class LoopingMediaSource
extends CompositeMediaSource<Void> {
    private int childPeriodCount;
    private final MediaSource childSource;
    private final int loopCount;

    public LoopingMediaSource(MediaSource mediaSource) {
        this(mediaSource, Integer.MAX_VALUE);
    }

    public LoopingMediaSource(MediaSource mediaSource, int n2) {
        boolean bl = n2 > 0;
        Assertions.checkArgument((boolean)bl);
        this.childSource = mediaSource;
        this.loopCount = n2;
    }

    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        if (this.loopCount != Integer.MAX_VALUE) {
            return this.childSource.createPeriod(mediaPeriodId.copyWithPeriodIndex(mediaPeriodId.periodIndex % this.childPeriodCount), allocator);
        }
        return this.childSource.createPeriod(mediaPeriodId, allocator);
    }

    protected final void onChildSourceInfoRefreshed(Void void_, MediaSource mediaSource, Timeline timeline, Object object) {
        this.childPeriodCount = timeline.getPeriodCount();
        Object object2 = this.loopCount != Integer.MAX_VALUE ? new LoopingTimeline(timeline, this.loopCount) : new InfinitelyLoopingTimeline(timeline);
        this.refreshSourceInfo((Timeline)object2, object);
    }

    public final void prepareSourceInternal(ExoPlayer exoPlayer, boolean bl) {
        super.prepareSourceInternal(exoPlayer, bl);
        this.prepareChildSource(null, this.childSource);
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        this.childSource.releasePeriod(mediaPeriod);
    }

    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.childPeriodCount = 0;
    }

    private static final class InfinitelyLoopingTimeline
    extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        public final int getNextWindowIndex(int n2, int n3, boolean bl) {
            int n4 = this.timeline.getNextWindowIndex(n2, n3, bl);
            if (n4 == -1) {
                n4 = this.getFirstWindowIndex(bl);
            }
            return n4;
        }

        public final int getPreviousWindowIndex(int n2, int n3, boolean bl) {
            int n4 = this.timeline.getPreviousWindowIndex(n2, n3, bl);
            if (n4 == -1) {
                n4 = this.getLastWindowIndex(bl);
            }
            return n4;
        }
    }

    private static final class LoopingTimeline
    extends AbstractConcatenatedTimeline {
        private final int childPeriodCount;
        private final Timeline childTimeline;
        private final int childWindowCount;
        private final int loopCount;

        public LoopingTimeline(Timeline timeline, int n2) {
            int n3;
            super(false, (ShuffleOrder)new ShuffleOrder.UnshuffledShuffleOrder(n2));
            this.childTimeline = timeline;
            this.childPeriodCount = n3 = timeline.getPeriodCount();
            this.childWindowCount = timeline.getWindowCount();
            this.loopCount = n2;
            if (n3 > 0) {
                int n4 = Integer.MAX_VALUE / n3;
                boolean bl = false;
                if (n2 <= n4) {
                    bl = true;
                }
                Assertions.checkState((boolean)bl, (Object)"LoopingMediaSource contains too many periods");
            }
        }

        protected final int getChildIndexByChildUid(Object object) {
            if (!(object instanceof Integer)) {
                return -1;
            }
            return (Integer)object;
        }

        protected final int getChildIndexByPeriodIndex(int n2) {
            return n2 / this.childPeriodCount;
        }

        protected final int getChildIndexByWindowIndex(int n2) {
            return n2 / this.childWindowCount;
        }

        protected final Object getChildUidByChildIndex(int n2) {
            return n2;
        }

        protected final int getFirstPeriodIndexByChildIndex(int n2) {
            return n2 * this.childPeriodCount;
        }

        protected final int getFirstWindowIndexByChildIndex(int n2) {
            return n2 * this.childWindowCount;
        }

        public final int getPeriodCount() {
            return this.childPeriodCount * this.loopCount;
        }

        protected final Timeline getTimelineByChildIndex(int n2) {
            return this.childTimeline;
        }

        public final int getWindowCount() {
            return this.childWindowCount * this.loopCount;
        }
    }

}

