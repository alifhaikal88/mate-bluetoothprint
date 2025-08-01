/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.List;

final class SeiReader {
    private final List<Format> closedCaptionFormats;
    private final TrackOutput[] outputs;

    public SeiReader(List<Format> list) {
        this.closedCaptionFormats = list;
        this.outputs = new TrackOutput[list.size()];
    }

    public final void consume(long l2, ParsableByteArray parsableByteArray) {
        CeaUtil.consume(l2, parsableByteArray, this.outputs);
    }

    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i2 = 0; i2 < this.outputs.length; ++i2) {
            trackIdGenerator.generateNewId();
            TrackOutput trackOutput = extractorOutput.track(trackIdGenerator.getTrackId(), 3);
            Format format = (Format)this.closedCaptionFormats.get(i2);
            String string = format.sampleMimeType;
            boolean bl = "application/cea-608".equals((Object)string) || "application/cea-708".equals((Object)string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid closed caption mime type provided: ");
            stringBuilder.append(string);
            Assertions.checkArgument((boolean)bl, (Object)stringBuilder.toString());
            String string2 = format.id != null ? format.id : trackIdGenerator.getFormatId();
            trackOutput.format(Format.createTextSampleFormat((String)string2, (String)string, null, (int)-1, (int)format.selectionFlags, (String)format.language, (int)format.accessibilityChannel, null));
            this.outputs[i2] = trackOutput;
        }
    }
}

