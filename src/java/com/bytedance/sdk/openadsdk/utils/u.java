/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  com.bytedance.sdk.component.g.h
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class u {
    private static String a;
    private static String b;
    private static String c;
    private static volatile boolean d = true;

    public static String a() {
        a.a();
        return a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b() {
        try {
            a.a();
            boolean bl = d;
            if (!bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getMCC");
                String string = d ? "Have SIM card" : "No SIM card, MCC returns null";
                stringBuilder.append(string);
                l.e("MCC", stringBuilder.toString());
                return null;
            }
            Configuration configuration = o.a().getResources().getConfiguration();
            String string = configuration.mcc != 0 ? String.valueOf((int)configuration.mcc) : b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("config=");
            stringBuilder.append(configuration.mcc);
            stringBuilder.append(",sMCC=");
            stringBuilder.append(b);
            l.e("MCC", stringBuilder.toString());
            return string;
        }
        catch (Throwable throwable) {
            l.e("SimUtils", throwable.getMessage());
            return null;
        }
    }

    public static String c() {
        a.a();
        return c;
    }

    /*
     * Exception decompiling
     */
    private static void e() {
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

    public static class a
    extends h {
        public static AtomicBoolean a = new AtomicBoolean(false);
        private static final AtomicLong b = new AtomicLong(0L);

        public a(String string, int n2) {
            super(string, n2);
        }

        public static void a() {
            if (!a.get()) {
                AtomicLong atomicLong;
                long l2 = System.currentTimeMillis();
                if (l2 - (atomicLong = b).get() < 600000L) {
                    return;
                }
                atomicLong.set(l2);
                aa.b(new a("UpdateSimStatusTask", 5));
            }
        }

        public void run() {
            a.set(true);
            u.e();
            a.set(false);
        }
    }

}

