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
 *  com.applovin.adview.AppLovinAdView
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
 *  com.applovin.impl.adview.activity.a.c
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.b.b
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.utils.z
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  com.safedk.android.internal.special.SpecialsBridge
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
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
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.an$b$-CC;
import com.applovin.exoplayer2.aw;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.u;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.p;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.f;
import com.applovin.exoplayer2.ui.g;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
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
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.special.SpecialsBridge;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class e
extends com.applovin.impl.adview.activity.b.a
implements AppLovinCommunicatorSubscriber {
    protected final com.applovin.impl.adview.a A;
    protected final n B;
    protected h C;
    protected final ImageView D;
    protected w E;
    protected final ProgressBar F;
    protected ProgressBar G;
    protected final k H;
    protected final k I;
    protected boolean J;
    protected long K;
    protected int L;
    protected boolean M;
    protected boolean N;
    private final com.applovin.impl.adview.activity.a.c O;
    private final a P;
    private final Handler Q;
    private final Handler R;
    private final boolean S;
    private long T;
    private final AtomicBoolean U;
    private final AtomicBoolean V;
    private long W;
    private long X;
    protected final g y;
    protected final aw z;

    public e(com.applovin.impl.sdk.ad.e e2, Activity activity, Map<String, Object> map, o o2, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler;
        Handler handler2;
        k k2;
        boolean bl;
        a a2;
        super(e2, activity, map, o2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.O = new com.applovin.impl.adview.activity.a.c(this.a, this.e, this.b);
        this.P = a2 = new a();
        this.Q = handler = new Handler(Looper.getMainLooper());
        this.R = handler2 = new Handler(Looper.getMainLooper());
        this.H = k2 = new k(handler, this.b);
        this.I = new k(handler2, this.b);
        this.S = bl = this.a.f();
        this.J = com.applovin.impl.sdk.utils.w.c((o)this.b);
        this.T = -1L;
        this.U = new AtomicBoolean();
        this.V = new AtomicBoolean();
        this.W = -2L;
        this.X = 0L;
        if (e2.hasVideoUrl()) {
            g g2;
            aw aw2;
            c c2 = new c();
            if (e2.r() >= 0L) {
                n n2;
                this.B = n2 = new n(e2.x(), activity);
                n2.setVisibility(8);
                n2.setOnClickListener((View.OnClickListener)c2);
            } else {
                this.B = null;
            }
            boolean bl2 = e.a(this.J, o2);
            boolean bl3 = true;
            if (bl2) {
                ImageView imageView;
                this.D = imageView = new ImageView((Context)activity);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setClickable(bl3);
                imageView.setOnClickListener((View.OnClickListener)c2);
                this.d(this.J);
            } else {
                this.D = null;
            }
            String string = e2.C();
            if (StringUtils.isValidString(string)) {
                w w2;
                x x2 = new x(o2);
                x2.a((WeakReference<x.a>)new WeakReference((Object)a2));
                this.E = w2 = new w(x2, (Context)activity);
                w2.a(string);
            } else {
                this.E = null;
            }
            if (bl) {
                com.applovin.impl.adview.a a3;
                this.A = a3 = new com.applovin.impl.adview.a((Context)activity, (Integer)o2.a(com.applovin.impl.sdk.c.b.cY), 16842874);
                a3.setColor(Color.parseColor((String)"#75FFFFFF"));
                a3.setBackgroundColor(Color.parseColor((String)"#00000000"));
                a3.setVisibility(8);
                AppLovinCommunicator.getInstance((Context)activity).subscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
            } else {
                this.A = null;
            }
            final int n3 = this.m();
            if (!((Boolean)o2.a(com.applovin.impl.sdk.c.b.cI)).booleanValue() || n3 <= 0) {
                bl3 = false;
            }
            if (this.C == null && bl3) {
                this.C = new h((Context)activity);
                int n4 = e2.I();
                this.C.setTextColor(n4);
                this.C.setTextSize(((Integer)o2.a(com.applovin.impl.sdk.c.b.cH)).intValue());
                this.C.setFinishedStrokeColor(n4);
                this.C.setFinishedStrokeWidth(((Integer)o2.a(com.applovin.impl.sdk.c.b.cG)).intValue());
                this.C.setMax(n3);
                this.C.setProgress(n3);
                k2.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new k.a(){

                    @Override
                    public void a() {
                        if (e.this.C != null) {
                            long l2 = (long)n3 - TimeUnit.MILLISECONDS.toSeconds(e.this.y.getPlayer().I());
                            if (l2 <= 0L) {
                                e.this.o = true;
                                return;
                            }
                            if (e.this.E()) {
                                e.this.C.setProgress((int)l2);
                            }
                        }
                    }

                    @Override
                    public boolean b() {
                        return e.this.E();
                    }
                });
            }
            if (e2.R()) {
                ProgressBar progressBar;
                Long l2 = (Long)o2.a(com.applovin.impl.sdk.c.b.cV);
                final Integer n5 = (Integer)o2.a(com.applovin.impl.sdk.c.b.cW);
                this.F = progressBar = new ProgressBar((Context)activity, null, 16842872);
                this.a(progressBar, e2.S(), n5);
                k2.a("PROGRESS_BAR", l2, new k.a(){

                    @Override
                    public void a() {
                        if (e.this.M) {
                            e.this.F.setVisibility(8);
                            return;
                        }
                        int n2 = (int)((float)e.this.z.I() / (float)e.this.K * (float)n5.intValue());
                        e.this.F.setProgress(n2);
                    }

                    @Override
                    public boolean b() {
                        return true ^ e.this.M;
                    }
                });
            } else {
                this.F = null;
            }
            this.z = aw2 = new aw.a((Context)activity).a();
            b b2 = new b();
            aw2.a((an.b)b2);
            aw2.c(0);
            this.y = g2 = new g((Context)activity);
            g2.b();
            g2.setControllerVisibilityListener(b2);
            g2.setPlayer((an)aw2);
            g2.setOnTouchListener((View.OnTouchListener)new AppLovinTouchToClickListener(o2, (com.applovin.impl.sdk.c.b<Integer>)com.applovin.impl.sdk.c.b.bb, (Context)activity, b2));
            this.C();
            return;
        }
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    private void I() {
        w w2;
        u u2 = this.a.D();
        if (u2 != null && u2.e() && !this.M && (w2 = this.E) != null) {
            final boolean bl = w2.getVisibility() == 4;
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(u2.f()){
                final /* synthetic */ long b;
                {
                    this.b = l2;
                }

                public void run() {
                    if (bl) {
                        com.applovin.impl.sdk.utils.x.a((View)e.this.E, this.b, null);
                        return;
                    }
                    com.applovin.impl.sdk.utils.x.b((View)e.this.E, this.b, null);
                }
            });
        }
    }

    private void J() {
        this.O.a(this.i);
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

    protected void A() {
        boolean bl;
        this.J = bl = true ^ this.J;
        boolean bl2 = bl ^ true;
        this.z.a((float)bl2);
        this.d(this.J);
        this.a(this.J, 0L);
    }

    public void B() {
        ProgressBar progressBar;
        this.F();
        final long l2 = this.a.W();
        if (l2 > 0L) {
            ProgressBar progressBar2;
            this.l = 0L;
            final Long l3 = (Long)this.b.a(com.applovin.impl.sdk.c.b.df);
            final Integer n2 = (Integer)this.b.a(com.applovin.impl.sdk.c.b.di);
            this.G = progressBar2 = new ProgressBar((Context)this.e, null, 16842872);
            this.a(progressBar2, this.a.V(), n2);
            k k2 = this.I;
            long l4 = l3;
            k.a a2 = new k.a(){

                @Override
                public void a() {
                    int n22 = (int)((float)e.this.l / (float)l2 * (float)n2.intValue());
                    e.this.G.setProgress(n22);
                    e e2 = e.this;
                    e2.l += l3.longValue();
                }

                @Override
                public boolean b() {
                    return e.this.l < l2;
                }
            };
            k2.a("POSTITIAL_PROGRESS_BAR", l4, a2);
            this.I.a();
        }
        this.O.a(this.h, this.g, (View)this.f, this.G);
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
                        e.this.k = SystemClock.elapsedRealtime();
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
            arrayList.add((Object)new com.applovin.impl.sdk.a.d(this.g, FriendlyObstructionPurpose.NOT_VISIBLE, this.g.getIdentifier()));
        }
        if ((progressBar = this.G) != null) {
            arrayList.add((Object)new com.applovin.impl.sdk.a.d((View)progressBar, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.a.o().a((View)this.f, (List<com.applovin.impl.sdk.a.d>)arrayList);
        this.w();
        this.M = true;
    }

    protected void C() {
        this.a(true ^ this.S);
        com.applovin.exoplayer2.h.u u2 = new u.a((i.a)new p((Context)this.e, ai.a((Context)this.e, (String)"com.applovin.sdk"))).a(ab.a((Uri)this.a.h()));
        boolean bl = true ^ this.J;
        this.z.a((float)bl);
        this.z.a((com.applovin.exoplayer2.h.p)u2);
        this.z.w();
        this.z.a(false);
    }

    protected void D() {
        if (this.V.compareAndSet(false, true)) {
            this.a(this.B, this.a.r(), new Runnable(){

                public void run() {
                    e.this.W = -1L;
                    e.this.X = SystemClock.elapsedRealtime();
                }
            });
        }
    }

    protected boolean E() {
        return !this.o && !this.M && this.y.getPlayer().a();
    }

    protected void F() {
        this.L = this.H();
        this.z.a(false);
    }

    protected void G() {
        if (this.M) {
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
        long l2 = this.T;
        if (l2 >= 0L) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resuming video at position ");
                stringBuilder.append(l2);
                stringBuilder.append("ms for MediaPlayer: ");
                stringBuilder.append((Object)this.z);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.z.a(true);
            this.H.a();
            this.T = -1L;
            if (!this.z.a()) {
                this.y();
                return;
            }
        } else if (y.a()) {
            y y3 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid last video position, isVideoPlaying=");
            stringBuilder.append(this.z.a());
            y3.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
    }

    protected int H() {
        aw aw2 = this.z;
        if (aw2 == null) {
            return 0;
        }
        long l2 = aw2.I();
        if (this.N) {
            return 100;
        }
        if (l2 > 0L) {
            return (int)(100.0f * ((float)l2 / (float)this.K));
        }
        return this.L;
    }

    public void a() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    public void a(long l2) {
        this.a(new Runnable(){

            public void run() {
                e.this.G();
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
                com.applovin.impl.sdk.utils.o.a(this.t, (AppLovinAd)this.a);
                this.d.b();
                this.q = 1 + this.q;
                return;
            }
        } else {
            this.I();
        }
    }

    public void a(ViewGroup viewGroup) {
        this.O.a(this.D, this.B, this.E, this.A, this.F, this.C, (View)this.y, this.f, this.g, null, viewGroup);
        if (this.g != null) {
            this.g.a();
        }
        this.z.a(true);
        if (this.a.ar()) {
            this.w.a(this.a, new Runnable(){

                public void run() {
                    e.this.a(250L);
                }
            });
        }
        if (this.S) {
            this.y();
        }
        SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)this.f, (AppLovinAd)this.a);
        d d2 = this.d;
        long l2 = this.S ? 1L : 0L;
        d2.b(l2);
        if (this.B != null) {
            this.b.G().a((com.applovin.impl.sdk.e.d)new ac(this.b, "scheduleSkipButton", new Runnable(){

                public void run() {
                    e.this.D();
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
        this.W = SystemClock.elapsedRealtime() - this.X;
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Skipping video with skip time: ");
            stringBuilder.append(this.W);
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

    protected void c(String string) {
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Encountered media error: ");
            stringBuilder.append(string);
            stringBuilder.append(" for ad: ");
            stringBuilder.append((Object)this.a);
            y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
        }
        if (this.U.compareAndSet(false, true)) {
            if (this.u instanceof com.applovin.impl.sdk.ad.h) {
                ((com.applovin.impl.sdk.ad.h)this.u).onAdDisplayFailed(string);
            }
            this.h();
        }
    }

    public void c(boolean bl) {
        super.c(bl);
        if (bl) {
            this.a(0L);
            if (this.M) {
                this.I.a();
                return;
            }
        } else {
            if (this.M) {
                this.I.c();
                return;
            }
            this.e();
        }
    }

    public void d() {
        this.a(null);
    }

    protected void d(boolean bl) {
        int n2;
        Activity activity;
        AnimatedVectorDrawable animatedVectorDrawable;
        if (com.applovin.impl.sdk.utils.h.d() && (animatedVectorDrawable = (AnimatedVectorDrawable)(activity = this.e).getDrawable(n2 = bl ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute)) != null) {
            this.D.setScaleType(ImageView.ScaleType.FIT_XY);
            this.D.setImageDrawable((Drawable)animatedVectorDrawable);
            animatedVectorDrawable.start();
            return;
        }
        Uri uri = bl ? this.a.aJ() : this.a.aK();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        this.D.setImageURI(uri);
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    public void e() {
        if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Pausing video");
        }
        if (this.z.a()) {
            this.T = this.z.I();
            this.z.a(false);
            this.H.c();
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Paused video at position ");
                stringBuilder.append(this.T);
                stringBuilder.append("ms");
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
                return;
            }
        } else if (y.a()) {
            this.c.b("AppLovinFullscreenActivity", "Nothing to pause");
        }
    }

    public String getCommunicatorId() {
        return "FullscreenVideoAdExoPlayerPresenter";
    }

    public void h() {
        this.H.b();
        this.I.b();
        this.Q.removeCallbacksAndMessages(null);
        this.R.removeCallbacksAndMessages(null);
        this.n();
        super.h();
    }

    public void k() {
        if (((Boolean)this.b.a(com.applovin.impl.sdk.c.b.gH)).booleanValue()) {
            z.a((WebView)this.E);
            this.E = null;
        }
        this.z.E();
        if (this.S) {
            AppLovinCommunicator.getInstance((Context)this.e).unsubscribe((AppLovinCommunicatorSubscriber)this, "video_caching_failed");
        }
        super.k();
    }

    protected void n() {
        super.a(this.H(), this.S, this.s(), this.W);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals((Object)appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData();
            long l2 = bundle.getLong("ad_id");
            if (((Boolean)this.b.a(com.applovin.impl.sdk.c.b.go)).booleanValue() && l2 == this.a.getAdIdNumber() && this.S) {
                int n2 = bundle.getInt("load_response_code");
                String string = bundle.getString("load_exception_message");
                if (!(string == null && n2 >= 200 && n2 < 300 || this.N || this.z.a())) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Video cache error during stream. ResponseCode=");
                    stringBuilder.append(n2);
                    stringBuilder.append(", exception=");
                    stringBuilder.append(string);
                    this.c(stringBuilder.toString());
                }
            }
        }
    }

    protected boolean s() {
        if (this.a == null) {
            return false;
        }
        int n2 = this.H();
        int n3 = this.a.T();
        boolean bl = false;
        if (n2 >= n3) {
            bl = true;
        }
        return bl;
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
        this.O.a((View)this.E);
        this.O.a((View)this.B);
        if (!this.u() || this.M) {
            this.J();
        }
    }

    protected void y() {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (e.this.A != null) {
                    e.this.A.a();
                }
            }
        });
    }

    protected void z() {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (e.this.A != null) {
                    e.this.A.b();
                }
            }
        });
    }

    private class a
    implements x.a {
        private a() {
        }

        @Override
        public void a(Uri uri, w w2) {
            if (y.a()) {
                e.this.c.b("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            com.applovin.impl.sdk.utils.u.a((Uri)uri, (com.applovin.impl.adview.b)e.this.f.getController(), (o)e.this.b);
        }

        @Override
        public void a(w w2) {
            if (y.a()) {
                e.this.c.b("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            e.this.a(w2.getAndClearLastClickLocation(), false);
        }

        @Override
        public void b(w w2) {
            if (y.a()) {
                e.this.c.b("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            e.this.h();
        }

        @Override
        public void c(w w2) {
            if (y.a()) {
                e.this.c.b("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            e.this.c();
        }

        @Override
        public void d(w w2) {
            if (y.a()) {
                e.this.c.b("AppLovinFullscreenActivity", "Attempting to install app from video button...");
            }
            e.this.a(w2.getAndClearLastClickLocation(), true);
        }
    }

    private class b
    implements an.b,
    f.d,
    AppLovinTouchToClickListener.OnClickListener {
        private b() {
        }

        @Override
        public void a(int n2) {
            if (n2 == 0) {
                e.this.y.b();
            }
        }

        public /* synthetic */ void a(ab ab2, int n2) {
            an$b$-CC.$default$a((an.b)this, ab2, n2);
        }

        public /* synthetic */ void a(com.applovin.exoplayer2.ac ac2) {
            an$b$-CC.$default$a((an.b)this, ac2);
        }

        public void a(ak ak2) {
            e e2 = e.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Video view error (");
            stringBuilder.append((Object)ak2);
            stringBuilder.append(")");
            e2.c(stringBuilder.toString());
            e.this.h();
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

        public /* synthetic */ void a(ad ad2, com.applovin.exoplayer2.j.h h2) {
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
                y y2 = e.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Player state changed to state ");
                stringBuilder.append(n2);
                stringBuilder.append(" and will play when ready: ");
                stringBuilder.append(e.this.z.x());
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            if (n2 == 2) {
                e.this.y();
                e.this.d.g();
                return;
            }
            if (n2 == 3) {
                boolean bl = true ^ e.this.J;
                e.this.z.a((float)bl);
                e.this.n = (int)TimeUnit.MILLISECONDS.toSeconds(e.this.z.H());
                e e2 = e.this;
                e2.c(e2.z.H());
                e.this.v();
                if (y.a()) {
                    y y3 = e.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("MediaPlayer prepared: ");
                    stringBuilder.append((Object)e.this.z);
                    y3.b("AppLovinFullscreenActivity", stringBuilder.toString());
                }
                e.this.H.a();
                if (e.this.B != null) {
                    e.this.D();
                }
                e.this.z();
                if (e.this.w.c()) {
                    e.this.e();
                    return;
                }
            } else if (n2 == 4) {
                if (y.a()) {
                    e.this.c.b("AppLovinFullscreenActivity", "Video completed");
                }
                e.this.N = true;
                if (!e.this.m) {
                    e.this.B();
                    return;
                }
                if (e.this.u()) {
                    e.this.J();
                }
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

        @Override
        public void onClick(View view, PointF pointF) {
            e.this.a(pointF, false);
        }
    }

    private class c
    implements View.OnClickListener {
        private c() {
        }

        public void onClick(View view) {
            if (view == e.this.B) {
                if (e.this.t()) {
                    e.this.e();
                    e.this.q();
                    e.this.w.b();
                    return;
                }
                e.this.c();
                return;
            }
            if (view == e.this.D) {
                e.this.A();
                return;
            }
            if (y.a()) {
                y y2 = e.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unhandled click on widget: ");
                stringBuilder.append((Object)view);
                y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
            }
        }
    }

}

