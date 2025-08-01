/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.IllegalArgumentException
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.a;

import com.bytedance.sdk.openadsdk.a.a;
import java.io.File;
import java.util.List;

public class b
extends a {
    private int a = 15;
    private int b = 3;
    private volatile boolean c;

    public b(int n2, int n3) {
        if (n2 > 0) {
            this.a = n2;
            this.b = n3;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    public b(int n2, int n3, boolean bl) {
        if (n2 > 0) {
            this.a = n2;
            this.b = n3;
            this.c = bl;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void c(List<File> list) {
        int n2;
        long l2 = this.b(list);
        if (!this.a(l2, n2 = list.size())) {
            for (File file : list) {
                long l3 = file.length();
                if (file.delete()) {
                    --n2;
                    l2 -= l3;
                }
                if (!this.a(file, l2, n2)) continue;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private void d(List<File> var1) {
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
    protected void a(List<File> list) {
        if (this.c) {
            this.d(list);
            this.c = false;
            return;
        }
        this.c(list);
    }

    @Override
    protected boolean a(long l2, int n2) {
        return n2 <= this.a;
    }

    @Override
    protected boolean a(File file, long l2, int n2) {
        return n2 <= this.b;
    }
}

