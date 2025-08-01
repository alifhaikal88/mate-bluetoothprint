/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.f.b;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.k.c;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class d {
    private static volatile d a;
    private final Context b;
    private final m c;
    private final Map<q, Long> d = Collections.synchronizedMap((Map)new HashMap());

    private d(Context context) {
        Context context2 = context == null ? o.a() : context.getApplicationContext();
        this.b = context2;
        this.c = new m("sp_full_screen_video");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a(Context context) {
        if (a != null) return a;
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (a != null) return a;
            a = new d(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    private File a(String string, int n2) {
        return new File(CacheDirFactory.getICacheDir((int)n2).a(), string);
    }

    private void a(boolean bl, q q2, long l2, String string) {
        Long l3 = (Long)this.d.remove((Object)q2);
        long l4 = l3 == null ? 0L : SystemClock.elapsedRealtime() - l3;
        String string2 = bl ? "load_video_success" : "load_video_error";
        String string3 = !bl && string != null ? string : null;
        com.bytedance.sdk.openadsdk.b.c.b(q2, "fullscreen_interstitial_ad", string2, ac.a(bl, q2, l4, l2, string3));
    }

    private boolean b(q q2) {
        if (q2 != null) {
            if (t.k(q2)) {
                return true;
            }
            com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
            if (b2 != null) {
                if (Build.VERSION.SDK_INT < 23) {
                    return true ^ TextUtils.isEmpty((CharSequence)this.a(b2.k(), b2.n(), q2.aK()));
                }
                return true;
            }
        }
        return false;
    }

    public String a(q q2) {
        if (q2 != null && q2.K() != null && !TextUtils.isEmpty((CharSequence)q2.K().k())) {
            return this.a(q2.K().k(), q2.K().n(), q2.aK());
        }
        return null;
    }

    public String a(String string, String string2, int n2) {
        File file;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = e.a(string);
        }
        if ((file = this.a(string2, n2)) != null && file.exists() && file.isFile() && file.length() > 0L) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public void a() {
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
    public void a(AdSlot var1, com.bytedance.sdk.openadsdk.core.model.a var2) {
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

    public void a(final q q2, final a<Object> a2) {
        this.d.put((Object)q2, (Object)SystemClock.elapsedRealtime());
        if (q2.K() != null && !TextUtils.isEmpty((CharSequence)q2.K().k())) {
            String string = q2.K().k();
            File file = this.a(q2.K().n(), q2.aK());
            com.bytedance.sdk.component.f.b.a a3 = c.a().b().d();
            a3.a(string);
            a3.a(file.getParent(), file.getName());
            a3.a(new com.bytedance.sdk.component.f.a.a(){

                public void a(com.bytedance.sdk.component.f.b.c c2, b b2) {
                    if (b2.f() && b2.e() != null && b2.e().exists()) {
                        a a22 = a2;
                        if (a22 != null) {
                            a22.a(true, null);
                        }
                        l.c("FullScreenVideoCache", "onResponse: FullScreenVideo preload success ");
                        d.this.a(true, q2, b2.a(), b2.b());
                        return;
                    }
                    a a3 = a2;
                    if (a3 != null) {
                        a3.a(false, null);
                    }
                    l.c("FullScreenVideoCache", "onResponse: FullScreenVideo preload Fail ");
                    d.this.a(false, q2, b2.a(), b2.b());
                }

                public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                    a a22 = a2;
                    if (a22 != null) {
                        a22.a(false, null);
                    }
                    l.c("FullScreenVideoCache", "onFailure: FullScreenVideo preload fail ");
                    d.this.a(false, q2, -2L, iOException.getMessage());
                }
            });
            return;
        }
        if (a2 != null) {
            a2.a(false, null);
        }
        this.a(false, q2, -1L, null);
    }

    public void a(String string) {
        this.c.d(string);
    }

    /*
     * Exception decompiling
     */
    public com.bytedance.sdk.openadsdk.core.model.a b(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    static interface a<T> {
        public void a(boolean var1, T var2);
    }

}

