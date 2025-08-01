/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import java.io.File;

public class CacheSpan
implements Comparable<CacheSpan> {
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastAccessTimestamp;
    public final long length;
    public final long position;

    public CacheSpan(String string, long l2, long l3) {
        this(string, l2, l3, -9223372036854775807L, null);
    }

    public CacheSpan(String string, long l2, long l3, long l4, File file) {
        this.key = string;
        this.position = l2;
        this.length = l3;
        boolean bl = file != null;
        this.isCached = bl;
        this.file = file;
        this.lastAccessTimestamp = l4;
    }

    public int compareTo(CacheSpan cacheSpan) {
        if (!this.key.equals((Object)cacheSpan.key)) {
            return this.key.compareTo(cacheSpan.key);
        }
        long l2 = this.position - cacheSpan.position;
        if (l2 == 0L) {
            return 0;
        }
        if (l2 < 0L) {
            return -1;
        }
        return 1;
    }

    public boolean isHoleSpan() {
        return true ^ this.isCached;
    }

    public boolean isOpenEnded() {
        return this.length == -1L;
    }
}

