/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.Log
 *  com.google.android.gms.common.util.Base64Utils
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  com.google.mlkit.common.sdkinternal.MLTaskExecutor
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  java.io.File
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.common.sdkinternal.model;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.zza;
import java.io.File;
import java.util.concurrent.Executor;

public abstract class LegacyModelMigrator {
    protected final ModelFileHelper modelFileHelper;
    private final TaskCompletionSource zza = new TaskCompletionSource();
    private final Context zzb;
    private final Executor zzc;

    protected LegacyModelMigrator(Context context, ModelFileHelper modelFileHelper) {
        this.zzb = context;
        this.modelFileHelper = modelFileHelper;
        this.zzc = MLTaskExecutor.workerThreadExecutor();
    }

    protected static void deleteIfEmpty(File file) {
        File[] arrfile = file.listFiles();
        if (arrfile != null && arrfile.length != 0) {
            return;
        }
        if (!file.delete()) {
            Log.e((String)"MlKitLegacyMigration", (String)"Error deleting model directory ".concat(String.valueOf((Object)String.valueOf((Object)file))));
        }
    }

    protected static boolean isValidFirebasePersistenceKey(String string) {
        String[] arrstring = string.split("\\+", -1);
        if (arrstring.length != 2) {
            return false;
        }
        try {
            Base64Utils.decodeUrlSafeNoPadding((String)arrstring[0]);
            Base64Utils.decodeUrlSafeNoPadding((String)arrstring[1]);
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return false;
        }
    }

    public static void migrateFile(File file, File file2) {
        if (!file.exists()) {
            return;
        }
        if (!file2.exists() && !file.renameTo(file2)) {
            String string = String.valueOf((Object)file);
            String string2 = String.valueOf((Object)file2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error moving model file ");
            stringBuilder.append(string);
            stringBuilder.append(" to ");
            stringBuilder.append(string2);
            Log.e((String)"MlKitLegacyMigration", (String)stringBuilder.toString());
        }
        if (file.exists() && !file.delete()) {
            Log.e((String)"MlKitLegacyMigration", (String)"Error deleting model file ".concat(String.valueOf((Object)String.valueOf((Object)file))));
        }
    }

    protected abstract String getLegacyModelDirName();

    public File getLegacyRootDir() {
        String string = this.getLegacyModelDirName();
        if (Build.VERSION.SDK_INT >= 21) {
            return new File(this.zzb.getNoBackupFilesDir(), string);
        }
        return this.zzb.getApplicationContext().getDir(string, 0);
    }

    public Task<Void> getMigrationTask() {
        return this.zza.getTask();
    }

    protected abstract void migrateAllModelDirs(File var1);

    public void start() {
        this.zzc.execute((Runnable)new zza(this));
    }

    final /* synthetic */ void zza() {
        File file = this.getLegacyRootDir();
        File[] arrfile = file.listFiles();
        if (arrfile != null) {
            for (int i2 = 0; i2 < arrfile.length; ++i2) {
                this.migrateAllModelDirs(arrfile[i2]);
            }
            LegacyModelMigrator.deleteIfEmpty(file);
        }
        this.zza.setResult(null);
    }
}

