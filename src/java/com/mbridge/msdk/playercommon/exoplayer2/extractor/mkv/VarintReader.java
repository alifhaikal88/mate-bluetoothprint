/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

final class VarintReader {
    private static final int STATE_BEGIN_READING = 0;
    private static final int STATE_READ_CONTENTS = 1;
    private static final long[] VARINT_LENGTH_MASKS = new long[]{128L, 64L, 32L, 16L, 8L, 4L, 2L, 1L};
    private int length;
    private final byte[] scratch = new byte[8];
    private int state;

    public static long assembleVarint(byte[] arrby, int n2, boolean bl) {
        long l2 = 255L & (long)arrby[0];
        if (bl) {
            l2 &= -1L ^ VARINT_LENGTH_MASKS[n2 - 1];
        }
        for (int i2 = 1; i2 < n2; ++i2) {
            l2 = l2 << 8 | 255L & (long)arrby[i2];
        }
        return l2;
    }

    public static int parseUnsignedVarintLength(int n2) {
        long[] arrl;
        for (int i2 = 0; i2 < (arrl = VARINT_LENGTH_MASKS).length; ++i2) {
            if ((arrl[i2] & (long)n2) == 0L) continue;
            return i2 + 1;
        }
        return -1;
    }

    public final int getLastLength() {
        return this.length;
    }

    public final long readUnsignedVarint(ExtractorInput extractorInput, boolean bl, boolean bl2, int n2) throws IOException, InterruptedException {
        int n3;
        if (this.state == 0) {
            int n4;
            if (!extractorInput.readFully(this.scratch, 0, 1, bl)) {
                return -1L;
            }
            this.length = n4 = VarintReader.parseUnsignedVarintLength(255 & this.scratch[0]);
            if (n4 != -1) {
                this.state = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        if ((n3 = this.length) > n2) {
            this.state = 0;
            return -2L;
        }
        if (n3 != 1) {
            extractorInput.readFully(this.scratch, 1, n3 - 1);
        }
        this.state = 0;
        return VarintReader.assembleVarint(this.scratch, this.length, bl2);
    }

    public final void reset() {
        this.state = 0;
        this.length = 0;
    }
}

