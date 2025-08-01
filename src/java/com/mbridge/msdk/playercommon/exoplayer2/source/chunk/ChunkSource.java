/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkHolder;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import java.io.IOException;
import java.util.List;

public interface ChunkSource {
    public long getAdjustedSeekPositionUs(long var1, SeekParameters var3);

    public void getNextChunk(MediaChunk var1, long var2, long var4, ChunkHolder var6);

    public int getPreferredQueueSize(long var1, List<? extends MediaChunk> var3);

    public void maybeThrowError() throws IOException;

    public void onChunkLoadCompleted(Chunk var1);

    public boolean onChunkLoadError(Chunk var1, boolean var2, Exception var3);
}

