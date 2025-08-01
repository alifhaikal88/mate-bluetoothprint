/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodHolder;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodInfo;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

final class MediaPeriodQueue {
    private static final int MAXIMUM_BUFFER_AHEAD_PERIODS = 100;
    private int length;
    private MediaPeriodHolder loading;
    private long nextWindowSequenceNumber;
    private Object oldFrontPeriodUid;
    private long oldFrontPeriodWindowSequenceNumber;
    private final Timeline.Period period = new Timeline.Period();
    private MediaPeriodHolder playing;
    private MediaPeriodHolder reading;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private Timeline timeline;
    private final Timeline.Window window = new Timeline.Window();

    private boolean canKeepMediaPeriodHolder(MediaPeriodHolder mediaPeriodHolder, MediaPeriodInfo mediaPeriodInfo) {
        MediaPeriodInfo mediaPeriodInfo2 = mediaPeriodHolder.info;
        return mediaPeriodInfo2.startPositionUs == mediaPeriodInfo.startPositionUs && mediaPeriodInfo2.endPositionUs == mediaPeriodInfo.endPositionUs && mediaPeriodInfo2.id.equals((Object)mediaPeriodInfo.id);
    }

    private MediaPeriodInfo getFirstMediaPeriodInfo(PlaybackInfo playbackInfo) {
        return this.getMediaPeriodInfo(playbackInfo.periodId, playbackInfo.contentPositionUs, playbackInfo.startPositionUs);
    }

    private MediaPeriodInfo getFollowingMediaPeriodInfo(MediaPeriodHolder mediaPeriodHolder, long l2) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
        if (mediaPeriodInfo.isLastInTimelinePeriod) {
            int n2;
            long l3;
            int n3 = this.timeline.getNextPeriodIndex(mediaPeriodInfo.id.periodIndex, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            if (n3 == -1) {
                return null;
            }
            int n4 = this.timeline.getPeriod((int)n3, (Timeline.Period)this.period, (boolean)true).windowIndex;
            Object object = this.period.uid;
            long l4 = mediaPeriodInfo.id.windowSequenceNumber;
            int n5 = this.timeline.getWindow((int)n4, (Timeline.Window)this.window).firstPeriodIndex;
            long l5 = 0L;
            if (n5 == n3) {
                long l6;
                long l7 = mediaPeriodHolder.getRendererOffset() + mediaPeriodInfo.durationUs - l2;
                Pair<Integer, Long> pair = this.timeline.getPeriodPosition(this.window, this.period, n4, -9223372036854775807L, Math.max((long)l5, (long)l7));
                if (pair == null) {
                    return null;
                }
                int n6 = (Integer)pair.first;
                long l8 = (Long)pair.second;
                if (mediaPeriodHolder.next != null && mediaPeriodHolder.next.uid.equals(object)) {
                    l6 = mediaPeriodHolder.next.info.id.windowSequenceNumber;
                } else {
                    l6 = this.nextWindowSequenceNumber;
                    this.nextWindowSequenceNumber = 1L + l6;
                }
                l5 = l8;
                l3 = l6;
                n2 = n6;
            } else {
                n2 = n3;
                l3 = l4;
            }
            long l9 = l5;
            return this.getMediaPeriodInfo(this.resolveMediaPeriodIdForAds(n2, l9, l3), l9, l5);
        }
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.id;
        this.timeline.getPeriod(mediaPeriodId.periodIndex, this.period);
        if (mediaPeriodId.isAd()) {
            int n7 = mediaPeriodId.adGroupIndex;
            int n8 = this.period.getAdCountInAdGroup(n7);
            if (n8 == -1) {
                return null;
            }
            int n9 = this.period.getNextAdIndexToPlay(n7, mediaPeriodId.adIndexInAdGroup);
            if (n9 < n8) {
                if (!this.period.isAdAvailable(n7, n9)) {
                    return null;
                }
                return this.getMediaPeriodInfoForAd(mediaPeriodId.periodIndex, n7, n9, mediaPeriodInfo.contentPositionUs, mediaPeriodId.windowSequenceNumber);
            }
            return this.getMediaPeriodInfoForContent(mediaPeriodId.periodIndex, mediaPeriodInfo.contentPositionUs, mediaPeriodId.windowSequenceNumber);
        }
        if (mediaPeriodInfo.endPositionUs != Long.MIN_VALUE) {
            int n10 = this.period.getAdGroupIndexForPositionUs(mediaPeriodInfo.endPositionUs);
            if (n10 == -1) {
                return this.getMediaPeriodInfoForContent(mediaPeriodId.periodIndex, mediaPeriodInfo.endPositionUs, mediaPeriodId.windowSequenceNumber);
            }
            int n11 = this.period.getFirstAdIndexToPlay(n10);
            if (!this.period.isAdAvailable(n10, n11)) {
                return null;
            }
            return this.getMediaPeriodInfoForAd(mediaPeriodId.periodIndex, n10, n11, mediaPeriodInfo.endPositionUs, mediaPeriodId.windowSequenceNumber);
        }
        int n12 = this.period.getAdGroupCount();
        if (n12 == 0) {
            return null;
        }
        int n13 = n12 - 1;
        if (this.period.getAdGroupTimeUs(n13) == Long.MIN_VALUE) {
            if (this.period.hasPlayedAdGroup(n13)) {
                return null;
            }
            int n14 = this.period.getFirstAdIndexToPlay(n13);
            if (!this.period.isAdAvailable(n13, n14)) {
                return null;
            }
            long l10 = this.period.getDurationUs();
            return this.getMediaPeriodInfoForAd(mediaPeriodId.periodIndex, n13, n14, l10, mediaPeriodId.windowSequenceNumber);
        }
        return null;
    }

