/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  com.google.android.gms.internal.mlkit_common.zzle
 *  com.google.android.gms.internal.mlkit_common.zzlk
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzps
 *  com.google.android.gms.internal.mlkit_common.zzpt
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  com.google.mlkit.common.model.RemoteModel
 *  com.google.mlkit.common.sdkinternal.ModelType
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.google.mlkit.common.sdkinternal.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.mlkit_common.zzle;
import com.google.android.gms.internal.mlkit_common.zzlk;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzps;
import com.google.android.gms.internal.mlkit_common.zzpt;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.zzc;

final class zzd
extends BroadcastReceiver {
    final /* synthetic */ RemoteModelDownloadManager zza;
    private final long zzb;
    private final TaskCompletionSource zzc;

    /* synthetic */ zzd(RemoteModelDownloadManager remoteModelDownloadManager, long l2, TaskCompletionSource taskCompletionSource, zzc zzc2) {
        this.zza = remoteModelDownloadManager;
        this.zzb = l2;
        this.zzc = taskCompletionSource;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void onReceive(Context context, Intent intent) {
        long l2;
        Integer n2;
        block10 : {
            RemoteModelDownloadManager remoteModelDownloadManager;
            l2 = intent.getLongExtra("extra_download_id", -1L);
            if (l2 != this.zzb) {
                return;
            }
            n2 = this.zza.getDownloadingModelStatusCode();
            RemoteModelDownloadManager remoteModelDownloadManager2 = remoteModelDownloadManager = this.zza;
            // MONITORENTER : remoteModelDownloadManager2
            RemoteModelDownloadManager.zzf((RemoteModelDownloadManager)this.zza).getApplicationContext().unregisterReceiver((BroadcastReceiver)this);
            break block10;
            catch (IllegalArgumentException illegalArgumentException) {
                RemoteModelDownloadManager.zzc().w("ModelDownloadManager", "Exception thrown while trying to unregister the broadcast receiver for the download", (Throwable)illegalArgumentException);
            }
        }
        RemoteModelDownloadManager.zza((RemoteModelDownloadManager)this.zza).remove(this.zzb);
        RemoteModelDownloadManager.zzb((RemoteModelDownloadManager)this.zza).remove(this.zzb);
        // MONITOREXIT : remoteModelDownloadManager2
        if (n2 != null) {
            if (n2 == 16) {
                zzpr zzpr2 = RemoteModelDownloadManager.zzh((RemoteModelDownloadManager)this.zza);
                zzpi zzpi2 = zzpu.zzg();
                RemoteModelDownloadManager remoteModelDownloadManager3 = this.zza;
                RemoteModel remoteModel = RemoteModelDownloadManager.zze((RemoteModelDownloadManager)remoteModelDownloadManager3);
                Long l3 = l2;
                zzpr2.zze(zzpi2, remoteModel, false, remoteModelDownloadManager3.getFailureReason(l3));
                this.zzc.setException((Exception)RemoteModelDownloadManager.zzd((RemoteModelDownloadManager)this.zza, (Long)l3));
                return;
            }
            if (n2 == 8) {
                zzpr zzpr3 = RemoteModelDownloadManager.zzh((RemoteModelDownloadManager)this.zza);
                zzpi zzpi3 = zzpu.zzg();
                RemoteModel remoteModel = RemoteModelDownloadManager.zze((RemoteModelDownloadManager)this.zza);
                zzps zzps2 = zzpt.zzh();
                zzps2.zzb(zzle.zza);
                zzps2.zze(true);
                zzps2.zzd(RemoteModelDownloadManager.zze((RemoteModelDownloadManager)this.zza).getModelType());
                zzps2.zza(zzlk.zzh);
                zzpr3.zzg(zzpi3, remoteModel, zzps2.zzh());
                this.zzc.setResult(null);
                return;
            }
        }
        RemoteModelDownloadManager.zzh((RemoteModelDownloadManager)this.zza).zze(zzpu.zzg(), RemoteModelDownloadManager.zze((RemoteModelDownloadManager)this.zza), false, 0);
        this.zzc.setException((Exception)new MlKitException("Model downloading failed", 13));
    }
}

