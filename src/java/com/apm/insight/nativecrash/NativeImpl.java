/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.apm.insight.b.b
 *  com.apm.insight.b.d
 *  com.apm.insight.b.f
 *  com.apm.insight.b.g
 *  com.apm.insight.c
 *  com.apm.insight.h.b
 *  com.apm.insight.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.u
 *  com.apm.insight.l.x
 *  com.apm.insight.nativecrash.b
 *  java.io.File
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.apm.insight.nativecrash;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.apm.insight.b.d;
import com.apm.insight.b.f;
import com.apm.insight.b.g;
import com.apm.insight.c;
import com.apm.insight.i;
import com.apm.insight.l.o;
import com.apm.insight.l.u;
import com.apm.insight.l.x;
import com.apm.insight.nativecrash.b;
import java.io.File;

public class NativeImpl {
    private static volatile boolean a = false;
    private static volatile boolean b = false;
    private static boolean c = true;

    /*
     * Exception decompiling
     */
    public static int a(int var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13.1 : ICONST_M1 : trying to set 0 previously set to 1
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

    public static String a(String string2) {
        if (!a) {
            return null;
        }
        return NativeImpl.doGetCrashHeader(string2);
    }

    /*
     * Exception decompiling
     */
    public static void a(int var0, String var1) {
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

    public static void a(long l2) {
    }

    public static void a(File file) {
        if (!a) {
            return;
        }
        String string2 = o.c((File)file).getAbsolutePath();
        String string3 = o.d((File)file).getAbsolutePath();
        NativeImpl.doRebuildTombstone(string2, o.b((File)file).getAbsolutePath(), string3);
    }

    public static void a(String string2, String string3, String string4) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doDumpLogcat(string2, string3, string4);
        }
        catch (Throwable throwable) {}
    }

    public static void a(boolean bl) {
        c = bl;
        if (!a) {
            return;
        }
        NativeImpl.doSetResendSigQuit((int)bl);
    }

    public static boolean a() {
        if (b) {
            return a;
        }
        b = true;
        if (!a) {
            a = u.a((String)"apminsighta");
        }
        return a;
    }

    public static boolean a(Context context) {
        boolean bl = NativeImpl.a();
        if (bl) {
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(o.j((Context)context));
            stringBuilder.append("/apminsight");
            String string3 = stringBuilder.toString();
            if (new File(context.getApplicationInfo().nativeLibraryDir, "libapminsightb.so").exists()) {
                string2 = context.getApplicationInfo().nativeLibraryDir;
            } else {
                string2 = com.apm.insight.h.b.a();
                com.apm.insight.h.b.b((String)"apminsightb");
            }
            String string4 = i.f();
            int n2 = i.l();
            NativeImpl.doStart(Build.VERSION.SDK_INT, string2, string3, string4, n2);
        }
        return bl;
    }

    public static int b() {
        if (!a) {
            return -1;
        }
        return NativeImpl.doCreateCallbackThread();
    }

