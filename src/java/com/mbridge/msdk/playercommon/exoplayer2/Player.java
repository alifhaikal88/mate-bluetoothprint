/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.Surface
 *  android.view.SurfaceHolder
 *  android.view.SurfaceView
 *  android.view.TextureView
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.video.VideoListener;
import java.lang.annotation.Annotation;

public interface Player {
    public static final int DISCONTINUITY_REASON_AD_INSERTION = 3;
    public static final int DISCONTINUITY_REASON_INTERNAL = 4;
    public static final int DISCONTINUITY_REASON_PERIOD_TRANSITION = 0;
    public static final int DISCONTINUITY_REASON_SEEK = 1;
    public static final int DISCONTINUITY_REASON_SEEK_ADJUSTMENT = 2;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_OFF = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int STATE_BUFFERING = 2;
    public static final int STATE_ENDED = 4;
    public static final int STATE_IDLE = 1;
    public static final int STATE_READY = 3;
    public static final int TIMELINE_CHANGE_REASON_DYNAMIC = 2;
    public static final int TIMELINE_CHANGE_REASON_PREPARED = 0;
    public static final int TIMELINE_CHANGE_REASON_RESET = 1;

    public void addListener(EventListener var1);

    public int getBufferedPercentage();

    public long getBufferedPosition();

    public long getContentPosition();

    public int getCurrentAdGroupIndex();

    public int getCurrentAdIndexInAdGroup();

    public Object getCurrentManifest();

    public int getCurrentPeriodIndex();

    public long getCurrentPosition();

    public Object getCurrentTag();

    public Timeline getCurrentTimeline();

    public TrackGroupArray getCurrentTrackGroups();

    public TrackSelectionArray getCurrentTrackSelections();

    public int getCurrentWindowIndex();

    public long getDuration();

    public int getNextWindowIndex();

    public boolean getPlayWhenReady();

    public ExoPlaybackException getPlaybackError();

    public PlaybackParameters getPlaybackParameters();

    public int getPlaybackState();

    public int getPreviousWindowIndex();

    public int getRendererCount();

    public int getRendererType(int var1);

    public int getRepeatMode();

    public boolean getShuffleModeEnabled();

    public TextComponent getTextComponent();

    public VideoComponent getVideoComponent();

    public boolean isCurrentWindowDynamic();

    public boolean isCurrentWindowSeekable();

    public boolean isLoading();

    public boolean isPlayingAd();

    public void release();

    public void removeListener(EventListener var1);

    public void seekTo(int var1, long var2);

    public void seekTo(long var1);

    public void seekToDefaultPosition();

    public void seekToDefaultPosition(int var1);

    public void setPlayWhenReady(boolean var1);

    public void setPlaybackParameters(PlaybackParameters var1);

    public void setRepeatMode(int var1);

    public void setShuffleModeEnabled(boolean var1);

    public void stop();

    public void stop(boolean var1);

    public static abstract class DefaultEventListener
    implements EventListener {
        @Override
        public void onLoadingChanged(boolean bl) {
        }

        @Override
        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        }

        @Override
        public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        }

        @Override
        public void onPlayerStateChanged(boolean bl, int n2) {
        }

        @Override
        public void onPositionDiscontinuity(int n2) {
        }

        @Override
        public void onRepeatModeChanged(int n2) {
        }

        @Override
        public void onSeekProcessed() {
        }

        @Override
        public void onShuffleModeEnabledChanged(boolean bl) {
        }

        public void onTimelineChanged(Timeline timeline, Object object) {
        }

        @Override
        public void onTimelineChanged(Timeline timeline, Object object, int n2) {
            this.onTimelineChanged(timeline, object);
        }

        @Override
        public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        }
    }

    public static @interface DiscontinuityReason {
    }

    public static interface EventListener {
        public void onLoadingChanged(boolean var1);

        public void onPlaybackParametersChanged(PlaybackParameters var1);

        public void onPlayerError(ExoPlaybackException var1);

        public void onPlayerStateChanged(boolean var1, int var2);

        public void onPositionDiscontinuity(int var1);

        public void onRepeatModeChanged(int var1);

        public void onSeekProcessed();

        public void onShuffleModeEnabledChanged(boolean var1);

        public void onTimelineChanged(Timeline var1, Object var2, int var3);

        public void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2);
    }

    public static @interface RepeatMode {
    }

    public static interface TextComponent {
        public void addTextOutput(TextOutput var1);

        public void removeTextOutput(TextOutput var1);
    }

    public static @interface TimelineChangeReason {
    }

    public static interface VideoComponent {
        public void addVideoListener(VideoListener var1);

        public void clearVideoSurface();

        public void clearVideoSurface(Surface var1);

        public void clearVideoSurfaceHolder(SurfaceHolder var1);

        public void clearVideoSurfaceView(SurfaceView var1);

        public void clearVideoTextureView(TextureView var1);

        public int getVideoScalingMode();

        public void removeVideoListener(VideoListener var1);

        public void setVideoScalingMode(int var1);

        public void setVideoSurface(Surface var1);

        public void setVideoSurfaceHolder(SurfaceHolder var1);

        public void setVideoSurfaceView(SurfaceView var1);

        public void setVideoTextureView(TextureView var1);
    }

}

