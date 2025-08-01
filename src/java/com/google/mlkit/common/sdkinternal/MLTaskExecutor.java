/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  com.google.android.gms.internal.mlkit_common.zza
 *  com.google.android.gms.internal.mlkit_common.zzbi
 *  com.google.android.gms.tasks.Continuation
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.mlkit_common.zza;
import com.google.android.gms.internal.mlkit_common.zzbi;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.sdkinternal.zzf;
import com.google.mlkit.common.sdkinternal.zzg;
import com.google.mlkit.common.sdkinternal.zzh;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public class MLTaskExecutor {
    private static final Object zza = new Object();
    private static MLTaskExecutor zzb;
    private final Handler zzc;

    private MLTaskExecutor(Looper looper) {
        this.zzc = new zza(looper);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MLTaskExecutor getInstance() {
        Object object;
        Object object2 = object = zza;
        synchronized (object2) {
            if (zzb != null) return zzb;
            HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
            handlerThread.start();
            zzb = new MLTaskExecutor(handlerThread.getLooper());
            return zzb;
        }
    }

    public static Executor workerThreadExecutor() {
        return zzh.zza;
    }

    static /* bridge */ /* synthetic */ Handler zza(MLTaskExecutor mLTaskExecutor) {
        return mLTaskExecutor.zzc;
    }

    public Handler getHandler() {
        return this.zzc;
    }

    public <ResultT> Task<ResultT> scheduleCallable(Callable<ResultT> callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.scheduleRunnable(new zzf(callable, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public void scheduleRunnable(Runnable runnable) {
        MLTaskExecutor.workerThreadExecutor().execute(runnable);
    }

    public void scheduleRunnableDelayed(Runnable runnable, long l) {
        this.zzc.postDelayed(runnable, l);
    }

    public <ResultT> Task<ResultT> scheduleTaskCallable(Callable<Task<ResultT>> callable) {
        return this.scheduleCallable(callable).continueWithTask(zzbi.zza(), (Continuation)zzg.zza);
    }
}

