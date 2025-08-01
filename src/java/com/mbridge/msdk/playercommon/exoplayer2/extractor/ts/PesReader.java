/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray
 *  com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

public final class PesReader
implements TsPayloadReader {
    private static final int HEADER_SIZE = 9;
    private static final int MAX_HEADER_EXTENSION_SIZE = 10;
    private static final int PES_SCRATCH_SIZE = 10;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_BODY = 3;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_HEADER_EXTENSION = 2;
    private static final String TAG = "PesReader";
    private int bytesRead;
    private boolean dataAlignmentIndicator;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private int payloadSize;
    private final ParsableBitArray pesScratch;
    private boolean ptsFlag;
    private final ElementaryStreamReader reader;
    private boolean seenFirstDts;
    private int state;
    private long timeUs;
    private TimestampAdjuster timestampAdjuster;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.reader = elementaryStreamReader;
        this.pesScratch = new ParsableBitArray(new byte[10]);
        this.state = 0;
    }

    private boolean continueRead(ParsableByteArray parsableByteArray, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)parsableByteArray.bytesLeft(), (int)(n2 - this.bytesRead));
        if (n4 <= 0) {
            return true;
        }
        if (arrby == null) {
            parsableByteArray.skipBytes(n4);
        } else {
            parsableByteArray.readBytes(arrby, this.bytesRead, n4);
        }
        this.bytesRead = n3 = n4 + this.bytesRead;
        return n3 == n2;
    }

    private boolean parseHeader() {
        int n2;
        this.pesScratch.setPosition(0);
        int n3 = this.pesScratch.readBits(24);
        if (n3 != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected start code prefix: ");
            stringBuilder.append(n3);
            Log.w((String)TAG, (String)stringBuilder.toString());
            this.payloadSize = -1;
            return false;
        }
        this.pesScratch.skipBits(8);
        int n4 = this.pesScratch.readBits(16);
        this.pesScratch.skipBits(5);
        this.dataAlignmentIndicator = this.pesScratch.readBit();
        this.pesScratch.skipBits(2);
        this.ptsFlag = this.pesScratch.readBit();
        this.dtsFlag = this.pesScratch.readBit();
        this.pesScratch.skipBits(6);
        this.extendedHeaderLength = n2 = this.pesScratch.readBits(8);
        if (n4 == 0) {
            this.payloadSize = -1;
            return true;
        }
        this.payloadSize = -9 + (n4 + 6) - n2;
        return true;
    }

    private void parseHeaderExtension() {
        this.pesScratch.setPosition(0);
        this.timeUs = -9223372036854775807L;
        if (this.ptsFlag) {
            this.pesScratch.skipBits(4);
            long l2 = (long)this.pesScratch.readBits(3) << 30;
            this.pesScratch.skipBits(1);
            long l3 = l2 | (long)(this.pesScratch.readBits(15) << 15);
            this.pesScratch.skipBits(1);
            long l4 = l3 | (long)this.pesScratch.readBits(15);
            this.pesScratch.skipBits(1);
            if (!this.seenFirstDts && this.dtsFlag) {
                this.pesScratch.skipBits(4);
                long l5 = (long)this.pesScratch.readBits(3) << 30;
                this.pesScratch.skipBits(1);
                long l6 = l5 | (long)(this.pesScratch.readBits(15) << 15);
                this.pesScratch.skipBits(1);
                long l7 = l6 | (long)this.pesScratch.readBits(15);
                this.pesScratch.skipBits(1);
                this.timestampAdjuster.adjustTsTimestamp(l7);
                this.seenFirstDts = true;
            }
            this.timeUs = this.timestampAdjuster.adjustTsTimestamp(l4);
        }
    }

    private void setState(int n2) {
        this.state = n2;
        this.bytesRead = 0;
    }

    public final void consume(ParsableByteArray parsableByteArray, boolean bl) throws ParserException {
        if (bl) {
            int n2 = this.state;
            if (n2 != 2) {
                if (n2 == 3) {
                    if (this.payloadSize != -1) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected start indicator: expected ");
                        stringBuilder.append(this.payloadSize);
                        stringBuilder.append(" more bytes");
                        Log.w((String)TAG, (String)stringBuilder.toString());
                    }
                    this.reader.packetFinished();
                }
            } else {
                Log.w((String)TAG, (String)"Unexpected start indicator reading extended header");
            }
            this.setState(1);
        }
        while (parsableByteArray.bytesLeft() > 0) {
            int n3 = this.state;
            if (n3 != 0) {
                if (n3 != 1) {
                    if (n3 != 2) {
                        int n4;
                        if (n3 != 3) continue;
                        int n5 = parsableByteArray.bytesLeft();
                        int n6 = this.payloadSize;
                        int n7 = n6 == -1 ? 0 : n5 - n6;
                        if (n7 > 0) {
                            parsableByteArray.setLimit((n5 -= n7) + parsableByteArray.getPosition());
                        }
                        this.reader.consume(parsableByteArray);
                        int n8 = this.payloadSize;
                        if (n8 == -1) continue;
                        this.payloadSize = n4 = n8 - n5;
                        if (n4 != 0) continue;
                        this.reader.packetFinished();
                        this.setState(1);
                        continue;
                    }
                    int n9 = Math.min((int)10, (int)this.extendedHeaderLength);
                    if (!this.continueRead(parsableByteArray, this.pesScratch.data, n9) || !this.continueRead(parsableByteArray, null, this.extendedHeaderLength)) continue;
                    this.parseHeaderExtension();
                    this.reader.packetStarted(this.timeUs, this.dataAlignmentIndicator);
                    this.setState(3);
                    continue;
                }
                if (!this.continueRead(parsableByteArray, this.pesScratch.data, 9)) continue;
                boolean bl2 = this.parseHeader();
                int n10 = 0;
                if (bl2) {
                    n10 = 2;
                }
                this.setState(n10);
                continue;
            }
            parsableByteArray.skipBytes(parsableByteArray.bytesLeft());
        }
    }

    public final void init(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.timestampAdjuster = timestampAdjuster;
        this.reader.createTracks(extractorOutput, trackIdGenerator);
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.seenFirstDts = false;
        this.reader.seek();
    }
}

