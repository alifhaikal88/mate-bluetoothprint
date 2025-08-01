/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.mlkit.common.sdkinternal.zzt
 *  com.google.mlkit.common.sdkinternal.zzu
 *  com.google.mlkit.common.sdkinternal.zzv
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Thread
 *  java.util.ArrayDeque
 *  java.util.Queue
 *  java.util.concurrent.Executor
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.zzt;
import com.google.mlkit.common.sdkinternal.zzu;
import com.google.mlkit.common.sdkinternal.zzv;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

public class TaskQueue {
    private final Object zza = new Object();
    private boolean zzb;
    private final Queue zzc = new ArrayDeque();
    private final AtomicReference zzd = new AtomicReference();

    static /* bridge */ /* synthetic */ AtomicReference zza(TaskQueue taskQueue) {
        return taskQueue.zzd;
    }

    static /* bridge */ /* synthetic */ void zzb(TaskQueue taskQueue) {
        taskQueue.zzc();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void zzc() {
        Object object;
        zzv zzv2;
        Object object2 = object = this.zza;
        synchronized (object2) {
            if (this.zzc.isEmpty()) {
                this.zzb = false;
                return;
            }
            zzv2 = (zzv)this.zzc.remove();
        }
        this.zzd(zzv2.zza, zzv2.zzb);
    }

    private final void zzd(Executor executor, Runnable runnable) {
        zzt zzt2 = new zzt(this, runnable);
        try {
            executor.execute((Runnable)zzt2);
            return;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            this.zzc();
            return;
        }
    }

    public void checkIsRunningOnCurrentThread() {
        Preconditions.checkState((boolean)Thread.currentThread().equals(this.zzd.get()));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void submit(Executor executor, Runnable runnable) {
        Object object;
        Object object2 = object = this.zza;
        synchronized (object2) {
            if (this.zzb) {
                this.zzc.add((Object)new zzv(executor, runnable, null));
                return;
            }
            this.zzb = true;
        }
        this.zzd(executor, runnable);
    }
}

