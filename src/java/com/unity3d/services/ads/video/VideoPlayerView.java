/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.AudioManager
 *  android.media.AudioManager$OnAudioFocusChangeListener
 *  android.media.MediaPlayer
 *  android.media.MediaPlayer$OnCompletionListener
 *  android.media.MediaPlayer$OnErrorListener
 *  android.media.MediaPlayer$OnInfoListener
 *  android.media.MediaPlayer$OnPreparedListener
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.widget.VideoView
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.UnityAdsVideoBridge
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.ads.video.VideoPlayerEvent
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.unity3d.services.ads.video;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.widget.VideoView;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.UnityAdsVideoBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.services.ads.video.VideoPlayerEvent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import java.util.Timer;
import java.util.TimerTask;

public class VideoPlayerView
extends VideoView {
    private AudioManager _audioManager = null;
    private final IEventSender _eventSender;
    private boolean _infoListenerEnabled = true;
    private MediaPlayer _mediaPlayer = null;
    private Timer _prepareTimer;
    private int _progressEventInterval = 500;
    private Timer _videoTimer;
    private String _videoUrl;
    private Float _volume = null;

    public VideoPlayerView(Context context) {
        this(context, SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public VideoPlayerView(Context context, IEventSender iEventSender) {
        super(context);
        this._eventSender = iEventSender;
    }

    private void startPrepareTimer(long l) {
        Timer timer;
        this._prepareTimer = timer = new Timer();
        timer.schedule(new TimerTask(){

            /*
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                void var1_9;
                boolean bl;
                block4 : {
                    bl = VideoPlayerView.this.isPlaying();
                    if (bl) return;
                    try {
                        IEventSender iEventSender = VideoPlayerView.this._eventSender;
                        WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                        VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PREPARE_TIMEOUT;
                        Object[] arrobject = new Object[]{VideoPlayerView.this._videoUrl};
                        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Video player prepare timeout: ");
                        stringBuilder.append(VideoPlayerView.this._videoUrl);
                        DeviceLog.error(stringBuilder.toString());
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {}
                    break block4;
                    catch (IllegalStateException illegalStateException) {
                        bl = false;
                    }
                }
                DeviceLog.exception("Exception while preparing timer", (Exception)var1_9);
                IEventSender iEventSender = VideoPlayerView.this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.ILLEGAL_STATE;
                Object[] arrobject = new Object[]{VideoPlayerEvent.PREPARE_TIMEOUT, VideoPlayerView.this._videoUrl, bl};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            }
        }, l);
    }

    private void startVideoProgressTimer() {
        Timer timer;
        this._videoTimer = timer = new Timer();
        TimerTask timerTask = new TimerTask(){

            /*
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                boolean bl;
                void var1_8;
                block4 : {
                    bl = VideoPlayerView.this.isPlaying();
                    try {
                        IEventSender iEventSender = VideoPlayerView.this._eventSender;
                        WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                        VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PROGRESS;
                        Object[] arrobject = new Object[]{VideoPlayerView.this.getCurrentPosition()};
                        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {}
                    break block4;
                    catch (IllegalStateException illegalStateException) {
                        bl = false;
                    }
                }
                DeviceLog.exception("Exception while sending current position to webapp", (Exception)var1_8);
                IEventSender iEventSender = VideoPlayerView.this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.ILLEGAL_STATE;
                Object[] arrobject = new Object[]{VideoPlayerEvent.PROGRESS, VideoPlayerView.this._videoUrl, bl};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            }
        };
        int n = this._progressEventInterval;
        timer.scheduleAtFixedRate(timerTask, (long)n, (long)n);
    }

    public int getProgressEventInterval() {
        return this._progressEventInterval;
    }

    public int[] getVideoViewRectangle() {
        int[] arrn = new int[2];
        this.getLocationInWindow(arrn);
        int[] arrn2 = new int[]{arrn[0], arrn[1], this.getMeasuredWidth(), this.getMeasuredHeight()};
        return arrn2;
    }

    public float getVolume() {
        return this._volume.floatValue();
    }

    protected void onMeasure(int n, int n2) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n, n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void pause() {
        block4 : {
            try {
                super.pause();
                if (Build.VERSION.SDK_INT < 26) {
                    AudioManager audioManager = this._audioManager;
                    if (audioManager != null) {
                        audioManager.abandonAudioFocus(null);
                    }
                    break block4;
                }
                this.setAudioFocusRequest(0);
            }
            catch (Exception exception) {
                IEventSender iEventSender = this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PAUSE_ERROR;
                Object[] arrobject = new Object[]{this._videoUrl};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                DeviceLog.exception("Error pausing video", exception);
                return;
            }
        }
        this.stopVideoProgressTimer();
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
        VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PAUSE;
        Object[] arrobject = new Object[]{this._videoUrl};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
    }

    public void play() {
        DeviceLog.entered();
        this.setOnCompletionListener(new MediaPlayer.OnCompletionListener(){

            public void onCompletion(MediaPlayer mediaPlayer) {
                Logger.d((String)"UnityAds|SafeDK: Execution> Lcom/unity3d/services/ads/video/VideoPlayerView$5;->onCompletion(Landroid/media/MediaPlayer;)V");
                CreativeInfoManager.onVideoCompleted((String)"com.unity3d.ads", (Object)mediaPlayer);
                this.safedk_VideoPlayerView$5_onCompletion_8336d8a1ae41db69f60e1a8383024fa2(mediaPlayer);
            }

            public void safedk_VideoPlayerView$5_onCompletion_8336d8a1ae41db69f60e1a8383024fa2(MediaPlayer mediaPlayer) {
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                IEventSender iEventSender = VideoPlayerView.this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.COMPLETED;
                Object[] arrobject = new Object[]{VideoPlayerView.this._videoUrl};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                VideoPlayerView.this.stopVideoProgressTimer();
            }
        });
        try {
            UnityAdsVideoBridge.VideoViewPlay((VideoView)this);
            this.stopVideoProgressTimer();
            this.startVideoProgressTimer();
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
            VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PLAY;
            Object[] arrobject = new Object[]{this._videoUrl};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            return;
        }
        catch (IllegalStateException illegalStateException) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
            VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.ILLEGAL_STATE;
            Object[] arrobject = new Object[]{this._videoUrl, false};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean prepare(String string, final float f, int n) {
        DeviceLog.entered();
        this._videoUrl = string;
        this.setOnPreparedListener(new MediaPlayer.OnPreparedListener(){

            public void onPrepared(MediaPlayer mediaPlayer) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                VideoPlayerView.this.setVolume(Float.valueOf((float)f));
                IEventSender iEventSender = VideoPlayerView.this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PREPARED;
                Object[] arrobject = new Object[]{VideoPlayerView.this._videoUrl, mediaPlayer.getDuration(), mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight()};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            }
        });
        this.setOnErrorListener(new MediaPlayer.OnErrorListener(){

            public boolean onError(MediaPlayer mediaPlayer, int n, int n2) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                IEventSender iEventSender = VideoPlayerView.this._eventSender;
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.GENERIC_ERROR;
                Object[] arrobject = new Object[]{VideoPlayerView.this._videoUrl, n, n2};
                iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                VideoPlayerView.this.stopVideoProgressTimer();
                return true;
            }
        });
        this.setInfoListenerEnabled(this._infoListenerEnabled);
        if (n > 0) {
            this.startPrepareTimer(n);
        }
        try {
            if (Build.VERSION.SDK_INT < 26) {
                AudioManager audioManager;
                this._audioManager = audioManager = (AudioManager)this.getContext().getSystemService("audio");
                if (audioManager != null) {
                    audioManager.requestAudioFocus(null, 3, 2);
                }
            } else {
                this.setAudioFocusRequest(2);
            }
            UnityAdsVideoBridge.VideoViewSetVideoPath((VideoView)this, (String)this._videoUrl);
            return true;
        }
        catch (Exception exception) {
            IEventSender iEventSender = this._eventSender;
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
            VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.PREPARE_ERROR;
            Object[] arrobject = new Object[]{this._videoUrl};
            iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error preparing video: ");
            stringBuilder.append(this._videoUrl);
            DeviceLog.exception(stringBuilder.toString(), exception);
            return false;
        }
    }

    public void seekTo(int n) {
        VideoPlayerEvent videoPlayerEvent;
        WebViewEventCategory webViewEventCategory;
        IEventSender iEventSender;
        try {
            super.seekTo(n);
            iEventSender = this._eventSender;
            webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
            videoPlayerEvent = VideoPlayerEvent.SEEKTO;
        }
        catch (Exception exception) {
            IEventSender iEventSender2 = this._eventSender;
            WebViewEventCategory webViewEventCategory2 = WebViewEventCategory.VIDEOPLAYER;
            VideoPlayerEvent videoPlayerEvent2 = VideoPlayerEvent.SEEKTO_ERROR;
            Object[] arrobject = new Object[]{this._videoUrl};
            iEventSender2.sendEvent((Enum)webViewEventCategory2, (Enum)videoPlayerEvent2, arrobject);
            DeviceLog.exception("Error seeking video", exception);
            return;
        }
        Object[] arrobject = new Object[]{this._videoUrl};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
    }

    public void setInfoListenerEnabled(boolean bl) {
        this._infoListenerEnabled = bl;
        if (Build.VERSION.SDK_INT > 16) {
            if (this._infoListenerEnabled) {
                this.setOnInfoListener(new MediaPlayer.OnInfoListener(){

                    public boolean onInfo(MediaPlayer mediaPlayer, int n, int n2) {
                        IEventSender iEventSender = VideoPlayerView.this._eventSender;
                        WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
                        VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.INFO;
                        Object[] arrobject = new Object[]{VideoPlayerView.this._videoUrl, n, n2};
                        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
                        return true;
                    }
                });
                return;
            }
            this.setOnInfoListener(null);
        }
    }

    public void setProgressEventInterval(int n) {
        this._progressEventInterval = n;
        if (this._videoTimer != null) {
            this.stopVideoProgressTimer();
            this.startVideoProgressTimer();
        }
    }

    public void setVolume(Float f) {
        try {
            this._mediaPlayer.setVolume(f.floatValue(), f.floatValue());
            this._volume = f;
            return;
        }
        catch (Exception exception) {
            DeviceLog.exception("MediaPlayer generic error", exception);
            return;
        }
    }

    public void stop() {
        UnityAdsVideoBridge.VideoViewStop((VideoView)this);
        this.stopVideoProgressTimer();
        if (Build.VERSION.SDK_INT < 26) {
            AudioManager audioManager = this._audioManager;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
        } else {
            this.setAudioFocusRequest(0);
        }
        IEventSender iEventSender = this._eventSender;
        WebViewEventCategory webViewEventCategory = WebViewEventCategory.VIDEOPLAYER;
        VideoPlayerEvent videoPlayerEvent = VideoPlayerEvent.STOP;
        Object[] arrobject = new Object[]{this._videoUrl};
        iEventSender.sendEvent((Enum)webViewEventCategory, (Enum)videoPlayerEvent, arrobject);
    }

    public void stopPrepareTimer() {
        Timer timer = this._prepareTimer;
        if (timer != null) {
            timer.cancel();
            this._prepareTimer.purge();
            this._prepareTimer = null;
        }
    }

    public void stopVideoProgressTimer() {
        Timer timer = this._videoTimer;
        if (timer != null) {
            timer.cancel();
            this._videoTimer.purge();
            this._videoTimer = null;
        }
    }

}

