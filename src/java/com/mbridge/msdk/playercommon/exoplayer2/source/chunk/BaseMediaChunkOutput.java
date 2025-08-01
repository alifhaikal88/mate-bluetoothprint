/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleQueue;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkExtractorWrapper;

public final class BaseMediaChunkOutput
implements ChunkExtractorWrapper.TrackOutputProvider {
    private static final String TAG = "BaseMediaChunkOutput";
    private final SampleQueue[] sampleQueues;
    private final int[] trackTypes;

    public BaseMediaChunkOutput(int[] arrn, SampleQueue[] arrsampleQueue) {
        this.trackTypes = arrn;
        this.sampleQueues = arrsampleQueue;
    }

    public final int[] getWriteIndices() {
        SampleQueue[] arrsampleQueue;
        int[] arrn = new int[this.sampleQueues.length];
        for (int i = 0; i < (arrsampleQueue = this.sampleQueues).length; ++i) {
            if (arrsampleQueue[i] == null) continue;
            arrn[i] = arrsampleQueue[i].getWriteIndex();
        }
        return arrn;
    }

    public final void setSampleOffsetUs(long l) {
        for (SampleQueue sampleQueue : this.sampleQueues) {
            if (sampleQueue == null) continue;
            sampleQueue.setSampleOffsetUs(l);
        }
    }

    @Override
    public final TrackOutput track(int n, int n2) {
        int[] arrn;
        for (int i = 0; i < (arrn = this.trackTypes).length; ++i) {
            if (n2 != arrn[i]) continue;
            return this.sampleQueues[i];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unmatched track of type: ");
        stringBuilder.append(n2);
        Log.e((String)TAG, (String)stringBuilder.toString());
        return new DummyTrackOutput();
    }
}

