/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class FlacStreamInfo {
    public final int bitsPerSample;
    public final int channels;
    public final int maxBlockSize;
    public final int maxFrameSize;
    public final int minBlockSize;
    public final int minFrameSize;
    public final int sampleRate;
    public final long totalSamples;

    public FlacStreamInfo(int n2, int n3, int n4, int n5, int n6, int n7, int n8, long l2) {
        this.minBlockSize = n2;
        this.maxBlockSize = n3;
        this.minFrameSize = n4;
        this.maxFrameSize = n5;
        this.sampleRate = n6;
        this.channels = n7;
        this.bitsPerSample = n8;
        this.totalSamples = l2;
    }

    public FlacStreamInfo(byte[] arrby, int n2) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(arrby);
        parsableBitArray.setPosition(n2 * 8);
        this.minBlockSize = parsableBitArray.readBits(16);
        this.maxBlockSize = parsableBitArray.readBits(16);
        this.minFrameSize = parsableBitArray.readBits(24);
        this.maxFrameSize = parsableBitArray.readBits(24);
        this.sampleRate = parsableBitArray.readBits(20);
        this.channels = 1 + parsableBitArray.readBits(3);
        this.bitsPerSample = 1 + parsableBitArray.readBits(5);
        this.totalSamples = (15L & (long)parsableBitArray.readBits(4)) << 32 | 0xFFFFFFFFL & (long)parsableBitArray.readBits(32);
    }

    public final int bitRate() {
        return this.bitsPerSample * this.sampleRate;
    }

    public final long durationUs() {
        return 1000000L * this.totalSamples / (long)this.sampleRate;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final long getApproxBytesPerFrame() {
        long l2;
        long l3;
        int n2 = this.maxFrameSize;
        if (n2 > 0) {
            l3 = ((long)n2 + (long)this.minFrameSize) / 2L;
            l2 = 1L;
            do {
                return l3 + l2;
                break;
            } while (true);
        }
        int n3 = this.minBlockSize;
        long l4 = n3 == this.maxBlockSize && n3 > 0 ? (long)n3 : 4096L;
        l3 = l4 * (long)this.channels * (long)this.bitsPerSample / 8L;
        l2 = 64L;
        return l3 + l2;
    }

    public final long getSampleIndex(long l2) {
        return Util.constrainValue((long)(l2 * (long)this.sampleRate / 1000000L), (long)0L, (long)(this.totalSamples - 1L));
    }

    public final int maxDecodedFrameSize() {
        return this.maxBlockSize * this.channels * (this.bitsPerSample / 8);
    }
}

