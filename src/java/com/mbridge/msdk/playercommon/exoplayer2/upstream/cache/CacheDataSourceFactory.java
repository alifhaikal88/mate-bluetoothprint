/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink$Factory
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.FileDataSourceFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSinkFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource$EventListener
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.FileDataSourceFactory;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSinkFactory;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSource;

public final class CacheDataSourceFactory
implements DataSource.Factory {
    private final Cache cache;
    private final DataSource.Factory cacheReadDataSourceFactory;
    private final DataSink.Factory cacheWriteDataSinkFactory;
    private final CacheDataSource.EventListener eventListener;
    private final int flags;
    private final DataSource.Factory upstreamFactory;

    public CacheDataSourceFactory(Cache cache, DataSource.Factory factory) {
        this(cache, factory, 0);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.Factory factory, int n2) {
        this(cache, factory, n2, 0x200000L);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.Factory factory, int n2, long l2) {
        this(cache, factory, (DataSource.Factory)new FileDataSourceFactory(), (DataSink.Factory)new CacheDataSinkFactory(cache, l2), n2, null);
    }

    public CacheDataSourceFactory(Cache cache, DataSource.Factory factory, DataSource.Factory factory2, DataSink.Factory factory3, int n2, CacheDataSource.EventListener eventListener) {
        this.cache = cache;
        this.upstreamFactory = factory;
        this.cacheReadDataSourceFactory = factory2;
        this.cacheWriteDataSinkFactory = factory3;
        this.flags = n2;
        this.eventListener = eventListener;
    }

    public final CacheDataSource createDataSource() {
        Cache cache = this.cache;
        DataSource dataSource = this.upstreamFactory.createDataSource();
        DataSource dataSource2 = this.cacheReadDataSourceFactory.createDataSource();
        DataSink.Factory factory = this.cacheWriteDataSinkFactory;
        DataSink dataSink = factory != null ? factory.createDataSink() : null;
        CacheDataSource cacheDataSource = new CacheDataSource(cache, dataSource, dataSource2, dataSink, this.flags, this.eventListener);
        return cacheDataSource;
    }
}

