/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Ac3Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H262Reader
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Ac3Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H262Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.MpegAudioReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

public final class PsExtractor
implements Extractor {
    public static final int AUDIO_STREAM = 192;
    public static final int AUDIO_STREAM_MASK = 224;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        @Override
        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new PsExtractor()};
            return arrextractor;
        }
    };
    private static final long MAX_SEARCH_LENGTH = 0x100000L;
    private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192L;
    private static final int MAX_STREAM_ID_PLUS_ONE = 256;
    private static final int MPEG_PROGRAM_END_CODE = 441;
    private static final int PACKET_START_CODE_PREFIX = 1;
    private static final int PACK_START_CODE = 442;
    public static final int PRIVATE_STREAM_1 = 189;
    private static final int SYSTEM_HEADER_START_CODE = 443;
    public static final int VIDEO_STREAM = 224;
    public static final int VIDEO_STREAM_MASK = 240;
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private long lastTrackPosition;
    private ExtractorOutput output;
    private final ParsableByteArray psPacketBuffer;
    private final SparseArray<PesReader> psPayloadReaders;
    private final TimestampAdjuster timestampAdjuster;

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.timestampAdjuster = timestampAdjuster;
        this.psPacketBuffer = new ParsableByteArray(4096);
        this.psPayloadReaders = new SparseArray();
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.output = extractorOutput;
        extractorOutput.seekMap((SeekMap)new SeekMap.Unseekable(-9223372036854775807L));
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        if (!extractorInput.peekFully(this.psPacketBuffer.data, 0, 4, true)) {
            return -1;
        }
        this.psPacketBuffer.setPosition(0);
        int n2 = this.psPacketBuffer.readInt();
        if (n2 == 441) {
            return -1;
        }
        if (n2 == 442) {
            extractorInput.peekFully(this.psPacketBuffer.data, 0, 10);
            this.psPacketBuffer.setPosition(9);
            extractorInput.skipFully(14 + (7 & this.psPacketBuffer.readUnsignedByte()));
            return 0;
        }
        if (n2 == 443) {
            extractorInput.peekFully(this.psPacketBuffer.data, 0, 2);
            this.psPacketBuffer.setPosition(0);
            extractorInput.skipFully(6 + this.psPacketBuffer.readUnsignedShort());
            return 0;
        }
        if ((n2 & -256) >> 8 != 1) {
            extractorInput.skipFully(1);
            return 0;
        }
        int n3 = n2 & 255;
        PesReader pesReader = (PesReader)this.psPayloadReaders.get(n3);
        if (!this.foundAllTracks) {
            if (pesReader == null) {
                Object object;
                if (n3 == 189) {
                    object = new Ac3Reader();
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = extractorInput.getPosition();
                } else if ((n3 & 224) == 192) {
                    object = new MpegAudioReader();
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = extractorInput.getPosition();
                } else {
                    int n4 = n3 & 240;
                    object = null;
                    if (n4 == 224) {
                        object = new H262Reader();
                        this.foundVideoTrack = true;
                        this.lastTrackPosition = extractorInput.getPosition();
                    }
                }
                if (object != null) {
                    TsPayloadReader.TrackIdGenerator trackIdGenerator = new TsPayloadReader.TrackIdGenerator(n3, 256);
                    object.createTracks(this.output, trackIdGenerator);
                    pesReader = new PesReader((ElementaryStreamReader)object, this.timestampAdjuster);
                    this.psPayloadReaders.put(n3, (Object)pesReader);
                }
            }
            long l2 = this.foundAudioTrack && this.foundVideoTrack ? 8192L + this.lastTrackPosition : 0x100000L;
            if (extractorInput.getPosition() > l2) {
                this.foundAllTracks = true;
                this.output.endTracks();
            }
        }
        extractorInput.peekFully(this.psPacketBuffer.data, 0, 2);
        this.psPacketBuffer.setPosition(0);
        int n5 = 6 + this.psPacketBuffer.readUnsignedShort();
        if (pesReader == null) {
            extractorInput.skipFully(n5);
            return 0;
        }
        this.psPacketBuffer.reset(n5);
        extractorInput.readFully(this.psPacketBuffer.data, 0, n5);
        this.psPacketBuffer.setPosition(6);
        pesReader.consume(this.psPacketBuffer);
        ParsableByteArray parsableByteArray = this.psPacketBuffer;
        parsableByteArray.setLimit(parsableByteArray.capacity());
        return 0;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.timestampAdjuster.reset();
        for (int i2 = 0; i2 < this.psPayloadReaders.size(); ++i2) {
            ((PesReader)this.psPayloadReaders.valueAt(i2)).seek();
        }
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        byte[] arrby = new byte[14];
        extractorInput.peekFully(arrby, 0, 14);
        if (442 != ((255 & arrby[0]) << 24 | (255 & arrby[1]) << 16 | (255 & arrby[2]) << 8 | 255 & arrby[3])) {
            return false;
        }
        if ((196 & arrby[4]) != 68) {
            return false;
        }
        if ((4 & arrby[6]) != 4) {
            return false;
        }
        if ((4 & arrby[8]) != 4) {
            return false;
        }
        if ((1 & arrby[9]) != 1) {
            return false;
        }
        if ((3 & arrby[12]) != 3) {
            return false;
        }
        extractorInput.advancePeekPosition(7 & arrby[13]);
        extractorInput.peekFully(arrby, 0, 3);
        int n2 = (255 & arrby[0]) << 16 | (255 & arrby[1]) << 8 | 255 & arrby[2];
        boolean bl = false;
        if (1 == n2) {
            bl = true;
        }
        return bl;
    }

    private static final class PesReader {
        private static final int PES_SCRATCH_SIZE = 64;
        private boolean dtsFlag;
        private int extendedHeaderLength;
        private final ElementaryStreamReader pesPayloadReader;
        private final ParsableBitArray pesScratch;
        private boolean ptsFlag;
        private boolean seenFirstDts;
        private long timeUs;
        private final TimestampAdjuster timestampAdjuster;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.pesPayloadReader = elementaryStreamReader;
            this.timestampAdjuster = timestampAdjuster;
            this.pesScratch = new ParsableBitArray(new byte[64]);
        }

        private void parseHeader() {
            this.pesScratch.skipBits(8);
            this.ptsFlag = this.pesScratch.readBit();
            this.dtsFlag = this.pesScratch.readBit();
            this.pesScratch.skipBits(6);
            this.extendedHeaderLength = this.pesScratch.readBits(8);
        }

        private void parseHeaderExtension() {
            this.timeUs = 0L;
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

        public final void consume(ParsableByteArray parsableByteArray) throws ParserException {
            parsableByteArray.readBytes(this.pesScratch.data, 0, 3);
            this.pesScratch.setPosition(0);
            this.parseHeader();
            parsableByteArray.readBytes(this.pesScratch.data, 0, this.extendedHeaderLength);
            this.pesScratch.setPosition(0);
            this.parseHeaderExtension();
            this.pesPayloadReader.packetStarted(this.timeUs, true);
            this.pesPayloadReader.consume(parsableByteArray);
            this.pesPayloadReader.packetFinished();
        }

        public final void seek() {
            this.seenFirstDts = false;
            this.pesPayloadReader.seek();
        }
    }

}

