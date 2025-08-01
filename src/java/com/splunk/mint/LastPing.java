/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.splunk.mint;

import android.content.Context;
import android.content.SharedPreferences;
import com.splunk.mint.Properties;
import com.splunk.mint.SequentialExecutor;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class LastPing {
    protected static final String LASTPINGTIME = "LASTPINGTIME";
    private static final SequentialExecutor executor = new SequentialExecutor();
    private static final String forceSendPingFile = ".setForceSendPingOnNextStart";

    LastPing() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected static void clearLastPingSentTime(Context context) {
        Class<LastPing> class_ = LastPing.class;
        synchronized (LastPing.class) {
            if (context == null) return;
            SharedPreferences sharedPreferences = context.getSharedPreferences("Mint", 0);
            if (sharedPreferences == null) return;
            sharedPreferences.edit().putLong(LASTPINGTIME, 0L).apply();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected static long getLastPingSentTime(Context context) {
        Class<LastPing> class_ = LastPing.class;
        synchronized (LastPing.class) {
            if (context == null) return 0L;
            SharedPreferences sharedPreferences = context.getSharedPreferences("Mint", 0);
            if (sharedPreferences == null) return 0L;
            return sharedPreferences.getLong(LASTPINGTIME, 0L);
        }
    }

    protected static void setForceSendPingOnNextStart() {
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(Properties.FILES_PATH);
                stringBuilder.append("/");
                stringBuilder.append(LastPing.forceSendPingFile);
                File file = new File(stringBuilder.toString());
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                        return;
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected static void setLastPingSentTime(Context context) {
        Class<LastPing> class_ = LastPing.class;
        synchronized (LastPing.class) {
            if (context == null) return;
            SharedPreferences sharedPreferences = context.getSharedPreferences("Mint", 0);
            if (sharedPreferences == null) return;
            sharedPreferences.edit().putLong(LASTPINGTIME, System.currentTimeMillis()).apply();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    protected static boolean shouldSendPing(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ALOAD_3 : trying to set 1 previously set to 0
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

}

