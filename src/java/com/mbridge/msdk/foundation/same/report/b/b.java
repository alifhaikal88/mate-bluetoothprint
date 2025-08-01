/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.util.Log
 *  com.mbridge.msdk.foundation.same.report.b.a
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.mbridge.msdk.foundation.same.report.b;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;

public class b
extends Thread {
    private static volatile b b;
    private int a = 5000;
    private final Handler c = new Handler(Looper.getMainLooper());
    private volatile a d;
    private com.mbridge.msdk.foundation.same.report.b.a e;

    private b() {
        super("AnrMonitor-Thread");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        if (b != null) return b;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (b != null) return b;
            b = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    public final b a(int n2, com.mbridge.msdk.foundation.same.report.b.a a2) {
        this.a = n2;
        this.e = a2;
        return this;
    }

    /*
     * Exception decompiling
     */
    public void run() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl3 : ALOAD_0 : trying to set 1 previously set to 0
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

    private final class a
    implements Runnable {
        private boolean b;
        private long c;
        private long d = SystemClock.uptimeMillis();

        private a() {
        }

        static /* synthetic */ boolean a(a a2) {
            return a2.b;
        }

        final void a() {
            this.b = false;
            this.c = SystemClock.uptimeMillis();
            b.this.c.postAtFrontOfQueue((Runnable)this);
        }

        final boolean b() {
            return !this.b || this.d - this.c >= (long)b.this.a;
            {
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void run() {
            b b2;
            b b3 = b2 = b.this;
            synchronized (b3) {
                Log.d((String)"ANRMonitorActivity", (String)"check task done");
                this.b = true;
                this.d = SystemClock.uptimeMillis();
                return;
            }
        }
    }

}

