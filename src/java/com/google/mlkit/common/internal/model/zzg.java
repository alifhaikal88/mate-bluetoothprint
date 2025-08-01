/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzke
 *  com.google.android.gms.internal.mlkit_common.zzkg
 *  com.google.android.gms.internal.mlkit_common.zzkv
 *  com.google.android.gms.internal.mlkit_common.zzkx
 *  com.google.android.gms.internal.mlkit_common.zzlf
 *  com.google.android.gms.internal.mlkit_common.zzlg
 *  com.google.android.gms.internal.mlkit_common.zzlo
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.internal.mlkit_common.zzqc
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.SuccessContinuation
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  com.google.android.gms.tasks.Tasks
 *  com.google.mlkit.common.sdkinternal.MLTaskExecutor
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Set
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzke;
import com.google.android.gms.internal.mlkit_common.zzkg;
import com.google.android.gms.internal.mlkit_common.zzkv;
import com.google.android.gms.internal.mlkit_common.zzkx;
import com.google.android.gms.internal.mlkit_common.zzlf;
import com.google.android.gms.internal.mlkit_common.zzlg;
import com.google.android.gms.internal.mlkit_common.zzlo;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.internal.model.zza;
import com.google.mlkit.common.internal.model.zzb;
import com.google.mlkit.common.internal.model.zzc;
import com.google.mlkit.common.internal.model.zzd;
import com.google.mlkit.common.internal.model.zze;
import com.google.mlkit.common.internal.model.zzf;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.ModelValidator;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class zzg
implements RemoteModelManagerInterface {
    private final MlKitContext zza;
    private final zzpr zzb;

    public zzg(MlKitContext mlKitContext) {
        zzpr zzpr2 = zzqc.zzb((String)"common");
        this.zza = mlKitContext;
        this.zzb = zzpr2;
    }

    private final RemoteModelDownloadManager zze(CustomRemoteModel customRemoteModel) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.zza, customRemoteModel, null, new ModelFileHelper(this.zza), new zza(this.zza, customRemoteModel.getUniqueModelNameForPersist()));
        MlKitContext mlKitContext = this.zza;
        return RemoteModelDownloadManager.getInstance((MlKitContext)mlKitContext, (RemoteModel)customRemoteModel, (ModelFileHelper)new ModelFileHelper(mlKitContext), (RemoteModelFileManager)remoteModelFileManager, (ModelInfoRetrieverInterop)((ModelInfoRetrieverInterop)mlKitContext.get(ModelInfoRetrieverInterop.class)));
    }

    public final Task<Set<CustomRemoteModel>> getDownloadedModels() {
        return Tasks.forException((Exception)new MlKitException("Custom Remote model does not support listing downloaded models", 12));
    }

    final /* synthetic */ Boolean zza(CustomRemoteModel customRemoteModel) throws Exception {
        return this.zze(customRemoteModel).isModelDownloadedAndValid();
    }

    final /* synthetic */ void zzb(CustomRemoteModel customRemoteModel, TaskCompletionSource taskCompletionSource) {
        try {
            new ModelFileHelper(this.zza).deleteAllModels(ModelType.CUSTOM, (String)Preconditions.checkNotNull((Object)customRemoteModel.getModelName()));
        }
        catch (RuntimeException runtimeException) {
            taskCompletionSource.setException((Exception)new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, runtimeException));
            return;
        }
        taskCompletionSource.setResult(null);
    }

    final /* synthetic */ void zzc(Task task) {
        boolean bl = task.isSuccessful();
        zzpr zzpr2 = this.zzb;
        zzlg zzlg2 = new zzlg();
        zzke zzke2 = new zzke();
        zzke2.zzb(zzlo.zzb);
        zzke2.zza(Boolean.valueOf((boolean)bl));
        zzlg2.zze(zzke2.zzc());
        zzpr2.zzd(zzpu.zzf((zzlg)zzlg2), zzlf.zzaZ);
    }

    final /* synthetic */ void zzd(Task task) {
        boolean bl = (Boolean)task.getResult();
        zzpr zzpr2 = this.zzb;
        zzlg zzlg2 = new zzlg();
        zzkv zzkv2 = new zzkv();
        zzkv2.zzb(zzlo.zzb);
        zzkv2.zza(Boolean.valueOf((boolean)bl));
        zzlg2.zzg(zzkv2.zzc());
        zzpr2.zzd(zzpu.zzf((zzlg)zzlg2), zzlf.zzaY);
    }
}

