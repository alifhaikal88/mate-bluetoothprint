/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  java.io.Closeable
 *  java.lang.Object
 *  java.lang.Thread
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.TaskQueue;
import com.google.mlkit.common.sdkinternal.zzw;
import java.io.Closeable;

final class zzx
implements Closeable {
    final /* synthetic */ TaskQueue zza;

    /* synthetic */ zzx(TaskQueue taskQueue, zzw zzw2) {
        this.zza = taskQueue;
        boolean bl = (Thread)TaskQueue.zza(taskQueue).getAndSet((Object)Thread.currentThread()) == null;
        Preconditions.checkState((boolean)bl);
    }

    public final void close() {
        TaskQueue.zza(this.zza).set(null);
        TaskQueue.zzb(this.zza);
    }
}

