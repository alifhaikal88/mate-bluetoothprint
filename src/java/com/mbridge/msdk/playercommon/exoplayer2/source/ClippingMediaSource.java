/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ClippingMediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ClippingMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;

public final class ClippingMediaSource
extends CompositeMediaSource<Void> {
    private final boolean allowDynamicClippingUpdates;
    private IllegalClippingException clippingError;
    private ClippingTimeline clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private Object manifest;
    private final ArrayList<ClippingMediaPeriod> mediaPeriods;
    private final MediaSource mediaSource;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final Timeline.Window window;

    public ClippingMediaSource(MediaSource mediaSource, long l2) {
        this(mediaSource, 0L, l2, true, false, true);
    }

    public ClippingMediaSource(MediaSource mediaSource, long l2, long l3) {
        this(mediaSource, l2, l3, true, false, false);
    }

    public ClippingMediaSource(MediaSource mediaSource, long l2, long l3, boolean bl) {
        this(mediaSource, l2, l3, bl, false, false);
    }

    public ClippingMediaSource(MediaSource mediaSource, long l2, long l3, boolean bl, boolean bl2, boolean bl3) {
        boolean bl4 = l2 >= 0L;
        Assertions.checkArgument((boolean)bl4);
        this.mediaSource = (MediaSource)Assertions.checkNotNull((Object)mediaSource);
        this.startUs = l2;
        this.endUs = l3;
        this.enableInitialDiscontinuity = bl;
        this.allowDynamicClippingUpdates = bl2;
        this.relativeToDefaultPosition = bl3;
        this.mediaPeriods = new ArrayList();
        this.window = new Timeline.Window();
    }

    private void refreshClippedTimeline(Timeline timeline) {
        ClippingTimeline clippingTimeline;
        long l2;
        Timeline.Window window = this.window;
        int n2 = 0;
        timeline.getWindow(0, window);
        long l3 = this.window.getPositionInFirstPeriodUs();
        ClippingTimeline clippingTimeline2 = this.clippingTimeline;
        long l4 = Long.MIN_VALUE;
        if (clippingTimeline2 != null && !this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
            long l5 = this.periodStartUs - l3;
            if (this.endUs != l4) {
                l4 = this.periodEndUs - l3;
            }
            l2 = l5;
        } else {
            long l6 = this.startUs;
            long l7 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long l8 = this.window.getDefaultPositionUs();
                l6 += l8;
                l7 += l8;
            }
            this.periodStartUs = l3 + l6;
            if (this.endUs != l4) {
                l4 = l3 + l7;
            }
            this.periodEndUs = l4;
            int n3 = this.mediaPeriods.size();
            while (n2 < n3) {
                ((ClippingMediaPeriod)this.mediaPeriods.get(n2)).updateClipping(this.periodStartUs, this.periodEndUs);
                ++n2;
            }
            l2 = l6;
            l4 = l7;
        }
        try {
            this.clippingTimeline = clippingTimeline = new ClippingTimeline(timeline, l2, l4);
        }
        catch (IllegalClippingException illegalClippingException) {
            this.clippingError = illegalClippingException;
            return;
        }
        this.refreshSourceInfo((Timeline)clippingTimeline, this.manifest);
    }

    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.mediaSource.createPeriod(mediaPeriodId, allocator), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add((Object)clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    protected final long getMediaTimeForChildMediaTime(Void void_, long l2) {
        if (l2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long l3 = C.usToMs((long)this.startUs);
        long l4 = Math.max((long)0L, (long)(l2 - l3));
        long l5 = this.endUs;
        if (l5 != Long.MIN_VALUE) {
            l4 = Math.min((long)(C.usToMs((long)l5) - l3), (long)l4);
        }
        return l4;
    }

    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalClippingException illegalClippingException = this.clippingError;
        if (illegalClippingException == null) {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
        throw illegalClippingException;
    }

    protected final void onChildSourceInfoRefreshed(Void void_, MediaSource mediaSource, Timeline timeline, Object object) {
        if (this.clippingError != null) {
            return;
        }
        this.manifest = object;
        this.refreshClippedTimeline(timeline);
    }

    public final void prepareSourceInternal(ExoPlayer exoPlayer, boolean bl) {
        super.prepareSourceInternal(exoPlayer, bl);
        this.prepareChildSource(null, this.mediaSource);
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        Assertions.checkState((boolean)this.mediaPeriods.remove((Object)mediaPeriod));
        this.mediaSource.releasePeriod(((ClippingMediaPeriod)mediaPeriod).mediaPeriod);
        if (this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
            this.refreshClippedTimeline(this.clippingTimeline.timeline);
        }
    }

    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.clippingError = null;
        this.clippingTimeline = null;
    }

    private static final class ClippingTimeline
    extends ForwardingTimeline {
        private final long durationUs;
        private final long endUs;
        private final boolean isDynamic;
        private final long startUs;

        public ClippingTimeline(Timeline timeline, long l2, long l3) throws IllegalClippingException {
            super(timeline);
            int n2 = timeline.getPeriodCount();
            int n3 = 1;
            if (n2 == n3) {
                Timeline.Window window = timeline.getWindow(0, new Timeline.Window(), false);
                long l4 = Math.max((long)0L, (long)l2);
                long l5 = l3 == Long.MIN_VALUE ? window.durationUs : Math.max((long)0L, (long)l3);
                if (window.durationUs != -9223372036854775807L) {
                    if (l5 > window.durationUs) {
                        l5 = window.durationUs;
                    }
                    if (l4 != 0L && !window.isSeekable) {
                        throw new IllegalClippingException(n3);
                    }
                    if (l4 > l5) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.startUs = l4;
                this.endUs = l5;
                long l6 = l5 == -9223372036854775807L ? -9223372036854775807L : l5 - l4;
                this.durationUs = l6;
                if (!window.isDynamic || l5 != -9223372036854775807L && (window.durationUs == -9223372036854775807L || l5 != window.durationUs)) {
                    n3 = 0;
                }
                this.isDynamic = n3;
                return;
            }
            throw new IllegalClippingException(0);
        }

        @Override
        public final Timeline.Period getPeriod(int n2, Timeline.Period period, boolean bl) {
            this.timeline.getPeriod(0, period, bl);
            long l2 = period.getPositionInWindowUs() - this.startUs;
            long l3 = this.durationUs;
            long l4 = l3 == -9223372036854775807L ? -9223372036854775807L : l3 - l2;
            return period.set(period.id, period.uid, 0, l4, l2);
        }

        @Override
        public final Timeline.Window getWindow(int n2, Timeline.Window window, boolean bl, long l2) {
            this.timeline.getWindow(0, window, bl, 0L);
            window.positionInFirstPeriodUs += this.startUs;
            window.durationUs = this.durationUs;
            window.isDynamic = this.isDynamic;
            if (window.defaultPositionUs != -9223372036854775807L) {
                window.defaultPositionUs = Math.max((long)window.defaultPositionUs, (long)this.startUs);
                long l3 = this.endUs LCMP -9223372036854775807L;
                long l4 = window.defaultPositionUs;
                if (l3 != false) {
                    l4 = Math.min((long)l4, (long)this.endUs);
                }
                window.defaultPositionUs = l4;
                window.defaultPositionUs -= this.startUs;
            }
            long l5 = C.usToMs((long)this.startUs);
            if (window.presentationStartTimeMs != -9223372036854775807L) {
                window.presentationStartTimeMs = l5 + window.presentationStartTimeMs;
            }
            if (window.windowStartTimeMs != -9223372036854775807L) {
                window.windowStartTimeMs = l5 + window.windowStartTimeMs;
            }
            return window;
        }
    }

    public static final class IllegalClippingException
    extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        public IllegalClippingException(int n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal clipping: ");
            stringBuilder.append(IllegalClippingException.getReasonDescription(n2));
            super(stringBuilder.toString());
            this.reason = n2;
        }

        private static String getReasonDescription(int n2) {
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        return "unknown";
                    }
                    return "start exceeds end";
                }
                return "not seekable to start";
            }
            return "invalid period count";
        }

        public static @interface Reason {
        }

    }

}

