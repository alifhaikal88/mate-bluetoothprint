/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunk
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunk;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunkOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkExtractorWrapper;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

public class ContainerMediaChunk
extends BaseMediaChunk {
    private volatile int bytesLoaded;
    private final int chunkCount;
    private final ChunkExtractorWrapper extractorWrapper;
    private volatile boolean loadCanceled;
    private volatile boolean loadCompleted;
    private final long sampleOffsetUs;

    public ContainerMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int n2, Object object, long l2, long l3, long l4, long l5, int n3, long l6, ChunkExtractorWrapper chunkExtractorWrapper) {
        super(dataSource, dataSpec, format, n2, object, l2, l3, l4, l5);
        this.chunkCount = n3;
        this.sampleOffsetUs = l6;
        this.extractorWrapper = chunkExtractorWrapper;
    }

    public final long bytesLoaded() {
        return this.bytesLoaded;
    }

    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    public long getNextChunkIndex() {
        return this.chunkIndex + (long)this.chunkCount;
    }

    public boolean isLoadCompleted() {
        return this.loadCompleted;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void load() throws IOException, InterruptedException {
        DefaultExtractorInput defaultExtractorInput;
        block9 : {
            DataSpec dataSpec = this.dataSpec.subrange((long)this.bytesLoaded);
            defaultExtractorInput = new DefaultExtractorInput(this.dataSource, dataSpec.absoluteStreamPosition, this.dataSource.open(dataSpec));
            if (this.bytesLoaded != 0) break block9;
            BaseMediaChunkOutput baseMediaChunkOutput = this.getOutput();
            baseMediaChunkOutput.setSampleOffsetUs(this.sampleOffsetUs);
            ChunkExtractorWrapper chunkExtractorWrapper = this.extractorWrapper;
            long l2 = this.seekTimeUs == -9223372036854775807L ? 0L : this.seekTimeUs - this.sampleOffsetUs;
            chunkExtractorWrapper.init(baseMediaChunkOutput, l2);
        }
        try {
            Extractor extractor = this.extractorWrapper.extractor;
            int n2 = 0;
            while (n2 == 0 && !this.loadCanceled) {
                n2 = extractor.read((ExtractorInput)defaultExtractorInput, null);
            }
            boolean bl = false;
            if (n2 != 1) {
                bl = true;
            }
            Assertions.checkState((boolean)bl);
        }
        catch (Throwable throwable) {
            this.bytesLoaded = (int)(defaultExtractorInput.getPosition() - this.dataSpec.absoluteStreamPosition);
            throw throwable;
        }
        this.bytesLoaded = (int)(defaultExtractorInput.getPosition() - this.dataSpec.absoluteStreamPosition);
        this.loadCompleted = true;
        return;
        finally {
            Util.closeQuietly((DataSource)this.dataSource);
        }
    }
}

