/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.FlacReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.VorbisReader
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.FlacReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OpusReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.VorbisReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

public class OggExtractor
implements Extractor {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        @Override
        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new OggExtractor()};
            return arrextractor;
        }
    };
    private static final int MAX_VERIFICATION_BYTES = 8;
    private ExtractorOutput output;
    private StreamReader streamReader;
    private boolean streamReaderInitialized;

    private static ParsableByteArray resetPosition(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(0);
        return parsableByteArray;
    }

    private boolean sniffInternal(ExtractorInput extractorInput) throws IOException, InterruptedException {
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.populate(extractorInput, true)) {
            if ((2 & oggPageHeader.type) != 2) {
                return false;
            }
            int n2 = Math.min((int)oggPageHeader.bodySize, (int)8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(n2);
            extractorInput.peekFully(parsableByteArray.data, 0, n2);
            if (FlacReader.verifyBitstreamType((ParsableByteArray)OggExtractor.resetPosition(parsableByteArray))) {
                this.streamReader = new FlacReader();
                return true;
            }
            if (VorbisReader.verifyBitstreamType((ParsableByteArray)OggExtractor.resetPosition(parsableByteArray))) {
                this.streamReader = new VorbisReader();
                return true;
            }
            if (OpusReader.verifyBitstreamType(OggExtractor.resetPosition(parsableByteArray))) {
                this.streamReader = new OpusReader();
                return true;
            }
        }
        return false;
    }

    public void init(ExtractorOutput extractorOutput) {
        this.output = extractorOutput;
    }

    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        if (this.streamReader == null) {
            if (this.sniffInternal(extractorInput)) {
                extractorInput.resetPeekPosition();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.streamReaderInitialized) {
            TrackOutput trackOutput = this.output.track(0, 1);
            this.output.endTracks();
            this.streamReader.init(this.output, trackOutput);
            this.streamReaderInitialized = true;
        }
        return this.streamReader.read(extractorInput, positionHolder);
    }

    public void release() {
    }

    public void seek(long l2, long l3) {
        StreamReader streamReader = this.streamReader;
        if (streamReader != null) {
            streamReader.seek(l2, l3);
        }
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        try {
            boolean bl = this.sniffInternal(extractorInput);
            return bl;
        }
        catch (ParserException parserException) {
            return false;
        }
    }

}

