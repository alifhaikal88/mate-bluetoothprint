/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  java.util.zip.Deflater
 *  java.util.zip.GZIPOutputStream
 */
package com.splunk.mint;

import com.splunk.mint.EnumActionType;
import com.splunk.mint.NetSenderResponse;
import com.splunk.mint.SequentialExecutor;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;

class NetSender {
    private static final SequentialExecutor executor = new SequentialExecutor();

    private NetSender() {
    }

    private static int findAllActions(String string2) {
        Matcher matcher = Pattern.compile((String)"\\{\\^[0-9]+?\\^[a-z]+?\\^[0-9]+?\\}").matcher((CharSequence)string2);
        int n = 0;
        while (matcher.find()) {
            ++n;
        }
        return n;
    }

    private static int findAllErrors(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\\^");
        int n = 0;
        stringBuilder.append(EnumActionType.getStringFromType((byte)0));
        stringBuilder.append("\\^");
        Matcher matcher = Pattern.compile((String)stringBuilder.toString()).matcher((CharSequence)string2);
        while (matcher.find()) {
            ++n;
        }
        return n;
    }

    public static void send(final String string2, final boolean bl) {
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                NetSender.sendBlocking(null, string2, bl);
            }
        });
    }

    /*
     * Exception decompiling
     */
    public static NetSenderResponse sendBlocking(String var0, String var1, boolean var2) {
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

}

