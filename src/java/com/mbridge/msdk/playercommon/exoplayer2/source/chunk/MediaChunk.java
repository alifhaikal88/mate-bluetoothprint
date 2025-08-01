/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public abstract class MediaChunk
extends Chunk {
    public final long chunkIndex;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int n2, Object object, long l2, long l3, long l4) {
        super(dataSource, dataSpec, 1, format, n2, object, l2, l3);
        Assertions.checkNotNull((Object)format);
        this.chunkIndex = l4;
    }

    public long getNextChunkIndex() {
        long l2 = this.chunkIndex;
        long l3 = -1L;
        if (l2 != l3) {
            l3 = 1L + l2;
        }
        return l3;
    }

    public abstract boolean isLoadCompleted();
}

