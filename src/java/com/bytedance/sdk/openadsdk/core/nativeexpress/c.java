/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import java.util.ArrayList;
import java.util.List;

public class c {
    private static int b;
    private static volatile c c;
    private final List<DspHtmlWebView> a = new ArrayList();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (c != null) return c;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (c != null) return c;
            c = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return c;
        }
    }

    public void a(DspHtmlWebView dspHtmlWebView) {
        if (dspHtmlWebView != null) {
            this.b(dspHtmlWebView);
        }
    }

    public DspHtmlWebView b() {
        if (this.c() <= 0) {
            return null;
        }
        DspHtmlWebView dspHtmlWebView = (DspHtmlWebView)((Object)this.a.remove(0));
        if (dspHtmlWebView == null) {
            return null;
        }
        return dspHtmlWebView;
    }

    public void b(DspHtmlWebView dspHtmlWebView) {
        if (dspHtmlWebView != null) {
            if (this.a.size() >= b) {
                dspHtmlWebView.l();
                return;
            }
            if (!this.a.contains((Object)dspHtmlWebView)) {
                this.c(dspHtmlWebView);
                this.a.add((Object)dspHtmlWebView);
            }
        }
    }

    public int c() {
        return this.a.size();
    }

    /*
     * Exception decompiling
     */
    public void c(DspHtmlWebView var1) {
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
}

