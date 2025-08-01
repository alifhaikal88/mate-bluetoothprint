/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.n.a.b;
import com.bytedance.sdk.openadsdk.n.a.e;

public class g {
    private static a a;
    private static HandlerThread b;

    public static void a() {
    }

    public static void a(b b2) {
        if (b2 == null) {
            return;
        }
        g.b();
        a a2 = a;
        if (a2 != null) {
            a2.a(b2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void b() {
        HandlerThread handlerThread;
        if (a != null) {
            return;
        }
        try {
            HandlerThread handlerThread2 = b;
            if (handlerThread2 != null) {
                if (handlerThread2.isAlive()) return;
            }
            Class<g> class_ = g.class;
            // MONITORENTER : com.bytedance.sdk.openadsdk.n.a.g.class
            handlerThread = b;
        }
        catch (Throwable throwable) {
            l.e("MRC", throwable.getMessage());
        }
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread3;
            b = handlerThread3 = new HandlerThread("csj_MRC");
            handlerThread3.start();
            a = new a(b.getLooper());
        }
        // MONITOREXIT : class_
        return;
    }

    /*
     * Exception decompiling
     */
    public static void b(b var0) {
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

    private static class a
    extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void a(b b2) {
            if (b2 == null) {
                return;
            }
            int n2 = b2.k();
            if (!this.hasMessages(n2)) {
                Message message = Message.obtain();
                message.what = n2;
                message.obj = b2;
                this.sendMessageDelayed(message, (long)b2.f());
            }
        }

        public void handleMessage(Message message) {
            b b2;
            block8 : {
                block7 : {
                    int n2;
                    block6 : {
                        b2 = (b)message.obj;
                        if (b2 == null) {
                            return;
                        }
                        n2 = b2.b();
                        if (n2 != 1) break block6;
                        b2.g();
                        break block7;
                    }
                    if (n2 != 2) break block8;
                    b2.h();
                }
                if (b2.i()) {
                    e.b(b2.k());
                    return;
                }
                if (b2.l()) {
                    this.a(b2);
                }
                return;
            }
            e.b(b2.k());
        }
    }

}

