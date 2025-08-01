/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.drawable.Drawable
 *  android.os.Handler
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Pair
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.view.ViewTreeObserver$OnScrollChangedListener
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class NativeVideoTsView
extends PAGFrameLayout
implements c.a,
x.a,
c.a {
    private static final Integer u = 0;
    private static final Integer v = 1;
    private boolean A;
    private long B;
    private final boolean C;
    private final Handler D;
    private boolean E;
    private long F;
    private boolean G;
    private final String H;
    private View I;
    private c.c J;
    private ViewTreeObserver.OnGlobalLayoutListener K;
    private final AtomicBoolean L;
    private final Runnable M;
    private boolean N;
    private final AtomicBoolean O;
    private final ViewTreeObserver.OnScrollChangedListener P;
    protected final q a;
    protected com.bykv.vk.openvk.component.video.api.d.c b;
    protected FrameLayout c;
    protected boolean d;
    public boolean e;
    public g f;
    protected RelativeLayout g;
    protected ImageView h;
    protected ImageView i;
    protected ImageView j;
    protected boolean k;
    protected String l;
    protected int m;
    boolean n;
    public b o;
    private final Context p;
    private ViewGroup q;
    private boolean r;
    private boolean s;
    private String t;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    public NativeVideoTsView(Context context, q q2, g g2) {
        this(context, q2, false, g2);
    }

    public NativeVideoTsView(Context context, q q2, String string2, boolean bl, boolean bl2, g g2) {
        this(context, q2, false, string2, bl, bl2, g2);
    }

    public NativeVideoTsView(Context context, q q2, boolean bl, g g2) {
        this(context, q2, bl, "embeded_ad", false, false, g2);
    }

    /*
     * Exception decompiling
     */
    public NativeVideoTsView(Context var1, q var2, boolean var3, String var4, boolean var5, boolean var6, g var7) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100.1 : ALOAD : trying to set 1 previously set to 0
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

    private void A() {
        this.D.removeMessages(1);
        l.c().removeCallbacks(this.M);
    }

    private void B() {
        boolean bl = this.b == null || this.E() || this.x() && !com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", false);
        if (bl) {
            return;
        }
        long l2 = this.b.h() + this.b.f();
        long l3 = this.b.h();
        boolean bl2 = this.x();
        long l4 = 0L;
        boolean bl3 = false;
        if (bl2) {
            boolean bl4 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_native_video_complete", false);
            l4 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_current_play_position", l4);
            l2 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_total_play_duration", this.b.h() + this.b.f());
            l3 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_duration", this.b.h());
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean)false);
            this.b.c(bl4);
            this.b.a(l4);
            this.b.b(l2);
            this.b.c(l3);
            bl3 = bl4;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onResumeFeedNativeVideoControllerData-isComplete=");
        stringBuilder.append(bl3);
        stringBuilder.append(",position=");
        stringBuilder.append(l4);
        stringBuilder.append(",totalPlayDuration=");
        stringBuilder.append(l2);
        stringBuilder.append(",duration=");
        stringBuilder.append(l3);
        com.bytedance.sdk.component.utils.l.e("MultiProcess", stringBuilder.toString());
    }

    private boolean C() {
        int n2 = this.a.aZ();
        return 2 == o.d().b(n2);
    }

    private boolean D() {
        int n2 = this.a.aZ();
        return 5 == o.d().b(n2);
    }

    private boolean E() {
        return this.s;
    }

    private void F() {
        ad.e((View)this.i);
        ad.e((View)this.g);
    }

    private View a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams((int)-1, (int)-1).gravity = 17;
        frameLayout.setVisibility(8);
        this.q = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        frameLayout.addView((View)frameLayout2);
        this.c = frameLayout2;
        View view = new View(context);
        view.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.I = view;
        return frameLayout;
    }

    private void a(View view, ViewGroup viewGroup, View view2) {
        int n2 = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, n2, layoutParams);
            return;
        }
        viewGroup.addView(view, n2);
    }

    /*
     * Exception decompiling
     */
    private void a(com.bykv.vk.openvk.component.video.api.c.c var1) {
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

    private void a(boolean bl, int n2) {
        if (this.a != null) {
            if (this.b == null) {
                return;
            }
            boolean bl2 = this.y();
            this.z();
            if (bl2 && this.b.o()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("changeVideoStatus---isFromDetailPage()=");
                stringBuilder.append(bl2);
                stringBuilder.append("\uff0cmNativeVideoController.isPlayComplete()=");
                stringBuilder.append(this.b.o());
                com.bytedance.sdk.component.utils.l.b("NativeVideoTsView", stringBuilder.toString());
                this.b(true);
                this.d();
                return;
            }
            if (bl && this.x && !this.b.o() && !this.b.k()) {
                if (this.b.l() != null && this.b.l().g()) {
                    if (this.r || n2 == 1) {
                        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
                        if (c2 != null) {
                            this.setIsQuiet(c2.n());
                        }
                        if ("ALP-AL00".equals((Object)this.H)) {
                            this.b.b();
                        } else {
                            if (!h.b().o()) {
                                bl2 = true;
                            }
                            ((c)this.b).h(bl2);
                        }
                        this.a(false);
                        c.c c3 = this.J;
                        if (c3 != null) {
                            c3.e_();
                            return;
                        }
                    }
                } else if (this.r && this.b.l() == null) {
                    if (!this.L.get()) {
                        this.L.set(true);
                    }
                    this.O.set(false);
                    this.t();
                    return;
                }
            } else if (this.b.l() != null && this.b.l().f()) {
                this.b.a();
                this.a(true);
                c.c c4 = this.J;
                if (c4 != null) {
                    c4.d_();
                }
            }
        }
    }

    private RelativeLayout b(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        pAGRelativeLayout.setVisibility(8);
        PAGImageView pAGImageView = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        pAGImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.h = pAGImageView;
        PAGImageView pAGImageView2 = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        pAGImageView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGImageView2.setVisibility(8);
        pAGImageView2.setBackground(s.c(context, "tt_new_play_video"));
        this.j = pAGImageView2;
        pAGRelativeLayout.addView((View)pAGImageView);
        pAGRelativeLayout.addView((View)pAGImageView2);
        return pAGRelativeLayout;
    }

    private void d() {
        this.a(0L, 0);
        this.J = null;
    }

    private void e() {
        this.addView(this.a(this.p));
        this.r();
        this.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(){

            public void onViewAttachedToWindow(View view) {
                NativeVideoTsView.this.q();
            }

            public void onViewDetachedFromWindow(View view) {
                NativeVideoTsView.this.q();
            }
        });
    }

    private void q() {
        long l2 = SystemClock.elapsedRealtime();
        Handler handler = this.D;
        if (handler != null && l2 - this.F > 500L) {
            this.F = l2;
            handler.sendEmptyMessageDelayed(1, 500L);
        }
    }

    private void r() {
        c c2 = new c(this.p, (ViewGroup)this.c, this.a, this.l, true ^ this.E(), this.y, this.z, this.f);
        this.b = c2;
        this.s();
        if (this.K == null) {
            this.K = new ViewTreeObserver.OnGlobalLayoutListener(){

                public void onGlobalLayout() {
                    if (NativeVideoTsView.this.q != null && NativeVideoTsView.this.q.getViewTreeObserver() != null) {
                        if (NativeVideoTsView.this.b == null) {
                            return;
                        }
                        ((c)NativeVideoTsView.this.b).a(NativeVideoTsView.this.q.getWidth(), NativeVideoTsView.this.q.getHeight());
                        NativeVideoTsView.this.q.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)this);
                        NativeVideoTsView.this.K = null;
                    }
                }
            };
            this.q.getViewTreeObserver().addOnGlobalLayoutListener(this.K);
        }
    }

    private void s() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 == null) {
            return;
        }
        c2.d(this.r);
        ((c)this.b).a(this);
        this.b.a(this);
    }

    private void t() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 == null) {
            this.r();
        } else if (c2 instanceof c && !this.E()) {
            ((c)this.b).r();
        }
        if (this.b != null && this.L.get()) {
            this.L.set(false);
            this.b();
            if (this.h()) {
                q q2;
                ad.a((View)this.g, 8);
                ImageView imageView = this.i;
                if (imageView != null) {
                    ad.a((View)imageView, 8);
                }
                if ((q2 = this.a) != null && q2.K() != null) {
                    com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(CacheDirFactory.getICacheDir(this.a.aK()).c(), this.a);
                    b2.b(this.a.Y());
                    b2.a(this.q.getWidth());
                    b2.b(this.q.getHeight());
                    b2.c(this.a.ac());
                    b2.a(0L);
                    b2.a(this.i());
                    this.a(b2);
                    this.b.a(b2);
                    this.b.c(false);
                    return;
                }
                com.bytedance.sdk.component.utils.l.e("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
                return;
            }
            if (this.b.o()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("attachTask-mNativeVideoController.isPlayComplete()=");
                stringBuilder.append(this.b.o());
                com.bytedance.sdk.component.utils.l.b("NativeVideoTsView", stringBuilder.toString());
                this.b(true);
                return;
            }
            com.bytedance.sdk.component.utils.l.c("NativeVideoTsView", "attachTask.......mRlImgCover.....VISIBLE");
            this.g();
            ad.a((View)this.g, 0);
        }
    }

    private void u() {
        this.o = null;
        if (this.b instanceof c && !this.E()) {
            ((c)this.b).F();
        }
        this.j();
        this.a(false);
        this.v();
    }

    private void v() {
        if (!this.L.get()) {
            this.L.set(true);
            com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
            if (c2 != null) {
                c2.a(true, 3);
            }
        }
        this.O.set(false);
    }

    private void w() {
        this.E = this.k();
        aa.a(this.M);
    }

    private boolean x() {
        q q2 = this.a;
        if (q2 == null) {
            return false;
        }
        return q2.bf();
    }

    private boolean y() {
        boolean bl;
        block4 : {
            block5 : {
                boolean bl2 = this.E();
                bl = false;
                if (bl2) break block4;
                if (!this.x()) {
                    return false;
                }
                boolean bl3 = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
                if (com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", false)) break block5;
                bl = false;
                if (!bl3) break block4;
            }
            bl = true;
        }
        return bl;
    }

    private void z() {
        if (!this.E()) {
            if (!this.x()) {
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean)false);
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_native_video_data", "key_video_is_from_detail_page", (Boolean)false);
        }
    }

    public f a(List<Pair<View, FriendlyObstructionPurpose>> list) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 instanceof c) {
            return ((c)c2).a((View)this, list);
        }
        return null;
    }

    @Override
    public void a() {
        com.bytedance.sdk.component.utils.l.a("NativeVideoTsView", "embeded_ad", "onTimeOut\u3001\u3001\u3001\u3001\u3001\u3001\u3001\u3001");
    }

    @Override
    public void a(int n2) {
        this.b();
    }

    @Override
    public void a(long l2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onComplete() called with: totalPlayTime = [");
        stringBuilder.append(l2);
        stringBuilder.append("], percent = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        com.bytedance.sdk.component.utils.l.b("NativeVideoTsView", stringBuilder.toString());
        c.c c2 = this.J;
        if (c2 != null) {
            c2.f_();
        }
    }

    @Override
    public void a(long l2, long l3) {
        c.c c2 = this.J;
        if (c2 != null) {
            c2.a(l2, l3);
        }
    }

    @Override
    public void a(Message message) {
        if (message.what == 1) {
            this.w();
        }
    }

    protected void a(boolean bl) {
        if (this.i == null) {
            this.i = new ImageView(this.getContext());
            if (h.b().p() != null) {
                this.i.setImageBitmap(h.b().p());
            } else {
                this.i.setImageResource(s.d(o.a(), "tt_new_play_video"));
            }
            this.i.setScaleType(ImageView.ScaleType.FIT_XY);
            int n2 = ad.b(this.getContext(), (float)this.m);
            int n3 = ad.b(this.getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n2, n2);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = n3;
            layoutParams.bottomMargin = n3;
            this.q.addView((View)this.i, (ViewGroup.LayoutParams)layoutParams);
            this.i.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    NativeVideoTsView.this.n();
                }
            });
        }
        if (bl) {
            this.i.setVisibility(0);
            return;
        }
        this.i.setVisibility(8);
    }

    public boolean a(long l2, boolean bl, boolean bl2) {
        this.q.setVisibility(0);
        this.B = l2;
        if (this.E()) {
            this.b.a(false);
            q q2 = this.a;
            boolean bl3 = false;
            if (q2 != null) {
                com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
                bl3 = false;
                if (b2 != null) {
                    com.bytedance.sdk.openadsdk.core.video.a.b b3 = q.a(CacheDirFactory.getICacheDir(this.a.aK()).c(), this.a);
                    b3.b(this.a.Y());
                    b3.a(this.q.getWidth());
                    b3.b(this.q.getHeight());
                    b3.c(this.a.ac());
                    b3.a(l2);
                    b3.a(this.i());
                    this.a(b3);
                    if (bl2) {
                        this.b.b(b3);
                        return true;
                    }
                    bl3 = this.b.a(b3);
                }
            }
            if ((l2 > 0L && !bl && !bl2 || l2 > 0L && bl) && this.b != null) {
                o.a a2 = new o.a();
                a2.a(this.b.e());
                a2.c(this.b.h());
                a2.b(this.b.f());
                com.bytedance.sdk.openadsdk.b.d.a.a.b(this.b.m(), a2);
            }
            return bl3;
        }
        return true;
    }

    protected void b() {
        com.bykv.vk.openvk.component.video.api.d.c c2;
        q q2 = this.a;
        if (q2 == null) {
            return;
        }
        int n2 = q2.aZ();
        int n3 = o.d().b(n2);
        int n4 = com.bytedance.sdk.component.utils.o.c(o.a());
        if (n3 != 1) {
            if (n3 != 2) {
                if (n3 != 3) {
                    if (n3 != 4) {
                        if (n3 == 5) {
                            boolean bl = ac.d(n4) || ac.f(n4);
                            this.r = bl;
                        }
                    } else {
                        this.n = true;
                    }
                } else {
                    this.r = false;
                }
            } else {
                boolean bl = ac.e(n4) || ac.d(n4) || ac.f(n4);
                this.r = bl;
            }
        } else {
            this.r = ac.d(n4);
        }
        if (!this.s) {
            if (!this.e || !p.b(this.l)) {
                this.d = o.d().c(String.valueOf((int)n2));
            }
        } else {
            this.d = false;
        }
        if ("open_ad".equals((Object)this.l)) {
            this.r = true;
            this.d = true;
        }
        if ((c2 = this.b) != null) {
            c2.d(this.r);
        }
        this.e = true;
    }

    @Override
    public void b(long l2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onError() called with: totalPlayTime = [");
        stringBuilder.append(l2);
        stringBuilder.append("], percent = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        com.bytedance.sdk.component.utils.l.b("NativeVideoTsView", stringBuilder.toString());
    }

    public void b(boolean bl) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            c2.c(bl);
            com.bykv.vk.openvk.component.video.api.d.b b2 = this.b.m();
            if (b2 != null) {
                b2.b();
                View view = b2.c();
                if (view != null) {
                    if (view.getParent() != null) {
                        ((ViewGroup)view.getParent()).removeView(view);
                    }
                    view.setVisibility(0);
                    this.addView(view);
                    b2.a(this.a, (WeakReference<Context>)new WeakReference((Object)this.p), false);
                }
            }
        }
    }

    protected void c() {
        if (!this.l()) {
            this.n();
        }
    }

    @Override
    public void f() {
        c.c c2 = this.J;
        if (c2 != null) {
            c2.a_();
        }
    }

    public void g() {
        View view;
        if (this.p != null && (view = this.I) != null && view.getParent() != null && this.a != null) {
            ImageView imageView;
            if (this.g != null) {
                return;
            }
            ViewParent viewParent = this.I.getParent();
            RelativeLayout relativeLayout = this.b(this.p);
            if (viewParent != null && viewParent instanceof ViewGroup) {
                this.a((View)relativeLayout, (ViewGroup)viewParent, this.I);
            }
            this.g = relativeLayout;
            if (this.k) {
                ad.a((View)this.j, 0);
            }
            if (this.a.K() != null && this.a.K().j() != null) {
                com.bytedance.sdk.openadsdk.k.c.a().a(this.a.K().j(), this.a.K().c(), this.a.K().b(), this.h, this.a);
            }
            if ((imageView = this.j) != null) {
                imageView.setClickable(true);
                this.j.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        NativeVideoTsView.this.c();
                    }
                });
            }
        }
    }

    public double getCurrentPlayTime() {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            double d2 = c2.e();
            Double.isNaN((double)d2);
            return d2 * 1.0 / 1000.0;
        }
        return 0.0;
    }

    public com.bykv.vk.openvk.component.video.api.d.c getNativeVideoController() {
        return this.b;
    }

    public boolean h() {
        return this.r;
    }

    public boolean i() {
        return this.d;
    }

    public void j() {
        com.bykv.vk.openvk.component.video.api.d.b b2;
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null && (b2 = c2.m()) != null) {
            b2.a();
            View view = b2.c();
            if (view != null) {
                view.setVisibility(8);
                if (view.getParent() != null) {
                    ((ViewGroup)view.getParent()).removeView(view);
                }
            }
        }
    }

    boolean k() {
        int n2 = p.b(this.l) ? 1 : 5;
        return y.a((View)this, 50, n2);
    }

    public boolean l() {
        if (com.bytedance.sdk.component.utils.o.c(o.a()) == 0) {
            return false;
        }
        com.bykv.vk.openvk.component.video.api.a a2 = this.b.l();
        int n2 = 0;
        if (a2 != null) {
            boolean bl = this.b.l().f();
            n2 = 0;
            if (bl) {
                this.a(false, (int)u);
                Handler handler = this.D;
                n2 = 1;
                if (handler != null) {
                    handler.removeMessages(n2);
                }
            }
        }
        return (boolean)n2;
    }

    public void m() {
        if (this.getNativeVideoController() != null && this.getNativeVideoController() instanceof c) {
            c c2 = (c)this.getNativeVideoController();
            c2.a(c2.v(), (View)this);
        }
    }

    public void n() {
        if (com.bytedance.sdk.component.utils.o.c(o.a()) == 0) {
            return;
        }
        if (!this.k()) {
            return;
        }
        if (this.b.l() != null && this.b.l().g()) {
            this.a(true, (int)v);
            this.b();
            Handler handler = this.D;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(1, 500L);
            }
            return;
        }
        if (!this.h() && !this.O.get()) {
            Handler handler;
            this.O.set(true);
            this.F();
            q q2 = this.a;
            if (q2 != null && q2.K() != null) {
                this.F();
                this.a.K();
                com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(CacheDirFactory.getICacheDir(this.a.aK()).c(), this.a);
                b2.b(this.a.Y());
                b2.a(this.q.getWidth());
                b2.b(this.q.getHeight());
                b2.c(this.a.ac());
                b2.a(this.B);
                b2.a(this.i());
                b2.a(CacheDirFactory.getICacheDir(this.a.aK()).c());
                this.a(b2);
                this.b.a(b2);
            }
            if ((handler = this.D) != null) {
                handler.sendEmptyMessageDelayed(1, 500L);
            }
            this.a(false);
        }
    }

    public void o() {
        q q2 = this.a;
        if (q2 != null && q2.au() != null) {
            this.a.au().o();
            this.a.au().a().e(this.B);
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t();
        this.getViewTreeObserver().addOnScrollChangedListener(this.P);
    }

    protected void onDetachedFromWindow() {
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        this.u();
        ViewTreeObserver viewTreeObserver2 = this.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.removeOnScrollChangedListener(this.P);
        }
        if ((viewGroup = this.q) != null && this.K != null && (viewTreeObserver = viewGroup.getViewTreeObserver()).isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.K);
            this.K = null;
        }
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.t();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b b2;
        com.bykv.vk.openvk.component.video.api.d.c c2;
        if (!this.s && (b2 = this.o) != null && (c2 = this.b) != null) {
            b2.a(c2.o(), this.b.h(), this.b.i(), this.b.e(), this.r);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.u();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onWindowFocusChanged(boolean bl) {
        if (!"open_ad".equals((Object)this.l)) {
            com.bykv.vk.openvk.component.video.api.d.c c2;
            com.bykv.vk.openvk.component.video.api.d.c c3;
            com.bykv.vk.openvk.component.video.api.d.c c4;
            this.x = bl;
            super.onWindowFocusChanged(bl);
            this.B();
            if (this.y() && (c2 = this.b) != null && c2.o()) {
                this.z();
                ad.a((View)this.g, 8);
                this.b(true);
                this.d();
                return;
            }
            this.b();
            if (!this.E() && this.h() && (c3 = this.b) != null && !c3.k()) {
                com.bykv.vk.openvk.component.video.api.d.c c5;
                if (this.D == null) return;
                if (bl && (c5 = this.b) != null && !c5.o()) {
                    this.D.obtainMessage(1).sendToTarget();
                    return;
                }
                this.A();
                this.a(false, (int)u);
                return;
            }
            if (this.h()) return;
            if (!bl && (c4 = this.b) != null && c4.l() != null && this.b.l().f()) {
                this.A();
                this.a(false, (int)u);
                return;
            }
            if (!bl) return;
            this.D.obtainMessage(1).sendToTarget();
            return;
        }
        this.A();
    }

    protected void onWindowVisibilityChanged(int n2) {
        com.bykv.vk.openvk.component.video.api.d.c c2;
        com.bykv.vk.openvk.component.video.api.d.c c3;
        super.onWindowVisibilityChanged(n2);
        this.B();
        if (this.N) {
            boolean bl = n2 == 0;
            this.N = bl;
        }
        if (this.y() && (c3 = this.b) != null && c3.o()) {
            this.z();
            ad.a((View)this.g, 8);
            this.b(true);
            this.d();
            return;
        }
        this.b();
        if (!this.E() && this.h() && (c2 = this.b) != null && !c2.k()) {
            com.bykv.vk.openvk.component.video.api.d.c c4;
            q q2 = this.a;
            if (q2 == null) {
                return;
            }
            if (this.A && q2.K() != null) {
                this.a.K();
                com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(CacheDirFactory.getICacheDir(this.a.aK()).c(), this.a);
                b2.b(this.a.Y());
                b2.a(this.q.getWidth());
                b2.b(this.q.getHeight());
                b2.c(this.a.ac());
                b2.a(this.B);
                b2.a(this.i());
                this.a(b2);
                this.b.a(b2);
                this.A = false;
                ad.a((View)this.g, 8);
            } else {
                com.bytedance.sdk.component.utils.l.e("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            }
            if (n2 == 0 && this.D != null && (c4 = this.b) != null && !c4.o()) {
                this.D.obtainMessage(1).sendToTarget();
            }
        }
    }

    public void setAdCreativeClickListener(a a2) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            ((c)c2).a(a2);
        }
    }

    public void setControllerStatusCallBack(b b2) {
        this.o = b2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setIsAutoPlay(boolean bl) {
        if (this.G) {
            return;
        }
        int n2 = this.a.aZ();
        int n3 = o.d().b(n2);
        if (bl && n3 != 4 && (com.bytedance.sdk.component.utils.o.e(this.p) ? !this.C() : (com.bytedance.sdk.component.utils.o.f(this.p) ? !this.C() && !this.D() : !com.bytedance.sdk.component.utils.o.d(this.p)))) {
            bl = false;
        }
        this.r = bl;
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            c2.d(bl);
        }
        if (!this.r) {
            this.g();
            RelativeLayout relativeLayout = this.g;
            if (relativeLayout != null) {
                ad.a((View)relativeLayout, 0);
                q q2 = this.a;
                if (q2 != null && q2.K() != null) {
                    com.bytedance.sdk.openadsdk.k.c.a().a(this.a.K().j(), this.a.K().c(), this.a.K().b(), this.h, this.a);
                }
            }
        } else {
            ad.a((View)this.g, 8);
        }
        this.G = true;
    }

    public void setIsQuiet(boolean bl) {
        this.d = bl;
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            c2.b(bl);
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean bl) {
        this.k = bl;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            ((c)c2).a(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(c.c c2) {
        this.J = c2;
    }

    public void setVideoAdLoadListener(c.d d2) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            c2.a(d2);
        }
    }

    public void setVideoCacheUrl(String string2) {
        this.t = string2;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.video.nativevideo.b b2) {
        com.bykv.vk.openvk.component.video.api.d.c c2 = this.b;
        if (c2 != null) {
            ((c)c2).a(b2);
        }
    }

    public void setVisibility(int n2) {
        super.setVisibility(n2);
        if (n2 == 4 || n2 == 8) {
            this.v();
        }
    }

    public static interface a {
        public void a(View var1, int var2);
    }

    public static interface b {
        public void a(boolean var1, long var2, long var4, long var6, boolean var8);
    }

}

