/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.text.TextUtils
 *  android.util.Pair
 *  android.view.View
 *  android.view.ViewGroup
 *  com.bykv.vk.openvk.component.video.a.e.a
 *  com.bykv.vk.openvk.component.video.api.a
 *  com.bykv.vk.openvk.component.video.api.a$a
 *  com.bykv.vk.openvk.component.video.api.b.a
 *  com.bykv.vk.openvk.component.video.api.c.a
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bykv.vk.openvk.component.video.api.d.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bykv.vk.openvk.component.video.api.d.c$b
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bykv.vk.openvk.component.video.api.renderview.b
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.v
 *  com.bytedance.sdk.component.utils.v$a
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.b.d.a.a
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.g.a.a
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.g.j
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.p
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.a.a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.b
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.d
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.a;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.g.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.layout.TTVideoDetailLayout;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class c
extends com.bytedance.sdk.openadsdk.core.video.a.a {
    private long D;
    private long E;
    private final boolean F;
    private final String G;
    private final boolean H;
    private final boolean I;
    private boolean J;
    private WeakReference<c.d> K;
    private WeakReference<a> L;
    private int M;
    private int N;
    private g O;
    private b P;
    private final a.a Q;
    private int R;
    private final Runnable S;
    private final v.a T;
    private int U;
    private boolean V;

    /*
     * Exception decompiling
     */
    public c(Context var1, ViewGroup var2, q var3, String var4, boolean var5, boolean var6, boolean var7, g var8) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl66.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    private void H() {
        this.R = 1 + this.R;
        if (this.f == null) {
            return;
        }
        this.f.b();
        if (this.z != null) {
            this.z.a(this.E, com.bykv.vk.openvk.component.video.a.e.a.a((long)this.h, (long)this.B));
        }
        this.E = System.currentTimeMillis() - this.D;
        if (this.J) {
            this.f.a(this.g, null, true);
        }
        if (!this.t) {
            long l2;
            this.t = true;
            this.a(this.B, this.B);
            this.h = l2 = this.B;
            this.i = l2;
            this.b(this.O);
        }
        if (!this.n && this.r) {
            this.e((com.bykv.vk.openvk.component.video.api.d.b)this.f, null);
        }
        this.m = true;
    }

    private void I() {
        String string = this.a;
        Object[] arrobject = new Object[]{"resumeVideo:  mIsSurfaceValid = ", this.l};
        l.b((String)string, (Object[])arrobject);
        if (this.e != null) {
            if (this.e.g()) {
                if (this.l) {
                    this.u();
                } else {
                    this.b(this.C);
                }
                String string2 = this.a;
                Object[] arrobject2 = new Object[]{"resumeVideo: isPaused = true , mIsSurfaceValid = ", this.l};
                l.b((String)string2, (Object[])arrobject2);
            } else {
                this.e.a(false, this.h, this.o);
            }
        }
        if (this.s.get()) {
            this.A();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void J() {
        block9 : {
            block8 : {
                block6 : {
                    block7 : {
                        l.b((String)this.a, (String)"[step-0]  TAG is 'ChangeVideoSize' ....... start  changeVideoSize >>>>>>>>>>>>>>>>>>>>>>>");
                        try {
                            if (this.K() == null || this.e == null || this.x == null) ** GOTO lbl49
                            var21_1 = this.e.d();
                            var22_2 = this.e.e();
                            var23_3 = this.x.getWidth();
                            var24_4 = this.x.getHeight();
                            if (var23_3 <= 0 || var24_4 <= 0 || var22_2 <= 0 || var21_1 <= 0) ** GOTO lbl47
                            if (var21_1 == var22_2) {
                                var35_5 = var23_3 > var24_4 ? var24_4 : var23_3;
                                var34_6 = var35_5;
                                break block6;
                            }
                            if (var21_1 <= var22_2) break block7;
                        }
                        catch (Throwable var1_22) {
                            var2_23 = this.a;
                            var3_24 = new StringBuilder();
                            var3_24.append("[step-11] >>>>> changeVideoSize error !!!!! \uff1a");
                            var3_24.append((Object)var1_22);
                            l.b((String)var2_23, (String)var3_24.toString());
                            return;
                        }
                        var37_7 = 1.0f * (float)var21_1 / (float)var22_2;
                        var38_8 = var23_3;
                        Double.isNaN((double)var38_8);
                        var41_9 = var38_8 * 1.0;
                        var43_10 = var37_7;
                        Double.isNaN((double)var43_10);
                        var35_5 = (int)(var41_9 / var43_10);
                        var34_6 = var23_3;
                        break block6;
                    }
                    var25_11 = 1.0f * (float)var22_2 / (float)var21_1;
                    var26_12 = var24_4;
                    Double.isNaN((double)var26_12);
                    var29_13 = var26_12 * 1.0;
                    var31_14 = var25_11;
                    Double.isNaN((double)var31_14);
                    var34_6 = (int)(var29_13 / var31_14);
                    var35_5 = var24_4;
                }
                if (var35_5 <= var24_4 && var35_5 > 0) {
                    var24_4 = var35_5;
                }
                if (var34_6 <= var23_3 && var34_6 > 0) {
                    var23_3 = var34_6;
                }
                this.b.post(new Runnable(){

                    /*
                     * Exception decompiling
                     */
                    public void run() {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : RETURN : trying to set 1 previously set to 0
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
                });
                return;
lbl47: // 1 sources:
                l.b((String)this.a, (String)" container or video exist size <= 0");
                return;
lbl49: // 1 sources:
                var6_15 = this.a;
                var7_16 = new StringBuilder();
                var7_16.append("[step-1] >>>>> mContextRef=");
                var7_16.append((Object)this.j);
                var7_16.append(",getIRenderView() =");
                var7_16.append((Object)this.K());
                l.b((String)var6_15, (String)var7_16.toString());
                var12_17 = this.a;
                var13_18 = new StringBuilder();
                var13_18.append("[step-1] >>>>> mMediaPlayerProxy == null:");
                var15_19 = this.e;
                var16_20 = true;
                var17_21 = var15_19 == null;
                var13_18.append(var17_21);
                var13_18.append(",mMediaPlayerProxy.getMediaPlayer() == null:");
                if (this.e == null) break block8;
                break block9;
            }
            var16_20 = false;
        }
        var13_18.append(var16_20);
        l.b((String)var12_17, (String)var13_18.toString());
    }

    private com.bykv.vk.openvk.component.video.api.renderview.b K() {
        if (this.j.getResources().getConfiguration().orientation == 1 && this.f != null) {
            return this.f.m();
        }
        return null;
    }

    private void a(long l2, long l3) {
        com.bytedance.sdk.openadsdk.core.g.a a2;
        this.g.c(l2);
        this.h = l2;
        this.B = l3;
        this.f.a(l2, l3);
        int n2 = com.bykv.vk.openvk.component.video.a.e.a.a((long)l2, (long)l3);
        this.f.a(n2);
        try {
            if (this.z != null) {
                this.z.a(l2, l3);
            }
        }
        catch (Throwable throwable) {
            l.c((String)this.a, (String)"onProgressUpdate error: ", (Throwable)throwable);
        }
        if ((a2 = this.g.au()) != null && a2.a() != null) {
            a2.a().a(l2, l3, this.A);
        }
    }

    private void a(Context context) {
        PAGRelativeLayout pAGRelativeLayout = this.n ? new TTVideoPlayLayoutForLiveLayout(context) : new TTVideoDetailLayout(context);
        PAGRelativeLayout pAGRelativeLayout2 = pAGRelativeLayout;
        if (this.n) {
            e e2;
            this.f = e2 = new e(context, (ViewGroup)pAGRelativeLayout2, true, 17, this.g, (com.bykv.vk.openvk.component.video.api.d.c)this, this.w());
        } else {
            d d2 = new d(context, (ViewGroup)pAGRelativeLayout2, true, 17, this.g, (com.bykv.vk.openvk.component.video.api.d.c)this, false);
            this.f = d2;
        }
        this.f.a((com.bykv.vk.openvk.component.video.api.d.a)this);
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.renderview.b aF(c c2) {
        return c2.K();
    }

    static /* synthetic */ String aG(c c2) {
        return c2.a;
    }

    static /* synthetic */ String aH(c c2) {
        return c2.a;
    }

    static /* synthetic */ String aI(c c2) {
        return c2.a;
    }

    private boolean b(int n2, int n3) {
        if (n3 == 0) {
            this.a();
            this.p = true;
            if (this.f != null) {
                this.f.a(this.g, null, false);
            }
        }
        if (n3 != 4 && n3 != 0) {
            if (this.f != null) {
                this.f.a();
            }
            this.a();
            this.p = true;
            this.q = false;
            if (this.f != null) {
                return this.f.a(n2, this.g.K(), this.I);
            }
        } else if (n3 == 4) {
            this.p = false;
            if (this.f != null) {
                this.f.o();
            }
        }
        return true;
    }

    private void c(com.bykv.vk.openvk.component.video.api.c.c c2) {
        l.b((String)this.a, (String)"[video] playVideo has invoke !");
        c2.c(0);
        this.e.a(c2);
        this.D = System.currentTimeMillis();
        this.f.c(8);
        this.f.c(0);
        this.a(new Runnable(){

            public void run() {
                if (c.this.e == null) {
                    return;
                }
                c.this.D = System.currentTimeMillis();
                c.this.f.d(0);
                c.this.e.a(true, c.this.h, c.this.o);
            }
        });
        if (this.n) {
            this.r();
        }
    }

    private boolean c(int n2, int n3) {
        String string = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OnError - Error code: ");
        stringBuilder.append(n2);
        stringBuilder.append(" Extra code: ");
        stringBuilder.append(n3);
        l.b((String)string, (String)stringBuilder.toString());
        int n4 = 1;
        int n5 = n2 == -1010 || n2 == -1007 || n2 == -1004 || n2 == -110 || n2 == 100 || n2 == 200;
        if (n3 != n4 && n3 != 700 && n3 != 800) {
            n4 = n5;
        }
        return n4;
    }

    private void e(int n2) {
        WeakReference<a> weakReference;
        if (this.U == n2) {
            return;
        }
        this.U = n2;
        if (n2 != 4 && n2 != 0) {
            this.q = false;
        }
        if (!this.q && !this.o() && this.H) {
            this.b(2, n2);
        }
        if ((weakReference = this.L) != null && weakReference.get() != null) {
            ((a)this.L.get()).a(this.U);
        }
    }

    private void f(int n2) {
        this.e(n2);
        if (n2 == 4) {
            this.p = false;
        }
    }

    public void F() {
        if (this.V) {
            if (!this.u) {
                return;
            }
            this.V = false;
            v.a((v.a)this.T);
        }
    }

    public void G() {
        if (this.A != null) {
            this.A.a(13);
        }
    }

    public f a(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.g.at()) {
            if (this.A == null) {
                this.A = f.a();
            }
            this.A.a(view, this.g.au().n());
            if (list != null && list.size() > 0) {
                for (Pair pair : list) {
                    if (pair == null) continue;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = pair.second == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose)((Object)pair.second);
                    this.A.a((View)pair.first, friendlyObstructionPurpose);
                }
            }
            return this.A;
        }
        return null;
    }

    public void a(int n2, int n3) {
        if (n2 != 0) {
            if (n3 == 0) {
                return;
            }
            this.M = n2;
            this.N = n3;
            String string = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("width=");
            stringBuilder.append(n2);
            stringBuilder.append("height=");
            stringBuilder.append(n3);
            l.b((String)string, (String)stringBuilder.toString());
        }
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, View view) {
        if (this.e == null) {
            return;
        }
        if (this.e.f()) {
            this.a();
            this.f.b(true, false);
            this.f.f();
            return;
        }
        if (!this.e.g()) {
            if (this.f != null) {
                this.f.c(this.x);
            }
            this.d(this.h);
            if (this.f != null) {
                this.f.b(false, false);
                return;
            }
        } else {
            this.h(false);
            if (this.f != null) {
                this.f.b(false, false);
            }
        }
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.b b2, View view, boolean bl) {
        this.f(true ^ this.r);
        if (!(this.j instanceof Activity)) {
            l.b((String)this.a, (String)"context is not activity, not support this function.");
            return;
        }
        if (this.f != null) {
            this.f.b(this.x);
            this.f.c(false);
        }
        this.a(1);
        c.b b3 = this.y != null ? (c.b)this.y.get() : null;
        if (b3 != null) {
            b3.a(this.r);
        }
    }

    public void a(c.d d2) {
        this.K = new WeakReference((Object)d2);
    }

    public void a(PAGNativeAd pAGNativeAd) {
        if (this.n && this.f != null) {
            this.f.a(pAGNativeAd);
        }
    }

    public void a(final NativeVideoTsView.a a2) {
        if (this.n && this.f != null) {
            this.f.a(new NativeVideoTsView.a(){

                public void a(View view, int n2) {
                    NativeVideoTsView.a a22 = a2;
                    if (a22 != null) {
                        a22.a(view, n2);
                    }
                }
            });
        }
    }

    public void a(b b2) {
        this.P = b2;
    }

    public void a(a a2) {
        this.L = new WeakReference((Object)a2);
    }

    public void a(boolean bl, int n2) {
        if (this.n) {
            this.c(1);
        }
        if (!this.t && this.s.get()) {
            if (bl) {
                o.a a2 = new o.a();
                a2.a(this.e());
                a2.c(this.h());
                a2.b(this.f());
                a2.c(n2);
                a2.d(this.g());
                com.bytedance.sdk.openadsdk.b.d.a.a.a((com.bykv.vk.openvk.component.video.api.b.a)this.f, (o.a)a2, (g)this.O);
                this.t = false;
            } else {
                this.B();
            }
        }
        this.d();
        if (this.A != null) {
            this.A.d();
        }
    }

    public boolean a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (this.e != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", (Throwable)new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty((CharSequence)c2.m())) {
            l.e((String)this.a, (String)"[video] play video stop , because no video info");
            return false;
        }
        b b2 = this.P;
        if (b2 != null) {
            b2.a();
        }
        this.c(false);
        String string = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("url is ");
        stringBuilder.append(c2.m());
        l.b((String)string, (String)stringBuilder.toString());
        this.b(c2);
        this.C();
        if (this.A != null) {
            this.A.a(false, 0.0f);
        }
        if (!p.b((String)this.G) || this.h <= 0L) {
            this.h = c2.g();
        }
        if (c2.g() <= 0L) {
            this.t = false;
            this.s.set(false);
        } else {
            this.h = c2.g();
            this.i = Math.max((long)this.i, (long)this.h);
        }
        if (this.f != null) {
            this.f.a();
            if (this.R == 0) {
                this.f.g();
            }
            this.f.c(c2.e(), c2.f());
            this.f.c(this.x);
            this.f.a(c2.e(), c2.f());
        }
        if (this.e == null) {
            this.e = new com.bytedance.sdk.openadsdk.core.video.c.d();
            this.e.a(this.Q);
        }
        this.s();
        this.E = 0L;
        try {
            this.c(c2);
            return true;
        }
        catch (Exception exception) {
            String string2 = this.a;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("[video] invoke NativeVideoController#playVideo cause exception :");
            stringBuilder2.append((Object)exception);
            l.e((String)string2, (String)stringBuilder2.toString());
            return false;
        }
    }

    public void b() {
        if (this.f != null) {
            this.f.a();
        }
        if (this.f != null) {
            this.f.r();
        }
        this.I();
    }

    public void c() {
        this.a(true, 3);
    }

    public void d() {
        if (this.e != null) {
            this.e.l();
            this.e = null;
        }
        if (!this.J) {
            return;
        }
        if (!"embeded_ad".equals((Object)this.G)) {
            this.f.a(this.g, null, true);
        } else {
            this.f.t();
        }
        this.b.removeCallbacksAndMessages(null);
        this.k.clear();
        if (this.n) {
            this.F();
        }
    }

    public void d(int n2) {
        this.e(n2);
        if (n2 == 4) {
            this.p = false;
            this.b();
        }
    }

    public void g(boolean bl) {
        this.J = bl;
    }

    public void h(boolean bl) {
        if (this.f != null) {
            this.f.a();
        }
        if (this.f != null && bl) {
            this.f.r();
        }
        this.I();
    }

    public void r() {
        if (!this.V) {
            if (!this.u) {
                return;
            }
            Context context = o.a().getApplicationContext();
            this.V = true;
            v.a((v.a)this.T, (Context)context);
        }
    }

    public static interface a {
        public void a(int var1);

        public void f();
    }

}

