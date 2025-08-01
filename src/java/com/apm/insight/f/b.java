/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.apm.insight.CrashType
 *  com.apm.insight.entity.a
 *  com.apm.insight.entity.b
 *  com.apm.insight.entity.c
 *  com.apm.insight.k.g
 *  com.apm.insight.l.q
 *  com.apm.insight.l.v
 *  com.apm.insight.runtime.a.f
 *  com.apm.insight.runtime.p
 *  com.apm.insight.runtime.u
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.apm.insight.f;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.a;
import com.apm.insight.entity.c;
import com.apm.insight.k.g;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.u;
import java.util.Map;

public final class b {
    private static String a(StackTraceElement[] arrstackTraceElement, int n) {
        if (arrstackTraceElement != null && arrstackTraceElement.length > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            while (n < arrstackTraceElement.length) {
                v.a((StackTraceElement)arrstackTraceElement[n], (StringBuilder)stringBuilder);
                ++n;
            }
            return stringBuilder.toString();
        }
        return null;
    }

    public static void a(final Object object, final Throwable throwable, final String string, final boolean bl, final Map<String, String> map, final String string2, final String string3) {
        try {
            u u2 = p.b();
            Runnable runnable = new Runnable(){

                public void run() {
                    b.c(object, throwable, string, bl, (Map<String, String>)map, string2, string3);
                }
            };
            u2.a(runnable);
        }
        catch (Throwable throwable2) {}
    }

    public static void a(Throwable throwable, String string, boolean bl) {
        b.a(throwable, string, bl, "core_exception_monitor");
    }

    public static void a(Throwable throwable, String string, boolean bl, String string2) {
        b.a(throwable, string, bl, null, string2);
    }

    public static void a(final Throwable throwable, final String string, final boolean bl, final Map<String, String> map, final String string2) {
        try {
            u u2 = p.b();
            Runnable runnable = new Runnable(){

                public void run() {
                    b.b(null, throwable, string, bl, (Map<String, String>)map, string2);
                }
            };
            u2.a(runnable);
        }
        catch (Throwable throwable2) {}
    }

    /*
     * Exception decompiling
     */
    private static void a(Map<String, String> var0, c var1) {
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

    public static void a(final StackTraceElement[] arrstackTraceElement, final int n, final String string, final String string2, final Map<String, String> map) {
        try {
            u u2 = p.b();
            Runnable runnable = new Runnable(){

                public void run() {
                    b.b(arrstackTraceElement, n, string, string2, "core_exception_monitor", (Map<String, String>)map);
                }
            };
            u2.a(runnable);
        }
        catch (Throwable throwable) {}
    }

    private static void b(Object object, Throwable throwable, String string, boolean bl, Map<String, String> map, String string2) {
        b.c(object, throwable, string, bl, map, "EnsureNotReachHere", string2);
    }

    private static void b(StackTraceElement[] arrstackTraceElement, int n, String string, String string2, String string3, Map<String, String> map) {
        if (arrstackTraceElement != null) {
            StackTraceElement stackTraceElement;
            block6 : {
                if (arrstackTraceElement.length <= n + 1) {
                    return;
                }
                stackTraceElement = arrstackTraceElement[n];
                if (stackTraceElement != null) break block6;
                return;
            }
            try {
                String string4 = b.a(arrstackTraceElement, n);
                if (TextUtils.isEmpty((CharSequence)string4)) {
                    return;
                }
                c c2 = c.a((StackTraceElement)stackTraceElement, (String)string4, (String)string, (String)Thread.currentThread().getName(), (boolean)true, (String)string2, (String)string3);
                b.a(map, c2);
                f.a().a(CrashType.ENSURE, (a)c2);
                g.a((c)c2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[report] ");
                stringBuilder.append(string);
                q.b((Object)stringBuilder.toString());
                return;
            }
            catch (Throwable throwable) {
                q.b((Throwable)throwable);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void c(Object object, Throwable throwable, String string, boolean bl, Map<String, String> map, String string2, String string3) {
        if (throwable == null) {
            return;
        }
        try {
            StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
            StackTraceElement stackTraceElement = arrstackTraceElement[0];
            if (stackTraceElement == null) {
                return;
            }
            String string4 = v.a((Throwable)throwable);
            if (TextUtils.isEmpty((CharSequence)string4)) {
                return;
            }
            c c2 = c.a((StackTraceElement)stackTraceElement, (String)string4, (String)string, (String)Thread.currentThread().getName(), (boolean)bl, (String)string2, (String)string3);
            if (object != null) {
                c2.a("exception_line_num", (Object)com.apm.insight.entity.b.a((Object)object, (Throwable)throwable, (StackTraceElement[])arrstackTraceElement));
            }
            b.a(map, c2);
            f.a().a(CrashType.ENSURE, (a)c2);
            g.a((Object)object, (c)c2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[reportException] ");
            stringBuilder.append(string);
            q.b((Object)stringBuilder.toString());
            return;
        }
        catch (Throwable throwable2) {
            q.b((Throwable)throwable2);
            return;
        }
    }

}

