/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.e
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.an
 *  com.mbridge.msdk.mbbanner.common.a.b
 *  com.mbridge.msdk.mbbanner.common.b.b
 *  com.mbridge.msdk.mbbanner.common.b.c
 *  com.mbridge.msdk.out.BannerSize
 *  com.mbridge.msdk.out.MBBannerView
 *  com.mbridge.msdk.out.MBridgeIds
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.mbbanner.a;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.mbbanner.common.c.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class a {
    private static String a = "BannerController";
    private String b;
    private String c;
    private MBridgeIds d;
    private boolean e;
    private int f;
    private MBBannerView g;
    private int h;
    private int i;
    private int j;
    private int k = -1;
    private BannerAdListener l;
    private CampaignUnit m;
    private c n;
    private f o;
    private com.mbridge.msdk.c.e p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private com.mbridge.msdk.mbbanner.common.b.c v = new com.mbridge.msdk.mbbanner.common.b.c(){

        public final void a() {
            if (a.this.l != null) {
                a.this.l.onClick(a.this.d);
            }
        }

        /*
         * Exception decompiling
         */
        public final void a(CampaignEx var1) {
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

        public final void a(String string) {
            a.this.a(string);
        }

        /*
         * Exception decompiling
         */
        public final void a(List<CampaignEx> var1) {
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

        public final void b() {
            if (a.this.l != null) {
                a.this.l.onLeaveApp(a.this.d);
            }
        }

        public final void c() {
            if (a.this.l != null) {
                a.this.l.showFullScreen(a.this.d);
                a.this.u = true;
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, a.this.c, a.this.b, null, null);
            }
        }

        public final void d() {
            if (a.this.l != null) {
                a.this.l.closeFullScreen(a.this.d);
                a.this.u = false;
                com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
                String string = a.this.c;
                String string2 = a.this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(a.this.i);
                stringBuilder.append("x");
                stringBuilder.append(a.this.h);
                a2.a(3, string, string2, new com.mbridge.msdk.mbbanner.common.a.b(stringBuilder.toString(), 1000 * a.this.j), a.this.w);
            }
        }

        /*
         * Exception decompiling
         */
        public final void e() {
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
    private com.mbridge.msdk.mbbanner.common.b.b w = new com.mbridge.msdk.mbbanner.common.b.b(){

        public final void a(String string, CampaignUnit campaignUnit, boolean bl) {
            a.this.m = campaignUnit;
        }

        public final void a(String string, e e2, boolean bl, CampaignEx campaignEx) {
            if (a.this.l != null) {
                BannerAdListener bannerAdListener = a.this.l;
                MBridgeIds mBridgeIds = a.this.d;
                String string2 = e2 != null ? e2.d() : "";
                bannerAdListener.onLoadFailed(mBridgeIds, string2);
            }
            a.this.c();
            try {
                q.a((Context)b.d().g(), (e)e2, (String)a.this.b, (boolean)bl, (CampaignEx)campaignEx);
            }
            catch (Exception exception) {}
        }

        /*
         * Exception decompiling
         */
        public final void a(String var1, boolean var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17.1 : ALOAD_0 : trying to set 1 previously set to 0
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

        public final void a(String string, boolean bl, CampaignEx campaignEx) {
            if (a.this.l != null) {
                a.this.l.onLoadFailed(a.this.d, "banner res load failed");
            }
            a.this.c();
            e e2 = new e(6, "banner res load failed");
            q.a((Context)b.d().g(), (e)e2, (String)a.this.b, (boolean)bl, (CampaignEx)campaignEx);
        }
    };

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String string, String string2) {
        this.g = mBBannerView;
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
        this.b = string2;
        this.c = string;
        this.d = new MBridgeIds(string, string2);
        String string3 = b.d().h();
        String string4 = b.d().j();
        if (this.p == null) {
            this.p = new com.mbridge.msdk.c.e();
        }
        this.p.a(b.d().g(), string3, string4, this.b);
        this.f();
    }

    /*
     * Exception decompiling
     */
    private void a(String var1) {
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

    private int b(int n2) {
        if (n2 > 0) {
            if (n2 < 10) {
                return 10;
            }
            if (n2 > 180) {
                n2 = 180;
            }
        }
        return n2;
    }

    static /* synthetic */ boolean b(a a2, boolean bl) {
        a2.t = bl;
        return bl;
    }

    private void f() {
        f f2;
        this.o = f2 = d.a().e(b.d().h(), this.b);
        if (f2 == null) {
            this.o = f.d((String)this.b);
        }
        if (this.k == -1) {
            this.j = this.b(this.o.c());
        }
        if (this.f == 0) {
            int n2;
            int n3 = this.o.d();
            if (n3 != (n2 = 1)) {
                n2 = 0;
            }
            this.e = n2;
            c c2 = this.n;
            if (c2 != null) {
                c2.a((boolean)n2);
            }
        }
    }

    private void g() {
        if (!this.s) {
            if (!this.t) {
                return;
            }
            try {
                m.a().a("2000129", this.d, (Map)new HashMap());
            }
            catch (Exception exception) {}
            MBBannerView mBBannerView = this.g;
            if (this.m != null) {
                if (this.n == null) {
                    c c2;
                    this.n = c2 = new c(mBBannerView, this.v, this.c, this.b, this.e, this.o);
                }
                this.n.b(this.q);
                this.n.c(this.r);
                this.n.a(this.e, this.f);
                this.n.a(this.m);
            } else {
                this.a("banner show failed because campain is exception");
            }
            this.t = false;
        }
    }

    private void h() {
        MBBannerView mBBannerView = this.g;
        if (mBBannerView != null) {
            if (this.q && this.r && !this.u && !an.a((View)mBBannerView, (int)1)) {
                com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
                String string = this.c;
                String string2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.i);
                stringBuilder.append("x");
                stringBuilder.append(this.h);
                a2.a(3, string, string2, new com.mbridge.msdk.mbbanner.common.a.b(stringBuilder.toString(), 1000 * this.j), this.w);
            } else {
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, this.c, this.b, null, null);
            }
            if (!this.q) {
                com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.c, this.b, null, null);
                com.mbridge.msdk.mbbanner.common.c.a.a().a(this.b);
            }
        }
    }

    static /* synthetic */ CampaignUnit i(a a2) {
        return a2.m;
    }

    private void i() {
        this.h();
        c c2 = this.n;
        if (c2 != null) {
            c2.b(this.q);
            this.n.c(this.r);
        }
    }

    static /* synthetic */ MBBannerView j(a a2) {
        return a2.g;
    }

    static /* synthetic */ void k(a a2) {
        a2.g();
    }

    public final String a() {
        CampaignUnit campaignUnit = this.m;
        if (campaignUnit != null && campaignUnit.getRequestId() != null) {
            return this.m.getRequestId();
        }
        return "";
    }

    public final void a(int n2) {
        int n3;
        this.k = n3 = this.b(n2);
        this.j = n3;
    }

    public final void a(int n2, int n3, int n4, int n5) {
        c c2 = this.n;
        if (c2 != null) {
            c2.a(n2, n3, n4, n5);
        }
    }

    public final void a(BannerAdListener bannerAdListener) {
        this.l = bannerAdListener;
    }

    public final void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21.1 : ILOAD : trying to set 1 previously set to 0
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

    public final void a(boolean bl) {
        this.e = bl;
        int n2 = bl ? 1 : 2;
        this.f = n2;
    }

    public final void b() {
        this.s = true;
        if (this.l != null) {
            this.l = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.g != null) {
            this.g = null;
        }
        com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.c, this.b, null, null);
        com.mbridge.msdk.mbbanner.common.c.a.a().a(this.b);
        com.mbridge.msdk.mbbanner.common.c.a.a().b();
        c c2 = this.n;
        if (c2 != null) {
            c2.a();
        }
    }

    public final void b(boolean bl) {
        this.q = bl;
        this.i();
        this.g();
    }

    public final void c() {
        if (this.s) {
            return;
        }
        this.h();
        this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.i);
        stringBuilder.append("x");
        stringBuilder.append(this.h);
        com.mbridge.msdk.mbbanner.common.a.b b2 = new com.mbridge.msdk.mbbanner.common.a.b(stringBuilder.toString(), 1000 * this.j);
        b2.b(this.c);
        b2.a(true);
        com.mbridge.msdk.mbbanner.common.c.a.a().b(this.c, this.b, b2, this.w);
    }

    public final void c(boolean bl) {
        this.r = bl;
        this.i();
    }

    public final void d() {
        com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
        String string = this.c;
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.i);
        stringBuilder.append("x");
        stringBuilder.append(this.h);
        a2.a(4, string, string2, new com.mbridge.msdk.mbbanner.common.a.b(stringBuilder.toString(), 1000 * this.j), this.w);
    }

    public final void e() {
        com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
        String string = this.c;
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.i);
        stringBuilder.append("x");
        stringBuilder.append(this.h);
        a2.a(3, string, string2, new com.mbridge.msdk.mbbanner.common.a.b(stringBuilder.toString(), 1000 * this.j), this.w);
    }

}

