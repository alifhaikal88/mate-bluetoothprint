/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ParsableNalUnitBitArray
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.NalUnitTargetBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SeiReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableNalUnitBitArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class H264Reader
implements ElementaryStreamReader {
    private static final int NAL_UNIT_TYPE_PPS = 8;
    private static final int NAL_UNIT_TYPE_SEI = 6;
    private static final int NAL_UNIT_TYPE_SPS = 7;
    private final boolean allowNonIdrKeyframes;
    private final boolean detectAccessUnits;
    private String formatId;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private final NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private SampleReader sampleReader;
    private final NalUnitTargetBuffer sei;
    private final SeiReader seiReader;
    private final ParsableByteArray seiWrapper;
    private final NalUnitTargetBuffer sps;
    private long totalBytesWritten;

    public H264Reader(SeiReader seiReader, boolean bl, boolean bl2) {
        this.seiReader = seiReader;
        this.allowNonIdrKeyframes = bl;
        this.detectAccessUnits = bl2;
        this.prefixFlags = new boolean[3];
        this.sps = new NalUnitTargetBuffer(7, 128);
        this.pps = new NalUnitTargetBuffer(8, 128);
        this.sei = new NalUnitTargetBuffer(6, 128);
        this.seiWrapper = new ParsableByteArray();
    }

    private void endNalUnit(long l2, int n2, int n3, long l3) {
        if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
            this.sps.endNalUnit(n3);
            this.pps.endNalUnit(n3);
            if (!this.hasOutputFormat) {
                if (this.sps.isCompleted() && this.pps.isCompleted()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)Arrays.copyOf((byte[])this.sps.nalData, (int)this.sps.nalLength));
                    arrayList.add((Object)Arrays.copyOf((byte[])this.pps.nalData, (int)this.pps.nalLength));
                    NalUnitUtil.SpsData spsData = NalUnitUtil.parseSpsNalUnit(this.sps.nalData, 3, this.sps.nalLength);
                    NalUnitUtil.PpsData ppsData = NalUnitUtil.parsePpsNalUnit(this.pps.nalData, 3, this.pps.nalLength);
                    this.output.format(Format.createVideoSampleFormat((String)this.formatId, (String)"video/avc", null, (int)-1, (int)-1, (int)spsData.width, (int)spsData.height, (float)-1.0f, (List)arrayList, (int)-1, (float)spsData.pixelWidthAspectRatio, null));
                    this.hasOutputFormat = true;
                    this.sampleReader.putSps(spsData);
                    this.sampleReader.putPps(ppsData);
                    this.sps.reset();
                    this.pps.reset();
                }
            } else if (this.sps.isCompleted()) {
                NalUnitUtil.SpsData spsData = NalUnitUtil.parseSpsNalUnit(this.sps.nalData, 3, this.sps.nalLength);
                this.sampleReader.putSps(spsData);
                this.sps.reset();
            } else if (this.pps.isCompleted()) {
                NalUnitUtil.PpsData ppsData = NalUnitUtil.parsePpsNalUnit(this.pps.nalData, 3, this.pps.nalLength);
                this.sampleReader.putPps(ppsData);
                this.pps.reset();
            }
        }
        if (this.sei.endNalUnit(n3)) {
            int n4 = NalUnitUtil.unescapeStream(this.sei.nalData, this.sei.nalLength);
            this.seiWrapper.reset(this.sei.nalData, n4);
            this.seiWrapper.setPosition(4);
            this.seiReader.consume(l3, this.seiWrapper);
        }
        this.sampleReader.endNalUnit(l2, n2);
    }

    private void nalUnitData(byte[] arrby, int n2, int n3) {
        if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
            this.sps.appendToNalUnit(arrby, n2, n3);
            this.pps.appendToNalUnit(arrby, n2, n3);
        }
        this.sei.appendToNalUnit(arrby, n2, n3);
        this.sampleReader.appendToNalUnit(arrby, n2, n3);
    }

    private void startNalUnit(long l2, int n2, long l3) {
        if (!this.hasOutputFormat || this.sampleReader.needsSpsPps()) {
            this.sps.startNalUnit(n2);
            this.pps.startNalUnit(n2);
        }
        this.sei.startNalUnit(n2);
        this.sampleReader.startNalUnit(l2, n2, l3);
    }

    public final void consume(ParsableByteArray parsableByteArray) {
        int n2 = parsableByteArray.getPosition();
        int n3 = parsableByteArray.limit();
        byte[] arrby = parsableByteArray.data;
        this.totalBytesWritten += (long)parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
        do {
            int n4;
            if ((n4 = NalUnitUtil.findNalUnit(arrby, n2, n3, this.prefixFlags)) == n3) {
                this.nalUnitData(arrby, n2, n3);
                return;
            }
            int n5 = NalUnitUtil.getNalUnitType(arrby, n4);
            int n6 = n4 - n2;
            if (n6 > 0) {
                this.nalUnitData(arrby, n2, n4);
            }
            int n7 = n3 - n4;
            long l2 = this.totalBytesWritten - (long)n7;
            int n8 = n6 < 0 ? -n6 : 0;
            this.endNalUnit(l2, n7, n8, this.pesTimeUs);
            this.startNalUnit(l2, n5, this.pesTimeUs);
            n2 = n4 + 3;
        } while (true);
    }

    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        TrackOutput trackOutput;
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        this.output = trackOutput = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
        this.sampleReader = new SampleReader(trackOutput, this.allowNonIdrKeyframes, this.detectAccessUnits);
        this.seiReader.createTracks(extractorOutput, trackIdGenerator);
    }

    public final void packetFinished() {
    }

    public final void packetStarted(long l2, boolean bl) {
        this.pesTimeUs = l2;
    }

    public final void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.sps.reset();
        this.pps.reset();
        this.sei.reset();
        this.sampleReader.reset();
        this.totalBytesWritten = 0L;
    }

    private static final class SampleReader {
        private static final int DEFAULT_BUFFER_SIZE = 128;
        private static final int NAL_UNIT_TYPE_AUD = 9;
        private static final int NAL_UNIT_TYPE_IDR = 5;
        private static final int NAL_UNIT_TYPE_NON_IDR = 1;
        private static final int NAL_UNIT_TYPE_PARTITION_A = 2;
        private final boolean allowNonIdrKeyframes;
        private final ParsableNalUnitBitArray bitArray;
        private byte[] buffer;
        private int bufferLength;
        private final boolean detectAccessUnits;
        private boolean isFilling;
        private long nalUnitStartPosition;
        private long nalUnitTimeUs;
        private int nalUnitType;
        private final TrackOutput output;
        private final SparseArray<NalUnitUtil.PpsData> pps;
        private SliceHeaderData previousSliceHeader;
        private boolean readingSample;
        private boolean sampleIsKeyframe;
        private long samplePosition;
        private long sampleTimeUs;
        private SliceHeaderData sliceHeader;
        private final SparseArray<NalUnitUtil.SpsData> sps;

        public SampleReader(TrackOutput trackOutput, boolean bl, boolean bl2) {
            this.output = trackOutput;
            this.allowNonIdrKeyframes = bl;
            this.detectAccessUnits = bl2;
            this.sps = new SparseArray();
            this.pps = new SparseArray();
            this.previousSliceHeader = new SliceHeaderData();
            this.sliceHeader = new SliceHeaderData();
            byte[] arrby = new byte[128];
            this.buffer = arrby;
            this.bitArray = new ParsableNalUnitBitArray(arrby, 0, 0);
            this.reset();
        }

        private void outputSample(int n2) {
            int n3 = this.sampleIsKeyframe;
            int n4 = (int)(this.nalUnitStartPosition - this.samplePosition);
            this.output.sampleMetadata(this.sampleTimeUs, n3, n4, n2, null);
        }

        public final void appendToNalUnit(byte[] arrby, int n2, int n3) {
            int n4;
            int n5;
            int n6;
            int n7;
            NalUnitUtil.SpsData spsData;
            boolean bl;
            boolean bl2;
            int n8;
            int n9;
            boolean bl3;
            int n10;
            boolean bl4;
            int n11;
            int n12;
            block30 : {
                block31 : {
                    block26 : {
                        block27 : {
                            block28 : {
                                int n13;
                                block29 : {
                                    NalUnitUtil.PpsData ppsData;
                                    block24 : {
                                        int n14;
                                        block25 : {
                                            block22 : {
                                                block23 : {
                                                    block20 : {
                                                        boolean bl5;
                                                        block21 : {
                                                            int n15;
                                                            if (!this.isFilling) {
                                                                return;
                                                            }
                                                            byte[] arrby2 = this.buffer;
                                                            int n16 = arrby2.length;
                                                            int n17 = this.bufferLength;
                                                            int n18 = n3 - n2;
                                                            if (n16 < n17 + n18) {
                                                                this.buffer = Arrays.copyOf((byte[])arrby2, (int)(2 * (n17 + n18)));
                                                            }
                                                            System.arraycopy((Object)arrby, (int)n2, (Object)this.buffer, (int)this.bufferLength, (int)n18);
                                                            this.bufferLength = n15 = n18 + this.bufferLength;
                                                            this.bitArray.reset(this.buffer, 0, n15);
                                                            if (!this.bitArray.canReadBits(8)) {
                                                                return;
                                                            }
                                                            this.bitArray.skipBit();
                                                            n8 = this.bitArray.readBits(2);
                                                            this.bitArray.skipBits(5);
                                                            if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                                return;
                                                            }
                                                            this.bitArray.readUnsignedExpGolombCodedInt();
                                                            if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                                return;
                                                            }
                                                            n10 = this.bitArray.readUnsignedExpGolombCodedInt();
                                                            if (!this.detectAccessUnits) {
                                                                this.isFilling = false;
                                                                this.sliceHeader.setSliceType(n10);
                                                                return;
                                                            }
                                                            if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                                return;
                                                            }
                                                            n5 = this.bitArray.readUnsignedExpGolombCodedInt();
                                                            if (this.pps.indexOfKey(n5) < 0) {
                                                                this.isFilling = false;
                                                                return;
                                                            }
                                                            ppsData = (NalUnitUtil.PpsData)this.pps.get(n5);
                                                            spsData = (NalUnitUtil.SpsData)this.sps.get(ppsData.seqParameterSetId);
                                                            if (spsData.separateColorPlaneFlag) {
                                                                if (!this.bitArray.canReadBits(2)) {
                                                                    return;
                                                                }
                                                                this.bitArray.skipBits(2);
                                                            }
                                                            if (!this.bitArray.canReadBits(spsData.frameNumLength)) {
                                                                return;
                                                            }
                                                            n12 = this.bitArray.readBits(spsData.frameNumLength);
                                                            if (spsData.frameMbsOnlyFlag) break block20;
                                                            if (!this.bitArray.canReadBits(1)) {
                                                                return;
                                                            }
                                                            bl5 = this.bitArray.readBit();
                                                            if (!bl5) break block21;
                                                            if (!this.bitArray.canReadBits(1)) {
                                                                return;
                                                            }
                                                            boolean bl6 = this.bitArray.readBit();
                                                            bl = bl5;
                                                            bl3 = bl6;
                                                            bl4 = true;
                                                            break block22;
                                                        }
                                                        bl = bl5;
                                                        break block23;
                                                    }
                                                    bl = false;
                                                }
                                                bl4 = false;
                                                bl3 = false;
                                            }
                                            bl2 = this.nalUnitType == 5;
                                            if (bl2) {
                                                if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                    return;
                                                }
                                                n7 = this.bitArray.readUnsignedExpGolombCodedInt();
                                            } else {
                                                n7 = 0;
                                            }
                                            if (spsData.picOrderCountType != 0) break block24;
                                            if (!this.bitArray.canReadBits(spsData.picOrderCntLsbLength)) {
                                                return;
                                            }
                                            n14 = this.bitArray.readBits(spsData.picOrderCntLsbLength);
                                            if (!ppsData.bottomFieldPicOrderInFramePresentFlag || bl) break block25;
                                            if (!this.bitArray.canReadExpGolombCodedNum()) {
                                                return;
                                            }
                                            n9 = this.bitArray.readSignedExpGolombCodedInt();
                                            n6 = n14;
                                            break block26;
                                        }
                                        n6 = n14;
                                        break block27;
                                    }
                                    if (spsData.picOrderCountType != 1 || spsData.deltaPicOrderAlwaysZeroFlag) break block28;
                                    if (!this.bitArray.canReadExpGolombCodedNum()) {
                                        return;
                                    }
                                    n13 = this.bitArray.readSignedExpGolombCodedInt();
                                    if (!ppsData.bottomFieldPicOrderInFramePresentFlag || bl) break block29;
                                    if (!this.bitArray.canReadExpGolombCodedNum()) {
                                        return;
                                    }
                                    n4 = this.bitArray.readSignedExpGolombCodedInt();
                                    n11 = n13;
                                    n6 = 0;
                                    n9 = 0;
                                    break block30;
                                }
                                n11 = n13;
                                n6 = 0;
                                n9 = 0;
                                break block31;
                            }
                            n6 = 0;
                        }
                        n9 = 0;
                    }
                    n11 = 0;
                }
                n4 = 0;
            }
            this.sliceHeader.setAll(spsData, n8, n10, n12, n5, bl, bl4, bl3, bl2, n7, n6, n9, n11, n4);
            this.isFilling = false;
        }

        public final void endNalUnit(long l2, int n2) {
            boolean bl;
            boolean bl2;
            block6 : {
                block5 : {
                    if (this.nalUnitType == 9 || this.detectAccessUnits && this.sliceHeader.isFirstVclNalUnitOfPicture(this.previousSliceHeader)) {
                        if (this.readingSample) {
                            this.outputSample(n2 + (int)(l2 - this.nalUnitStartPosition));
                        }
                        this.samplePosition = this.nalUnitStartPosition;
                        this.sampleTimeUs = this.nalUnitTimeUs;
                        this.sampleIsKeyframe = false;
                        this.readingSample = true;
                    }
                    bl = this.sampleIsKeyframe;
                    int n3 = this.nalUnitType;
                    if (n3 == 5) break block5;
                    boolean bl3 = this.allowNonIdrKeyframes;
                    bl2 = false;
                    if (!bl3) break block6;
                    bl2 = false;
                    if (n3 != 1) break block6;
                    boolean bl4 = this.sliceHeader.isISlice();
                    bl2 = false;
                    if (!bl4) break block6;
                }
                bl2 = true;
            }
            this.sampleIsKeyframe = bl | bl2;
        }

        public final boolean needsSpsPps() {
            return this.detectAccessUnits;
        }

        public final void putPps(NalUnitUtil.PpsData ppsData) {
            this.pps.append(ppsData.picParameterSetId, (Object)ppsData);
        }

        public final void putSps(NalUnitUtil.SpsData spsData) {
            this.sps.append(spsData.seqParameterSetId, (Object)spsData);
        }

        public final void reset() {
            this.isFilling = false;
            this.readingSample = false;
            this.sliceHeader.clear();
        }

        public final void startNalUnit(long l2, int n2, long l3) {
            this.nalUnitType = n2;
            this.nalUnitTimeUs = l3;
            this.nalUnitStartPosition = l2;
            if (this.allowNonIdrKeyframes && n2 == 1 || this.detectAccessUnits && (n2 == 5 || n2 == 1 || n2 == 2)) {
                SliceHeaderData sliceHeaderData = this.previousSliceHeader;
                this.previousSliceHeader = this.sliceHeader;
                this.sliceHeader = sliceHeaderData;
                sliceHeaderData.clear();
                this.bufferLength = 0;
                this.isFilling = true;
            }
        }

        private static final class SliceHeaderData {
            private static final int SLICE_TYPE_ALL_I = 7;
            private static final int SLICE_TYPE_I = 2;
            private boolean bottomFieldFlag;
            private boolean bottomFieldFlagPresent;
            private int deltaPicOrderCnt0;
            private int deltaPicOrderCnt1;
            private int deltaPicOrderCntBottom;
            private boolean fieldPicFlag;
            private int frameNum;
            private boolean hasSliceType;
            private boolean idrPicFlag;
            private int idrPicId;
            private boolean isComplete;
            private int nalRefIdc;
            private int picOrderCntLsb;
            private int picParameterSetId;
            private int sliceType;
            private NalUnitUtil.SpsData spsData;

            private SliceHeaderData() {
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            private boolean isFirstVclNalUnitOfPicture(SliceHeaderData sliceHeaderData) {
                int n2;
                int n3;
                boolean bl;
                boolean bl2;
                boolean bl3 = this.isComplete;
                int n4 = 1;
                if (!bl3) return 0;
                if (!sliceHeaderData.isComplete) return n4;
                if (this.frameNum != sliceHeaderData.frameNum) return n4;
                if (this.picParameterSetId != sliceHeaderData.picParameterSetId) return n4;
                if (this.fieldPicFlag != sliceHeaderData.fieldPicFlag) return n4;
                if (this.bottomFieldFlagPresent && sliceHeaderData.bottomFieldFlagPresent) {
                    if (this.bottomFieldFlag != sliceHeaderData.bottomFieldFlag) return n4;
                }
                if ((n3 = this.nalRefIdc) != (n2 = sliceHeaderData.nalRefIdc)) {
                    if (n3 == 0) return n4;
                    if (n2 == 0) return n4;
                }
                if (this.spsData.picOrderCountType == 0 && sliceHeaderData.spsData.picOrderCountType == 0) {
                    if (this.picOrderCntLsb != sliceHeaderData.picOrderCntLsb) return n4;
                    if (this.deltaPicOrderCntBottom != sliceHeaderData.deltaPicOrderCntBottom) return n4;
                }
                if (this.spsData.picOrderCountType == n4 && sliceHeaderData.spsData.picOrderCountType == n4) {
                    if (this.deltaPicOrderCnt0 != sliceHeaderData.deltaPicOrderCnt0) return n4;
                    if (this.deltaPicOrderCnt1 != sliceHeaderData.deltaPicOrderCnt1) return n4;
                }
                if ((bl = this.idrPicFlag) != (bl2 = sliceHeaderData.idrPicFlag)) return n4;
                if (!bl) return 0;
                if (!bl2) return 0;
                if (this.idrPicId == sliceHeaderData.idrPicId) return 0;
                return n4;
            }

            public final void clear() {
                this.hasSliceType = false;
                this.isComplete = false;
            }

            public final boolean isISlice() {
                int n2;
                return this.hasSliceType && ((n2 = this.sliceType) == 7 || n2 == 2);
            }

            public final void setAll(NalUnitUtil.SpsData spsData, int n2, int n3, int n4, int n5, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n6, int n7, int n8, int n9, int n10) {
                this.spsData = spsData;
                this.nalRefIdc = n2;
                this.sliceType = n3;
                this.frameNum = n4;
                this.picParameterSetId = n5;
                this.fieldPicFlag = bl;
                this.bottomFieldFlagPresent = bl2;
                this.bottomFieldFlag = bl3;
                this.idrPicFlag = bl4;
                this.idrPicId = n6;
                this.picOrderCntLsb = n7;
                this.deltaPicOrderCntBottom = n8;
                this.deltaPicOrderCnt0 = n9;
                this.deltaPicOrderCnt1 = n10;
                this.isComplete = true;
                this.hasSliceType = true;
            }

            public final void setSliceType(int n2) {
                this.sliceType = n2;
                this.hasSliceType = true;
            }
        }

    }

}

