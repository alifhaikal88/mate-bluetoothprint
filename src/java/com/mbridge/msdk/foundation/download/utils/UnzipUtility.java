/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.zip.ZipInputStream
 */
package com.mbridge.msdk.foundation.download.utils;

import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipInputStream;

public class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    private static final String TAG = "UnzipUtility";

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void extractFile(ZipInputStream zipInputStream, String string2) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        void var7_10;
        block9 : {
            void var6_13;
            File file = new File(string2);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            bufferedOutputStream = null;
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream((OutputStream)MintegralFilesBridge.fileOutputStreamCtor((File)file));
            try {
                int n2;
                byte[] arrby = new byte[4096];
                while ((n2 = zipInputStream.read(arrby)) != -1) {
                    bufferedOutputStream2.write(arrby, 0, n2);
                }
            }
            catch (Throwable throwable) {
                bufferedOutputStream = bufferedOutputStream2;
                break block9;
            }
            catch (IOException iOException) {
                bufferedOutputStream = bufferedOutputStream2;
                throw new IOException((Throwable)var6_13);
            }
            bufferedOutputStream2.close();
            return;
            catch (Throwable throwable) {
                break block9;
            }
            catch (IOException iOException) {
                // empty catch block
            }
            {
                throw new IOException((Throwable)var6_13);
            }
        }
        if (bufferedOutputStream == null) throw var7_10;
        bufferedOutputStream.close();
        throw var7_10;
    }

    /*
     * Exception decompiling
     */
    public int unzip(String var1, String var2) throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl119 : FAKE_TRY : trying to set 1 previously set to 0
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

