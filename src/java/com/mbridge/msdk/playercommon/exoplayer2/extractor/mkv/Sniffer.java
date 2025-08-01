/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws IOException, InterruptedException {
        byte[] arrby = this.scratch.data;
        int n2 = 0;
        extractorInput.peekFully(arrby, 0, 1);
        int n3 = 255 & this.scratch.data[0];
        if (n3 == 0) {
            return Long.MIN_VALUE;
        }
        int n4 = 128;
        int n5 = 0;
        while ((n3 & n4) == 0) {
            n4 >>= 1;
            ++n5;
        }
        int n6 = n3 & ~n4;
        extractorInput.peekFully(this.scratch.data, 1, n5);
        while (n2 < n5) {
            int n7 = n6 << 8;
            byte[] arrby2 = this.scratch.data;
            n6 = n7 + (255 & arrby2[++n2]);
        }
        this.peekLength += n5 + 1;
        return n6;
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        long l2 = extractorInput.getLength();
        long l3 = 1024L;
        if (l2 != -1L && l2 <= l3) {
            l3 = l2;
        }
        int n2 = (int)l3;
        extractorInput.peekFully(this.scratch.data, 0, 4);
        long l4 = this.scratch.readUnsignedInt();
        this.peekLength = 4;
        while (l4 != 440786851L) {
            int n3;
            this.peekLength = n3 = 1 + this.peekLength;
            if (n3 == n2) {
                return false;
            }
            extractorInput.peekFully(this.scratch.data, 0, 1);
            l4 = -256L & l4 << 8 | (long)(255 & this.scratch.data[0]);
        }
        long l5 = this.readUint(extractorInput);
        long l6 = this.peekLength;
        long l7 = l5 LCMP Long.MIN_VALUE;
        boolean bl = false;
        if (l7 != false) {
            long l8;
            int n4;
            long l9;
            if (l2 != -1L && l6 + l5 >= l2) {
                return false;
            }
            while ((l8 = (long)(n4 = this.peekLength)) < (l9 = l6 + l5)) {
                if (this.readUint(extractorInput) == Long.MIN_VALUE) {
                    return false;
                }
                long l10 = this.readUint(extractorInput);
                if (l10 >= 0L) {
                    if (l10 > Integer.MAX_VALUE) {
                        return false;
                    }
                    if (l10 == 0L) continue;
                    int n5 = (int)l10;
                    extractorInput.advancePeekPosition(n5);
                    this.peekLength = n5 + this.peekLength;
                    continue;
                }
                return false;
            }
            long l11 = (long)n4 LCMP l9;
            bl = false;
            if (l11 == false) {
                bl = true;
            }
        }
        return bl;
    }
}

