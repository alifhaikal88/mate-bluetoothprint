/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunk
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunk;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.BaseMediaChunkOutput;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

public final class SingleSampleMediaChunk
extends BaseMediaChunk {
    private volatile int bytesLoaded;
    private volatile boolean loadCompleted;
    private final Format sampleFormat;
    private final int trackType;

    public SingleSampleMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int n2, Object object, long l2, long l3, long l4, int n3, Format format2) {
        super(dataSource, dataSpec, format, n2, object, l2, l3, -9223372036854775807L, l4);
        this.trackType = n3;
        this.sampleFormat = format2;
    }

    public final long bytesLoaded() {
        return this.bytesLoaded;
    }

    public final void cancelLoad() {
    }

    public final boolean isLoadCompleted() {
        return this.loadCompleted;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void load() throws IOException, InterruptedException {
        DataSpec dataSpec = this.dataSpec.subrange((long)this.bytesLoaded);
        long l2 = this.dataSource.open(dataSpec);
        if (l2 != -1L) {
            l2 += (long)this.bytesLoaded;
        }
        long l3 = l2;
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.dataSource, this.bytesLoaded, l3);
        BaseMediaChunkOutput baseMediaChunkOutput = this.getOutput();
        baseMediaChunkOutput.setSampleOffsetUs(0L);
        int n2 = this.trackType;
        int n3 = 0;
        TrackOutput trackOutput = baseMediaChunkOutput.track(0, n2);
        trackOutput.format(this.sampleFormat);
        while (n3 != -1) {
            this.bytesLoaded = n3 + this.bytesLoaded;
            n3 = trackOutput.sampleData(defaultExtractorInput, Integer.MAX_VALUE, true);
        }
        int n4 = this.bytesLoaded;
        trackOutput.sampleMetadata(this.startTimeUs, 1, n4, 0, null);
        this.loadCompleted = true;
        return;
        finally {
            Util.closeQuietly((DataSource)this.dataSource);
        }
    }
}

