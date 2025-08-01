/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
 *  com.bytedance.sdk.openadsdk.common.b
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.c
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.model.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

public class e {
    private static final Set<e> j = Collections.synchronizedSet((Set)new HashSet());
    private AdSlot a;
    private final p b = o.c();
    private final Context c;
    private PAGBannerAdLoadListener d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private List<q> f;
    private List<q> g;
    private a h;
    private int i = 5;
    private final ScheduledFuture<?> k = null;
    private ScheduledFuture<?> l = null;
    private ScheduledFuture<?> m = null;
    private final ab n = ab.b();

    private e(Context context) {
        this.c = context != null ? context.getApplicationContext() : o.a();
        j.add((Object)this);
    }

    private PAGBannerAd a(q q2) {
        if (this.i == 1) {
            if (q2.K() != null) {
                return new com.bytedance.sdk.openadsdk.core.bannerexpress.c(this.c, q2, this.a);
            }
            return new com.bytedance.sdk.openadsdk.core.bannerexpress.a(this.c, q2, this.a);
        }
        return null;
    }

    public static e a(Context context) {
        return new e(context);
    }

    private void a() {
        List<q> list;
        List<q> list2 = this.f;
        if (list2 != null) {
            list2.clear();
        }
        if ((list = this.g) != null) {
            list.clear();
        }
        this.a(true);
        this.b(true);
        this.c(true);
        this.b();
    }

    private void a(int n2) {
        List<q> list = this.f;
        String string = list != null && list.size() > 0 ? ((q)this.f.get(0)).bc() : "";
        Object t2 = ((com.bytedance.sdk.openadsdk.j.a.b)com.bytedance.sdk.openadsdk.j.a.b.b().a(this.i).c(this.a.getCodeId())).e(string);
        ((com.bytedance.sdk.openadsdk.j.a.b)((com.bytedance.sdk.openadsdk.j.a.b)t2).b(n2)).f(g.a((int)n2));
        com.bytedance.sdk.openadsdk.j.b.a().a(t2);
    }

    private void a(int n2, String string) {
        if (this.e.getAndSet(false)) {
            a a2;
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.d;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(n2, string);
            }
            if ((a2 = this.h) != null) {
                a2.a();
            }
            this.a();
        }
    }

    private void a(AdSlot adSlot) {
        List<q> list = this.f;
        if (list == null) {
            return;
        }
        for (q q2 : list) {
            if (!q.c(q2) || q2.K() == null || q2.K().k() == null) continue;
            int n2 = q2.aZ();
            if (!o.d().e(String.valueOf((int)n2)) || !o.d().X()) continue;
            com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(CacheDirFactory.getICacheDir((int)q2.aK()).c(), q2);
            b2.a("material_meta", q2);
            b2.a("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.video.d.a.a(b2, null);
        }
    }

    private void a(final AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b b2) {
        if (adSlot == null) {
            return;
        }
        s s2 = new s();
        s2.f = 2;
        this.b.a(adSlot, s2, this.i, new p.a(){

            public void a(int n2, String string) {
                e.this.a(n2, string);
            }

            public void a(com.bytedance.sdk.openadsdk.core.model.a a2, b b2) {
                if (a2.c() != null && !a2.c().isEmpty()) {
                    e.this.f = a2.c();
                    e.this.g = a2.c();
                    e.this.a(adSlot);
                    e e2 = e.this;
                    e2.a(e2.n);
                    return;
                }
                e.this.a(-3, g.a((int)-3));
                b2.a(-3);
                b.a(b2);
            }
        });
    }

    private void a(final ab ab2) {
        if (this.e.getAndSet(false)) {
            aa.a((Runnable)new Runnable(){

                public void run() {
                    if (e.this.g != null && e.this.g.size() > 0) {
                        e.this.b(ab2);
                        if (e.this.h != null) {
                            e.this.h.a((List<q>)e.this.g);
                        }
                    } else if (e.this.h != null) {
                        e.this.h.a();
                    }
                    e.this.a();
                }
            });
        }
    }

    /*
     * Exception decompiling
     */
    private void a(boolean var1) {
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

    private void b() {
        j.remove((Object)this);
    }

    private void b(ab ab2) {
        if (this.d != null) {
            PAGBannerAd pAGBannerAd = null;
            Iterator iterator = this.g.iterator();
            while (iterator.hasNext() && (pAGBannerAd = this.a((q)iterator.next())) == null) {
            }
            if (pAGBannerAd != null) {
                if (!TextUtils.isEmpty((CharSequence)this.a.getBidAdm())) {
                    long l2 = this.n.c();
                    c.c((q)this.g.get(0), ac.c(this.i), l2);
                } else {
                    c.b((q)this.g.get(0), ac.c(this.a.getDurationSlotType()), ab2);
                }
                this.d.onAdLoaded((Object)pAGBannerAd);
                return;
            }
            this.d.onError(103, g.a((int)103));
            this.a(103);
        }
    }

    /*
     * Exception decompiling
     */
    private void b(boolean var1) {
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

    /*
     * Exception decompiling
     */
    private void c(boolean var1) {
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

    public void a(AdSlot adSlot, int n2, com.bytedance.sdk.openadsdk.common.b b2, int n3) {
        this.a(adSlot, n2, b2, null, n3);
    }

    public void a(AdSlot adSlot, int n2, com.bytedance.sdk.openadsdk.common.b b2, a a2, int n3) {
        this.n.d();
        if (this.e.get()) {
            l.e("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.i = n2;
        this.e.set(true);
        this.a = adSlot;
        if (b2 instanceof PAGBannerAdLoadListener) {
            this.d = (PAGBannerAdLoadListener)b2;
        }
        this.h = a2;
        this.a(adSlot, b2);
    }

    public static interface a {
        public void a();

        public void a(List<q> var1);
    }

}

