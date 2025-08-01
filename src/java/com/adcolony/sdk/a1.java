/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Align
 *  android.graphics.Paint$FontMetrics
 *  android.graphics.Paint$Style
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.SurfaceTexture
 *  android.media.MediaPlayer
 *  android.media.MediaPlayer$OnCompletionListener
 *  android.media.MediaPlayer$OnErrorListener
 *  android.media.MediaPlayer$OnPreparedListener
 *  android.media.MediaPlayer$OnSeekCompleteListener
 *  android.view.MotionEvent
 *  android.view.Surface
 *  android.view.TextureView
 *  android.view.TextureView$SurfaceTextureListener
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ProgressBar
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.z0
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AdColonyFilesBridge
 *  com.safedk.android.internal.partials.AdColonyVideoBridge
 *  com.safedk.android.utils.Logger
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.concurrent.RejectedExecutionException
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.q;
import com.adcolony.sdk.z0;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyVideoBridge;
import com.safedk.android.utils.Logger;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

class a1
extends TextureView
implements MediaPlayer.OnErrorListener,
MediaPlayer.OnPreparedListener,
MediaPlayer.OnCompletionListener,
MediaPlayer.OnSeekCompleteListener,
TextureView.SurfaceTextureListener {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private String E;
    private String F;
    private FileInputStream G;
    private h0 H;
    private com.adcolony.sdk.c I;
    private Surface J;
    private SurfaceTexture K;
    private RectF L = new RectF();
    private j M;
    private ProgressBar N;
    private MediaPlayer O;
    private f1 P = c0.b();
    private ExecutorService Q = Executors.newSingleThreadExecutor();
    private h0 R;
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g;
    private boolean h = true;
    private Paint i = new Paint();
    private Paint j = new Paint(1);
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private double r;
    private double s;
    private long t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    a1(Context context, h0 h02, int n2, com.adcolony.sdk.c c2) {
        super(context);
        this.I = c2;
        this.H = h02;
        this.o = n2;
        this.setSurfaceTextureListener((TextureView.SurfaceTextureListener)this);
    }

    static /* synthetic */ double a(a1 a12, double d2) {
        a12.r = d2;
        return d2;
    }

    static /* synthetic */ long a(a1 a12, long l2) {
        a12.t = l2;
        return l2;
    }

    static /* synthetic */ boolean a(a1 a12) {
        return a12.x;
    }

    static /* synthetic */ boolean a(a1 a12, boolean bl) {
        a12.w = bl;
        return bl;
    }

    private boolean a(h0 h02) {
        f1 f12 = h02.a();
        return c0.d((f1)f12, (String)"id") == this.o && c0.d((f1)f12, (String)"container_id") == this.I.c() && c0.h((f1)f12, (String)"ad_session_id").equals((Object)this.I.a());
    }

    static /* synthetic */ double b(a1 a12, double d2) {
        a12.s = d2;
        return d2;
    }

    static /* synthetic */ boolean b(a1 a12) {
        return a12.z;
    }

    static /* synthetic */ boolean b(a1 a12, boolean bl) {
        a12.C = bl;
        return bl;
    }

    private boolean b(h0 h02) {
        if (!this.y) {
            return false;
        }
        if (this.u) {
            this.u = false;
        }
        this.R = h02;
        int n2 = c0.d((f1)h02.a(), (String)"time");
        int n3 = n2 * 1000;
        int n4 = this.O.getDuration() / 1000;
        this.O.setOnSeekCompleteListener((MediaPlayer.OnSeekCompleteListener)this);
        this.O.seekTo(n3);
        if (n4 == n2) {
            this.u = true;
        }
        return true;
    }

    static /* synthetic */ MediaPlayer c(a1 a12) {
        return a12.O;
    }

    private void c(h0 h02) {
        f1 f12 = h02.a();
        this.k = c0.d((f1)f12, (String)"x");
        this.l = c0.d((f1)f12, (String)"y");
        this.m = c0.d((f1)f12, (String)"width");
        this.n = c0.d((f1)f12, (String)"height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.getLayoutParams();
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.width = this.m;
        layoutParams.height = this.n;
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        if (this.B && this.M != null) {
            int n2 = (int)(4.0f * this.c);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(n2, n2);
            layoutParams2.setMargins(0, this.I.b() - (int)(4.0f * this.c), 0, 0);
            layoutParams2.gravity = 0;
            this.M.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        }
    }

    static /* synthetic */ boolean c(a1 a12, boolean bl) {
        a12.v = bl;
        return bl;
    }

    private void d(h0 h02) {
        if (c0.b((f1)h02.a(), (String)"visible")) {
            j j2;
            this.setVisibility(0);
            if (this.B && (j2 = this.M) != null) {
                j2.setVisibility(0);
                return;
            }
        } else {
            j j3;
            this.setVisibility(4);
            if (this.B && (j3 = this.M) != null) {
                j3.setVisibility(4);
            }
        }
    }

    static /* synthetic */ boolean d(a1 a12) {
        return a12.w;
    }

    static /* synthetic */ double e(a1 a12) {
        return a12.r;
    }

    private boolean e(h0 h02) {
        if (!this.y) {
            return false;
        }
        float f2 = (float)c0.c((f1)h02.a(), (String)"volume");
        AdColonyInterstitial adColonyInterstitial = com.adcolony.sdk.a.b().j();
        if (adColonyInterstitial != null) {
            double d2 = (double)f2 DCMPG 0.0;
            boolean bl = false;
            if (d2 <= 0) {
                bl = true;
            }
            adColonyInterstitial.a(bl);
        }
        this.O.setVolume(f2, f2);
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"success", (boolean)true);
        h02.a(f12).c();
        return true;
    }

    static /* synthetic */ double f(a1 a12) {
        return a12.s;
    }

    private void g() {
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"id", (String)this.F);
        new h0("AdSession.on_error", this.I.k(), f12).c();
        this.u = true;
    }

    static /* synthetic */ boolean g(a1 a12) {
        return a12.C;
    }

    static /* synthetic */ void h(a1 a12) {
        a12.g();
    }

    static /* synthetic */ boolean i(a1 a12) {
        return a12.B;
    }

    static /* synthetic */ f1 j(a1 a12) {
        return a12.P;
    }

    private void l() {
        double d2 = this.m;
        double d3 = this.p;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        double d4 = d2 / d3;
        double d5 = this.n;
        double d6 = this.q;
        Double.isNaN((double)d5);
        Double.isNaN((double)d6);
        double d7 = Math.min((double)d4, (double)(d5 / d6));
        double d8 = this.p;
        Double.isNaN((double)d8);
        int n2 = (int)(d8 * d7);
        double d9 = this.q;
        Double.isNaN((double)d9);
        int n3 = (int)(d9 * d7);
        new e0.a().a("setMeasuredDimension to ").a(n2).a(" by ").a(n3).a(e0.e);
        this.setMeasuredDimension(n2, n3);
        if (this.A) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.getLayoutParams();
            layoutParams.width = n2;
            layoutParams.height = n3;
            layoutParams.gravity = 17;
            layoutParams.setMargins(0, 0, 0, 0);
            this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
    }

    static /* synthetic */ boolean l(a1 a12) {
        return a12.v;
    }

    private void m() {
        Runnable runnable = new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl6 : ALOAD_0 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        };
        try {
            this.Q.submit(runnable);
            return;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            this.g();
            return;
        }
    }

    static /* synthetic */ long w(a1 a12) {
        return a12.t;
    }

    static /* synthetic */ boolean x(a1 a12) {
        return a12.u;
    }

    void a() {
        if (this.K != null) {
            this.z = true;
        }
        this.Q.shutdown();
    }

    MediaPlayer b() {
        return this.O;
    }

    boolean c() {
        return this.O != null;
    }

    void d() {
        Context context;
        f1 f12 = this.H.a();
        this.F = c0.h((f1)f12, (String)"ad_session_id");
        this.k = c0.d((f1)f12, (String)"x");
        this.l = c0.d((f1)f12, (String)"y");
        this.m = c0.d((f1)f12, (String)"width");
        this.n = c0.d((f1)f12, (String)"height");
        this.B = c0.b((f1)f12, (String)"enable_timer");
        this.D = c0.b((f1)f12, (String)"enable_progress");
        this.E = c0.h((f1)f12, (String)"filepath");
        this.p = c0.d((f1)f12, (String)"video_width");
        this.q = c0.d((f1)f12, (String)"video_height");
        this.f = com.adcolony.sdk.a.b().n().s();
        new e0.a().a("Original video dimensions = ").a(this.p).a("x").a(this.q).a(e0.c);
        this.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.m, this.n);
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.gravity = 0;
        this.I.addView((View)this, (ViewGroup.LayoutParams)layoutParams);
        if (this.D && (context = com.adcolony.sdk.a.a()) != null) {
            ProgressBar progressBar;
            this.N = progressBar = new ProgressBar(context);
            com.adcolony.sdk.c c2 = this.I;
            int n2 = (int)(100.0f * this.f);
            c2.addView((View)progressBar, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n2, n2, 17));
        }
        this.O = new MediaPlayer();
        this.y = false;
        try {
            if (!this.E.startsWith("http")) {
                FileInputStream fileInputStream;
                this.G = fileInputStream = AdColonyFilesBridge.fileInputStreamCtor((String)this.E);
                AdColonyVideoBridge.MediaPlayerSetDataSource((MediaPlayer)this.O, (FileDescriptor)AdColonyFilesBridge.fileInputStreamGetFD((FileInputStream)fileInputStream));
            } else {
                this.A = true;
                this.O.setDataSource(this.E);
            }
            this.O.setOnErrorListener((MediaPlayer.OnErrorListener)this);
            this.O.setOnPreparedListener((MediaPlayer.OnPreparedListener)this);
            this.O.setOnCompletionListener((MediaPlayer.OnCompletionListener)this);
            this.O.prepareAsync();
        }
        catch (IOException iOException) {
            new e0.a().a("Failed to create/prepare MediaPlayer: ").a(iOException.toString()).a(e0.h);
            this.g();
        }
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.play", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.i();
                }
            }
        }, true));
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.set_bounds", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.c(h02);
                }
            }
        }, true));
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.set_visible", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.d(h02);
                }
            }
        }, true));
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.pause", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.h();
                }
            }
        }, true));
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.seek_to_time", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.b(h02);
                }
            }
        }, true));
        this.I.i().add((Object)com.adcolony.sdk.a.a("VideoView.set_volume", new j0(){

            @Override
            public void a(h0 h02) {
                if (a1.this.a(h02)) {
                    a1.this.e(h02);
                }
            }
        }, true));
        this.I.j().add((Object)"VideoView.play");
        this.I.j().add((Object)"VideoView.set_bounds");
        this.I.j().add((Object)"VideoView.set_visible");
        this.I.j().add((Object)"VideoView.pause");
        this.I.j().add((Object)"VideoView.seek_to_time");
        this.I.j().add((Object)"VideoView.set_volume");
    }

    void e() {
        float f2;
        float f3;
        if (this.h) {
            this.e = (float)(360.0 / this.s);
            this.j.setColor(-3355444);
            this.j.setShadowLayer((float)((int)(2.0f * this.f)), 0.0f, 0.0f, -16777216);
            this.j.setTextAlign(Paint.Align.CENTER);
            this.j.setLinearText(true);
            this.j.setTextSize(12.0f * this.f);
            this.i.setStyle(Paint.Style.STROKE);
            float f4 = 2.0f * this.f;
            if (f4 > 6.0f) {
                f4 = 6.0f;
            }
            if (f4 < 4.0f) {
                f4 = 4.0f;
            }
            this.i.setStrokeWidth(f4);
            this.i.setShadowLayer((float)((int)(3.0f * this.f)), 0.0f, 0.0f, -16777216);
            this.i.setColor(-3355444);
            Rect rect = new Rect();
            this.j.getTextBounds("0123456789", 0, 9, rect);
            this.c = rect.height();
            final Context context = com.adcolony.sdk.a.a();
            if (context != null) {
                z0.b((Runnable)new Runnable(){

                    public void run() {
                        a1.this.M = new j(context);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)(4.0f * a1.this.c), (int)(4.0f * a1.this.c));
                        layoutParams.setMargins(0, a1.this.I.b() - (int)(4.0f * a1.this.c), 0, 0);
                        layoutParams.gravity = 0;
                        a1.this.I.addView((View)a1.this.M, (ViewGroup.LayoutParams)layoutParams);
                    }
                });
            }
            this.h = false;
        }
        this.g = (int)(this.s - this.r);
        float f5 = this.c;
        this.a = f3 = (float)((int)f5);
        this.b = f2 = (float)((int)(3.0f * f5));
        RectF rectF = this.L;
        float f6 = f5 / 2.0f;
        float f7 = f3 - f6;
        float f8 = f5 * 2.0f;
        rectF.set(f7, f2 - f8, f3 + f8, f2 + f6);
        double d2 = this.e;
        double d3 = this.s - this.r;
        Double.isNaN((double)d2);
        this.d = (float)(d2 * d3);
    }

    boolean f() {
        return this.u;
    }

    boolean h() {
        if (!this.y) {
            new e0.a().a("ADCVideoView pause() called while MediaPlayer is not prepared.").a(e0.g);
            return false;
        }
        if (!this.w) {
            return false;
        }
        this.O.getCurrentPosition();
        this.s = this.O.getDuration();
        this.O.pause();
        this.x = true;
        return true;
    }

    boolean i() {
        if (!this.y) {
            return false;
        }
        if (!this.x && com.adcolony.sdk.a.d) {
            AdColonyVideoBridge.MediaPlayerStart((MediaPlayer)this.O);
            this.m();
        } else if (!this.u && com.adcolony.sdk.a.d) {
            j j2;
            AdColonyVideoBridge.MediaPlayerStart((MediaPlayer)this.O);
            this.x = false;
            if (!this.Q.isShutdown()) {
                this.m();
            }
            if ((j2 = this.M) != null) {
                j2.invalidate();
            }
        }
        this.setWillNotDraw(false);
        return true;
    }

    /*
     * Exception decompiling
     */
    void j() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ALOAD_0 : trying to set 1 previously set to 0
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

    void k() {
        this.v = true;
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/a1;->onCompletion(Landroid/media/MediaPlayer;)V");
        CreativeInfoManager.onVideoCompleted((String)"com.jirbo.adcolony", (Object)mediaPlayer);
        this.safedk_a1_onCompletion_b9fa737b975c6d3aa23e6c9e2041b7f6(mediaPlayer);
    }

    public boolean onError(MediaPlayer mediaPlayer, int n2, int n3) {
        this.g();
        e0.a a2 = new e0.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediaPlayer error: ");
        stringBuilder.append(n2);
        stringBuilder.append(",");
        stringBuilder.append(n3);
        a2.a(stringBuilder.toString()).a(e0.h);
        return true;
    }

    public void onMeasure(int n2, int n3) {
        this.l();
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        this.y = true;
        if (this.D) {
            this.I.removeView((View)this.N);
        }
        if (this.A) {
            this.p = mediaPlayer.getVideoWidth();
            this.q = mediaPlayer.getVideoHeight();
            this.l();
            new e0.a().a("MediaPlayer getVideoWidth = ").a(mediaPlayer.getVideoWidth()).a(e0.e);
            new e0.a().a("MediaPlayer getVideoHeight = ").a(mediaPlayer.getVideoHeight()).a(e0.e);
        }
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"id", (int)this.o);
        c0.b((f1)f12, (String)"container_id", (int)this.I.c());
        c0.a((f1)f12, (String)"ad_session_id", (String)this.F);
        new h0("VideoView.on_ready", this.I.k(), f12).c();
    }

    /*
     * Exception decompiling
     */
    public void onSeekComplete(MediaPlayer var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : RETURN : trying to set 0 previously set to 1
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

    /*
     * Exception decompiling
     */
    public void onSurfaceTextureAvailable(SurfaceTexture var1, int var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ALOAD_0 : trying to set 1 previously set to 0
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

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.K = surfaceTexture;
        if (!this.z) {
            return false;
        }
        surfaceTexture.release();
        return true;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int n2, int n3) {
        this.K = surfaceTexture;
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.K = surfaceTexture;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        k k2 = com.adcolony.sdk.a.b();
        com.adcolony.sdk.d d2 = k2.c();
        int n2 = 255 & motionEvent.getAction();
        if (n2 != 0 && n2 != 1 && n2 != 3 && n2 != 2 && n2 != 5 && n2 != 6) {
            return false;
        }
        int n3 = (int)motionEvent.getX();
        int n4 = (int)motionEvent.getY();
        f1 f12 = c0.b();
        c0.b((f1)f12, (String)"view_id", (int)this.o);
        c0.a((f1)f12, (String)"ad_session_id", (String)this.F);
        c0.b((f1)f12, (String)"container_x", (int)(n3 + this.k));
        c0.b((f1)f12, (String)"container_y", (int)(n4 + this.l));
        c0.b((f1)f12, (String)"view_x", (int)n3);
        c0.b((f1)f12, (String)"view_y", (int)n4);
        c0.b((f1)f12, (String)"id", (int)this.I.c());
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 5) {
                            if (n2 != 6) {
                                return true;
                            }
                            int n5 = (65280 & motionEvent.getAction()) >> 8;
                            c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n5) + this.k));
                            c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n5) + this.l));
                            c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n5)));
                            c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n5)));
                            if (!this.I.p()) {
                                k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.F)));
                            }
                            new h0("AdContainer.on_touch_ended", this.I.k(), f12).c();
                            return true;
                        }
                        int n6 = (65280 & motionEvent.getAction()) >> 8;
                        c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n6) + this.k));
                        c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n6) + this.l));
                        c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n6)));
                        c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n6)));
                        new h0("AdContainer.on_touch_began", this.I.k(), f12).c();
                        return true;
                    }
                    new h0("AdContainer.on_touch_cancelled", this.I.k(), f12).c();
                    return true;
                }
                new h0("AdContainer.on_touch_moved", this.I.k(), f12).c();
                return true;
            }
            if (!this.I.p()) {
                k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.F)));
            }
            new h0("AdContainer.on_touch_ended", this.I.k(), f12).c();
            return true;
        }
        new h0("AdContainer.on_touch_began", this.I.k(), f12).c();
        return true;
    }

    public void safedk_a1_onCompletion_b9fa737b975c6d3aa23e6c9e2041b7f6(MediaPlayer mediaPlayer) {
        this.u = true;
        this.r = this.s;
        c0.b((f1)this.P, (String)"id", (int)this.o);
        c0.b((f1)this.P, (String)"container_id", (int)this.I.c());
        c0.a((f1)this.P, (String)"ad_session_id", (String)this.F);
        c0.a((f1)this.P, (String)"elapsed", (double)this.r);
        c0.a((f1)this.P, (String)"duration", (double)this.s);
        new h0("VideoView.on_progress", this.I.k(), this.P).c();
    }

    private class j
    extends View {
        j(Context context) {
            super(context);
            this.setWillNotDraw(false);
            try {
                Class[] arrclass = new Class[]{Integer.TYPE, Paint.class};
                Method method = j.class.getMethod("setLayerType", arrclass);
                Object[] arrobject = new Object[]{1, null};
                method.invoke((Object)this, arrobject);
            }
            catch (Exception exception) {}
        }

        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawArc(a1.this.L, 270.0f, a1.this.d, false, a1.this.i);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(a1.this.g);
            String string = stringBuilder.toString();
            float f2 = a1.this.L.centerX();
            double d2 = a1.this.L.centerY();
            double d3 = a1.s((a1)a1.this).getFontMetrics().bottom;
            Double.isNaN((double)d3);
            double d4 = d3 * 1.35;
            Double.isNaN((double)d2);
            canvas.drawText(string, f2, (float)(d2 + d4), a1.this.j);
            this.invalidate();
        }

        protected void onMeasure(int n2, int n3) {
            if (!true) {
                this.setMeasuredDimension(0, 0);
                return;
            }
            super.onMeasure(n2, n3);
        }
    }

}

