/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.Log
 *  android.webkit.URLUtil
 *  com.safedk.android.internal.partials.VungleFilesBridge
 *  com.vungle.ads.internal.util.FileUtility$
 *  com.vungle.ads.internal.util.FileUtility$$ExternalSyntheticLambda0
 *  com.vungle.ads.internal.util.SafeObjectInputStream
 *  dalvik.annotation.SourceDebugExtension
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.ObjectInputStream
 *  java.io.ObjectOutputStream
 *  java.io.OutputStream
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.file.Files
 *  java.nio.file.Path
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.LinkedHashSet
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  okhttp3.HttpUrl
 *  okhttp3.HttpUrl$Companion
 */
package com.vungle.ads.internal.util;

import android.os.Build;
import android.util.Log;
import android.webkit.URLUtil;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.vungle.ads.internal.util.FileUtility$;
import com.vungle.ads.internal.util.SafeObjectInputStream;
import dalvik.annotation.SourceDebugExtension;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nFileUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtility.kt\ncom/vungle/ads/internal/util/FileUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n")
@Metadata(d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001:\u00014B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0019H\u0007J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0019H\u0007J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0004J\u0010\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0004J\u0012\u0010'\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0007J&\u0010'\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020 2\n\u0010(\u001a\u00060)j\u0002`*H\u0002J$\u0010+\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\n\u0010(\u001a\u00060)j\u0002`*H\u0002J\u001d\u0010,\u001a\u0004\u0018\u0001H-\"\u0004\b\u0000\u0010-2\u0006\u0010\u001b\u001a\u00020\u0019H\u0007\u00a2\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0002002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019J\u001a\u00101\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u000103H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00078\u0000X\u0081\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u000bR&\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8G@GX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u00065"}, d2={"Lcom/vungle/ads/internal/util/FileUtility;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "allowedClasses", "", "Ljava/lang/Class;", "getAllowedClasses$vungle_ads_release$annotations", "getAllowedClasses$vungle_ads_release", "()Ljava/util/List;", "<set-?>", "Lcom/vungle/ads/internal/util/FileUtility$ObjectInputStreamProvider;", "objectInputStreamProvider", "getObjectInputStreamProvider", "()Lcom/vungle/ads/internal/util/FileUtility$ObjectInputStreamProvider;", "setObjectInputStreamProvider", "(Lcom/vungle/ads/internal/util/FileUtility$ObjectInputStreamProvider;)V", "closeQuietly", "", "closeable", "Ljava/io/Closeable;", "delete", "f", "Ljava/io/File;", "deleteAndLogIfFailed", "file", "deleteContents", "folder", "getIndentString", "indent", "", "guessFileName", "url", "ext", "isValidUrl", "", "httpUrl", "printDirectoryTree", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "printFile", "readSerializable", "T", "(Ljava/io/File;)Ljava/lang/Object;", "size", "", "writeSerializable", "serializable", "Ljava/io/Serializable;", "ObjectInputStreamProvider", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class FileUtility {
    public static final FileUtility INSTANCE = new FileUtility();
    private static final String TAG;
    private static final List<Class<?>> allowedClasses;
    private static ObjectInputStreamProvider objectInputStreamProvider;

    public static /* synthetic */ ObjectInputStream $r8$lambda$6H65UxlHZlx-b7j_EkrIl2t85kA(InputStream inputStream) {
        return FileUtility.objectInputStreamProvider$lambda-0(inputStream);
    }

    static {
        objectInputStreamProvider = $ExternalSyntheticLambda0.INSTANCE;
        TAG = "FileUtility";
        allowedClasses = CollectionsKt.listOf((Object[])new Class[]{LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class});
    }

    private FileUtility() {
    }

    @JvmStatic
    public static final void delete(File file) {
        if (file != null) {
            if (!file.exists()) {
                return;
            }
            if (file.isDirectory()) {
                FileUtility.deleteContents(file);
            }
            if (!file.delete()) {
                String string = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to delete file: ");
                stringBuilder.append((Object)file);
                Log.d((String)string, (String)stringBuilder.toString());
            }
        }
    }

    @JvmStatic
    public static final void deleteAndLogIfFailed(File file) {
        Intrinsics.checkNotNullParameter((Object)file, (String)"file");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Files.delete((Path)file.toPath());
                return;
            }
            if (!file.delete()) {
                String string = TAG;
                String string2 = file.getName();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Cannot delete ");
                stringBuilder.append(string2);
                Log.e((String)string, (String)stringBuilder.toString());
                return;
            }
        }
        catch (IOException iOException) {
            String string = TAG;
            String string3 = file.getName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot delete ");
            stringBuilder.append(string3);
            Log.e((String)string, (String)stringBuilder.toString(), (Throwable)iOException);
        }
    }

    @JvmStatic
    public static final void deleteContents(File file) {
        Intrinsics.checkNotNullParameter((Object)file, (String)"folder");
        File[] arrfile = file.listFiles();
        if (arrfile == null) {
            return;
        }
        int n = arrfile.length;
        for (int i = 0; i < n; ++i) {
            FileUtility.delete(arrfile[i]);
        }
    }

    public static /* synthetic */ void getAllowedClasses$vungle_ads_release$annotations() {
    }

    private final String getIndentString(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("|  ");
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"sb.toString()");
        return string;
    }

    private static final ObjectInputStream objectInputStreamProvider$lambda-0(InputStream inputStream) {
        return (ObjectInputStream)new SafeObjectInputStream(inputStream, allowedClasses);
    }

    @JvmStatic
    public static final void printDirectoryTree(File file) {
    }

    private final void printDirectoryTree(File file, int n, StringBuilder stringBuilder) {
        IllegalArgumentException illegalArgumentException;
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            stringBuilder.append(this.getIndentString(n));
            stringBuilder.append("+--");
            stringBuilder.append(file.getName());
            stringBuilder.append("/\n");
            File[] arrfile = file.listFiles();
            if (arrfile == null) {
                return;
            }
            for (File file2 : arrfile) {
                if (file2.isDirectory()) {
                    this.printDirectoryTree(file2, n + 1, stringBuilder);
                    continue;
                }
                Intrinsics.checkNotNullExpressionValue((Object)file2, (String)"file");
                this.printFile(file2, n + 1, stringBuilder);
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("folder is not a Directory".toString());
        throw illegalArgumentException;
    }

    private final void printFile(File file, int n, StringBuilder stringBuilder) {
        stringBuilder.append(this.getIndentString(n));
        stringBuilder.append("+--");
        stringBuilder.append(file.getName());
        stringBuilder.append('\n');
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JvmStatic
    public static final <T> T readSerializable(File var0) {
        block21 : {
            block20 : {
                Intrinsics.checkNotNullParameter((Object)var0, (String)"file");
                if (!var0.exists()) {
                    return null;
                }
                var1_1 = new FileInputStream(var0);
                var14_2 = FileUtility.INSTANCE;
                var3_3 = FileUtility.objectInputStreamProvider.provideObjectInputStream((InputStream)var1_1);
                try {
                    var15_4 = var3_3.readObject();
                }
                catch (Exception var12_5) {
                    break block20;
                }
                catch (ClassNotFoundException var10_9) {
                    ** GOTO lbl54
                }
                catch (IOException var2_13) {
                    ** GOTO lbl59
                }
                var14_2.closeQuietly((Closeable)var3_3);
                var14_2.closeQuietly((Closeable)var1_1);
                return (T)var15_4;
                catch (Throwable var4_17) {
                    var5_21 = null;
                    break block21;
                }
                catch (Exception var12_6) {
                    var3_3 = null;
                    break block20;
                }
                catch (ClassNotFoundException var10_10) {
                    var3_3 = null;
                    ** GOTO lbl54
                }
                catch (IOException var2_14) {
                    var3_3 = null;
                    ** GOTO lbl59
                }
                catch (Throwable var4_18) {
                    var1_1 = null;
                    var5_21 = null;
                    break block21;
                }
                catch (Exception var12_7) {
                    var1_1 = null;
                    var3_3 = null;
                }
            }
            try {
                Log.e((String)FileUtility.TAG, (String)"cannot read serializable", (Throwable)((Throwable)var12_8));
lbl42: // 3 sources:
                do {
                    var8_22 = FileUtility.INSTANCE;
                    var8_22.closeQuietly((Closeable)var3_3);
                    var8_22.closeQuietly((Closeable)var1_1);
                    try {
                        FileUtility.delete(var0);
                        return null;
                    }
                    catch (IOException v0) {}
                    return null;
                    break;
                } while (true);
                catch (ClassNotFoundException var10_12) {
                    var1_1 = null;
                    var3_3 = null;
                }
lbl54: // 3 sources:
                Log.e((String)FileUtility.TAG, (String)"ClassNotFoundException", (Throwable)((Throwable)var10_11));
                ** GOTO lbl42
                catch (IOException var2_16) {
                    var1_1 = null;
                    var3_3 = null;
                }
lbl59: // 3 sources:
                Log.e((String)FileUtility.TAG, (String)"IOIOException", (Throwable)((Throwable)var2_15));
                ** continue;
            }
            catch (Throwable var4_19) {
                var5_21 = var3_3;
            }
        }
        var6_23 = FileUtility.INSTANCE;
        var6_23.closeQuietly((Closeable)var5_21);
        var6_23.closeQuietly((Closeable)var1_1);
        throw var4_20;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @JvmStatic
    public static final void writeSerializable(File file, Serializable serializable) {
        void var5_9;
        FileOutputStream fileOutputStream;
        ObjectOutputStream objectOutputStream;
        block12 : {
            FileUtility fileUtility;
            block13 : {
                FileUtility fileUtility2;
                Intrinsics.checkNotNullParameter((Object)file, (String)"file");
                if (file.exists()) {
                    FileUtility.deleteAndLogIfFailed(file);
                }
                if (serializable == null) {
                    return;
                }
                objectOutputStream = null;
                fileOutputStream = VungleFilesBridge.fileOutputStreamCtor((File)file);
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream((OutputStream)fileOutputStream);
                try {
                    objectOutputStream2.writeObject((Object)serializable);
                    objectOutputStream2.reset();
                    fileUtility2 = INSTANCE;
                }
                catch (Throwable throwable) {
                    objectOutputStream = objectOutputStream2;
                    break block12;
                }
                catch (IOException iOException) {
                    objectOutputStream = objectOutputStream2;
                    break block13;
                }
                fileUtility2.closeQuietly((Closeable)objectOutputStream2);
                fileUtility2.closeQuietly((Closeable)fileOutputStream);
                return;
                catch (IOException iOException) {
                    objectOutputStream = null;
                    break block13;
                }
                catch (Throwable throwable) {
                    objectOutputStream = null;
                    fileOutputStream = null;
                    break block12;
                }
                catch (IOException iOException) {
                    fileOutputStream = null;
                }
            }
            try {
                void var3_13;
                Log.e((String)TAG, (String)"IOIOException", (Throwable)((Throwable)var3_13));
                fileUtility = INSTANCE;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            fileUtility.closeQuietly((Closeable)objectOutputStream);
            fileUtility.closeQuietly((Closeable)fileOutputStream);
            return;
        }
        FileUtility fileUtility = INSTANCE;
        fileUtility.closeQuietly((Closeable)objectOutputStream);
        fileUtility.closeQuietly((Closeable)fileOutputStream);
        throw var5_9;
    }

    /*
     * Exception decompiling
     */
    public final void closeQuietly(Closeable var1) {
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

    public final List<Class<?>> getAllowedClasses$vungle_ads_release() {
        return allowedClasses;
    }

    public final ObjectInputStreamProvider getObjectInputStreamProvider() {
        return objectInputStreamProvider;
    }

    public final String guessFileName(String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"url");
        String string3 = URLUtil.guessFileName((String)string, null, (String)string2);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"guessFileName(url, null, ext)");
        return string3;
    }

    public final boolean isValidUrl(String string) {
        CharSequence charSequence = string;
        boolean bl = charSequence == null || charSequence.length() == 0;
        boolean bl2 = false;
        if (!bl) {
            HttpUrl httpUrl = HttpUrl.Companion.parse(string);
            bl2 = false;
            if (httpUrl != null) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public final void setObjectInputStreamProvider(ObjectInputStreamProvider objectInputStreamProvider) {
        Intrinsics.checkNotNullParameter((Object)objectInputStreamProvider, (String)"<set-?>");
        FileUtility.objectInputStreamProvider = objectInputStreamProvider;
    }

    public final long size(File file) {
        long l = 0L;
        if (file != null) {
            if (!file.exists()) {
                return l;
            }
            if (file.isDirectory()) {
                File[] arrfile = file.listFiles();
                if (arrfile != null) {
                    int n = arrfile.length;
                    boolean bl = n == 0;
                    if (bl ^ true) {
                        int n2 = arrfile.length;
                        for (int i = 0; i < n2; ++i) {
                            l += this.size(arrfile[i]);
                        }
                    }
                }
                return l;
            }
            l = file.length();
        }
        return l;
    }

    @Metadata(d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00e0\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00a8\u0006\u0006"}, d2={"Lcom/vungle/ads/internal/util/FileUtility$ObjectInputStreamProvider;", "", "provideObjectInputStream", "Ljava/io/ObjectInputStream;", "inputStream", "Ljava/io/InputStream;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static interface ObjectInputStreamProvider {
        public ObjectInputStream provideObjectInputStream(InputStream var1) throws IOException, ClassNotFoundException;
    }

}

