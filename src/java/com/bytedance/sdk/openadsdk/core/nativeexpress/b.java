/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  androidx.core.content.res.ResourcesCompat
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.List
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.m;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class b {
    q a;
    private final Context b;
    private a c;
    private com.bytedance.sdk.component.adexpress.b.o d;
    private NativeExpressView e;
    private int f;
    private int g;
    private ScheduledFuture<?> h;

    public b(Context context, NativeExpressView nativeExpressView, q q2, String string2) {
        a a2;
        this.a = q2;
        this.b = context;
        this.e = nativeExpressView;
        this.a(nativeExpressView);
        this.c = a2 = new a(context, q2, this.f, this.g, string2);
    }

    private void a(NativeExpressView nativeExpressView) {
        q q2 = this.a;
        if (q2 != null && q2.bd()) {
            this.f = -1;
            this.g = -1;
            return;
        }
        m m2 = BannerExpressBackupView.a(nativeExpressView.getExpectExpressWidth(), nativeExpressView.getExpectExpressHeight());
        if (nativeExpressView.getExpectExpressWidth() > 0 && nativeExpressView.getExpectExpressHeight() > 0) {
            this.f = ad.b(this.b, (float)nativeExpressView.getExpectExpressWidth());
            this.g = ad.b(this.b, (float)nativeExpressView.getExpectExpressHeight());
        } else {
            int n2;
            this.f = n2 = ad.c(this.b);
            this.g = Float.valueOf((float)((float)n2 / m2.b)).intValue();
        }
        int n3 = this.f;
        if (n3 > 0 && n3 > ad.c(this.b)) {
            float f2 = (float)ad.c(this.b) / (float)this.f;
            this.f = ad.c(this.b);
            this.g = Float.valueOf((float)(f2 * (float)this.g)).intValue();
        }
    }

    /*
     * Exception decompiling
     */
    private void c() {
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

    public void a() {
        a a2;
        q q2 = this.a;
        if (q2 != null && q2.bd()) {
            this.h = aa.a().schedule((Runnable)new b(this.c.m), (long)o.d().B(), TimeUnit.MILLISECONDS);
        }
        if ((a2 = this.c) != null) {
            a2.a(new g(){

                @Override
                public void a(int n2) {
                    if (b.this.d != null) {
                        b.this.d.a_(106);
                    }
                    b.this.c();
                }

                @Override
                public void a(View view, n n2) {
                    if (b.this.e != null && view != null) {
                        b.this.e.removeView(view);
                        if (view.getParent() != null) {
                            ((ViewGroup)view.getParent()).removeView(view);
                        }
                        b.this.e.addView(view, new ViewGroup.LayoutParams(-1, -1));
                        if (b.this.d != null) {
                            b.this.d.a(b.this.c, n2);
                        }
                    } else if (b.this.d != null) {
                        b.this.d.a_(106);
                    }
                    b.this.c();
                }
            });
            return;
        }
        com.bytedance.sdk.component.adexpress.b.o o2 = this.d;
        if (o2 != null) {
            o2.a_(106);
        }
    }

    public void a(com.bytedance.sdk.component.adexpress.b.o o2) {
        this.d = o2;
    }

    public void a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        a a2 = this.c;
        if (a2 != null) {
            a2.a(tTDislikeDialogAbstract);
        }
    }

    public void a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        a a2 = this.c;
        if (a2 != null) {
            a2.a(pAGBannerAdWrapperListener);
        }
    }

    public void a(t t2) {
        a a2 = this.c;
        if (a2 != null) {
            a2.a(t2);
        }
    }

    public void a(String string2) {
        a a2 = this.c;
        if (a2 != null) {
            a2.a(string2);
        }
    }

    public void b() {
        a a2 = this.c;
        if (a2 != null) {
            a2.d();
            this.c = null;
        }
        this.c();
        this.d = null;
        this.e = null;
    }

    public static class a
    implements d<View>,
    DspHtmlWebView.b {
        AtomicBoolean a = new AtomicBoolean(false);
        WeakReference<View> b;
        private com.bytedance.sdk.openadsdk.dislike.b c;
        private TTDislikeDialogAbstract d;
        private String e;
        private final Context f;
        private final int g;
        private final int h;
        private FrameLayout i;
        private q j;
        private final int k;
        private String l;
        private DspHtmlWebView m;
        private g n;
        private PAGBannerAdWrapperListener o;

        public a(Context context, q q2, int n2, int n3, String string2) {
            this.l = string2;
            if (q2 != null && q2.bd()) {
                this.l = "fullscreen_interstitial_ad";
            }
            this.f = context;
            this.g = n2;
            this.h = n3;
            this.j = q2;
            this.k = ad.b(context, 3.0f);
            this.g();
        }

        private void g() {
            FrameLayout frameLayout;
            this.i = frameLayout = new FrameLayout(this.f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
            }
            layoutParams.width = this.g;
            layoutParams.height = this.h;
            layoutParams.gravity = 17;
            this.i.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            DspHtmlWebView dspHtmlWebView = this.j();
            this.i.addView((View)dspHtmlWebView);
            View view = this.h();
            this.i.addView(view);
            q q2 = this.j;
            if (q2 != null && q2.bd()) {
                dspHtmlWebView.setBackgroundColor(-16777216);
                this.b = new WeakReference((Object)((Activity)this.f).findViewById(520093713));
                dspHtmlWebView.a(((Activity)this.f).findViewById(i.bs), FriendlyObstructionPurpose.OTHER);
            } else {
                ImageView imageView = this.i();
                this.i.addView((View)imageView);
                this.b = new WeakReference((Object)imageView);
                dspHtmlWebView.a((View)imageView, FriendlyObstructionPurpose.CLOSE_AD);
            }
            dspHtmlWebView.a(view, FriendlyObstructionPurpose.OTHER);
        }

        private View h() {
            TTBackUpAdImageView tTBackUpAdImageView = new TTBackUpAdImageView(this.f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            q q2 = this.j;
            if (q2 != null && q2.bd()) {
                layoutParams.leftMargin = ad.b(this.f, 20.0f);
                layoutParams.bottomMargin = ad.b(this.f, 20.0f);
                layoutParams.gravity = 8388691;
            } else {
                layoutParams.topMargin = this.k;
                layoutParams.leftMargin = this.k;
            }
            tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            tTBackUpAdImageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTWebsiteActivity.a(a.this.f, a.this.j, a.this.l);
                }
            });
            return tTBackUpAdImageView;
        }

        private ImageView i() {
            PAGImageView pAGImageView = new PAGImageView(this.f);
            pAGImageView.setImageDrawable(ResourcesCompat.getDrawable((Resources)this.f.getResources(), (int)s.d(this.f, "tt_dislike_icon2"), null));
            int n2 = ad.b(this.f, 15.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n2, n2);
            layoutParams.gravity = 8388613;
            layoutParams.rightMargin = this.k;
            layoutParams.topMargin = this.k;
            pAGImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            pAGImageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    a.this.f();
                }
            });
            return pAGImageView;
        }

        private DspHtmlWebView j() {
            DspHtmlWebView dspHtmlWebView;
            this.m = dspHtmlWebView = com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().b();
            if (dspHtmlWebView == null) {
                this.m = new DspHtmlWebView(this.f);
            }
            com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().c(this.m);
            this.m.a(this.j, this, this.l);
            this.m.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            return this.m;
        }

        @Override
        public View a() {
            WeakReference<View> weakReference = this.b;
            if (weakReference != null) {
                return (View)weakReference.get();
            }
            return null;
        }

        @Override
        public void a(int n2, int n3) {
            g g2 = this.n;
            if (g2 != null) {
                g2.a(n2);
            }
        }

        @Override
        public void a(View view, int n2) {
            PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.o;
            if (pAGBannerAdWrapperListener != null) {
                pAGBannerAdWrapperListener.onAdClicked((View)this.m, 2);
            }
        }

        @Override
        public void a(g g2) {
            q q2;
            if (this.a.get()) {
                return;
            }
            if (this.f != null && (q2 = this.j) != null) {
                this.n = g2;
                if (TextUtils.isEmpty((CharSequence)q2.aw())) {
                    g2.a(106);
                    return;
                }
                this.m.p();
                return;
            }
            g2.a(106);
        }

        public void a(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            q q2;
            if (tTDislikeDialogAbstract != null && (q2 = this.j) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(q2.ac(), this.j.ae());
            }
            this.d = tTDislikeDialogAbstract;
        }

        public void a(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
            this.o = pAGBannerAdWrapperListener;
        }

        public void a(t t2) {
            if (t2 instanceof com.bytedance.sdk.openadsdk.dislike.b) {
                this.c = (com.bytedance.sdk.openadsdk.dislike.b)t2;
            }
        }

        public void a(String string2) {
            this.e = string2;
        }

        @Override
        public View b() {
            FrameLayout frameLayout = this.i;
            if (frameLayout == null) {
                return null;
            }
            return (View)frameLayout.getParent();
        }

        @Override
        public void b_() {
            if (this.n != null) {
                n n2 = new n();
                n2.a(true);
                n2.a((double)ad.c(this.f, this.g));
                n2.b((double)ad.c(this.f, this.h));
                this.n.a((View)this.i, n2);
            }
        }

        @Override
        public int c() {
            return 5;
        }

        public void d() {
            this.i = null;
            this.c = null;
            this.d = null;
            this.n = null;
            this.j = null;
            DspHtmlWebView dspHtmlWebView = this.m;
            if (dspHtmlWebView != null) {
                dspHtmlWebView.l();
                com.bytedance.sdk.openadsdk.core.nativeexpress.c.a().a(this.m);
            }
            this.a.set(true);
        }

        @Override
        public View e() {
            return this.i;
        }

        public void f() {
            TTDislikeDialogAbstract tTDislikeDialogAbstract = this.d;
            if (tTDislikeDialogAbstract != null) {
                tTDislikeDialogAbstract.show();
                return;
            }
            com.bytedance.sdk.openadsdk.dislike.b b2 = this.c;
            if (b2 != null) {
                b2.a();
                return;
            }
            TTDelegateActivity.a(this.j, this.e);
        }

    }

    private static class b
    implements Runnable {
        c a;

        public b(c c2) {
            this.a = c2;
        }

        public void run() {
            c c2 = this.a;
            if (c2 != null) {
                c2.a(107, 107);
            }
        }
    }

    static interface c {
        public void a();

        public void a(int var1, int var2);

        public void a(String var1);

        public void b(String var1);
    }

}

