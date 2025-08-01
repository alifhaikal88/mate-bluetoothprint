/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$DvbSubtitleInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

public final class DvbSubtitleReader
implements ElementaryStreamReader {
    private int bytesToCheck;
    private final TrackOutput[] outputs;
    private int sampleBytesWritten;
    private long sampleTimeUs;
    private final List<TsPayloadReader.DvbSubtitleInfo> subtitleInfos;
    private boolean writingSample;

    public DvbSubtitleReader(List<TsPayloadReader.DvbSubtitleInfo> list) {
        this.subtitleInfos = list;
        this.outputs = new TrackOutput[list.size()];
    }

    private boolean checkNextByte(ParsableByteArray parsableByteArray, int n2) {
        if (parsableByteArray.bytesLeft() == 0) {
            return false;
        }
        if (parsableByteArray.readUnsignedByte() != n2) {
            this.writingSample = false;
        }
        this.bytesToCheck = -1 + this.bytesToCheck;
        return this.writingSample;
    }

    public final void consume(ParsableByteArray parsableByteArray) {
        if (this.writingSample) {
            if (this.bytesToCheck == 2 && !this.checkNextByte(parsableByteArray, 32)) {
                return;
            }
            int n2 = this.bytesToCheck;
            if (n2 == 1 && !this.checkNextByte(parsableByteArray, 0)) {
                return;
            }
            int n3 = parsableByteArray.getPosition();
            int n4 = parsableByteArray.bytesLeft();
            for (TrackOutput trackOutput : this.outputs) {
                parsableByteArray.setPosition(n3);
                trackOutput.sampleData(parsableByteArray, n4);
            }
            this.sampleBytesWritten = n4 + this.sampleBytesWritten;
        }
    }

    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i2 = 0; i2 < this.outputs.length; ++i2) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = (TsPayloadReader.DvbSubtitleInfo)this.subtitleInfos.get(i2);
            trackIdGenerator.generateNewId();
            TrackOutput trackOutput = extractorOutput.track(trackIdGenerator.getTrackId(), 3);
            trackOutput.format(Format.createImageSampleFormat((String)trackIdGenerator.getFormatId(), (String)"application/dvbsubs", null, (int)-1, (int)0, (List)Collections.singletonList((Object)dvbSubtitleInfo.initializationData), (String)dvbSubtitleInfo.language, null));
            this.outputs[i2] = trackOutput;
        }
    }

    public final void packetFinished() {
        if (this.writingSample) {
            TrackOutput[] arrtrackOutput = this.outputs;
            int n2 = arrtrackOutput.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrtrackOutput[i2].sampleMetadata(this.sampleTimeUs, 1, this.sampleBytesWritten, 0, null);
            }
            this.writingSample = false;
        }
    }

    public final void packetStarted(long l2, boolean bl) {
        if (!bl) {
            return;
        }
        this.writingSample = true;
        this.sampleTimeUs = l2;
        this.sampleBytesWritten = 0;
        this.bytesToCheck = 2;
    }

    public final void seek() {
        this.writingSample = false;
    }
}

