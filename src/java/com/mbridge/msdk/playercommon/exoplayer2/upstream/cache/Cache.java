/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.NavigableSet
 *  java.util.Set
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataMutations;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

public interface Cache {
    public NavigableSet<CacheSpan> addListener(String var1, Listener var2);

    public void applyContentMetadataMutations(String var1, ContentMetadataMutations var2) throws CacheException;

    public void commitFile(File var1) throws CacheException;

    public long getCacheSpace();

    public long getCachedLength(String var1, long var2, long var4);

    public NavigableSet<CacheSpan> getCachedSpans(String var1);

    public long getContentLength(String var1);

    public ContentMetadata getContentMetadata(String var1);

    public Set<String> getKeys();

    public boolean isCached(String var1, long var2, long var4);

    public void release() throws CacheException;

    public void releaseHoleSpan(CacheSpan var1);

    public void removeListener(String var1, Listener var2);

    public void removeSpan(CacheSpan var1) throws CacheException;

    public void setContentLength(String var1, long var2) throws CacheException;

    public File startFile(String var1, long var2, long var4) throws CacheException;

    public CacheSpan startReadWrite(String var1, long var2) throws InterruptedException, CacheException;

    public CacheSpan startReadWriteNonBlocking(String var1, long var2) throws CacheException;

    public static class CacheException
    extends IOException {
        public CacheException(String string2) {
            super(string2);
        }

        public CacheException(Throwable throwable) {
            super(throwable);
        }
    }

    public static interface Listener {
        public void onSpanAdded(Cache var1, CacheSpan var2);

        public void onSpanRemoved(Cache var1, CacheSpan var2);

        public void onSpanTouched(Cache var1, CacheSpan var2, CacheSpan var3);
    }

}