    public static void b(int n2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doCloseFile(n2);
        }
        catch (Throwable throwable) {}
    }

    public static void b(long l2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doSetAlogFlushAddr(l2);
        }
        catch (Throwable throwable) {}
    }

    public static void b(String string2) {
        if (!a) {
            return;
        }
        NativeImpl.doDumpHprof(string2);
    }

    /*
     * Exception decompiling
     */
    public static int c(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14.1 : ICONST_M1 : trying to set 0 previously set to 1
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

    public static long c(int n2) {
        if (!a) {
            return 0L;
        }
        return NativeImpl.doGetThreadCpuTime(n2);
    }

    public static void c() {
    }

    public static void c(long l2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doSetAlogLogDirAddr(l2);
        }
        catch (Throwable throwable) {}
    }

    public static void d(String string2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doDumpMemInfo(string2);
        }
        catch (Throwable throwable) {}
    }

    public static boolean d() {
        if (!a) {
            return false;
        }
        try {
            boolean bl = NativeImpl.doCheckNativeCrash();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static native boolean doCheckNativeCrash();

    private static native void doCloseFile(int var0);

    private static native int doCreateCallbackThread();

    private static native void doDump(String var0);

    private static native void doDumpFds(String var0);

    private static native void doDumpHprof(String var0);

    private static native void doDumpLogcat(String var0, String var1, String var2);

    private static native void doDumpMaps(String var0);

    private static native void doDumpMemInfo(String var0);

    private static native void doDumpThreads(String var0);

    private static native long doGetAppCpuTime();

    private static native long doGetChildCpuTime();

    private static native String doGetCrashHeader(String var0);

    private static native long doGetDeviceCpuTime();

    private static native int doGetFDCount();

    private static native String[] doGetFdDump(int var0, int var1, int[] var2, String[] var3);

    private static native long doGetFreeMemory();

    private static native long doGetThreadCpuTime(int var0);

    private static native int doGetThreadsCount();

    private static native long doGetTotalMemory();

    private static native long doGetVMSize();

    private static native void doInitThreadDump();

    private static native int doLock(String var0, int var1);

    private static native int doOpenFile(String var0);

    private static native void doRebuildTombstone(String var0, String var1, String var2);

    private static native void doSetAlogConfigPath(String var0);

    private static native void doSetAlogFlushAddr(long var0);

    private static native void doSetAlogLogDirAddr(long var0);

    private static native void doSetResendSigQuit(int var0);

    private static native void doSetUploadEnd();

    private static native void doSignalMainThread();

    private static native int doStart(int var0, String var1, String var2, String var3, int var4);

    private static native void doStartAnrMonitor(int var0);

    private static native void doWriteFile(int var0, String var1, int var2);

    public static void e(String string2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doDumpFds(string2);
        }
        catch (Throwable throwable) {}
    }

    public static boolean e() {
        if (!a) {
            return false;
        }
        try {
            boolean bl = NativeImpl.is64Bit();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void f() {
        x.a((Runnable)new Runnable(){

            public void run() {
                try {
                    NativeImpl.l();
                    return;
                }
                catch (Throwable throwable) {
                    try {
                        c.a((Throwable)throwable, (String)"NPTH_ANR_MONITOR_ERROR");
                    }
                    catch (Throwable throwable2) {}
                    return;
                }
            }
        }, (String)"NPTH-AnrMonitor");
    }

    public static void f(String string2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doDumpMaps(string2);
        }
        catch (Throwable throwable) {}
    }

    public static void g(String string2) {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doDumpThreads(string2);
        }
        catch (Throwable throwable) {}
    }

    public static boolean g() {
        return c;
    }

    public static int h(String string2) {
        if (!a) {
            return -1;
        }
        try {
            int n2 = NativeImpl.doOpenFile(string2);
            return n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public static void h() {
        if (!a) {
            return;
        }
        NativeImpl.doSignalMainThread();
    }

    private static void handleNativeCrash(String string2) {
        b.onNativeCrash((String)string2);
    }

    public static void i() {
        if (!a) {
            return;
        }
        NativeImpl.doSetUploadEnd();
    }

    public static void i(String string2) {
        if (!a) {
            return;
        }
        NativeImpl.doDump(string2);
    }

    private static native boolean is64Bit();

    public static void j() {
        if (!a) {
            return;
        }
        NativeImpl.doInitThreadDump();
    }

    private static void l() {
        if (!a) {
            return;
        }
        try {
            NativeImpl.doStartAnrMonitor(Build.VERSION.SDK_INT);
        }
        catch (Throwable throwable) {}
    }

    private static void reportEventForAnrMonitor() {
        try {
            System.currentTimeMillis();
            i.j();
            f.b((boolean)true);
            d.b();
            g.a((Context)i.g()).a().e();
        }
        catch (Throwable throwable) {}
    }

}

