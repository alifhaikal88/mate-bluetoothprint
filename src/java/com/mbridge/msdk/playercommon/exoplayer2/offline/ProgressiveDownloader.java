/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource
 *  com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.Downloader;
import com.mbridge.msdk.playercommon.exoplayer2.offline.DownloaderConstructorHelper;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ProgressiveDownloader
implements Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    private final Cache cache;
    private final CacheUtil.CachingCounters cachingCounters;
    private final CacheDataSource dataSource;
    private final DataSpec dataSpec;
    private final AtomicBoolean isCanceled;
    private final PriorityTaskManager priorityTaskManager;

    public ProgressiveDownloader(Uri uri, String string, DownloaderConstructorHelper downloaderConstructorHelper) {
        DataSpec dataSpec;
        this.dataSpec = dataSpec = new DataSpec(uri, 0L, -1L, string, 0);
        this.cache = downloaderConstructorHelper.getCache();
        this.dataSource = downloaderConstructorHelper.buildCacheDataSource(false);
        this.priorityTaskManager = downloaderConstructorHelper.getPriorityTaskManager();
        this.cachingCounters = new CacheUtil.CachingCounters();
        this.isCanceled = new AtomicBoolean();
    }

    @Override
    public final void cancel() {
        this.isCanceled.set(true);
    }

    @Override
    public final void download() throws InterruptedException, IOException {
        this.priorityTaskManager.add(-1000);
        try {
            CacheUtil.cache(this.dataSpec, this.cache, this.dataSource, new byte[131072], this.priorityTaskManager, -1000, this.cachingCounters, this.isCanceled, true);
            return;
        }
        finally {
            this.priorityTaskManager.remove(-1000);
        }
    }

    @Override
    public final float getDownloadPercentage() {
        long l2 = this.cachingCounters.contentLength;
        if (l2 == -1L) {
            return -1.0f;
        }
        return 100.0f * (float)this.cachingCounters.totalCachedBytes() / (float)l2;
    }

    @Override
    public final long getDownloadedBytes() {
        return this.cachingCounters.totalCachedBytes();
    }

    @Override
    public final void remove() {
        CacheUtil.remove(this.cache, CacheUtil.getKey(this.dataSpec));
    }
}

