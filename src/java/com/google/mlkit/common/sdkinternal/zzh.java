/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import java.util.concurrent.Executor;

final class zzh
extends Enum
implements Executor {
    public static final /* enum */ zzh zza;
    private static final /* synthetic */ zzh[] zzb;

    static {
        zzh zzh2;
        zza = zzh2 = new zzh("INSTANCE", 0);
        zzb = new zzh[]{zzh2};
    }

    public static zzh[] values() {
        return (zzh[])zzb.clone();
    }

    public final void execute(Runnable runnable) {
        MLTaskExecutor.zza(MLTaskExecutor.getInstance()).post(runnable);
    }
}

