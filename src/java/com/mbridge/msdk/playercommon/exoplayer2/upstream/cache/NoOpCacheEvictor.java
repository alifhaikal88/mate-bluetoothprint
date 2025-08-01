/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan;

public final class NoOpCacheEvictor
implements CacheEvictor {
    public final void onCacheInitialized() {
    }

    public final void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
    }

    public final void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
    }

    public final void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    public final void onStartFile(Cache cache, String string, long l2, long l3) {
    }
}

