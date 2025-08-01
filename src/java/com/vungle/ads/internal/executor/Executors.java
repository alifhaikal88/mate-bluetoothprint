/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  java.lang.Object
 *  kotlin.Metadata
 */
package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import kotlin.Metadata;

@Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005\u00a8\u0006\u0012"}, d2={"Lcom/vungle/ads/internal/executor/Executors;", "", "backgroundExecutor", "Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "getBackgroundExecutor", "()Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "downloaderExecutor", "getDownloaderExecutor", "ioExecutor", "getIoExecutor", "jobExecutor", "getJobExecutor", "loggerExecutor", "getLoggerExecutor", "offloadExecutor", "getOffloadExecutor", "uaExecutor", "getUaExecutor", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface Executors {
    public VungleThreadPoolExecutor getBackgroundExecutor();

    public VungleThreadPoolExecutor getDownloaderExecutor();

    public VungleThreadPoolExecutor getIoExecutor();

    public VungleThreadPoolExecutor getJobExecutor();

    public VungleThreadPoolExecutor getLoggerExecutor();

    public VungleThreadPoolExecutor getOffloadExecutor();

    public VungleThreadPoolExecutor getUaExecutor();
}

