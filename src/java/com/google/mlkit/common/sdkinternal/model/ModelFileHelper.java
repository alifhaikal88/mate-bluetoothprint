/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  java.io.File
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import java.io.File;

public class ModelFileHelper {
    public static final int INVALID_INDEX = -1;
    public static final String zza;
    public static final String zzb;
    static final String zzc;
    private static final GmsLogger zzd;
    private final MlKitContext zze;

    static {
        zzd = new GmsLogger("ModelFileHelper", "");
        zza = String.format((String)"com.google.mlkit.%s.models", (Object[])new Object[]{"translate"});
        zzb = String.format((String)"com.google.mlkit.%s.models", (Object[])new Object[]{"custom"});
        zzc = String.format((String)"com.google.mlkit.%s.models", (Object[])new Object[]{"base"});
    }

    public ModelFileHelper(MlKitContext mlKitContext) {
        this.zze = mlKitContext;
    }

    private final File zzc(String string, ModelType modelType, boolean bl) throws MlKitException {
        File file = this.getModelDirUnsafe(string, modelType, bl);
        if (!file.exists()) {
            zzd.d("ModelFileHelper", "model folder does not exist, creating one: ".concat(String.valueOf((Object)file.getAbsolutePath())));
            if (file.mkdirs()) {
                return file;
            }
            throw new MlKitException("Failed to create model folder: ".concat(String.valueOf((Object)String.valueOf((Object)file))), 13);
        }
        if (file.isDirectory()) {
            return file;
        }
        throw new MlKitException("Can not create model folder, since an existing file has the same name: ".concat(String.valueOf((Object)String.valueOf((Object)file))), 6);
    }

    public void deleteAllModels(ModelType modelType, String string) {
        ModelFileHelper modelFileHelper = this;
        synchronized (modelFileHelper) {
            this.deleteRecursively(this.getModelDirUnsafe(string, modelType, false));
            this.deleteRecursively(this.getModelDirUnsafe(string, modelType, true));
            return;
        }
    }

    public boolean deleteRecursively(File file) {
        block7 : {
            block6 : {
                if (file == null) {
                    return false;
                }
                if (!file.isDirectory()) break block6;
                File[] arrfile = (File[])Preconditions.checkNotNull((Object)file.listFiles());
                int n = arrfile.length;
                boolean bl = true;
                for (int i2 = 0; i2 < n; ++i2) {
                    File file2 = arrfile[i2];
                    bl = bl && this.deleteRecursively(file2);
                }
                if (!bl) break block7;
            }
            if (file.delete()) {
                return true;
            }
        }
        return false;
    }

    public void deleteTempFilesInPrivateFolder(String string, ModelType modelType) throws MlKitException {
        File file = this.zzc(string, modelType, true);
        if (!this.deleteRecursively(file)) {
            GmsLogger gmsLogger = zzd;
            String string2 = file != null ? file.getAbsolutePath() : null;
            gmsLogger.e("ModelFileHelper", "Failed to delete the temp labels file directory: ".concat(String.valueOf((Object)string2)));
        }
    }

    /*
     * Exception decompiling
     */
    public int getLatestCachedModelVersion(File var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : IINC : trying to set 1 previously set to 0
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

    public File getModelDir(String string, ModelType modelType) throws MlKitException {
        return this.zzc(string, modelType, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    public File getModelDirUnsafe(String string, ModelType modelType, boolean bl) {
        String string2;
        int n = modelType.ordinal();
        if (n != 1) {
            if (n != 2) {
                if (n != 4) {
                    String string3 = modelType.name();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown model type ");
                    stringBuilder.append(string3);
                    stringBuilder.append(". Cannot find a dir to store the downloaded model.");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                string2 = zzb;
            } else {
                string2 = zza;
            }
        } else {
            string2 = zzc;
        }
        File file = Build.VERSION.SDK_INT >= 21 ? new File(this.zze.getApplicationContext().getNoBackupFilesDir(), string2) : this.zze.getApplicationContext().getDir(string2, 0);
        if (bl) {
            file = new File(file, "temp");
        }
        return new File(file, string);
    }

    public File getModelTempDir(String string, ModelType modelType) throws MlKitException {
        return this.zzc(string, modelType, true);
    }

    public File getTempFileInPrivateFolder(String string, ModelType modelType, String string2) throws MlKitException {
        File file = this.zzc(string, modelType, true);
        if (file.exists() && file.isFile() && !file.delete()) {
            throw new MlKitException("Failed to delete the temp labels file: ".concat(String.valueOf((Object)file.getAbsolutePath())), 13);
        }
        if (!file.exists()) {
            zzd.d("ModelFileHelper", "Temp labels folder does not exist, creating one: ".concat(String.valueOf((Object)file.getAbsolutePath())));
            if (!file.mkdirs()) {
                throw new MlKitException("Failed to create a directory to hold the AutoML model's labels file.", 13);
            }
        }
        return new File(file, string2);
    }

    public boolean modelExistsLocally(String string, ModelType modelType) throws MlKitException {
        if (modelType == ModelType.UNKNOWN) {
            return false;
        }
        String string2 = this.zzb(string, modelType);
        if (string2 == null) {
            return false;
        }
        File file = new File(string2);
        if (!file.exists()) {
            return false;
        }
        File file2 = new File(file, "model.tflite");
        zzd.i("ModelFileHelper", "Model file path: ".concat(String.valueOf((Object)file2.getAbsolutePath())));
        return file2.exists();
    }

    public final File zza(String string, ModelType modelType) throws MlKitException {
        return this.zzc(string, modelType, true);
    }

    public final String zzb(String string, ModelType modelType) throws MlKitException {
        File file = this.getModelDir(string, modelType);
        int n = this.getLatestCachedModelVersion(file);
        if (n == -1) {
            return null;
        }
        String string2 = file.getAbsolutePath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("/");
        stringBuilder.append(n);
        return stringBuilder.toString();
    }
}

