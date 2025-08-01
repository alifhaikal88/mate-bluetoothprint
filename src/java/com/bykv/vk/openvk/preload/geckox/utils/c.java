/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Process
 *  java.io.BufferedInputStream
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.Comparator
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.h.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Comparator;

public final class c {
    /*
     * Exception decompiling
     */
    public static String a(InputStream var0) {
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

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        int n2;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        byte[] arrby = new byte[1024];
        while ((n2 = bufferedInputStream.read(arrby)) != -1) {
            bufferedOutputStream.write(arrby, 0, n2);
        }
        bufferedOutputStream.flush();
    }

    public static boolean a(File file) {
        if (file != null) {
            if (!file.exists()) {
                return true;
            }
            Object[] arrobject = new Object[5];
            arrobject[0] = "delete file\uff0cpid:";
            arrobject[1] = Process.myPid();
            arrobject[2] = ", thread:";
            arrobject[3] = Thread.currentThread().toString();
            StringBuilder stringBuilder = new StringBuilder(", file:");
            stringBuilder.append(file.getAbsolutePath());
            arrobject[4] = stringBuilder.toString();
            b.a("gecko-debug-tag", arrobject);
            return c.c(file);
        }
        return true;
    }

    public static boolean b(File file) {
        if (file.isDirectory()) {
            String[] arrstring = file.list();
            for (int i2 = 0; i2 < arrstring.length; ++i2) {
                if (c.b(new File(file, arrstring[i2]))) continue;
                return false;
            }
        }
        return file.delete();
    }

    private static boolean c(File file) {
        if (file != null) {
            File[] arrfile;
            boolean bl;
            if (!file.exists()) {
                return true;
            }
            if (file.isDirectory() && (arrfile = file.listFiles()) != null) {
                int n2 = arrfile.length;
                bl = true;
                for (int i2 = 0; i2 < n2; ++i2) {
                    File file2 = arrfile[i2];
                    bl = bl && c.c(file2);
                }
            } else {
                bl = true;
            }
            return bl && file.delete();
        }
        return true;
    }

}

