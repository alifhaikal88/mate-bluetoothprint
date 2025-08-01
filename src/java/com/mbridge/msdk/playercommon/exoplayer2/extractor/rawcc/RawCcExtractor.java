/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$Unseekable
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.rawcc;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

public final class RawCcExtractor
implements Extractor {
    private static final int HEADER_ID = 0;
    private static final int HEADER_SIZE = 8;
    private static final int SCRATCH_SIZE = 9;
    private static final int STATE_READING_HEADER = 0;
    private static final int STATE_READING_SAMPLES = 2;
    private static final int STATE_READING_TIMESTAMP_AND_COUNT = 1;
    private static final int TIMESTAMP_SIZE_V0 = 4;
    private static final int TIMESTAMP_SIZE_V1 = 8;
    private final ParsableByteArray dataScratch;
    private final Format format;
    private int parserState;
    private int remainingSampleCount;
    private int sampleBytesWritten;
    private long timestampUs;
    private TrackOutput trackOutput;
    private int version;

    static {
        HEADER_ID = Util.getIntegerCodeForString((String)"RCC\u0001");
    }

    public RawCcExtractor(Format format) {
        this.format = format;
        this.dataScratch = new ParsableByteArray(9);
        this.parserState = 0;
    }

    private boolean parseHeader(ExtractorInput extractorInput) throws IOException, InterruptedException {
        this.dataScratch.reset();
        if (extractorInput.readFully(this.dataScratch.data, 0, 8, true)) {
            if (this.dataScratch.readInt() == HEADER_ID) {
                this.version = this.dataScratch.readUnsignedByte();
                return true;
            }
            throw new IOException("Input not RawCC");
        }
        return false;
    }

    private void parseSamples(ExtractorInput extractorInput) throws IOException, InterruptedException {
        while (this.remainingSampleCount > 0) {
            this.dataScratch.reset();
            extractorInput.readFully(this.dataScratch.data, 0, 3);
            this.trackOutput.sampleData(this.dataScratch, 3);
            this.sampleBytesWritten = 3 + this.sampleBytesWritten;
            this.remainingSampleCount = -1 + this.remainingSampleCount;
        }
        int n2 = this.sampleBytesWritten;
        if (n2 > 0) {
            this.trackOutput.sampleMetadata(this.timestampUs, 1, n2, 0, null);
        }
    }

    private boolean parseTimestampAndSampleCount(ExtractorInput extractorInput) throws IOException, InterruptedException {
        block7 : {
            block6 : {
                int n2;
                block5 : {
                    this.dataScratch.reset();
                    n2 = this.version;
                    if (n2 != 0) break block5;
                    if (!extractorInput.readFully(this.dataScratch.data, 0, 5, true)) {
                        return false;
                    }
                    this.timestampUs = 1000L * this.dataScratch.readUnsignedInt() / 45L;
                    break block6;
                }
                if (n2 != 1) break block7;
                if (!extractorInput.readFully(this.dataScratch.data, 0, 9, true)) {
                    return false;
                }
                this.timestampUs = this.dataScratch.readLong();
            }
            this.remainingSampleCount = this.dataScratch.readUnsignedByte();
            this.sampleBytesWritten = 0;
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported version number: ");
        stringBuilder.append(this.version);
        throw new ParserException(stringBuilder.toString());
    }

    public final void init(ExtractorOutput extractorOutput) {
        extractorOutput.seekMap((SeekMap)new SeekMap.Unseekable(-9223372036854775807L));
        this.trackOutput = extractorOutput.track(0, 3);
        extractorOutput.endTracks();
        this.trackOutput.format(this.format);
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        do {
            int n2;
            if ((n2 = this.parserState) != 0) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        this.parseSamples(extractorInput);
                        this.parserState = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                }
                if (this.parseTimestampAndSampleCount(extractorInput)) {
                    this.parserState = 2;
                    continue;
                }
                this.parserState = 0;
                return -1;
            }
            if (!this.parseHeader(extractorInput)) break;
            this.parserState = 1;
        } while (true);
        return -1;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.parserState = 0;
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        this.dataScratch.reset();
        extractorInput.peekFully(this.dataScratch.data, 0, 8);
        int n2 = this.dataScratch.readInt();
        int n3 = HEADER_ID;
        boolean bl = false;
        if (n2 == n3) {
            bl = true;
        }
        return bl;
    }
}

