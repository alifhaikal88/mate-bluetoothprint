/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$SeekPoints
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.Mp3Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

final class ConstantBitrateSeeker
implements Mp3Extractor.Seeker {
    private static final int BITS_PER_BYTE = 8;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFramePosition;
    private final int frameSize;

    public ConstantBitrateSeeker(long l2, long l3, MpegAudioHeader mpegAudioHeader) {
        this.firstFramePosition = l3;
        this.frameSize = mpegAudioHeader.frameSize;
        this.bitrate = mpegAudioHeader.bitrate;
        if (l2 == -1L) {
            this.dataSize = -1L;
            this.durationUs = -9223372036854775807L;
            return;
        }
        this.dataSize = l2 - l3;
        this.durationUs = this.getTimeUs(l2);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final SeekMap.SeekPoints getSeekPoints(long l2) {
        long l3;
        int n2;
        long l4 = this.dataSize;
        if (l4 == -1L) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.firstFramePosition));
        }
        long l5 = l2 * (long)this.bitrate / 8000000L;
        int n3 = this.frameSize;
        long l6 = Util.constrainValue((long)(l5 / (long)n3 * (long)n3), (long)0L, (long)(l4 - (long)n3));
        long l7 = l6 + this.firstFramePosition;
        long l8 = this.getTimeUs(l7);
        SeekPoint seekPoint = new SeekPoint(l8, l7);
        if (l8 < l2 && l6 != (l3 = this.dataSize) - (long)(n2 = this.frameSize)) {
            long l9 = l7 + (long)n2;
            return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.getTimeUs(l9), l9));
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override
    public final long getTimeUs(long l2) {
        return 8L * (1000000L * Math.max((long)0L, (long)(l2 - this.firstFramePosition))) / (long)this.bitrate;
    }

    public final boolean isSeekable() {
        return this.dataSize != -1L;
    }
}

