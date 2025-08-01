/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.tools.ac
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.HashMap
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.same.e;

import android.content.Context;
import com.mbridge.msdk.foundation.same.e.a;
import com.mbridge.msdk.foundation.same.e.c;
import com.mbridge.msdk.foundation.tools.ac;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class b {
    ThreadPoolExecutor a;
    HashMap<Long, a> b;
    WeakReference<Context> c;

    public b(Context context) {
        if (ac.a().a("c_t_l_t_p", true)) {
            this.a = c.a();
        } else {
            if (ac.a().a("c_t_p_t_l", true)) {
                ThreadPoolExecutor threadPoolExecutor;
                int n2 = 1 + 2 * Runtime.getRuntime().availableProcessors();
                this.a = threadPoolExecutor = new ThreadPoolExecutor(n2, n2, 15L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
            } else {
                ThreadPoolExecutor threadPoolExecutor;
                this.a = threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
            }
            this.a.allowCoreThreadTimeOut(true);
        }
        this.b = new HashMap();
        this.c = new WeakReference((Object)context);
    }

    public b(Context context, int n2) {
        if (ac.a().a("c_t_l_t_p", true)) {
            this.a = c.a();
        } else {
            ThreadPoolExecutor threadPoolExecutor;
            ThreadPoolExecutor threadPoolExecutor2;
            this.a = n2 == 0 ? (threadPoolExecutor2 = new ThreadPoolExecutor(1, 5, 15L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy())) : (threadPoolExecutor = new ThreadPoolExecutor(n2, 1 + n2 * 2, 15L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy()));
            this.a.allowCoreThreadTimeOut(true);
        }
        this.b = new HashMap();
        this.c = new WeakReference((Object)context);
    }

    private void b(final a a2, final a.b b2) {
        b b3 = this;
        synchronized (b3) {
            this.b.put((Object)a.b, (Object)a2);
            a2.d = new a.b(){

                @Override
                public final void a(a.a a22) {
                    if (a22 == a.a.d) {
                        b.this.b.remove((Object)a.b);
                    } else if (a22 == a.a.e) {
                        b.this.b.remove((Object)a.b);
                    } else if (a22 == a.a.b && (Context)b.this.c.get() == null) {
                        b.this.a();
                    }
                    a.b b22 = b2;
                    if (b22 != null) {
                        b22.a(a22);
                    }
                }
            };
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public final void a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29.1 : ALOAD_3 : trying to set 1 previously set to 0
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

    public final void a(a a2) {
        this.b(a2, null);
        this.a.execute((Runnable)a2);
    }

    public final void a(a a2, a.b b2) {
        this.b(a2, b2);
        this.a.execute((Runnable)a2);
    }

}

