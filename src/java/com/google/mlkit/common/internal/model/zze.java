/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.util.concurrent.Callable
 */
package com.google.mlkit.common.internal.model;

import com.google.mlkit.common.internal.model.zzg;
import com.google.mlkit.common.model.CustomRemoteModel;
import java.util.concurrent.Callable;

public final class zze
implements Callable {
    public final /* synthetic */ zzg zza;
    public final /* synthetic */ CustomRemoteModel zzb;

    public /* synthetic */ zze(zzg zzg2, CustomRemoteModel customRemoteModel) {
        this.zza = zzg2;
        this.zzb = customRemoteModel;
    }

    public final Object call() {
        return this.zza.zza(this.zzb);
    }
}

