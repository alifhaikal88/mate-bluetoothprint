/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;

final class OggPageHeader {
    public static final int EMPTY_PAGE_HEADER_SIZE = 27;
    public static final int MAX_PAGE_PAYLOAD = 65025;
    public static final int MAX_PAGE_SIZE = 65307;
    public static final int MAX_SEGMENT_COUNT = 255;
    private static final int TYPE_OGGS = Util.getIntegerCodeForString((String)"OggS");
    public int bodySize;
    public long granulePosition;
    public int headerSize;
    public final int[] laces = new int[255];
    public long pageChecksum;
    public int pageSegmentCount;
    public long pageSequenceNumber;
    public int revision;
    private final ParsableByteArray scratch = new ParsableByteArray(255);
    public long streamSerialNumber;
    public int type;

    OggPageHeader() {
    }

    public final boolean populate(ExtractorInput extractorInput, boolean bl) throws IOException, InterruptedException {
        EOFException eOFException;
        this.scratch.reset();
        this.reset();
        long l2 = extractorInput.getLength();
        int n2 = 0;
        boolean bl2 = l2 == -1L || extractorInput.getLength() - extractorInput.getPeekPosition() >= 27L;
        if (bl2 && extractorInput.peekFully(this.scratch.data, 0, 27, true)) {
            int n3;
            int n4;
            if (this.scratch.readUnsignedInt() != (long)TYPE_OGGS) {
                if (bl) {
                    return false;
                }
                throw new ParserException("expected OggS capture pattern at begin of page");
            }
            this.revision = n3 = this.scratch.readUnsignedByte();
            if (n3 != 0) {
                if (bl) {
                    return false;
                }
                throw new ParserException("unsupported bit stream revision");
            }
            this.type = this.scratch.readUnsignedByte();
            this.granulePosition = this.scratch.readLittleEndianLong();
            this.streamSerialNumber = this.scratch.readLittleEndianUnsignedInt();
            this.pageSequenceNumber = this.scratch.readLittleEndianUnsignedInt();
            this.pageChecksum = this.scratch.readLittleEndianUnsignedInt();
            this.pageSegmentCount = n4 = this.scratch.readUnsignedByte();
            this.headerSize = n4 + 27;
            this.scratch.reset();
            extractorInput.peekFully(this.scratch.data, 0, this.pageSegmentCount);
            while (n2 < this.pageSegmentCount) {
                this.laces[n2] = this.scratch.readUnsignedByte();
                this.bodySize += this.laces[n2];
                ++n2;
            }
            return true;
        }
        if (bl) {
            return false;
        }
        eOFException = new EOFException();
        throw eOFException;
    }

    public final void reset() {
        this.revision = 0;
        this.type = 0;
        this.granulePosition = 0L;
        this.streamSerialNumber = 0L;
        this.pageSequenceNumber = 0L;
        this.pageChecksum = 0L;
        this.pageSegmentCount = 0;
        this.headerSize = 0;
        this.bodySize = 0;
    }
}

