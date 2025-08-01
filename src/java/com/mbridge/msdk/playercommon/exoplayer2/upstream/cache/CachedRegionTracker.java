/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache$Listener
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.NavigableSet
 *  java.util.TreeSet
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public final class CachedRegionTracker
implements Cache.Listener {
    public static final int CACHED_TO_END = -2;
    public static final int NOT_CACHED = -1;
    private static final String TAG = "CachedRegionTracker";
    private final Cache cache;
    private final String cacheKey;
    private final ChunkIndex chunkIndex;
    private final Region lookupRegion;
    private final TreeSet<Region> regions;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CachedRegionTracker(Cache cache, String string, ChunkIndex chunkIndex) {
        this.cache = cache;
        this.cacheKey = string;
        this.chunkIndex = chunkIndex;
        this.regions = new TreeSet();
        this.lookupRegion = new Region(0L, 0L);
        CachedRegionTracker cachedRegionTracker = this;
        synchronized (cachedRegionTracker) {
            Iterator iterator = cache.addListener(string, (Cache.Listener)this).descendingIterator();
            while (iterator.hasNext()) {
                this.mergeSpan((CacheSpan)iterator.next());
            }
            return;
        }
    }

    private void mergeSpan(CacheSpan cacheSpan) {
        Region region = new Region(cacheSpan.position, cacheSpan.position + cacheSpan.length);
        Region region2 = (Region)this.regions.floor((Object)region);
        Region region3 = (Region)this.regions.ceiling((Object)region);
        boolean bl = this.regionsConnect(region2, region);
        if (this.regionsConnect(region, region3)) {
            if (bl) {
                region2.endOffset = region3.endOffset;
                region2.endOffsetIndex = region3.endOffsetIndex;
            } else {
                region.endOffset = region3.endOffset;
                region.endOffsetIndex = region3.endOffsetIndex;
                this.regions.add((Object)region);
            }
            this.regions.remove((Object)region3);
            return;
        }
        if (bl) {
            int n2;
            long[] arrl;
            region2.endOffset = region.endOffset;
            int n3 = region2.endOffsetIndex;
            while (n3 < -1 + this.chunkIndex.length && (arrl = this.chunkIndex.offsets)[n2 = n3 + 1] <= region2.endOffset) {
                n3 = n2;
            }
            region2.endOffsetIndex = n3;
            return;
        }
        int n4 = Arrays.binarySearch((long[])this.chunkIndex.offsets, (long)region.endOffset);
        if (n4 < 0) {
            n4 = -2 + -n4;
        }
        region.endOffsetIndex = n4;
        this.regions.add((Object)region);
    }

    private boolean regionsConnect(Region region, Region region2) {
        return region != null && region2 != null && region.endOffset == region2.startOffset;
    }

    public final int getRegionEndTimeMs(long l2) {
        CachedRegionTracker cachedRegionTracker = this;
        synchronized (cachedRegionTracker) {
            block6 : {
                long l3;
                int n2;
                long l4;
                this.lookupRegion.startOffset = l2;
                Region region = (Region)this.regions.floor((Object)this.lookupRegion);
                if (region == null) break block6;
                if (l2 > region.endOffset || region.endOffsetIndex == -1) break block6;
                int n3 = region.endOffsetIndex;
                if (n3 == -1 + this.chunkIndex.length && (l3 = region.endOffset) == (l4 = this.chunkIndex.offsets[n3]) + (long)(n2 = this.chunkIndex.sizes[n3])) {
                    return -2;
                }
                long l5 = (this.chunkIndex.durationsUs[n3] * (region.endOffset - this.chunkIndex.offsets[n3]) / (long)this.chunkIndex.sizes[n3] + this.chunkIndex.timesUs[n3]) / 1000L;
                int n4 = (int)l5;
                return n4;
            }
            return -1;
        }
    }

    public final void onSpanAdded(Cache cache, CacheSpan cacheSpan) {
        CachedRegionTracker cachedRegionTracker = this;
        synchronized (cachedRegionTracker) {
            this.mergeSpan(cacheSpan);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onSpanRemoved(Cache cache, CacheSpan cacheSpan) {
        CachedRegionTracker cachedRegionTracker = this;
        synchronized (cachedRegionTracker) {
            Region region = new Region(cacheSpan.position, cacheSpan.position + cacheSpan.length);
            Region region2 = (Region)this.regions.floor((Object)region);
            if (region2 == null) {
                Log.e((String)TAG, (String)"Removed a span we were not aware of");
                return;
            }
            this.regions.remove((Object)region2);
            if (region2.startOffset < region.startOffset) {
                Region region3 = new Region(region2.startOffset, region.startOffset);
                int n2 = Arrays.binarySearch((long[])this.chunkIndex.offsets, (long)region3.endOffset);
                if (n2 < 0) {
                    n2 = -2 + -n2;
                }
                region3.endOffsetIndex = n2;
                this.regions.add((Object)region3);
            }
            if (region2.endOffset > region.endOffset) {
                Region region4 = new Region(1L + region.endOffset, region2.endOffset);
                region4.endOffsetIndex = region2.endOffsetIndex;
                this.regions.add((Object)region4);
            }
            return;
        }
    }

    public final void onSpanTouched(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    public final void release() {
        this.cache.removeListener(this.cacheKey, (Cache.Listener)this);
    }

    private static class Region
    implements Comparable<Region> {
        public long endOffset;
        public int endOffsetIndex;
        public long startOffset;

        public Region(long l2, long l3) {
            this.startOffset = l2;
            this.endOffset = l3;
        }

        public int compareTo(Region region) {
            long l2 = this.startOffset;
            long l3 = region.startOffset;
            if (l2 < l3) {
                return -1;
            }
            return l2 != l3;
        }
    }

}

