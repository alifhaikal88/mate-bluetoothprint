/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.io.File
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.LinkedList
 *  java.util.List
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

public class f {
    public static File a(Context context, boolean bl, String string) {
        String string2 = context.getCacheDir().getAbsolutePath();
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f.a(context));
            stringBuilder.append("-");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        if (string2 != null && !string2.endsWith(File.separator)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(File.separator);
            string2 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(string);
        File file = new File(stringBuilder.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File a(Context context, boolean bl, String string, String string2) {
        String string3 = f.b(context);
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f.a(context));
            stringBuilder.append("-");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        if (string3 != null && !string3.endsWith(File.separator)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(File.separator);
            string3 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string);
        String string4 = stringBuilder.toString();
        File file = new File(string4);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(string4, string2);
    }

    public static String a(Context context) {
        String string = r.a(context);
        if (string.contains((CharSequence)":")) {
            string = string.replace((CharSequence)":", (CharSequence)"-");
        }
        return string;
    }

    public static List<File> a(File file) {
        LinkedList linkedList = new LinkedList();
        Object[] arrobject = file.listFiles();
        if (arrobject != null) {
            linkedList = Arrays.asList((Object[])arrobject);
            Collections.sort((List)linkedList, (Comparator)new a());
        }
        return linkedList;
    }

    private static String b(Context context) {
        if (context == null) {
            return null;
        }
        File file = context.getCacheDir();
        if (file == null) {
            return null;
        }
        return file.getPath();
    }

    public static void b(File file) throws IOException {
        if (file.exists()) {
            l.e("splashLoadAd", "update file modify time");
            long l2 = System.currentTimeMillis();
            if (!file.setLastModified(l2)) {
                f.e(file);
                if (file.lastModified() < l2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Last modified date ");
                    stringBuilder.append((Object)new Date(file.lastModified()));
                    stringBuilder.append(" is not set for file ");
                    stringBuilder.append(file.getAbsolutePath());
                    l.d("Files", stringBuilder.toString());
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static void c(File var0) {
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

    /*
     * Exception decompiling
     */
    public static byte[] d(File var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : FAKE_TRY : trying to set 1 previously set to 0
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

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static void e(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        block5 : {
            long l2 = file.length();
            if (l2 == 0L) {
                f.f(file);
                return;
            }
            randomAccessFile = null;
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
            long l3 = l2 - 1L;
            try {
                randomAccessFile2.seek(l3);
                byte by = randomAccessFile2.readByte();
                randomAccessFile2.seek(l3);
                randomAccessFile2.write((int)by);
            }
            catch (Throwable throwable) {
                randomAccessFile = randomAccessFile2;
            }
            randomAccessFile2.close();
            return;
            break block5;
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (randomAccessFile == null) return;
        randomAccessFile.close();
    }

    private static void f(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error recreate zero-size file ");
        stringBuilder.append((Object)file);
        throw new IOException(stringBuilder.toString());
    }

    private static final class a
    implements Comparator<File> {
        private a() {
        }

        private int a(long l2, long l3) {
            if (l2 < l3) {
                return -1;
            }
            return l2 != l3;
        }

        public int a(File file, File file2) {
            return this.a(file.lastModified(), file2.lastModified());
        }

        public /* synthetic */ int compare(Object object, Object object2) {
            return this.a((File)object, (File)object2);
        }
    }

}

