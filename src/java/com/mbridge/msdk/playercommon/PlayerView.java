/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.LayoutInflater
 *  android.view.MotionEvent
 *  android.view.Surface
 *  android.view.SurfaceHolder
 *  android.view.SurfaceHolder$Callback
 *  android.view.SurfaceView
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.LinearLayout
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.t
 *  com.mbridge.msdk.playercommon.PlayerView$1
 *  com.mbridge.msdk.playercommon.PlayerView$MySurfaceHoldeCallback
 *  com.mbridge.msdk.playercommon.VideoFeedsPlayer
 *  com.mbridge.msdk.playercommon.VideoPlayerStatusListener
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.playercommon;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.playercommon.VideoFeedsPlayer;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import org.json.JSONException;
import org.json.JSONObject;

/*
 * Exception performing whole class analysis.
 */
public class PlayerView
extends LinearLayout {
    public static final String TAG = "PlayerView";
    private boolean isBTVideo;
    private boolean isBTVideoPlaying;
    private boolean mInitState;
    private boolean mIsCovered;
    private boolean mIsFirstCreateHolder;
    private boolean mIsNeedToRepeatPrepare;
    private boolean mIsSurfaceHolderDestoryed;
    private LinearLayout mLlSurContainer;
    private LinearLayout mLoadingView;
    private String mPlayUrl;
    private SurfaceHolder mSurfaceHolder;
    private VideoFeedsPlayer mVideoFeedsPlayer;
    protected int orientation;
    protected float xInScreen;
    protected float yInScreen;

    public PlayerView(Context context) {
        super(context);
        this.mInitState = false;
        this.mIsFirstCreateHolder = true;
        this.mIsSurfaceHolderDestoryed = false;
        this.mIsCovered = false;
        this.mIsNeedToRepeatPrepare = false;
        this.isBTVideo = false;
        this.isBTVideoPlaying = false;
        this.orientation = 1;
        this.init();
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInitState = false;
        this.mIsFirstCreateHolder = true;
        this.mIsSurfaceHolderDestoryed = false;
        this.mIsCovered = false;
        this.mIsNeedToRepeatPrepare = false;
        this.isBTVideo = false;
        this.isBTVideoPlaying = false;
        this.orientation = 1;
        this.init();
    }

    static /* synthetic */ VideoFeedsPlayer access$100(PlayerView playerView) {
        return playerView.mVideoFeedsPlayer;
    }

    static /* synthetic */ SurfaceHolder access$202(PlayerView playerView, SurfaceHolder surfaceHolder) {
        playerView.mSurfaceHolder = surfaceHolder;
        return surfaceHolder;
    }

    static /* synthetic */ boolean access$302(PlayerView playerView, boolean bl) {
        playerView.mIsFirstCreateHolder = bl;
        return bl;
    }

    static /* synthetic */ boolean access$400(PlayerView playerView) {
        return playerView.mIsSurfaceHolderDestoryed;
    }

    static /* synthetic */ boolean access$402(PlayerView playerView, boolean bl) {
        playerView.mIsSurfaceHolderDestoryed = bl;
        return bl;
    }

    static /* synthetic */ boolean access$502(PlayerView playerView, boolean bl) {
        playerView.mIsNeedToRepeatPrepare = bl;
        return bl;
    }

    static /* synthetic */ boolean access$600(PlayerView playerView) {
        return playerView.mIsCovered;
    }

    static /* synthetic */ boolean access$700(PlayerView playerView) {
        return playerView.isBTVideo;
    }

    static /* synthetic */ boolean access$800(PlayerView playerView) {
        return playerView.isBTVideoPlaying;
    }

    private void init() {
        try {
            this.initView();
            this.initPlayer();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    private void initPlayer() {
        this.mVideoFeedsPlayer = new VideoFeedsPlayer();
    }

    private void initView() {
        int n2 = t.a((Context)this.getContext(), (String)"mbridge_playercommon_player_view", (String)"layout");
        View view = LayoutInflater.from((Context)this.getContext()).inflate(n2, null);
        if (view != null) {
            this.mLlSurContainer = (LinearLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_playercommon_ll_sur_container", (String)"id"));
            this.mLoadingView = (LinearLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_playercommon_ll_loading", (String)"id"));
            this.addSurfaceView();
            this.addView(view, -1, -1);
        }
    }

    public void addSurfaceView() {
        try {
            SurfaceHolder surfaceHolder;
            aa.b((String)TAG, (String)"addSurfaceView");
            SurfaceView surfaceView = new SurfaceView(this.getContext().getApplicationContext());
            this.mSurfaceHolder = surfaceHolder = surfaceView.getHolder();
            surfaceHolder.setType(3);
            this.mSurfaceHolder.setKeepScreenOn(true);
            this.mSurfaceHolder.addCallback((SurfaceHolder.Callback)new /* Unavailable Anonymous Inner Class!! */);
            this.mLlSurContainer.addView((View)surfaceView, -1, -1);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public JSONObject buildH5JsonObject(int n2) {
        JSONObject jSONObject;
        void var4_7;
        block6 : {
            jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(a.f, af.a(b.d().g(), this.xInScreen));
                jSONObject2.put(a.g, af.a(b.d().g(), this.yInScreen));
                jSONObject2.put(a.i, n2);
                try {
                    this.orientation = this.getContext().getResources().getConfiguration().orientation;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                jSONObject2.put(a.j, this.orientation);
                jSONObject2.put(a.k, (double)af.e(this.getContext()));
                return jSONObject2;
            }
            catch (JSONException jSONException) {
                jSONObject = jSONObject2;
            }
            break block6;
            catch (JSONException jSONException) {
                // empty catch block
            }
        }
        var4_7.printStackTrace();
        return jSONObject;
    }

    public void closeSound() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            videoFeedsPlayer.closeSound();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void coverUnlockResume() {
        this.mVideoFeedsPlayer.setIsFrontDesk(true);
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            if (videoFeedsPlayer.hasPrepare() && !this.mIsNeedToRepeatPrepare) {
                this.start(true);
                return;
            }
            this.playVideo(0);
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int getCurPosition() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return 0;
        try {
            return videoFeedsPlayer.getCurPosition();
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
        return 0;
    }

    public int getDuration() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            return videoFeedsPlayer.getDuration();
        }
        return 0;
    }

    public void initBufferIngParam(int n2) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            videoFeedsPlayer.initBufferIngParam(n2);
        }
    }

    public boolean initVFPData(String string2, String string3, VideoPlayerStatusListener videoPlayerStatusListener) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        this.mPlayUrl = string2;
        this.mVideoFeedsPlayer.initPlayer(this.getContext(), (View)this.mLoadingView, string2, videoPlayerStatusListener);
        this.mInitState = true;
        return true;
    }

    public boolean isComplete() {
        boolean bl;
        block3 : {
            VideoFeedsPlayer videoFeedsPlayer;
            try {
                videoFeedsPlayer = this.mVideoFeedsPlayer;
                bl = false;
                if (videoFeedsPlayer == null) break block3;
            }
            catch (Throwable throwable) {
                aa.b((String)TAG, (String)throwable.getMessage(), (Throwable)throwable);
                return false;
            }
            boolean bl2 = videoFeedsPlayer.isComplete();
            bl = false;
            if (!bl2) break block3;
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isPlayIng() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return false;
        try {
            return videoFeedsPlayer.isPlayIng();
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
        return false;
    }

    public boolean isSilent() {
        return this.mVideoFeedsPlayer.isSilent();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void justSeekTo(int n2) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.justSeekTo(n2);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.xInScreen = motionEvent.getRawX();
        this.yInScreen = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onPause() {
        this.pause();
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.setIsFrontDesk(false);
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void onResume() {
        try {
            this.mVideoFeedsPlayer.setIsFrontDesk(true);
            if (this.mVideoFeedsPlayer != null && !this.mIsSurfaceHolderDestoryed && !this.isComplete()) {
                if (this.mVideoFeedsPlayer.hasPrepare()) {
                    this.resumeStart();
                    return;
                }
                this.playVideo(0);
                return;
            }
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void openSound() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            videoFeedsPlayer.openSound();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void pause() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.pause();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public boolean playVideo() {
        return this.playVideo(0);
    }

    public boolean playVideo(int n2) {
        VideoFeedsPlayer videoFeedsPlayer;
        block5 : {
            block4 : {
                try {
                    videoFeedsPlayer = this.mVideoFeedsPlayer;
                    if (videoFeedsPlayer != null) break block4;
                    return false;
                }
                catch (Throwable throwable) {
                    aa.b((String)TAG, (String)throwable.getMessage(), (Throwable)throwable);
                    return false;
                }
            }
            if (this.mInitState) break block5;
            return false;
        }
        videoFeedsPlayer.play(this.mPlayUrl, n2);
        this.mIsNeedToRepeatPrepare = false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void prepare() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.prepare();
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
    public void release() {
        try {
            SurfaceHolder surfaceHolder;
            VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
            if (videoFeedsPlayer != null) {
                videoFeedsPlayer.releasePlayer();
            }
            if ((surfaceHolder = this.mSurfaceHolder) == null) return;
            surfaceHolder.getSurface().release();
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
        }
    }

    public void removeSurface() {
        try {
            aa.b((String)TAG, (String)"removeSurface");
            this.mLlSurContainer.removeAllViews();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public void resumeStart() {
        try {
            this.start(true);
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
    public void seekTo(int n2) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.seekTo(n2);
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
    public void setDataSource() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.showLoading();
            this.mVideoFeedsPlayer.setDataSource();
            this.mIsNeedToRepeatPrepare = false;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }

    public void setDesk(boolean bl) {
        this.mVideoFeedsPlayer.setIsFrontDesk(bl);
    }

    public void setIsBTVideo(boolean bl) {
        this.isBTVideo = bl;
    }

    public void setIsBTVideoPlaying(boolean bl) {
        this.isBTVideoPlaying = bl;
    }

    public void setIsCovered(boolean bl) {
        try {
            this.mIsCovered = bl;
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
            return;
        }
    }

    public void setPlaybackParams(float f2) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            videoFeedsPlayer.setPlaybackParams(f2);
        }
    }

    public void setVolume(float f2, float f3) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer != null) {
            videoFeedsPlayer.setVolume(f2, f3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void start(int n2) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.start(n2);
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
    public void start(boolean bl) {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.start(bl);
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
    public void stop() {
        VideoFeedsPlayer videoFeedsPlayer = this.mVideoFeedsPlayer;
        if (videoFeedsPlayer == null) return;
        try {
            videoFeedsPlayer.stop();
            return;
        }
        catch (Exception exception) {
            aa.d((String)TAG, (String)exception.getMessage());
        }
    }
}

