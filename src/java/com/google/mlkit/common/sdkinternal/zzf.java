/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.TaskCompletionSource
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.Callable
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;

public final class zzf
implements Runnable {
    public final /* synthetic */ Callable zza;
    public final /* synthetic */ TaskCompletionSource zzb;

    public /* synthetic */ zzf(Callable callable, TaskCompletionSource taskCompletionSource) {
        this.zza = callable;
        this.zzb = taskCompletionSource;
    }

    public final void run() {
        Object object;
        Callable callable = this.zza;
        TaskCompletionSource taskCompletionSource = this.zzb;
        try {
            object = callable.call();
        }
        catch (Exception exception) {
            taskCompletionSource.setException((Exception)new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, exception));
            return;
        }
        catch (MlKitException mlKitException) {
            taskCompletionSource.setException((Exception)mlKitException);
            return;
        }
        taskCompletionSource.setResult(object);
        return;
    }
}

