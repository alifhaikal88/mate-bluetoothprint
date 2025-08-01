/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

public final class MpegAudioReader
implements ElementaryStreamReader {
    private static final int HEADER_SIZE = 4;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_FRAME = 2;
    private static final int STATE_READING_HEADER = 1;
    private String formatId;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final MpegAudioHeader header;
    private final ParsableByteArray headerScratch;
    private final String language;
    private boolean lastByteWasFF;
    private TrackOutput output;
    private int state = 0;
    private long timeUs;

    public MpegAudioReader() {
        this(null);
    }

    public MpegAudioReader(String string) {
        ParsableByteArray parsableByteArray;
        this.headerScratch = parsableByteArray = new ParsableByteArray(4);
        parsableByteArray.data[0] = -1;
        this.header = new MpegAudioHeader();
        this.language = string;
    }

    private void findHeader(ParsableByteArray parsableByteArray) {
        byte[] arrby = parsableByteArray.data;
        int n2 = parsableByteArray.limit();
        for (int i2 = parsableByteArray.getPosition(); i2 < n2; ++i2) {
            boolean bl = (255 & arrby[i2]) == 255;
            boolean bl2 = this.lastByteWasFF && (224 & arrby[i2]) == 224;
            this.lastByteWasFF = bl;
            if (!bl2) continue;
            parsableByteArray.setPosition(i2 + 1);
            this.lastByteWasFF = false;
            this.headerScratch.data[1] = arrby[i2];
            this.frameBytesRead = 2;
            this.state = 1;
            return;
        }
        parsableByteArray.setPosition(n2);
    }

    private void readFrameRemainder(ParsableByteArray parsableByteArray) {
        int n2;
        int n3 = Math.min((int)parsableByteArray.bytesLeft(), (int)(this.frameSize - this.frameBytesRead));
        this.output.sampleData(parsableByteArray, n3);
        this.frameBytesRead = n2 = n3 + this.frameBytesRead;
        int n4 = this.frameSize;
        if (n2 < n4) {
            return;
        }
        this.output.sampleMetadata(this.timeUs, 1, n4, 0, null);
        this.timeUs += this.frameDurationUs;
        this.frameBytesRead = 0;
        this.state = 0;
    }

    private void readHeaderRemainder(ParsableByteArray parsableByteArray) {
        int n2;
        int n3 = Math.min((int)parsableByteArray.bytesLeft(), (int)(4 - this.frameBytesRead));
        parsableByteArray.readBytes(this.headerScratch.data, this.frameBytesRead, n3);
        this.frameBytesRead = n2 = n3 + this.frameBytesRead;
        if (n2 < 4) {
            return;
        }
        this.headerScratch.setPosition(0);
        if (!MpegAudioHeader.populateHeader((int)this.headerScratch.readInt(), (MpegAudioHeader)this.header)) {
            this.frameBytesRead = 0;
            this.state = 1;
            return;
        }
        this.frameSize = this.header.frameSize;
        if (!this.hasOutputFormat) {
            this.frameDurationUs = 1000000L * (long)this.header.samplesPerFrame / (long)this.header.sampleRate;
            Format format = Format.createAudioSampleFormat((String)this.formatId, (String)this.header.mimeType, null, (int)-1, (int)4096, (int)this.header.channels, (int)this.header.sampleRate, null, null, (int)0, (String)this.language);
            this.output.format(format);
            this.hasOutputFormat = true;
        }
        this.headerScratch.setPosition(0);
        this.output.sampleData(this.headerScratch, 4);
        this.state = 2;
    }

    public final void consume(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.bytesLeft() > 0) {
            int n2 = this.state;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) continue;
                    this.readFrameRemainder(parsableByteArray);
                    continue;
                }
                this.readHeaderRemainder(parsableByteArray);
                continue;
            }
            this.findHeader(parsableByteArray);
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
        this.frameBytesRead = 0;
        this.lastByteWasFF = false;
    }
}

