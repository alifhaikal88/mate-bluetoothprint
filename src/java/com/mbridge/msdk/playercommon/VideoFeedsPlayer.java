/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.view.SurfaceHolder
 *  android.view.View
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.playercommon.VideoPlayerStatusListener
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.LoadControl
 *  com.mbridge.msdk.playercommon.exoplayer2.Player
 *  com.mbridge.msdk.playercommon.exoplayer2.Player$EventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.Player$VideoComponent
 *  com.mbridge.msdk.playercommon.exoplayer2.SimpleExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource$Factory
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.DefaultTrackSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultDataSourceFactory
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.mbridge.msdk.playercommon;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerFactory;
import com.mbridge.msdk.playercommon.exoplayer2.LoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Player;
import com.mbridge.msdk.playercommon.exoplayer2.RenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.SimpleExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.DefaultTrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultDataSourceFactory;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

public class VideoFeedsPlayer
implements Player.EventListener {
    public static final int INTERVAL_TIME_PLAY_TIME_CD_THREAD = 1000;
    public static final String TAG = "VideoFeedsPlayer";
    private SimpleExoPlayer exoPlayer;
    private boolean isStart = false;
    private int mBufferTime = 5;
    private Timer mBufferTimeoutTimer;
    private long mCurrentPosition;
    private View mFullScreenLoadingView;
    private final Handler mHandler = new Handler(Looper.getMainLooper()){

        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    };
    private boolean mHasPrepare = false;
    private volatile VideoPlayerStatusListener mInnerVFPLisener;
    private boolean mIsBuffering = false;
    private boolean mIsComplete = false;
    private boolean mIsFrontDesk = true;
    private boolean mIsNeedBufferingTimeout = false;
    private boolean mIsPlaying = false;
    private boolean mIsSilent;
    private WeakReference<View> mLoadingView;
    private Object mLock = new Object();
    private volatile VideoPlayerStatusListener mOutterVFListener;
    private String mPlayUrl;
    private SurfaceHolder mSurfaceHolder;
    private MediaSource mediaSource;
    private Runnable playProgressRunnable = new Runnable(){

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public void run() {
            block6 : {
                block5 : {
                    if (VideoFeedsPlayer.access$000(VideoFeedsPlayer.this) == null) return;
                    if (VideoFeedsPlayer.this.exoPlayerIsPlaying() == false) return;
                    var2_1 = VideoFeedsPlayer.this;
                    VideoFeedsPlayer.access$102(var2_1, VideoFeedsPlayer.access$000(var2_1).getCurrentPosition());
                    var5_2 = (float)VideoFeedsPlayer.access$100(VideoFeedsPlayer.this) / 1000.0f;
                    var6_3 = VideoFeedsPlayer.access$100(VideoFeedsPlayer.this) % 1000L;
                    var7_4 = Math.round((float)var5_2);
                    if (VideoFeedsPlayer.access$000(VideoFeedsPlayer.this) == null || VideoFeedsPlayer.access$000(VideoFeedsPlayer.this).getDuration() <= 0L) break block5;
                    var8_5 = VideoFeedsPlayer.access$000(VideoFeedsPlayer.this).getDuration() / 1000L;
                    if (var6_3 > 0.0f && var6_3 < 500.0f) {
                        ++var7_4;
                    }
                    break block6;
                }
                var8_5 = 0L;
            }
            if (var7_4 < 0 || var8_5 <= 0L || (long)var7_4 >= 1L + var8_5) ** GOTO lbl20
            try {
                VideoFeedsPlayer.access$200(VideoFeedsPlayer.this, var7_4, (int)var8_5);
lbl20: // 2 sources:
                VideoFeedsPlayer.access$302(VideoFeedsPlayer.this, false);
                if (!VideoFeedsPlayer.access$400(VideoFeedsPlayer.this)) {
                    VideoFeedsPlayer.access$500(VideoFeedsPlayer.this);
                }
                VideoFeedsPlayer.access$600(VideoFeedsPlayer.this).postDelayed((Runnable)this, 1000L);
                return;
            }
            catch (Exception var1_6) {
                aa.d((String)"VideoFeedsPlayer", (String)var1_6.getMessage());
            }
        }
    };

    static /* synthetic */ SimpleExoPlayer access$000(VideoFeedsPlayer videoFeedsPlayer) {
        return videoFeedsPlayer.exoPlayer;
    }

    static /* synthetic */ long access$100(VideoFeedsPlayer videoFeedsPlayer) {
        return videoFeedsPlayer.mCurrentPosition;
    }

    static /* synthetic */ long access$102(VideoFeedsPlayer videoFeedsPlayer, long l2) {
        videoFeedsPlayer.mCurrentPosition = l2;
        return l2;
    }

    static /* synthetic */ void access$200(VideoFeedsPlayer videoFeedsPlayer, int n2, int n3) {
        videoFeedsPlayer.postOnPlayProgressOnMainThread(n2, n3);
    }

    static /* synthetic */ boolean access$302(VideoFeedsPlayer videoFeedsPlayer, boolean bl) {
        videoFeedsPlayer.mIsComplete = bl;
        return bl;
    }

    static /* synthetic */ void access$500(VideoFeedsPlayer videoFeedsPlayer) {
        videoFeedsPlayer.hideLoading();
    }

    static /* synthetic */ Handler access$600(VideoFeedsPlayer videoFeedsPlayer) {
        return videoFeedsPlayer.mHandler;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void cancelBufferTimeoutTimer() {
        Timer timer = this.mBufferTimeoutTimer;
        if (timer == null) return;
        try {
            timer.cancel();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    private void cancelPlayProgressTimer() {
        try {
            this.mHandler.removeCallbacks(this.playProgressRunnable);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    private void hideLoading() {
        Handler handler;
        block3 : {
            try {
                handler = this.mHandler;
                if (handler != null) break block3;
                return;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
                return;
            }
        }
        handler.post(new Runnable(){

            public void run() {
                if (VideoFeedsPlayer.this.mLoadingView != null && VideoFeedsPlayer.this.mLoadingView.get() != null) {
                    ((View)VideoFeedsPlayer.this.mLoadingView.get()).setVisibility(8);
                }
                if (VideoFeedsPlayer.this.mFullScreenLoadingView != null) {
                    VideoFeedsPlayer.this.mFullScreenLoadingView.setVisibility(8);
                }
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnBufferinEndOnMainThread() {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onBufferingEnd();
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onBufferingEnd();
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnBufferingStarOnMainThread(final String string) {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onBufferingStart(string);
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onBufferingStart(string);
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnPlayCompletedOnMainThread() {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onPlayCompleted();
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onPlayCompleted();
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void postOnPlayErrorOnMainThread(final String string) {
        try {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new Runnable(){

                    public void run() {
                        if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                            try {
                                VideoFeedsPlayer.this.mOutterVFListener.onPlayError(string);
                            }
                            catch (Exception exception) {
                                aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                            }
                        }
                        if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                            try {
                                VideoFeedsPlayer.this.mInnerVFPLisener.onPlayError(string);
                                return;
                            }
                            catch (Exception exception) {
                                aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                            }
                        }
                    }
                });
            }
            q.a((int)94, (String)this.mPlayUrl, (String)string);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnPlayProgressOnMainThread(final int n2, final int n3) {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onPlayProgress(n2, n3);
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onPlayProgress(n2, n3);
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnPlaySetDataSourceError2MainThread(final String string) {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onPlaySetDataSourceError(string);
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onPlaySetDataSourceError(string);
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void postOnPlayStartOnMainThread(final long l2) {
        Handler handler = this.mHandler;
        if (handler == null) return;
        try {
            handler.post(new Runnable(){

                public void run() {
                    int n2 = (int)l2;
                    if (VideoFeedsPlayer.this.mOutterVFListener != null) {
                        try {
                            VideoFeedsPlayer.this.mOutterVFListener.onPlayStarted(n2);
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                    if (VideoFeedsPlayer.this.mInnerVFPLisener != null) {
                        try {
                            VideoFeedsPlayer.this.mInnerVFPLisener.onPlayStarted(n2);
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                        }
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    private void startBufferIngTimer(final String string) {
        Timer timer;
        if (!this.mIsNeedBufferingTimeout) {
            return;
        }
        this.cancelBufferTimeoutTimer();
        this.mBufferTimeoutTimer = timer = new Timer();
        timer.schedule(new TimerTask(){

            public void run() {
                try {
                    if (!VideoFeedsPlayer.this.mHasPrepare || VideoFeedsPlayer.this.mIsBuffering) {
                        VideoFeedsPlayer.this.postOnBufferingStarOnMainThread(string);
                        return;
                    }
                }
                catch (Exception exception) {
                    aa.d((String)VideoFeedsPlayer.TAG, (String)exception.getMessage());
                }
            }
        }, (long)(1000 * this.mBufferTime));
    }

    private void startPlayProgressTimer() {
        try {
            this.cancelPlayProgressTimer();
            this.mHandler.post(this.playProgressRunnable);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public void closeSound() {
        SimpleExoPlayer simpleExoPlayer;
        block3 : {
            try {
                simpleExoPlayer = this.exoPlayer;
                if (simpleExoPlayer != null) break block3;
                return;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
                return;
            }
        }
        simpleExoPlayer.setVolume(0.0f);
        this.mIsSilent = true;
    }

    public boolean exoPlayerIsPlaying() {
        return this.exoPlayer.getPlaybackState() == 3 && this.exoPlayer.getPlayWhenReady();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean fullScreenLoadingViewisVisible() {
        View view = this.mFullScreenLoadingView;
        if (view == null) return false;
        try {
            int n2 = view.getVisibility();
            if (n2 != 0) return false;
            return true;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
        return false;
    }

    public int getCurPosition() {
        return (int)this.mCurrentPosition;
    }

    public int getDuration() {
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.getDuration();
        }
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean halfLoadingViewisVisible() {
        WeakReference<View> weakReference = this.mLoadingView;
        if (weakReference == null) return false;
        try {
            int n2;
            if (weakReference.get() == null || (n2 = ((View)this.mLoadingView.get()).getVisibility()) != 0) return false;
            return true;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
        return false;
    }

    public boolean hasPrepare() {
        return this.mHasPrepare;
    }

    public void initBufferIngParam(int n2) {
        if (n2 > 0) {
            this.mBufferTime = n2;
        }
        this.mIsNeedBufferingTimeout = true;
    }

    public boolean initPlayer(Context context, View view, String string, VideoPlayerStatusListener videoPlayerStatusListener) {
        if (view == null) {
            aa.b((String)TAG, (String)"loadingView is NULL");
            this.postOnPlayErrorOnMainThread("MediaPlayer init error");
            return false;
        }
        try {
            this.mOutterVFListener = videoPlayerStatusListener;
            this.mLoadingView = new WeakReference((Object)view);
            this.exoPlayer = ExoPlayerFactory.newSimpleInstance((RenderersFactory)new DefaultRenderersFactory(context), (TrackSelector)new DefaultTrackSelector(), (LoadControl)new DefaultLoadControl());
            Uri uri = Uri.parse((String)string);
            this.mediaSource = new ExtractorMediaSource.Factory((DataSource.Factory)new DefaultDataSourceFactory(context, "MBridge_ExoPlayer")).createMediaSource(uri);
            this.exoPlayer.setRepeatMode(0);
            this.exoPlayer.prepare(this.mediaSource);
            this.exoPlayer.addListener((Player.EventListener)this);
            return true;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
            this.postOnPlayErrorOnMainThread(throwable.toString());
            return false;
        }
    }

    public boolean isComplete() {
        return this.mIsComplete;
    }

    public boolean isPlayIng() {
        try {
            boolean bl;
            if (this.exoPlayer != null && (bl = this.exoPlayerIsPlaying())) {
                return true;
            }
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
        return false;
    }

    public boolean isSilent() {
        return this.mIsSilent;
    }

    public void justSeekTo(int n2) {
        long l2 = n2;
        try {
            this.mCurrentPosition = l2;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public void onBufferingUpdate(int n2) {
    }

    public void onCompletion() {
        try {
            this.mIsComplete = true;
            this.mIsPlaying = false;
            this.mCurrentPosition = 0L;
            this.hideLoading();
            this.postOnPlayCompletedOnMainThread();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public boolean onError(int n2, String string) {
        block3 : {
            try {
                this.hideLoading();
                if (this.mIsFrontDesk || !"MIX 3".equalsIgnoreCase(w.i()) || !w.k().equalsIgnoreCase("Xiaomi")) break block3;
                return true;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
                return true;
            }
        }
        this.mHasPrepare = false;
        this.postOnPlayErrorOnMainThread(string);
        return true;
    }

    public void onLoadingChanged(boolean bl) {
    }

    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlaybackParametersChanged : ");
        stringBuilder.append(playbackParameters.speed);
        aa.d((String)TAG, (String)stringBuilder.toString());
    }

    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        String string;
        block4 : {
            block1 : {
                block2 : {
                    block3 : {
                        if (exoPlaybackException == null) break block1;
                        int n2 = exoPlaybackException.type;
                        if (n2 == 0) break block2;
                        if (n2 == 1) break block3;
                        if (n2 != 2) break block1;
                        string = "Play error, because have a UnexpectedException.";
                        break block4;
                    }
                    string = "Play error, because have a RendererException.";
                    break block4;
                }
                string = "Play error, because have a SourceException.";
                break block4;
            }
            string = "Play error and ExoPlayer have not message.";
        }
        if (exoPlaybackException.getCause() != null && !TextUtils.isEmpty((CharSequence)exoPlaybackException.getCause().getMessage())) {
            string = exoPlaybackException.getCause().getMessage();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayerError : ");
        stringBuilder.append(string);
        aa.d((String)TAG, (String)stringBuilder.toString());
        this.onError(exoPlaybackException.type, string);
    }

    public void onPlayerStateChanged(boolean bl, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlaybackStateChanged : ");
        stringBuilder.append(n2);
        aa.d((String)TAG, (String)stringBuilder.toString());
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return;
                    }
                    aa.d((String)TAG, (String)"onPlaybackStateChanged : Ended : PLAY ENDED");
                    this.cancelPlayProgressTimer();
                    this.onCompletion();
                    return;
                }
                aa.d((String)TAG, (String)"onPlaybackStateChanged : READY");
                this.mIsBuffering = false;
                this.hideLoading();
                this.postOnBufferinEndOnMainThread();
                this.onPrepared();
                return;
            }
            aa.d((String)TAG, (String)"onPlaybackStateChanged : Buffering");
            this.mIsBuffering = true;
            this.showLoading();
            this.startBufferIngTimer("play buffering tiemout");
            return;
        }
        aa.d((String)TAG, (String)"onPlaybackStateChanged : IDLE");
    }

    public void onPositionDiscontinuity(int n2) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onPrepared() {
        try {
            this.mHasPrepare = true;
            boolean bl = this.mIsFrontDesk;
            if (!bl) {
                aa.d((String)TAG, (String)"At background, Do not process");
                if (this.exoPlayer == null) return;
                this.pause();
                return;
            }
            if (!bl) return;
            this.hideLoading();
            this.mHasPrepare = true;
            SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
            if (simpleExoPlayer != null) {
                this.mIsPlaying = true;
                if (!this.isStart) {
                    this.postOnPlayStartOnMainThread(simpleExoPlayer.getDuration() / 1000L);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onPlayStarted()\uff0cgetCurrentPosition:");
                    stringBuilder.append(this.exoPlayer.getCurrentPosition());
                    aa.b((String)TAG, (String)stringBuilder.toString());
                    this.isStart = true;
                }
            }
            this.postOnBufferinEndOnMainThread();
            this.startPlayProgressTimer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onPrepare mCurrentPosition:");
            stringBuilder.append(this.mCurrentPosition);
            stringBuilder.append(" onPrepare mHasPrepare\uff1a");
            stringBuilder.append(this.mHasPrepare);
            aa.b((String)TAG, (String)stringBuilder.toString());
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
    }

    public void onRepeatModeChanged(int n2) {
    }

    public void onSeekProcessed() {
    }

    public void onShuffleModeEnabledChanged(boolean bl) {
    }

    public void onTimelineChanged(Timeline timeline, Object object, int n2) {
    }

    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    public void openSound() {
        SimpleExoPlayer simpleExoPlayer;
        block3 : {
            try {
                simpleExoPlayer = this.exoPlayer;
                if (simpleExoPlayer != null) break block3;
                return;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
                return;
            }
        }
        simpleExoPlayer.setVolume(1.0f);
        this.mIsSilent = false;
    }

    public void pause() {
        try {
            if (!this.mHasPrepare) {
                return;
            }
            if (this.exoPlayer != null && this.exoPlayerIsPlaying()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("pause isPalying:");
                stringBuilder.append(this.exoPlayerIsPlaying());
                stringBuilder.append(" mIsPlaying:");
                stringBuilder.append(this.mIsPlaying);
                aa.b((String)TAG, (String)stringBuilder.toString());
                this.hideLoading();
                this.exoPlayer.setPlayWhenReady(false);
                this.mIsPlaying = false;
                return;
            }
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void play() {
        this.exoPlayer.setPlayWhenReady(true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void play(String string, int n2) {
        try {
            Object object;
            Object object2 = object = this.mLock;
            synchronized (object2) {
                if (n2 <= 0) break block8;
            }
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            this.releasePlayer();
            this.hideLoading();
            this.postOnPlayErrorOnMainThread("mediaplayer cannot play");
            return;
        }
        {
            block8 : {
                long l2;
                this.mCurrentPosition = l2 = (long)n2;
            }
            if (TextUtils.isEmpty((CharSequence)string)) {
                this.postOnPlayErrorOnMainThread("play url is null");
                return;
            }
            this.mPlayUrl = string;
            this.mHasPrepare = false;
            this.mIsFrontDesk = true;
            this.showLoading();
        }
        this.setDataSource();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void play(String string, SurfaceHolder surfaceHolder) {
        try {
            Object object;
            Object object2 = object = this.mLock;
            // MONITORENTER : object2
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            this.releasePlayer();
            this.hideLoading();
            this.postOnPlayErrorOnMainThread("mediaplayer cannot play");
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            this.postOnPlayErrorOnMainThread("play url is null");
            // MONITOREXIT : object2
            return;
        }
        this.mPlayUrl = string;
        this.mHasPrepare = false;
        this.mIsFrontDesk = true;
        this.mSurfaceHolder = surfaceHolder;
        this.showLoading();
        // MONITOREXIT : object2
        this.setDataSource();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void prepare() {
        if (this.mHasPrepare) {
            return;
        }
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer == null) return;
        try {
            simpleExoPlayer.prepare(this.mediaSource);
            this.mHasPrepare = true;
            this.mIsPlaying = false;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void releasePlayer() {
        try {
            this.cancelPlayProgressTimer();
            this.cancelBufferTimeoutTimer();
            if (this.exoPlayer != null) {
                this.stop();
                this.exoPlayer.removeListener((Player.EventListener)this);
                this.exoPlayer.release();
                this.mInnerVFPLisener = null;
                this.mOutterVFListener = null;
            }
            this.hideLoading();
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void seekTo(int n2) {
        long l2 = n2;
        this.mCurrentPosition = l2;
        if (!this.mHasPrepare) {
            return;
        }
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer == null) return;
        try {
            simpleExoPlayer.seekTo(l2);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setDataSource() {
        try {
            if (this.exoPlayer == null) return;
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            if (surfaceHolder != null) {
                this.setDisplay(surfaceHolder);
            }
            this.mHasPrepare = false;
            this.exoPlayer.prepare(this.mediaSource);
            this.exoPlayer.setPlayWhenReady(true);
            this.startBufferIngTimer("mediaplayer prepare timeout");
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            this.hideLoading();
            this.postOnPlayErrorOnMainThread("illegal video address");
            this.postOnPlaySetDataSourceError2MainThread("illegal video address");
        }
    }

    public void setDisplay(SurfaceHolder surfaceHolder) {
        try {
            this.exoPlayer.getVideoComponent().setVideoSurfaceHolder(surfaceHolder);
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
            this.postOnPlayErrorOnMainThread(throwable.toString());
            return;
        }
    }

    public void setFullScreenLoadingView(View view) {
        if (view != null) {
            try {
                this.mFullScreenLoadingView = view;
                return;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
            }
        }
    }

    public void setIsComplete(boolean bl) {
        this.mIsComplete = bl;
    }

    public void setIsFrontDesk(boolean bl) {
        try {
            this.mIsFrontDesk = bl;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public void setPlaybackParams(float f2) {
        try {
            if (this.exoPlayerIsPlaying()) {
                PlaybackParameters playbackParameters = new PlaybackParameters(f2);
                this.exoPlayer.setPlaybackParameters(playbackParameters);
                return;
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(f2);
            this.exoPlayer.setPlaybackParameters(playbackParameters);
            this.exoPlayer.stop();
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
            return;
        }
    }

    public void setSelfVideoFeedsPlayerListener(VideoPlayerStatusListener videoPlayerStatusListener) {
        this.mInnerVFPLisener = videoPlayerStatusListener;
    }

    public void setVideoFeedsPlayerListener(VideoPlayerStatusListener videoPlayerStatusListener) {
        this.mOutterVFListener = videoPlayerStatusListener;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setVolume(float f2, float f3) {
        SimpleExoPlayer simpleExoPlayer = this.exoPlayer;
        if (simpleExoPlayer == null) return;
        try {
            simpleExoPlayer.setVolume(f3);
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
    }

    public void showLoading() {
        Handler handler;
        block3 : {
            try {
                handler = this.mHandler;
                if (handler != null) break block3;
                return;
            }
            catch (Exception exception) {
                aa.d((String)TAG, (String)exception.getMessage());
                return;
            }
        }
        handler.post(new Runnable(){

            public void run() {
                if (VideoFeedsPlayer.this.mFullScreenLoadingView != null) {
                    VideoFeedsPlayer.this.mFullScreenLoadingView.setVisibility(0);
                }
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void start(int n2) {
        try {
            if (!this.mHasPrepare) {
                return;
            }
            if (this.exoPlayer == null) return;
            if (this.exoPlayerIsPlaying()) return;
            if (n2 > 0) {
                this.exoPlayer.seekTo((long)n2);
                this.play();
                return;
            }
            this.play();
            this.mIsPlaying = true;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void start(boolean bl) {
        try {
            if (!this.mHasPrepare) {
                return;
            }
            if (this.exoPlayer == null) return;
            if (this.exoPlayerIsPlaying()) return;
            this.showLoading();
            this.play();
            this.mIsPlaying = true;
            if (bl) {
                this.startPlayProgressTimer();
            }
            aa.b((String)TAG, (String)"start");
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void stop() {
        try {
            if (!this.mHasPrepare) {
                return;
            }
            if (this.exoPlayer != null && this.exoPlayerIsPlaying()) {
                this.hideLoading();
                this.exoPlayer.stop();
                this.mHasPrepare = false;
                this.mIsPlaying = false;
                this.mIsComplete = true;
                return;
            }
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

}

