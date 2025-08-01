/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Message
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.ref.WeakReference
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.Queue
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import com.com.bytedance.overseas.sdk.a.d;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class a
extends PAGBannerAd
implements x.a {
    protected BannerExpressView a;
    protected final Context b;
    protected q c;
    protected AdSlot d;
    TTDislikeDialogAbstract e;
    protected final View.OnAttachStateChangeListener f = new View.OnAttachStateChangeListener(){

        public void onViewAttachedToWindow(View view) {
            a a2 = a.this;
            a2.a(a2.a.getCurView(), a.this.c);
        }

        public void onViewDetachedFromWindow(View view) {
            a.this.a.c();
        }
    };
    private final boolean g;
    private PAGBannerAdWrapperListener h;
    private int i;
    private int j = 0;
    private com.bytedance.sdk.openadsdk.dislike.b k;
    private com.com.bytedance.overseas.sdk.a.c l;
    private x m;
    private t.a n;
    private final Queue<Long> o = new LinkedList();
    private boolean p;
    private boolean q;
    private String r = "banner_ad";
    private NativeExpressView s;

    public a(Context context, q q2, AdSlot adSlot) {
        this.b = context;
        this.c = q2;
        this.d = adSlot;
        this.a(context, q2, adSlot);
        this.g = false;
    }

    /*
     * Exception decompiling
     */
    private EmptyView a(ViewGroup var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    private com.com.bytedance.overseas.sdk.a.c a(q q2) {
        if (q2.M() == 4) {
            return d.a(this.b, q2, this.r);
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private void a(View var1, NativeExpressView var2, q var3, String var4, a var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void a(EmptyView emptyView, boolean bl, q q2) {
        BannerExpressView bannerExpressView = this.a;
        if (bannerExpressView != null) {
            if (!bl && emptyView != null && emptyView == this.a((ViewGroup)bannerExpressView.getCurView())) {
                this.e();
            } else if (bl) {
                this.e();
            }
        }
        this.b(q2);
    }

    private void a(boolean bl, q q2) {
        if (bl) {
            if (this.c.bj() && !this.c.bo()) {
                this.c.f(true);
                q q3 = this.c;
                c.a(q3, this.r, q3.bk());
            }
            this.f();
            l.a("PAGBannerAdImpl", "banner_ad", "Get focus, start timing");
        } else {
            this.e();
            l.a("PAGBannerAdImpl", "banner_ad", "Lose focus, stop timing");
        }
        aa.b(new b(bl, q2, this), 10);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(q q2) {
        Queue<Long> queue = this.o;
        if (queue == null || queue.size() <= 0) return;
        if (q2 == null) {
            return;
        }
        long l2 = (Long)this.o.poll();
        if (l2 <= 0L) return;
        try {
            if (this.s == null) return;
            c.a(String.valueOf((long)(System.currentTimeMillis() - l2)), q2, this.r, this.s.getAdShowTime());
            return;
        }
        catch (Exception exception) {
            l.e("PAGBannerAdImpl", exception.getMessage());
        }
    }

    private void b(NativeExpressView nativeExpressView, q q2) {
        if (nativeExpressView != null) {
            TTDislikeDialogAbstract tTDislikeDialogAbstract;
            if (q2 == null) {
                return;
            }
            if (this.n != null) {
                this.k.a(q2.ac(), q2.ae());
                nativeExpressView.setDislike(this.k);
            }
            if ((tTDislikeDialogAbstract = this.e) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(q2.ac(), q2.ae());
                nativeExpressView.setOuterDislike(this.e);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b(boolean var1_1, q var2_2) {
        if (!var1_1) ** GOTO lbl5
        try {
            this.o.offer((Object)System.currentTimeMillis());
            return;
lbl5: // 1 sources:
            if (this.o.size() <= 0) return;
            if (this.s == null) return;
            var4_3 = (Long)this.o.poll();
            if (var4_3 == null) return;
            var5_4 = var4_3;
            c.a(String.valueOf((long)(System.currentTimeMillis() - var5_4)), var2_2, this.r, this.s.getAdShowTime());
            return;
        }
        catch (Exception var3_5) {
            l.e("PAGBannerAdImpl", var3_5.getMessage());
        }
    }

    private void c() {
        this.b();
        this.f();
    }

    private void c(q q2) {
        if (this.a.getNextView() != null && this.a.f()) {
            this.b(this.a.getNextView(), q2);
            this.a(this.a.getNextView(), q2);
        }
    }

    private void d() {
        e.a(this.b).a(this.d, 1, null, new e.a(){

            @Override
            public void a() {
                a.this.f();
            }

            @Override
            public void a(List<q> list) {
                if (list != null && !list.isEmpty()) {
                    q q2 = (q)list.get(0);
                    a.this.a.a(q2, a.this.d);
                    a.this.c(q2);
                    a.this.a.d();
                    return;
                }
                a.this.f();
            }
        }, 5000);
    }

    private void e() {
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacksAndMessages(null);
        }
    }

    private void f() {
        x x2 = this.m;
        if (x2 != null) {
            x2.removeCallbacksAndMessages(null);
            this.m.sendEmptyMessageDelayed(112202, 1000L);
        }
    }

    public a a() {
        return new a(){

            private View a(boolean bl) {
                PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(a.this.b);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                pAGFrameLayout.setBackgroundColor(-1);
                pAGFrameLayout.setLayoutParams(layoutParams);
                View view = new View(a.this.b);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor((String)"#F3F7F8"));
                pAGFrameLayout.addView(view, (ViewGroup.LayoutParams)layoutParams2);
                PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(a.this.b);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (bl) {
                    pAGFrameLayout2.setBackground(s.c(a.this.b, "tt_ad_closed_background_300_250"));
                } else {
                    pAGFrameLayout2.setBackground(s.c(a.this.b, "tt_ad_closed_background_320_50"));
                }
                pAGFrameLayout.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)layoutParams3);
                PAGImageView pAGImageView = new PAGImageView(a.this.b);
                pAGImageView.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (bl) {
                    int n2 = ad.b(a.this.b, 16.0f);
                    layoutParams4.width = ad.b(a.this.b, 77.0f);
                    layoutParams4.height = ad.b(a.this.b, 14.0f);
                    layoutParams4.leftMargin = n2;
                    layoutParams4.topMargin = n2;
                } else {
                    int n3 = ad.b(a.this.b, 8.0f);
                    layoutParams4.width = ad.b(a.this.b, 45.0f);
                    layoutParams4.height = ad.b(a.this.b, 8.18f);
                    layoutParams4.leftMargin = n3;
                    layoutParams4.topMargin = n3;
                }
                pAGImageView.setImageResource(s.d(a.this.b, "tt_ad_closed_logo_red"));
                pAGFrameLayout2.addView((View)pAGImageView, (ViewGroup.LayoutParams)layoutParams4);
                PAGTextView pAGTextView = new PAGTextView(a.this.b);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                pAGTextView.setAlpha(0.5f);
                pAGTextView.setLines(1);
                pAGTextView.setText((CharSequence)s.a(a.this.b, "tt_ad_is_closed"));
                if (bl) {
                    pAGTextView.setTextSize(18.0f);
                } else {
                    pAGTextView.setTextSize(12.0f);
                }
                pAGFrameLayout2.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener(){

                    public void onClick(View view) {
                        TTWebsiteActivity.a(a.this.b, a.this.c, a.this.r);
                    }
                };
                pAGImageView.setOnClickListener(onClickListener);
                pAGTextView.setOnClickListener(onClickListener);
                return pAGFrameLayout;
            }

            @Override
            public void a() {
                EmptyView emptyView;
                int n2 = a.this.s.getWidth();
                int n3 = a.this.s.getHeight();
                double d2 = n3;
                double d3 = n2;
                Double.isNaN((double)d3);
                boolean bl = d2 >= Math.floor((double)(d3 * 450.0 / 600.0));
                View view = this.a(bl);
                a.this.s.o();
                if (!a.this.g) {
                    a a2 = a.this;
                    emptyView = a2.a((ViewGroup)a2.s);
                } else {
                    emptyView = null;
                }
                a.this.s.removeAllViews();
                a.this.s.addView(view, new ViewGroup.LayoutParams(n2, n3));
                a.this.s.setClickCreativeListener(null);
                a.this.s.setClickListener(null);
                if (o.d().E() == 1) {
                    a.this.e();
                } else if (a.this.i != 0 && !a.this.g && emptyView != null) {
                    a.this.s.addView((View)emptyView);
                }
                if (a.this.h != null) {
                    a.this.h.onAdDismissed();
                }
            }

        };
    }

    public void a(Context context, q q2, AdSlot adSlot) {
        BannerExpressView bannerExpressView;
        this.a = bannerExpressView = new BannerExpressView(context, q2, adSlot);
        bannerExpressView.addOnAttachStateChangeListener(this.f);
    }

    @Override
    public void a(Message message) {
        if (message.what == 112202) {
            if (y.a((View)this.a, 50, 1)) {
                this.j = 1000 + this.j;
            }
            if (this.j >= this.i) {
                this.d();
                AdSlot adSlot = this.d;
                adSlot.setRotateOrder(1 + adSlot.getRotateOrder());
                this.j = 0;
                this.e();
                return;
            }
            this.f();
        }
    }

    protected void a(final NativeExpressView nativeExpressView, final q q2) {
        if (nativeExpressView != null) {
            if (q2 == null) {
                return;
            }
            this.c = q2;
            this.l = this.a(q2);
            this.s = nativeExpressView;
            final String string2 = r.a();
            final a a2 = this.a();
            nativeExpressView.setClosedListenerKey(string2);
            nativeExpressView.setBannerClickClosedListener(a2);
            nativeExpressView.setBackupListener(new com.bytedance.sdk.component.adexpress.b.c(){

                @Override
                public boolean a(ViewGroup viewGroup, int n2) {
                    try {
                        nativeExpressView.m();
                        if (a.this.c.at()) {
                            VastBannerBackupView vastBannerBackupView = new VastBannerBackupView(nativeExpressView.getContext());
                            vastBannerBackupView.setClosedListenerKey(string2);
                            vastBannerBackupView.a(a.this.c, nativeExpressView, a.this.l);
                            vastBannerBackupView.setDislikeInner(a.this.k);
                            vastBannerBackupView.setDislikeOuter(a.this.e);
                            vastBannerBackupView.setAdInteractionListener(a.this.h);
                            nativeExpressView.setVastVideoHelper(vastBannerBackupView);
                        } else {
                            BannerExpressBackupView bannerExpressBackupView = new BannerExpressBackupView(nativeExpressView.getContext());
                            bannerExpressBackupView.setClosedListenerKey(string2);
                            bannerExpressBackupView.a(a.this.c, nativeExpressView, a.this.l);
                            bannerExpressBackupView.setDislikeInner(a.this.k);
                            bannerExpressBackupView.setDislikeOuter(a.this.e);
                            bannerExpressBackupView.setAdInteractionListener(a.this.h);
                        }
                        return true;
                    }
                    catch (Exception exception) {
                        return false;
                    }
                }
            });
            boolean bl = this.g;
            final EmptyView emptyView = null;
            if (!bl) {
                EmptyView emptyView2 = this.a((ViewGroup)nativeExpressView);
                if (emptyView2 == null) {
                    emptyView2 = new EmptyView(this.b, (View)nativeExpressView);
                    nativeExpressView.addView((View)emptyView2);
                }
                emptyView = emptyView2;
                EmptyView.a a3 = new EmptyView.a(){

                    @Override
                    public void a() {
                        a.this.c();
                    }

                    @Override
                    public void a(View view) {
                        a.this.a(view, nativeExpressView, q2, string2, a2);
                    }

                    @Override
                    public void a(boolean bl) {
                        a.this.a(bl, q2);
                    }

                    @Override
                    public void b() {
                        a.this.a(emptyView, false, q2);
                    }
                };
                emptyView.setCallback(a3);
            } else {
                ae.b b2 = new ae.b(){

                    @Override
                    public void a() {
                        a.this.c();
                    }

                    @Override
                    public void a(View view, boolean bl) {
                        if (!bl) {
                            return;
                        }
                        a.this.a(view, nativeExpressView, q2, string2, a2);
                    }

                    @Override
                    public void a(boolean bl) {
                        a.this.a(bl, q2);
                    }

                    @Override
                    public void b() {
                        a.this.a(null, true, q2);
                    }
                };
                ae.a((ViewGroup)nativeExpressView, true, 1, b2, null);
            }
            com.bytedance.sdk.openadsdk.core.nativeexpress.g g2 = new com.bytedance.sdk.openadsdk.core.nativeexpress.g(this.b, q2, this.r, 2);
            g2.a((View)nativeExpressView);
            g2.a(this);
            g2.a(this.l);
            nativeExpressView.setClickListener(g2);
            f f2 = new f(this.b, q2, this.r, 2);
            f2.a((View)nativeExpressView);
            f2.a(this);
            NativeExpressView nativeExpressView2 = this.s;
            if (nativeExpressView2 instanceof NativeExpressVideoView) {
                f2.a(((NativeExpressVideoView)nativeExpressView2).getVideoController());
            }
            f2.a(this.l);
            nativeExpressView.setClickCreativeListener(f2);
            if (!this.g) {
                emptyView.setNeedCheckingShow(true);
            }
        }
    }

    public void b() {
        this.c.a(SystemClock.elapsedRealtime());
        this.a.b();
    }

    /*
     * Exception decompiling
     */
    @Override
    public void destroy() {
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
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.utils.b.a(this.c);
        return this.a;
    }

    @Override
    public Map<String, Object> getMediaExtraInfo() {
        q q2 = this.c;
        if (q2 != null) {
            return q2.ai();
        }
        return null;
    }

    @Override
    public void loss(Double d2, String string2, String string3) {
        if (!this.q) {
            w.a(this.c, d2, string2, string3);
            this.q = true;
        }
    }

    @Override
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.b b2 = new com.bytedance.sdk.openadsdk.core.bannerexpress.b(pAGBannerAdInteractionCallback);
        this.h = b2;
        this.a.setExpressInteractionListener(b2);
    }

    @Override
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        com.bytedance.sdk.openadsdk.core.bannerexpress.b b2 = new com.bytedance.sdk.openadsdk.core.bannerexpress.b(pAGBannerAdInteractionListener);
        this.h = b2;
        this.a.setExpressInteractionListener(b2);
    }

    @Override
    public void win(Double d2) {
        if (!this.p) {
            w.a(this.c, d2);
            this.p = true;
        }
    }

    public static interface a {
        public void a();
    }

    private static class b
    extends h {
        boolean a;
        q b;
        WeakReference<a> c;

        b(boolean bl, q q2, a a2) {
            super("ReportWindowFocusChangedAdShow");
            this.a = bl;
            this.b = q2;
            this.c = new WeakReference((Object)a2);
        }

        public void run() {
            WeakReference<a> weakReference = this.c;
            if (weakReference != null && weakReference.get() != null) {
                ((a)this.c.get()).b(this.a, this.b);
            }
        }
    }

}

