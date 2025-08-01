/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Thread
 *  java.util.concurrent.ThreadFactory
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.zzi;
import java.util.concurrent.ThreadFactory;

public final class zzj
implements ThreadFactory {
    public final /* synthetic */ ThreadFactory zza;

    public /* synthetic */ zzj(ThreadFactory threadFactory) {
        this.zza = threadFactory;
    }

    public final Thread newThread(Runnable runnable) {
        return this.zza.newThread((Runnable)new zzi(runnable));
    }
}

