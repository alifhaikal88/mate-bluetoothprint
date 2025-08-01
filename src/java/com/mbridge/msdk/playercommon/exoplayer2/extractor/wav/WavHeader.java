/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$SeekPoints
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

final class WavHeader
implements SeekMap {
    private final int averageBytesPerSecond;
    private final int bitsPerSample;
    private final int blockAlignment;
    private long dataSize;
    private long dataStartPosition;
    private final int encoding;
    private final int numChannels;
    private final int sampleRateHz;

    public WavHeader(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.numChannels = n2;
        this.sampleRateHz = n3;
        this.averageBytesPerSecond = n4;
        this.blockAlignment = n5;
        this.bitsPerSample = n6;
        this.encoding = n7;
    }

    public final int getBitrate() {
        return this.sampleRateHz * this.bitsPerSample * this.numChannels;
    }

    public final int getBytesPerFrame() {
        return this.blockAlignment;
    }

    public final long getDurationUs() {
        return 1000000L * (this.dataSize / (long)this.blockAlignment) / (long)this.sampleRateHz;
    }

    public final int getEncoding() {
        return this.encoding;
    }

    public final int getNumChannels() {
        return this.numChannels;
    }

    public final int getSampleRateHz() {
        return this.sampleRateHz;
    }

    public final SeekMap.SeekPoints getSeekPoints(long l2) {
        int n2;
        long l3;
        long l4 = l2 * (long)this.averageBytesPerSecond / 1000000L;
        int n3 = this.blockAlignment;
        long l5 = Util.constrainValue((long)(l4 / (long)n3 * (long)n3), (long)0L, (long)(this.dataSize - (long)n3));
        long l6 = l5 + this.dataStartPosition;
        long l7 = this.getTimeUs(l6);
        SeekPoint seekPoint = new SeekPoint(l7, l6);
        if (l7 < l2 && l5 != (l3 = this.dataSize) - (long)(n2 = this.blockAlignment)) {
            long l8 = l6 + (long)n2;
            return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.getTimeUs(l8), l8));
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    public final long getTimeUs(long l2) {
        return 1000000L * Math.max((long)0L, (long)(l2 - this.dataStartPosition)) / (long)this.averageBytesPerSecond;
    }

    public final boolean hasDataBounds() {
        return this.dataStartPosition != 0L && this.dataSize != 0L;
    }

    public final boolean isSeekable() {
        return true;
    }

    public final void setDataBounds(long l2, long l3) {
        this.dataStartPosition = l2;
        this.dataSize = l3;
    }
}

