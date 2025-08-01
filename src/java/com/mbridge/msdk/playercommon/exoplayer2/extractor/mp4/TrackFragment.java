/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.DefaultSampleValues;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class TrackFragment {
    public long atomPosition;
    public long auxiliaryDataPosition;
    public long dataPosition;
    public boolean definesEncryptionData;
    public DefaultSampleValues header;
    public long nextFragmentDecodeTime;
    public int[] sampleCompositionTimeOffsetTable;
    public int sampleCount;
    public long[] sampleDecodingTimeTable;
    public ParsableByteArray sampleEncryptionData;
    public int sampleEncryptionDataLength;
    public boolean sampleEncryptionDataNeedsFill;
    public boolean[] sampleHasSubsampleEncryptionTable;
    public boolean[] sampleIsSyncFrameTable;
    public int[] sampleSizeTable;
    public TrackEncryptionBox trackEncryptionBox;
    public int trunCount;
    public long[] trunDataPosition;
    public int[] trunLength;

    TrackFragment() {
    }

    public final void fillEncryptionData(ExtractorInput extractorInput) throws IOException, InterruptedException {
        extractorInput.readFully(this.sampleEncryptionData.data, 0, this.sampleEncryptionDataLength);
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }

    public final void fillEncryptionData(ParsableByteArray parsableByteArray) {
        parsableByteArray.readBytes(this.sampleEncryptionData.data, 0, this.sampleEncryptionDataLength);
        this.sampleEncryptionData.setPosition(0);
        this.sampleEncryptionDataNeedsFill = false;
    }

    public final long getSamplePresentationTime(int n2) {
        return this.sampleDecodingTimeTable[n2] + (long)this.sampleCompositionTimeOffsetTable[n2];
    }

    public final void initEncryptionData(int n2) {
        ParsableByteArray parsableByteArray = this.sampleEncryptionData;
        if (parsableByteArray == null || parsableByteArray.limit() < n2) {
            this.sampleEncryptionData = new ParsableByteArray(n2);
        }
        this.sampleEncryptionDataLength = n2;
        this.definesEncryptionData = true;
        this.sampleEncryptionDataNeedsFill = true;
    }

    public final void initTables(int n2, int n3) {
        int[] arrn;
        this.trunCount = n2;
        this.sampleCount = n3;
        int[] arrn2 = this.trunLength;
        if (arrn2 == null || arrn2.length < n2) {
            this.trunDataPosition = new long[n2];
            this.trunLength = new int[n2];
        }
        if ((arrn = this.sampleSizeTable) == null || arrn.length < n3) {
            int n4 = n3 * 125 / 100;
            this.sampleSizeTable = new int[n4];
            this.sampleCompositionTimeOffsetTable = new int[n4];
            this.sampleDecodingTimeTable = new long[n4];
            this.sampleIsSyncFrameTable = new boolean[n4];
            this.sampleHasSubsampleEncryptionTable = new boolean[n4];
        }
    }

    public final void reset() {
        this.trunCount = 0;
        this.nextFragmentDecodeTime = 0L;
        this.definesEncryptionData = false;
        this.sampleEncryptionDataNeedsFill = false;
        this.trackEncryptionBox = null;
    }
}

