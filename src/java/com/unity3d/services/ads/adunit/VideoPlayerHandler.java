/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.VideoView
 *  com.safedk.android.internal.partials.UnityAdsVideoBridge
 *  com.unity3d.services.ads.api.VideoPlayer
 *  java.lang.Object
 */
package com.unity3d.services.ads.adunit;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.safedk.android.internal.partials.UnityAdsVideoBridge;
import com.unity3d.services.ads.adunit.IAdUnitActivity;
import com.unity3d.services.ads.adunit.IAdUnitViewHandler;
import com.unity3d.services.ads.api.VideoPlayer;
import com.unity3d.services.ads.video.VideoPlayerView;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.ViewUtilities;

public class VideoPlayerHandler
implements IAdUnitViewHandler {
    private RelativeLayout _videoContainer;
    private VideoPlayerView _videoView;

    @Override
    public boolean create(IAdUnitActivity iAdUnitActivity) {
        DeviceLog.entered();
        if (this._videoContainer == null) {
            this._videoContainer = new RelativeLayout(iAdUnitActivity.getContext());
        }
        if (this._videoView == null) {
            this._videoView = new VideoPlayerView(iAdUnitActivity.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            this._videoView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this._videoContainer.addView((View)this._videoView);
            VideoPlayer.setVideoPlayerView((VideoPlayerView)this._videoView);
        }
        return true;
    }

    @Override
    public boolean destroy() {
        RelativeLayout relativeLayout;
        DeviceLog.entered();
        VideoPlayerView videoPlayerView = this._videoView;
        if (videoPlayerView != null) {
            videoPlayerView.stopVideoProgressTimer();
            UnityAdsVideoBridge.VideoViewStop((VideoView)this._videoView);
            ViewUtilities.removeViewFromParent((View)this._videoView);
            if (this._videoView.equals((Object)VideoPlayer.getVideoPlayerView())) {
                VideoPlayer.setVideoPlayerView(null);
            }
            this._videoView = null;
        }
        if ((relativeLayout = this._videoContainer) != null) {
            ViewUtilities.removeViewFromParent((View)relativeLayout);
            this._videoContainer = null;
        }
        return true;
    }

    @Override
    public View getView() {
        return this._videoContainer;
    }

    @Override
    public void onCreate(IAdUnitActivity iAdUnitActivity, Bundle bundle) {
        this.create(iAdUnitActivity);
    }

    @Override
    public void onDestroy(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onPause(IAdUnitActivity iAdUnitActivity) {
        this.destroy();
    }

    @Override
    public void onResume(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onStart(IAdUnitActivity iAdUnitActivity) {
    }

    @Override
    public void onStop(IAdUnitActivity iAdUnitActivity) {
    }
}

