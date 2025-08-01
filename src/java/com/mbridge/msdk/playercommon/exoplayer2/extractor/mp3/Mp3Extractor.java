/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Id3Peeker
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.VbriSeeker
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.XingSeeker
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder$FramePredicate
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Id3Peeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.ConstantBitrateSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.VbriSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.XingSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Annotation;

public final class Mp3Extractor
implements Extractor {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new Mp3Extractor()};
            return arrextractor;
        }
    };
    public static final int FLAG_DISABLE_ID3_METADATA = 2;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    private static final int MAX_SNIFF_BYTES = 16384;
    private static final int MAX_SYNC_BYTES = 131072;
    private static final int MPEG_AUDIO_HEADER_MASK = -128000;
    private static final int SCRATCH_LENGTH = 10;
    private static final int SEEK_HEADER_INFO;
    private static final int SEEK_HEADER_UNSET;
    private static final int SEEK_HEADER_VBRI;
    private static final int SEEK_HEADER_XING;
    private long basisTimeUs;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private final long forcedFirstSampleTimestampUs;
    private final GaplessInfoHolder gaplessInfoHolder;
    private final Id3Peeker id3Peeker;
    private Metadata metadata;
    private int sampleBytesRemaining;
    private long samplesRead;
    private final ParsableByteArray scratch;
    private Seeker seeker;
    private final MpegAudioHeader synchronizedHeader;
    private int synchronizedHeaderData;
    private TrackOutput trackOutput;

    static {
        SEEK_HEADER_XING = Util.getIntegerCodeForString((String)"Xing");
        SEEK_HEADER_INFO = Util.getIntegerCodeForString((String)"Info");
        SEEK_HEADER_VBRI = Util.getIntegerCodeForString((String)"VBRI");
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int n2) {
        this(n2, -9223372036854775807L);
    }

    public Mp3Extractor(int n2, long l2) {
        this.flags = n2;
        this.forcedFirstSampleTimestampUs = l2;
        this.scratch = new ParsableByteArray(10);
        this.synchronizedHeader = new MpegAudioHeader();
        this.gaplessInfoHolder = new GaplessInfoHolder();
        this.basisTimeUs = -9223372036854775807L;
        this.id3Peeker = new Id3Peeker();
    }

    private Seeker getConstantBitrateSeeker(ExtractorInput extractorInput) throws IOException, InterruptedException {
        extractorInput.peekFully(this.scratch.data, 0, 4);
        this.scratch.setPosition(0);
        MpegAudioHeader.populateHeader((int)this.scratch.readInt(), (MpegAudioHeader)this.synchronizedHeader);
        ConstantBitrateSeeker constantBitrateSeeker = new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader);
        return constantBitrateSeeker;
    }

    private static int getSeekFrameHeader(ParsableByteArray parsableByteArray, int n2) {
        if (parsableByteArray.limit() >= n2 + 4) {
            parsableByteArray.setPosition(n2);
            int n3 = parsableByteArray.readInt();
            if (n3 == SEEK_HEADER_XING || n3 == SEEK_HEADER_INFO) {
                return n3;
            }
        }
        if (parsableByteArray.limit() >= 40) {
            parsableByteArray.setPosition(36);
            int n4 = parsableByteArray.readInt();
            int n5 = SEEK_HEADER_VBRI;
            if (n4 == n5) {
                return n5;
            }
        }
        return 0;
    }

    private static boolean headersMatch(int n2, long l2) {
        return (long)(n2 & -128000) == (l2 & -128000L);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private Seeker maybeReadSeekFrame(ExtractorInput var1_1) throws IOException, InterruptedException {
        block6 : {
            block5 : {
                var2_2 = new ParsableByteArray(this.synchronizedHeader.frameSize);
                var1_1.peekFully(var2_2.data, 0, this.synchronizedHeader.frameSize);
                if ((1 & this.synchronizedHeader.version) == 0) break block5;
                if (this.synchronizedHeader.channels == 1) ** GOTO lbl-1000
                var3_3 = 36;
                break block6;
            }
            if (this.synchronizedHeader.channels != 1) lbl-1000: // 2 sources:
            {
                var3_3 = 21;
            } else {
                var3_3 = 13;
            }
        }
        var4_4 = Mp3Extractor.getSeekFrameHeader(var2_2, var3_3);
        if (var4_4 != Mp3Extractor.SEEK_HEADER_XING && var4_4 != Mp3Extractor.SEEK_HEADER_INFO) {
            if (var4_4 == Mp3Extractor.SEEK_HEADER_VBRI) {
                var7_5 = VbriSeeker.create((long)var1_1.getLength(), (long)var1_1.getPosition(), (MpegAudioHeader)this.synchronizedHeader, (ParsableByteArray)var2_2);
                var1_1.skipFully(this.synchronizedHeader.frameSize);
                return var7_5;
            }
            var1_1.resetPeekPosition();
            return null;
        }
        var5_6 = XingSeeker.create((long)var1_1.getLength(), (long)var1_1.getPosition(), (MpegAudioHeader)this.synchronizedHeader, (ParsableByteArray)var2_2);
        if (var5_6 != null && !this.gaplessInfoHolder.hasGaplessInfo()) {
            var1_1.resetPeekPosition();
            var1_1.advancePeekPosition(var3_3 + 141);
            var1_1.peekFully(this.scratch.data, 0, 3);
            this.scratch.setPosition(0);
            this.gaplessInfoHolder.setFromXingHeaderValue(this.scratch.readUnsignedInt24());
        }
        var1_1.skipFully(this.synchronizedHeader.frameSize);
        if (var5_6 == null) return var5_6;
        if (var5_6.isSeekable() != false) return var5_6;
        if (var4_4 != Mp3Extractor.SEEK_HEADER_INFO) return var5_6;
        return this.getConstantBitrateSeeker(var1_1);
    }

    private int readSample(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int n2;
        int n3;
        if (this.sampleBytesRemaining == 0) {
            extractorInput.resetPeekPosition();
            if (!extractorInput.peekFully(this.scratch.data, 0, 4, true)) {
                return -1;
            }
            this.scratch.setPosition(0);
            int n4 = this.scratch.readInt();
            if (Mp3Extractor.headersMatch(n4, this.synchronizedHeaderData) && MpegAudioHeader.getFrameSize((int)n4) != -1) {
                MpegAudioHeader.populateHeader((int)n4, (MpegAudioHeader)this.synchronizedHeader);
                if (this.basisTimeUs == -9223372036854775807L) {
                    this.basisTimeUs = this.seeker.getTimeUs(extractorInput.getPosition());
                    if (this.forcedFirstSampleTimestampUs != -9223372036854775807L) {
                        long l2 = this.seeker.getTimeUs(0L);
                        this.basisTimeUs += this.forcedFirstSampleTimestampUs - l2;
                    }
                }
                this.sampleBytesRemaining = this.synchronizedHeader.frameSize;
            } else {
                extractorInput.skipFully(1);
                this.synchronizedHeaderData = 0;
                return 0;
            }
        }
        if ((n2 = this.trackOutput.sampleData(extractorInput, this.sampleBytesRemaining, true)) == -1) {
            return -1;
        }
        this.sampleBytesRemaining = n3 = this.sampleBytesRemaining - n2;
        if (n3 > 0) {
            return 0;
        }
        long l3 = this.basisTimeUs + 1000000L * this.samplesRead / (long)this.synchronizedHeader.sampleRate;
        this.trackOutput.sampleMetadata(l3, 1, this.synchronizedHeader.frameSize, 0, null);
        this.samplesRead += (long)this.synchronizedHeader.samplesPerFrame;
        this.sampleBytesRemaining = 0;
        return 0;
    }

    private boolean synchronize(ExtractorInput extractorInput, boolean bl) throws IOException, InterruptedException {
        int n2;
        int n3;
        int n4 = bl ? 16384 : 131072;
        extractorInput.resetPeekPosition();
        if (extractorInput.getPosition() == 0L) {
            Metadata metadata;
            boolean bl2 = (2 & this.flags) != 0;
            Object object = bl2 ? GaplessInfoHolder.GAPLESS_INFO_ID3_FRAME_PREDICATE : null;
            this.metadata = metadata = this.id3Peeker.peekId3Data(extractorInput, object);
            if (metadata != null) {
                this.gaplessInfoHolder.setFromMetadata(metadata);
            }
            n3 = (int)extractorInput.getPeekPosition();
            if (!bl) {
                extractorInput.skipFully(n3);
            }
            n2 = 0;
        } else {
            n2 = 0;
            n3 = 0;
        }
        int n5 = 0;
        int n6 = 0;
        do {
            int n7;
            block17 : {
                block15 : {
                    block16 : {
                        byte[] arrby;
                        boolean bl3;
                        if (!extractorInput.peekFully(arrby = this.scratch.data, 0, 4, bl3 = n2 > 0)) break block15;
                        this.scratch.setPosition(0);
                        int n8 = this.scratch.readInt();
                        if (n5 != 0 && !Mp3Extractor.headersMatch(n8, n5) || (n7 = MpegAudioHeader.getFrameSize((int)n8)) == -1) {
                            int n9 = n6 + 1;
                            if (n6 == n4) {
                                if (bl) {
                                    return false;
                                }
                                throw new ParserException("Searched too many bytes.");
                            }
                            if (bl) {
                                extractorInput.resetPeekPosition();
                                extractorInput.advancePeekPosition(n3 + n9);
                            } else {
                                extractorInput.skipFully(1);
                            }
                            n6 = n9;
                            n2 = 0;
                            n5 = 0;
                            continue;
                        }
                        if (++n2 != 1) break block16;
                        MpegAudioHeader.populateHeader((int)n8, (MpegAudioHeader)this.synchronizedHeader);
                        n5 = n8;
                        break block17;
                    }
                    if (n2 != 4) break block17;
                }
                if (bl) {
                    extractorInput.skipFully(n3 + n6);
                } else {
                    extractorInput.resetPeekPosition();
                }
                this.synchronizedHeaderData = n5;
                return true;
            }
            extractorInput.advancePeekPosition(n7 - 4);
        } while (true);
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        this.trackOutput = extractorOutput.track(0, 1);
        this.extractorOutput.endTracks();
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        if (this.synchronizedHeaderData == 0) {
            try {
                this.synchronize(extractorInput, false);
            }
            catch (EOFException eOFException) {
                return -1;
            }
        }
        if (this.seeker == null) {
            Seeker seeker;
            this.seeker = seeker = this.maybeReadSeekFrame(extractorInput);
            if (seeker == null || !seeker.isSeekable() && (1 & this.flags) != 0) {
                this.seeker = this.getConstantBitrateSeeker(extractorInput);
            }
            this.extractorOutput.seekMap((SeekMap)this.seeker);
            TrackOutput trackOutput = this.trackOutput;
            String string = this.synchronizedHeader.mimeType;
            int n2 = this.synchronizedHeader.channels;
            int n3 = this.synchronizedHeader.sampleRate;
            int n4 = this.gaplessInfoHolder.encoderDelay;
            int n5 = this.gaplessInfoHolder.encoderPadding;
            Metadata metadata = (2 & this.flags) != 0 ? null : this.metadata;
            trackOutput.format(Format.createAudioSampleFormat(null, (String)string, null, (int)-1, (int)4096, (int)n2, (int)n3, (int)-1, (int)n4, (int)n5, null, null, (int)0, null, (Metadata)metadata));
        }
        return this.readSample(extractorInput);
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = -9223372036854775807L;
        this.samplesRead = 0L;
        this.sampleBytesRemaining = 0;
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return this.synchronize(extractorInput, true);
    }

    public static @interface Flags {
    }

    static interface Seeker
    extends SeekMap {
        public long getTimeUs(long var1);
    }

}

