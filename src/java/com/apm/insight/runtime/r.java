/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.c
 *  com.apm.insight.d
 *  com.apm.insight.i
 *  com.apm.insight.l.a
 *  com.apm.insight.l.o
 *  java.io.File
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.c;
import com.apm.insight.d;
import com.apm.insight.i;
import com.apm.insight.l.o;
import java.io.File;
import java.util.HashMap;

public class r {
    private static File a;

    private static File a() {
        if (a == null) {
            String string = com.apm.insight.l.a.c((Context)i.g());
            if (string == null) {
                return null;
            }
            long l2 = System.currentTimeMillis();
            String string2 = o.j((Context)i.g());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("apminsight/ProcessTrack/");
            stringBuilder.append((l2 - l2 % 86400000L) / 86400000L);
            stringBuilder.append('/');
            stringBuilder.append(string.replace(':', '_'));
            stringBuilder.append(".txt");
            a = new File(string2, stringBuilder.toString());
        }
        return a;
    }

    public static File a(long l2) {
        String string = o.j((Context)i.g());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("apminsight/ProcessTrack/");
        stringBuilder.append((l2 - l2 % 86400000L) / 86400000L);
        return new File(string, stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    public static HashMap<String, a> a(long var0, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110.1 : IINC : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public static void a(String var0, String var1) {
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

    public static class a {
        public String a;
        public String b;
        public long c;

        a(String string) {
            String[] arrstring = string.split("\\s+");
            if (arrstring.length == 3) {
                this.a = arrstring[0];
                this.b = arrstring[1];
                try {
                    this.c = Long.parseLong((String)arrstring[2]);
                    return;
                }
                catch (Throwable throwable) {
                    d d2 = c.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("err ProcessTrack line:");
                    stringBuilder.append(string);
                    d2.a("NPTH_CATCH", (Throwable)new RuntimeException(stringBuilder.toString(), throwable));
                    return;
                }
            }
            d d3 = c.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("err ProcessTrack line:");
            stringBuilder.append(string);
            d3.a("NPTH_CATCH", (Throwable)new RuntimeException(stringBuilder.toString()));
        }
    }

}

