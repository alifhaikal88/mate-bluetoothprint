/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.MlKitThreadPool;

public final class zzk
implements Runnable {
    public final /* synthetic */ Runnable zza;

    public /* synthetic */ zzk(Runnable runnable) {
        this.zza = runnable;
    }

    public final void run() {
        MlKitThreadPool.zzc(this.zza);
    }
}

