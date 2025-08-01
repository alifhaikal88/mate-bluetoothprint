/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

public final class DummyTrackOutput
implements TrackOutput {
    @Override
    public final void format(Format format) {
    }

    @Override
    public final int sampleData(ExtractorInput extractorInput, int n2, boolean bl) throws IOException, InterruptedException {
        int n3 = extractorInput.skip(n2);
        if (n3 == -1) {
            if (bl) {
                return -1;
            }
            throw new EOFException();
        }
        return n3;
    }

    @Override
    public final void sampleData(ParsableByteArray parsableByteArray, int n2) {
        parsableByteArray.skipBytes(n2);
    }

    @Override
    public final void sampleMetadata(long l2, int n2, int n3, int n4, TrackOutput.CryptoData cryptoData) {
    }
}

