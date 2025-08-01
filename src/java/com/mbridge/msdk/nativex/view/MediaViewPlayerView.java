/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.SurfaceTexture
 *  android.graphics.drawable.AnimationDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.LayoutInflater
 *  android.view.MotionEvent
 *  android.view.Surface
 *  android.view.TextureView
 *  android.view.TextureView$SurfaceTextureListener
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.DecelerateInterpolator
 *  android.view.animation.Interpolator
 *  android.webkit.URLUtil
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.ProgressBar
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.nativex.listener.a
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.playercommon.VideoNativePlayer
 *  com.mbridge.msdk.playercommon.VideoPlayerStatusListener
 *  com.mbridge.msdk.videocommon.download.a
 *  com.mbridge.msdk.videocommon.download.c
 *  com.mbridge.msdk.videocommon.view.MyImageView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.videocommon.download.c;
import com.mbridge.msdk.videocommon.view.MyImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

public class MediaViewPlayerView
extends LinearLayout
implements VideoPlayerStatusListener {
    private static Handler F = new Handler();
    private String A;
    private String B;
    private CampaignEx C;
    private com.mbridge.msdk.nativex.listener.a D;
    private Timer E;
    private com.mbridge.msdk.videocommon.download.a G;
    private VideoNativePlayer H;
    private a I;
    private AdSession J = null;
    private MediaEvents K = null;
    private boolean L = false;
    private boolean a = false;
    private boolean b = false;
    private boolean c = false;
    private boolean d = false;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = true;
    private boolean i = false;
    private boolean j = true;
    private boolean k = false;
    private volatile int l = -1;
    private boolean m = true;
    private boolean n = true;
    private TextureView o;
    private LinearLayout p;
    private Surface q;
    private ProgressBar r;
    private MyImageView s;
    private ImageView t;
    private ImageView u;
    private ImageView v;
    private ImageView w;
    private View x;
    private AnimationDrawable y;
    private AlphaAnimation z;

    public MediaViewPlayerView(Context context) {
        super(context);
        this.a();
    }

    public MediaViewPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
    }

    private void a() {
        try {
            this.c();
            this.b();
            return;
        }
        catch (Exception exception) {
            aa.d("MediaViewPlayerView", exception.getMessage());
            return;
        }
    }

    private void b() {
        VideoNativePlayer videoNativePlayer;
        this.H = videoNativePlayer = new VideoNativePlayer();
        videoNativePlayer.setSelfVideoFeedsPlayerListener((VideoPlayerStatusListener)this);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c() {
        int n2 = t.a(this.getContext(), "mbridge_nativex_playerview", "layout");
        View view = LayoutInflater.from((Context)this.getContext()).inflate(n2, null);
        if (view == null) return;
        try {
            TextureView textureView;
            ImageView imageView;
            AnimationDrawable animationDrawable;
            this.p = (LinearLayout)view.findViewById(t.a(this.getContext(), "mbridge_ll_loading", "id"));
            this.o = textureView = (TextureView)view.findViewById(t.a(this.getContext(), "mbridge_textureview", "id"));
            textureView.setKeepScreenOn(true);
            this.o.setSurfaceTextureListener((TextureView.SurfaceTextureListener)new b());
            this.r = (ProgressBar)view.findViewById(t.a(this.getContext(), "mbridge_progress", "id"));
            this.s = (MyImageView)view.findViewById(t.a(this.getContext(), "mbridge_iv_playend_pic", "id"));
            this.t = (ImageView)view.findViewById(t.a(this.getContext(), "mbridge_iv_play", "id"));
            this.u = (ImageView)view.findViewById(t.a(this.getContext(), "mbridge_iv_pause", "id"));
            this.v = (ImageView)view.findViewById(t.a(this.getContext(), "mbridge_iv_sound", "id"));
            this.x = view.findViewById(t.a(this.getContext(), "mbridge_view_cover", "id"));
            this.w = imageView = (ImageView)view.findViewById(t.a(this.getContext(), "mbridge_iv_sound_animation", "id"));
            this.y = animationDrawable = (AnimationDrawable)imageView.getDrawable();
            animationDrawable.start();
            this.d();
            this.addView(view, -1, -1);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    private void d() {
        this.v.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                try {
                    if (MediaViewPlayerView.this.k) {
                        MediaViewPlayerView.this.closeSound();
                        if (MediaViewPlayerView.this.D != null) {
                            MediaViewPlayerView.this.D.a();
                            return;
                        }
                    } else {
                        MediaViewPlayerView.this.openSound();
                        if (MediaViewPlayerView.this.D != null) {
                            MediaViewPlayerView.this.D.b();
                            return;
                        }
                    }
                }
                catch (Throwable throwable) {
                    aa.d("MediaViewPlayerView", throwable.getMessage());
                }
            }
        });
        this.u.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                try {
                    MediaViewPlayerView.this.pause();
                    MediaViewPlayerView.this.t.setVisibility(0);
                    MediaViewPlayerView.this.i();
                    MediaViewPlayerView.this.k();
                    if (MediaViewPlayerView.this.D != null) {
                        MediaViewPlayerView.this.D.c();
                    }
                    MediaViewPlayerView.this.e = true;
                    return;
                }
                catch (Throwable throwable) {
                    aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
                    return;
                }
            }
        });
        this.t.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                MediaViewPlayerView.this.onClickPlayButton();
            }
        });
    }

    private void e() {
        try {
            this.s.setVisibility(0);
            this.t.setVisibility(0);
            this.i();
            this.k();
            this.r.setVisibility(8);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
            return;
        }
    }

    private void f() {
        try {
            this.s.setVisibility(8);
            this.t.setVisibility(8);
            this.j();
            this.showProgressView(this.n);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
            return;
        }
    }

    private void g() {
        ImageView imageView;
        if (!this.d && (imageView = this.w) != null && imageView.getVisibility() != 0 && this.m) {
            this.w.setVisibility(0);
        }
    }

    static /* synthetic */ void g(MediaViewPlayerView mediaViewPlayerView) {
        mediaViewPlayerView.l();
        mediaViewPlayerView.E = new Timer();
        TimerTask timerTask = new TimerTask(){

            public final void run() {
                try {
                    MediaViewPlayerView.this.gonePauseView();
                    return;
                }
                catch (Throwable throwable) {
                    aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
                    return;
                }
            }
        };
        mediaViewPlayerView.E.schedule(timerTask, 2000L);
    }

    private void h() {
        if (this.w.getVisibility() == 0) {
            this.w.setVisibility(8);
        }
    }

    private void i() {
        this.x.setVisibility(0);
    }

    private void j() {
        if (this.t.getVisibility() != 0) {
            this.x.setVisibility(8);
        }
    }

    private void k() {
        this.u.setVisibility(8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l() {
        try {
            Timer timer;
            Handler handler = F;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            if ((timer = this.E) == null) return;
            timer.cancel();
            return;
        }
        catch (Exception exception) {
            aa.d("MediaViewPlayerView", exception.getMessage());
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private String m() {
        block9 : {
            var2_1 = this.C;
            if (var2_1 != null) break block9;
            return null;
        }
        try {
            if (this.G == null) {
                if (var2_1.getAdType() != 287 && this.C.getAdType() != 94) {
                    var13_2 = new StringBuilder();
                    var13_2.append(this.C.getId());
                    var13_2.append(this.C.getVideoUrlEncode());
                    var13_2.append(this.C.getBidToken());
                    var12_3 = var13_2.toString();
                } else {
                    var8_4 = new StringBuilder();
                    var8_4.append(this.C.getRequestId());
                    var8_4.append(this.C.getId());
                    var8_4.append(this.C.getVideoUrlEncode());
                    var12_3 = var8_4.toString();
                }
                this.G = c.getInstance().a(this.A, var12_3);
            }
            ** GOTO lbl25
        }
        catch (Exception var3_5) {
            try {
                aa.d("MediaViewPlayerView", var3_5.getMessage());
lbl25: // 2 sources:
                if ((var4_6 = this.G) != null && var4_6.j() == 5 && new File(var7_7 = this.G.h()).exists()) {
                    return var7_7;
                }
                var5_8 = this.C.getVideoUrlEncode();
                var6_9 = ak.b(var5_8);
                if (var6_9 == false) return null;
                return var5_8;
            }
            catch (Exception var1_10) {
                aa.d("MediaViewPlayerView", var1_10.getMessage());
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void closeSound() {
        this.k = false;
        try {
            if (this.H != null) {
                this.v.setImageResource(t.a(this.getContext(), "mbridge_nativex_sound_close", "drawable"));
                this.H.closeSound();
            }
            try {
                MediaEvents mediaEvents = this.K;
                if (mediaEvents == null) return;
                mediaEvents.volumeChange(0.0f);
                return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                aa.a("OMSDK", illegalArgumentException.getMessage());
                return;
            }
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    public boolean curIsFullScreen() {
        return this.d;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public Campaign getCampaign() {
        return this.C;
    }

    public boolean getIsActiviePause() {
        return this.e;
    }

    public void gonePauseView() {
        Handler handler = F;
        if (handler != null) {
            handler.post(new Runnable(){

                public final void run() {
                    try {
                        MediaViewPlayerView.this.k();
                        MediaViewPlayerView.this.j();
                        return;
                    }
                    catch (Exception exception) {
                        aa.d("MediaViewPlayerView", exception.getMessage());
                        return;
                    }
                }
            });
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean halfLoadingViewisVisible() {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return false;
        try {
            boolean bl = videoNativePlayer.loadingViewIsVisible();
            if (!bl) return false;
            return true;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean hasPrepare() {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return false;
        try {
            return videoNativePlayer.hasPrepare();
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public boolean initPlayerViewData(String var1_1, CampaignEx var2_2, boolean var3_3, VideoPlayerStatusListener var4_4, com.mbridge.msdk.videocommon.download.a var5_5, String var6_6) {
        if (TextUtils.isEmpty((CharSequence)var1_1)) {
            return false;
        }
        if (var2_2 == null) {
            return false;
        }
        this.B = var1_1;
        this.b = var3_3;
        this.C = var2_2;
        this.G = var5_5;
        this.A = var6_6;
        this.H.initParameter(var2_2.getVideoUrlEncode(), true, this.j, (View)this.s, var4_4);
        {
            catch (Exception var7_12) {
                aa.d("MediaViewPlayerView", var7_12.getMessage());
                this.a = false;
                return true;
            }
        }
        try {
            var10_7 = this.C;
            if (var10_7 != null && !ak.a(var11_8 = var10_7.getImageUrl()) && this.getContext() != null) {
                if (com.mbridge.msdk.foundation.same.c.b.a(this.getContext()).b(var11_8)) {
                    var12_9 = com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(var11_8);
                    var13_10 = this.s;
                    if (var13_10 != null && var12_9 != null) {
                        var13_10.setImageUrl(var11_8);
                        this.s.setImageBitmap(var12_9);
                        this.s.setVisibility(0);
                    }
                } else {
                    com.mbridge.msdk.foundation.same.c.b.a(this.getContext()).a(var11_8, new com.mbridge.msdk.foundation.same.c.c(){

                        @Override
                        public final void onFailedLoad(String string2, String string3) {
                        }

                        @Override
                        public final void onSuccessLoad(Bitmap bitmap, String string2) {
                            if (MediaViewPlayerView.this.s != null && bitmap != null) {
                                MediaViewPlayerView.this.s.setImageUrl(string2);
                                MediaViewPlayerView.this.s.setImageBitmap(bitmap);
                            }
                        }
                    });
                }
            }
            ** GOTO lbl32
        }
        catch (Throwable var9_11) {
            aa.d("MediaViewPlayerView", var9_11.getMessage());
lbl32: // 3 sources:
            this.a = true;
            return true;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isComplete() {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return false;
        try {
            return videoNativePlayer.isComplete();
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isPlaying() {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return false;
        try {
            return videoNativePlayer.isPlaying();
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
        return false;
    }

    public void onBufferingEnd() {
    }

    public void onBufferingStart(String string2) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onClickPlayButton() {
        try {
            com.mbridge.msdk.nativex.listener.a a2;
            this.f();
            this.j();
            this.setIsComplete(false);
            if (this.f) {
                this.H.play();
            } else if (this.hasPrepare() && !this.c) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("startOrPlayVideo() hasPrepare():");
                stringBuilder.append(this.hasPrepare());
                stringBuilder.append(" mIsNeedToRepeatPrepare:");
                stringBuilder.append(this.c);
                aa.b("MediaViewPlayerView", stringBuilder.toString());
                this.startOrPlayVideo();
            } else {
                aa.b("MediaViewPlayerView", "\u70b9\u51fb\u64ad\u653e playVideo()");
                this.H.replaySameSource(this.getContext(), this.B, this.q);
            }
            if (this.e && (a2 = this.D) != null) {
                a2.d();
            }
            this.e = false;
            return;
        }
        catch (Throwable throwable) {
            aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onClickPlayerView() {
        try {
            AlphaAnimation alphaAnimation;
            MyImageView myImageView = this.s;
            if (myImageView != null && myImageView.getVisibility() == 0) {
                return;
            }
            if (!this.isPlaying()) {
                return;
            }
            ImageView imageView = this.u;
            if (imageView == null) {
                return;
            }
            if (imageView.getVisibility() == 0) {
                this.gonePauseView();
                this.l();
                return;
            }
            AlphaAnimation alphaAnimation2 = this.z;
            if (alphaAnimation2 != null) {
                alphaAnimation2.cancel();
            }
            this.z = alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.z.setInterpolator((Interpolator)new DecelerateInterpolator());
            this.z.setAnimationListener(new Animation.AnimationListener(){

                public final void onAnimationEnd(Animation animation) {
                    MediaViewPlayerView.this.u.setVisibility(0);
                    MediaViewPlayerView.g(MediaViewPlayerView.this);
                }

                public final void onAnimationRepeat(Animation animation) {
                }

                public final void onAnimationStart(Animation animation) {
                }
            });
            this.i();
            this.x.startAnimation((Animation)this.z);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
            return;
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onPlayCompleted() {
        a a2;
        if (this.D != null && !TextUtils.isEmpty((CharSequence)this.B)) {
            this.D.b(this.B);
        }
        if ((a2 = this.I) != null) {
            a2.a();
            return;
        }
        try {
            if (!this.j) {
                this.c = true;
                this.e();
                return;
            }
        }
        catch (Exception exception) {
            aa.d("MediaViewPlayerView", exception.getMessage());
        }
    }

    public void onPlayError(String string2) {
        try {
            this.c = true;
            this.e();
            if (!this.L) {
                this.H.play(this.getContext(), this.B, this.q);
                this.L = true;
                return;
            }
        }
        catch (Exception exception) {
            aa.d("MediaViewPlayerView", exception.getMessage());
        }
    }

    public void onPlayProgress(int n2, int n3) {
        try {
            this.f();
            this.g();
            this.e = false;
            this.c = false;
            this.l = n2;
            return;
        }
        catch (Throwable throwable) {
            aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
            return;
        }
    }

    public void onPlayProgressMS(int n2, int n3) {
        block6 : {
            block7 : {
                ProgressBar progressBar = this.r;
                if (progressBar == null) break block6;
                if (progressBar.getVisibility() != 0) break block6;
                if (n3 <= 0) break block7;
                try {
                    this.r.setMax(n3);
                }
                catch (Throwable throwable) {
                    aa.d("MediaViewPlayerView", throwable.getMessage());
                }
            }
            if (n2 >= 0) {
                int n4 = n2 + 1;
                this.r.setProgress(n4);
                return;
            }
        }
    }

    public void onPlaySetDataSourceError(String string2) {
        this.c = true;
        try {
            if (URLUtil.isNetworkUrl((String)this.B)) {
                return;
            }
            String string3 = this.C.getVideoUrlEncode();
            if (ak.b(string3)) {
                this.B = string3;
                return;
            }
        }
        catch (Throwable throwable) {
            try {
                aa.d("MediaViewPlayerView", throwable.getMessage());
                return;
            }
            catch (Exception exception) {
                aa.d("MediaViewPlayerView", exception.getMessage());
            }
        }
    }

    public void onPlayStarted(int n2) {
        if (this.D != null && !TextUtils.isEmpty((CharSequence)this.B)) {
            this.D.a(this.B);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void openSound() {
        this.k = true;
        try {
            if (this.H != null) {
                this.v.setImageResource(t.a(this.getContext(), "mbridge_nativex_sound_open", "drawable"));
                this.H.openSound();
            }
            try {
                MediaEvents mediaEvents = this.K;
                if (mediaEvents == null) return;
                mediaEvents.volumeChange(1.0f);
                return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                aa.a("OMSDK", illegalArgumentException.getMessage());
                return;
            }
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void pause() {
        try {
            MediaEvents mediaEvents;
            VideoNativePlayer videoNativePlayer = this.H;
            if (videoNativePlayer != null) {
                videoNativePlayer.pause();
                this.f = true;
            }
            if ((mediaEvents = this.K) != null) {
                mediaEvents.pause();
            }
            this.h();
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void playVideo() {
        try {
            MediaEvents mediaEvents;
            if (!this.a) {
                return;
            }
            if (this.H == null) {
                return;
            }
            if (!this.g) {
                this.e();
                return;
            }
            if (!TextUtils.isEmpty((CharSequence)this.B) && this.B.startsWith("http") || this.B.startsWith("https")) {
                this.B = this.m();
            }
            this.f();
            this.H.play(this.getContext(), this.B, this.q);
            if ((this.f || this.e) && (mediaEvents = this.K) != null) {
                this.f = false;
                mediaEvents.resume();
            }
            if (this.k) {
                this.H.openSound();
            } else {
                this.H.closeSound();
            }
            this.c = false;
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
            return;
        }
    }

    public void registerView(AdSession adSession) {
        this.J = adSession;
        if (adSession != null) {
            adSession.registerAdView((View)this);
            adSession.addFriendlyObstruction((View)this.p, FriendlyObstructionPurpose.OTHER, null);
            adSession.addFriendlyObstruction((View)this.r, FriendlyObstructionPurpose.OTHER, null);
            adSession.addFriendlyObstruction((View)this.s, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction((View)this.t, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction((View)this.u, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction((View)this.v, FriendlyObstructionPurpose.OTHER, null);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void release() {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return;
        try {
            videoNativePlayer.releasePlayer();
            this.H = null;
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    public void setAllowLoopPlay(boolean bl) {
        this.j = bl;
    }

    public void setEnterFullScreen() {
        try {
            aa.b("MediaViewPlayerView", "setEnterFullScreen");
            this.d = true;
            this.h = true;
            this.v.setVisibility(0);
            this.h();
            return;
        }
        catch (Throwable throwable) {
            aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
            return;
        }
    }

    public void setExitFullScreen() {
        try {
            this.d = false;
            this.c = false;
            this.v.setVisibility(8);
            this.g();
            this.f();
            return;
        }
        catch (Throwable throwable) {
            aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
            return;
        }
    }

    public void setIsActivePause(boolean bl) {
        this.e = bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setIsComplete(boolean bl) {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return;
        try {
            videoNativePlayer.setIsComplete(bl);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setIsFrontDesk(boolean bl) {
        VideoNativePlayer videoNativePlayer = this.H;
        if (videoNativePlayer == null) return;
        try {
            videoNativePlayer.setIsFrontDesk(bl);
            return;
        }
        catch (Throwable throwable) {
            aa.d("MediaViewPlayerView", throwable.getMessage());
        }
    }

    public void setMediaViewPlayListener(a a2) {
        this.I = a2;
    }

    public void setOnMediaViewPlayerViewListener(com.mbridge.msdk.nativex.listener.a a2) {
        this.D = a2;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.K = mediaEvents;
    }

    public void showPlayView() {
        this.t.setVisibility(0);
    }

    public void showProgressView(boolean bl) {
        this.n = bl;
        ProgressBar progressBar = this.r;
        if (progressBar != null) {
            int n2 = bl ? 0 : 4;
            progressBar.setVisibility(n2);
        }
    }

    public void showSoundIndicator(boolean bl) {
        this.m = bl;
        if (bl) {
            this.g();
            return;
        }
        this.h();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void startOrPlayVideo() {
        MediaEvents mediaEvents;
        block10 : {
            if (!this.g) {
                this.e();
                return;
            }
            if (this.hasPrepare()) break block10;
            this.playVideo();
            return;
        }
        if (this.H == null) {
            return;
        }
        this.f();
        if (this.i) {
            this.H.start(this.q);
            this.i = false;
        } else {
            this.H.start();
        }
        if (!this.f && !this.e || (mediaEvents = this.K) == null) return;
        try {
            this.f = false;
            mediaEvents.resume();
            return;
        }
        catch (Throwable throwable) {
            try {
                aa.b("MediaViewPlayerView", throwable.getMessage(), throwable);
                return;
            }
            catch (Exception exception) {
                aa.d("MediaViewPlayerView", exception.getMessage());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void stop() {
        try {
            VideoNativePlayer videoNativePlayer = this.H;
            if (videoNativePlayer != null) {
                videoNativePlayer.stop();
            }
            this.h();
            return;
        }
        catch (Exception exception) {
            aa.d("MediaViewPlayerView", exception.getMessage());
            return;
        }
    }

    public void unregisterView() {
        AdSession adSession = this.J;
        if (adSession != null) {
            adSession.removeAllFriendlyObstructions();
        }
    }

    public static class a {
        private MediaViewPlayerView a;

        public a(MediaViewPlayerView mediaViewPlayerView) {
            this.a = mediaViewPlayerView;
        }

        public void a() {
            MediaViewPlayerView mediaViewPlayerView;
            block4 : {
                mediaViewPlayerView = this.a;
                if (mediaViewPlayerView != null) break block4;
                return;
            }
            try {
                if (!mediaViewPlayerView.j) {
                    aa.b("MediaViewPlayerView", "play end and display endcardView");
                    this.a.e();
                    return;
                }
            }
            catch (Exception exception) {
                aa.d("MediaViewPlayerView", exception.getMessage());
            }
        }
    }

    private final class b
    implements TextureView.SurfaceTextureListener {
        private b() {
        }

        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int n2, int n3) {
            try {
                MediaViewPlayerView.this.q = new Surface(surfaceTexture);
                MediaViewPlayerView.this.g = true;
                MediaViewPlayerView.this.i = true;
                if (MediaViewPlayerView.this.d) {
                    if (MediaViewPlayerView.this.h) {
                        MediaViewPlayerView.this.c = false;
                        MediaViewPlayerView.this.h = false;
                    }
                    if (!MediaViewPlayerView.this.isComplete() && !MediaViewPlayerView.this.e) {
                        MediaViewPlayerView.this.startOrPlayVideo();
                        return;
                    }
                    MediaViewPlayerView.this.e();
                    return;
                }
                if (MediaViewPlayerView.this.b) {
                    if (MediaViewPlayerView.this.hasPrepare() && MediaViewPlayerView.this.isComplete()) {
                        MediaViewPlayerView.this.e();
                        return;
                    }
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                if (MediaViewPlayerView.this.hasPrepare() && !MediaViewPlayerView.this.isComplete()) {
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                MediaViewPlayerView.this.e();
                return;
            }
            catch (Exception exception) {
                aa.d("MediaViewPlayerView", exception.getMessage());
                return;
            }
        }

        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            try {
                if (MediaViewPlayerView.this.H != null && MediaViewPlayerView.this.H.isPlayIng()) {
                    MediaViewPlayerView.this.pause();
                }
                MediaViewPlayerView.this.c = true;
                MediaViewPlayerView.this.g = false;
                return true;
            }
            catch (Throwable throwable) {
                aa.d("MediaViewPlayerView", throwable.getMessage());
                return true;
            }
        }

        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int n2, int n3) {
            aa.b("MediaViewPlayerView", "onSurfaceTextureSizeChanged ");
        }

        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

}

