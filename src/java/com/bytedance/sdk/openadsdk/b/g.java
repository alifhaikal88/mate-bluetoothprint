/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import org.json.JSONObject;

public class g {
    private long a;
    private long b;
    private long c;
    private long d;
    private long e;

    /*
     * Exception decompiling
     */
    public JSONObject a(JSONObject var1) {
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

    public void a(long l2) {
        if (this.a <= 0L) {
            this.a = l2;
        }
    }

    public void a(long l2, float f2) {
        double d2;
        if (f2 > 0.0f) {
            this.a(l2);
        }
        if ((d2 = (double)f2) >= 0.25) {
            this.a(l2);
            this.b(l2);
        }
        if (d2 >= 0.5) {
            this.a(l2);
            this.b(l2);
            this.c(l2);
        }
        if (d2 >= 0.75) {
            this.a(l2);
            this.b(l2);
            this.c(l2);
            this.d(l2);
        }
        if (f2 >= 1.0f) {
            this.a(l2);
            this.b(l2);
            this.c(l2);
            this.d(l2);
            this.e(l2);
        }
    }

    public boolean a() {
        return this.a > 0L;
    }

    public JSONObject b() {
        return this.a(null);
    }

    public void b(long l2) {
        if (this.b <= 0L) {
            this.b = l2;
        }
    }

    public void c(long l2) {
        if (this.c <= 0L) {
            this.c = l2;
        }
    }

    public void d(long l2) {
        if (this.d <= 0L) {
            this.d = l2;
        }
    }

    public void e(long l2) {
        if (this.e <= 0L) {
            this.e = l2;
        }
    }
}

