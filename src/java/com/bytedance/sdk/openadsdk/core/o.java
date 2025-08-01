/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.view.ViewConfiguration
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.core.p
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.a.d;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.q;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.j.c.b;
import java.lang.reflect.Method;

public class o {
    private static volatile Context a;
    private static volatile p<com.bytedance.sdk.openadsdk.b.a> b;
    private static int c = -1;

    public static Context a() {
        if (a == null) {
            o.a(null);
        }
        return a;
    }

    /*
     * Exception decompiling
     */
    public static void a(Context var0) {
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

    public static int b() {
        Context context;
        if (c < 0 && (context = o.a()) != null) {
            c = ViewConfiguration.get((Context)context).getScaledTouchSlop();
        }
        return c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static p<com.bytedance.sdk.openadsdk.b.a> c() {
        if (b != null) return b;
        Class<o> class_ = o.class;
        synchronized (o.class) {
            if (b != null) return b;
            b = new q(a);
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    public static e d() {
        return com.bytedance.sdk.openadsdk.core.settings.o.ai();
    }

    public static com.bytedance.sdk.openadsdk.j.c.a e() {
        if (!k.a()) {
            return b.a();
        }
        return d.a();
    }

    private static class a {
        private static volatile Application a;

        static {
            try {
                Object object = a.b();
                a = (Application)object.getClass().getMethod("getApplication", new Class[0]).invoke(object, new Object[0]);
                l.e("MyApplication", "application get success");
            }
            catch (Throwable throwable) {
                l.c("MyApplication", "application get failed", throwable);
            }
        }

        public static Application a() {
            return a;
        }

        private static Object b() {
            try {
                Method method = Class.forName((String)"android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                Object object = method.invoke(null, new Object[0]);
                return object;
            }
            catch (Throwable throwable) {
                l.c("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", throwable);
                return null;
            }
        }
    }

}

