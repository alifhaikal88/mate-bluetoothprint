/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import java.io.File;

public final class zza
implements RemoteModelFileMover {
    private static final GmsLogger zza = new GmsLogger("CustomModelFileMover", "");
    private final String zzb;
    private final ModelFileHelper zzc;

    public zza(MlKitContext mlKitContext, String string) {
        this.zzb = string;
        this.zzc = new ModelFileHelper(mlKitContext);
    }

    private static boolean zza(File file, File file2) {
        String string = file.getAbsolutePath();
        String string2 = file2.getAbsolutePath();
        if (file.renameTo(file2)) {
            zza.d("CustomModelFileMover", String.format((String)"Moved file from %s to %s successfully", (Object[])new Object[]{string, string2}));
            file2.setExecutable(false);
            file2.setWritable(false);
            return true;
        }
        GmsLogger gmsLogger = zza;
        gmsLogger.d("CustomModelFileMover", String.format((String)"Move file to %s failed, remove the temp file %s.", (Object[])new Object[]{string2, string}));
        if (!file.delete()) {
            gmsLogger.d("CustomModelFileMover", "Failed to delete the temp file: ".concat(String.valueOf((Object)string)));
        }
        return false;
    }

    public final File getModelFileDestination() throws MlKitException {
        File file = this.zzc.getModelDir(this.zzb, ModelType.CUSTOM);
        return new File(new File(file, String.valueOf((int)(1 + this.zzc.getLatestCachedModelVersion(file)))), "model.tflite");
    }

    public final File moveAllFilesFromPrivateTempToPrivateDestination(File file) throws MlKitException {
        File file2;
        File file3 = this.zzc.getModelDir(this.zzb, ModelType.CUSTOM);
        File file4 = new File(new File(file3, String.valueOf((int)(1 + this.zzc.getLatestCachedModelVersion(file3)))), "model.tflite");
        File file5 = file4.getParentFile();
        if (file5 != null && !file5.exists()) {
            ((File)Preconditions.checkNotNull((Object)file5)).mkdirs();
        }
        if (!zza.zza(file, file4)) {
            return null;
        }
        File file6 = this.zzc.getTempFileInPrivateFolder(this.zzb, ModelType.CUSTOM, "labels.txt");
        if (file6.exists()) {
            file2 = new File(file5, "labels.txt");
            if (!zza.zza(file6, file2)) {
                return null;
            }
        } else {
            file2 = null;
        }
        File file7 = this.zzc.getTempFileInPrivateFolder(this.zzb, ModelType.CUSTOM, "manifest.json");
        boolean bl = file7.exists();
        File file8 = null;
        if (bl) {
            File file9 = new File(file5, "manifest.json");
            if (zza.zza(file7, file9)) {
                file8 = file9;
            } else {
                return null;
            }
        }
        if (file2 == null && file8 == null) {
            return file4;
        }
        return file5;
    }
}

