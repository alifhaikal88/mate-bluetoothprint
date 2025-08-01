/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  android.util.Pair
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData$SchemeData
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$Unseekable
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.DefaultEbmlReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.LongArray
 *  com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig
 *  com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo
 *  java.io.IOException
 *  java.lang.ArrayIndexOutOfBoundsException
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 *  java.util.Locale
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ChunkIndex;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.DefaultEbmlReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.Sniffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.VarintReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.LongArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class MatroskaExtractor
implements Extractor {
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory(){

        public final Extractor[] createExtractors() {
            Extractor[] arrextractor = new Extractor[]{new MatroskaExtractor()};
            return arrextractor;
        }
    };
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final byte[] SSA_DIALOGUE_FORMAT;
    private static final byte[] SSA_PREFIX;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final byte[] SSA_TIMECODE_EMPTY;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000L;
    private static final byte[] SUBRIP_PREFIX;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final byte[] SUBRIP_TIMECODE_EMPTY;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000L;
    private static final String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private static final UUID WAVE_SUBFORMAT_PCM;
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs = -9223372036854775807L;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition = -1L;
    private Track currentTrack;
    private long durationTimecode = -9223372036854775807L;
    private long durationUs = -9223372036854775807L;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues = -1L;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition = -1L;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale = -9223372036854775807L;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    static {
        SUBRIP_PREFIX = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        SUBRIP_TIMECODE_EMPTY = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes((String)"Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        SSA_PREFIX = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        SSA_TIMECODE_EMPTY = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        WAVE_SUBFORMAT_PCM = new UUID(0x100000000001000L, -9223371306706625679L);
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int n2) {
        this((EbmlReader)new DefaultEbmlReader(), n2);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int n2) {
        this.reader = ebmlReader;
        ebmlReader.init((EbmlReaderOutput)new InnerEbmlReaderOutput());
        int n3 = 1;
        if ((n2 & n3) != 0) {
            n3 = 0;
        }
        this.seekForCuesEnabled = n3;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate((int)4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
    }

    static /* synthetic */ byte[] access$300() {
        return SSA_DIALOGUE_FORMAT;
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        if (this.segmentContentPosition != -1L && this.durationUs != -9223372036854775807L && (longArray2 = this.cueTimesUs) != null && longArray2.size() != 0 && (longArray = this.cueClusterPositions) != null && longArray.size() == this.cueTimesUs.size()) {
            int n2;
            int n3;
            int n4 = this.cueTimesUs.size();
            int[] arrn = new int[n4];
            long[] arrl = new long[n4];
            long[] arrl2 = new long[n4];
            long[] arrl3 = new long[n4];
            int n5 = 0;
            do {
                n3 = 0;
                if (n5 >= n4) break;
                arrl3[n5] = this.cueTimesUs.get(n5);
                arrl[n5] = this.segmentContentPosition + this.cueClusterPositions.get(n5);
                ++n5;
            } while (true);
            while (n3 < (n2 = n4 - 1)) {
                int n6 = n3 + 1;
                arrn[n3] = (int)(arrl[n6] - arrl[n3]);
                arrl2[n3] = arrl3[n6] - arrl3[n3];
                n3 = n6;
            }
            arrn[n2] = (int)(this.segmentContentPosition + this.segmentContentSize - arrl[n2]);
            arrl2[n2] = this.durationUs - arrl3[n2];
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return new ChunkIndex(arrn, arrl, arrl2, arrl3);
        }
        this.cueTimesUs = null;
        this.cueClusterPositions = null;
        return new SeekMap.Unseekable(this.durationUs);
    }

    private void commitSampleToOutput(Track track, long l2) {
        if (track.trueHdSampleRechunker != null) {
            track.trueHdSampleRechunker.sampleMetadata(track, l2);
        } else {
            if (CODEC_ID_SUBRIP.equals((Object)track.codecId)) {
                this.commitSubtitleSample(track, SUBRIP_TIMECODE_FORMAT, 19, 1000L, SUBRIP_TIMECODE_EMPTY);
            } else if (CODEC_ID_ASS.equals((Object)track.codecId)) {
                this.commitSubtitleSample(track, SSA_TIMECODE_FORMAT, 21, 10000L, SSA_TIMECODE_EMPTY);
            }
            track.output.sampleMetadata(l2, this.blockFlags, this.sampleBytesWritten, 0, track.cryptoData);
        }
        this.sampleRead = true;
        this.resetSample();
    }

    private void commitSubtitleSample(Track track, String string, int n2, long l2, byte[] arrby) {
        MatroskaExtractor.setSampleDuration(this.subtitleSample.data, this.blockDurationUs, string, n2, l2, arrby);
        TrackOutput trackOutput = track.output;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
        this.sampleBytesWritten += this.subtitleSample.limit();
    }

    private static int[] ensureArrayCapacity(int[] arrn, int n2) {
        if (arrn == null) {
            return new int[n2];
        }
        if (arrn.length >= n2) {
            return arrn;
        }
        return new int[Math.max((int)(2 * arrn.length), (int)n2)];
    }

    private static boolean isCodecSupported(String string) {
        return CODEC_ID_VP8.equals((Object)string) || CODEC_ID_VP9.equals((Object)string) || CODEC_ID_MPEG2.equals((Object)string) || CODEC_ID_MPEG4_SP.equals((Object)string) || CODEC_ID_MPEG4_ASP.equals((Object)string) || CODEC_ID_MPEG4_AP.equals((Object)string) || CODEC_ID_H264.equals((Object)string) || CODEC_ID_H265.equals((Object)string) || CODEC_ID_FOURCC.equals((Object)string) || CODEC_ID_THEORA.equals((Object)string) || CODEC_ID_OPUS.equals((Object)string) || CODEC_ID_VORBIS.equals((Object)string) || CODEC_ID_AAC.equals((Object)string) || CODEC_ID_MP2.equals((Object)string) || CODEC_ID_MP3.equals((Object)string) || CODEC_ID_AC3.equals((Object)string) || CODEC_ID_E_AC3.equals((Object)string) || CODEC_ID_TRUEHD.equals((Object)string) || CODEC_ID_DTS.equals((Object)string) || CODEC_ID_DTS_EXPRESS.equals((Object)string) || CODEC_ID_DTS_LOSSLESS.equals((Object)string) || CODEC_ID_FLAC.equals((Object)string) || CODEC_ID_ACM.equals((Object)string) || CODEC_ID_PCM_INT_LIT.equals((Object)string) || CODEC_ID_SUBRIP.equals((Object)string) || CODEC_ID_ASS.equals((Object)string) || CODEC_ID_VOBSUB.equals((Object)string) || CODEC_ID_PGS.equals((Object)string) || CODEC_ID_DVBSUB.equals((Object)string);
        {
        }
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long l2) {
        long l3;
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = l2;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap && (l3 = this.seekPositionAfterBuildingCues) != -1L) {
            positionHolder.position = l3;
            this.seekPositionAfterBuildingCues = -1L;
            return true;
        }
        return false;
    }

    private void readScratch(ExtractorInput extractorInput, int n2) throws IOException, InterruptedException {
        if (this.scratch.limit() >= n2) {
            return;
        }
        if (this.scratch.capacity() < n2) {
            ParsableByteArray parsableByteArray = this.scratch;
            parsableByteArray.reset(Arrays.copyOf((byte[])parsableByteArray.data, (int)Math.max((int)(2 * this.scratch.data.length), (int)n2)), this.scratch.limit());
        }
        extractorInput.readFully(this.scratch.data, this.scratch.limit(), n2 - this.scratch.limit());
        this.scratch.setLimit(n2);
    }

    private int readToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int n2) throws IOException, InterruptedException {
        int n3;
        int n4 = this.sampleStrippedBytes.bytesLeft();
        if (n4 > 0) {
            n3 = Math.min((int)n2, (int)n4);
            trackOutput.sampleData(this.sampleStrippedBytes, n3);
        } else {
            n3 = trackOutput.sampleData(extractorInput, n2, false);
        }
        this.sampleBytesRead = n3 + this.sampleBytesRead;
        this.sampleBytesWritten = n3 + this.sampleBytesWritten;
        return n3;
    }

    private void readToTarget(ExtractorInput extractorInput, byte[] arrby, int n2, int n3) throws IOException, InterruptedException {
        int n4 = Math.min((int)n3, (int)this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(arrby, n2 + n4, n3 - n4);
        if (n4 > 0) {
            this.sampleStrippedBytes.readBytes(arrby, n2, n4);
        }
        this.sampleBytesRead = n3 + this.sampleBytesRead;
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private long scaleTimecodeToUs(long l2) throws ParserException {
        long l3 = this.timecodeScale;
        if (l3 != -9223372036854775807L) {
            return Util.scaleLargeTimestamp((long)l2, (long)l3, (long)1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static void setSampleDuration(byte[] arrby, long l2, String string, int n2, long l3, byte[] arrby2) {
        byte[] arrby3;
        byte[] arrby4;
        if (l2 == -9223372036854775807L) {
            arrby3 = arrby4 = arrby2;
        } else {
            int n3 = (int)(l2 / 3600000000L);
            long l4 = l2 - 1000000L * (long)(n3 * 3600);
            int n4 = (int)(l4 / 60000000L);
            long l5 = l4 - 1000000L * (long)(n4 * 60);
            int n5 = (int)(l5 / 1000000L);
            int n6 = (int)((l5 - 1000000L * (long)n5) / l3);
            Locale locale = Locale.US;
            Object[] arrobject = new Object[]{n3, n4, n5, n6};
            arrby4 = Util.getUtf8Bytes((String)String.format((Locale)locale, (String)string, (Object[])arrobject));
            arrby3 = arrby2;
        }
        System.arraycopy((Object)arrby4, (int)0, (Object)arrby, (int)n2, (int)arrby3.length);
    }

    private void writeSampleData(ExtractorInput extractorInput, Track track, int n2) throws IOException, InterruptedException {
        if (CODEC_ID_SUBRIP.equals((Object)track.codecId)) {
            this.writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, n2);
            return;
        }
        if (CODEC_ID_ASS.equals((Object)track.codecId)) {
            this.writeSubtitleSampleData(extractorInput, SSA_PREFIX, n2);
            return;
        }
        TrackOutput trackOutput = track.output;
        boolean bl = this.sampleEncodingHandled;
        int n3 = 1;
        if (!bl) {
            if (track.hasContentEncryption) {
                byte by;
                boolean bl2;
                this.blockFlags = -1073741825 & this.blockFlags;
                boolean bl3 = this.sampleSignalByteRead;
                int n4 = 128;
                if (!bl3) {
                    extractorInput.readFully(this.scratch.data, 0, n3);
                    this.sampleBytesRead = n3 + this.sampleBytesRead;
                    if ((n4 & this.scratch.data[0]) != n4) {
                        this.sampleSignalByte = this.scratch.data[0];
                        this.sampleSignalByteRead = n3;
                    } else {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                }
                if (bl2 = ((by = this.sampleSignalByte) & 1) == n3) {
                    boolean bl4 = (by & 2) == 2;
                    this.blockFlags = 1073741824 | this.blockFlags;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                        this.sampleBytesRead = 8 + this.sampleBytesRead;
                        this.sampleInitializationVectorRead = n3;
                        byte[] arrby = this.scratch.data;
                        if (!bl4) {
                            n4 = 0;
                        }
                        arrby[0] = (byte)(n4 | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, n3);
                        this.sampleBytesWritten = n3 + this.sampleBytesWritten;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8);
                        this.sampleBytesWritten = 8 + this.sampleBytesWritten;
                    }
                    if (bl4) {
                        int n5;
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.data, 0, n3);
                            this.sampleBytesRead = n3 + this.sampleBytesRead;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = n3;
                        }
                        int n6 = 4 * this.samplePartitionCount;
                        this.scratch.reset(n6);
                        extractorInput.readFully(this.scratch.data, 0, n6);
                        this.sampleBytesRead = n6 + this.sampleBytesRead;
                        short s = (short)(n3 + this.samplePartitionCount / 2);
                        int n7 = 2 + s * 6;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < n7) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate((int)n7);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        int n8 = 0;
                        for (int i2 = 0; i2 < (n5 = this.samplePartitionCount); ++i2) {
                            int n9 = this.scratch.readUnsignedIntToInt();
                            if (i2 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short)(n9 - n8));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(n9 - n8);
                            }
                            n8 = n9;
                        }
                        int n10 = n2 - this.sampleBytesRead - n8;
                        if (n5 % 2 == n3) {
                            this.encryptionSubsampleDataBuffer.putInt(n10);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short)n10);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), n7);
                        trackOutput.sampleData(this.encryptionSubsampleData, n7);
                        this.sampleBytesWritten = n7 + this.sampleBytesWritten;
                    }
                }
            } else if (track.sampleStrippedBytes != null) {
                this.sampleStrippedBytes.reset(track.sampleStrippedBytes, track.sampleStrippedBytes.length);
            }
            this.sampleEncodingHandled = n3;
        }
        int n11 = n2 + this.sampleStrippedBytes.limit();
        if (!CODEC_ID_H264.equals((Object)track.codecId) && !CODEC_ID_H265.equals((Object)track.codecId)) {
            int n12;
            if (track.trueHdSampleRechunker != null) {
                if (this.sampleStrippedBytes.limit() != 0) {
                    n3 = 0;
                }
                Assertions.checkState((boolean)n3);
                track.trueHdSampleRechunker.startSample(extractorInput, this.blockFlags, n11);
            }
            while ((n12 = this.sampleBytesRead) < n11) {
                this.readToOutput(extractorInput, trackOutput, n11 - n12);
            }
        } else {
            byte[] arrby = this.nalLength.data;
            arrby[0] = 0;
            arrby[n3] = 0;
            arrby[2] = 0;
            int n13 = track.nalUnitLengthFieldLength;
            int n14 = 4 - track.nalUnitLengthFieldLength;
            while (this.sampleBytesRead < n11) {
                int n15 = this.sampleCurrentNalBytesRemaining;
                if (n15 == 0) {
                    this.readToTarget(extractorInput, arrby, n14, n13);
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten = 4 + this.sampleBytesWritten;
                    continue;
                }
                this.sampleCurrentNalBytesRemaining = n15 - this.readToOutput(extractorInput, trackOutput, n15);
            }
        }
        if (CODEC_ID_VORBIS.equals((Object)track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten = 4 + this.sampleBytesWritten;
        }
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] arrby, int n2) throws IOException, InterruptedException {
        int n3 = n2 + arrby.length;
        if (this.subtitleSample.capacity() < n3) {
            this.subtitleSample.data = Arrays.copyOf((byte[])arrby, (int)(n3 + n2));
        } else {
            System.arraycopy((Object)arrby, (int)0, (Object)this.subtitleSample.data, (int)0, (int)arrby.length);
        }
        extractorInput.readFully(this.subtitleSample.data, arrby.length, n2);
        this.subtitleSample.reset(n3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    final void binaryElement(int n2, int n3, ExtractorInput extractorInput) throws IOException, InterruptedException {
        Track track;
        int n4 = 1;
        if (n2 != 161 && n2 != 163) {
            if (n2 != 16981) {
                if (n2 != 18402) {
                    if (n2 != 21419) {
                        if (n2 != 25506) {
                            if (n2 == 30322) {
                                this.currentTrack.projectionData = new byte[n3];
                                extractorInput.readFully(this.currentTrack.projectionData, 0, n3);
                                return;
                            }
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unexpected id: ");
                            stringBuilder.append(n2);
                            throw new ParserException(stringBuilder.toString());
                        }
                        this.currentTrack.codecPrivate = new byte[n3];
                        extractorInput.readFully(this.currentTrack.codecPrivate, 0, n3);
                        return;
                    }
                    Arrays.fill((byte[])this.seekEntryIdBytes.data, (byte)0);
                    extractorInput.readFully(this.seekEntryIdBytes.data, 4 - n3, n3);
                    this.seekEntryIdBytes.setPosition(0);
                    this.seekEntryId = (int)this.seekEntryIdBytes.readUnsignedInt();
                    return;
                }
                byte[] arrby = new byte[n3];
                extractorInput.readFully(arrby, 0, n3);
                this.currentTrack.cryptoData = new TrackOutput.CryptoData(n4, arrby, 0, 0);
                return;
            }
            this.currentTrack.sampleStrippedBytes = new byte[n3];
            extractorInput.readFully(this.currentTrack.sampleStrippedBytes, 0, n3);
            return;
        }
        if (this.blockState == 0) {
            this.blockTrackNumber = (int)this.varintReader.readUnsignedVarint(extractorInput, false, (boolean)n4, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = -9223372036854775807L;
            this.blockState = n4;
            this.scratch.reset();
        }
        if ((track = (Track)this.tracks.get(this.blockTrackNumber)) == null) {
            extractorInput.skipFully(n3 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        if (this.blockState == n4) {
            this.readScratch(extractorInput, 3);
            int n5 = (6 & this.scratch.data[2]) >> n4;
            int n6 = 255;
            if (n5 == 0) {
                this.blockLacingSampleCount = n4;
                int[] arrn = MatroskaExtractor.ensureArrayCapacity(this.blockLacingSampleSizes, n4);
                this.blockLacingSampleSizes = arrn;
                arrn[0] = n3 - this.blockTrackNumberLength - 3;
            } else {
                int n7;
                if (n2 != 163) throw new ParserException("Lacing only supported in SimpleBlocks.");
                int n8 = 4;
                this.readScratch(extractorInput, n8);
                this.blockLacingSampleCount = n7 = n4 + (n6 & this.scratch.data[3]);
                int[] arrn = MatroskaExtractor.ensureArrayCapacity(this.blockLacingSampleSizes, n7);
                this.blockLacingSampleSizes = arrn;
                if (n5 == 2) {
                    int n9 = n3 - this.blockTrackNumberLength - n8;
                    int n10 = this.blockLacingSampleCount;
                    Arrays.fill((int[])arrn, (int)0, (int)n10, (int)(n9 / n10));
                } else if (n5 == n4) {
                    int n11;
                    int n12 = 0;
                    for (int i2 = 0; i2 < (n11 = this.blockLacingSampleCount) - 1; ++i2) {
                        int n13;
                        int[] arrn2;
                        this.blockLacingSampleSizes[i2] = 0;
                        do {
                            this.readScratch(extractorInput, n8 += n4);
                            n13 = n6 & this.scratch.data[n8 - 1];
                            arrn2 = this.blockLacingSampleSizes;
                            arrn2[i2] = n13 + arrn2[i2];
                        } while (n13 == n6);
                        n12 += arrn2[i2];
                    }
                    this.blockLacingSampleSizes[n11 - n4] = n3 - this.blockTrackNumberLength - n8 - n12;
                } else {
                    int n14;
                    if (n5 != 3) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected lacing value: ");
                        stringBuilder.append(n5);
                        throw new ParserException(stringBuilder.toString());
                    }
                    int n15 = 0;
                    for (int i3 = 0; i3 < (n14 = this.blockLacingSampleCount) - 1; ++i3) {
                        long l2;
                        this.blockLacingSampleSizes[i3] = 0;
                        this.readScratch(extractorInput, ++n8);
                        byte[] arrby = this.scratch.data;
                        int n16 = n8 - 1;
                        if (arrby[n16] == 0) throw new ParserException("No valid varint length mask found");
                        long l3 = 0L;
                        for (int i4 = 0; i4 < 8; ++i4) {
                            int n17 = n4 << 7 - i4;
                            if ((n17 & this.scratch.data[n16]) != 0) {
                                this.readScratch(extractorInput, n8 += i4);
                                byte[] arrby2 = this.scratch.data;
                                int n18 = n16 + 1;
                                long l4 = n6 & arrby2[n16] & ~n17;
                                int n19 = n18;
                                do {
                                    l3 = l4;
                                    if (n19 >= n8) break;
                                    long l5 = l3 << 8;
                                    byte[] arrby3 = this.scratch.data;
                                    int n20 = n19 + 1;
                                    l4 = l5 | (long)(n6 & arrby3[n19]);
                                    n19 = n20;
                                    n6 = 255;
                                } while (true);
                                if (i3 <= 0) break;
                                l3 -= (1L << 6 + i4 * 7) - 1L;
                                break;
                            }
                            n4 = 1;
                            n6 = 255;
                        }
                        if ((l2 = l3) < Integer.MIN_VALUE || l2 > Integer.MAX_VALUE) throw new ParserException("EBML lacing sample size out of range.");
                        int n21 = (int)l2;
                        int[] arrn3 = this.blockLacingSampleSizes;
                        if (i3 != 0) {
                            n21 += arrn3[i3 - 1];
                        }
                        arrn3[i3] = n21;
                        n15 += arrn3[i3];
                        n4 = 1;
                        n6 = 255;
                    }
                    this.blockLacingSampleSizes[n14 - 1] = n3 - this.blockTrackNumberLength - n8 - n15;
                }
            }
            int n22 = this.scratch.data[0] << 8 | 255 & this.scratch.data[1];
            this.blockTimeUs = this.clusterTimecodeUs + this.scaleTimecodeToUs(n22);
            boolean bl = (8 & this.scratch.data[2]) == 8;
            int n23 = track.type != 2 && (n2 != 163 || (128 & this.scratch.data[2]) != 128) ? 0 : 1;
            int n24 = bl ? Integer.MIN_VALUE : 0;
            this.blockFlags = n24 | n23;
            this.blockState = 2;
            this.blockLacingSampleIndex = 0;
        }
        if (n2 == 163) {
            int n25;
            while ((n25 = this.blockLacingSampleIndex) < this.blockLacingSampleCount) {
                this.writeSampleData(extractorInput, track, this.blockLacingSampleSizes[n25]);
                this.commitSampleToOutput(track, this.blockTimeUs + (long)(this.blockLacingSampleIndex * track.defaultSampleDurationNs / 1000));
                this.blockLacingSampleIndex = 1 + this.blockLacingSampleIndex;
            }
            this.blockState = 0;
            return;
        }
        this.writeSampleData(extractorInput, track, this.blockLacingSampleSizes[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    final void endMasterElement(int n2) throws ParserException {
        if (n2 != 160) {
            if (n2 != 174) {
                long l2;
                if (n2 != 19899) {
                    if (n2 != 25152) {
                        if (n2 != 28032) {
                            long l3;
                            if (n2 != 357149030) {
                                if (n2 != 374648427) {
                                    if (n2 != 475249515) {
                                        return;
                                    }
                                    if (this.sentSeekMap) return;
                                    this.extractorOutput.seekMap(this.buildSeekMap());
                                    this.sentSeekMap = true;
                                    return;
                                }
                                if (this.tracks.size() == 0) throw new ParserException("No valid tracks were found");
                                this.extractorOutput.endTracks();
                                return;
                            }
                            if (this.timecodeScale == -9223372036854775807L) {
                                this.timecodeScale = 1000000L;
                            }
                            if ((l3 = this.durationTimecode) == -9223372036854775807L) return;
                            this.durationUs = this.scaleTimecodeToUs(l3);
                            return;
                        }
                        if (!this.currentTrack.hasContentEncryption) return;
                        if (this.currentTrack.sampleStrippedBytes != null) throw new ParserException("Combining encryption and compression is not supported");
                        return;
                    }
                    if (!this.currentTrack.hasContentEncryption) return;
                    if (this.currentTrack.cryptoData == null) throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                    Track track = this.currentTrack;
                    DrmInitData.SchemeData[] arrschemeData = new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(C.UUID_NIL, "video/webm", this.currentTrack.cryptoData.encryptionKey)};
                    track.drmInitData = new DrmInitData(arrschemeData);
                    return;
                }
                int n3 = this.seekEntryId;
                if (n3 == -1 || (l2 = this.seekEntryPosition) == -1L) throw new ParserException("Mandatory element SeekID or SeekPosition not found");
                if (n3 != 475249515) return;
                this.cuesContentPosition = l2;
                return;
            }
            if (MatroskaExtractor.isCodecSupported(this.currentTrack.codecId)) {
                Track track = this.currentTrack;
                track.initializeOutput(this.extractorOutput, track.number);
                this.tracks.put(this.currentTrack.number, (Object)this.currentTrack);
            }
            this.currentTrack = null;
            return;
        }
        if (this.blockState != 2) {
            return;
        }
        if (!this.sampleSeenReferenceBlock) {
            this.blockFlags = 1 | this.blockFlags;
        }
        this.commitSampleToOutput((Track)this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
        this.blockState = 0;
    }

    final void floatElement(int n2, double d2) {
        if (n2 != 181) {
            if (n2 != 17545) {
                switch (n2) {
                    default: {
                        return;
                    }
                    case 21978: {
                        this.currentTrack.minMasteringLuminance = (float)d2;
                        return;
                    }
                    case 21977: {
                        this.currentTrack.maxMasteringLuminance = (float)d2;
                        return;
                    }
                    case 21976: {
                        this.currentTrack.whitePointChromaticityY = (float)d2;
                        return;
                    }
                    case 21975: {
                        this.currentTrack.whitePointChromaticityX = (float)d2;
                        return;
                    }
                    case 21974: {
                        this.currentTrack.primaryBChromaticityY = (float)d2;
                        return;
                    }
                    case 21973: {
                        this.currentTrack.primaryBChromaticityX = (float)d2;
                        return;
                    }
                    case 21972: {
                        this.currentTrack.primaryGChromaticityY = (float)d2;
                        return;
                    }
                    case 21971: {
                        this.currentTrack.primaryGChromaticityX = (float)d2;
                        return;
                    }
                    case 21970: {
                        this.currentTrack.primaryRChromaticityY = (float)d2;
                        return;
                    }
                    case 21969: 
                }
                this.currentTrack.primaryRChromaticityX = (float)d2;
                return;
            }
            this.durationTimecode = (long)d2;
            return;
        }
        this.currentTrack.sampleRate = (int)d2;
    }

    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    /*
     * Enabled aggressive block sorting
     */
    final void integerElement(int n2, long l2) throws ParserException {
        if (n2 != 20529) {
            if (n2 != 20530) {
                switch (n2) {
                    default: {
                        switch (n2) {
                            default: {
                                return;
                            }
                            case 21949: {
                                this.currentTrack.maxFrameAverageLuminance = (int)l2;
                                return;
                            }
                            case 21948: {
                                this.currentTrack.maxContentLuminance = (int)l2;
                                return;
                            }
                            case 21947: {
                                this.currentTrack.hasColorInfo = true;
                                int n3 = (int)l2;
                                if (n3 == 1) {
                                    this.currentTrack.colorSpace = 1;
                                    return;
                                }
                                if (n3 == 9) {
                                    this.currentTrack.colorSpace = 6;
                                    return;
                                }
                                if (n3 != 4 && n3 != 5 && n3 != 6 && n3 != 7) {
                                    return;
                                }
                                this.currentTrack.colorSpace = 2;
                                return;
                            }
                            case 21946: {
                                int n4 = (int)l2;
                                if (n4 != 1) {
                                    if (n4 == 16) {
                                        this.currentTrack.colorTransfer = 6;
                                        return;
                                    }
                                    if (n4 == 18) {
                                        this.currentTrack.colorTransfer = 7;
                                        return;
                                    }
                                    if (n4 != 6 && n4 != 7) {
                                        return;
                                    }
                                }
                                this.currentTrack.colorTransfer = 3;
                                return;
                            }
                            case 21945: 
                        }
                        int n5 = (int)l2;
                        if (n5 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        }
                        if (n5 != 2) {
                            return;
                        }
                        this.currentTrack.colorRange = 1;
                        return;
                    }
                    case 2807729: {
                        this.timecodeScale = l2;
                        return;
                    }
                    case 2352003: {
                        this.currentTrack.defaultSampleDurationNs = (int)l2;
                        return;
                    }
                    case 25188: {
                        this.currentTrack.audioBitDepth = (int)l2;
                        return;
                    }
                    case 22203: {
                        this.currentTrack.seekPreRollNs = l2;
                        return;
                    }
                    case 22186: {
                        this.currentTrack.codecDelayNs = l2;
                        return;
                    }
                    case 21930: {
                        Track track = this.currentTrack;
                        long l3 = l2 LCMP 1L;
                        boolean bl = false;
                        if (l3 == false) {
                            bl = true;
                        }
                        track.flagForced = bl;
                        return;
                    }
                    case 21690: {
                        this.currentTrack.displayHeight = (int)l2;
                        return;
                    }
                    case 21682: {
                        this.currentTrack.displayUnit = (int)l2;
                        return;
                    }
                    case 21680: {
                        this.currentTrack.displayWidth = (int)l2;
                        return;
                    }
                    case 21432: {
                        int n6 = (int)l2;
                        if (n6 == 0) {
                            this.currentTrack.stereoMode = 0;
                            return;
                        }
                        if (n6 == 1) {
                            this.currentTrack.stereoMode = 2;
                            return;
                        }
                        if (n6 == 3) {
                            this.currentTrack.stereoMode = 1;
                            return;
                        }
                        if (n6 != 15) {
                            return;
                        }
                        this.currentTrack.stereoMode = 3;
                        return;
                    }
                    case 21420: {
                        this.seekEntryPosition = l2 + this.segmentContentPosition;
                        return;
                    }
                    case 18408: {
                        if (l2 == 1L) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("AESSettingsCipherMode ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" not supported");
                        throw new ParserException(stringBuilder.toString());
                    }
                    case 18401: {
                        if (l2 == 5L) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("ContentEncAlgo ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" not supported");
                        throw new ParserException(stringBuilder.toString());
                    }
                    case 17143: {
                        if (l2 == 1L) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("EBMLReadVersion ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" not supported");
                        throw new ParserException(stringBuilder.toString());
                    }
                    case 17029: {
                        if (l2 >= 1L && l2 <= 2L) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("DocTypeReadVersion ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" not supported");
                        throw new ParserException(stringBuilder.toString());
                    }
                    case 16980: {
                        if (l2 == 3L) {
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("ContentCompAlgo ");
                        stringBuilder.append(l2);
                        stringBuilder.append(" not supported");
                        throw new ParserException(stringBuilder.toString());
                    }
                    case 251: {
                        this.sampleSeenReferenceBlock = true;
                        return;
                    }
                    case 241: {
                        if (this.seenClusterPositionForCurrentCuePoint) return;
                        {
                            this.cueClusterPositions.add(l2);
                            this.seenClusterPositionForCurrentCuePoint = true;
                            return;
                        }
                    }
                    case 231: {
                        this.clusterTimecodeUs = this.scaleTimecodeToUs(l2);
                        return;
                    }
                    case 215: {
                        this.currentTrack.number = (int)l2;
                        return;
                    }
                    case 186: {
                        this.currentTrack.height = (int)l2;
                        return;
                    }
                    case 179: {
                        this.cueTimesUs.add(this.scaleTimecodeToUs(l2));
                        return;
                    }
                    case 176: {
                        this.currentTrack.width = (int)l2;
                        return;
                    }
                    case 159: {
                        this.currentTrack.channelCount = (int)l2;
                        return;
                    }
                    case 155: {
                        this.blockDurationUs = this.scaleTimecodeToUs(l2);
                        return;
                    }
                    case 136: {
                        Track track = this.currentTrack;
                        long l4 = l2 LCMP 1L;
                        boolean bl = false;
                        if (l4 == false) {
                            bl = true;
                        }
                        track.flagDefault = bl;
                        return;
                    }
                    case 131: {
                        this.currentTrack.type = (int)l2;
                        return;
                    }
                }
            }
            if (l2 == 1L) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ContentEncodingScope ");
            stringBuilder.append(l2);
            stringBuilder.append(" not supported");
            throw new ParserException(stringBuilder.toString());
        }
        if (l2 == 0L) return;
        {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ContentEncodingOrder ");
            stringBuilder.append(l2);
            stringBuilder.append(" not supported");
            throw new ParserException(stringBuilder.toString());
        }
    }

    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException, InterruptedException {
        this.sampleRead = false;
        boolean bl = true;
        while (bl && !this.sampleRead) {
            bl = this.reader.read(extractorInput);
            if (!bl || !this.maybeSeekForCues(positionHolder, extractorInput.getPosition())) continue;
            return 1;
        }
        if (!bl) {
            for (int i2 = 0; i2 < this.tracks.size(); ++i2) {
                ((Track)this.tracks.valueAt(i2)).outputPendingSampleMetadata();
            }
            return -1;
        }
        return 0;
    }

    public final void release() {
    }

    public final void seek(long l2, long l3) {
        this.clusterTimecodeUs = -9223372036854775807L;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        this.resetSample();
        for (int i2 = 0; i2 < this.tracks.size(); ++i2) {
            ((Track)this.tracks.valueAt(i2)).reset();
        }
    }

    public final boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return new Sniffer().sniff(extractorInput);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    final void startMasterElement(int n2, long l2, long l3) throws ParserException {
        if (n2 != 160) {
            if (n2 != 174) {
                if (n2 != 187) {
                    if (n2 != 19899) {
                        if (n2 != 20533) {
                            if (n2 != 21968) {
                                if (n2 != 408125543) {
                                    if (n2 != 475249515) {
                                        if (n2 != 524531317) {
                                            return;
                                        }
                                        if (this.sentSeekMap) return;
                                        if (this.seekForCuesEnabled && this.cuesContentPosition != -1L) {
                                            this.seekForCues = true;
                                            return;
                                        }
                                        this.extractorOutput.seekMap((SeekMap)new SeekMap.Unseekable(this.durationUs));
                                        this.sentSeekMap = true;
                                        return;
                                    }
                                    this.cueTimesUs = new LongArray();
                                    this.cueClusterPositions = new LongArray();
                                    return;
                                }
                                long l4 = this.segmentContentPosition;
                                if (l4 != -1L && l4 != l2) {
                                    throw new ParserException("Multiple Segment elements not supported");
                                }
                                this.segmentContentPosition = l2;
                                this.segmentContentSize = l3;
                                return;
                            }
                            this.currentTrack.hasColorInfo = true;
                            return;
                        }
                        this.currentTrack.hasContentEncryption = true;
                        return;
                    }
                    this.seekEntryId = -1;
                    this.seekEntryPosition = -1L;
                    return;
                }
                this.seenClusterPositionForCurrentCuePoint = false;
                return;
            }
            this.currentTrack = new Track();
            return;
        }
        this.sampleSeenReferenceBlock = false;
    }

    final void stringElement(int n2, String string) throws ParserException {
        if (n2 != 134) {
            if (n2 != 17026) {
                if (n2 != 2274716) {
                    return;
                }
                this.currentTrack.language = string;
                return;
            }
            if (!DOC_TYPE_WEBM.equals((Object)string)) {
                if (DOC_TYPE_MATROSKA.equals((Object)string)) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DocType ");
                stringBuilder.append(string);
                stringBuilder.append(" not supported");
                throw new ParserException(stringBuilder.toString());
            }
        } else {
            this.currentTrack.codecId = string;
        }
    }

    public static @interface Flags {
    }

    private final class InnerEbmlReaderOutput
    implements EbmlReaderOutput {
        private InnerEbmlReaderOutput() {
        }

        @Override
        public final void binaryElement(int n2, int n3, ExtractorInput extractorInput) throws IOException, InterruptedException {
            MatroskaExtractor.this.binaryElement(n2, n3, extractorInput);
        }

        @Override
        public final void endMasterElement(int n2) throws ParserException {
            MatroskaExtractor.this.endMasterElement(n2);
        }

        @Override
        public final void floatElement(int n2, double d2) throws ParserException {
            MatroskaExtractor.this.floatElement(n2, d2);
        }

        @Override
        public final int getElementType(int n2) {
            switch (n2) {
                default: {
                    return 0;
                }
                case 181: 
                case 17545: 
                case 21969: 
                case 21970: 
                case 21971: 
                case 21972: 
                case 21973: 
                case 21974: 
                case 21975: 
                case 21976: 
                case 21977: 
                case 21978: {
                    return 5;
                }
                case 161: 
                case 163: 
                case 16981: 
                case 18402: 
                case 21419: 
                case 25506: 
                case 30322: {
                    return 4;
                }
                case 160: 
                case 174: 
                case 183: 
                case 187: 
                case 224: 
                case 225: 
                case 18407: 
                case 19899: 
                case 20532: 
                case 20533: 
                case 21936: 
                case 21968: 
                case 25152: 
                case 28032: 
                case 30320: 
                case 290298740: 
                case 357149030: 
                case 374648427: 
                case 408125543: 
                case 440786851: 
                case 475249515: 
                case 524531317: {
                    return 1;
                }
                case 134: 
                case 17026: 
                case 2274716: {
                    return 3;
                }
                case 131: 
                case 136: 
                case 155: 
                case 159: 
                case 176: 
                case 179: 
                case 186: 
                case 215: 
                case 231: 
                case 241: 
                case 251: 
                case 16980: 
                case 17029: 
                case 17143: 
                case 18401: 
                case 18408: 
                case 20529: 
                case 20530: 
                case 21420: 
                case 21432: 
                case 21680: 
                case 21682: 
                case 21690: 
                case 21930: 
                case 21945: 
                case 21946: 
                case 21947: 
                case 21948: 
                case 21949: 
                case 22186: 
                case 22203: 
                case 25188: 
                case 2352003: 
                case 2807729: 
            }
            return 2;
        }

        @Override
        public final void integerElement(int n2, long l2) throws ParserException {
            MatroskaExtractor.this.integerElement(n2, l2);
        }

        @Override
        public final boolean isLevel1Element(int n2) {
            return n2 == 357149030 || n2 == 524531317 || n2 == 475249515 || n2 == 374648427;
            {
            }
        }

        @Override
        public final void startMasterElement(int n2, long l2, long l3) throws ParserException {
            MatroskaExtractor.this.startMasterElement(n2, l2, l3);
        }

        @Override
        public final void stringElement(int n2, String string) throws ParserException {
            MatroskaExtractor.this.stringElement(n2, string);
        }
    }

    private static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        public int audioBitDepth = -1;
        public int channelCount = 1;
        public long codecDelayNs = 0L;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange = -1;
        public int colorSpace = -1;
        public int colorTransfer = -1;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight = -1;
        public int displayUnit = 0;
        public int displayWidth = -1;
        public DrmInitData drmInitData;
        public boolean flagDefault = true;
        public boolean flagForced;
        public boolean hasColorInfo = false;
        public boolean hasContentEncryption;
        public int height = -1;
        private String language = "eng";
        public int maxContentLuminance = 1000;
        public int maxFrameAverageLuminance = 200;
        public float maxMasteringLuminance = -1.0f;
        public float minMasteringLuminance = -1.0f;
        public int nalUnitLengthFieldLength;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX = -1.0f;
        public float primaryBChromaticityY = -1.0f;
        public float primaryGChromaticityX = -1.0f;
        public float primaryGChromaticityY = -1.0f;
        public float primaryRChromaticityX = -1.0f;
        public float primaryRChromaticityY = -1.0f;
        public byte[] projectionData = null;
        public int sampleRate = 8000;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs = 0L;
        public int stereoMode = -1;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX = -1.0f;
        public float whitePointChromaticityY = -1.0f;
        public int width = -1;

        private Track() {
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX != -1.0f && this.primaryRChromaticityY != -1.0f && this.primaryGChromaticityX != -1.0f && this.primaryGChromaticityY != -1.0f && this.primaryBChromaticityX != -1.0f && this.primaryBChromaticityY != -1.0f && this.whitePointChromaticityX != -1.0f && this.whitePointChromaticityY != -1.0f && this.maxMasteringLuminance != -1.0f && this.minMasteringLuminance != -1.0f) {
                byte[] arrby = new byte[25];
                ByteBuffer byteBuffer = ByteBuffer.wrap((byte[])arrby);
                byteBuffer.put((byte)0);
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryRChromaticityX));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryRChromaticityY));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryGChromaticityX));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryGChromaticityY));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryBChromaticityX));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.primaryBChromaticityY));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.whitePointChromaticityX));
                byteBuffer.putShort((short)(0.5f + 50000.0f * this.whitePointChromaticityY));
                byteBuffer.putShort((short)(0.5f + this.maxMasteringLuminance));
                byteBuffer.putShort((short)(0.5f + this.minMasteringLuminance));
                byteBuffer.putShort((short)this.maxContentLuminance);
                byteBuffer.putShort((short)this.maxFrameAverageLuminance);
                return arrby;
            }
            return null;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            byte[] arrby;
            int n2;
            block5 : {
                try {
                    parsableByteArray.skipBytes(16);
                    long l2 = parsableByteArray.readLittleEndianUnsignedInt();
                    if (l2 == 1482049860L) {
                        return new Pair((Object)"video/3gpp", null);
                    }
                    if (l2 != 826496599L) break block5;
                    n2 = 20 + parsableByteArray.getPosition();
                    arrby = parsableByteArray.data;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    ParserException parserException = new ParserException("Error parsing FourCC private data");
                    throw parserException;
                }
            }
            Log.w((String)MatroskaExtractor.TAG, (String)"Unknown FourCC. Setting mimeType to video/x-unknown");
            return new Pair((Object)"video/x-unknown", null);
            while (n2 < -4 + arrby.length) {
                if (arrby[n2] == 0 && arrby[n2 + 1] == 0 && arrby[n2 + 2] == 1 && arrby[n2 + 3] == 15) {
                    return new Pair((Object)"video/wvc1", (Object)Collections.singletonList((Object)Arrays.copyOfRange((byte[])arrby, (int)n2, (int)arrby.length)));
                }
                ++n2;
            }
            throw new ParserException("Failed to find FourCC VC1 initialization data");
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            block4 : {
                long l2;
                long l3;
                try {
                    int n2 = parsableByteArray.readLittleEndianUnsignedShort();
                    if (n2 == 1) {
                        return true;
                    }
                    if (n2 != 65534) break block4;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw new ParserException("Error parsing MS/ACM codec private");
                }
                parsableByteArray.setPosition(24);
                return parsableByteArray.readLong() == WAVE_SUBFORMAT_PCM.getMostSignificantBits() && (l3 = parsableByteArray.readLong()) == (l2 = WAVE_SUBFORMAT_PCM.getLeastSignificantBits());
            }
            return false;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        private static List<byte[]> parseVorbisCodecPrivate(byte[] arrby) throws ParserException {
            block11 : {
                int n2;
                byte[] arrby2;
                if (arrby[0] != 2) throw new ParserException("Error parsing vorbis codec private");
                int n3 = 1;
                int n4 = 0;
                do {
                    if (arrby[n3] != -1) break;
                    n4 += 255;
                    ++n3;
                } while (true);
                int n5 = n3 + 1;
                int n6 = n4 + arrby[n3];
                int n7 = 0;
                do {
                    if (arrby[n5] != -1) break;
                    n7 += 255;
                    ++n5;
                } while (true);
                int n8 = n5 + 1;
                try {
                    n2 = n7 + arrby[n5];
                    if (arrby[n8] != 1) throw new ParserException("Error parsing vorbis codec private");
                    arrby2 = new byte[n6];
                    System.arraycopy((Object)arrby, (int)n8, (Object)arrby2, (int)0, (int)n6);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    ParserException parserException = new ParserException("Error parsing vorbis codec private");
                    throw parserException;
                }
                int n9 = n8 + n6;
                if (arrby[n9] != 3) throw new ParserException("Error parsing vorbis codec private");
                int n10 = n9 + n2;
                if (arrby[n10] != 5) break block11;
                byte[] arrby3 = new byte[arrby.length - n10];
                System.arraycopy((Object)arrby, (int)n10, (Object)arrby3, (int)0, (int)(arrby.length - n10));
                ArrayList arrayList = new ArrayList(2);
                arrayList.add((Object)arrby2);
                arrayList.add((Object)arrby3);
                return arrayList;
            }
            throw new ParserException("Error parsing vorbis codec private");
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Lifted jumps to return sites
         */
        public final void initializeOutput(ExtractorOutput var1_1, int var2_2) throws ParserException {
            block78 : {
                block81 : {
                    block80 : {
                        block79 : {
                            block77 : {
                                var3_3 = this.codecId;
                                var3_3.hashCode();
                                var5_4 = var3_3.hashCode();
                                var6_5 = 1;
                                switch (var5_4) {
                                    case 1951062397: {
                                        if (!var3_3.equals((Object)"A_OPUS")) break;
                                        var7_6 = 28;
                                        ** break;
                                    }
                                    case 1950789798: {
                                        if (!var3_3.equals((Object)"A_FLAC")) break;
                                        var7_6 = 27;
                                        ** break;
                                    }
                                    case 1950749482: {
                                        if (!var3_3.equals((Object)"A_EAC3")) break;
                                        var7_6 = 26;
                                        ** break;
                                    }
                                    case 1809237540: {
                                        if (!var3_3.equals((Object)"V_MPEG2")) break;
                                        var7_6 = 25;
                                        ** break;
                                    }
                                    case 1422270023: {
                                        if (!var3_3.equals((Object)"S_TEXT/UTF8")) break;
                                        var7_6 = 24;
                                        ** break;
                                    }
                                    case 855502857: {
                                        if (!var3_3.equals((Object)"V_MPEGH/ISO/HEVC")) break;
                                        var7_6 = 23;
                                        ** break;
                                    }
                                    case 738597099: {
                                        if (!var3_3.equals((Object)"S_TEXT/ASS")) break;
                                        var7_6 = 22;
                                        ** break;
                                    }
                                    case 725957860: {
                                        if (!var3_3.equals((Object)"A_PCM/INT/LIT")) break;
                                        var7_6 = 21;
                                        ** break;
                                    }
                                    case 542569478: {
                                        if (!var3_3.equals((Object)"A_DTS/EXPRESS")) break;
                                        var7_6 = 20;
                                        ** break;
                                    }
                                    case 444813526: {
                                        if (!var3_3.equals((Object)"V_THEORA")) break;
                                        var7_6 = 19;
                                        ** break;
                                    }
                                    case 99146302: {
                                        if (!var3_3.equals((Object)"S_HDMV/PGS")) break;
                                        var7_6 = 18;
                                        ** break;
                                    }
                                    case 82338134: {
                                        if (!var3_3.equals((Object)"V_VP9")) break;
                                        var7_6 = 17;
                                        ** break;
                                    }
                                    case 82338133: {
                                        if (!var3_3.equals((Object)"V_VP8")) break;
                                        var7_6 = 16;
                                        ** break;
                                    }
                                    case 62927045: {
                                        if (!var3_3.equals((Object)"A_DTS")) break;
                                        var7_6 = 15;
                                        ** break;
                                    }
                                    case 62923603: {
                                        if (!var3_3.equals((Object)"A_AC3")) break;
                                        var7_6 = 14;
                                        ** break;
                                    }
                                    case 62923557: {
                                        if (!var3_3.equals((Object)"A_AAC")) break;
                                        var7_6 = 13;
                                        ** break;
                                    }
                                    case -356037306: {
                                        if (!var3_3.equals((Object)"A_DTS/LOSSLESS")) break;
                                        var7_6 = 12;
                                        ** break;
                                    }
                                    case -425012669: {
                                        if (!var3_3.equals((Object)"S_VOBSUB")) break;
                                        var7_6 = 11;
                                        ** break;
                                    }
                                    case -538363109: {
                                        if (!var3_3.equals((Object)"V_MPEG4/ISO/AVC")) break;
                                        var7_6 = 10;
                                        ** break;
                                    }
                                    case -538363189: {
                                        if (!var3_3.equals((Object)"V_MPEG4/ISO/ASP")) break;
                                        var7_6 = 9;
                                        ** break;
                                    }
                                    case -933872740: {
                                        if (!var3_3.equals((Object)"S_DVBSUB")) break;
                                        var7_6 = 8;
                                        ** break;
                                    }
                                    case -1373388978: {
                                        if (!var3_3.equals((Object)"V_MS/VFW/FOURCC")) break;
                                        var7_6 = 7;
                                        ** break;
                                    }
                                    case -1482641357: {
                                        if (!var3_3.equals((Object)"A_MPEG/L3")) break;
                                        var7_6 = 6;
                                        ** break;
                                    }
                                    case -1482641358: {
                                        if (!var3_3.equals((Object)"A_MPEG/L2")) break;
                                        var7_6 = 5;
                                        ** break;
                                    }
                                    case -1730367663: {
                                        if (!var3_3.equals((Object)"A_VORBIS")) break;
                                        var7_6 = 4;
                                        ** break;
                                    }
                                    case -1784763192: {
                                        if (!var3_3.equals((Object)"A_TRUEHD")) break;
                                        var7_6 = 3;
                                        ** break;
                                    }
                                    case -1985379776: {
                                        if (!var3_3.equals((Object)"A_MS/ACM")) break;
                                        var7_6 = 2;
                                        ** break;
                                    }
                                    case -2095575984: {
                                        if (!var3_3.equals((Object)"V_MPEG4/ISO/SP")) break;
                                        var7_6 = 1;
                                        ** break;
                                    }
                                    case -2095576542: {
                                        if (var3_3.equals((Object)"V_MPEG4/ISO/AP")) break block77;
                                    }
                                }
                                var7_6 = -1;
                                ** break;
                            }
                            var7_6 = 0;
lbl124: // 30 sources:
                            var8_7 = "audio/x-unknown";
                            switch (var7_6) {
                                default: {
                                    throw new ParserException("Unrecognized codec identifier.");
                                }
                                case 28: {
                                    var10_8 = new ArrayList(3);
                                    var10_8.add((Object)this.codecPrivate);
                                    var10_8.add((Object)ByteBuffer.allocate((int)8).order(ByteOrder.nativeOrder()).putLong(this.codecDelayNs).array());
                                    var10_8.add((Object)ByteBuffer.allocate((int)8).order(ByteOrder.nativeOrder()).putLong(this.seekPreRollNs).array());
                                    var8_7 = "audio/opus";
                                    var12_26 = -1;
                                    var13_27 = 5760;
                                    break block78;
                                }
                                case 27: {
                                    var10_9 = Collections.singletonList((Object)this.codecPrivate);
                                    var11_28 = "audio/flac";
                                    break block79;
                                }
                                case 26: {
                                    var59_29 = "audio/eac3";
                                    ** GOTO lbl239
                                }
                                case 25: {
                                    var59_29 = "video/mpeg2";
                                    ** GOTO lbl239
                                }
                                case 24: {
                                    var8_7 = "application/x-subrip";
                                    ** GOTO lbl260
                                }
                                case 23: {
                                    var72_30 = HevcConfig.parse(new ParsableByteArray(this.codecPrivate));
                                    var65_31 = var72_30.initializationData;
                                    this.nalUnitLengthFieldLength = var72_30.nalUnitLengthFieldLength;
                                    var11_28 = "video/hevc";
                                    ** GOTO lbl203
                                }
                                case 22: {
                                    var8_7 = "text/x-ssa";
                                    ** GOTO lbl260
                                }
                                case 21: {
                                    var52_32 = Util.getPcmEncoding((int)this.audioBitDepth);
                                    if (var52_32 != 0) ** GOTO lbl252
                                    var66_33 = new StringBuilder();
                                    var66_33.append("Unsupported PCM bit depth: ");
                                    var66_33.append(this.audioBitDepth);
                                    var66_33.append(". Setting mimeType to ");
                                    var66_33.append(var8_7);
                                    Log.w((String)"MatroskaExtractor", (String)var66_33.toString());
                                    ** GOTO lbl260
                                }
                                case 19: {
                                    var59_29 = "video/x-unknown";
                                    ** GOTO lbl239
                                }
                                case 18: {
                                    var8_7 = "application/pgs";
                                    ** GOTO lbl260
                                }
                                case 17: {
                                    var59_29 = "video/x-vnd.on2.vp9";
                                    ** GOTO lbl239
                                }
                                case 16: {
                                    var59_29 = "video/x-vnd.on2.vp8";
                                    ** GOTO lbl239
                                }
                                case 15: 
                                case 20: {
                                    var59_29 = "audio/vnd.dts";
                                    ** GOTO lbl239
                                }
                                case 14: {
                                    var59_29 = "audio/ac3";
                                    ** GOTO lbl239
                                }
                                case 13: {
                                    var10_14 = Collections.singletonList((Object)this.codecPrivate);
                                    var11_28 = "audio/mp4a-latm";
                                    break block79;
                                }
                                case 12: {
                                    var59_29 = "audio/vnd.dts.hd";
                                    ** GOTO lbl239
                                }
                                case 11: {
                                    var10_15 = Collections.singletonList((Object)this.codecPrivate);
                                    var8_7 = "application/vobsub";
                                    break block80;
                                }
                                case 10: {
                                    var64_34 = AvcConfig.parse((ParsableByteArray)new ParsableByteArray(this.codecPrivate));
                                    var65_31 = var64_34.initializationData;
                                    this.nalUnitLengthFieldLength = var64_34.nalUnitLengthFieldLength;
                                    var11_28 = "video/avc";
lbl203: // 2 sources:
                                    var10_16 = var65_31;
                                    break block79;
                                }
                                case 8: {
                                    var62_35 = new byte[4];
                                    var63_36 = this.codecPrivate;
                                    var62_35[0] = var63_36[0];
                                    var62_35[var6_5] = var63_36[var6_5];
                                    var62_35[2] = var63_36[2];
                                    var62_35[3] = var63_36[3];
                                    var10_18 = Collections.singletonList((Object)var62_35);
                                    var8_7 = "application/dvbsubs";
                                    break block80;
                                }
                                case 7: {
                                    var61_37 = Track.parseFourCcPrivate(new ParsableByteArray(this.codecPrivate));
                                    var11_28 = (String)var61_37.first;
                                    var10_19 = (List)var61_37.second;
                                    break block79;
                                }
                                case 6: {
                                    var60_38 = "audio/mpeg";
                                    ** GOTO lbl225
                                }
                                case 5: {
                                    var60_38 = "audio/mpeg-L2";
lbl225: // 2 sources:
                                    var8_7 = var60_38;
                                    var12_26 = -1;
                                    var13_27 = 4096;
                                    var10_20 = null;
                                    break block78;
                                }
                                case 4: {
                                    var10_21 = Track.parseVorbisCodecPrivate(this.codecPrivate);
                                    var8_7 = "audio/vorbis";
                                    var12_26 = -1;
                                    var13_27 = 8192;
                                    break block78;
                                }
                                case 3: {
                                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                                    var59_29 = "audio/true-hd";
lbl239: // 9 sources:
                                    var8_7 = var59_29;
                                    ** GOTO lbl260
                                }
                                case 2: {
                                    if (!Track.parseMsAcmCodecPrivate(new ParsableByteArray(this.codecPrivate))) ** GOTO lbl256
                                    var52_32 = Util.getPcmEncoding((int)this.audioBitDepth);
                                    if (var52_32 != 0) ** GOTO lbl252
                                    var53_39 = new StringBuilder();
                                    var53_39.append("Unsupported PCM bit depth: ");
                                    var53_39.append(this.audioBitDepth);
                                    var53_39.append(". Setting mimeType to ");
                                    var53_39.append(var8_7);
                                    Log.w((String)"MatroskaExtractor", (String)var53_39.toString());
                                    ** GOTO lbl260
lbl252: // 2 sources:
                                    var12_26 = var52_32;
                                    var8_7 = "audio/raw";
                                    var10_10 = null;
                                    break block81;
lbl256: // 1 sources:
                                    var48_40 = new StringBuilder();
                                    var48_40.append("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
                                    var48_40.append(var8_7);
                                    Log.w((String)"MatroskaExtractor", (String)var48_40.toString());
lbl260: // 7 sources:
                                    var10_11 = null;
                                    break block80;
                                }
                                case 0: 
                                case 1: 
                                case 9: 
                            }
                            var9_41 = this.codecPrivate;
                            if (var9_41 == null) {
                                var10_22 = null;
                            } else {
                                var10_23 = Collections.singletonList((Object)var9_41);
                            }
                            var11_28 = "video/mp4v-es";
                        }
                        var8_7 = var11_28;
                    }
                    var12_26 = -1;
                }
                var13_27 = -1;
            }
            var14_42 = false | this.flagDefault;
            var15_43 = this.flagForced;
            var16_44 = 0;
            if (var15_43) {
                var16_44 = 2;
            }
            var17_45 = var14_42 | var16_44;
            if (MimeTypes.isAudio(var8_7)) {
                var43_46 = Integer.toString((int)var2_2);
                var44_47 = this.channelCount;
                var45_48 = this.sampleRate;
                var46_49 = this.drmInitData;
                var47_50 = this.language;
                var24_51 = Format.createAudioSampleFormat((String)var43_46, (String)var8_7, null, (int)-1, (int)var13_27, (int)var44_47, (int)var45_48, (int)var12_26, (List)var10_25, (DrmInitData)var46_49, (int)var17_45, (String)var47_50);
            } else if (MimeTypes.isVideo(var8_7)) {
                if (this.displayUnit == 0) {
                    var41_52 = this.displayWidth;
                    var29_53 = -1;
                    if (var41_52 == var29_53) {
                        var41_52 = this.width;
                    }
                    this.displayWidth = var41_52;
                    var42_54 = this.displayHeight;
                    if (var42_54 == var29_53) {
                        var42_54 = this.height;
                    }
                    this.displayHeight = var42_54;
                } else {
                    var29_53 = -1;
                }
                var30_55 = this.displayWidth;
                var31_57 = var30_55 != var29_53 && (var40_56 = this.displayHeight) != var29_53 ? (float)(var30_55 * this.height) / (float)(var40_56 * this.width) : -1.0f;
                if (this.hasColorInfo) {
                    var39_58 = this.getHdrStaticInfo();
                    var32_59 = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, var39_58);
                } else {
                    var32_59 = null;
                }
                var33_60 = Integer.toString((int)var2_2);
                var34_61 = this.width;
                var35_62 = this.height;
                var36_63 = this.projectionData;
                var37_64 = this.stereoMode;
                var38_65 = this.drmInitData;
                var24_51 = Format.createVideoSampleFormat((String)var33_60, (String)var8_7, null, (int)-1, (int)var13_27, (int)var34_61, (int)var35_62, (float)-1.0f, (List)var10_25, (int)-1, (float)var31_57, (byte[])var36_63, (int)var37_64, (ColorInfo)var32_59, (DrmInitData)var38_65);
                var6_5 = 2;
            } else {
                if ("application/x-subrip".equals((Object)var8_7)) {
                    var24_51 = Format.createTextSampleFormat((String)Integer.toString((int)var2_2), (String)var8_7, (int)var17_45, (String)this.language, (DrmInitData)this.drmInitData);
                } else if ("text/x-ssa".equals((Object)var8_7)) {
                    var18_66 = new ArrayList(2);
                    var18_66.add((Object)MatroskaExtractor.access$300());
                    var18_66.add((Object)this.codecPrivate);
                    var21_67 = Integer.toString((int)var2_2);
                    var22_68 = this.language;
                    var23_69 = this.drmInitData;
                    var24_51 = Format.createTextSampleFormat((String)var21_67, (String)var8_7, null, (int)-1, (int)var17_45, (String)var22_68, (int)-1, (DrmInitData)var23_69, (long)Long.MAX_VALUE, (List)var18_66);
                } else {
                    if (!"application/vobsub".equals((Object)var8_7) && !"application/pgs".equals((Object)var8_7)) {
                        if ("application/dvbsubs".equals((Object)var8_7) == false) throw new ParserException("Unexpected MIME type.");
                    }
                    var26_70 = Integer.toString((int)var2_2);
                    var27_71 = this.language;
                    var28_72 = this.drmInitData;
                    var24_51 = Format.createImageSampleFormat((String)var26_70, (String)var8_7, null, (int)-1, (int)var17_45, (List)var10_25, (String)var27_71, (DrmInitData)var28_72);
                }
                var6_5 = 3;
            }
            this.output = var25_73 = var1_1.track(this.number, var6_5);
            var25_73.format(var24_51);
        }

        public final void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this);
            }
        }

        public final void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }
    }

    private static final class TrueHdSampleRechunker {
        private int blockFlags;
        private int chunkSize;
        private boolean foundSyncframe;
        private int sampleCount;
        private final byte[] syncframePrefix = new byte[10];
        private long timeUs;

        public final void outputPendingSampleMetadata(Track track) {
            if (this.foundSyncframe && this.sampleCount > 0) {
                track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
                this.sampleCount = 0;
            }
        }

        public final void reset() {
            this.foundSyncframe = false;
        }

        public final void sampleMetadata(Track track, long l2) {
            int n2;
            if (!this.foundSyncframe) {
                return;
            }
            int n3 = this.sampleCount;
            this.sampleCount = n2 = n3 + 1;
            if (n3 == 0) {
                this.timeUs = l2;
            }
            if (n2 < 16) {
                return;
            }
            track.output.sampleMetadata(this.timeUs, this.blockFlags, this.chunkSize, 0, track.cryptoData);
            this.sampleCount = 0;
        }

        public final void startSample(ExtractorInput extractorInput, int n2, int n3) throws IOException, InterruptedException {
            if (!this.foundSyncframe) {
                extractorInput.peekFully(this.syncframePrefix, 0, 10);
                extractorInput.resetPeekPosition();
                if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) == -1) {
                    return;
                }
                this.foundSyncframe = true;
                this.sampleCount = 0;
            }
            if (this.sampleCount == 0) {
                this.blockFlags = n2;
                this.chunkSize = 0;
            }
            this.chunkSize = n3 + this.chunkSize;
        }
    }

}

