/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_common.zzbh
 *  com.google.mlkit.common.sdkinternal.zzj
 *  com.google.mlkit.common.sdkinternal.zzk
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.ThreadLocal
 *  java.util.ArrayDeque
 *  java.util.Deque
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzbh;
import com.google.mlkit.common.sdkinternal.zzj;
import com.google.mlkit.common.sdkinternal.zzk;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class MlKitThreadPool
extends zzbh {
    private static final ThreadLocal zza = new ThreadLocal();
    private final ThreadPoolExecutor zzb;

    public MlKitThreadPool() {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        int n2 = Runtime.getRuntime().availableProcessors();
        this.zzb = threadPoolExecutor = new ThreadPoolExecutor(n2, n2, 60L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue(), (ThreadFactory)new zzj(threadFactory));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static /* synthetic */ void zzc(Runnable runnable) {
        MlKitThreadPool.zze((Deque)zza.get(), runnable);
    }

    static /* synthetic */ void zzd(Runnable runnable) {
        zza.set((Object)new ArrayDeque());
        runnable.run();
    }

    private static void zze(Deque deque, Runnable runnable) {
        Preconditions.checkNotNull((Object)deque);
        deque.add((Object)runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
            } while ((runnable = (Runnable)deque.peekFirst()) != null);
        }
    }

    public final void execute(Runnable runnable) {
        Deque deque = (Deque)zza.get();
        if (deque != null && deque.size() <= 1) {
            MlKitThreadPool.zze(deque, runnable);
            return;
        }
        this.zzb.execute((Runnable)new zzk(runnable));
    }

    protected final /* synthetic */ Object zza() {
        return this.zzb;
    }

    protected final ExecutorService zzb() {
        return this.zzb;
    }
}

