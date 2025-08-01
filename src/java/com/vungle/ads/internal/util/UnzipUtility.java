/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.safedk.android.internal.partials.VungleFilesBridge
 *  com.vungle.ads.internal.util.FileUtility
 *  dalvik.annotation.SourceDebugExtension
 *  java.io.BufferedOutputStream
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.vungle.ads.internal.util;

import android.util.Log;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.vungle.ads.internal.util.FileUtility;
import dalvik.annotation.SourceDebugExtension;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SourceDebugExtension(value="SMAP\nUnzipUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnzipUtility.kt\ncom/vungle/ads/internal/util/UnzipUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n")
@Metadata(d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0007J,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/vungle/ads/internal/util/UnzipUtility;", "", "()V", "BUFFER_SIZE", "", "TAG", "", "kotlin.jvm.PlatformType", "extractFile", "", "zipIn", "Ljava/io/InputStream;", "filePath", "unzip", "", "Ljava/io/File;", "zipFilePath", "destDirectory", "filter", "Lcom/vungle/ads/internal/util/UnzipUtility$Filter;", "validateFilename", "filename", "intendedDir", "Filter", "ZipSecurityException", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    public static final UnzipUtility INSTANCE = new UnzipUtility();
    private static final String TAG = UnzipUtility.class.getCanonicalName();

    private UnzipUtility() {
    }

    public static /* synthetic */ List unzip$default(UnzipUtility unzipUtility, String string2, String string3, Filter filter, int n, Object object) throws IOException {
        if ((n & 4) != 0) {
            filter = null;
        }
        return unzipUtility.unzip(string2, string3, filter);
    }

    private final String validateFilename(String string2, String string3) throws IOException {
        String string4 = new File(string2).getCanonicalPath();
        String string5 = new File(string3).getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"canonicalPath");
        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"canonicalID");
        if (StringsKt.startsWith$default((String)string4, (String)string5, (boolean)false, (int)2, null)) {
            return string4;
        }
        Log.e((String)TAG, (String)"File is outside extraction target directory.");
        throw new ZipSecurityException("File is outside extraction target directory.");
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void extractFile(InputStream inputStream, String string2) throws IOException {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        void var6_13;
        block8 : {
            Intrinsics.checkNotNullParameter((Object)inputStream, (String)"zipIn");
            File file = new File(string2);
            FileUtility.delete((File)file);
            File file2 = file.getParentFile();
            if (file2 != null && !file2.exists()) {
                file2.mkdirs();
            }
            bufferedOutputStream = null;
            fileOutputStream = VungleFilesBridge.fileOutputStreamCtor((String)string2);
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream((OutputStream)fileOutputStream);
            try {
                int n;
                byte[] arrby = new byte[4096];
                while ((n = inputStream.read(arrby)) != -1) {
                    bufferedOutputStream2.write(arrby, 0, n);
                }
            }
            catch (Throwable throwable) {
                bufferedOutputStream = bufferedOutputStream2;
                break block8;
            }
            FileUtility.INSTANCE.closeQuietly((Closeable)inputStream);
            FileUtility.INSTANCE.closeQuietly((Closeable)bufferedOutputStream2);
            FileUtility.INSTANCE.closeQuietly((Closeable)fileOutputStream);
            return;
            catch (Throwable throwable) {
                bufferedOutputStream = null;
                break block8;
            }
            catch (Throwable throwable) {
                fileOutputStream = null;
            }
        }
        FileUtility.INSTANCE.closeQuietly((Closeable)inputStream);
        FileUtility.INSTANCE.closeQuietly((Closeable)bufferedOutputStream);
        FileUtility.INSTANCE.closeQuietly((Closeable)fileOutputStream);
        throw var6_13;
    }

    public final List<File> unzip(String string2, String string3) throws IOException {
        Intrinsics.checkNotNullParameter((Object)string3, (String)"destDirectory");
        return UnzipUtility.unzip$default(this, string2, string3, null, 4, null);
    }

    /*
     * Exception decompiling
     */
    public final List<File> unzip(String var1, String var2, Filter var3) throws IOException {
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

    @Metadata(d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00a8\u0006\u0006"}, d2={"Lcom/vungle/ads/internal/util/UnzipUtility$Filter;", "", "matches", "", "extractPath", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static interface Filter {
        public boolean matches(String var1);
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2={"Lcom/vungle/ads/internal/util/UnzipUtility$ZipSecurityException;", "Ljava/io/IOException;", "message", "", "(Ljava/lang/String;)V", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class ZipSecurityException
    extends IOException {
        public ZipSecurityException(String string2) {
            super(string2);
        }
    }

}

