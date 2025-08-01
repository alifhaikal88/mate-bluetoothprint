/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.SurfaceTexture
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Message
 *  android.view.SurfaceHolder
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.d.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.renderview.SSRenderSurfaceView
 *  com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView
 *  com.bykv.vk.openvk.component.video.api.renderview.a
 *  com.bykv.vk.openvk.component.video.api.renderview.b
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.component.utils.x$a
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.a$a
 *  com.bytedance.sdk.openadsdk.core.b.b
 *  com.bytedance.sdk.openadsdk.core.b.b$a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.d
 *  com.bytedance.sdk.openadsdk.core.widget.CornerIV
 *  com.bytedance.sdk.openadsdk.core.widget.d
 *  com.bytedance.sdk.openadsdk.core.widget.d$a
 *  com.bytedance.sdk.openadsdk.core.widget.e
 *  com.bytedance.sdk.openadsdk.core.widget.e$b
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderSurfaceView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.d;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.lang.ref.WeakReference;

public class e
implements com.bykv.vk.openvk.component.video.api.d.b<q>,
com.bykv.vk.openvk.component.video.api.renderview.a,
x.a,
a.a,
d.a,
e.b {
    boolean A = true;
    com.com.bytedance.overseas.sdk.a.c B;
    com.bykv.vk.openvk.component.video.api.d.c C;
    com.bytedance.sdk.openadsdk.core.b.a D;
    com.bytedance.sdk.openadsdk.core.b.a E;
    boolean F = true;
    private NativeVideoTsView.a G;
    private long H;
    private final String I = Build.MODEL;
    ViewGroup a;
    com.bykv.vk.openvk.component.video.api.renderview.b b;
    ImageView c;
    View d;
    View e;
    ImageView f;
    View g;
    View h;
    ImageView i;
    View j;
    CornerIV k;
    TextView l;
    TextView m;
    TextView n;
    int o;
    int p;
    int q;
    int r;
    boolean s = true;
    boolean t;
    int u;
    int v;
    q w;
    Context x;
    com.bytedance.sdk.openadsdk.core.widget.e y;
    a z;

    public e(Context context, ViewGroup viewGroup, boolean bl, int n2, q q2, com.bykv.vk.openvk.component.video.api.d.c c2) {
        this(context, viewGroup, bl, n2, q2, c2, true);
    }

    public e(Context context, ViewGroup viewGroup, boolean bl, int n2, q q2, com.bykv.vk.openvk.component.video.api.d.c c2, boolean bl2) {
        if (this instanceof d) {
            return;
        }
        this.x = o.a().getApplicationContext();
        this.d(bl2);
        this.a = viewGroup;
        this.s = bl;
        this.v = n2;
        this.C = c2;
        this.w = q2;
        this.d(8);
        this.a(context, (View)this.a);
        this.d();
        this.l();
    }

    private void a(final int n2, final String string, final q q2) {
        h h2 = new h("load_vast_icon_fail"){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45.1 : ALOAD_0 : trying to set 1 previously set to 0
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
        c.a(h2);
    }

    private int e(int n2) {
        if (this.q > 0 && this.r > 0) {
            int n3 = this.x.getResources().getDimensionPixelSize(s.g((Context)this.x, (String)"tt_video_container_maxheight"));
            int n4 = this.x.getResources().getDimensionPixelSize(s.g((Context)this.x, (String)"tt_video_container_minheight"));
            int n5 = (int)(1.0f * (float)n2 / (float)this.q * (float)this.r);
            if (n5 > n3) {
                return n3;
            }
            if (n5 < n4) {
                return n4;
            }
            return n5;
        }
        return 0;
    }

    private void f(int n2) {
        ad.a((View)this.j, (int)n2);
    }

    private boolean y() {
        return q.c(this.w) && this.w.I() == null && this.w.w() == 1;
    }

    public void a() {
        this.a(false, this.s);
        this.s();
    }

    public void a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSeekProgress-percent=");
        stringBuilder.append(n2);
        l.c((String)"Progress", (String)stringBuilder.toString());
    }

    public void a(int n2, int n3) {
        if (n2 == -1) {
            n2 = ad.c((Context)this.x);
        }
        if (n2 <= 0) {
            return;
        }
        this.o = n2;
        this.p = !this.u() && !this.j() && (8 & this.v) != 8 ? this.e(n2) : n3;
        this.b(this.o, this.p);
    }

    public void a(long l2) {
    }

    public void a(long l2, long l3) {
    }

    void a(Context context, View view) {
        com.bykv.vk.openvk.component.video.api.d.c c2;
        SSRenderSurfaceView sSRenderSurfaceView;
        long l2 = System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        if ((c2 = this.C) != null && c2.q()) {
            sSRenderSurfaceView = new SSRenderTextureView(this.x);
            l.b((String)"NewLiveViewLayout", (String)"use TextureView......");
        } else {
            sSRenderSurfaceView = new SSRenderSurfaceView(this.x);
            l.b((String)"NewLiveViewLayout", (String)"use SurfaceView......");
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout)view).addView((View)sSRenderSurfaceView, 0, (ViewGroup.LayoutParams)layoutParams);
        }
        ad.a((View)sSRenderSurfaceView, (int)8);
        this.b = (com.bykv.vk.openvk.component.video.api.renderview.b)sSRenderSurfaceView;
        this.c = (ImageView)view.findViewById(i.aJ);
        this.d = view.findViewById(i.aG);
        this.e = view.findViewById(i.aI);
        this.f = (ImageView)view.findViewById(i.aH);
        this.g = view.findViewById(i.aD);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NativeVideoLayout**findViews use time :");
        stringBuilder.append(System.currentTimeMillis() - l2);
        l.b((String)"useTime", (String)stringBuilder.toString());
    }

    public void a(SurfaceTexture surfaceTexture, int n2, int n3) {
        this.t = true;
        if (this.p()) {
            this.z.a((com.bykv.vk.openvk.component.video.api.d.b)this, surfaceTexture);
        }
    }

    public void a(Drawable drawable) {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }

    public void a(Message message) {
    }

    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.b.getHolder()) {
            return;
        }
        this.t = true;
        if (this.p()) {
            this.z.a((com.bykv.vk.openvk.component.video.api.d.b)this, surfaceHolder);
        }
    }

    public void a(SurfaceHolder surfaceHolder, int n2, int n3, int n4) {
        if (surfaceHolder != this.b.getHolder()) {
            return;
        }
        if (this.p()) {
            this.z.a((com.bykv.vk.openvk.component.video.api.d.b)this, surfaceHolder, n2, n3, n4);
        }
    }

    void a(View view, Context context) {
        View view2;
        if (view != null && context != null && (view2 = this.g) != null && view2.getParent() != null) {
            if (this.h != null) {
                return;
            }
            this.h = this.g;
            this.i = (ImageView)view.findViewById(i.aF);
            this.j = view.findViewById(i.aE);
            this.k = (CornerIV)view.findViewById(i.K);
            this.l = (TextView)view.findViewById(i.L);
            this.m = (TextView)view.findViewById(i.M);
            this.n = (TextView)view.findViewById(i.N);
        }
    }

    public void a(View view, boolean bl) {
    }

    public void a(ViewGroup viewGroup) {
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.a a2) {
        if (a2 instanceof a) {
            this.z = (a)a2;
            this.n();
        }
    }

    public void a(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.b.a a2;
        com.bytedance.sdk.openadsdk.core.b.a a3 = this.D;
        if (a3 != null) {
            a3.a(pAGNativeAd);
        }
        if ((a2 = this.E) != null) {
            a2.a(pAGNativeAd);
        }
    }

    /*
     * Exception decompiling
     */
    public void a(q var1, WeakReference<Context> var2, boolean var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl184.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void a(NativeVideoTsView.a a2) {
        this.G = a2;
    }

    public void a(String string) {
    }

    public void a(boolean bl) {
        this.F = bl;
    }

    public void a(boolean bl, boolean bl2) {
        ad.a((View)this.c, (int)8);
    }

    public void a(boolean bl, boolean bl2, boolean bl3) {
        ImageView imageView = this.c;
        int n2 = bl && this.d.getVisibility() != 0 ? 0 : 8;
        ad.a((View)imageView, (int)n2);
    }

    public boolean a(int n2, com.bykv.vk.openvk.component.video.api.c.b b2, boolean bl) {
        com.bytedance.sdk.openadsdk.core.widget.e e2 = this.y;
        return e2 == null || e2.a(n2, b2, bl);
        {
        }
    }

    public boolean a(SurfaceTexture surfaceTexture) {
        this.t = false;
        if (this.p()) {
            this.z.b((com.bykv.vk.openvk.component.video.api.d.b)this, surfaceTexture);
        }
        return true;
    }

    public void b() {
        ad.e((View)this.d);
        ad.e((View)this.e);
        ImageView imageView = this.f;
        if (imageView != null) {
            ad.e((View)imageView);
        }
    }

    public void b(int n2, int n3) {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (n2 == -1 || n2 == -2 || n2 > 0) {
            layoutParams.width = n2;
        }
        if (n3 == -1 || n3 == -2 || n3 > 0) {
            layoutParams.height = n3;
        }
        this.a.setLayoutParams(layoutParams);
    }

    public void b(SurfaceTexture surfaceTexture) {
    }

    public void b(SurfaceTexture surfaceTexture, int n2, int n3) {
    }

    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.b.getHolder()) {
            return;
        }
        this.t = false;
        if (this.p()) {
            this.z.b((com.bykv.vk.openvk.component.video.api.d.b)this, surfaceHolder);
        }
    }

    public void b(ViewGroup viewGroup) {
    }

    public void b(boolean bl) {
    }

    public void b(boolean bl, boolean bl2) {
        ImageView imageView = this.c;
        if (imageView != null) {
            if (bl) {
                imageView.setImageResource(s.d((Context)this.x, (String)"tt_play_movebar_textpage"));
                return;
            }
            imageView.setImageResource(s.d((Context)this.x, (String)"tt_stop_movebar_textpage"));
        }
    }

    public boolean b(int n2) {
        return false;
    }

    public View c() {
        return this.a;
    }

    public void c(int n2) {
        ad.a((View)this.a, (int)0);
        com.bykv.vk.openvk.component.video.api.renderview.b b2 = this.b;
        if (b2 != null) {
            b2.setVisibility(n2);
        }
    }

    public void c(int n2, int n3) {
        this.q = n2;
        this.r = n3;
    }

    public void c(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.a.getParent() == null) {
            viewGroup.addView((View)this.a);
        }
        this.d(0);
    }

    public void c(boolean bl) {
    }

    void d() {
        this.b.a((com.bykv.vk.openvk.component.video.api.renderview.a)this);
        this.c.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (e.this.p()) {
                    if (e.this.n != null && e.this.n.getVisibility() == 0) {
                        return;
                    }
                    e.this.z.a((com.bykv.vk.openvk.component.video.api.d.b)e.this, view);
                }
            }
        });
    }

    public void d(int n2) {
        this.u = n2;
        ad.a((View)this.a, (int)n2);
    }

    public void d(boolean bl) {
        this.A = bl;
        if (bl) {
            com.bytedance.sdk.openadsdk.core.b.a a2;
            com.bytedance.sdk.openadsdk.core.b.a a3 = this.D;
            if (a3 != null) {
                a3.a(true);
            }
            if ((a2 = this.E) != null) {
                a2.a(true);
                return;
            }
        } else {
            com.bytedance.sdk.openadsdk.core.b.a a4;
            com.bytedance.sdk.openadsdk.core.b.a a5 = this.D;
            if (a5 != null) {
                a5.a(false);
            }
            if ((a4 = this.E) != null) {
                a4.a(false);
            }
        }
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
        q q2;
        ad.f((View)this.d);
        ad.f((View)this.e);
        if (this.f != null && (q2 = this.w) != null && q2.K() != null && this.w.K().j() != null) {
            ad.f((View)this.f);
            com.bytedance.sdk.openadsdk.k.c.a().a(this.w.K().j(), this.w.K().c(), this.w.K().b(), this.f, this.w);
        }
        if (this.c.getVisibility() == 0) {
            ad.a((View)this.c, (int)8);
        }
    }

    public long getVideoProgress() {
        if (this.H <= 0L) {
            com.bykv.vk.openvk.component.video.api.d.c c2;
            q q2 = this.w;
            if (q2 != null && q2.K() != null) {
                this.H = (long)(1000.0 * this.w.K().f());
            }
            if ((c2 = this.C) != null) {
                this.H = c2.h();
            }
        }
        return this.H;
    }

    public void h() {
        ad.e((View)this.d);
    }

    public void i() {
        ImageView imageView;
        this.d(8);
        if (this.x()) {
            this.b.setVisibility(8);
        }
        if ((imageView = this.f) != null) {
            imageView.setImageDrawable(null);
        }
        this.d(8);
        ad.a((View)this.h, (int)8);
        ad.a((View)this.i, (int)8);
        ad.a((View)this.j, (int)8);
        ad.a((View)this.k, (int)8);
        ad.a((View)this.l, (int)8);
        ad.a((View)this.m, (int)8);
        com.bytedance.sdk.openadsdk.core.widget.e e2 = this.y;
        if (e2 != null) {
            e2.a(true);
        }
    }

    public boolean j() {
        return false;
    }

    public void k() {
        this.a(true, false);
    }

    void l() {
        String string;
        com.bytedance.sdk.openadsdk.core.b.a a2;
        com.bytedance.sdk.openadsdk.core.b.a a3;
        int n2;
        String string2 = this.A ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.w.aW()) {
            string = "rewarded_video";
            n2 = 7;
        } else if (this.w.aX()) {
            string = "fullscreen_interstitial_ad";
            n2 = 5;
        } else if (this.w.aY()) {
            string = "banner_ad";
            n2 = 2;
        } else {
            string = string2;
            n2 = 1;
        }
        if (this.w.M() == 4) {
            this.B = com.com.bytedance.overseas.sdk.a.d.a((Context)this.x, (q)this.w, (String)string);
        }
        this.D = a3 = new com.bytedance.sdk.openadsdk.core.b.a(this.x, this.w, string, n2);
        a3.a((a.a)this);
        this.D.b(true);
        if (this.A) {
            this.D.a(true);
        } else {
            this.D.a(false);
            this.D.c(true);
        }
        this.D.a(this.C);
        this.D.d(true);
        this.D.a(new b.a(){

            public void a(View view, int n2) {
                if (e.this.G != null) {
                    e.this.G.a(view, n2);
                }
            }
        });
        com.com.bytedance.overseas.sdk.a.c c2 = this.B;
        if (c2 != null && (a2 = this.D) != null) {
            a2.a(c2);
        }
        if (this.y()) {
            com.bytedance.sdk.openadsdk.core.b.a a4;
            this.E = a4 = new com.bytedance.sdk.openadsdk.core.b.a(this.x, this.w, string, n2){

                public boolean b() {
                    boolean bl;
                    block3 : {
                        block2 : {
                            boolean bl2 = e.this.y != null ? e.this.y.a() : false;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("isVisible=");
                            stringBuilder.append(bl2);
                            stringBuilder.append(",mPlayBtn.getVisibility() == VISIBLE->");
                            boolean bl3 = e.this.c.getVisibility() == 0;
                            stringBuilder.append(bl3);
                            l.c((String)"ClickCreativeListener", (String)stringBuilder.toString());
                            if (bl2) break block2;
                            int n2 = e.this.c.getVisibility();
                            bl = false;
                            if (n2 != 0) break block3;
                        }
                        bl = true;
                    }
                    return bl;
                }

                public boolean c() {
                    return e.this.h != null && e.this.h.getVisibility() == 0 || e.this.j != null && e.this.j.getVisibility() == 0 || e.this.k != null && e.this.k.getVisibility() == 0 || e.this.l != null && e.this.l.getVisibility() == 0;
                }
            };
            a4.a(new b.a(){

                public void a(View view, int n2) {
                    if (e.this.G != null) {
                        e.this.G.a(view, n2);
                    }
                }
            });
            this.E.b(true);
            this.E.a(this.A);
            this.E.a(this.C);
            this.E.d(true);
            com.com.bytedance.overseas.sdk.a.c c3 = this.B;
            if (c3 != null) {
                this.E.a(c3);
            }
            this.E.a((a.a)this);
        }
    }

    public com.bykv.vk.openvk.component.video.api.renderview.b m() {
        return this.b;
    }

    void n() {
        if (this.z != null && this.y == null) {
            com.bytedance.sdk.openadsdk.core.widget.e e2;
            long l2 = System.currentTimeMillis();
            this.y = e2 = new com.bytedance.sdk.openadsdk.core.widget.e();
            e2.a(this.x, this.a);
            this.y.a(this.z, (e.b)this);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mVideoTrafficTipLayout use time :");
            stringBuilder.append(System.currentTimeMillis() - l2);
            l.b((String)"useTime", (String)stringBuilder.toString());
        }
    }

    public void o() {
        com.bytedance.sdk.openadsdk.core.widget.e e2 = this.y;
        if (e2 != null) {
            e2.a(false);
        }
    }

    boolean p() {
        if (this.z == null) {
            l.e((String)"NewLiveViewLayout", (String)"callback is null");
            return false;
        }
        return true;
    }

    public void q() {
        ad.f((View)this.d);
        ad.f((View)this.e);
        if (this.c.getVisibility() == 0) {
            ad.a((View)this.c, (int)8);
        }
    }

    public void r() {
        ad.a((View)this.a, (int)0);
        com.bykv.vk.openvk.component.video.api.renderview.b b2 = this.b;
        if (b2 != null) {
            ad.a((View)b2.getView(), (int)0);
        }
    }

    void s() {
        try {
            ad.a((View)this.h, (int)8);
            ad.a((View)this.i, (int)8);
            ad.a((View)this.j, (int)8);
            ad.a((View)this.k, (int)8);
            ad.a((View)this.l, (int)8);
            ad.a((View)this.m, (int)8);
            ad.a((View)this.n, (int)8);
        }
        catch (Exception exception) {}
    }

    public void t() {
        CornerIV cornerIV;
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        if ((cornerIV = this.k) != null) {
            cornerIV.setImageBitmap(null);
        }
    }

    public boolean u() {
        return this.s;
    }

    public boolean v() {
        return this.t;
    }

    public boolean w() {
        com.bytedance.sdk.openadsdk.core.widget.e e2 = this.y;
        return e2 != null && e2.a();
    }

    boolean x() {
        return (4 & this.v) != 4 || this.s;
        {
        }
    }

}

