/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$c
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bytedance.sdk.component.adexpress.b.b
 *  com.bytedance.sdk.component.adexpress.b.d
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.adexpress.b.b;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.dynamic.d;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.apiImpl.feed.c;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.ExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.l;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;

public class NativeExpressVideoView
extends NativeExpressView
implements c.c,
c.d,
l {
    private long A;
    private c B;
    int a = 1;
    boolean b = false;
    boolean c = true;
    int d;
    boolean e = true;
    boolean f = true;
    private ExpressVideoView x;
    private com.bytedance.sdk.openadsdk.multipro.b.a y;
    private long z;

    public NativeExpressVideoView(Context context, q q2, AdSlot adSlot, String string) {
        super(context, q2, adSlot, string, false);
        this.h();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.multipro.b.a a(NativeExpressVideoView nativeExpressVideoView) {
        return nativeExpressVideoView.y;
    }

    private void b(final n n2) {
        if (n2 == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                NativeExpressVideoView.this.c(n2);
            }
        });
    }

    private void c(n n2) {
        double d2 = n2.f();
        double d3 = n2.g();
        double d4 = n2.h();
        double d5 = n2.i();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("videoWH=");
        stringBuilder.append(d4);
        stringBuilder.append("x");
        stringBuilder.append(d5);
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", stringBuilder.toString());
        if (d4 != 0.0) {
            if (d5 == 0.0) {
                return;
            }
            int n3 = ad.b(this.g, (float)d2);
            int n4 = ad.b(this.g, (float)d3);
            int n5 = ad.b(this.g, (float)d4);
            int n6 = ad.b(this.g, (float)d5);
            float f2 = ad.b(this.g, n2.k());
            float f3 = ad.b(this.g, n2.l());
            float f4 = ad.b(this.g, n2.m());
            float f5 = ad.b(this.g, n2.n());
            float f6 = Math.min((float)Math.min((float)f2, (float)f3), (float)Math.min((float)f4, (float)f5));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.k.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(n5, n6);
            }
            layoutParams.width = n5;
            layoutParams.height = n6;
            layoutParams.topMargin = n4;
            layoutParams.leftMargin = n3;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
            }
            this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.k.removeAllViews();
            if (this.x != null) {
                if (n2.a() != null) {
                    if (this.f) {
                        n2.a().setTag(a.f, (Object)1);
                        ((FrameLayout)n2.a()).removeAllViews();
                        ((FrameLayout)n2.a()).addView((View)this.x, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                        this.f = false;
                    }
                } else {
                    this.k.addView((View)this.x);
                }
                ad.b((View)this.k, f6);
                this.x.a(0L, true, false);
                this.c(this.d);
                if (!com.bytedance.sdk.component.utils.o.d(this.g) && !this.c && this.e) {
                    this.x.e();
                }
                if (!TextUtils.equals((CharSequence)"embeded_ad", (CharSequence)this.h)) {
                    this.setShowAdInteractionView(false);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q() {
        try {
            ExpressVideoView expressVideoView;
            this.y = new com.bytedance.sdk.openadsdk.multipro.b.a();
            this.x = expressVideoView = new ExpressVideoView(this.g, this.j, this.h, this.t);
            expressVideoView.setShouldCheckNetChange(false);
            this.x.setControllerStatusCallBack(new NativeVideoTsView.b(){

                public void a(boolean bl, long l2, long l3, long l4, boolean bl2) {
                    NativeExpressVideoView.a((NativeExpressVideoView)NativeExpressVideoView.this).a = bl;
                    NativeExpressVideoView.a((NativeExpressVideoView)NativeExpressVideoView.this).e = l2;
                    NativeExpressVideoView.a((NativeExpressVideoView)NativeExpressVideoView.this).f = l3;
                    NativeExpressVideoView.a((NativeExpressVideoView)NativeExpressVideoView.this).g = l4;
                    NativeExpressVideoView.a((NativeExpressVideoView)NativeExpressVideoView.this).d = bl2;
                }
            });
            this.x.setVideoAdLoadListener((c.d)this);
            this.x.setVideoAdInteractionListener((c.c)this);
            boolean bl = "embeded_ad".equals((Object)this.h);
            if (bl) {
                ExpressVideoView expressVideoView2 = this.x;
                boolean bl2 = this.b ? this.i.isAutoPlay() : this.c;
                expressVideoView2.setIsAutoPlay(bl2);
            } else if ("open_ad".equals((Object)this.h)) {
                this.x.setIsAutoPlay(true);
            } else {
                this.x.setIsAutoPlay(this.c);
            }
            if ("open_ad".equals((Object)this.h)) {
                this.x.setIsQuiet(true);
            } else {
                this.q = o.d().c(String.valueOf((int)this.d));
                this.x.setIsQuiet(this.q);
            }
            this.x.d();
            return;
        }
        catch (Exception exception) {
            this.x = null;
            return;
        }
    }

    private void setShowAdInteractionView(boolean bl) {
        ExpressVideoView expressVideoView = this.x;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(bl);
        }
    }

    @Override
    public void a() {
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onSkipVideo");
    }

    @Override
    public void a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onChangeVideoState,stateType:");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", stringBuilder.toString());
        ExpressVideoView expressVideoView = this.x;
        if (expressVideoView == null) {
            com.bytedance.sdk.component.utils.l.e("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (n2 != 1) {
            if (n2 != 2 && n2 != 3) {
                if (n2 != 4) {
                    if (n2 != 5) {
                        return;
                    }
                    expressVideoView.a(0L, true, false);
                    return;
                }
                expressVideoView.getNativeVideoController().d();
                return;
            }
            expressVideoView.setCanInterruptVideoPlay(true);
            this.x.performClick();
            return;
        }
        expressVideoView.a(0L, true, false);
    }

    public void a(int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onVideoError,errorCode:");
        stringBuilder.append(n2);
        stringBuilder.append(",extraCode:");
        stringBuilder.append(n3);
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", stringBuilder.toString());
        this.z = this.A;
        this.a = 4;
        c c2 = this.B;
        if (c2 != null) {
            c2.a(n2, n3);
        }
    }

    public void a(long l2, long l3) {
        c c2;
        this.e = false;
        int n2 = this.a;
        if (n2 != 5 && n2 != 3 && l2 > this.z) {
            this.a = 2;
        }
        this.z = l2;
        this.A = l3;
        if (this.v != null && this.v.d() != null) {
            this.v.d().setTimeUpdate((int)(l3 - l2) / 1000);
        }
        if ((c2 = this.B) != null) {
            c2.a(l2, l3);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(View var1, int var2, com.bytedance.sdk.component.adexpress.c var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    @Override
    public void a(com.bytedance.sdk.component.adexpress.b.d<? extends View> d2, n n2) {
        this.w = d2;
        if (this.w instanceof p && ((p)this.w).q() != null) {
            ((p)this.w).q().a(this);
        }
        if (n2 != null && n2.c()) {
            this.b(n2);
        }
        super.a(d2, n2);
    }

    @Override
    public void a(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onMuteVideo,mute:");
        stringBuilder.append(bl);
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", stringBuilder.toString());
        ExpressVideoView expressVideoView = this.x;
        if (expressVideoView != null) {
            expressVideoView.setIsQuiet(bl);
            this.setSoundMute(bl);
        }
    }

    public void a_() {
        this.e = false;
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onVideoAdStartPlay");
        this.a = 2;
        c c2 = this.B;
        if (c2 != null) {
            c2.b(null);
        }
    }

    @Override
    public void b() {
    }

    @Override
    public long c() {
        return this.z;
    }

    void c(int n2) {
        int n3 = o.d().b(n2);
        if (3 == n3) {
            this.b = false;
            this.c = false;
        } else if (4 == n3) {
            this.b = true;
        } else {
            int n4 = com.bytedance.sdk.component.utils.o.c(o.a());
            if (1 == n3) {
                this.b = false;
                this.c = ac.d(n4);
            } else if (2 == n3) {
                if (ac.e(n4) || ac.d(n4) || ac.f(n4)) {
                    this.b = false;
                    this.c = true;
                }
            } else if (5 == n3 && (ac.d(n4) || ac.f(n4))) {
                this.b = false;
                this.c = true;
            }
        }
        if (!this.c) {
            this.a = 3;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mIsAutoPlay=");
        stringBuilder.append(this.c);
        stringBuilder.append(",status=");
        stringBuilder.append(n3);
        com.bytedance.sdk.component.utils.l.c("NativeVideoAdView", stringBuilder.toString());
    }

    @Override
    public int d() {
        ExpressVideoView expressVideoView;
        ExpressVideoView expressVideoView2;
        if (this.a == 3 && (expressVideoView = this.x) != null) {
            expressVideoView.d();
        }
        if ((expressVideoView2 = this.x) != null && expressVideoView2.getNativeVideoController().p()) {
            return 1;
        }
        return this.a;
    }

    public void d_() {
        this.e = false;
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onVideoAdPaused");
        this.l = true;
        this.a = 3;
        c c2 = this.B;
        if (c2 != null) {
            c2.c(null);
        }
    }

    @Override
    public void e() {
    }

    public void e_() {
        this.e = false;
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onVideoAdContinuePlay");
        this.l = false;
        this.a = 2;
        c c2 = this.B;
        if (c2 != null) {
            c2.d(null);
        }
    }

    public void f_() {
        c c2;
        this.e = false;
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onVideoComplete");
        this.a = 5;
        if (this.v != null && this.v.d() != null) {
            this.v.d().f();
        }
        if ((c2 = this.B) != null) {
            c2.e(null);
        }
    }

    public void g_() {
        com.bytedance.sdk.component.utils.l.b("TTAD.NativeExpressVideoView", "onVideoLoad");
        c c2 = this.B;
        if (c2 != null) {
            c2.a(null);
        }
    }

    protected ExpressVideoView getExpressVideoView() {
        return this.x;
    }

    public c getVideoAdListener() {
        return this.B;
    }

    public com.bykv.vk.openvk.component.video.api.d.c getVideoController() {
        ExpressVideoView expressVideoView = this.x;
        if (expressVideoView != null) {
            return expressVideoView.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a getVideoModel() {
        return this.y;
    }

    protected void h() {
        this.k = new FrameLayout(this.g);
        int n2 = this.j != null ? this.j.aZ() : 0;
        this.d = n2;
        this.c(n2);
        this.q();
        this.addView((View)this.k, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        if (this.getWebView() != null) {
            this.getWebView().setBackgroundColor(0);
        }
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setVideoAdListener(c c2) {
        this.B = c2;
    }

}

