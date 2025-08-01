/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.audio.DtsUtil;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

public final class DtsReader
implements ElementaryStreamReader {
    private static final int HEADER_SIZE = 18;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private Format format;
    private String formatId;
    private final ParsableByteArray headerScratchBytes = new ParsableByteArray(new byte[18]);
    private final String language;
    private TrackOutput output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private int syncBytes;
    private long timeUs;

    public DtsReader(String string) {
        this.language = string;
    }

    private boolean continueRead(ParsableByteArray parsableByteArray, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)parsableByteArray.bytesLeft(), (int)(n2 - this.bytesRead));
        parsableByteArray.readBytes(arrby, this.bytesRead, n4);
        this.bytesRead = n3 = n4 + this.bytesRead;
        return n3 == n2;
    }

    private void parseHeader() {
        byte[] arrby = this.headerScratchBytes.data;
        if (this.format == null) {
            Format format;
            this.format = format = DtsUtil.parseDtsFormat(arrby, this.formatId, this.language, null);
            this.output.format(format);
        }
        this.sampleSize = DtsUtil.getDtsFrameSize(arrby);
        this.sampleDurationUs = (int)(1000000L * (long)DtsUtil.parseDtsAudioSampleCount(arrby) / (long)this.format.sampleRate);
    }

    private boolean skipToNextSync(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.bytesLeft() > 0) {
            int n2;
            int n3;
            this.syncBytes = n2 = this.syncBytes << 8;
            this.syncBytes = n3 = n2 | parsableByteArray.readUnsignedByte();
            if (!DtsUtil.isSyncWord(n3)) continue;
            this.headerScratchBytes.data[0] = (byte)(255 & this.syncBytes >> 24);
            this.headerScratchBytes.data[1] = (byte)(255 & this.syncBytes >> 16);
            this.headerScratchBytes.data[2] = (byte)(255 & this.syncBytes >> 8);
            this.headerScratchBytes.data[3] = (byte)(255 & this.syncBytes);
            this.bytesRead = 4;
            this.syncBytes = 0;
            return true;
        }
        return false;
    }

    public final void consume(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.bytesLeft() > 0) {
            int n2 = this.state;
            if (n2 != 0) {
                if (n2 != 1) {
                    int n3;
                    if (n2 != 2) continue;
                    int n4 = Math.min((int)parsableByteArray.bytesLeft(), (int)(this.sampleSize - this.bytesRead));
                    this.output.sampleData(parsableByteArray, n4);
                    this.bytesRead = n3 = n4 + this.bytesRead;
                    int n5 = this.sampleSize;
                    if (n3 != n5) continue;
                    this.output.sampleMetadata(this.timeUs, 1, n5, 0, null);
                    this.timeUs += this.sampleDurationUs;
                    this.state = 0;
                    continue;
                }
                if (!this.continueRead(parsableByteArray, this.headerScratchBytes.data, 18)) continue;
                this.parseHeader();
                this.headerScratchBytes.setPosition(0);
                this.output.sampleData(this.headerScratchBytes, 18);
                this.state = 2;
                continue;
            }
            if (!this.skipToNextSync(parsableByteArray)) continue;
            this.state = 1;
        }
    }

    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        this.output = extractorOutput.track(trackIdGenerator.getTrackId(), 1);
    }

    public final void packetFinished() {
    }

    public final void packetStarted(long l2, boolean bl) {
        this.timeUs = l2;
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.syncBytes = 0;
    }
}

