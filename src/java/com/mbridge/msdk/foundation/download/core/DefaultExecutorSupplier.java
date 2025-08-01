/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.download.core.DownloadExecutor
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.download.core.DownloadExecutor;
import com.mbridge.msdk.foundation.download.core.ExecutorSupplier;
import com.mbridge.msdk.foundation.download.core.PriorityThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

public class DefaultExecutorSupplier
implements ExecutorSupplier {
    private int DEFAULT_MAX_NUM_THREADS = 10;
    private final ExecutorService backgroundExecutor;
    private final ExecutorService downloadResultExecutor;
    private final DownloadExecutor networkExecutor;

    DefaultExecutorSupplier() {
        c c2 = d.a().g(b.d().h());
        if (c2 != null) {
            int n2;
            this.DEFAULT_MAX_NUM_THREADS = n2 = c2.a();
            if (n2 <= 0) {
                this.DEFAULT_MAX_NUM_THREADS = 10;
            }
        }
        PriorityThreadFactory priorityThreadFactory = new PriorityThreadFactory(10);
        ThreadPoolExecutor.DiscardPolicy discardPolicy = new ThreadPoolExecutor.DiscardPolicy();
        this.networkExecutor = new DownloadExecutor(this.DEFAULT_MAX_NUM_THREADS, (ThreadFactory)priorityThreadFactory, (RejectedExecutionHandler)discardPolicy);
        this.backgroundExecutor = Executors.newSingleThreadExecutor();
        this.downloadResultExecutor = Executors.newSingleThreadExecutor();
    }

    @Override
    public ExecutorService getBackgroundTasks() {
        return this.backgroundExecutor;
    }

    @Override
    public ExecutorService getDownloadResultTasks() {
        return this.downloadResultExecutor;
    }

    @Override
    public DownloadExecutor getDownloadTasks() {
        return this.networkExecutor;
    }

    @Override
    public ExecutorService getLruCacheThreadTasks() {
        return this.backgroundExecutor;
    }
}

