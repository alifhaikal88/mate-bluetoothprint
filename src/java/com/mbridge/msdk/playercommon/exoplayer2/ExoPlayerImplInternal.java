/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Log
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.IllegalSeekPositionException
 *  com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage$Sender
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage$Target
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod$Callback
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$SourceInfoRefreshListener
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Comparable
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Iterator
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultMediaClock;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.IllegalSeekPositionException;
import com.mbridge.msdk.playercommon.exoplayer2.LoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodHolder;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodInfo;
import com.mbridge.msdk.playercommon.exoplayer2.MediaPeriodQueue;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectorResult;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper;
import com.mbridge.msdk.playercommon.exoplayer2.util.TraceUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

final class ExoPlayerImplInternal
implements Handler.Callback,
DefaultMediaClock.PlaybackParameterListener,
PlayerMessage.Sender,
MediaPeriod.Callback,
MediaSource.SourceInfoRefreshListener,
TrackSelector.InvalidationListener {
    private static final long DEFAULT_RELEASE_TIMEOUT_MS = 500L;
    private static final int IDLE_INTERVAL_MS = 1000;
    private static final int MSG_DO_SOME_WORK = 2;
    public static final int MSG_ERROR = 2;
    private static final int MSG_PERIOD_PREPARED = 9;
    public static final int MSG_PLAYBACK_INFO_CHANGED = 0;
    public static final int MSG_PLAYBACK_PARAMETERS_CHANGED = 1;
    private static final int MSG_PREPARE = 0;
    private static final int MSG_REFRESH_SOURCE_INFO = 8;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 14;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_REPEAT_MODE = 12;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 13;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 10;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 11;
    private static final int PREPARING_SOURCE_INTERVAL_MS = 10;
    private static final int RENDERING_INTERVAL_MS = 10;
    private static final String TAG = "ExoPlayerImplInternal";
    private final long backBufferDurationUs;
    private final Clock clock;
    private final TrackSelectorResult emptyTrackSelectorResult;
    private Renderer[] enabledRenderers;
    private final Handler eventHandler;
    private final HandlerWrapper handler;
    private final HandlerThread internalPlaybackThread;
    private final LoadControl loadControl;
    private final DefaultMediaClock mediaClock;
    private MediaSource mediaSource;
    private int nextPendingMessageIndex;
    private SeekPosition pendingInitialSeekPosition;
    private final ArrayList<PendingMessageInfo> pendingMessages;
    private int pendingPrepareCount;
    private final Timeline.Period period;
    private boolean playWhenReady;
    private PlaybackInfo playbackInfo;
    private final PlaybackInfoUpdate playbackInfoUpdate;
    private final ExoPlayer player;
    private final MediaPeriodQueue queue;
    private boolean rebuffering;
    private boolean released;
    private final RendererCapabilities[] rendererCapabilities;
    private long rendererPositionUs;
    private final Renderer[] renderers;
    private int repeatMode;
    private final boolean retainBackBufferFromKeyframe;
    private SeekParameters seekParameters;
    private boolean shuffleModeEnabled;
    private final TrackSelector trackSelector;
    private final Timeline.Window window;

    public ExoPlayerImplInternal(Renderer[] arrrenderer, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, boolean bl, int n2, boolean bl2, Handler handler, ExoPlayer exoPlayer, Clock clock) {
        HandlerThread handlerThread;
        PlaybackInfo playbackInfo;
        this.renderers = arrrenderer;
        this.trackSelector = trackSelector;
        this.emptyTrackSelectorResult = trackSelectorResult;
        this.loadControl = loadControl;
        this.playWhenReady = bl;
        this.repeatMode = n2;
        this.shuffleModeEnabled = bl2;
        this.eventHandler = handler;
        this.player = exoPlayer;
        this.clock = clock;
        this.queue = new MediaPeriodQueue();
        this.backBufferDurationUs = loadControl.getBackBufferDurationUs();
        this.retainBackBufferFromKeyframe = loadControl.retainBackBufferFromKeyframe();
        this.seekParameters = SeekParameters.DEFAULT;
        this.playbackInfo = playbackInfo = new PlaybackInfo(Timeline.EMPTY, -9223372036854775807L, TrackGroupArray.EMPTY, trackSelectorResult);
        this.playbackInfoUpdate = new PlaybackInfoUpdate();
        this.rendererCapabilities = new RendererCapabilities[arrrenderer.length];
        for (int i2 = 0; i2 < arrrenderer.length; ++i2) {
            arrrenderer[i2].setIndex(i2);
            this.rendererCapabilities[i2] = arrrenderer[i2].getCapabilities();
        }
        this.mediaClock = new DefaultMediaClock(this, clock);
        this.pendingMessages = new ArrayList();
        this.enabledRenderers = new Renderer[0];
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        trackSelector.init(this);
        this.internalPlaybackThread = handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        handlerThread.start();
        this.handler = clock.createHandler(handlerThread.getLooper(), this);
    }

    private void deliverMessage(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.isCanceled()) {
            return;
        }
        try {
            playerMessage.getTarget().handleMessage(playerMessage.getType(), playerMessage.getPayload());
            return;
        }
        finally {
            playerMessage.markAsProcessed(true);
        }
    }

    private void disableRenderer(Renderer renderer) throws ExoPlaybackException {
        this.mediaClock.onRendererDisabled(renderer);
        this.ensureStopped(renderer);
        renderer.disable();
    }

    private void doSomeWork() throws ExoPlaybackException, IOException {
        long l2 = this.clock.uptimeMillis();
        this.updatePeriods();
        if (!this.queue.hasPlayingPeriod()) {
            this.maybeThrowPeriodPrepareError();
            this.scheduleNextWork(l2, 10L);
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        TraceUtil.beginSection("doSomeWork");
        this.updatePlaybackPositions();
        long l3 = 1000L * SystemClock.elapsedRealtime();
        mediaPeriodHolder.mediaPeriod.discardBuffer(this.playbackInfo.positionUs - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
        Renderer[] arrrenderer = this.enabledRenderers;
        int n2 = arrrenderer.length;
        boolean bl = true;
        boolean bl2 = true;
        for (int i2 = 0; i2 < n2; ++i2) {
            Renderer renderer = arrrenderer[i2];
            renderer.render(this.rendererPositionUs, l3);
            bl2 = bl2 && renderer.isEnded();
            boolean bl3 = renderer.isReady() || renderer.isEnded() || this.rendererWaitingForNextStream(renderer);
            if (!bl3) {
                renderer.maybeThrowStreamError();
            }
            bl = bl && bl3;
        }
        if (!bl) {
            this.maybeThrowPeriodPrepareError();
        }
        long l4 = mediaPeriodHolder.info.durationUs;
        if (bl2 && (l4 == -9223372036854775807L || l4 <= this.playbackInfo.positionUs) && mediaPeriodHolder.info.isFinal) {
            this.setState(4);
            this.stopRenderers();
        } else if (this.playbackInfo.playbackState == 2 && this.shouldTransitionToReadyState(bl)) {
            this.setState(3);
            if (this.playWhenReady) {
                this.startRenderers();
            }
        } else if (this.playbackInfo.playbackState == 3 && !(this.enabledRenderers.length != 0 ? bl : this.isTimelineReady())) {
            this.rebuffering = this.playWhenReady;
            this.setState(2);
            this.stopRenderers();
        }
        if (this.playbackInfo.playbackState == 2) {
            Renderer[] arrrenderer2 = this.enabledRenderers;
            int n3 = arrrenderer2.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                arrrenderer2[i3].maybeThrowStreamError();
            }
        }
        if (this.playWhenReady && this.playbackInfo.playbackState == 3 || this.playbackInfo.playbackState == 2) {
            this.scheduleNextWork(l2, 10L);
        } else if (this.enabledRenderers.length != 0 && this.playbackInfo.playbackState != 4) {
            this.scheduleNextWork(l2, 1000L);
        } else {
            this.handler.removeMessages(2);
        }
        TraceUtil.endSection();
    }

    private void enableRenderer(int n2, boolean bl, int n3) throws ExoPlaybackException {
        Renderer renderer;
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        this.enabledRenderers[n3] = renderer = this.renderers[n2];
        if (renderer.getState() == 0) {
            RendererConfiguration rendererConfiguration = mediaPeriodHolder.trackSelectorResult.rendererConfigurations[n2];
            Format[] arrformat = ExoPlayerImplInternal.getFormats(mediaPeriodHolder.trackSelectorResult.selections.get(n2));
            boolean bl2 = this.playWhenReady && this.playbackInfo.playbackState == 3;
            boolean bl3 = !bl && bl2;
            renderer.enable(rendererConfiguration, arrformat, mediaPeriodHolder.sampleStreams[n2], this.rendererPositionUs, bl3, mediaPeriodHolder.getRendererOffset());
            this.mediaClock.onRendererEnabled(renderer);
            if (bl2) {
                renderer.start();
            }
        }
    }

    private void enableRenderers(boolean[] arrbl, int n2) throws ExoPlaybackException {
        this.enabledRenderers = new Renderer[n2];
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        int n3 = 0;
        for (int i2 = 0; i2 < this.renderers.length; ++i2) {
            if (!mediaPeriodHolder.trackSelectorResult.isRendererEnabled(i2)) continue;
            boolean bl = arrbl[i2];
            int n4 = n3 + 1;
            this.enableRenderer(i2, bl, n3);
            n3 = n4;
        }
    }

    private void ensureStopped(Renderer renderer) throws ExoPlaybackException {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    private int getFirstPeriodIndex() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return 0;
        }
        return timeline.getWindow((int)timeline.getFirstWindowIndex((boolean)this.shuffleModeEnabled), (Timeline.Window)this.window).firstPeriodIndex;
    }

    private static Format[] getFormats(TrackSelection trackSelection) {
        int n2 = trackSelection != null ? trackSelection.length() : 0;
        Format[] arrformat = new Format[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrformat[i2] = trackSelection.getFormat(i2);
        }
        return arrformat;
    }

    private Pair<Integer, Long> getPeriodPosition(Timeline timeline, int n2, long l2) {
        return timeline.getPeriodPosition(this.window, this.period, n2, l2);
    }

    private void handleContinueLoadingRequested(MediaPeriod mediaPeriod) {
        if (!this.queue.isLoading(mediaPeriod)) {
            return;
        }
        this.queue.reevaluateBuffer(this.rendererPositionUs);
        this.maybeContinueLoading();
    }

    private void handlePeriodPrepared(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (!this.queue.isLoading(mediaPeriod)) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.queue.getLoadingPeriod();
        mediaPeriodHolder.handlePrepared(this.mediaClock.getPlaybackParameters().speed);
        this.updateLoadControlTrackSelection(mediaPeriodHolder.trackGroups, mediaPeriodHolder.trackSelectorResult);
        if (!this.queue.hasPlayingPeriod()) {
            this.resetRendererPosition(this.queue.advancePlayingPeriod().info.startPositionUs);
            this.updatePlayingPeriodRenderers(null);
        }
        this.maybeContinueLoading();
    }

    private void handleSourceInfoRefreshEndedPlayback() {
        this.setState(4);
        this.resetInternal(false, true, false);
    }

    private void handleSourceInfoRefreshed(MediaSourceRefreshInfo mediaSourceRefreshInfo) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId;
        MediaSource.MediaPeriodId mediaPeriodId2;
        if (mediaSourceRefreshInfo.source != this.mediaSource) {
            return;
        }
        Timeline timeline = this.playbackInfo.timeline;
        Timeline timeline2 = mediaSourceRefreshInfo.timeline;
        Object object = mediaSourceRefreshInfo.manifest;
        this.queue.setTimeline(timeline2);
        this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline2, object);
        this.resolvePendingMessagePositions();
        int n2 = this.pendingPrepareCount;
        long l2 = 0L;
        if (n2 > 0) {
            this.playbackInfoUpdate.incrementPendingOperationAcks(n2);
            this.pendingPrepareCount = 0;
            SeekPosition seekPosition = this.pendingInitialSeekPosition;
            if (seekPosition != null) {
                Pair<Integer, Long> pair = this.resolveSeekPosition(seekPosition, true);
                this.pendingInitialSeekPosition = null;
                if (pair == null) {
                    this.handleSourceInfoRefreshEndedPlayback();
                    return;
                }
                int n3 = (Integer)pair.first;
                long l3 = (Long)pair.second;
                MediaSource.MediaPeriodId mediaPeriodId3 = this.queue.resolveMediaPeriodIdForAds(n3, l3);
                PlaybackInfo playbackInfo = this.playbackInfo;
                long l4 = mediaPeriodId3.isAd() ? l2 : l3;
                this.playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId3, l4, l3);
                return;
            }
            if (this.playbackInfo.startPositionUs == -9223372036854775807L) {
                if (timeline2.isEmpty()) {
                    this.handleSourceInfoRefreshEndedPlayback();
                    return;
                }
                Pair<Integer, Long> pair = this.getPeriodPosition(timeline2, timeline2.getFirstWindowIndex(this.shuffleModeEnabled), -9223372036854775807L);
                int n4 = (Integer)pair.first;
                long l5 = (Long)pair.second;
                MediaSource.MediaPeriodId mediaPeriodId4 = this.queue.resolveMediaPeriodIdForAds(n4, l5);
                PlaybackInfo playbackInfo = this.playbackInfo;
                long l6 = mediaPeriodId4.isAd() ? l2 : l5;
                this.playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId4, l6, l5);
            }
            return;
        }
        int n5 = this.playbackInfo.periodId.periodIndex;
        long l7 = this.playbackInfo.contentPositionUs;
        if (timeline.isEmpty()) {
            if (!timeline2.isEmpty()) {
                MediaSource.MediaPeriodId mediaPeriodId5 = this.queue.resolveMediaPeriodIdForAds(n5, l7);
                PlaybackInfo playbackInfo = this.playbackInfo;
                if (!mediaPeriodId5.isAd()) {
                    l2 = l7;
                }
                this.playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId5, l2, l7);
            }
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.queue.getFrontPeriod();
        Object object2 = mediaPeriodHolder == null ? timeline.getPeriod((int)n5, (Timeline.Period)this.period, (boolean)true).uid : mediaPeriodHolder.uid;
        int n6 = timeline2.getIndexOfPeriod(object2);
        if (n6 == -1) {
            int n7 = this.resolveSubsequentPeriod(n5, timeline, timeline2);
            if (n7 == -1) {
                this.handleSourceInfoRefreshEndedPlayback();
                return;
            }
            Pair<Integer, Long> pair = this.getPeriodPosition(timeline2, timeline2.getPeriod((int)n7, (Timeline.Period)this.period).windowIndex, -9223372036854775807L);
            int n8 = (Integer)pair.first;
            long l8 = (Long)pair.second;
            MediaSource.MediaPeriodId mediaPeriodId6 = this.queue.resolveMediaPeriodIdForAds(n8, l8);
            timeline2.getPeriod(n8, this.period, true);
            if (mediaPeriodHolder != null) {
                Object object3 = this.period.uid;
                mediaPeriodHolder.info = mediaPeriodHolder.info.copyWithPeriodIndex(-1);
                while (mediaPeriodHolder.next != null) {
                    mediaPeriodHolder = mediaPeriodHolder.next;
                    if (mediaPeriodHolder.uid.equals(object3)) {
                        mediaPeriodHolder.info = this.queue.getUpdatedMediaPeriodInfo(mediaPeriodHolder.info, n8);
                        continue;
                    }
                    mediaPeriodHolder.info = mediaPeriodHolder.info.copyWithPeriodIndex(-1);
                }
            }
            if (!mediaPeriodId6.isAd()) {
                l2 = l8;
            }
            long l9 = this.seekToPeriodPosition(mediaPeriodId6, l2);
            this.playbackInfo = this.playbackInfo.fromNewPosition(mediaPeriodId6, l9, l8);
            return;
        }
        if (n6 != n5) {
            this.playbackInfo = this.playbackInfo.copyWithPeriodIndex(n6);
        }
        if ((mediaPeriodId2 = this.playbackInfo.periodId).isAd() && !(mediaPeriodId = this.queue.resolveMediaPeriodIdForAds(n6, l7)).equals((Object)mediaPeriodId2)) {
            if (!mediaPeriodId.isAd()) {
                l2 = l7;
            }
            long l10 = this.seekToPeriodPosition(mediaPeriodId, l2);
            this.playbackInfo = this.playbackInfo.fromNewPosition(mediaPeriodId, l10, l7);
            return;
        }
        if (!this.queue.updateQueuedPeriods(mediaPeriodId2, this.rendererPositionUs)) {
            this.seekToCurrentPosition(false);
        }
    }

    private boolean isTimelineReady() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        long l2 = mediaPeriodHolder.info.durationUs;
        return l2 == -9223372036854775807L || this.playbackInfo.positionUs < l2 || mediaPeriodHolder.next != null && (mediaPeriodHolder.next.prepared || mediaPeriodHolder.next.info.id.isAd());
        {
        }
    }

    private void maybeContinueLoading() {
        MediaPeriodHolder mediaPeriodHolder = this.queue.getLoadingPeriod();
        long l2 = mediaPeriodHolder.getNextLoadPositionUs();
        if (l2 == Long.MIN_VALUE) {
            this.setIsLoading(false);
            return;
        }
        long l3 = l2 - mediaPeriodHolder.toPeriodTime(this.rendererPositionUs);
        boolean bl = this.loadControl.shouldContinueLoading(l3, this.mediaClock.getPlaybackParameters().speed);
        this.setIsLoading(bl);
        if (bl) {
            mediaPeriodHolder.continueLoading(this.rendererPositionUs);
        }
    }

    private void maybeNotifyPlaybackInfoChanged() {
        if (this.playbackInfoUpdate.hasPendingUpdate(this.playbackInfo)) {
            Handler handler = this.eventHandler;
            int n2 = this.playbackInfoUpdate.operationAcks;
            int n3 = this.playbackInfoUpdate.positionDiscontinuity ? this.playbackInfoUpdate.discontinuityReason : -1;
            handler.obtainMessage(0, n2, n3, (Object)this.playbackInfo).sendToTarget();
            this.playbackInfoUpdate.reset(this.playbackInfo);
        }
    }

    private void maybeThrowPeriodPrepareError() throws IOException {
        MediaPeriodHolder mediaPeriodHolder = this.queue.getLoadingPeriod();
        MediaPeriodHolder mediaPeriodHolder2 = this.queue.getReadingPeriod();
        if (!(mediaPeriodHolder == null || mediaPeriodHolder.prepared || mediaPeriodHolder2 != null && mediaPeriodHolder2.next != mediaPeriodHolder)) {
            Renderer[] arrrenderer = this.enabledRenderers;
            int n2 = arrrenderer.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (arrrenderer[i2].hasReadStreamToEnd()) continue;
                return;
            }
            mediaPeriodHolder.mediaPeriod.maybeThrowPrepareError();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void maybeTriggerPendingMessages(long var1_1, long var3_2) throws ExoPlaybackException {
        block11 : {
            block10 : {
                if (this.pendingMessages.isEmpty() != false) return;
                if (this.playbackInfo.periodId.isAd()) {
                    return;
                }
                if (this.playbackInfo.startPositionUs == var1_1) {
                    --var1_1;
                }
                var5_3 = this.playbackInfo.periodId.periodIndex;
                var6_4 = this.nextPendingMessageIndex;
                if (var6_4 <= 0) break block10;
                var7_5 = (PendingMessageInfo)this.pendingMessages.get(var6_4 - 1);
                ** GOTO lbl14
            }
            block0 : do {
                var7_5 = null;
lbl14: // 3 sources:
                while (var7_5 != null && (var7_5.resolvedPeriodIndex > var5_3 || var7_5.resolvedPeriodIndex == var5_3 && var7_5.resolvedPeriodTimeUs > var1_1)) {
                    this.nextPendingMessageIndex = var11_6 = -1 + this.nextPendingMessageIndex;
                    if (var11_6 <= 0) continue block0;
                    var7_5 = (PendingMessageInfo)this.pendingMessages.get(var11_6 - 1);
                }
                break;
            } while (true);
            if (this.nextPendingMessageIndex >= this.pendingMessages.size()) break block11;
            var8_7 = (PendingMessageInfo)this.pendingMessages.get(this.nextPendingMessageIndex);
            ** GOTO lbl25
        }
        block2 : do {
            var8_7 = null;
lbl25: // 3 sources:
            while (var8_7 != null && var8_7.resolvedPeriodUid != null && (var8_7.resolvedPeriodIndex < var5_3 || var8_7.resolvedPeriodIndex == var5_3 && var8_7.resolvedPeriodTimeUs <= var1_1)) {
                this.nextPendingMessageIndex = var10_8 = 1 + this.nextPendingMessageIndex;
                if (var10_8 >= this.pendingMessages.size()) continue block2;
                var8_7 = (PendingMessageInfo)this.pendingMessages.get(this.nextPendingMessageIndex);
            }
            break;
        } while (true);
        while (var8_7 != null) {
            if (var8_7.resolvedPeriodUid == null) return;
            if (var8_7.resolvedPeriodIndex != var5_3) return;
            if (var8_7.resolvedPeriodTimeUs <= var1_1) return;
            if (var8_7.resolvedPeriodTimeUs > var3_2) return;
            this.sendMessageToTarget(var8_7.message);
            if (!var8_7.message.getDeleteAfterDelivery() && !var8_7.message.isCanceled()) {
                this.nextPendingMessageIndex = 1 + this.nextPendingMessageIndex;
            } else {
                this.pendingMessages.remove(this.nextPendingMessageIndex);
            }
            if (this.nextPendingMessageIndex < this.pendingMessages.size()) {
                var8_7 = (PendingMessageInfo)this.pendingMessages.get(this.nextPendingMessageIndex);
                continue;
            }
            var8_7 = null;
        }
    }

    private void maybeUpdateLoadingPeriod() throws IOException {
        this.queue.reevaluateBuffer(this.rendererPositionUs);
        if (this.queue.shouldLoadNextMediaPeriod()) {
            MediaPeriodInfo mediaPeriodInfo = this.queue.getNextMediaPeriodInfo(this.rendererPositionUs, this.playbackInfo);
            if (mediaPeriodInfo == null) {
                this.mediaSource.maybeThrowSourceInfoRefreshError();
                return;
            }
            Object object = this.playbackInfo.timeline.getPeriod((int)mediaPeriodInfo.id.periodIndex, (Timeline.Period)this.period, (boolean)true).uid;
            this.queue.enqueueNextMediaPeriod(this.rendererCapabilities, this.trackSelector, this.loadControl.getAllocator(), this.mediaSource, object, mediaPeriodInfo).prepare((MediaPeriod.Callback)this, mediaPeriodInfo.startPositionUs);
            this.setIsLoading(true);
        }
    }

    private void prepareInternal(MediaSource mediaSource, boolean bl, boolean bl2) {
        this.pendingPrepareCount = 1 + this.pendingPrepareCount;
        this.resetInternal(true, bl, bl2);
        this.loadControl.onPrepared();
        this.mediaSource = mediaSource;
        this.setState(2);
        mediaSource.prepareSource(this.player, true, (MediaSource.SourceInfoRefreshListener)this);
        this.handler.sendEmptyMessage(2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void releaseInternal() {
        this.resetInternal(true, true, true);
        this.loadControl.onReleased();
        this.setState(1);
        if (Build.VERSION.SDK_INT >= 18) {
            this.internalPlaybackThread.quitSafely();
        } else {
            this.internalPlaybackThread.quit();
        }
        ExoPlayerImplInternal exoPlayerImplInternal = this;
        synchronized (exoPlayerImplInternal) {
            this.released = true;
            this.notifyAll();
            return;
        }
    }

    private boolean rendererWaitingForNextStream(Renderer renderer) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.getReadingPeriod();
        return mediaPeriodHolder.next != null && mediaPeriodHolder.next.prepared && renderer.hasReadStreamToEnd();
    }

    private void reselectTracksInternal() throws ExoPlaybackException {
        if (!this.queue.hasPlayingPeriod()) {
            return;
        }
        float f2 = this.mediaClock.getPlaybackParameters().speed;
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        MediaPeriodHolder mediaPeriodHolder2 = this.queue.getReadingPeriod();
        boolean bl = true;
        while (mediaPeriodHolder != null) {
            if (!mediaPeriodHolder.prepared) {
                return;
            }
            if (mediaPeriodHolder.selectTracks(f2)) {
                if (bl) {
                    Renderer[] arrrenderer;
                    MediaPeriodHolder mediaPeriodHolder3 = this.queue.getPlayingPeriod();
                    boolean bl2 = this.queue.removeAfter(mediaPeriodHolder3);
                    boolean[] arrbl = new boolean[this.renderers.length];
                    long l2 = mediaPeriodHolder3.applyTrackSelection(this.playbackInfo.positionUs, bl2, arrbl);
                    this.updateLoadControlTrackSelection(mediaPeriodHolder3.trackGroups, mediaPeriodHolder3.trackSelectorResult);
                    if (this.playbackInfo.playbackState != 4 && l2 != this.playbackInfo.positionUs) {
                        PlaybackInfo playbackInfo = this.playbackInfo;
                        this.playbackInfo = playbackInfo.fromNewPosition(playbackInfo.periodId, l2, this.playbackInfo.contentPositionUs);
                        this.playbackInfoUpdate.setPositionDiscontinuity(4);
                        this.resetRendererPosition(l2);
                    }
                    boolean[] arrbl2 = new boolean[this.renderers.length];
                    int n2 = 0;
                    for (int i2 = 0; i2 < (arrrenderer = this.renderers).length; ++i2) {
                        Renderer renderer = arrrenderer[i2];
                        boolean bl3 = renderer.getState() != 0;
                        arrbl2[i2] = bl3;
                        SampleStream sampleStream = mediaPeriodHolder3.sampleStreams[i2];
                        if (sampleStream != null) {
                            ++n2;
                        }
                        if (!arrbl2[i2]) continue;
                        if (sampleStream != renderer.getStream()) {
                            this.disableRenderer(renderer);
                            continue;
                        }
                        if (!arrbl[i2]) continue;
                        renderer.resetPosition(this.rendererPositionUs);
                    }
                    this.playbackInfo = this.playbackInfo.copyWithTrackInfo(mediaPeriodHolder3.trackGroups, mediaPeriodHolder3.trackSelectorResult);
                    this.enableRenderers(arrbl2, n2);
                } else {
                    this.queue.removeAfter(mediaPeriodHolder);
                    if (mediaPeriodHolder.prepared) {
                        mediaPeriodHolder.applyTrackSelection(Math.max((long)mediaPeriodHolder.info.startPositionUs, (long)mediaPeriodHolder.toPeriodTime(this.rendererPositionUs)), false);
                        this.updateLoadControlTrackSelection(mediaPeriodHolder.trackGroups, mediaPeriodHolder.trackSelectorResult);
                    }
                }
                if (this.playbackInfo.playbackState != 4) {
                    this.maybeContinueLoading();
                    this.updatePlaybackPositions();
                    this.handler.sendEmptyMessage(2);
                }
                return;
            }
            if (mediaPeriodHolder == mediaPeriodHolder2) {
                bl = false;
            }
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
    }

    private void resetInternal(boolean bl, boolean bl2, boolean bl3) {
        PlaybackInfo playbackInfo;
        MediaSource mediaSource;
        this.handler.removeMessages(2);
        this.rebuffering = false;
        this.mediaClock.stop();
        this.rendererPositionUs = 0L;
        for (Renderer renderer : this.enabledRenderers) {
            void var26_8;
            try {
                this.disableRenderer(renderer);
                continue;
            }
            catch (RuntimeException runtimeException) {
            }
            catch (ExoPlaybackException exoPlaybackException) {
                // empty catch block
            }
            Log.e((String)TAG, (String)"Stop failed.", (Throwable)var26_8);
        }
        this.enabledRenderers = new Renderer[0];
        this.queue.clear(bl2 ^ true);
        this.setIsLoading(false);
        if (bl2) {
            this.pendingInitialSeekPosition = null;
        }
        if (bl3) {
            this.queue.setTimeline(Timeline.EMPTY);
            Iterator iterator = this.pendingMessages.iterator();
            while (iterator.hasNext()) {
                ((PendingMessageInfo)iterator.next()).message.markAsProcessed(false);
            }
            this.pendingMessages.clear();
            this.nextPendingMessageIndex = 0;
        }
        Timeline timeline = bl3 ? Timeline.EMPTY : this.playbackInfo.timeline;
        Timeline timeline2 = timeline;
        Object object = bl3 ? null : this.playbackInfo.manifest;
        MediaSource.MediaPeriodId mediaPeriodId = bl2 ? new MediaSource.MediaPeriodId(this.getFirstPeriodIndex()) : this.playbackInfo.periodId;
        MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
        long l2 = -9223372036854775807L;
        long l3 = bl2 ? l2 : this.playbackInfo.positionUs;
        if (!bl2) {
            l2 = this.playbackInfo.contentPositionUs;
        }
        long l4 = l2;
        int n2 = this.playbackInfo.playbackState;
        TrackGroupArray trackGroupArray = bl3 ? TrackGroupArray.EMPTY : this.playbackInfo.trackGroups;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        TrackSelectorResult trackSelectorResult = bl3 ? this.emptyTrackSelectorResult : this.playbackInfo.trackSelectorResult;
        this.playbackInfo = playbackInfo = new PlaybackInfo(timeline2, object, mediaPeriodId2, l3, l4, n2, false, trackGroupArray2, trackSelectorResult);
        if (bl && (mediaSource = this.mediaSource) != null) {
            mediaSource.releaseSource((MediaSource.SourceInfoRefreshListener)this);
            this.mediaSource = null;
        }
    }

    private void resetRendererPosition(long l2) throws ExoPlaybackException {
        if (this.queue.hasPlayingPeriod()) {
            l2 = this.queue.getPlayingPeriod().toRendererTime(l2);
        }
        this.rendererPositionUs = l2;
        this.mediaClock.resetPosition(l2);
        Renderer[] arrrenderer = this.enabledRenderers;
        int n2 = arrrenderer.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrrenderer[i2].resetPosition(this.rendererPositionUs);
        }
    }

    private boolean resolvePendingMessagePosition(PendingMessageInfo pendingMessageInfo) {
        if (pendingMessageInfo.resolvedPeriodUid == null) {
            Pair<Integer, Long> pair = this.resolveSeekPosition(new SeekPosition(pendingMessageInfo.message.getTimeline(), pendingMessageInfo.message.getWindowIndex(), C.msToUs((long)pendingMessageInfo.message.getPositionMs())), false);
            if (pair == null) {
                return false;
            }
            pendingMessageInfo.setResolvedPosition((Integer)pair.first, (Long)pair.second, this.playbackInfo.timeline.getPeriod((int)((Integer)pair.first).intValue(), (Timeline.Period)this.period, (boolean)true).uid);
            return true;
        }
        int n2 = this.playbackInfo.timeline.getIndexOfPeriod(pendingMessageInfo.resolvedPeriodUid);
        if (n2 == -1) {
            return false;
        }
        pendingMessageInfo.resolvedPeriodIndex = n2;
        return true;
    }

    private void resolvePendingMessagePositions() {
        for (int i2 = -1 + this.pendingMessages.size(); i2 >= 0; --i2) {
            if (this.resolvePendingMessagePosition((PendingMessageInfo)this.pendingMessages.get(i2))) continue;
            ((PendingMessageInfo)this.pendingMessages.get((int)i2)).message.markAsProcessed(false);
            this.pendingMessages.remove(i2);
        }
        Collections.sort(this.pendingMessages);
    }

    private Pair<Integer, Long> resolveSeekPosition(SeekPosition seekPosition, boolean bl) {
        int n2;
        Pair<Integer, Long> pair;
        Timeline timeline;
        Timeline timeline2;
        block6 : {
            timeline = this.playbackInfo.timeline;
            timeline2 = seekPosition.timeline;
            if (timeline.isEmpty()) {
                return null;
            }
            if (timeline2.isEmpty()) {
                timeline2 = timeline;
            }
            try {
                Timeline.Window window = this.window;
                Timeline.Period period = this.period;
                int n3 = seekPosition.windowIndex;
                long l2 = seekPosition.windowPositionUs;
                pair = timeline2.getPeriodPosition(window, period, n3, l2);
                if (timeline != timeline2) break block6;
                return pair;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw new IllegalSeekPositionException(timeline, seekPosition.windowIndex, seekPosition.windowPositionUs);
            }
        }
        int n4 = timeline.getIndexOfPeriod(timeline2.getPeriod((int)((Integer)pair.first).intValue(), (Timeline.Period)this.period, (boolean)true).uid);
        if (n4 != -1) {
            return Pair.create((Object)n4, (Object)pair.second);
        }
        if (bl && (n2 = this.resolveSubsequentPeriod((Integer)pair.first, timeline2, timeline)) != -1) {
            return this.getPeriodPosition(timeline, timeline.getPeriod((int)n2, (Timeline.Period)this.period).windowIndex, -9223372036854775807L);
        }
        return null;
    }

    private int resolveSubsequentPeriod(int n2, Timeline timeline, Timeline timeline2) {
        int n3 = timeline.getPeriodCount();
        int n4 = n2;
        int n5 = -1;
        for (int i2 = 0; i2 < n3 && n5 == -1; ++i2) {
            if ((n4 = timeline.getNextPeriodIndex(n4, this.period, this.window, this.repeatMode, this.shuffleModeEnabled)) == -1) {
                return n5;
            }
            n5 = timeline2.getIndexOfPeriod(timeline.getPeriod((int)n4, (Timeline.Period)this.period, (boolean)true).uid);
        }
        return n5;
    }

    private void scheduleNextWork(long l2, long l3) {
        this.handler.removeMessages(2);
        this.handler.sendEmptyMessageAtTime(2, l2 + l3);
    }

    private void seekToCurrentPosition(boolean bl) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.queue.getPlayingPeriod().info.id;
        long l2 = this.seekToPeriodPosition(mediaPeriodId, this.playbackInfo.positionUs, true);
        if (l2 != this.playbackInfo.positionUs) {
            PlaybackInfo playbackInfo = this.playbackInfo;
            this.playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId, l2, playbackInfo.contentPositionUs);
            if (bl) {
                this.playbackInfoUpdate.setPositionDiscontinuity(4);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private void seekToInternal(SeekPosition var1_1) throws ExoPlaybackException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 5[SIMPLE_IF_TAKEN]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private long seekToPeriodPosition(MediaSource.MediaPeriodId mediaPeriodId, long l2) throws ExoPlaybackException {
        boolean bl = this.queue.getPlayingPeriod() != this.queue.getReadingPeriod();
        return this.seekToPeriodPosition(mediaPeriodId, l2, bl);
    }

    private long seekToPeriodPosition(MediaSource.MediaPeriodId mediaPeriodId, long l2, boolean bl) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolder;
        this.stopRenderers();
        this.rebuffering = false;
        this.setState(2);
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder = this.queue.getPlayingPeriod();
        while (mediaPeriodHolder2 != null) {
            if (this.shouldKeepPeriodHolder(mediaPeriodId, l2, mediaPeriodHolder2)) {
                this.queue.removeAfter(mediaPeriodHolder2);
                break;
            }
            mediaPeriodHolder2 = this.queue.advancePlayingPeriod();
        }
        if (mediaPeriodHolder != mediaPeriodHolder2 || bl) {
            Renderer[] arrrenderer = this.enabledRenderers;
            int n2 = arrrenderer.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.disableRenderer(arrrenderer[i2]);
            }
            this.enabledRenderers = new Renderer[0];
            mediaPeriodHolder = null;
        }
        if (mediaPeriodHolder2 != null) {
            this.updatePlayingPeriodRenderers(mediaPeriodHolder);
            if (mediaPeriodHolder2.hasEnabledTracks) {
                long l3 = mediaPeriodHolder2.mediaPeriod.seekToUs(l2);
                mediaPeriodHolder2.mediaPeriod.discardBuffer(l3 - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
                l2 = l3;
            }
            this.resetRendererPosition(l2);
            this.maybeContinueLoading();
        } else {
            this.queue.clear(true);
            this.resetRendererPosition(l2);
        }
        this.handler.sendEmptyMessage(2);
        return l2;
    }

    private void sendMessageInternal(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.getPositionMs() == -9223372036854775807L) {
            this.sendMessageToTarget(playerMessage);
            return;
        }
        if (this.mediaSource != null && this.pendingPrepareCount <= 0) {
            PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
            if (this.resolvePendingMessagePosition(pendingMessageInfo)) {
                this.pendingMessages.add((Object)pendingMessageInfo);
                Collections.sort(this.pendingMessages);
                return;
            }
            playerMessage.markAsProcessed(false);
            return;
        }
        this.pendingMessages.add((Object)new PendingMessageInfo(playerMessage));
    }

    private void sendMessageToTarget(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.getHandler().getLooper() == this.handler.getLooper()) {
            this.deliverMessage(playerMessage);
            if (this.playbackInfo.playbackState == 3 || this.playbackInfo.playbackState == 2) {
                this.handler.sendEmptyMessage(2);
                return;
            }
        } else {
            this.handler.obtainMessage(15, (Object)playerMessage).sendToTarget();
        }
    }

    private void sendMessageToTargetThread(final PlayerMessage playerMessage) {
        playerMessage.getHandler().post(new Runnable(){

            public void run() {
                try {
                    ExoPlayerImplInternal.this.deliverMessage(playerMessage);
                    return;
                }
                catch (ExoPlaybackException exoPlaybackException) {
                    Log.e((String)ExoPlayerImplInternal.TAG, (String)"Unexpected error delivering message on external thread.", (Throwable)exoPlaybackException);
                    throw new RuntimeException((Throwable)exoPlaybackException);
                }
            }
        });
    }

    private void setIsLoading(boolean bl) {
        if (this.playbackInfo.isLoading != bl) {
            this.playbackInfo = this.playbackInfo.copyWithIsLoading(bl);
        }
    }

    private void setPlayWhenReadyInternal(boolean bl) throws ExoPlaybackException {
        this.rebuffering = false;
        this.playWhenReady = bl;
        if (!bl) {
            this.stopRenderers();
            this.updatePlaybackPositions();
            return;
        }
        if (this.playbackInfo.playbackState == 3) {
            this.startRenderers();
            this.handler.sendEmptyMessage(2);
            return;
        }
        if (this.playbackInfo.playbackState == 2) {
            this.handler.sendEmptyMessage(2);
        }
    }

    private void setPlaybackParametersInternal(PlaybackParameters playbackParameters) {
        this.mediaClock.setPlaybackParameters(playbackParameters);
    }

    private void setRepeatModeInternal(int n2) throws ExoPlaybackException {
        this.repeatMode = n2;
        if (!this.queue.updateRepeatMode(n2)) {
            this.seekToCurrentPosition(true);
        }
    }

    private void setSeekParametersInternal(SeekParameters seekParameters) {
        this.seekParameters = seekParameters;
    }

    private void setShuffleModeEnabledInternal(boolean bl) throws ExoPlaybackException {
        this.shuffleModeEnabled = bl;
        if (!this.queue.updateShuffleModeEnabled(bl)) {
            this.seekToCurrentPosition(true);
        }
    }

    private void setState(int n2) {
        if (this.playbackInfo.playbackState != n2) {
            this.playbackInfo = this.playbackInfo.copyWithPlaybackState(n2);
        }
    }

    private boolean shouldKeepPeriodHolder(MediaSource.MediaPeriodId mediaPeriodId, long l2, MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodId.equals((Object)mediaPeriodHolder.info.id) && mediaPeriodHolder.prepared) {
            this.playbackInfo.timeline.getPeriod(mediaPeriodHolder.info.id.periodIndex, this.period);
            int n2 = this.period.getAdGroupIndexAfterPositionUs(l2);
            if (n2 == -1 || this.period.getAdGroupTimeUs(n2) == mediaPeriodHolder.info.endPositionUs) {
                return true;
            }
        }
        return false;
    }

    private boolean shouldTransitionToReadyState(boolean bl) {
        boolean bl2;
        block7 : {
            block6 : {
                if (this.enabledRenderers.length == 0) {
                    return this.isTimelineReady();
                }
                if (!bl) {
                    return false;
                }
                if (!this.playbackInfo.isLoading) {
                    return true;
                }
                MediaPeriodHolder mediaPeriodHolder = this.queue.getLoadingPeriod();
                long l2 = mediaPeriodHolder.getBufferedPositionUs(true ^ mediaPeriodHolder.info.isFinal);
                if (l2 == Long.MIN_VALUE) break block6;
                boolean bl3 = this.loadControl.shouldStartPlayback(l2 - mediaPeriodHolder.toPeriodTime(this.rendererPositionUs), this.mediaClock.getPlaybackParameters().speed, this.rebuffering);
                bl2 = false;
                if (!bl3) break block7;
            }
            bl2 = true;
        }
        return bl2;
    }

    private void startRenderers() throws ExoPlaybackException {
        this.rebuffering = false;
        this.mediaClock.start();
        Renderer[] arrrenderer = this.enabledRenderers;
        int n2 = arrrenderer.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrrenderer[i2].start();
        }
    }

    private void stopInternal(boolean bl, boolean bl2) {
        this.resetInternal(true, bl, bl);
        this.playbackInfoUpdate.incrementPendingOperationAcks(bl2 + this.pendingPrepareCount);
        this.pendingPrepareCount = 0;
        this.loadControl.onStopped();
        this.setState(1);
    }

    private void stopRenderers() throws ExoPlaybackException {
        this.mediaClock.stop();
        Renderer[] arrrenderer = this.enabledRenderers;
        int n2 = arrrenderer.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.ensureStopped(arrrenderer[i2]);
        }
    }

    private void updateLoadControlTrackSelection(TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.loadControl.onTracksSelected(this.renderers, trackGroupArray, trackSelectorResult.selections);
    }

    private void updatePeriods() throws ExoPlaybackException, IOException {
        MediaSource mediaSource = this.mediaSource;
        if (mediaSource == null) {
            return;
        }
        if (this.pendingPrepareCount > 0) {
            mediaSource.maybeThrowSourceInfoRefreshError();
            return;
        }
        this.maybeUpdateLoadingPeriod();
        MediaPeriodHolder mediaPeriodHolder = this.queue.getLoadingPeriod();
        if (mediaPeriodHolder != null && !mediaPeriodHolder.isFullyBuffered()) {
            if (!this.playbackInfo.isLoading) {
                this.maybeContinueLoading();
            }
        } else {
            this.setIsLoading(false);
        }
        if (!this.queue.hasPlayingPeriod()) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.queue.getPlayingPeriod();
        MediaPeriodHolder mediaPeriodHolder3 = this.queue.getReadingPeriod();
        boolean bl = false;
        while (this.playWhenReady && mediaPeriodHolder2 != mediaPeriodHolder3 && this.rendererPositionUs >= mediaPeriodHolder2.next.rendererPositionOffsetUs) {
            if (bl) {
                this.maybeNotifyPlaybackInfoChanged();
            }
            int n2 = mediaPeriodHolder2.info.isLastInTimelinePeriod ? 0 : 3;
            MediaPeriodHolder mediaPeriodHolder4 = this.queue.advancePlayingPeriod();
            this.updatePlayingPeriodRenderers(mediaPeriodHolder2);
            this.playbackInfo = this.playbackInfo.fromNewPosition(mediaPeriodHolder4.info.id, mediaPeriodHolder4.info.startPositionUs, mediaPeriodHolder4.info.contentPositionUs);
            this.playbackInfoUpdate.setPositionDiscontinuity(n2);
            this.updatePlaybackPositions();
            mediaPeriodHolder2 = mediaPeriodHolder4;
            bl = true;
        }
        boolean bl2 = mediaPeriodHolder3.info.isFinal;
        if (bl2) {
            Renderer[] arrrenderer;
            for (int i2 = 0; i2 < (arrrenderer = this.renderers).length; ++i2) {
                Renderer renderer = arrrenderer[i2];
                SampleStream sampleStream = mediaPeriodHolder3.sampleStreams[i2];
                if (sampleStream == null || renderer.getStream() != sampleStream || !renderer.hasReadStreamToEnd()) continue;
                renderer.setCurrentStreamFinal();
            }
            return;
        }
        if (mediaPeriodHolder3.next != null) {
            Renderer[] arrrenderer;
            Renderer[] arrrenderer2;
            if (!mediaPeriodHolder3.next.prepared) {
                return;
            }
            for (int i3 = 0; i3 < (arrrenderer2 = this.renderers).length; ++i3) {
                Renderer renderer = arrrenderer2[i3];
                SampleStream sampleStream = mediaPeriodHolder3.sampleStreams[i3];
                if (renderer.getStream() == sampleStream) {
                    if (sampleStream == null || renderer.hasReadStreamToEnd()) continue;
                    return;
                }
                return;
            }
            TrackSelectorResult trackSelectorResult = mediaPeriodHolder3.trackSelectorResult;
            MediaPeriodHolder mediaPeriodHolder5 = this.queue.advanceReadingPeriod();
            TrackSelectorResult trackSelectorResult2 = mediaPeriodHolder5.trackSelectorResult;
            boolean bl3 = mediaPeriodHolder5.mediaPeriod.readDiscontinuity() != -9223372036854775807L;
            for (int i4 = 0; i4 < (arrrenderer = this.renderers).length; ++i4) {
                Renderer renderer = arrrenderer[i4];
                if (!trackSelectorResult.isRendererEnabled(i4)) continue;
                if (!bl3) {
                    if (renderer.isCurrentStreamFinal()) continue;
                    TrackSelection trackSelection = trackSelectorResult2.selections.get(i4);
                    boolean bl4 = trackSelectorResult2.isRendererEnabled(i4);
                    boolean bl5 = this.rendererCapabilities[i4].getTrackType() == 5;
                    RendererConfiguration rendererConfiguration = trackSelectorResult.rendererConfigurations[i4];
                    RendererConfiguration rendererConfiguration2 = trackSelectorResult2.rendererConfigurations[i4];
                    if (bl4 && rendererConfiguration2.equals((Object)rendererConfiguration) && !bl5) {
                        renderer.replaceStream(ExoPlayerImplInternal.getFormats(trackSelection), mediaPeriodHolder5.sampleStreams[i4], mediaPeriodHolder5.getRendererOffset());
                        continue;
                    }
                }
                renderer.setCurrentStreamFinal();
            }
        }
    }

    private void updatePlaybackPositions() throws ExoPlaybackException {
        if (!this.queue.hasPlayingPeriod()) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.queue.getPlayingPeriod();
        long l2 = mediaPeriodHolder.mediaPeriod.readDiscontinuity();
        if (l2 != -9223372036854775807L) {
            this.resetRendererPosition(l2);
            if (l2 != this.playbackInfo.positionUs) {
                PlaybackInfo playbackInfo = this.playbackInfo;
                this.playbackInfo = playbackInfo.fromNewPosition(playbackInfo.periodId, l2, this.playbackInfo.contentPositionUs);
                this.playbackInfoUpdate.setPositionDiscontinuity(4);
            }
        } else {
            long l3;
            this.rendererPositionUs = l3 = this.mediaClock.syncAndGetPositionUs();
            long l4 = mediaPeriodHolder.toPeriodTime(l3);
            this.maybeTriggerPendingMessages(this.playbackInfo.positionUs, l4);
            this.playbackInfo.positionUs = l4;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        long l5 = this.enabledRenderers.length == 0 ? mediaPeriodHolder.info.durationUs : mediaPeriodHolder.getBufferedPositionUs(true);
        playbackInfo.bufferedPositionUs = l5;
    }

    private void updatePlayingPeriodRenderers(MediaPeriodHolder mediaPeriodHolder) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolder2 = this.queue.getPlayingPeriod();
        if (mediaPeriodHolder2 != null) {
            Renderer[] arrrenderer;
            if (mediaPeriodHolder == mediaPeriodHolder2) {
                return;
            }
            boolean[] arrbl = new boolean[this.renderers.length];
            int n2 = 0;
            for (int i2 = 0; i2 < (arrrenderer = this.renderers).length; ++i2) {
                Renderer renderer = arrrenderer[i2];
                boolean bl = renderer.getState() != 0;
                arrbl[i2] = bl;
                if (mediaPeriodHolder2.trackSelectorResult.isRendererEnabled(i2)) {
                    ++n2;
                }
                if (!arrbl[i2] || mediaPeriodHolder2.trackSelectorResult.isRendererEnabled(i2) && (!renderer.isCurrentStreamFinal() || renderer.getStream() != mediaPeriodHolder.sampleStreams[i2])) continue;
                this.disableRenderer(renderer);
            }
            this.playbackInfo = this.playbackInfo.copyWithTrackInfo(mediaPeriodHolder2.trackGroups, mediaPeriodHolder2.trackSelectorResult);
            this.enableRenderers(arrbl, n2);
        }
    }

    private void updateTrackSelectionPlaybackSpeed(float f2) {
        MediaPeriodHolder mediaPeriodHolder = this.queue.getFrontPeriod();
        while (mediaPeriodHolder != null) {
            if (mediaPeriodHolder.trackSelectorResult != null) {
                for (TrackSelection trackSelection : mediaPeriodHolder.trackSelectorResult.selections.getAll()) {
                    if (trackSelection == null) continue;
                    trackSelection.onPlaybackSpeed(f2);
                }
            }
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
    }

    public final Looper getPlaybackLooper() {
        return this.internalPlaybackThread.getLooper();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean handleMessage(Message message) {
        try {
            block22 : {
                boolean bl;
                boolean bl2;
                boolean bl3;
                MediaSource mediaSource;
                boolean bl4;
                switch (message.what) {
                    case 15: {
                        this.sendMessageToTargetThread((PlayerMessage)message.obj);
                        break block22;
                    }
                    case 14: {
                        this.sendMessageInternal((PlayerMessage)message.obj);
                        break block22;
                    }
                    case 13: {
                        bl3 = message.arg1 != 0;
                    }
                    case 12: {
                        this.setRepeatModeInternal(message.arg1);
                        break block22;
                    }
                    case 11: {
                        this.reselectTracksInternal();
                        break block22;
                    }
                    case 10: {
                        this.handleContinueLoadingRequested((MediaPeriod)message.obj);
                        break block22;
                    }
                    case 9: {
                        this.handlePeriodPrepared((MediaPeriod)message.obj);
                        break block22;
                    }
                    case 8: {
                        this.handleSourceInfoRefreshed((MediaSourceRefreshInfo)message.obj);
                        break block22;
                    }
                    case 7: {
                        this.releaseInternal();
                        return true;
                    }
                    case 6: {
                        bl = message.arg1 != 0;
                    }
                    case 5: {
                        this.setSeekParametersInternal((SeekParameters)message.obj);
                        break block22;
                    }
                    case 4: {
                        this.setPlaybackParametersInternal((PlaybackParameters)message.obj);
                        break block22;
                    }
                    case 3: {
                        this.seekToInternal((SeekPosition)message.obj);
                        break block22;
                    }
                    case 2: {
                        this.doSomeWork();
                        break block22;
                    }
                    case 1: {
                        bl4 = message.arg1 != 0;
                    }
                    case 0: {
                        mediaSource = (MediaSource)message.obj;
                        bl2 = message.arg1 != 0;
                    }
                    default: {
                        return false;
                    }
                }
                this.setShuffleModeEnabledInternal(bl3);
                break block22;
                this.stopInternal(bl, true);
                break block22;
                this.setPlayWhenReadyInternal(bl4);
                break block22;
                boolean bl5 = message.arg2 != 0;
                this.prepareInternal(mediaSource, bl2, bl5);
            }
            this.maybeNotifyPlaybackInfoChanged();
            return true;
        }
        catch (RuntimeException runtimeException) {
            Log.e((String)TAG, (String)"Internal runtime error.", (Throwable)runtimeException);
            this.stopInternal(false, false);
            this.eventHandler.obtainMessage(2, (Object)ExoPlaybackException.createForUnexpected(runtimeException)).sendToTarget();
            this.maybeNotifyPlaybackInfoChanged();
            return true;
        }
        catch (IOException iOException) {
            Log.e((String)TAG, (String)"Source error.", (Throwable)iOException);
            this.stopInternal(false, false);
            this.eventHandler.obtainMessage(2, (Object)ExoPlaybackException.createForSource(iOException)).sendToTarget();
            this.maybeNotifyPlaybackInfoChanged();
            return true;
        }
        catch (ExoPlaybackException exoPlaybackException) {
            Log.e((String)TAG, (String)"Playback error.", (Throwable)exoPlaybackException);
            this.stopInternal(false, false);
            this.eventHandler.obtainMessage(2, (Object)exoPlaybackException).sendToTarget();
            this.maybeNotifyPlaybackInfoChanged();
            return true;
        }
    }

    public final void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(10, (Object)mediaPeriod).sendToTarget();
    }

    @Override
    public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.eventHandler.obtainMessage(1, (Object)playbackParameters).sendToTarget();
        this.updateTrackSelectionPlaybackSpeed(playbackParameters.speed);
    }

    public final void onPrepared(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(9, (Object)mediaPeriod).sendToTarget();
    }

    public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline, Object object) {
        this.handler.obtainMessage(8, new MediaSourceRefreshInfo(mediaSource, timeline, object)).sendToTarget();
    }

    @Override
    public final void onTrackSelectionsInvalidated() {
        this.handler.sendEmptyMessage(11);
    }

    public final void prepare(MediaSource mediaSource, boolean bl, boolean bl2) {
        this.handler.obtainMessage(0, (int)bl, (int)bl2, (Object)mediaSource).sendToTarget();
    }

    /*
     * Exception decompiling
     */
    public final void release() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : LLOAD : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public final void seekTo(Timeline timeline, int n2, long l2) {
        this.handler.obtainMessage(3, new SeekPosition(timeline, n2, l2)).sendToTarget();
    }

    public final void sendMessage(PlayerMessage playerMessage) {
        ExoPlayerImplInternal exoPlayerImplInternal = this;
        synchronized (exoPlayerImplInternal) {
            if (this.released) {
                Log.w((String)TAG, (String)"Ignoring messages sent after release.");
                playerMessage.markAsProcessed(false);
                return;
            }
            this.handler.obtainMessage(14, (Object)playerMessage).sendToTarget();
            return;
        }
    }

    public final void setPlayWhenReady(boolean bl) {
        this.handler.obtainMessage(1, (int)bl, 0).sendToTarget();
    }

    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.handler.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public final void setRepeatMode(int n2) {
        this.handler.obtainMessage(12, n2, 0).sendToTarget();
    }

    public final void setSeekParameters(SeekParameters seekParameters) {
        this.handler.obtainMessage(5, (Object)seekParameters).sendToTarget();
    }

    public final void setShuffleModeEnabled(boolean bl) {
        this.handler.obtainMessage(13, (int)bl, 0).sendToTarget();
    }

    public final void stop(boolean bl) {
        this.handler.obtainMessage(6, (int)bl, 0).sendToTarget();
    }

    private static final class MediaSourceRefreshInfo {
        public final Object manifest;
        public final MediaSource source;
        public final Timeline timeline;

        public MediaSourceRefreshInfo(MediaSource mediaSource, Timeline timeline, Object object) {
            this.source = mediaSource;
            this.timeline = timeline;
            this.manifest = object;
        }
    }

    private static final class PendingMessageInfo
    implements Comparable<PendingMessageInfo> {
        public final PlayerMessage message;
        public int resolvedPeriodIndex;
        public long resolvedPeriodTimeUs;
        public Object resolvedPeriodUid;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.message = playerMessage;
        }

        public final int compareTo(PendingMessageInfo pendingMessageInfo) {
            boolean bl;
            Object object = this.resolvedPeriodUid;
            int n2 = 1;
            boolean bl2 = object == null;
            if (bl2 != (bl = pendingMessageInfo.resolvedPeriodUid == null)) {
                if (object != null) {
                    n2 = -1;
                }
                return n2;
            }
            if (object == null) {
                return 0;
            }
            int n3 = this.resolvedPeriodIndex - pendingMessageInfo.resolvedPeriodIndex;
            if (n3 != 0) {
                return n3;
            }
            return Util.compareLong(this.resolvedPeriodTimeUs, pendingMessageInfo.resolvedPeriodTimeUs);
        }

        public final void setResolvedPosition(int n2, long l2, Object object) {
            this.resolvedPeriodIndex = n2;
            this.resolvedPeriodTimeUs = l2;
            this.resolvedPeriodUid = object;
        }
    }

    private static final class PlaybackInfoUpdate {
        private int discontinuityReason;
        private PlaybackInfo lastPlaybackInfo;
        private int operationAcks;
        private boolean positionDiscontinuity;

        private PlaybackInfoUpdate() {
        }

        public final boolean hasPendingUpdate(PlaybackInfo playbackInfo) {
            return playbackInfo != this.lastPlaybackInfo || this.operationAcks > 0 || this.positionDiscontinuity;
            {
            }
        }

        public final void incrementPendingOperationAcks(int n2) {
            this.operationAcks = n2 + this.operationAcks;
        }

        public final void reset(PlaybackInfo playbackInfo) {
            this.lastPlaybackInfo = playbackInfo;
            this.operationAcks = 0;
            this.positionDiscontinuity = false;
        }

        public final void setPositionDiscontinuity(int n2) {
            boolean bl = this.positionDiscontinuity;
            boolean bl2 = true;
            if (bl && this.discontinuityReason != 4) {
                if (n2 != 4) {
                    bl2 = false;
                }
                Assertions.checkArgument((boolean)bl2);
                return;
            }
            this.positionDiscontinuity = bl2;
            this.discontinuityReason = n2;
        }
    }

    private static final class SeekPosition {
        public final Timeline timeline;
        public final int windowIndex;
        public final long windowPositionUs;

        public SeekPosition(Timeline timeline, int n2, long l2) {
            this.timeline = timeline;
            this.windowIndex = n2;
            this.windowPositionUs = l2;
        }
    }

}

