/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

final class OggPacket {
    private int currentSegmentIndex = -1;
    private final ParsableByteArray packetArray = new ParsableByteArray(new byte[65025], 0);
    private final OggPageHeader pageHeader = new OggPageHeader();
    private boolean populated;
    private int segmentCount;

    OggPacket() {
    }

    private int calculatePacketSize(int n2) {
        int n3 = 0;
        this.segmentCount = 0;
        while (n2 + this.segmentCount < this.pageHeader.pageSegmentCount) {
            int[] arrn = this.pageHeader.laces;
            int n4 = this.segmentCount;
            this.segmentCount = n4 + 1;
            int n5 = arrn[n4 + n2];
            n3 += n5;
            if (n5 == 255) continue;
        }
        return n3;
    }

    public final OggPageHeader getPageHeader() {
        return this.pageHeader;
    }

    public final ParsableByteArray getPayload() {
        return this.packetArray;
    }

    public final boolean populate(ExtractorInput extractorInput) throws IOException, InterruptedException {
        boolean bl = extractorInput != null;
        Assertions.checkState((boolean)bl);
        if (this.populated) {
            this.populated = false;
            this.packetArray.reset();
        }
        while (!this.populated) {
            if (this.currentSegmentIndex < 0) {
                int n2;
                if (!this.pageHeader.populate(extractorInput, true)) {
                    return false;
                }
                int n3 = this.pageHeader.headerSize;
                if ((1 & this.pageHeader.type) == 1 && this.packetArray.limit() == 0) {
                    n3 += this.calculatePacketSize(0);
                    n2 = 0 + this.segmentCount;
                } else {
                    n2 = 0;
                }
                extractorInput.skipFully(n3);
                this.currentSegmentIndex = n2;
            }
            int n4 = this.calculatePacketSize(this.currentSegmentIndex);
            int n5 = this.currentSegmentIndex + this.segmentCount;
            if (n4 > 0) {
                if (this.packetArray.capacity() < n4 + this.packetArray.limit()) {
                    ParsableByteArray parsableByteArray = this.packetArray;
                    parsableByteArray.data = Arrays.copyOf((byte[])parsableByteArray.data, (int)(n4 + this.packetArray.limit()));
                }
                extractorInput.readFully(this.packetArray.data, this.packetArray.limit(), n4);
                ParsableByteArray parsableByteArray = this.packetArray;
                parsableByteArray.setLimit(n4 + parsableByteArray.limit());
                boolean bl2 = this.pageHeader.laces[n5 - 1] != 255;
                this.populated = bl2;
            }
            if (n5 == this.pageHeader.pageSegmentCount) {
                n5 = -1;
            }
            this.currentSegmentIndex = n5;
        }
        return true;
    }

    public final void reset() {
        this.pageHeader.reset();
        this.packetArray.reset();
        this.currentSegmentIndex = -1;
        this.populated = false;
    }

    public final void trimPayload() {
        if (this.packetArray.data.length == 65025) {
            return;
        }
        ParsableByteArray parsableByteArray = this.packetArray;
        parsableByteArray.data = Arrays.copyOf((byte[])parsableByteArray.data, (int)Math.max((int)65025, (int)this.packetArray.limit()));
    }
}

