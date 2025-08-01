/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ParcelFileDescriptor
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.mlkit.common.model.RemoteModel
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.SharedPrefManager
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  com.google.mlkit.common.sdkinternal.model.ModelValidator
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.google.mlkit.common.sdkinternal.model;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import java.io.File;

public class RemoteModelFileManager {
    private static final GmsLogger zza = new GmsLogger("RemoteModelFileManager", "");
    private final MlKitContext zzb;
    private final String zzc;
    private final ModelType zzd;
    private final ModelValidator zze;
    private final RemoteModelFileMover zzf;
    private final SharedPrefManager zzg;
    private final ModelFileHelper zzh;

    public RemoteModelFileManager(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, ModelFileHelper modelFileHelper, RemoteModelFileMover remoteModelFileMover) {
        ModelType modelType;
        this.zzb = mlKitContext;
        this.zzd = modelType = remoteModel.getModelType();
        String string = modelType == ModelType.TRANSLATE ? remoteModel.getModelNameForBackend() : remoteModel.getUniqueModelNameForPersist();
        this.zzc = string;
        this.zze = modelValidator;
        this.zzg = SharedPrefManager.getInstance((MlKitContext)mlKitContext);
        this.zzh = modelFileHelper;
        this.zzf = remoteModelFileMover;
    }

    public File getModelDirUnsafe(boolean bl) {
        return this.zzh.getModelDirUnsafe(this.zzc, this.zzd, bl);
    }

    /*
     * Exception decompiling
     */
    public File moveModelToPrivateFolder(ParcelFileDescriptor var1_1, String var2_2, RemoteModel var3_3) throws MlKitException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 5 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public final File zza(File file) throws MlKitException {
        RemoteModelFileManager remoteModelFileManager = this;
        synchronized (remoteModelFileManager) {
            File file2;
            block5 : {
                file2 = new File(String.valueOf((Object)this.zzh.getModelDir(this.zzc, this.zzd).getAbsolutePath()).concat("/0"));
                boolean bl = file2.exists();
                if (!bl) break block5;
                return file;
            }
            boolean bl = file.renameTo(file2);
            // MONITOREXIT [1, 2] lbl11 : w: MONITOREXIT : var6_2
            if (bl) {
                return file2;
            }
            return file;
        }
    }

    public final String zzb() throws MlKitException {
        RemoteModelFileManager remoteModelFileManager = this;
        synchronized (remoteModelFileManager) {
            String string = this.zzh.zzb(this.zzc, this.zzd);
            return string;
        }
    }

    public final void zzc(File file) {
        RemoteModelFileManager remoteModelFileManager = this;
        synchronized (remoteModelFileManager) {
            block7 : {
                File[] arrfile;
                File file2;
                int n2;
                block6 : {
                    file2 = this.getModelDirUnsafe(false);
                    boolean bl = file2.exists();
                    if (bl) break block6;
                    return;
                }
                try {
                    arrfile = file2.listFiles();
                    n2 = 0;
                    if (arrfile == null) break block7;
                }
                catch (Throwable throwable) {
                    throw throwable;
                }
                do {
                    block8 : {
                        if (n2 >= arrfile.length) break;
                        if (!arrfile[n2].equals((Object)file)) break block8;
                        this.zzh.deleteRecursively(file);
                        return;
                    }
                    ++n2;
                } while (true);
                return;
            }
            return;
        }
    }

    public final boolean zzd(File file) throws MlKitException {
        RemoteModelFileManager remoteModelFileManager = this;
        synchronized (remoteModelFileManager) {
            boolean bl;
            block7 : {
                File[] arrfile;
                int n2;
                File file2;
                block6 : {
                    file2 = this.zzh.getModelDir(this.zzc, this.zzd);
                    boolean bl2 = file2.exists();
                    if (bl2) break block6;
                    return false;
                }
                try {
                    arrfile = file2.listFiles();
                    bl = true;
                    if (arrfile == null) break block7;
                    n2 = 0;
                }
                catch (Throwable throwable) {
                    throw throwable;
                }
                do {
                    block8 : {
                        boolean bl3;
                        if (n2 >= arrfile.length) break;
                        File file3 = arrfile[n2];
                        if (file3.equals((Object)file) || (bl3 = this.zzh.deleteRecursively(file3))) break block8;
                        bl = false;
                    }
                    ++n2;
                } while (true);
                return bl;
            }
            return bl;
        }
    }
}

