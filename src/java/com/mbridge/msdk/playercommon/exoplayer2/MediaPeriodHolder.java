/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ClippingMediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodInfo;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.source.ClippingMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.EmptySampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectorResult;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

final class MediaPeriodHolder {
    private static final String TAG = "MediaPeriodHolder";
    public boolean hasEnabledTracks;
    public MediaPeriodInfo info;
    public final boolean[] mayRetainStreamFlags;
    public final MediaPeriod mediaPeriod;
    private final MediaSource mediaSource;
    public MediaPeriodHolder next;
    private TrackSelectorResult periodTrackSelectorResult;
    public boolean prepared;
    private final RendererCapabilities[] rendererCapabilities;
    public long rendererPositionOffsetUs;
    public final SampleStream[] sampleStreams;
    public TrackGroupArray trackGroups;
    private final TrackSelector trackSelector;
    public TrackSelectorResult trackSelectorResult;
    public final Object uid;

    public MediaPeriodHolder(RendererCapabilities[] arrrendererCapabilities, long l2, TrackSelector trackSelector, Allocator allocator, MediaSource mediaSource, Object object, MediaPeriodInfo mediaPeriodInfo) {
        this.rendererCapabilities = arrrendererCapabilities;
        this.rendererPositionOffsetUs = l2 - mediaPeriodInfo.startPositionUs;
        this.trackSelector = trackSelector;
        this.mediaSource = mediaSource;
        this.uid = Assertions.checkNotNull((Object)object);
        this.info = mediaPeriodInfo;
        this.sampleStreams = new SampleStream[arrrendererCapabilities.length];
        this.mayRetainStreamFlags = new boolean[arrrendererCapabilities.length];
        MediaPeriod mediaPeriod = mediaSource.createPeriod(mediaPeriodInfo.id, allocator);
        if (mediaPeriodInfo.endPositionUs != Long.MIN_VALUE) {
            ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mediaPeriod, true, 0L, mediaPeriodInfo.endPositionUs);
            mediaPeriod = clippingMediaPeriod;
        }
        this.mediaPeriod = mediaPeriod;
    }

    private void associateNoSampleRenderersWithEmptySampleStream(SampleStream[] arrsampleStream) {
        RendererCapabilities[] arrrendererCapabilities;
        for (int i2 = 0; i2 < (arrrendererCapabilities = this.rendererCapabilities).length; ++i2) {
            if (arrrendererCapabilities[i2].getTrackType() != 5 || !this.trackSelectorResult.isRendererEnabled(i2)) continue;
            arrsampleStream[i2] = new EmptySampleStream();
        }
    }

    private void disableTrackSelectionsInResult(TrackSelectorResult trackSelectorResult) {
        for (int i2 = 0; i2 < trackSelectorResult.length; ++i2) {
            boolean bl = trackSelectorResult.isRendererEnabled(i2);
            TrackSelection trackSelection = trackSelectorResult.selections.get(i2);
            if (!bl || trackSelection == null) continue;
            trackSelection.disable();
        }
    }

    private void disassociateNoSampleRenderersWithEmptySampleStream(SampleStream[] arrsampleStream) {
        RendererCapabilities[] arrrendererCapabilities;
        for (int i2 = 0; i2 < (arrrendererCapabilities = this.rendererCapabilities).length; ++i2) {
            if (arrrendererCapabilities[i2].getTrackType() != 5) continue;
            arrsampleStream[i2] = null;
        }
    }

    private void enableTrackSelectionsInResult(TrackSelectorResult trackSelectorResult) {
        for (int i2 = 0; i2 < trackSelectorResult.length; ++i2) {
            boolean bl = trackSelectorResult.isRendererEnabled(i2);
            TrackSelection trackSelection = trackSelectorResult.selections.get(i2);
            if (!bl || trackSelection == null) continue;
            trackSelection.enable();
        }
    }

    private void updatePeriodTrackSelectorResult(TrackSelectorResult trackSelectorResult) {
        TrackSelectorResult trackSelectorResult2 = this.periodTrackSelectorResult;
        if (trackSelectorResult2 != null) {
            this.disableTrackSelectionsInResult(trackSelectorResult2);
        }
        this.periodTrackSelectorResult = trackSelectorResult;
        if (trackSelectorResult != null) {
            this.enableTrackSelectionsInResult(trackSelectorResult);
        }
    }

    public final long applyTrackSelection(long l2, boolean bl) {
        return this.applyTrackSelection(l2, bl, new boolean[this.rendererCapabilities.length]);
    }

    public final long applyTrackSelection(long l2, boolean bl, boolean[] arrbl) {
        SampleStream[] arrsampleStream;
        boolean bl2;
        int n2 = 0;
        do {
            int n3 = this.trackSelectorResult.length;
            bl2 = true;
            if (n2 >= n3) break;
            boolean[] arrbl2 = this.mayRetainStreamFlags;
            if (bl || !this.trackSelectorResult.isEquivalent(this.periodTrackSelectorResult, n2)) {
                bl2 = false;
            }
            arrbl2[n2] = bl2;
            ++n2;
        } while (true);
        this.disassociateNoSampleRenderersWithEmptySampleStream(this.sampleStreams);
        this.updatePeriodTrackSelectorResult(this.trackSelectorResult);
        TrackSelectionArray trackSelectionArray = this.trackSelectorResult.selections;
        long l3 = this.mediaPeriod.selectTracks(trackSelectionArray.getAll(), this.mayRetainStreamFlags, this.sampleStreams, arrbl, l2);
        this.associateNoSampleRenderersWithEmptySampleStream(this.sampleStreams);
        this.hasEnabledTracks = false;
        for (int i2 = 0; i2 < (arrsampleStream = this.sampleStreams).length; ++i2) {
            if (arrsampleStream[i2] != null) {
                Assertions.checkState((boolean)this.trackSelectorResult.isRendererEnabled(i2));
                if (this.rendererCapabilities[i2].getTrackType() == 5) continue;
                this.hasEnabledTracks = bl2;
                continue;
            }
            boolean bl3 = trackSelectionArray.get(i2) == null;
            Assertions.checkState((boolean)bl3);
        }
        return l3;
    }

    public final void continueLoading(long l2) {
        long l3 = this.toPeriodTime(l2);
        this.mediaPeriod.continueLoading(l3);
    }

    public final long getBufferedPositionUs(boolean bl) {
        if (!this.prepared) {
            return this.info.startPositionUs;
        }
        long l2 = this.mediaPeriod.getBufferedPositionUs();
        if (l2 == Long.MIN_VALUE && bl) {
            l2 = this.info.durationUs;
        }
        return l2;
    }

    public final long getDurationUs() {
        return this.info.durationUs;
    }

    public final long getNextLoadPositionUs() {
        if (!this.prepared) {
            return 0L;
        }
        return this.mediaPeriod.getNextLoadPositionUs();
    }

    public final long getRendererOffset() {
        return this.rendererPositionOffsetUs;
    }

    public final void handlePrepared(float f2) throws ExoPlaybackException {
        this.prepared = true;
        this.trackGroups = this.mediaPeriod.getTrackGroups();
        this.selectTracks(f2);
        long l2 = this.applyTrackSelection(this.info.startPositionUs, false);
        this.rendererPositionOffsetUs += this.info.startPositionUs - l2;
        this.info = this.info.copyWithStartPositionUs(l2);
    }

    public final boolean isFullyBuffered() {
        return this.prepared && (!this.hasEnabledTracks || this.mediaPeriod.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public final void reevaluateBuffer(long l2) {
        if (this.prepared) {
            this.mediaPeriod.reevaluateBuffer(this.toPeriodTime(l2));
        }
    }

    public final void release() {
        this.updatePeriodTrackSelectorResult(null);
        try {
            if (this.info.endPositionUs != Long.MIN_VALUE) {
                this.mediaSource.releasePeriod(((ClippingMediaPeriod)this.mediaPeriod).mediaPeriod);
                return;
            }
            this.mediaSource.releasePeriod(this.mediaPeriod);
            return;
        }
        catch (RuntimeException runtimeException) {
            Log.e((String)TAG, (String)"Period release failed.", (Throwable)runtimeException);
            return;
        }
    }

    public final boolean selectTracks(float f2) throws ExoPlaybackException {
        TrackSelectorResult trackSelectorResult = this.trackSelector.selectTracks(this.rendererCapabilities, this.trackGroups);
        boolean bl = trackSelectorResult.isEquivalent(this.periodTrackSelectorResult);
        if (bl) {
            return false;
        }
        this.trackSelectorResult = trackSelectorResult;
        for (TrackSelection trackSelection : trackSelectorResult.selections.getAll()) {
            if (trackSelection == null) continue;
            trackSelection.onPlaybackSpeed(f2);
        }
        return true;
    }

    public final long toPeriodTime(long l2) {
        return l2 - this.getRendererOffset();
    }

    public final long toRendererTime(long l2) {
        return l2 + this.getRendererOffset();
    }
}

