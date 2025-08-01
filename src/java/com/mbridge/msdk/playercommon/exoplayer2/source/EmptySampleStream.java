/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import java.io.IOException;

public final class EmptySampleStream
implements SampleStream {
    public final boolean isReady() {
        return true;
    }

    public final void maybeThrowError() throws IOException {
    }

    public final int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean bl) {
        decoderInputBuffer.setFlags(4);
        return -4;
    }

    public final int skipData(long l2) {
        return 0;
    }
}

