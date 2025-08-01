/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.graphics.Color
 *  android.graphics.PointF
 *  android.graphics.drawable.AnimatedVectorDrawable
 *  android.graphics.drawable.Drawable
 *  android.media.MediaPlayer
 *  android.media.MediaPlayer$OnCompletionListener
 *  android.media.MediaPlayer$OnErrorListener
 *  android.media.MediaPlayer$OnInfoListener
 *  android.media.MediaPlayer$OnPreparedListener
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.os.SystemClock
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.webkit.WebView
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.ProgressBar
 *  android.widget.VideoView
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.adview.AppLovinTouchToClickListener
 *  com.applovin.impl.adview.AppLovinTouchToClickListener$OnClickListener
 *  com.applovin.impl.adview.AppLovinVideoView
 *  com.applovin.impl.adview.activity.a.c
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.adview.w
 *  com.applovin.impl.adview.x
 *  com.applovin.impl.adview.x$a
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.SessionTracker
 *  com.applovin.impl.sdk.a.b
 *  com.applovin.impl.sdk.a.d
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.ad.h
 *  com.applovin.impl.sdk.b.b
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.d
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.utils.h
 *  com.applovin.impl.sdk.utils.o
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.utils.x
 *  com.applovin.impl.sdk.utils.z
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AppLovinVideoBridge
 *  com.safedk.android.internal.special.SpecialsBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.adview.activity.b;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.VideoView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.adview.h;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.k;
