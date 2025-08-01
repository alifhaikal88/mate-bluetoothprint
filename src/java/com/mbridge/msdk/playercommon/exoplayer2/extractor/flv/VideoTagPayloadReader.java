/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import java.util.List;

final class VideoTagPayloadReader
extends TagPayloadReader {
    private static final int AVC_PACKET_TYPE_AVC_NALU = 1;
    private static final int AVC_PACKET_TYPE_SEQUENCE_HEADER = 0;
    private static final int VIDEO_CODEC_AVC = 7;
    private static final int VIDEO_FRAME_KEYFRAME = 1;
    private static final int VIDEO_FRAME_VIDEO_INFO = 5;
    private int frameType;
    private boolean hasOutputFormat;
    private final ParsableByteArray nalLength = new ParsableByteArray(4);
    private final ParsableByteArray nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
    private int nalUnitLengthFieldLength;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override
    protected final boolean parseHeader(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int n2 = parsableByteArray.readUnsignedByte();
        int n3 = 15 & n2 >> 4;
        int n4 = n2 & 15;
        if (n4 == 7) {
            this.frameType = n3;
            return n3 != 5;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Video format not supported: ");
        stringBuilder.append(n4);
        throw new TagPayloadReader.UnsupportedFormatException(stringBuilder.toString());
    }

    @Override
    protected final void parsePayload(ParsableByteArray parsableByteArray, long l2) throws ParserException {
        int n2 = parsableByteArray.readUnsignedByte();
        long l3 = l2 + 1000L * (long)parsableByteArray.readInt24();
        if (n2 == 0 && !this.hasOutputFormat) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.bytesLeft()]);
            parsableByteArray.readBytes(parsableByteArray2.data, 0, parsableByteArray.bytesLeft());
            AvcConfig avcConfig = AvcConfig.parse((ParsableByteArray)parsableByteArray2);
            this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
            Format format = Format.createVideoSampleFormat(null, (String)"video/avc", null, (int)-1, (int)-1, (int)avcConfig.width, (int)avcConfig.height, (float)-1.0f, (List)avcConfig.initializationData, (int)-1, (float)avcConfig.pixelWidthAspectRatio, null);
            this.output.format(format);
            this.hasOutputFormat = true;
            return;
        }
        if (n2 == 1 && this.hasOutputFormat) {
            byte[] arrby = this.nalLength.data;
            arrby[0] = 0;
            arrby[1] = 0;
            arrby[2] = 0;
            int n3 = 4 - this.nalUnitLengthFieldLength;
            int n4 = 0;
            while (parsableByteArray.bytesLeft() > 0) {
                parsableByteArray.readBytes(this.nalLength.data, n3, this.nalUnitLengthFieldLength);
                this.nalLength.setPosition(0);
                int n5 = this.nalLength.readUnsignedIntToInt();
                this.nalStartCode.setPosition(0);
                this.output.sampleData(this.nalStartCode, 4);
                int n6 = n4 + 4;
                this.output.sampleData(parsableByteArray, n5);
                n4 = n6 + n5;
            }
            TrackOutput trackOutput = this.output;
            int n7 = this.frameType == 1 ? 1 : 0;
            trackOutput.sampleMetadata(l3, n7, n4, 0, null);
        }
    }

    @Override
    public final void seek() {
    }
}

