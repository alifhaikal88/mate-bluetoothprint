/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.sdkinternal.ModelResource;

public final class zzl
implements Runnable {
    public final /* synthetic */ ModelResource zza;
    public final /* synthetic */ TaskCompletionSource zzb;

    public /* synthetic */ zzl(ModelResource modelResource, TaskCompletionSource taskCompletionSource) {
        this.zza = modelResource;
        this.zzb = taskCompletionSource;
    }

    public final void run() {
        this.zza.zzb(this.zzb);
    }
}

