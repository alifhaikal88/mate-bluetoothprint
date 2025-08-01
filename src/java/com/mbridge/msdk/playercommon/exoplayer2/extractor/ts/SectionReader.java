/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class SectionReader
implements TsPayloadReader {
    private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
    private static final int MAX_SECTION_LENGTH = 4098;
    private static final int SECTION_HEADER_LENGTH = 3;
    private int bytesRead;
    private final SectionPayloadReader reader;
    private final ParsableByteArray sectionData;
    private boolean sectionSyntaxIndicator;
    private int totalSectionLength;
    private boolean waitingForPayloadStart;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.reader = sectionPayloadReader;
        this.sectionData = new ParsableByteArray(32);
    }

    public final void consume(ParsableByteArray parsableByteArray, boolean bl) {
        int n2 = bl ? parsableByteArray.readUnsignedByte() + parsableByteArray.getPosition() : -1;
        if (this.waitingForPayloadStart) {
            if (!bl) {
                return;
            }
            this.waitingForPayloadStart = false;
            parsableByteArray.setPosition(n2);
            this.bytesRead = 0;
        }
        while (parsableByteArray.bytesLeft() > 0) {
            int n3;
            int n4 = this.bytesRead;
            int n5 = 1;
            if (n4 < 3) {
                int n6;
                if (n4 == 0) {
                    int n7 = parsableByteArray.readUnsignedByte();
                    parsableByteArray.setPosition(parsableByteArray.getPosition() - n5);
                    if (n7 == 255) {
                        this.waitingForPayloadStart = n5;
                        return;
                    }
                }
                int n8 = Math.min((int)parsableByteArray.bytesLeft(), (int)(3 - this.bytesRead));
                parsableByteArray.readBytes(this.sectionData.data, this.bytesRead, n8);
                this.bytesRead = n6 = n8 + this.bytesRead;
                if (n6 != 3) continue;
                this.sectionData.reset(3);
                this.sectionData.skipBytes(n5);
                int n9 = this.sectionData.readUnsignedByte();
                int n10 = this.sectionData.readUnsignedByte();
                if ((n9 & 128) == 0) {
                    n5 = 0;
                }
                this.sectionSyntaxIndicator = n5;
                this.totalSectionLength = 3 + (n10 | (n9 & 15) << 8);
                if (this.sectionData.capacity() >= this.totalSectionLength) continue;
                byte[] arrby = this.sectionData.data;
                this.sectionData.reset(Math.min((int)4098, (int)Math.max((int)this.totalSectionLength, (int)(2 * arrby.length))));
                System.arraycopy((Object)arrby, (int)0, (Object)this.sectionData.data, (int)0, (int)3);
                continue;
            }
            int n11 = Math.min((int)parsableByteArray.bytesLeft(), (int)(this.totalSectionLength - this.bytesRead));
            parsableByteArray.readBytes(this.sectionData.data, this.bytesRead, n11);
            this.bytesRead = n3 = n11 + this.bytesRead;
            int n12 = this.totalSectionLength;
            if (n3 != n12) continue;
            if (this.sectionSyntaxIndicator) {
                if (Util.crc((byte[])this.sectionData.data, (int)0, (int)this.totalSectionLength, (int)-1) != 0) {
                    this.waitingForPayloadStart = n5;
                    return;
                }
                this.sectionData.reset(-4 + this.totalSectionLength);
            } else {
                this.sectionData.reset(n12);
            }
            this.reader.consume(this.sectionData);
            this.bytesRead = 0;
        }
    }

    public final void init(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.reader.init(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.waitingForPayloadStart = true;
    }

    public final void seek() {
        this.waitingForPayloadStart = true;
    }
}

