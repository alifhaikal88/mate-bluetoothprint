/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzpb
 *  com.google.android.gms.tasks.CancellationToken
 *  com.google.android.gms.tasks.CancellationTokenSource
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  com.google.android.gms.tasks.Tasks
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzpb;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.TaskQueue;
import com.google.mlkit.common.sdkinternal.zzl;
import com.google.mlkit.common.sdkinternal.zzm;
import com.google.mlkit.common.sdkinternal.zzn;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class ModelResource {
    protected final TaskQueue taskQueue;
    private final AtomicInteger zza = new AtomicInteger(0);
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    public ModelResource() {
        this.taskQueue = new TaskQueue();
    }

    protected ModelResource(TaskQueue taskQueue) {
        this.taskQueue = taskQueue;
    }

    public <T> Task<T> callAfterLoad(Executor executor, Callable<T> callable, CancellationToken cancellationToken) {
        boolean bl = this.zza.get() > 0;
        Preconditions.checkState((boolean)bl);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        zzm zzm2 = new zzm(executor, cancellationToken, cancellationTokenSource, taskCompletionSource);
        TaskQueue taskQueue = this.taskQueue;
        zzn zzn2 = new zzn(this, cancellationToken, cancellationTokenSource, callable, taskCompletionSource);
        taskQueue.submit(zzm2, zzn2);
        return taskCompletionSource.getTask();
    }

    public boolean isLoaded() {
        return this.zzb.get();
    }

    public abstract void load() throws MlKitException;

    public void pin() {
        this.zza.incrementAndGet();
    }

    protected abstract void release();

    public void unpin(Executor executor) {
        this.unpinWithTask(executor);
    }

    public Task<Void> unpinWithTask(Executor executor) {
        boolean bl = this.zza.get() > 0;
        Preconditions.checkState((boolean)bl);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.taskQueue.submit(executor, new zzl(this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final /* synthetic */ void zza(CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        if (cancellationToken.isCancellationRequested()) {
            cancellationTokenSource.cancel();
            return;
        }
        try {
            Object object;
            try {
                if (!this.zzb.get()) {
                    this.load();
                    this.zzb.set(true);
                }
                if (cancellationToken.isCancellationRequested()) {
                    cancellationTokenSource.cancel();
                    return;
                }
                object = callable.call();
            }
            catch (RuntimeException runtimeException) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, runtimeException);
            }
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
                return;
            }
            taskCompletionSource.setResult(object);
            return;
        }
        catch (Exception exception) {}
        if (cancellationToken.isCancellationRequested()) {
            cancellationTokenSource.cancel();
            return;
        }
        taskCompletionSource.setException(exception);
    }

    final /* synthetic */ void zzb(TaskCompletionSource taskCompletionSource) {
        int n = this.zza.decrementAndGet();
        boolean bl = n >= 0;
        Preconditions.checkState((boolean)bl);
        if (n == 0) {
            this.release();
            this.zzb.set(false);
        }
        zzpb.zza();
        taskCompletionSource.setResult(null);
    }
}

