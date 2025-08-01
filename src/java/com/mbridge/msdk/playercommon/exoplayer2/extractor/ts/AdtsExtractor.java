/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$Unseekable
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.AdtsReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.AdtsReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

public final class AdtsExtractor
implements Extractor {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        @Override
        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new AdtsExtractor()};
            return arrextractor;
        }
    };
    private static final int ID3_TAG = 0;
    private static final int MAX_PACKET_SIZE = 200;
    private static final int MAX_SNIFF_BYTES = 8192;
    private final long firstSampleTimestampUs;
    private final ParsableByteArray packetBuffer;
    private final AdtsReader reader;
    private boolean startedPacket;

    static {
        ID3_TAG = Util.getIntegerCodeForString((String)"ID3");
    }

    public AdtsExtractor() {
        this(0L);
    }

    public AdtsExtractor(long l2) {
        this.firstSampleTimestampUs = l2;
        this.reader = new AdtsReader(true);
        this.packetBuffer = new ParsableByteArray(200);
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.reader.createTracks(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
        extractorOutput.seekMap((SeekMap)new SeekMap.Unseekable(-9223372036854775807L));
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        int n2 = extractorInput.read(this.packetBuffer.data, 0, 200);
        if (n2 == -1) {
            return -1;
        }
        this.packetBuffer.setPosition(0);
        this.packetBuffer.setLimit(n2);
        if (!this.startedPacket) {
            this.reader.packetStarted(this.firstSampleTimestampUs, true);
            this.startedPacket = true;
        }
        this.reader.consume(this.packetBuffer);
        return 0;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.startedPacket = false;
        this.reader.seek();
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.data);
        int n2 = 0;
        do {
            extractorInput.peekFully(parsableByteArray.data, 0, 10);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() != ID3_TAG) {
                extractorInput.resetPeekPosition();
                extractorInput.advancePeekPosition(n2);
                int n3 = n2;
                block1 : do {
                    int n4 = 0;
                    int n5 = 0;
                    do {
                        extractorInput.peekFully(parsableByteArray.data, 0, 2);
                        parsableByteArray.setPosition(0);
                        if ((65526 & parsableByteArray.readUnsignedShort()) != 65520) {
                            extractorInput.resetPeekPosition();
                            if (++n3 - n2 >= 8192) {
                                return false;
                            }
                            extractorInput.advancePeekPosition(n3);
                            continue block1;
                        }
                        if (++n4 >= 4 && n5 > 188) {
                            return true;
                        }
                        extractorInput.peekFully(parsableByteArray.data, 0, 4);
                        parsableBitArray.setPosition(14);
                        int n6 = parsableBitArray.readBits(13);
                        if (n6 <= 6) {
                            return false;
                        }
                        extractorInput.advancePeekPosition(n6 - 6);
                        n5 += n6;
                    } while (true);
                    break;
                } while (true);
            }
            parsableByteArray.skipBytes(3);
            int n7 = parsableByteArray.readSynchSafeInt();
            n2 += n7 + 10;
            extractorInput.advancePeekPosition(n7);
        } while (true);
    }

}

