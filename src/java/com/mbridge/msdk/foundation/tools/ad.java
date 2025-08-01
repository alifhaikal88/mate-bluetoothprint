/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Environment
 *  android.os.StatFs
 *  com.mbridge.msdk.foundation.same.b.e
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.UUID
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.mbridge.msdk.foundation.same.b.b;
import com.mbridge.msdk.foundation.same.b.d;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import java.io.File;
import java.util.UUID;

public final class ad {
    static boolean a = false;
    static String b = "";
    public static char[] c = new char[]{'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};
    private static boolean d = false;
    private static int e = -1;
    private static int f = -1;
    private static int g = -1;
    private static int h = -1;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static int a() {
        var1 = com.mbridge.msdk.foundation.controller.b.d().g();
        var2_1 = (Long)ai.b(var1, "freeExternalSize", 0L);
        var4_2 = System.currentTimeMillis();
        if (var4_2 - var2_1 > 1800000L) ** GOTO lbl8
        try {
            if (ad.f != -1) return ad.f;
lbl8: // 2 sources:
            ad.f = Long.valueOf((long)(ad.d() / 1000L / 1000L)).intValue();
            ai.a(var1, "freeExternalSize", var4_2);
            return ad.f;
        }
        catch (Throwable var0_3) {
            aa.b("SameSDCardTool", var0_3.getMessage(), var0_3);
        }
        return ad.f;
    }

    private static File a(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)UUID.randomUUID());
        stringBuilder.append("");
        File file2 = new File(file, stringBuilder.toString());
        if (file2.exists()) {
            file2.delete();
        }
        if (file2.mkdirs()) {
            file2.delete();
            return file.getAbsoluteFile();
        }
        return null;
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
        if (e == -1) {
            try {
                e = new Long(ad.e() / 1000L / 1000L).intValue();
            }
            catch (Throwable throwable) {
                aa.b("SameSDCardTool", throwable.getMessage(), throwable);
            }
        }
        return e;
    }

    private static void b(Context context) {
        e.a((b)new d(ad.c(context)));
        e.a().b();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String c(Context var0) {
        block8 : {
            block7 : {
                if (Build.VERSION.SDK_INT >= 18) {
                    try {
                        var13_1 = var0.getExternalFilesDir(null);
                        if (var13_1 == null) break block7;
                        var1_2 = ad.a(var13_1);
                        break block8;
                    }
                    catch (Throwable var12_3) {
                        aa.b("common-exception", "hasSDCard is failed", var12_3);
                    }
                }
            }
            var1_2 = null;
        }
        if (!ad.a) ** GOTO lbl-1000
        if (var1_2 == null) {
            var3_4 = new StringBuilder();
            var3_4.append(Environment.getExternalStorageDirectory().getPath());
            var3_4.append(File.separator);
            var3_4.append("Android");
            var3_4.append(File.separator);
            var3_4.append("data");
            var3_4.append(File.separator);
            var3_4.append(var0.getPackageName());
            var1_2 = ad.a(new File(var3_4.toString()));
        }
        if (!(var11_5 = ad.d() > 31457280L)) {
            var2_6 = null;
        } else lbl-1000: // 2 sources:
        {
            var2_6 = var1_2;
        }
        if (var2_6 != null) {
            if (var2_6.exists() != false) return var2_6.getAbsolutePath();
        }
        var2_6 = var0.getFilesDir().getAbsoluteFile();
        return var2_6.getAbsolutePath();
    }

    /*
     * Exception decompiling
     */
    private static boolean c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : ICONST_0 : trying to set 1 previously set to 0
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

    private static long d() {
        if (ad.c()) {
            long l2;
            int n2;
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                l2 = statFs.getBlockSize();
                n2 = statFs.getAvailableBlocks();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return l2 * (long)n2;
        }
        return 0L;
    }

    private static long e() {
        if (ad.c()) {
            long l2;
            int n2;
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                l2 = statFs.getBlockSize();
                n2 = statFs.getBlockCount();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return l2 * (long)n2;
        }
        return 0L;
    }
}