    private MediaPeriodInfo getMediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long l2, long l3) {
        this.timeline.getPeriod(mediaPeriodId.periodIndex, this.period);
        if (mediaPeriodId.isAd()) {
            if (!this.period.isAdAvailable(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup)) {
                return null;
            }
            return this.getMediaPeriodInfoForAd(mediaPeriodId.periodIndex, mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup, l2, mediaPeriodId.windowSequenceNumber);
        }
        return this.getMediaPeriodInfoForContent(mediaPeriodId.periodIndex, l3, mediaPeriodId.windowSequenceNumber);
    }

    private MediaPeriodInfo getMediaPeriodInfoForAd(int n2, int n3, int n4, long l2, long l3) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(n2, n3, n4, l3);
        boolean bl = this.isLastInPeriod(mediaPeriodId, Long.MIN_VALUE);
        boolean bl2 = this.isLastInTimeline(mediaPeriodId, bl);
        long l4 = this.timeline.getPeriod(mediaPeriodId.periodIndex, this.period).getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup);
        long l5 = n4 == this.period.getFirstAdIndexToPlay(n3) ? this.period.getAdResumePositionUs() : 0L;
        long l6 = l5;
        MediaPeriodInfo mediaPeriodInfo = new MediaPeriodInfo(mediaPeriodId, l6, Long.MIN_VALUE, l2, l4, bl, bl2);
        return mediaPeriodInfo;
    }

    private MediaPeriodInfo getMediaPeriodInfoForContent(int n2, long l2, long l3) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(n2, l3);
        this.timeline.getPeriod(mediaPeriodId.periodIndex, this.period);
        int n3 = this.period.getAdGroupIndexAfterPositionUs(l2);
        long l4 = n3 == -1 ? Long.MIN_VALUE : this.period.getAdGroupTimeUs(n3);
        boolean bl = this.isLastInPeriod(mediaPeriodId, l4);
        boolean bl2 = this.isLastInTimeline(mediaPeriodId, bl);
        long l5 = l4 == Long.MIN_VALUE ? this.period.getDurationUs() : l4;
        MediaPeriodInfo mediaPeriodInfo = new MediaPeriodInfo(mediaPeriodId, l2, l4, -9223372036854775807L, l5, bl, bl2);
        return mediaPeriodInfo;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private MediaPeriodInfo getUpdatedMediaPeriodInfo(MediaPeriodInfo var1_1, MediaSource.MediaPeriodId var2_2) {
        block2 : {
            var3_3 = var1_1.startPositionUs;
            var5_4 = var1_1.endPositionUs;
            var7_5 = this.isLastInPeriod(var2_2, var5_4);
            var8_6 = this.isLastInTimeline(var2_2, var7_5);
            this.timeline.getPeriod(var2_2.periodIndex, this.period);
            if (!var2_2.isAd()) break block2;
            var13_7 = this.period.getAdDurationUs(var2_2.adGroupIndex, var2_2.adIndexInAdGroup);
            ** GOTO lbl12
        }
        if (var5_4 == Long.MIN_VALUE) {
            var13_7 = this.period.getDurationUs();
lbl12: // 2 sources:
            var10_8 = var13_7;
            return new MediaPeriodInfo(var2_2, var3_3, var5_4, var1_1.contentPositionUs, var10_8, var7_5, var8_6);
        } else {
            var10_8 = var5_4;
        }
        return new MediaPeriodInfo(var2_2, var3_3, var5_4, var1_1.contentPositionUs, var10_8, var7_5, var8_6);
    }

    private boolean isLastInPeriod(MediaSource.MediaPeriodId mediaPeriodId, long l2) {
        int n2 = this.timeline.getPeriod(mediaPeriodId.periodIndex, this.period).getAdGroupCount();
        boolean bl = true;
        if (n2 == 0) {
            return bl;
        }
        int n3 = n2 - bl;
        boolean bl2 = mediaPeriodId.isAd();
        if (this.period.getAdGroupTimeUs(n3) != Long.MIN_VALUE) {
            if (!bl2 && l2 == Long.MIN_VALUE) {
                return bl;
            }
            return false;
        }
        int n4 = this.period.getAdCountInAdGroup(n3);
        if (n4 == -1) {
            return false;
        }
        boolean bl3 = bl2 && mediaPeriodId.adGroupIndex == n3 && mediaPeriodId.adIndexInAdGroup == n4 - 1;
        if (!bl3) {
            if (!bl2 && this.period.getFirstAdIndexToPlay(n3) == n4) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    private boolean isLastInTimeline(MediaSource.MediaPeriodId mediaPeriodId, boolean bl) {
        int n2 = this.timeline.getPeriod((int)mediaPeriodId.periodIndex, (Timeline.Period)this.period).windowIndex;
        return !this.timeline.getWindow((int)n2, (Timeline.Window)this.window).isDynamic && this.timeline.isLastPeriod(mediaPeriodId.periodIndex, this.period, this.window, this.repeatMode, this.shuffleModeEnabled) && bl;
    }

    private MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(int n2, long l2, long l3) {
        this.timeline.getPeriod(n2, this.period);
        int n3 = this.period.getAdGroupIndexForPositionUs(l2);
        if (n3 == -1) {
            return new MediaSource.MediaPeriodId(n2, l3);
        }
        int n4 = this.period.getFirstAdIndexToPlay(n3);
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(n2, n3, n4, l3);
        return mediaPeriodId;
    }

    private long resolvePeriodIndexToWindowSequenceNumber(int n2) {
        int n3;
        Object object = this.timeline.getPeriod((int)n2, (Timeline.Period)this.period, (boolean)true).uid;
        int n4 = this.period.windowIndex;
        Object object2 = this.oldFrontPeriodUid;
        if (object2 != null && (n3 = this.timeline.getIndexOfPeriod(object2)) != -1 && this.timeline.getPeriod((int)n3, (Timeline.Period)this.period).windowIndex == n4) {
            return this.oldFrontPeriodWindowSequenceNumber;
        }
        MediaPeriodHolder mediaPeriodHolder = this.getFrontPeriod();
        while (mediaPeriodHolder != null) {
            if (mediaPeriodHolder.uid.equals(object)) {
                return mediaPeriodHolder.info.id.windowSequenceNumber;
            }
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.getFrontPeriod();
        while (mediaPeriodHolder2 != null) {
            int n5 = this.timeline.getIndexOfPeriod(mediaPeriodHolder2.uid);
            if (n5 != -1 && this.timeline.getPeriod((int)n5, (Timeline.Period)this.period).windowIndex == n4) {
                return mediaPeriodHolder2.info.id.windowSequenceNumber;
            }
            mediaPeriodHolder2 = mediaPeriodHolder2.next;
        }
        long l2 = this.nextWindowSequenceNumber;
        this.nextWindowSequenceNumber = 1L + l2;
        return l2;
    }

    private boolean updateForPlaybackModeChange() {
        MediaPeriodHolder mediaPeriodHolder = this.getFrontPeriod();
        boolean bl = true;
        if (mediaPeriodHolder == null) {
            return bl;
        }
        do {
            int n2 = this.timeline.getNextPeriodIndex(mediaPeriodHolder.info.id.periodIndex, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            while (mediaPeriodHolder.next != null && !mediaPeriodHolder.info.isLastInTimelinePeriod) {
                mediaPeriodHolder = mediaPeriodHolder.next;
            }
            if (n2 == -1 || mediaPeriodHolder.next == null || mediaPeriodHolder.next.info.id.periodIndex != n2) break;
            mediaPeriodHolder = mediaPeriodHolder.next;
        } while (true);
        boolean bl2 = this.removeAfter(mediaPeriodHolder);
        mediaPeriodHolder.info = this.getUpdatedMediaPeriodInfo(mediaPeriodHolder.info, mediaPeriodHolder.info.id);
        if (bl2) {
            if (!this.hasPlayingPeriod()) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    public final MediaPeriodHolder advancePlayingPeriod() {
        MediaPeriodHolder mediaPeriodHolder = this.playing;
        if (mediaPeriodHolder != null) {
            int n2;
            if (mediaPeriodHolder == this.reading) {
                this.reading = mediaPeriodHolder.next;
            }
            this.playing.release();
            this.length = n2 = -1 + this.length;
            if (n2 == 0) {
                this.loading = null;
                this.oldFrontPeriodUid = this.playing.uid;
                this.oldFrontPeriodWindowSequenceNumber = this.playing.info.id.windowSequenceNumber;
            }
            this.playing = this.playing.next;
        } else {
            MediaPeriodHolder mediaPeriodHolder2;
            this.playing = mediaPeriodHolder2 = this.loading;
            this.reading = mediaPeriodHolder2;
        }
        return this.playing;
    }

    public final MediaPeriodHolder advanceReadingPeriod() {
        MediaPeriodHolder mediaPeriodHolder;
        MediaPeriodHolder mediaPeriodHolder2 = this.reading;
        boolean bl = mediaPeriodHolder2 != null && mediaPeriodHolder2.next != null;
        Assertions.checkState((boolean)bl);
        this.reading = mediaPeriodHolder = this.reading.next;
        return mediaPeriodHolder;
    }

    public final void clear(boolean bl) {
        MediaPeriodHolder mediaPeriodHolder = this.getFrontPeriod();
        if (mediaPeriodHolder != null) {
            Object object = bl ? mediaPeriodHolder.uid : null;
            this.oldFrontPeriodUid = object;
            this.oldFrontPeriodWindowSequenceNumber = mediaPeriodHolder.info.id.windowSequenceNumber;
            mediaPeriodHolder.release();
            this.removeAfter(mediaPeriodHolder);
        } else if (!bl) {
            this.oldFrontPeriodUid = null;
        }
        this.playing = null;
        this.loading = null;
        this.reading = null;
        this.length = 0;
    }

    public final MediaPeriod enqueueNextMediaPeriod(RendererCapabilities[] arrrendererCapabilities, TrackSelector trackSelector, Allocator allocator, MediaSource mediaSource, Object object, MediaPeriodInfo mediaPeriodInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.loading;
        long l2 = mediaPeriodHolder == null ? mediaPeriodInfo.startPositionUs : mediaPeriodHolder.getRendererOffset() + this.loading.info.durationUs;
        long l3 = l2;
        MediaPeriodHolder mediaPeriodHolder2 = new MediaPeriodHolder(arrrendererCapabilities, l3, trackSelector, allocator, mediaSource, object, mediaPeriodInfo);
        if (this.loading != null) {
            Assertions.checkState((boolean)this.hasPlayingPeriod());
            this.loading.next = mediaPeriodHolder2;
        }
        this.oldFrontPeriodUid = null;
        this.loading = mediaPeriodHolder2;
        this.length = 1 + this.length;
        return mediaPeriodHolder2.mediaPeriod;
    }

    public final MediaPeriodHolder getFrontPeriod() {
        if (this.hasPlayingPeriod()) {
            return this.playing;
        }
        return this.loading;
    }

    public final MediaPeriodHolder getLoadingPeriod() {
        return this.loading;
    }

    public final MediaPeriodInfo getNextMediaPeriodInfo(long l2, PlaybackInfo playbackInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.loading;
        if (mediaPeriodHolder == null) {
            return this.getFirstMediaPeriodInfo(playbackInfo);
        }
        return this.getFollowingMediaPeriodInfo(mediaPeriodHolder, l2);
    }

    public final MediaPeriodHolder getPlayingPeriod() {
        return this.playing;
    }

    public final MediaPeriodHolder getReadingPeriod() {
        return this.reading;
    }

    public final MediaPeriodInfo getUpdatedMediaPeriodInfo(MediaPeriodInfo mediaPeriodInfo, int n2) {
        return this.getUpdatedMediaPeriodInfo(mediaPeriodInfo, mediaPeriodInfo.id.copyWithPeriodIndex(n2));
    }

    public final boolean hasPlayingPeriod() {
        return this.playing != null;
    }

    public final boolean isLoading(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder = this.loading;
        return mediaPeriodHolder != null && mediaPeriodHolder.mediaPeriod == mediaPeriod;
    }

    public final void reevaluateBuffer(long l2) {
        MediaPeriodHolder mediaPeriodHolder = this.loading;
        if (mediaPeriodHolder != null) {
            mediaPeriodHolder.reevaluateBuffer(l2);
        }
    }

    public final boolean removeAfter(MediaPeriodHolder mediaPeriodHolder) {
        boolean bl = false;
        boolean bl2 = mediaPeriodHolder != null;
        Assertions.checkState((boolean)bl2);
        this.loading = mediaPeriodHolder;
        while (mediaPeriodHolder.next != null) {
            mediaPeriodHolder = mediaPeriodHolder.next;
            if (mediaPeriodHolder == this.reading) {
                this.reading = this.playing;
                bl = true;
            }
            mediaPeriodHolder.release();
            --this.length;
        }
        this.loading.next = null;
        return bl;
    }

    public final MediaSource.MediaPeriodId resolveMediaPeriodIdForAds(int n2, long l2) {
        return this.resolveMediaPeriodIdForAds(n2, l2, this.resolvePeriodIndexToWindowSequenceNumber(n2));
    }

    public final void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public final boolean shouldLoadNextMediaPeriod() {
        MediaPeriodHolder mediaPeriodHolder = this.loading;
        return mediaPeriodHolder == null || !mediaPeriodHolder.info.isFinal && this.loading.isFullyBuffered() && this.loading.info.durationUs != -9223372036854775807L && this.length < 100;
        {
        }
    }

    public final boolean updateQueuedPeriods(MediaSource.MediaPeriodId mediaPeriodId, long l2) {
        boolean bl;
        block6 : {
            int n2 = mediaPeriodId.periodIndex;
            MediaPeriodHolder mediaPeriodHolder = this.getFrontPeriod();
            MediaPeriodHolder mediaPeriodHolder2 = null;
            int n3 = n2;
            do {
                bl = true;
                if (mediaPeriodHolder == null) break block6;
                if (mediaPeriodHolder2 == null) {
                    mediaPeriodHolder.info = this.getUpdatedMediaPeriodInfo(mediaPeriodHolder.info, n3);
                } else {
                    if (n3 == -1 || !mediaPeriodHolder.uid.equals(this.timeline.getPeriod((int)n3, (Timeline.Period)this.period, (boolean)bl).uid)) break;
                    MediaPeriodInfo mediaPeriodInfo = this.getFollowingMediaPeriodInfo(mediaPeriodHolder2, l2);
                    if (mediaPeriodInfo == null) {
                        return bl ^ this.removeAfter(mediaPeriodHolder2);
                    }
                    mediaPeriodHolder.info = this.getUpdatedMediaPeriodInfo(mediaPeriodHolder.info, n3);
                    if (!this.canKeepMediaPeriodHolder(mediaPeriodHolder, mediaPeriodInfo)) {
                        return bl ^ this.removeAfter(mediaPeriodHolder2);
                    }
                }
                if (mediaPeriodHolder.info.isLastInTimelinePeriod) {
                    n3 = this.timeline.getNextPeriodIndex(n3, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
                }
                MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodHolder.next;
                mediaPeriodHolder2 = mediaPeriodHolder;
                mediaPeriodHolder = mediaPeriodHolder3;
            } while (true);
            bl ^= this.removeAfter(mediaPeriodHolder2);
        }
        return bl;
    }

    public final boolean updateRepeatMode(int n2) {
        this.repeatMode = n2;
        return this.updateForPlaybackModeChange();
    }

    public final boolean updateShuffleModeEnabled(boolean bl) {
        this.shuffleModeEnabled = bl;
        return this.updateForPlaybackModeChange();
    }
}

