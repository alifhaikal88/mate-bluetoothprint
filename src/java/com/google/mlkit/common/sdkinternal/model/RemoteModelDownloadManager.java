/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.DownloadManager
 *  android.app.DownloadManager$Query
 *  android.app.DownloadManager$Request
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.database.Cursor
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.ParcelFileDescriptor
 *  android.util.LongSparseArray
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzle
 *  com.google.android.gms.internal.mlkit_common.zzlk
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.internal.mlkit_common.zzqc
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  com.google.android.gms.tasks.Tasks
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.SharedPrefManager
 *  java.io.File
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.google.mlkit.common.sdkinternal.model;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.util.LongSparseArray;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzle;
import com.google.android.gms.internal.mlkit_common.zzlk;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.zzc;
import com.google.mlkit.common.sdkinternal.model.zzd;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RemoteModelDownloadManager {
    private static final GmsLogger zza = new GmsLogger("ModelDownloadManager", "");
    private static final Map zzb = new HashMap();
    private final LongSparseArray zzc = new LongSparseArray();
    private final LongSparseArray zzd = new LongSparseArray();
    private final MlKitContext zze;
    private final DownloadManager zzf;
    private final RemoteModel zzg;
    private final ModelType zzh;
    private final zzpr zzi;
    private final SharedPrefManager zzj;
    private final ModelFileHelper zzk;
    private final ModelInfoRetrieverInterop zzl;
    private final RemoteModelFileManager zzm;
    private DownloadConditions zzn;

    RemoteModelDownloadManager(MlKitContext mlKitContext, RemoteModel remoteModel, ModelFileHelper modelFileHelper, RemoteModelFileManager remoteModelFileManager, ModelInfoRetrieverInterop modelInfoRetrieverInterop, zzpr zzpr2) {
        DownloadManager downloadManager;
        this.zze = mlKitContext;
        this.zzh = remoteModel.getModelType();
        this.zzg = remoteModel;
        this.zzf = downloadManager = (DownloadManager)mlKitContext.getApplicationContext().getSystemService("download");
        this.zzi = zzpr2;
        if (downloadManager == null) {
            zza.d("ModelDownloadManager", "Download manager service is not available in the service.");
        }
        this.zzk = modelFileHelper;
        this.zzj = SharedPrefManager.getInstance((MlKitContext)mlKitContext);
        this.zzl = modelInfoRetrieverInterop;
        this.zzm = remoteModelFileManager;
    }

    public static RemoteModelDownloadManager getInstance(MlKitContext mlKitContext, RemoteModel remoteModel, ModelFileHelper modelFileHelper, RemoteModelFileManager remoteModelFileManager, ModelInfoRetrieverInterop modelInfoRetrieverInterop) {
        Class<RemoteModelDownloadManager> class_ = RemoteModelDownloadManager.class;
        synchronized (RemoteModelDownloadManager.class) {
            Map map = zzb;
            if (!map.containsKey((Object)remoteModel)) {
                RemoteModelDownloadManager remoteModelDownloadManager = new RemoteModelDownloadManager(mlKitContext, remoteModel, modelFileHelper, remoteModelFileManager, modelInfoRetrieverInterop, zzqc.zzb((String)"common"));
                map.put((Object)remoteModel, (Object)remoteModelDownloadManager);
            }
            RemoteModelDownloadManager remoteModelDownloadManager = (RemoteModelDownloadManager)map.get((Object)remoteModel);
            // ** MonitorExit[var10_5] (shouldn't be in output)
            return remoteModelDownloadManager;
        }
    }

    static /* bridge */ /* synthetic */ LongSparseArray zza(RemoteModelDownloadManager remoteModelDownloadManager) {
        return remoteModelDownloadManager.zzc;
    }

    static /* bridge */ /* synthetic */ LongSparseArray zzb(RemoteModelDownloadManager remoteModelDownloadManager) {
        return remoteModelDownloadManager.zzd;
    }

    static /* bridge */ /* synthetic */ GmsLogger zzc() {
        return zza;
    }

    static /* bridge */ /* synthetic */ MlKitException zzd(RemoteModelDownloadManager remoteModelDownloadManager, Long l) {
        return remoteModelDownloadManager.zzl(l);
    }

    static /* bridge */ /* synthetic */ RemoteModel zze(RemoteModelDownloadManager remoteModelDownloadManager) {
        return remoteModelDownloadManager.zzg;
    }

    static /* bridge */ /* synthetic */ MlKitContext zzf(RemoteModelDownloadManager remoteModelDownloadManager) {
        return remoteModelDownloadManager.zze;
    }

    static /* bridge */ /* synthetic */ zzpr zzh(RemoteModelDownloadManager remoteModelDownloadManager) {
        return remoteModelDownloadManager.zzi;
    }

    private final Task zzj(long l) {
        zzd zzd2 = this.zzm(l);
        this.zze.getApplicationContext().registerReceiver((BroadcastReceiver)zzd2, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, MLTaskExecutor.getInstance().getHandler());
        return this.zzk(l).getTask();
    }

    private final TaskCompletionSource zzk(long l) {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            TaskCompletionSource taskCompletionSource;
            block4 : {
                taskCompletionSource = (TaskCompletionSource)this.zzd.get(l);
                if (taskCompletionSource != null) break block4;
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                this.zzd.put(l, (Object)taskCompletionSource2);
                return taskCompletionSource2;
            }
            return taskCompletionSource;
        }
    }

    private final MlKitException zzl(Long l) {
        DownloadManager downloadManager = this.zzf;
        Cursor cursor = null;
        if (downloadManager != null) {
            if (l == null) {
                cursor = null;
            } else {
                DownloadManager.Query query = new DownloadManager.Query();
                long[] arrl = new long[]{l};
                cursor = downloadManager.query(query.setFilterById(arrl));
            }
        }
        int n = 13;
        String string = "Model downloading failed";
        if (cursor != null && cursor.moveToFirst()) {
            int n2 = cursor.getInt(cursor.getColumnIndex("reason"));
            if (n2 == 1006) {
                n = 101;
                string = "Model downloading failed due to insufficient space on the device.";
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Model downloading failed due to error code: ");
                stringBuilder.append(n2);
                stringBuilder.append(" from Android DownloadManager");
                string = stringBuilder.toString();
            }
        }
        return new MlKitException(string, n);
    }

    private final zzd zzm(long l) {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            zzd zzd2;
            block4 : {
                zzd2 = (zzd)((Object)this.zzc.get(l));
                if (zzd2 != null) break block4;
                zzd zzd3 = new zzd(this, l, this.zzk(l), null);
                this.zzc.put(l, (Object)zzd3);
                return zzd3;
            }
            return zzd2;
        }
    }

    private final Long zzn(DownloadManager.Request request, ModelInfo modelInfo) {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            DownloadManager downloadManager;
            block4 : {
                downloadManager = this.zzf;
                if (downloadManager != null) break block4;
                return null;
            }
            long l = downloadManager.enqueue(request);
            GmsLogger gmsLogger = zza;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Schedule a new downloading task: ");
            stringBuilder.append(l);
            gmsLogger.d("ModelDownloadManager", stringBuilder.toString());
            this.zzj.setDownloadingModelInfo(l, modelInfo);
            this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, false, modelInfo.getModelType(), zzlk.zzf);
            Long l2 = l;
            return l2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Long zzo(ModelInfo modelInfo, DownloadConditions downloadConditions) throws MlKitException {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            Preconditions.checkNotNull((Object)downloadConditions, (Object)"DownloadConditions can not be null");
            String string = this.zzj.getDownloadingModelHash(this.zzg);
            Integer n = this.getDownloadingModelStatusCode();
            if (string != null && string.equals((Object)modelInfo.getModelHash()) && n != null) {
                Integer n2 = this.getDownloadingModelStatusCode();
                if (n2 == null || n2 != 8 && n2 != 16) {
                    this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, false, this.zzg.getModelType(), zzlk.zzg);
                }
                zza.d("ModelDownloadManager", "New model is already in downloading, do nothing.");
                return null;
            }
            GmsLogger gmsLogger = zza;
            gmsLogger.d("ModelDownloadManager", "Need to download a new model.");
            this.removeOrCancelDownload();
            DownloadManager.Request request = new DownloadManager.Request(modelInfo.getModelUri());
            if (this.zzk.modelExistsLocally(modelInfo.getModelNameForPersist(), modelInfo.getModelType())) {
                gmsLogger.d("ModelDownloadManager", "Model update is enabled and have a previous downloaded model, use download condition");
                this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, false, modelInfo.getModelType(), zzlk.zzk);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                request.setRequiresCharging(downloadConditions.isChargingRequired());
            }
            if (!downloadConditions.isWifiRequired()) return this.zzn(request, modelInfo);
            request.setAllowedNetworkTypes(2);
            return this.zzn(request, modelInfo);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Task<Void> ensureModelDownloaded() {
        MlKitException mlKitException;
        ModelInfo modelInfo;
        block8 : {
            this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, false, ModelType.UNKNOWN, zzlk.zzb);
            try {
                modelInfo = this.zzg();
                mlKitException = null;
            }
            catch (MlKitException mlKitException2) {
                mlKitException = mlKitException2;
                modelInfo = null;
            }
            try {
                Integer n = this.getDownloadingModelStatusCode();
                Long l = this.getDownloadingId();
                if (!(this.modelExistsLocally() || n != null && n == 8)) {
                    if (n != null && n == 16) {
                        MlKitException mlKitException3 = this.zzl(l);
                        this.removeOrCancelDownload();
                        return Tasks.forException((Exception)mlKitException3);
                    }
                    if (n != null && (n == 4 || n == 2 || n == 1) && l != null && this.getDownloadingModelHash() != null) {
                        zzpr zzpr2 = this.zzi;
                        zzpi zzpi2 = zzpu.zzg();
                        RemoteModel remoteModel = this.zzg;
                        zzpr2.zzf(zzpi2, remoteModel, zzle.zza, false, remoteModel.getModelType(), zzlk.zzg);
                        return this.zzj(l);
                    }
                    break block8;
                }
                if (modelInfo == null) return Tasks.forResult(null);
                Long l2 = this.zzo(modelInfo, this.zzn);
                if (l2 != null) {
                    return this.zzj(l2);
                }
                zza.i("ModelDownloadManager", "Didn't schedule download for the updated model");
                return Tasks.forResult(null);
            }
            catch (MlKitException mlKitException4) {
                return Tasks.forException((Exception)new MlKitException("Failed to ensure the model is downloaded.", 13, (Throwable)mlKitException4));
            }
        }
        Long l = modelInfo == null ? null : this.zzo(modelInfo, this.zzn);
        if (l != null) return this.zzj(l);
        return Tasks.forException((Exception)new MlKitException("Failed to schedule the download task", 13, (Throwable)mlKitException));
    }

    /*
     * Exception decompiling
     */
    public ParcelFileDescriptor getDownloadedFile() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ALOAD : trying to set 1 previously set to 0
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

    public Long getDownloadingId() {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            Long l = this.zzj.getDownloadingModelId(this.zzg);
            return l;
        }
    }

    public String getDownloadingModelHash() {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            String string = this.zzj.getDownloadingModelHash(this.zzg);
            return string;
        }
    }

    /*
     * Exception decompiling
     */
    public Integer getDownloadingModelStatusCode() {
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

    public int getFailureReason(Long l) {
        int n;
        DownloadManager downloadManager = this.zzf;
        Cursor cursor = null;
        if (downloadManager != null) {
            if (l == null) {
                cursor = null;
            } else {
                DownloadManager.Query query = new DownloadManager.Query();
                long[] arrl = new long[]{l};
                cursor = downloadManager.query(query.setFilterById(arrl));
            }
        }
        if (cursor != null && cursor.moveToFirst() && (n = cursor.getColumnIndex("reason")) != -1) {
            return cursor.getInt(n);
        }
        return 0;
    }

    /*
     * Exception decompiling
     */
    public boolean isModelDownloadedAndValid() throws MlKitException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : ALOAD_0 : trying to set 1 previously set to 0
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

    public boolean modelExistsLocally() throws MlKitException {
        return this.zzk.modelExistsLocally(this.zzg.getUniqueModelNameForPersist(), this.zzh);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void removeOrCancelDownload() throws MlKitException {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            Long l = this.getDownloadingId();
            if (this.zzf != null && l != null) {
                Integer n;
                GmsLogger gmsLogger = zza;
                Objects.toString((Object)l);
                gmsLogger.d("ModelDownloadManager", "Cancel or remove existing downloading task: ".concat(l.toString()));
                DownloadManager downloadManager = this.zzf;
                long[] arrl = new long[]{l};
                if (downloadManager.remove(arrl) <= 0 && (n = this.getDownloadingModelStatusCode()) != null) {
                    return;
                }
                this.zzk.deleteTempFilesInPrivateFolder(this.zzg.getUniqueModelNameForPersist(), this.zzg.getModelType());
                this.zzj.clearDownloadingModelInfo(this.zzg);
                return;
            }
            return;
        }
    }

    public void setDownloadConditions(DownloadConditions downloadConditions) {
        Preconditions.checkNotNull((Object)downloadConditions, (Object)"DownloadConditions can not be null");
        this.zzn = downloadConditions;
    }

    public void updateLatestModelHashAndType(String string) throws MlKitException {
        RemoteModelDownloadManager remoteModelDownloadManager = this;
        synchronized (remoteModelDownloadManager) {
            this.zzj.setLatestModelHash(this.zzg, string);
            this.removeOrCancelDownload();
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final ModelInfo zzg() throws MlKitException {
        var20_1 = this;
        // MONITORENTER : var20_1
        var2_2 = this.modelExistsLocally();
        if (var2_2) {
            this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, false, this.zzg.getModelType(), zzlk.zzj);
        }
        if ((var3_3 = this.zzl) == null) throw new MlKitException("Please include com.google.mlkit:linkfirebase sdk as your dependency when you try to download from Firebase.", 14);
        var4_4 = var3_3.retrieveRemoteModelInfo(this.zzg);
        if (var4_4 == null) {
            // MONITOREXIT : var20_1
            return null;
        }
        var5_5 = this.zze;
        var6_6 = this.zzg;
        var7_7 = var4_4.getModelHash();
        if (var7_7.equals((Object)(var8_8 = SharedPrefManager.getInstance((MlKitContext)var5_5)).getIncompatibleModelHash(var6_6)) && CommonUtils.getAppVersion(var5_5.getApplicationContext()).equals((Object)var8_8.getPreviousAppVersion())) {
            RemoteModelDownloadManager.zza.e("ModelDownloadManager", "The model is incompatible with TFLite and the app is not upgraded, do not download");
            var9_9 = false;
        } else {
            var9_9 = true;
        }
        if (!var2_2) {
            this.zzj.clearLatestModelHash(this.zzg);
        }
        var10_10 = this.zze;
        var11_11 = this.zzg;
        var12_12 = var4_4.getModelHash().equals((Object)SharedPrefManager.getInstance((MlKitContext)var10_10).getLatestModelHash(var11_11));
        var13_13 = var12_12 ^ true;
        if (!var9_9) ** GOTO lbl31
        if (var2_2 && !var13_13) {
            var14_14 = false;
        } else {
            // MONITOREXIT : var20_1
            return var4_4;
lbl31: // 1 sources:
            var14_14 = var13_13;
        }
        if (var2_2 && var14_14 ^ var9_9) {
            // MONITOREXIT : var20_1
            return null;
        }
        var15_15 = this.zzg.getModelName();
        var16_16 = new StringBuilder();
        var16_16.append("The model ");
        var16_16.append(var15_15);
        var16_16.append(" is incompatible with TFLite runtime");
        throw new MlKitException(var16_16.toString(), 100);
    }

    public final File zzi(String string) throws MlKitException {
        GmsLogger gmsLogger = zza;
        gmsLogger.d("ModelDownloadManager", "Model downloaded successfully");
        this.zzi.zzf(zzpu.zzg(), this.zzg, zzle.zza, true, this.zzh, zzlk.zzh);
        ParcelFileDescriptor parcelFileDescriptor = this.getDownloadedFile();
        if (parcelFileDescriptor == null) {
            this.removeOrCancelDownload();
            return null;
        }
        gmsLogger.d("ModelDownloadManager", "moving downloaded model from external storage to private folder.");
        try {
            File file = this.zzm.moveModelToPrivateFolder(parcelFileDescriptor, string, this.zzg);
            return file;
        }
        finally {
            this.removeOrCancelDownload();
        }
    }
}

