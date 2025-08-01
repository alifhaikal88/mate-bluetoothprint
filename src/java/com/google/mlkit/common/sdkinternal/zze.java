/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.mlkit.common.sdkinternal.CloseGuard;

public final class zze
implements Runnable {
    public final /* synthetic */ CloseGuard zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzpr zzc;
    public final /* synthetic */ Runnable zzd;

    public /* synthetic */ zze(CloseGuard closeGuard, int n, zzpr zzpr2, Runnable runnable) {
        this.zza = closeGuard;
        this.zzb = n;
        this.zzc = zzpr2;
        this.zzd = runnable;
    }

    public final void run() {
        this.zza.zza(this.zzb, this.zzc, this.zzd);
    }
}

