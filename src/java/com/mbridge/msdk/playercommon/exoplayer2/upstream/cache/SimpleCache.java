/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache$CacheException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache$Listener
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataInternal
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataMutations
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.SimpleCacheSpan
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.File
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.NavigableSet
 *  java.util.Set
 *  java.util.TreeSet
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheEvictor;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataInternal;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadataMutations;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.SimpleCacheSpan;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public final class SimpleCache
implements Cache {
    private static final String TAG = "SimpleCache";
    private static boolean cacheFolderLockingDisabled;
    private static final HashSet<File> lockedCacheDirs;
    private final File cacheDir;
    private final CacheEvictor evictor;
    private final CachedContentIndex index;
    private final HashMap<String, ArrayList<Cache.Listener>> listeners;
    private boolean released;
    private long totalSpace;

    static {
        lockedCacheDirs = new HashSet();
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor) {
        this(file, cacheEvictor, null, false);
    }

    SimpleCache(File file, CacheEvictor cacheEvictor, CachedContentIndex cachedContentIndex) {
        if (SimpleCache.lockFolder(file)) {
            this.cacheDir = file;
            this.evictor = cacheEvictor;
            this.index = cachedContentIndex;
            this.listeners = new HashMap();
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("SimpleCache.initialize()"){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    SimpleCache simpleCache;
                    SimpleCache simpleCache2 = simpleCache = SimpleCache.this;
                    synchronized (simpleCache2) {
                        conditionVariable.open();
                        SimpleCache.this.initialize();
                        SimpleCache.this.evictor.onCacheInitialized();
                        return;
                    }
                }
            }.start();
            conditionVariable.block();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Another SimpleCache instance uses the folder: ");
        stringBuilder.append((Object)file);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, byte[] arrby) {
        boolean bl = arrby != null;
        this(file, cacheEvictor, arrby, bl);
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, byte[] arrby, boolean bl) {
        this(file, cacheEvictor, new CachedContentIndex(file, arrby, bl));
    }

    private void addSpan(SimpleCacheSpan simpleCacheSpan) {
        this.index.getOrAdd(simpleCacheSpan.key).addSpan(simpleCacheSpan);
        this.totalSpace += simpleCacheSpan.length;
        this.notifySpanAdded(simpleCacheSpan);
    }

    public static void disableCacheFolderLocking() {
        Class<SimpleCache> class_ = SimpleCache.class;
        synchronized (SimpleCache.class) {
            cacheFolderLockingDisabled = true;
            lockedCacheDirs.clear();
            // ** MonitorExit[var1] (shouldn't be in output)
            return;
        }
    }

    private SimpleCacheSpan getSpan(String string, long l2) throws Cache.CacheException {
        SimpleCacheSpan simpleCacheSpan;
        CachedContent cachedContent = this.index.get(string);
        if (cachedContent == null) {
            return SimpleCacheSpan.createOpenHole((String)string, (long)l2);
        }
        do {
            simpleCacheSpan = cachedContent.getSpan(l2);
            if (!simpleCacheSpan.isCached || simpleCacheSpan.file.exists()) break;
            this.removeStaleSpansAndCachedContents();
        } while (true);
        return simpleCacheSpan;
    }

    private void initialize() {
        if (!this.cacheDir.exists()) {
            this.cacheDir.mkdirs();
            return;
        }
        this.index.load();
        File[] arrfile = this.cacheDir.listFiles();
        if (arrfile == null) {
            return;
        }
        for (File file : arrfile) {
            if (file.getName().equals((Object)"cached_content_index.exi")) continue;
            SimpleCacheSpan simpleCacheSpan = file.length() > 0L ? SimpleCacheSpan.createCacheEntry((File)file, (CachedContentIndex)this.index) : null;
            if (simpleCacheSpan != null) {
                this.addSpan(simpleCacheSpan);
                continue;
            }
            file.delete();
        }
        this.index.removeEmpty();
        try {
            this.index.store();
            return;
        }
        catch (Cache.CacheException cacheException) {
            Log.e((String)TAG, (String)"Storing index file failed", (Throwable)cacheException);
            return;
        }
    }

    public static boolean isCacheFolderLocked(File file) {
        Class<SimpleCache> class_ = SimpleCache.class;
        synchronized (SimpleCache.class) {
            boolean bl = lockedCacheDirs.contains((Object)file.getAbsoluteFile());
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return bl;
        }
    }

    private static boolean lockFolder(File file) {
        Class<SimpleCache> class_ = SimpleCache.class;
        synchronized (SimpleCache.class) {
            block4 : {
                boolean bl = cacheFolderLockingDisabled;
                if (!bl) break block4;
                return true;
            }
            boolean bl = lockedCacheDirs.add((Object)file.getAbsoluteFile());
            // ** MonitorExit[var4_1] (shouldn't be in output)
            return bl;
        }
    }

    private void notifySpanAdded(SimpleCacheSpan simpleCacheSpan) {
        ArrayList arrayList = (ArrayList)this.listeners.get((Object)simpleCacheSpan.key);
        if (arrayList != null) {
            for (int i2 = -1 + arrayList.size(); i2 >= 0; --i2) {
                ((Cache.Listener)arrayList.get(i2)).onSpanAdded((Cache)this, (CacheSpan)simpleCacheSpan);
            }
        }
        this.evictor.onSpanAdded((Cache)this, (CacheSpan)simpleCacheSpan);
    }

    private void notifySpanRemoved(CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList)this.listeners.get((Object)cacheSpan.key);
        if (arrayList != null) {
            for (int i2 = -1 + arrayList.size(); i2 >= 0; --i2) {
                ((Cache.Listener)arrayList.get(i2)).onSpanRemoved((Cache)this, cacheSpan);
            }
        }
        this.evictor.onSpanRemoved((Cache)this, cacheSpan);
    }

    private void notifySpanTouched(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList)this.listeners.get((Object)simpleCacheSpan.key);
        if (arrayList != null) {
            for (int i2 = -1 + arrayList.size(); i2 >= 0; --i2) {
                ((Cache.Listener)arrayList.get(i2)).onSpanTouched((Cache)this, (CacheSpan)simpleCacheSpan, cacheSpan);
            }
        }
        this.evictor.onSpanTouched((Cache)this, (CacheSpan)simpleCacheSpan, cacheSpan);
    }

    private void removeSpan(CacheSpan cacheSpan, boolean bl) throws Cache.CacheException {
        CachedContent cachedContent = this.index.get(cacheSpan.key);
        if (cachedContent != null) {
            if (!cachedContent.removeSpan(cacheSpan)) {
                return;
            }
            this.totalSpace -= cacheSpan.length;
            if (bl) {
                try {
                    this.index.maybeRemove(cachedContent.key);
                    this.index.store();
                }
                finally {
                    this.notifySpanRemoved(cacheSpan);
                }
            }
        }
    }

    private void removeStaleSpansAndCachedContents() throws Cache.CacheException {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = this.index.getAll().iterator();
        while (iterator.hasNext()) {
            for (CacheSpan cacheSpan : ((CachedContent)iterator.next()).getSpans()) {
                if (cacheSpan.file.exists()) continue;
                arrayList.add((Object)cacheSpan);
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            this.removeSpan((CacheSpan)arrayList.get(i2), false);
        }
        this.index.removeEmpty();
        this.index.store();
    }

    private static void unlockFolder(File file) {
        Class<SimpleCache> class_ = SimpleCache.class;
        synchronized (SimpleCache.class) {
            if (!cacheFolderLockingDisabled) {
                lockedCacheDirs.remove((Object)file.getAbsoluteFile());
            }
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final NavigableSet<CacheSpan> addListener(String string, Cache.Listener listener) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            ArrayList arrayList = (ArrayList)this.listeners.get((Object)string);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.listeners.put((Object)string, (Object)arrayList);
            }
            arrayList.add((Object)listener);
            return this.getCachedSpans(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void applyContentMetadataMutations(String string, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            this.index.applyContentMetadataMutations(string, contentMetadataMutations);
            this.index.store();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void commitFile(File file) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = this.released;
            boolean bl2 = true;
            boolean bl3 = !bl;
            Assertions.checkState((boolean)bl3);
            SimpleCacheSpan simpleCacheSpan = SimpleCacheSpan.createCacheEntry((File)file, (CachedContentIndex)this.index);
            boolean bl4 = simpleCacheSpan != null;
            Assertions.checkState((boolean)bl4);
            CachedContent cachedContent = this.index.get(simpleCacheSpan.key);
            Assertions.checkNotNull((Object)cachedContent);
            Assertions.checkState((boolean)cachedContent.isLocked());
            boolean bl5 = file.exists();
            if (!bl5) {
                return;
            }
            if (file.length() == 0L) {
                file.delete();
                return;
            }
            long l2 = ContentMetadataInternal.getContentLength((ContentMetadata)cachedContent.getMetadata());
            if (l2 != -1L) {
                if (simpleCacheSpan.position + simpleCacheSpan.length > l2) {
                    bl2 = false;
                }
                Assertions.checkState((boolean)bl2);
            }
            this.addSpan(simpleCacheSpan);
            this.index.store();
            this.notifyAll();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long getCacheSpace() {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            return this.totalSpace;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long getCachedLength(String string, long l2, long l3) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            CachedContent cachedContent = this.index.get(string);
            if (cachedContent == null) return -l3;
            return cachedContent.getCachedBytesLength(l2, l3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final NavigableSet<CacheSpan> getCachedSpans(String string) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            CachedContent cachedContent = this.index.get(string);
            if (cachedContent == null) return new TreeSet();
            if (!cachedContent.isEmpty()) return new TreeSet((Collection)cachedContent.getSpans());
            return new TreeSet();
        }
    }

    public final long getContentLength(String string) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            long l2 = ContentMetadataInternal.getContentLength((ContentMetadata)this.getContentMetadata(string));
            return l2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final ContentMetadata getContentMetadata(String string) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            return this.index.getContentMetadata(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Set<String> getKeys() {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            return new HashSet((Collection)this.index.getKeys());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean isCached(String string, long l2, long l3) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = this.released;
            boolean bl2 = true;
            boolean bl3 = !bl;
            Assertions.checkState((boolean)bl3);
            CachedContent cachedContent = this.index.get(string);
            if (cachedContent == null) return false;
            long l4 = cachedContent.getCachedBytesLength(l2, l3);
            if (l4 < l3) return false;
            return bl2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void release() throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = this.released;
            if (bl) {
                return;
            }
            this.listeners.clear();
            try {
                this.removeStaleSpansAndCachedContents();
                return;
            }
            finally {
                SimpleCache.unlockFolder(this.cacheDir);
                this.released = true;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void releaseHoleSpan(CacheSpan cacheSpan) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            CachedContent cachedContent = this.index.get(cacheSpan.key);
            Assertions.checkNotNull((Object)cachedContent);
            Assertions.checkState((boolean)cachedContent.isLocked());
            cachedContent.setLocked(false);
            this.index.maybeRemove(cachedContent.key);
            this.notifyAll();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void removeListener(String string, Cache.Listener listener) {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = this.released;
            if (bl) {
                return;
            }
            ArrayList arrayList = (ArrayList)this.listeners.get((Object)string);
            if (arrayList != null) {
                arrayList.remove((Object)listener);
                if (arrayList.isEmpty()) {
                    this.listeners.remove((Object)string);
                }
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void removeSpan(CacheSpan cacheSpan) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            this.removeSpan(cacheSpan, true);
            return;
        }
    }

    public final void setContentLength(String string, long l2) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataInternal.setContentLength((ContentMetadataMutations)contentMetadataMutations, (long)l2);
            this.applyContentMetadataMutations(string, contentMetadataMutations);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final File startFile(String string, long l2, long l3) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            CachedContent cachedContent = this.index.get(string);
            Assertions.checkNotNull((Object)cachedContent);
            Assertions.checkState((boolean)cachedContent.isLocked());
            if (!this.cacheDir.exists()) {
                this.cacheDir.mkdirs();
                this.removeStaleSpansAndCachedContents();
            }
            this.evictor.onStartFile((Cache)this, string, l2, l3);
            return SimpleCacheSpan.getCacheFile((File)this.cacheDir, (int)cachedContent.id, (long)l2, (long)System.currentTimeMillis());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final SimpleCacheSpan startReadWrite(String string, long l2) throws InterruptedException, Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            do {
                SimpleCacheSpan simpleCacheSpan;
                if ((simpleCacheSpan = this.startReadWriteNonBlocking(string, l2)) != null) {
                    return simpleCacheSpan;
                }
                this.wait();
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final SimpleCacheSpan startReadWriteNonBlocking(String string, long l2) throws Cache.CacheException {
        SimpleCache simpleCache = this;
        synchronized (simpleCache) {
            boolean bl = !this.released;
            Assertions.checkState((boolean)bl);
            SimpleCacheSpan simpleCacheSpan = this.getSpan(string, l2);
            if (simpleCacheSpan.isCached) {
                SimpleCacheSpan simpleCacheSpan2 = this.index.get(string).touch(simpleCacheSpan);
                this.notifySpanTouched(simpleCacheSpan, (CacheSpan)simpleCacheSpan2);
                return simpleCacheSpan2;
            }
            CachedContent cachedContent = this.index.getOrAdd(string);
            if (!cachedContent.isLocked()) {
                cachedContent.setLocked(true);
                return simpleCacheSpan;
            }
            return null;
        }
    }

}

