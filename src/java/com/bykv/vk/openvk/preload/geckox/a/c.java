/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.utils.b
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.e
 *  com.bykv.vk.openvk.preload.geckox.utils.i
 *  java.io.File
 *  java.io.FileFilter
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.a;

import com.bykv.vk.openvk.preload.geckox.g.a;
import com.bykv.vk.openvk.preload.geckox.g.b;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.i;
import java.io.File;
import java.io.FileFilter;
import java.util.List;

public final class c {
    /*
     * Exception decompiling
     */
    private static List<File> a(File[] var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl73 : IINC : trying to set 1 previously set to 0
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

    private static void a(final File file) {
        e.a().execute(new Runnable(){

            public final void run() {
                com.bykv.vk.openvk.preload.geckox.utils.c.a((File)file);
            }
        });
    }

    public static void a(final String string2) {
        i.a().execute(new Runnable(){

            public final void run() {
                try {
                    c.c(string2);
                    return;
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder("delete old channel version failed\uff0cpath\uff1a");
                    stringBuilder.append(string2);
                    com.bykv.vk.openvk.preload.geckox.utils.b.a((Throwable)new RuntimeException(stringBuilder.toString(), throwable));
                    return;
                }
            }
        });
    }

    /*
     * Exception decompiling
     */
    public static boolean b(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void c(String string2) throws Exception {
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(File.separator);
        stringBuilder.append("update.lock");
        a2 = a.a(stringBuilder.toString());
        if (a2 == null) return;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append(File.separator);
        stringBuilder2.append("select.lock");
        b2 = b.a(stringBuilder2.toString());
        try {
            arrfile = new File(string2).listFiles(new FileFilter(){

                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (arrfile == null || arrfile.length == 0 || arrfile.length == 1) ** GOTO lbl22
            list = c.a(arrfile);
            ** GOTO lbl23
        }
        catch (Throwable throwable) {
            b2.a();
            throw throwable;
lbl22: // 1 sources:
            list = null;
lbl23: // 2 sources:
            if (list != null && !list.isEmpty()) {
                for (File file : list) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(file.getAbsolutePath());
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append("using.lock");
                    com.bykv.vk.openvk.preload.geckox.g.c.c(stringBuilder3.toString());
                }
                b2.a();
                return;
            }
            b2.a();
            a2.a();
            return;
        }
        finally {
            a2.a();
        }
    }

}

