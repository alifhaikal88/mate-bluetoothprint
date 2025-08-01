/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.BaseTrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.BandwidthMeter
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.BaseTrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.BandwidthMeter;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.List;

public class AdaptiveTrackSelection
extends BaseTrackSelection {
    public static final float DEFAULT_BANDWIDTH_FRACTION = 0.75f;
    public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75f;
    public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
    public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
    public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
    public static final long DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 2000L;
    private final float bandwidthFraction;
    private final BandwidthMeter bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final Clock clock;
    private long lastBufferEvaluationMs;
    private final long maxDurationForQualityDecreaseUs;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private final long minTimeBetweenBufferReevaluationMs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] arrn, BandwidthMeter bandwidthMeter) {
        this(trackGroup, arrn, bandwidthMeter, 10000L, 25000L, 25000L, 0.75f, 0.75f, 2000L, Clock.DEFAULT);
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] arrn, BandwidthMeter bandwidthMeter, long l2, long l3, long l4, float f2, float f3, long l5, Clock clock) {
        super(trackGroup, arrn);
        this.bandwidthMeter = bandwidthMeter;
        this.minDurationForQualityIncreaseUs = l2 * 1000L;
        this.maxDurationForQualityDecreaseUs = l3 * 1000L;
        this.minDurationToRetainAfterDiscardUs = l4 * 1000L;
        this.bandwidthFraction = f2;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f3;
        this.minTimeBetweenBufferReevaluationMs = l5;
        this.clock = clock;
        this.playbackSpeed = 1.0f;
        this.reason = 1;
        this.lastBufferEvaluationMs = -9223372036854775807L;
        this.selectedIndex = this.determineIdealSelectedIndex(Long.MIN_VALUE);
    }

    private int determineIdealSelectedIndex(long l2) {
        long l3 = (long)((float)this.bandwidthMeter.getBitrateEstimate() * this.bandwidthFraction);
        int n2 = 0;
        for (int i2 = 0; i2 < this.length; ++i2) {
            if (l2 != Long.MIN_VALUE && this.isBlacklisted(i2, l2)) continue;
            if ((long)Math.round((float)((float)this.getFormat((int)i2).bitrate * this.playbackSpeed)) <= l3) {
                return i2;
            }
            n2 = i2;
        }
        return n2;
    }

    private long minDurationForQualityIncreaseUs(long l2) {
        boolean bl = l2 != -9223372036854775807L && l2 <= this.minDurationForQualityIncreaseUs;
        if (bl) {
            return (long)((float)l2 * this.bufferedFractionToLiveEdgeForQualityIncrease);
        }
        return this.minDurationForQualityIncreaseUs;
    }

    public void enable() {
        this.lastBufferEvaluationMs = -9223372036854775807L;
    }

    public int evaluateQueueSize(long l2, List<? extends MediaChunk> list) {
        long l3 = this.clock.elapsedRealtime();
        long l4 = this.lastBufferEvaluationMs;
        if (l4 != -9223372036854775807L && l3 - l4 < this.minTimeBetweenBufferReevaluationMs) {
            return list.size();
        }
        this.lastBufferEvaluationMs = l3;
        boolean bl = list.isEmpty();
        if (bl) {
            return 0;
        }
        int n2 = list.size();
        if (Util.getPlayoutDurationForMediaDuration(((MediaChunk)list.get((int)(n2 - 1))).startTimeUs - l2, this.playbackSpeed) < this.minDurationToRetainAfterDiscardUs) {
            return n2;
        }
        Format format = this.getFormat(this.determineIdealSelectedIndex(l3));
        for (int i2 = 0; i2 < n2; ++i2) {
            MediaChunk mediaChunk = (MediaChunk)((Object)list.get(i2));
            Format format2 = mediaChunk.trackFormat;
            if (Util.getPlayoutDurationForMediaDuration(mediaChunk.startTimeUs - l2, this.playbackSpeed) < this.minDurationToRetainAfterDiscardUs || format2.bitrate >= format.bitrate || format2.height == -1 || format2.height >= 720 || format2.width == -1 || format2.width >= 1280 || format2.height >= format.height) continue;
            return i2;
        }
        return n2;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    public Object getSelectionData() {
        return null;
    }

    public int getSelectionReason() {
        return this.reason;
    }

    public void onPlaybackSpeed(float f2) {
        this.playbackSpeed = f2;
    }

    public void updateSelectedTrack(long l2, long l3, long l4) {
        int n2;
        long l5 = this.clock.elapsedRealtime();
        int n3 = this.selectedIndex;
        this.selectedIndex = n2 = this.determineIdealSelectedIndex(l5);
        if (n2 == n3) {
            return;
        }
        if (!this.isBlacklisted(n3, l5)) {
            Format format = this.getFormat(n3);
            Format format2 = this.getFormat(this.selectedIndex);
            if (format2.bitrate > format.bitrate && l3 < this.minDurationForQualityIncreaseUs(l4)) {
                this.selectedIndex = n3;
            } else if (format2.bitrate < format.bitrate && l3 >= this.maxDurationForQualityDecreaseUs) {
                this.selectedIndex = n3;
            }
        }
        if (this.selectedIndex != n3) {
            this.reason = 3;
        }
    }

    public static final class Factory
    implements TrackSelection.Factory {
        private final float bandwidthFraction;
        private final BandwidthMeter bandwidthMeter;
        private final float bufferedFractionToLiveEdgeForQualityIncrease;
        private final Clock clock;
        private final int maxDurationForQualityDecreaseMs;
        private final int minDurationForQualityIncreaseMs;
        private final int minDurationToRetainAfterDiscardMs;
        private final long minTimeBetweenBufferReevaluationMs;

        public Factory(BandwidthMeter bandwidthMeter) {
            this(bandwidthMeter, 10000, 25000, 25000, 0.75f, 0.75f, 2000L, Clock.DEFAULT);
        }

        public Factory(BandwidthMeter bandwidthMeter, int n2, int n3, int n4, float f2) {
            this(bandwidthMeter, n2, n3, n4, f2, 0.75f, 2000L, Clock.DEFAULT);
        }

        public Factory(BandwidthMeter bandwidthMeter, int n2, int n3, int n4, float f2, float f3, long l2, Clock clock) {
            this.bandwidthMeter = bandwidthMeter;
            this.minDurationForQualityIncreaseMs = n2;
            this.maxDurationForQualityDecreaseMs = n3;
            this.minDurationToRetainAfterDiscardMs = n4;
            this.bandwidthFraction = f2;
            this.bufferedFractionToLiveEdgeForQualityIncrease = f3;
            this.minTimeBetweenBufferReevaluationMs = l2;
            this.clock = clock;
        }

        public final /* varargs */ AdaptiveTrackSelection createTrackSelection(TrackGroup trackGroup, int ... arrn) {
            AdaptiveTrackSelection adaptiveTrackSelection = new AdaptiveTrackSelection(trackGroup, arrn, this.bandwidthMeter, this.minDurationForQualityIncreaseMs, this.maxDurationForQualityDecreaseMs, this.minDurationToRetainAfterDiscardMs, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, this.minTimeBetweenBufferReevaluationMs, this.clock);
            return adaptiveTrackSelection;
        }
    }

}

