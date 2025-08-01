/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Runnable
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.Future
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.core.DownloadFutureTask;
import com.mbridge.msdk.foundation.download.core.Downloader;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DownloadExecutor
extends ThreadPoolExecutor {
    DownloadExecutor(int n2, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(n2, n2 * 2, 15L, TimeUnit.MICROSECONDS, (BlockingQueue)new PriorityBlockingQueue(), threadFactory, rejectedExecutionHandler);
    }

    public Future<?> submit(Runnable runnable) {
        DownloadFutureTask downloadFutureTask = new DownloadFutureTask((Downloader)runnable);
        this.execute((Runnable)downloadFutureTask);
        return downloadFutureTask;
    }
}