import com.applovin.impl.adview.n;
import com.applovin.impl.adview.u;
import com.applovin.impl.adview.v;
import com.applovin.impl.adview.w;
import com.applovin.impl.adview.x;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.d.d;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.z;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class f
extends com.applovin.impl.adview.activity.b.a
implements AppLovinCommunicatorSubscriber {
    protected final n A;
    protected h B;
    protected final ImageView C;
    protected w D;
    protected final ProgressBar E;
    protected ProgressBar F;
    protected ImageView G;
    protected final k H;
    protected final k I;
    protected boolean J;
    protected long K;
    protected boolean L;
    private final com.applovin.impl.adview.activity.a.c M;
    private MediaPlayer N;
    private final b O;
    private final a P;
    private final Handler Q;
    private final Handler R;
    private final boolean S;
    private int T;
    private int U;
    private boolean V;
    private final AtomicBoolean W;
    private final AtomicBoolean X;
    private long Y;
    private long Z;
    protected final AppLovinVideoView y;
    protected final com.applovin.impl.adview.a z;

    public f(e e2, Activity activity, Map<String, Object> map, o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler;
        k k2;
        boolean bl;
        b b2;
        a a2;
        Handler handler2;
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.M = new com.applovin.impl.adview.activity.a.c(this.a, this.e, this.b);
        this.G = null;
        this.O = b2 = new b();
        this.P = a2 = new a();
        this.Q = handler = new Handler(Looper.getMainLooper());
        this.R = handler2 = new Handler(Looper.getMainLooper());
        this.H = k2 = new k(handler, this.b);
        this.I = new k(handler2, this.b);
        this.S = bl = this.a.f();
        this.J = com.applovin.impl.sdk.utils.w.c((o)this.b);
        this.U = -1;
        this.W = new AtomicBoolean();
        this.X = new AtomicBoolean();
        this.Y = -2L;
        this.Z = 0L;
        if (e2.hasVideoUrl()) {
            AppLovinVideoView appLovinVideoView;
            this.y = appLovinVideoView = new AppLovinVideoView((Context)activity);
            appLovinVideoView.setOnPreparedListener((MediaPlayer.OnPreparedListener)b2);
            appLovinVideoView.setOnCompletionListener((MediaPlayer.OnCompletionListener)b2);
            appLovinVideoView.setOnErrorListener((MediaPlayer.OnErrorListener)b2);
            appLovinVideoView.setOnTouchListener((View.OnTouchListener)new AppLovinTouchToClickListener(o2, com.applovin.impl.sdk.c.b.bb, (Context)activity, (AppLovinTouchToClickListener.OnClickListener)b2));
            c c2 = new c();
            if (e2.r() >= 0L) {
                n n2;
                this.A = n2 = new n(e2.x(), activity);
                n2.setVisibility(8);
                n2.setOnClickListener((View.OnClickListener)c2);
            } else {
                this.A = null;
            }
            boolean bl2 = f.a(this.J, o2);
            boolean bl3 = true;
            if (bl2) {
                ImageView imageView;
                this.C = imageView = new ImageView((Context)activity);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setClickable(bl3);
                imageView.setOnClickListener((View.OnClickListener)c2);
                this.e(this.J);
            } else {
                this.C = null;
            }
            String string2 = e2.C();
            if (StringUtils.isValidString((String)string2)) {
                w w2;
                x x2 = new x(o2);
                x2.a(new WeakReference((Object)a2));
                this.D = w2 = new w(x2, (Context)activity);
                w2.a(string2);
            } else {
                this.D = null;
            }
            if (bl) {
                com.applovin.impl.adview.a a3;
                this.z = a3 = new com.applovin.impl.adview.a((Context)activity, (Integer)o2.a(com.applovin.impl.sdk.c.b.cY), 16842874);
                a3.setColor(Color.parseColor((String)"#75FFFFFF"));
                a3.setBackgroundColor(Color.parseColor((String)"#00000000"));
                a3.setVisibility(8);
                AppLovinCommunicator.getInstance((Context)activity).subscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
            } else {
                this.z = null;
            }
            final int n3 = this.m();
            if (!((Boolean)o2.a(com.applovin.impl.sdk.c.b.cI)).booleanValue() || n3 <= 0) {
                bl3 = false;
            }
            if (this.B == null && bl3) {
                this.B = new h((Context)activity);
                int n4 = e2.I();
                this.B.setTextColor(n4);
                this.B.setTextSize(((Integer)o2.a(com.applovin.impl.sdk.c.b.cH)).intValue());
                this.B.setFinishedStrokeColor(n4);
                this.B.setFinishedStrokeWidth(((Integer)o2.a(com.applovin.impl.sdk.c.b.cG)).intValue());
                this.B.setMax(n3);
                this.B.setProgress(n3);
                k2.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new k.a(){

                    @Override
                    public void a() {
                        if (f.this.B != null) {
                            long l2 = (long)n3 - TimeUnit.MILLISECONDS.toSeconds((long)f.this.y.getCurrentPosition());
                            if (l2 <= 0L) {
                                f.this.o = true;
                                return;
                            }
                            if (f.this.C()) {
                                f.this.B.setProgress((int)l2);
                            }
                        }
                    }

                    @Override
                    public boolean b() {
                        return f.this.C();
                    }
                });
            }
            if (e2.R()) {
                ProgressBar progressBar;
                Long l2 = (Long)o2.a(com.applovin.impl.sdk.c.b.cV);
                final Integer n5 = (Integer)o2.a(com.applovin.impl.sdk.c.b.cW);
                this.E = progressBar = new ProgressBar((Context)activity, null, 16842872);
                this.a(progressBar, e2.S(), n5);
                k2.a("PROGRESS_BAR", l2, new k.a(){

                    @Override
                    public void a() {
                        if (f.this.L) {
                            f.this.E.setVisibility(8);
                            return;
                        }
                        int n2 = (int)((float)f.this.y.getCurrentPosition() / (float)f.this.K * (float)n5.intValue());
                        f.this.E.setProgress(n2);
                    }

                    @Override
                    public boolean b() {
                        return true ^ f.this.L;
                    }
                });
                return;
            }
            this.E = null;
            return;
        }
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    private void E() {
        if (this.X.compareAndSet(false, true)) {
            this.a(this.A, this.a.r(), new Runnable(){

                public void run() {
                    f.this.Y = -1L;
                    f.this.Z = SystemClock.elapsedRealtime();
                }
            });
        }
    }

    private void F() {
        w w2;
        u u2 = this.a.D();
        if (u2 != null && u2.e() && !this.L && (w2 = this.D) != null) {
            final boolean bl = w2.getVisibility() == 4;
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(u2.f()){
                final /* synthetic */ long b;
                {
                    this.b = l2;
                }

                public void run() {
                    if (bl) {
                        com.applovin.impl.sdk.utils.x.a((View)f.this.D, (long)this.b, null);
                        return;
                    }
                    com.applovin.impl.sdk.utils.x.b((View)f.this.D, (long)this.b, null);
                }
            });
        }
    }

    private void G() {
        if (this.L) {
            if (y.a()) {
                this.c.d("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
            }
            return;
        }
        if (this.b.U().isApplicationPaused()) {
            if (y.a()) {
                this.c.d("AppLovinFullscreenActivity", "Skip video resume - app paused");
            }
            return;
        }
        if (this.U >= 0) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resuming video at position ");
                stringBuilder.append(this.U);
                stringBuilder.append("ms for MediaPlayer: ");
                stringBuilder.append((Object)this.N);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.y.seekTo(this.U);
            AppLovinVideoBridge.VideoViewPlay((VideoView)this.y);
            this.H.a();
            this.U = -1;
            this.a(new Runnable(){

                public void run() {
                    if (f.this.z != null) {
                        f.this.z.a();
                        f.this.a(new Runnable(){

                            public void run() {
                                f.this.z.b();
                            }
                        }, 2000L);
                    }
                }

            }, 250L);
            return;
        }
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Invalid last video position");
        }
    }

    private void H() {
        this.M.a(this.i);
        this.k = SystemClock.elapsedRealtime();
    }

    private void a(ProgressBar progressBar, int n2, int n3) {
        progressBar.setMax(n3);
        progressBar.setPadding(0, 0, 0, 0);
        if (com.applovin.impl.sdk.utils.h.d()) {
            progressBar.setProgressTintList(ColorStateList.valueOf((int)n2));
        }
    }

    private static boolean a(boolean bl, o o2) {
        if (!((Boolean)o2.a(com.applovin.impl.sdk.c.b.cN)).booleanValue()) {
            return false;
        }
        if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.cO)).booleanValue()) {
            if (bl) {
                return true;
            }
            return (Boolean)o2.a(com.applovin.impl.sdk.c.b.cQ);
        }
        return true;
    }

    private void d(boolean bl) {
        this.T = this.D();
        if (bl) {
            this.y.pause();
            return;
        }
        AppLovinVideoBridge.VideoViewStop((VideoView)this.y);
    }

    private void e(boolean bl) {
        int n2;
        Activity activity;
        AnimatedVectorDrawable animatedVectorDrawable;
        if (com.applovin.impl.sdk.utils.h.d() && (animatedVectorDrawable = (AnimatedVectorDrawable)(activity = this.e).getDrawable(n2 = bl ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute)) != null) {
            this.C.setScaleType(ImageView.ScaleType.FIT_XY);
            this.C.setImageDrawable((Drawable)animatedVectorDrawable);
            animatedVectorDrawable.start();
            return;
        }
        Uri uri = bl ? this.a.aJ() : this.a.aK();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        this.C.setImageURI(uri);
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void A() {
        boolean bl;
        MediaPlayer mediaPlayer = this.N;
        if (mediaPlayer == null) {
            return;
        }
        try {
            bl = this.J;
        }
        catch (Throwable throwable) {}
        float f2 = (float)bl;
        mediaPlayer.setVolume(f2, f2);
        boolean bl2 = this.J;
        boolean bl3 = false;
        if (!bl2) {
            bl3 = true;
        }
        this.J = bl3;
        this.e(bl3);
        this.a(this.J, 0L);
        return;
    }

    public void B() {
        ProgressBar progressBar;
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Showing postitial...");
        }
        this.d(this.a.aQ());
        final long l2 = this.a.W();
        if (l2 > 0L) {
            ProgressBar progressBar2;
            this.l = 0L;
            final Long l3 = (Long)this.b.a(com.applovin.impl.sdk.c.b.df);
            final Integer n2 = (Integer)this.b.a(com.applovin.impl.sdk.c.b.di);
            this.F = progressBar2 = new ProgressBar((Context)this.e, null, 16842872);
            this.a(progressBar2, this.a.V(), n2);
            k k2 = this.I;
            long l4 = l3;
            k.a a2 = new k.a(){

                @Override
                public void a() {
                    int n22 = (int)((float)f.this.l / (float)l2 * (float)n2.intValue());
                    f.this.F.setProgress(n22);
                    f f2 = f.this;
                    f2.l += l3.longValue();
                }

                @Override
                public boolean b() {
                    return f.this.l < l2;
                }
            };
            k2.a("POSTITIAL_PROGRESS_BAR", l4, a2);
            this.I.a();
        }
        this.M.a(this.h, this.g, (View)this.f, this.F);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:al_onPoststitialShow(");
        stringBuilder.append(this.p);
        stringBuilder.append(",");
        stringBuilder.append(this.q);
        stringBuilder.append(");");
        this.a(stringBuilder.toString(), (long)this.a.X());
        if (this.h != null) {
            if (this.a.t() >= 0L) {
                this.a(this.h, this.a.t(), new Runnable(){

                    public void run() {
                        f.this.k = SystemClock.elapsedRealtime();
                    }
                });
            } else {
                this.h.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (this.h != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.h, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        if (this.g != null && this.g.b()) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)this.g, FriendlyObstructionPurpose.NOT_VISIBLE, this.g.getIdentifier()));
        }
        if ((progressBar = this.F) != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)progressBar, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.a.o().a((View)this.f, (List)arrayList);
        this.w();
        this.L = true;
    }

    protected boolean C() {
        return !this.o && !this.L && this.y.isPlaying();
    }

    protected int D() {
        long l2 = this.y.getCurrentPosition();
        if (this.V) {
            return 100;
        }
        if (l2 > 0L) {
            return (int)(100.0f * ((float)l2 / (float)this.K));
        }
        return this.T;
    }

    public void a() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    public void a(long l2) {
        this.a(new Runnable(){

            public void run() {
                f.this.G();
            }
        }, l2);
    }

    protected void a(PointF pointF, boolean bl) {
        if (this.a.E()) {
            Uri uri;
            if (y.a()) {
                this.c.b("AppLovinFullscreenActivity", "Clicking through video");
            }
            if ((uri = this.a.k()) != null) {
                Context context = this.f != null ? this.f.getContext() : o.au();
                Context context2 = context;
                this.b.v().trackAndLaunchVideoClick(this.a, uri, pointF, bl, (com.applovin.impl.adview.activity.b.a)this, context2);
                com.applovin.impl.sdk.utils.o.a((AppLovinAdClickListener)this.t, (AppLovinAd)this.a);
                this.d.b();
                this.q = 1 + this.q;
                return;
            }
        } else {
            this.F();
        }
    }

    public void a(ViewGroup viewGroup) {
        String string2;
        this.M.a(this.C, this.A, this.D, this.z, this.E, this.B, (View)this.y, this.f, this.g, this.G, viewGroup);
        if (com.applovin.impl.sdk.utils.h.g() && (string2 = (String)this.b.ay().getExtraParameters().get((Object)"audio_focus_request")) != null) {
            this.y.setAudioFocusRequest(Integer.parseInt((String)string2));
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        this.a(true ^ this.S);
        AppLovinVideoBridge.VideoViewSetVideoUri((VideoView)this.y, (Uri)this.a.h());
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
        if (this.a.ar()) {
            this.w.a(this.a, new Runnable(){

                public void run() {
                    f.this.a(250L);
                }
            });
        }
        if (this.g != null) {
            this.g.a();
        }
        AppLovinVideoBridge.VideoViewPlay((VideoView)this.y);
        if (this.S) {
            this.y();
        }
        SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)this.f, (AppLovinAd)this.a);
        d d2 = this.d;
        long l2 = this.S ? 1L : 0L;
        d2.b(l2);
        if (this.A != null) {
            this.b.G().a((com.applovin.impl.sdk.e.d)new ac(this.b, "scheduleSkipButton", new Runnable(){

                public void run() {
                    f.this.E();
                }
            }), r.b.a, this.a.s(), true);
        }
        super.b(this.J);
    }

    public void b() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        this.c();
    }

    public void c() {
        this.Y = SystemClock.elapsedRealtime() - this.Z;
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping video with skip time: ");
            stringBuilder.append(this.Y);
            stringBuilder.append("ms");
            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        this.d.f();
        this.p = 1 + this.p;
        if (this.a.y()) {
            this.h();
            return;
        }
        this.B();
    }

    protected void c(long l2) {
        this.K = l2;
    }

    protected void c(String string2) {
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Encountered media error: ");
            stringBuilder.append(string2);
            stringBuilder.append(" for ad: ");
            stringBuilder.append((Object)this.a);
            y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        if (this.W.compareAndSet(false, true)) {
            if (this.u instanceof com.applovin.impl.sdk.ad.h) {
                ((com.applovin.impl.sdk.ad.h)this.u).onAdDisplayFailed(string2);
            }
            this.h();
        }
    }

    public void c(boolean bl) {
        super.c(bl);
        if (bl) {
            this.a(0L);
            if (this.L) {
                this.I.a();
                return;
            }
        } else {
            if (this.L) {
                this.I.c();
                return;
            }
            this.e();
        }
    }

    public void d() {
        this.a(null);
    }

    public void e() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Pausing video");
        }
        this.U = this.y.getCurrentPosition();
        this.y.pause();
        this.H.c();
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Paused video at position ");
            stringBuilder.append(this.U);
            stringBuilder.append("ms");
            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
    }

    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    public void h() {
        this.H.b();
        this.I.b();
        this.Q.removeCallbacksAndMessages(null);
        this.R.removeCallbacksAndMessages(null);
        this.n();
        super.h();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k() {
        if (y.a()) {
            this.c.c("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            AppLovinVideoView appLovinVideoView;
            MediaPlayer mediaPlayer;
            if (((Boolean)this.b.a(com.applovin.impl.sdk.c.b.gH)).booleanValue()) {
                z.a((WebView)this.D);
                this.D = null;
            }
            if (this.S) {
                AppLovinCommunicator.getInstance((Context)this.e).unsubscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
            }
            if ((appLovinVideoView = this.y) != null) {
                appLovinVideoView.pause();
                AppLovinVideoBridge.VideoViewStop((VideoView)this.y);
            }
            if ((mediaPlayer = this.N) != null) {
                mediaPlayer.release();
            }
        }
        catch (Throwable throwable) {
            y.c((String)"AppLovinFullscreenActivity", (String)"Unable to destroy presenter", (Throwable)throwable);
        }
        super.k();
    }

    protected void n() {
        super.a(this.D(), this.S, this.s(), this.Y);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData();
            long l2 = bundle.getLong("ad_id");
            if (((Boolean)this.b.a(com.applovin.impl.sdk.c.b.go)).booleanValue() && l2 == this.a.getAdIdNumber() && this.S) {
                int n2 = bundle.getInt("load_response_code");
                String string2 = bundle.getString("load_exception_message");
                if (!(string2 == null && n2 >= 200 && n2 < 300 || this.V || this.y.isPlaying())) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Video cache error during stream. ResponseCode=");
                    stringBuilder.append(n2);
                    stringBuilder.append(", exception=");
                    stringBuilder.append(string2);
                    this.c(stringBuilder.toString());
                }
            }
        }
    }

    protected boolean s() {
        return this.D() >= this.a.T();
    }

    protected boolean t() {
        return this.u() && !this.s();
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void v() {
        block4 : {
            long l2;
            block6 : {
                long l3;
                block7 : {
                    long l4;
                    block9 : {
                        com.applovin.impl.sdk.ad.a a2;
                        block8 : {
                            block5 : {
                                long l5 = this.a.ai();
                                if (l5 < (l3 = 0L) && this.a.aj() < 0) break block4;
                                if (this.a.ai() < l3) break block5;
                                l2 = this.a.ai();
                                break block6;
                            }
                            a2 = (com.applovin.impl.sdk.ad.a)this.a;
                            long l6 = this.K;
                            if (l6 > l3) {
                                l3 += l6;
                            }
                            if (!a2.ak()) break block7;
                            int n2 = (int)((com.applovin.impl.sdk.ad.a)this.a).l();
                            if (n2 <= 0) break block8;
                            l4 = TimeUnit.SECONDS.toMillis((long)n2);
                            break block9;
                        }
                        int n3 = (int)a2.t();
                        if (n3 <= 0) break block7;
                        l4 = TimeUnit.SECONDS.toMillis((long)n3);
                    }
                    l3 += l4;
                }
                double d2 = l3;
                double d3 = this.a.aj();
                Double.isNaN((double)d3);
                double d4 = d3 / 100.0;
                Double.isNaN((double)d2);
                l2 = (long)(d2 * d4);
            }
            this.b(l2);
        }
    }

    public void x() {
        super.x();
        this.M.a((View)this.D);
        this.M.a((View)this.A);
        if (!this.u() || this.L) {
            this.H();
        }
    }

    protected void y() {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (f.this.z != null) {
                    f.this.z.a();
                }
            }
        });
    }

    protected void z() {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (f.this.z != null) {
                    f.this.z.b();
                }
            }
        });
    }

    private class a
    implements x.a {
        private a() {
        }

        public void a(Uri uri, w w2) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            com.applovin.impl.sdk.utils.u.a((Uri)uri, (com.applovin.impl.adview.b)f.this.f.getController(), (o)f.this.b);
        }

        public void a(w w2) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            f.this.a(w2.getAndClearLastClickLocation(), false);
        }

        public void b(w w2) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            f.this.h();
        }

        public void c(w w2) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            f.this.c();
        }

        public void d(w w2) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Attempting to install app from video button...");
            }
            f.this.a(w2.getAndClearLastClickLocation(), true);
        }
    }

    private class b
    implements MediaPlayer.OnCompletionListener,
    MediaPlayer.OnErrorListener,
    MediaPlayer.OnInfoListener,
    MediaPlayer.OnPreparedListener,
    AppLovinTouchToClickListener.OnClickListener {
        private b() {
        }

        public void onClick(View view, PointF pointF) {
            f.this.a(pointF, false);
        }

        public void onCompletion(MediaPlayer mediaPlayer) {
            Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/activity/b/f$b;->onCompletion(Landroid/media/MediaPlayer;)V");
            CreativeInfoManager.onVideoCompleted((String)"com.applovin", (Object)mediaPlayer);
            this.safedk_f$b_onCompletion_f3c9649e1b61d3e6546d4a4e14acd82a(mediaPlayer);
        }

        public boolean onError(MediaPlayer mediaPlayer, int n2, int n3) {
            f f2 = f.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Video view error (");
            stringBuilder.append(n2);
            stringBuilder.append(",");
            stringBuilder.append(n3);
            stringBuilder.append(")");
            f2.c(stringBuilder.toString());
            AppLovinVideoBridge.VideoViewPlay((VideoView)f.this.y);
            return true;
        }

        public boolean onInfo(MediaPlayer mediaPlayer, int n2, int n3) {
            if (y.a()) {
                y y2 = f.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MediaPlayer Info: (");
                stringBuilder.append(n2);
                stringBuilder.append(", ");
                stringBuilder.append(n3);
                stringBuilder.append(")");
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            if (n2 == 701) {
                f.this.y();
                f.this.d.g();
            } else if (n2 == 3) {
                f.this.H.a();
                if (f.this.A != null) {
                    f.this.E();
                }
                f.this.z();
                if (f.this.w.c()) {
                    f.this.e();
                }
            } else if (n2 == 702) {
                f.this.z();
            }
            return false;
        }

        public void onPrepared(MediaPlayer mediaPlayer) {
            f.this.N = mediaPlayer;
            mediaPlayer.setOnInfoListener((MediaPlayer.OnInfoListener)f.this.O);
            mediaPlayer.setOnErrorListener((MediaPlayer.OnErrorListener)f.this.O);
            float f2 = (float)(true ^ f.this.J);
            mediaPlayer.setVolume(f2, f2);
            f.this.n = (int)TimeUnit.MILLISECONDS.toSeconds((long)mediaPlayer.getDuration());
            f.this.c(mediaPlayer.getDuration());
            f.this.v();
            if (y.a()) {
                y y2 = f.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MediaPlayer prepared: ");
                stringBuilder.append((Object)f.this.N);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }

        public void safedk_f$b_onCompletion_f3c9649e1b61d3e6546d4a4e14acd82a(MediaPlayer mediaPlayer) {
            if (y.a()) {
                f.this.c.b("AppLovinFullscreenActivity", "Video completed");
            }
            f.this.V = true;
            if (!f.this.m) {
                f.this.B();
                return;
            }
            if (f.this.u()) {
                f.this.H();
            }
        }
    }

    private class c
    implements View.OnClickListener {
        private c() {
        }

        public void onClick(View view) {
            if (view == f.this.A) {
                if (f.this.t()) {
                    f.this.e();
                    f.this.q();
                    f.this.w.b();
                    return;
                }
                f.this.c();
                return;
            }
            if (view == f.this.C) {
                f.this.A();
                return;
            }
            if (y.a()) {
                y y2 = f.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled click on widget: ");
                stringBuilder.append((Object)view);
                y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }
    }

}

