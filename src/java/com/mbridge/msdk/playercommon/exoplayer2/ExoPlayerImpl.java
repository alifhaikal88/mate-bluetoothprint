/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.util.Log
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer$ExoPlayerMessage
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerImplInternal
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerLibraryInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.IllegalSeekPositionException
 *  com.mbridge.msdk.playercommon.exoplayer2.LoadControl
 *  com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.Player
 *  com.mbridge.msdk.playercommon.exoplayer2.Player$EventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.Player$TextComponent
 *  com.mbridge.msdk.playercommon.exoplayer2.Player$VideoComponent
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage$Sender
 *  com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage$Target
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Clock
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayDeque
 *  java.util.Iterator
 *  java.util.Set
 *  java.util.concurrent.CopyOnWriteArraySet
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerImplInternal;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerLibraryInfo;
import com.mbridge.msdk.playercommon.exoplayer2.IllegalSeekPositionException;
import com.mbridge.msdk.playercommon.exoplayer2.LoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackInfo;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Player;
import com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectorResult;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

final class ExoPlayerImpl
implements ExoPlayer {
    private static final String TAG = "ExoPlayerImpl";
    private final TrackSelectorResult emptyTrackSelectorResult;
    private final Handler eventHandler;
    private boolean hasPendingPrepare;
    private boolean hasPendingSeek;
    private final ExoPlayerImplInternal internalPlayer;
    private final Handler internalPlayerHandler;
    private final CopyOnWriteArraySet<Player.EventListener> listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    private int pendingOperationAcks;
    private final ArrayDeque<PlaybackInfoUpdate> pendingPlaybackInfoUpdates;
    private final Timeline.Period period;
    private boolean playWhenReady;
    private ExoPlaybackException playbackError;
    private PlaybackInfo playbackInfo;
    private PlaybackParameters playbackParameters;
    private final Renderer[] renderers;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private final TrackSelector trackSelector;
    private final Timeline.Window window;

    public ExoPlayerImpl(Renderer[] arrrenderer, TrackSelector trackSelector, LoadControl loadControl, Clock clock) {
        Handler handler;
        ExoPlayerImplInternal exoPlayerImplInternal;
        PlaybackInfo playbackInfo;
        TrackSelectorResult trackSelectorResult;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Init ");
        stringBuilder.append(Integer.toHexString((int)System.identityHashCode((Object)this)));
        stringBuilder.append(" [");
        stringBuilder.append("ExoPlayerLib/2.8.4");
        stringBuilder.append("] [");
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append("]");
        Log.i((String)TAG, (String)stringBuilder.toString());
        boolean bl = arrrenderer.length > 0;
        Assertions.checkState((boolean)bl);
        this.renderers = (Renderer[])Assertions.checkNotNull((Object)arrrenderer);
        this.trackSelector = (TrackSelector)Assertions.checkNotNull((Object)trackSelector);
        this.playWhenReady = false;
        this.repeatMode = 0;
        this.shuffleModeEnabled = false;
        this.listeners = new CopyOnWriteArraySet();
        this.emptyTrackSelectorResult = trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[arrrenderer.length], new TrackSelection[arrrenderer.length], null);
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.playbackParameters = PlaybackParameters.DEFAULT;
        Looper looper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
        this.eventHandler = handler = new Handler(looper){

            public void handleMessage(Message message) {
                ExoPlayerImpl.this.handleEvent(message);
            }
        };
        this.playbackInfo = playbackInfo = new PlaybackInfo(Timeline.EMPTY, 0L, TrackGroupArray.EMPTY, trackSelectorResult);
        this.pendingPlaybackInfoUpdates = new ArrayDeque();
        this.internalPlayer = exoPlayerImplInternal = new ExoPlayerImplInternal(arrrenderer, trackSelector, trackSelectorResult, loadControl, this.playWhenReady, this.repeatMode, this.shuffleModeEnabled, handler, (ExoPlayer)this, clock);
        this.internalPlayerHandler = new Handler(exoPlayerImplInternal.getPlaybackLooper());
    }

    private PlaybackInfo getResetPlaybackInfo(boolean bl, boolean bl2, int n2) {
        if (bl) {
            this.maskingWindowIndex = 0;
            this.maskingPeriodIndex = 0;
            this.maskingWindowPositionMs = 0L;
        } else {
            this.maskingWindowIndex = this.getCurrentWindowIndex();
            this.maskingPeriodIndex = this.getCurrentPeriodIndex();
            this.maskingWindowPositionMs = this.getCurrentPosition();
        }
        Timeline timeline = bl2 ? Timeline.EMPTY : this.playbackInfo.timeline;
        Timeline timeline2 = timeline;
        Object object = bl2 ? null : this.playbackInfo.manifest;
        Object object2 = object;
        MediaSource.MediaPeriodId mediaPeriodId = this.playbackInfo.periodId;
        long l2 = this.playbackInfo.startPositionUs;
        long l3 = this.playbackInfo.contentPositionUs;
        TrackGroupArray trackGroupArray = bl2 ? TrackGroupArray.EMPTY : this.playbackInfo.trackGroups;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        TrackSelectorResult trackSelectorResult = bl2 ? this.emptyTrackSelectorResult : this.playbackInfo.trackSelectorResult;
        PlaybackInfo playbackInfo = new PlaybackInfo(timeline2, object2, mediaPeriodId, l2, l3, n2, false, trackGroupArray2, trackSelectorResult);
        return playbackInfo;
    }

    private void handlePlaybackInfo(PlaybackInfo playbackInfo, int n2, boolean bl, int n3) {
        int n4;
        this.pendingOperationAcks = n4 = this.pendingOperationAcks - n2;
        if (n4 == 0) {
            if (playbackInfo.startPositionUs == -9223372036854775807L) {
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.periodId;
                long l2 = playbackInfo.contentPositionUs;
                playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId, 0L, l2);
            }
            PlaybackInfo playbackInfo2 = playbackInfo;
            if ((!this.playbackInfo.timeline.isEmpty() || this.hasPendingPrepare) && playbackInfo2.timeline.isEmpty()) {
                this.maskingPeriodIndex = 0;
                this.maskingWindowIndex = 0;
                this.maskingWindowPositionMs = 0L;
            }
            int n5 = this.hasPendingPrepare ? 0 : 2;
            boolean bl2 = this.hasPendingSeek;
            this.hasPendingPrepare = false;
            this.hasPendingSeek = false;
            this.updatePlaybackInfo(playbackInfo2, bl, n3, n5, bl2, false);
        }
    }

    private long playbackInfoPositionUsToWindowPositionMs(long l2) {
        long l3 = C.usToMs((long)l2);
        if (!this.playbackInfo.periodId.isAd()) {
            this.playbackInfo.timeline.getPeriod(this.playbackInfo.periodId.periodIndex, this.period);
            l3 += this.period.getPositionInWindowMs();
        }
        return l3;
    }

    private boolean shouldMaskPosition() {
        return this.playbackInfo.timeline.isEmpty() || this.pendingOperationAcks > 0;
        {
        }
    }

    private void updatePlaybackInfo(PlaybackInfo playbackInfo, boolean bl, int n2, int n3, boolean bl2, boolean bl3) {
        boolean bl4 = true ^ this.pendingPlaybackInfoUpdates.isEmpty();
        ArrayDeque<PlaybackInfoUpdate> arrayDeque = this.pendingPlaybackInfoUpdates;
        PlaybackInfoUpdate playbackInfoUpdate = new PlaybackInfoUpdate(playbackInfo, this.playbackInfo, (Set<Player.EventListener>)this.listeners, this.trackSelector, bl, n2, n3, bl2, this.playWhenReady, bl3);
        arrayDeque.addLast((Object)playbackInfoUpdate);
        this.playbackInfo = playbackInfo;
        if (bl4) {
            return;
        }
        while (!this.pendingPlaybackInfoUpdates.isEmpty()) {
            ((PlaybackInfoUpdate)this.pendingPlaybackInfoUpdates.peekFirst()).notifyListeners();
            this.pendingPlaybackInfoUpdates.removeFirst();
        }
    }

    public final void addListener(Player.EventListener eventListener) {
        this.listeners.add((Object)eventListener);
    }

    /*
     * Exception decompiling
     */
    public final /* varargs */ void blockingSendMessages(ExoPlayer.ExoPlayerMessage ... var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : ILOAD : trying to set 1 previously set to 0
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

    public final PlayerMessage createMessage(PlayerMessage.Target target) {
        PlayerMessage playerMessage = new PlayerMessage((PlayerMessage.Sender)this.internalPlayer, target, this.playbackInfo.timeline, this.getCurrentWindowIndex(), this.internalPlayerHandler);
        return playerMessage;
    }

    public final int getBufferedPercentage() {
        long l2 = this.getBufferedPosition();
        long l3 = this.getDuration();
        if (l2 != -9223372036854775807L && l3 != -9223372036854775807L) {
            if (l3 == 0L) {
                return 100;
            }
            return Util.constrainValue((int)((int)(l2 * 100L / l3)), (int)0, (int)100);
        }
        return 0;
    }

    public final long getBufferedPosition() {
        if (this.shouldMaskPosition()) {
            return this.maskingWindowPositionMs;
        }
        return this.playbackInfoPositionUsToWindowPositionMs(this.playbackInfo.bufferedPositionUs);
    }

    public final long getContentPosition() {
        if (this.isPlayingAd()) {
            this.playbackInfo.timeline.getPeriod(this.playbackInfo.periodId.periodIndex, this.period);
            return this.period.getPositionInWindowMs() + C.usToMs((long)this.playbackInfo.contentPositionUs);
        }
        return this.getCurrentPosition();
    }

    public final int getCurrentAdGroupIndex() {
        if (this.isPlayingAd()) {
            return this.playbackInfo.periodId.adGroupIndex;
        }
        return -1;
    }

    public final int getCurrentAdIndexInAdGroup() {
        if (this.isPlayingAd()) {
            return this.playbackInfo.periodId.adIndexInAdGroup;
        }
        return -1;
    }

    public final Object getCurrentManifest() {
        return this.playbackInfo.manifest;
    }

    public final int getCurrentPeriodIndex() {
        if (this.shouldMaskPosition()) {
            return this.maskingPeriodIndex;
        }
        return this.playbackInfo.periodId.periodIndex;
    }

    public final long getCurrentPosition() {
        if (this.shouldMaskPosition()) {
            return this.maskingWindowPositionMs;
        }
        return this.playbackInfoPositionUsToWindowPositionMs(this.playbackInfo.positionUs);
    }

    public final Object getCurrentTag() {
        int n2 = this.getCurrentWindowIndex();
        if (n2 > this.playbackInfo.timeline.getWindowCount()) {
            return null;
        }
        return this.playbackInfo.timeline.getWindow((int)n2, (Timeline.Window)this.window, (boolean)true).tag;
    }

    public final Timeline getCurrentTimeline() {
        return this.playbackInfo.timeline;
    }

    public final TrackGroupArray getCurrentTrackGroups() {
        return this.playbackInfo.trackGroups;
    }

    public final TrackSelectionArray getCurrentTrackSelections() {
        return this.playbackInfo.trackSelectorResult.selections;
    }

    public final int getCurrentWindowIndex() {
        if (this.shouldMaskPosition()) {
            return this.maskingWindowIndex;
        }
        return this.playbackInfo.timeline.getPeriod((int)this.playbackInfo.periodId.periodIndex, (Timeline.Period)this.period).windowIndex;
    }

    public final long getDuration() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return -9223372036854775807L;
        }
        if (this.isPlayingAd()) {
            MediaSource.MediaPeriodId mediaPeriodId = this.playbackInfo.periodId;
            timeline.getPeriod(mediaPeriodId.periodIndex, this.period);
            return C.usToMs((long)this.period.getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup));
        }
        return timeline.getWindow(this.getCurrentWindowIndex(), this.window).getDurationMs();
    }

    public final int getNextWindowIndex() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return -1;
        }
        return timeline.getNextWindowIndex(this.getCurrentWindowIndex(), this.repeatMode, this.shuffleModeEnabled);
    }

    public final boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public final ExoPlaybackException getPlaybackError() {
        return this.playbackError;
    }

    public final Looper getPlaybackLooper() {
        return this.internalPlayer.getPlaybackLooper();
    }

    public final PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    public final int getPlaybackState() {
        return this.playbackInfo.playbackState;
    }

    public final int getPreviousWindowIndex() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return -1;
        }
        return timeline.getPreviousWindowIndex(this.getCurrentWindowIndex(), this.repeatMode, this.shuffleModeEnabled);
    }

    public final int getRendererCount() {
        return this.renderers.length;
    }

    public final int getRendererType(int n2) {
        return this.renderers[n2].getTrackType();
    }

    public final int getRepeatMode() {
        return this.repeatMode;
    }

    public final boolean getShuffleModeEnabled() {
        return this.shuffleModeEnabled;
    }

    public final Player.TextComponent getTextComponent() {
        return null;
    }

    public final Player.VideoComponent getVideoComponent() {
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    final void handleEvent(Message message) {
        boolean bl = message.what;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                ExoPlaybackException exoPlaybackException;
                if (!bl) throw new IllegalStateException();
                this.playbackError = exoPlaybackException = (ExoPlaybackException)message.obj;
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onPlayerError(exoPlaybackException);
                }
                return;
            } else {
                PlaybackParameters playbackParameters = (PlaybackParameters)message.obj;
                if (this.playbackParameters.equals(playbackParameters)) return;
                this.playbackParameters = playbackParameters;
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onPlaybackParametersChanged(playbackParameters);
                }
            }
            return;
        } else {
            PlaybackInfo playbackInfo = (PlaybackInfo)message.obj;
            int n2 = message.arg1;
            if (message.arg2 == -1) {
                bl2 = false;
            }
            this.handlePlaybackInfo(playbackInfo, n2, bl2, message.arg2);
        }
    }

    public final boolean isCurrentWindowDynamic() {
        Timeline timeline = this.playbackInfo.timeline;
        return !timeline.isEmpty() && timeline.getWindow((int)this.getCurrentWindowIndex(), (Timeline.Window)this.window).isDynamic;
    }

    public final boolean isCurrentWindowSeekable() {
        Timeline timeline = this.playbackInfo.timeline;
        return !timeline.isEmpty() && timeline.getWindow((int)this.getCurrentWindowIndex(), (Timeline.Window)this.window).isSeekable;
    }

    public final boolean isLoading() {
        return this.playbackInfo.isLoading;
    }

    public final boolean isPlayingAd() {
        return !this.shouldMaskPosition() && this.playbackInfo.periodId.isAd();
    }

    public final void prepare(MediaSource mediaSource) {
        this.prepare(mediaSource, true, true);
    }

    public final void prepare(MediaSource mediaSource, boolean bl, boolean bl2) {
        this.playbackError = null;
        PlaybackInfo playbackInfo = this.getResetPlaybackInfo(bl, bl2, 2);
        this.hasPendingPrepare = true;
        this.pendingOperationAcks = 1 + this.pendingOperationAcks;
        this.internalPlayer.prepare(mediaSource, bl, bl2);
        this.updatePlaybackInfo(playbackInfo, false, 4, 1, false, false);
    }

    public final void release() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Release ");
        stringBuilder.append(Integer.toHexString((int)System.identityHashCode((Object)this)));
        stringBuilder.append(" [");
        stringBuilder.append("ExoPlayerLib/2.8.4");
        stringBuilder.append("] [");
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append("] [");
        stringBuilder.append(ExoPlayerLibraryInfo.registeredModules());
        stringBuilder.append("]");
        Log.i((String)TAG, (String)stringBuilder.toString());
        this.internalPlayer.release();
        this.eventHandler.removeCallbacksAndMessages(null);
    }

    public final void removeListener(Player.EventListener eventListener) {
        this.listeners.remove((Object)eventListener);
    }

    public final void seekTo(int n2, long l2) {
        IllegalSeekPositionException illegalSeekPositionException;
        Timeline timeline = this.playbackInfo.timeline;
        if (n2 >= 0 && (timeline.isEmpty() || n2 < timeline.getWindowCount())) {
            this.hasPendingSeek = true;
            this.pendingOperationAcks = 1 + this.pendingOperationAcks;
            if (this.isPlayingAd()) {
                Log.w((String)TAG, (String)"seekTo ignored because an ad is playing");
                this.eventHandler.obtainMessage(0, 1, -1, (Object)this.playbackInfo).sendToTarget();
                return;
            }
            this.maskingWindowIndex = n2;
            if (timeline.isEmpty()) {
                long l3 = l2 == -9223372036854775807L ? 0L : l2;
                this.maskingWindowPositionMs = l3;
                this.maskingPeriodIndex = 0;
            } else {
                long l4 = l2 == -9223372036854775807L ? timeline.getWindow(n2, this.window).getDefaultPositionUs() : C.msToUs((long)l2);
                long l5 = l4;
                Pair<Integer, Long> pair = timeline.getPeriodPosition(this.window, this.period, n2, l5);
                this.maskingWindowPositionMs = C.usToMs((long)l5);
                this.maskingPeriodIndex = (Integer)pair.first;
            }
            this.internalPlayer.seekTo(timeline, n2, C.msToUs((long)l2));
            Iterator iterator = this.listeners.iterator();
            while (iterator.hasNext()) {
                ((Player.EventListener)iterator.next()).onPositionDiscontinuity(1);
            }
            return;
        }
        illegalSeekPositionException = new IllegalSeekPositionException(timeline, n2, l2);
        throw illegalSeekPositionException;
    }

    public final void seekTo(long l2) {
        this.seekTo(this.getCurrentWindowIndex(), l2);
    }

    public final void seekToDefaultPosition() {
        this.seekToDefaultPosition(this.getCurrentWindowIndex());
    }

    public final void seekToDefaultPosition(int n2) {
        this.seekTo(n2, -9223372036854775807L);
    }

    public final /* varargs */ void sendMessages(ExoPlayer.ExoPlayerMessage ... arrexoPlayerMessage) {
        for (ExoPlayer.ExoPlayerMessage exoPlayerMessage : arrexoPlayerMessage) {
            this.createMessage(exoPlayerMessage.target).setType(exoPlayerMessage.messageType).setPayload(exoPlayerMessage.message).send();
        }
    }

    public final void setPlayWhenReady(boolean bl) {
        if (this.playWhenReady != bl) {
            this.playWhenReady = bl;
            this.internalPlayer.setPlayWhenReady(bl);
            this.updatePlaybackInfo(this.playbackInfo, false, 4, 1, false, true);
        }
    }

    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.DEFAULT;
        }
        this.internalPlayer.setPlaybackParameters(playbackParameters);
    }

    public final void setRepeatMode(int n2) {
        if (this.repeatMode != n2) {
            this.repeatMode = n2;
            this.internalPlayer.setRepeatMode(n2);
            Iterator iterator = this.listeners.iterator();
            while (iterator.hasNext()) {
                ((Player.EventListener)iterator.next()).onRepeatModeChanged(n2);
            }
        }
    }

    public final void setSeekParameters(SeekParameters seekParameters) {
        if (seekParameters == null) {
            seekParameters = SeekParameters.DEFAULT;
        }
        this.internalPlayer.setSeekParameters(seekParameters);
    }

    public final void setShuffleModeEnabled(boolean bl) {
        if (this.shuffleModeEnabled != bl) {
            this.shuffleModeEnabled = bl;
            this.internalPlayer.setShuffleModeEnabled(bl);
            Iterator iterator = this.listeners.iterator();
            while (iterator.hasNext()) {
                ((Player.EventListener)iterator.next()).onShuffleModeEnabledChanged(bl);
            }
        }
    }

    public final void stop() {
        this.stop(false);
    }

    public final void stop(boolean bl) {
        if (bl) {
            this.playbackError = null;
        }
        PlaybackInfo playbackInfo = this.getResetPlaybackInfo(bl, bl, 1);
        this.pendingOperationAcks = 1 + this.pendingOperationAcks;
        this.internalPlayer.stop(bl);
        this.updatePlaybackInfo(playbackInfo, false, 4, 1, false, false);
    }

    private static final class PlaybackInfoUpdate {
        private final boolean isLoadingChanged;
        private final Set<Player.EventListener> listeners;
        private final boolean playWhenReady;
        private final PlaybackInfo playbackInfo;
        private final boolean playbackStateOrPlayWhenReadyChanged;
        private final boolean positionDiscontinuity;
        private final int positionDiscontinuityReason;
        private final boolean seekProcessed;
        private final int timelineChangeReason;
        private final boolean timelineOrManifestChanged;
        private final TrackSelector trackSelector;
        private final boolean trackSelectorResultChanged;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, Set<Player.EventListener> set, TrackSelector trackSelector, boolean bl, int n2, int n3, boolean bl2, boolean bl3, boolean bl4) {
            this.playbackInfo = playbackInfo;
            this.listeners = set;
            this.trackSelector = trackSelector;
            this.positionDiscontinuity = bl;
            this.positionDiscontinuityReason = n2;
            this.timelineChangeReason = n3;
            this.seekProcessed = bl2;
            this.playWhenReady = bl3;
            boolean bl5 = bl4 || playbackInfo2.playbackState != playbackInfo.playbackState;
            this.playbackStateOrPlayWhenReadyChanged = bl5;
            boolean bl6 = playbackInfo2.timeline != playbackInfo.timeline || playbackInfo2.manifest != playbackInfo.manifest;
            this.timelineOrManifestChanged = bl6;
            boolean bl7 = playbackInfo2.isLoading != playbackInfo.isLoading;
            this.isLoadingChanged = bl7;
            TrackSelectorResult trackSelectorResult = playbackInfo2.trackSelectorResult;
            TrackSelectorResult trackSelectorResult2 = playbackInfo.trackSelectorResult;
            boolean bl8 = false;
            if (trackSelectorResult != trackSelectorResult2) {
                bl8 = true;
            }
            this.trackSelectorResultChanged = bl8;
        }

        public final void notifyListeners() {
            if (this.timelineOrManifestChanged || this.timelineChangeReason == 0) {
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onTimelineChanged(this.playbackInfo.timeline, this.playbackInfo.manifest, this.timelineChangeReason);
                }
            }
            if (this.positionDiscontinuity) {
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onPositionDiscontinuity(this.positionDiscontinuityReason);
                }
            }
            if (this.trackSelectorResultChanged) {
                this.trackSelector.onSelectionActivated(this.playbackInfo.trackSelectorResult.info);
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onTracksChanged(this.playbackInfo.trackGroups, this.playbackInfo.trackSelectorResult.selections);
                }
            }
            if (this.isLoadingChanged) {
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onLoadingChanged(this.playbackInfo.isLoading);
                }
            }
            if (this.playbackStateOrPlayWhenReadyChanged) {
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onPlayerStateChanged(this.playWhenReady, this.playbackInfo.playbackState);
                }
            }
            if (this.seekProcessed) {
                Iterator iterator = this.listeners.iterator();
                while (iterator.hasNext()) {
                    ((Player.EventListener)iterator.next()).onSeekProcessed();
                }
            }
        }
    }

}

