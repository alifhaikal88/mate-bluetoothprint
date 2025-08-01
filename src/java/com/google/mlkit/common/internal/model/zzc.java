/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.internal.model.zzg;
import com.google.mlkit.common.model.CustomRemoteModel;

public final class zzc
implements Runnable {
    public final /* synthetic */ zzg zza;
    public final /* synthetic */ CustomRemoteModel zzb;
    public final /* synthetic */ TaskCompletionSource zzc;

    public /* synthetic */ zzc(zzg zzg2, CustomRemoteModel customRemoteModel, TaskCompletionSource taskCompletionSource) {
        this.zza = zzg2;
        this.zzb = customRemoteModel;
        this.zzc = taskCompletionSource;
    }

    public final void run() {
        this.zza.zzb(this.zzb, this.zzc);
    }
}

