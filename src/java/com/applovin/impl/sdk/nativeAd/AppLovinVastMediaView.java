/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.PointF
 *  android.graphics.drawable.AnimatedVectorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ak
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.an
 *  com.applovin.exoplayer2.an$a
 *  com.applovin.exoplayer2.an$b
 *  com.applovin.exoplayer2.an$c
 *  com.applovin.exoplayer2.an$e
 *  com.applovin.exoplayer2.aw
 *  com.applovin.exoplayer2.aw$a
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.i$a
 *  com.applovin.exoplayer2.k.p
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.impl.c.f
 *  com.applovin.impl.c.g
 *  com.applovin.impl.c.k
 *  com.applovin.impl.c.l
 *  com.applovin.impl.c.m
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  java.lang.Boolean
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.nativeAd;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.an$b$-CC;
import com.applovin.exoplayer2.aw;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.u;
import com.applovin.exoplayer2.j.h;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.p;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.f;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.k;
import com.applovin.impl.c.a;
import com.applovin.impl.c.f;
import com.applovin.impl.c.g;
import com.applovin.impl.c.k;
import com.applovin.impl.c.l;
import com.applovin.impl.c.m;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.nativeAd.AppLovinMediaView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.utils.x;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class AppLovinVastMediaView
extends AppLovinMediaView
implements AppLovinCommunicatorSubscriber {
    private static final String COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING = "PROGRESS_TRACKING";
    private static final long FADE_ANIMATION_DURATION_MILLIS = 250L;
    private static final String TAG = "AppLovinVastMediaView";
    private final AtomicBoolean automaticPauseHandled;
    private final AtomicBoolean automaticResumeHandled;
    private final Handler countdownHandler;
    private final com.applovin.impl.adview.k countdownManager;
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled;
    private boolean isVideoMuted;
    private boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    private long lastVideoPositionFromPauseMillis;
    private final com.applovin.impl.sdk.utils.a lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled;
    private final aw mediaPlayer;
    private ImageView muteButtonImageView;
    private ImageView playPauseButtonImageView;
    private FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    private final com.applovin.impl.c.a vastAd;
    private long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified;
    private final Set<k> videoProgressTrackers;
    private final com.applovin.exoplayer2.ui.g videoView;
    private boolean videoWasCompleted;
    private LinearLayout videoWidgetLinearLayout;
    private Activity viewActivity;

    public AppLovinVastMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, o o2, Context context) {
        HashSet hashSet;
        Handler handler;
        aw aw2;
        boolean bl;
        com.applovin.exoplayer2.ui.g g2;
        com.applovin.impl.c.a a2;
        super(appLovinNativeAdImpl, o2, context);
        this.countdownHandler = handler = new Handler(Looper.getMainLooper());
        this.countdownManager = new com.applovin.impl.adview.k(handler, this.sdk);
        this.videoEndListenerNotified = new AtomicBoolean();
        this.mediaErrorHandled = new AtomicBoolean();
        this.initialOnAttachedToWindowHandled = new AtomicBoolean();
        this.automaticPauseHandled = new AtomicBoolean();
        this.automaticResumeHandled = new AtomicBoolean();
        this.isVideoMuted = true;
        this.lastVideoPositionFromPauseMillis = -1L;
        this.videoProgressTrackers = hashSet = new HashSet();
        this.lifecycleCallbacksAdapter = new com.applovin.impl.sdk.utils.a(){

            public void onActivityPaused(Activity activity) {
                if (activity.equals((Object)AppLovinVastMediaView.this.viewActivity)) {
                    AppLovinVastMediaView.this.maybeHandlePause();
                }
            }

            public void onActivityResumed(Activity activity) {
                if (activity.equals((Object)AppLovinVastMediaView.this.viewActivity) && !AppLovinVastMediaView.this.isVideoPausedByUser) {
                    AppLovinVastMediaView.this.maybeHandleResume();
                }
            }
        };
        this.vastAd = a2 = appLovinNativeAdImpl.getVastAd();
        this.isVideoStream = bl = a2.f();
        if (bl) {
            AppLovinCommunicator.getInstance((Context)context).subscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
        }
        if (a2.aX()) {
            this.industryIconImageView = g.a((Uri)a2.aW().a(), (Context)context, (o)o2);
            int n2 = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(com.applovin.impl.sdk.c.b.fn)));
            this.industryIconImageView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n2, n2, ((Integer)o2.a(com.applovin.impl.sdk.c.b.fp)).intValue()));
            this.industryIconImageView.setOnClickListener((View.OnClickListener)new a());
            this.addView((View)this.industryIconImageView);
        }
        if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.fu)).booleanValue()) {
            LinearLayout linearLayout;
            int n3;
            ImageView imageView;
            this.videoWidgetLinearLayout = linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            this.videoWidgetLinearLayout.setBackgroundResource(R.drawable.applovin_rounded_black_background);
            this.videoWidgetLinearLayout.setAlpha(((Float)o2.a(com.applovin.impl.sdk.c.b.ft)).floatValue());
            this.playPauseButtonImageView = imageView = new ImageView(context);
            imageView.setClickable(true);
            d d2 = new d();
            this.playPauseButtonImageView.setOnClickListener((View.OnClickListener)d2);
            int n4 = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(com.applovin.impl.sdk.c.b.fr)));
            this.playPauseButtonImageView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n4, n4));
            this.populatePlayPauseImage(false);
            this.videoWidgetLinearLayout.addView((View)this.playPauseButtonImageView);
            this.muteButtonImageView = new ImageView(context);
            if (this.populateMuteImage(this.isVideoMuted)) {
                n3 = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(com.applovin.impl.sdk.c.b.fq)));
                this.muteButtonImageView.setClickable(true);
                this.muteButtonImageView.setOnClickListener((View.OnClickListener)d2);
                this.muteButtonImageView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n3, n3));
                this.videoWidgetLinearLayout.addView((View)this.muteButtonImageView);
            } else {
                n3 = 0;
            }
            int n5 = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(com.applovin.impl.sdk.c.b.fs)));
            this.videoWidgetLinearLayout.setPadding(n5, n5, n5, n5);
            int n6 = n4 + n3;
            int n7 = n5 * 2;
            int n8 = n6 + n7;
            int n9 = n7 + Math.max((int)n4, (int)n3);
            this.videoWidgetLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n8, n9, 8388691));
            this.addView((View)this.videoWidgetLinearLayout);
        }
        if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.fv)).booleanValue()) {
            FrameLayout frameLayout;
            this.replayIconContainer = frameLayout = new FrameLayout(this.getContext());
            frameLayout.setBackgroundColor(-16777216);
            this.replayIconContainer.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            this.replayIconContainer.setVisibility(4);
            d d3 = new d();
            this.replayIconContainer.setOnClickListener((View.OnClickListener)d3);
            ImageView imageView = new ImageView(this.getContext());
            int n10 = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(com.applovin.impl.sdk.c.b.fw)));
            imageView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n10, n10, 17));
            imageView.setImageResource(R.drawable.applovin_ic_replay_icon);
            imageView.setAdjustViewBounds(true);
            imageView.setMaxHeight(this.replayIconContainer.getHeight());
            imageView.setMaxWidth(this.replayIconContainer.getWidth());
            this.replayIconContainer.addView((View)imageView);
            this.addView((View)this.replayIconContainer);
        }
        this.mediaPlayer = aw2 = new aw.a(this.getContext()).a();
        c c2 = new c();
        aw2.a((an.b)c2);
        aw2.c(0);
        this.videoView = g2 = new com.applovin.exoplayer2.ui.g(this.getContext());
        g2.b();
        g2.setControllerVisibilityListener(c2);
        g2.setPlayer((an)aw2);
        g2.setOnTouchListener((View.OnTouchListener)new AppLovinTouchToClickListener(o2, (com.applovin.impl.sdk.c.b<Integer>)com.applovin.impl.sdk.c.b.bc, this.getContext(), new b(appLovinNativeAdImpl)));
        this.addView((View)g2);
        this.bringChildToFront((View)this.industryIconImageView);
        this.bringChildToFront((View)this.videoWidgetLinearLayout);
        this.prepareMediaPlayer();
        appLovinNativeAdImpl.setVideoView((View)g2);
        hashSet.addAll(a2.a(a.c.d, l.a));
    }

    private void checkCachedAdResources(boolean bl) {
        List<Uri> list = w.a(bl, this.vastAd, this.sdk, this.getContext());
        if (list.isEmpty()) {
            return;
        }
        if (y.a()) {
            y y2 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Video failed due to missing resources: ");
            stringBuilder.append(list);
            y2.e(TAG, stringBuilder.toString());
        }
        this.finishVideo();
        this.showMediaImageView();
    }

    private void finishVideo() {
        this.maybeFireTrackers(a.c.d, "close");
        this.maybeHandlePause();
        this.sdk.E().b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted) {
            this.maybeFireRemainingCompletionTrackers();
            this.vastAd.g().i();
        }
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            long l2 = SystemClock.elapsedRealtime() - this.startTimeMillis;
            this.sdk.v().trackVideoEnd((e)this.vastAd, TimeUnit.MILLISECONDS.toSeconds(l2), this.getVideoPercentViewed(), this.isVideoStream);
        }
    }

    private int getVideoPercentViewed() {
        long l2 = this.mediaPlayer.I();
        if (this.videoWasCompleted) {
            return 100;
        }
        if (l2 > 0L) {
            return (int)(100.0f * ((float)l2 / (float)this.videoDurationMillis));
        }
        return this.savedVideoPercentViewed;
    }

    private void handleMediaError(String string) {
        if (y.a()) {
            this.logger.e(TAG, string);
        }
        this.maybeFireTrackers(a.c.h, f.m);
        this.vastAd.g().a(string);
        if (this.mediaErrorHandled.compareAndSet(false, true)) {
            this.finishVideo();
            this.showMediaImageView();
        }
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (this.getVideoPercentViewed() >= this.vastAd.T() && !this.videoProgressTrackers.isEmpty()) {
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Firing ");
                stringBuilder.append(this.videoProgressTrackers.size());
                stringBuilder.append(" un-fired video progress trackers when video was completed.");
                y2.d(TAG, stringBuilder.toString());
            }
            this.maybeFireTrackers(this.videoProgressTrackers);
        }
    }

    private void maybeFireTrackers(a.c c2) {
        this.maybeFireTrackers(c2, f.a);
    }

    private void maybeFireTrackers(a.c c2, f f2) {
        this.maybeFireTrackers(c2, "", f2);
    }

    private void maybeFireTrackers(a.c c2, String string) {
        this.maybeFireTrackers(c2, string, f.a);
    }

    private void maybeFireTrackers(a.c c2, String string, f f2) {
        this.maybeFireTrackers(this.vastAd.a(c2, string), f2);
    }

    private void maybeFireTrackers(Set<k> set) {
        this.maybeFireTrackers(set, f.a);
    }

    private void maybeFireTrackers(Set<k> set, f f2) {
        if (set != null) {
            if (set.isEmpty()) {
                return;
            }
            long l2 = TimeUnit.MILLISECONDS.toSeconds(this.mediaPlayer.I());
            com.applovin.impl.c.o o2 = this.vastAd.aU();
            Uri uri = o2 != null ? o2.a() : null;
            Uri uri2 = uri;
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Firing ");
                stringBuilder.append(set.size());
                stringBuilder.append(" tracker(s): ");
                stringBuilder.append(set);
                y2.b(TAG, stringBuilder.toString());
            }
            m.a(set, (long)l2, (Uri)uri2, (f)f2, (o)this.sdk);
        }
    }

    private void maybeHandleOnAttachedToWindow() {
        if (!this.initialOnAttachedToWindowHandled.compareAndSet(false, true)) {
            return;
        }
        if (this.industryIconImageView != null && this.vastAd.aX()) {
            this.maybeFireTrackers(a.c.f);
            this.industryIconImageView.setVisibility(0);
        }
        this.startTimeMillis = SystemClock.elapsedRealtime();
        this.maybeFireTrackers(a.c.a);
        this.maybeFireTrackers(a.c.d, "creativeView");
        this.vastAd.g().d();
        this.vastAd.setHasShown(true);
        this.sdk.v().trackImpression((e)this.vastAd);
        this.viewActivity = com.applovin.impl.sdk.utils.b.a((View)w.a((View)this));
        this.sdk.E().a(this.lifecycleCallbacksAdapter);
        this.mediaPlayer.a(true);
        this.countdownManager.a(COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING, TimeUnit.SECONDS.toMillis(1L), new k.a(){

            @Override
            public void a() {
                long l2 = AppLovinVastMediaView.this.mediaPlayer.H() - AppLovinVastMediaView.this.mediaPlayer.I();
                long l3 = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis - l2);
                int n2 = AppLovinVastMediaView.this.getVideoPercentViewed();
                HashSet hashSet = new HashSet();
                for (k k2 : new HashSet((Collection)AppLovinVastMediaView.this.videoProgressTrackers)) {
                    if (!k2.a(l3, n2)) continue;
                    hashSet.add((Object)k2);
                    AppLovinVastMediaView.this.videoProgressTrackers.remove((Object)k2);
                }
                AppLovinVastMediaView.this.maybeFireTrackers((Set<k>)((Set)hashSet));
                if (n2 >= 25 && n2 < 50) {
                    AppLovinVastMediaView.this.vastAd.g().f();
                    return;
                }
                if (n2 >= 50 && n2 < 75) {
                    AppLovinVastMediaView.this.vastAd.g().g();
                    return;
                }
                if (n2 >= 75) {
                    AppLovinVastMediaView.this.vastAd.g().h();
                }
            }

            @Override
            public boolean b() {
                return true ^ AppLovinVastMediaView.this.videoWasCompleted;
            }
        });
    }

    private void maybeHandlePause() {
        if (!this.automaticPauseHandled.compareAndSet(false, true)) {
            return;
        }
        this.maybeFireTrackers(a.c.d, "pause");
        this.vastAd.g().j();
        this.pauseVideo();
        this.populatePlayPauseImage(true);
        this.automaticResumeHandled.set(false);
    }

    private void maybeHandleResume() {
        if (!this.automaticResumeHandled.compareAndSet(false, true)) {
            return;
        }
        this.maybeFireTrackers(a.c.d, "resume");
        this.vastAd.g().k();
        if (this.lastVideoPositionFromPauseMillis >= 0L) {
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resuming video at position ");
                stringBuilder.append(this.lastVideoPositionFromPauseMillis);
                y2.b(TAG, stringBuilder.toString());
            }
            this.mediaPlayer.a(true);
            this.countdownManager.a();
            this.lastVideoPositionFromPauseMillis = -1L;
        } else if (y.a()) {
            y y3 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid last video position, isVideoPlaying=");
            stringBuilder.append(this.mediaPlayer.a());
            y3.b(TAG, stringBuilder.toString());
        }
        this.populatePlayPauseImage(false);
        this.automaticPauseHandled.set(false);
    }

    private void pauseVideo() {
        if (y.a()) {
            this.logger.b(TAG, "Pausing video");
        }
        this.savedVideoPercentViewed = this.getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.mediaPlayer.I();
        this.mediaPlayer.a(false);
        this.countdownManager.c();
        if (y.a()) {
            y y2 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Paused video at position ");
            stringBuilder.append(this.lastVideoPositionFromPauseMillis);
            stringBuilder.append(" ms");
            y2.b(TAG, stringBuilder.toString());
        }
    }

    private boolean populateMuteImage(boolean bl) {
        int n2;
        if (this.muteButtonImageView == null) {
            return false;
        }
        com.applovin.impl.c.a a2 = this.vastAd;
        Uri uri = bl ? a2.aJ() : a2.aK();
        if (uri != null) {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
            this.muteButtonImageView.setImageURI(uri);
            StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
            return true;
        }
        if (!com.applovin.impl.sdk.utils.h.d()) {
            return false;
        }
        Context context = this.getContext();
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable)context.getDrawable(n2 = bl ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable == null) {
            return false;
        }
        this.muteButtonImageView.setImageDrawable((Drawable)animatedVectorDrawable);
        animatedVectorDrawable.start();
        return true;
    }

    private void populatePlayPauseImage(boolean bl) {
        if (this.playPauseButtonImageView == null) {
            return;
        }
        com.applovin.impl.c.a a2 = this.vastAd;
        Uri uri = bl ? a2.aH() : a2.aI();
        if (uri != null) {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
            this.playPauseButtonImageView.setImageURI(uri);
            StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
            return;
        }
        int n2 = bl ? R.drawable.applovin_ic_play_icon : R.drawable.applovin_ic_pause_icon;
        this.playPauseButtonImageView.setImageResource(n2);
    }

    private void prepareMediaPlayer() {
        this.checkCachedAdResources(true ^ this.isVideoStream);
        u u2 = new u.a((i.a)new p(this.getContext(), ai.a((Context)this.getContext(), (String)"com.applovin.sdk"))).a(ab.a((Uri)this.vastAd.h()));
        boolean bl = true ^ this.isVideoMuted;
        this.mediaPlayer.a((float)bl);
        this.mediaPlayer.a((com.applovin.exoplayer2.h.p)u2);
        this.mediaPlayer.w();
        this.mediaPlayer.a(false);
    }

    private void showMediaImageView() {
        ImageView imageView;
        if (this.imageView.getDrawable() == null) {
            return;
        }
        this.imageView.setVisibility(0);
        this.videoView.setVisibility(8);
        LinearLayout linearLayout = this.videoWidgetLinearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if ((imageView = this.industryIconImageView) != null) {
            imageView.setVisibility(8);
        }
    }

    @Override
    public void destroy() {
        ImageView imageView;
        ImageView imageView2;
        FrameLayout frameLayout;
        this.finishVideo();
        ImageView imageView3 = this.industryIconImageView;
        if (imageView3 != null) {
            imageView3.setOnClickListener(null);
        }
        if ((imageView2 = this.playPauseButtonImageView) != null) {
            imageView2.setOnClickListener(null);
        }
        if ((imageView = this.muteButtonImageView) != null) {
            imageView.setOnClickListener(null);
        }
        if ((frameLayout = this.replayIconContainer) != null) {
            frameLayout.setOnClickListener(null);
        }
        this.videoView.setOnTouchListener(null);
        this.viewActivity = null;
        this.mediaPlayer.E();
        this.vastAd.g().e();
        this.countdownManager.b();
        this.countdownHandler.removeCallbacksAndMessages(null);
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance((Context)this.getContext()).unsubscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
        }
        super.destroy();
    }

    public String getCommunicatorId() {
        return TAG;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.maybeHandleOnAttachedToWindow();
        if (!this.isVideoPausedByUser) {
            this.maybeHandleResume();
        }
    }

    protected void onDetachedFromWindow() {
        this.maybeHandlePause();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (!"video_caching_failed".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            return;
        }
        Bundle bundle = appLovinCommunicatorMessage.getMessageData();
        long l2 = bundle.getLong("ad_id");
        if (((Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.go)).booleanValue() && l2 == this.vastAd.getAdIdNumber() && this.isVideoStream) {
            int n2 = bundle.getInt("load_response_code");
            String string = bundle.getString("load_exception_message");
            if (!(string == null && n2 >= 200 && n2 < 300 || this.videoWasCompleted || this.mediaPlayer.a())) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Video cache error during stream. ResponseCode=");
                stringBuilder.append(n2);
                stringBuilder.append(", exception=");
                stringBuilder.append(string);
                this.handleMediaError(stringBuilder.toString());
            }
        }
    }

    private class a
    implements View.OnClickListener {
        private a() {
        }

        public void onClick(View view) {
            g g2 = AppLovinVastMediaView.this.vastAd.aW();
            if (g2 == null) {
                return;
            }
            Uri uri = g2.b();
            if (uri == null) {
                return;
            }
            if (y.a()) {
                y y2 = AppLovinVastMediaView.this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Industry icon clicked, opening URL: ");
                stringBuilder.append((Object)uri);
                y2.b(AppLovinVastMediaView.TAG, stringBuilder.toString());
            }
            AppLovinVastMediaView.this.maybeFireTrackers(a.c.g);
            com.applovin.impl.sdk.utils.u.a(uri, view.getContext(), AppLovinVastMediaView.this.sdk);
        }
    }

    private class b
    implements AppLovinTouchToClickListener.OnClickListener {
        private final AppLovinNativeAdImpl b;

        public b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.b = appLovinNativeAdImpl;
        }

        @Override
        public void onClick(View view, PointF pointF) {
            AppLovinVastMediaView.this.maybeFireTrackers(a.c.b);
            AppLovinVastMediaView.this.vastAd.g().o();
            if (!AppLovinVastMediaView.this.vastAd.E()) {
                return;
            }
            Uri uri = AppLovinVastMediaView.this.vastAd.k();
            if (uri == null) {
                return;
            }
            if (y.a()) {
                AppLovinVastMediaView.this.logger.b(AppLovinVastMediaView.TAG, "Clicking through video");
            }
            AppLovinVastMediaView.this.sdk.v().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.this.vastAd.a(pointF, false));
            this.b.handleNativeAdClick(uri, null, AppLovinVastMediaView.this.getContext());
        }
    }

    private class c
    implements an.b,
    f.d {
        private c() {
        }

        @Override
        public void a(int n2) {
            if (n2 == 0) {
                AppLovinVastMediaView.this.videoView.b();
            }
        }

        public /* synthetic */ void a(ab ab2, int n2) {
            an$b$-CC.$default$a((an.b)this, ab2, n2);
        }

        public /* synthetic */ void a(ac ac2) {
            an$b$-CC.$default$a((an.b)this, ac2);
        }

        public void a(ak ak2) {
            AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Video view error (");
            stringBuilder.append((Object)ak2);
            stringBuilder.append(")");
            appLovinVastMediaView.handleMediaError(stringBuilder.toString());
        }

        public /* synthetic */ void a(am am2) {
            an$b$-CC.$default$a((an.b)this, am2);
        }

        public /* synthetic */ void a(an.a a2) {
            an$b$-CC.$default$a((an.b)this, a2);
        }

        public /* synthetic */ void a(an.e e2, an.e e3, int n2) {
            an$b$-CC.$default$a(this, e2, e3, n2);
        }

        public /* synthetic */ void a(an an2, an.c c2) {
            an$b$-CC.$default$a((an.b)this, an2, c2);
        }

        public /* synthetic */ void a(ba ba2, int n2) {
            an$b$-CC.$default$a((an.b)this, ba2, n2);
        }

        public /* synthetic */ void a(ad ad2, h h2) {
            an$b$-CC.$default$a((an.b)this, ad2, h2);
        }

        public /* synthetic */ void a(boolean bl, int n2) {
            an$b$-CC.$default$a((an.b)this, bl, n2);
        }

        public /* synthetic */ void b() {
            an$b$-CC.$default$b(this);
        }

        public void b(int n2) {
            if (y.a()) {
                y y2 = AppLovinVastMediaView.this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Player state changed to state ");
                stringBuilder.append(n2);
                stringBuilder.append(" and will play when ready: ");
                stringBuilder.append(AppLovinVastMediaView.this.mediaPlayer.x());
                y2.b(AppLovinVastMediaView.TAG, stringBuilder.toString());
            }
            if (n2 == 3) {
                boolean bl = true ^ AppLovinVastMediaView.this.isVideoMuted;
                AppLovinVastMediaView.this.mediaPlayer.a((float)bl);
                AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
                appLovinVastMediaView.videoDurationMillis = appLovinVastMediaView.mediaPlayer.H();
                AppLovinVastMediaView.this.vastAd.g().a((float)TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis), w.c(AppLovinVastMediaView.this.sdk));
                if (y.a()) {
                    y y3 = AppLovinVastMediaView.this.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MediaPlayer prepared: ");
                    stringBuilder.append((Object)AppLovinVastMediaView.this.mediaPlayer);
                    y3.b(AppLovinVastMediaView.TAG, stringBuilder.toString());
                }
                AppLovinVastMediaView.this.countdownManager.a();
                return;
            }
            if (n2 == 4) {
                if (y.a()) {
                    AppLovinVastMediaView.this.logger.b(AppLovinVastMediaView.TAG, "Video completed");
                }
                AppLovinVastMediaView.this.videoWasCompleted = true;
                AppLovinVastMediaView.this.finishVideo();
                if (AppLovinVastMediaView.this.replayIconContainer != null) {
                    x.a((View)AppLovinVastMediaView.this.replayIconContainer, 250L, new Runnable(){

                        public void run() {
                            AppLovinVastMediaView.this.mediaPlayer.a(0L);
                        }
                    });
                    return;
                }
                AppLovinVastMediaView.this.showMediaImageView();
            }
        }

        public /* synthetic */ void b(ak ak2) {
            an$b$-CC.$default$b((an.b)this, ak2);
        }

        public /* synthetic */ void b(boolean bl, int n2) {
            an$b$-CC.$default$b(this, bl, n2);
        }

        public /* synthetic */ void b_(boolean bl) {
            an$b$-CC.$default$b_(this, bl);
        }

        public /* synthetic */ void c(int n2) {
            an$b$-CC.$default$c((an.b)this, n2);
        }

        public /* synthetic */ void c(boolean bl) {
            an$b$-CC.$default$c((an.b)this, bl);
        }

        public /* synthetic */ void d(int n2) {
            an$b$-CC.$default$d((an.b)this, n2);
        }

        public /* synthetic */ void d(boolean bl) {
            an$b$-CC.$default$d((an.b)this, bl);
        }

        public /* synthetic */ void e(int n2) {
            an$b$-CC.$default$e((an.b)this, n2);
        }

        public /* synthetic */ void e(boolean bl) {
            an$b$-CC.$default$e((an.b)this, bl);
        }

    }

    private class d
    implements View.OnClickListener {
        private d() {
        }

        public void onClick(View view) {
            if (view == AppLovinVastMediaView.this.playPauseButtonImageView) {
                if (AppLovinVastMediaView.this.mediaPlayer.a()) {
                    AppLovinVastMediaView.this.isVideoPausedByUser = true;
                    AppLovinVastMediaView.this.maybeHandlePause();
                    return;
                }
                AppLovinVastMediaView.this.isVideoPausedByUser = false;
                AppLovinVastMediaView.this.maybeHandleResume();
                return;
            }
            if (view == AppLovinVastMediaView.this.muteButtonImageView) {
                boolean bl = true ^ AppLovinVastMediaView.this.isVideoMuted;
                AppLovinVastMediaView.this.isVideoMuted = bl;
                boolean bl2 = bl ^ true;
                AppLovinVastMediaView.this.mediaPlayer.a((float)bl2);
                AppLovinVastMediaView.this.populateMuteImage(bl);
                return;
            }
            if (view == AppLovinVastMediaView.this.replayIconContainer) {
                x.b((View)AppLovinVastMediaView.this.replayIconContainer, 250L, new Runnable(){

                    public void run() {
                        AppLovinVastMediaView.this.videoWasCompleted = false;
                        AppLovinVastMediaView.this.automaticResumeHandled.set(false);
                        AppLovinVastMediaView.this.sdk.E().a(AppLovinVastMediaView.this.lifecycleCallbacksAdapter);
                        AppLovinVastMediaView.this.maybeHandleResume();
                    }
                });
            }
        }

    }

}

