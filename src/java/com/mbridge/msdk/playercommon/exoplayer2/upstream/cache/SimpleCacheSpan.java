/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheSpan;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class SimpleCacheSpan
extends CacheSpan {
    private static final Pattern CACHE_FILE_PATTERN_V1 = Pattern.compile((String)"^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", (int)32);
    private static final Pattern CACHE_FILE_PATTERN_V2 = Pattern.compile((String)"^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", (int)32);
    private static final Pattern CACHE_FILE_PATTERN_V3 = Pattern.compile((String)"^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", (int)32);
    private static final String SUFFIX = ".v3.exo";

    private SimpleCacheSpan(String string, long l2, long l3, long l4, File file) {
        super(string, l2, l3, l4, file);
    }

    public static SimpleCacheSpan createCacheEntry(File file, CachedContentIndex cachedContentIndex) {
        String string = file.getName();
        if (!string.endsWith(SUFFIX)) {
            if ((file = SimpleCacheSpan.upgradeFile(file, cachedContentIndex)) == null) {
                return null;
            }
            string = file.getName();
        }
        File file2 = file;
        Matcher matcher = CACHE_FILE_PATTERN_V3.matcher((CharSequence)string);
        if (!matcher.matches()) {
            return null;
        }
        long l2 = file2.length();
        String string2 = cachedContentIndex.getKeyForId(Integer.parseInt((String)matcher.group(1)));
        if (string2 == null) {
            return null;
        }
        SimpleCacheSpan simpleCacheSpan = new SimpleCacheSpan(string2, Long.parseLong((String)matcher.group(2)), l2, Long.parseLong((String)matcher.group(3)), file2);
        return simpleCacheSpan;
    }

    public static SimpleCacheSpan createClosedHole(String string, long l2, long l3) {
        SimpleCacheSpan simpleCacheSpan = new SimpleCacheSpan(string, l2, l3, -9223372036854775807L, null);
        return simpleCacheSpan;
    }

    public static SimpleCacheSpan createLookup(String string, long l2) {
        SimpleCacheSpan simpleCacheSpan = new SimpleCacheSpan(string, l2, -1L, -9223372036854775807L, null);
        return simpleCacheSpan;
    }

    public static SimpleCacheSpan createOpenHole(String string, long l2) {
        SimpleCacheSpan simpleCacheSpan = new SimpleCacheSpan(string, l2, -1L, -9223372036854775807L, null);
        return simpleCacheSpan;
    }

    public static File getCacheFile(File file, int n2, long l2, long l3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append(".");
        stringBuilder.append(l2);
        stringBuilder.append(".");
        stringBuilder.append(l3);
        stringBuilder.append(SUFFIX);
        return new File(file, stringBuilder.toString());
    }

    private static File upgradeFile(File file, CachedContentIndex cachedContentIndex) {
        String string;
        File file2;
        String string2 = file.getName();
        Matcher matcher = CACHE_FILE_PATTERN_V2.matcher((CharSequence)string2);
        if (matcher.matches()) {
            string = Util.unescapeFileName((String)matcher.group(1));
            if (string == null) {
                return null;
            }
        } else {
            matcher = CACHE_FILE_PATTERN_V1.matcher((CharSequence)string2);
            if (!matcher.matches()) {
                return null;
            }
            string = matcher.group(1);
        }
        if (!file.renameTo(file2 = SimpleCacheSpan.getCacheFile(file.getParentFile(), cachedContentIndex.assignIdForKey(string), Long.parseLong((String)matcher.group(2)), Long.parseLong((String)matcher.group(3))))) {
            return null;
        }
        return file2;
    }

    public final SimpleCacheSpan copyWithUpdatedLastAccessTime(int n2) {
        Assertions.checkState((boolean)this.isCached);
        long l2 = System.currentTimeMillis();
        File file = SimpleCacheSpan.getCacheFile(this.file.getParentFile(), n2, this.position, l2);
        SimpleCacheSpan simpleCacheSpan = new SimpleCacheSpan(this.key, this.position, this.length, l2, file);
        return simpleCacheSpan;
    }
}

