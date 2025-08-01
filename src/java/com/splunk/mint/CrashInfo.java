/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileReader
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutionException
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.splunk.mint;

import com.splunk.mint.Logger;
import com.splunk.mint.Mint;
import com.splunk.mint.Properties;
import com.splunk.mint.SequentialExecutor;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class CrashInfo {
    private static final String crashCounterFile = "crashCounter";
    private static final SequentialExecutor executor = new SequentialExecutor();
    private static final String lastCrashIDFile = "lastCrashID";

    CrashInfo() {
    }

    protected static void saveCrashCounter() {
        executor.getExecutor().submit(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : ICONST_1 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        });
    }

    protected static void saveLastCrashID(final String string2) {
        if (string2 != null) {
            executor.getExecutor().submit(new Runnable(){

                /*
                 * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
                 * Unable to fully structure code
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 * Lifted jumps to return sites
                 */
                public void run() {
                    block16 : {
                        var1_1 = new StringBuilder();
                        var1_1.append(Properties.FILES_PATH);
                        var1_1.append("/");
                        var1_1.append("lastCrashID");
                        var5_2 = new File(var1_1.toString());
                        if (!var5_2.exists()) {
                            try {
                                var5_2.createNewFile();
                            }
                            catch (IOException var12_3) {
                                var12_3.printStackTrace();
                            }
                        }
                        var6_4 = null;
                        var7_5 = new BufferedWriter((Writer)new FileWriter(var5_2));
                        var7_5.write(string2);
                        var7_5.newLine();
                        var7_5.flush();
                        var7_5.close();
                        var7_5.close();
                        return;
                        catch (Throwable var10_6) {
                            var6_4 = var7_5;
                            break block16;
                        }
                        catch (IOException var8_9) {
                            var6_4 = var7_5;
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var10_7) {
                            break block16;
                        }
                        catch (IOException var8_10) {
                            // empty catch block
                        }
lbl-1000: // 2 sources:
                        {
                            Logger.logWarning("There was a problem saving the last crash id");
                            if (Mint.DEBUG) {
                                var8_11.printStackTrace();
                            }
                            if (var6_4 == null) return;
                        }
                        try {
                            var6_4.close();
                            return;
                        }
                        catch (IOException var9_12) {
                            var9_12.printStackTrace();
                        }
                        return;
                    }
                    if (var6_4 == null) throw var10_8;
                    try {
                        var6_4.close();
                        throw var10_8;
                    }
                    catch (IOException var11_13) {
                        var11_13.printStackTrace();
                    }
                    throw var10_8;
                }
            });
        }
    }

    protected void clearCrashCounter() {
        executor.getExecutor().submit(new Runnable(){

            public void run() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(Properties.FILES_PATH);
                stringBuilder.append("/");
                stringBuilder.append(CrashInfo.crashCounterFile);
                File file = new File(stringBuilder.toString());
                if (file.exists()) {
                    file.delete();
                }
            }
        });
    }

    protected String getLastCrashID() {
        Future future = executor.getExecutor().submit((Callable)new Callable<String>(){

            /*
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public String call() {
                BufferedReader bufferedReader;
                void var9_14;
                block21 : {
                    block20 : {
                        String string2;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(Properties.FILES_PATH);
                        stringBuilder.append("/");
                        stringBuilder.append(CrashInfo.lastCrashIDFile);
                        File file = new File(stringBuilder.toString());
                        boolean bl = file.exists();
                        string2 = null;
                        if (!bl) {
                            try {
                                file.createNewFile();
                                return null;
                            }
                            catch (IOException iOException) {
                                iOException.printStackTrace();
                            }
                        }
                        bufferedReader = new BufferedReader((Reader)new FileReader(file));
                        try {
                            string2 = bufferedReader.readLine().trim();
                        }
                        catch (Exception exception) {
                            try {
                                exception.printStackTrace();
                            }
                            catch (Exception exception2) {
                                break block20;
                            }
                        }
                        try {
                            bufferedReader.close();
                            return string2;
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                            return string2;
                        }
                        catch (Throwable throwable) {
                            bufferedReader = null;
                            break block21;
                        }
                        catch (Exception exception) {
                            bufferedReader = null;
                        }
                    }
                    Logger.logWarning("There was a problem getting the last crash id");
                    if (Mint.DEBUG) {
                        void var12_11;
                        var12_11.printStackTrace();
                    }
                    if (bufferedReader == null) return null;
                    try {
                        bufferedReader.close();
                        return null;
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                    return null;
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                if (bufferedReader == null) throw var9_14;
                try {
                    bufferedReader.close();
                    throw var9_14;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                throw var9_14;
            }
        });
        try {
            String string2 = (String)future.get();
            return string2;
        }
        catch (InterruptedException | ExecutionException throwable) {
            return null;
        }
    }

    protected int getTotalCrashesNum() {
        Future future = executor.getExecutor().submit((Callable)new Callable<Integer>(){

            /*
             * Exception decompiling
             */
            public Integer call() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62.3 : FAKE_TRY : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        });
        try {
            int n = (Integer)future.get();
            return n;
        }
        catch (InterruptedException | ExecutionException throwable) {
            return 0;
        }
    }

}

