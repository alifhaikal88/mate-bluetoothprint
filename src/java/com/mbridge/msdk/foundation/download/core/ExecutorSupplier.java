/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.download.core.DownloadExecutor
 *  java.lang.Object
 *  java.util.concurrent.ExecutorService
 */
package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.core.DownloadExecutor;
import java.util.concurrent.ExecutorService;

public interface ExecutorSupplier {
    public ExecutorService getBackgroundTasks();

    public ExecutorService getDownloadResultTasks();

    public DownloadExecutor getDownloadTasks();

    public ExecutorService getLruCacheThreadTasks();
}

