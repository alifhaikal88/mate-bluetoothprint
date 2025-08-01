/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp3.Mp3Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

final class XingSeeker
implements Mp3Extractor.Seeker {
    private static final String TAG = "XingSeeker";
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    private final long[] tableOfContents;
    private final int xingFrameSize;

    private XingSeeker(long l2, int n2, long l3) {
        this(l2, n2, l3, -1L, null);
    }

    private XingSeeker(long l2, int n2, long l3, long l4, long[] arrl) {
        this.dataStartPosition = l2;
        this.xingFrameSize = n2;
        this.durationUs = l3;
        this.dataSize = l4;
        this.tableOfContents = arrl;
    }

    public static XingSeeker create(long l2, long l3, MpegAudioHeader mpegAudioHeader, ParsableByteArray parsableByteArray) {
        int n2;
        int n3 = mpegAudioHeader.samplesPerFrame;
        int n4 = mpegAudioHeader.sampleRate;
        int n5 = parsableByteArray.readInt();
        if ((n5 & 1) == 1 && (n2 = parsableByteArray.readUnsignedIntToInt()) != 0) {
            long l4;
            long l5 = Util.scaleLargeTimestamp(n2, 1000000L * (long)n3, n4);
            if ((n5 & 6) != 6) {
                XingSeeker xingSeeker = new XingSeeker(l3, mpegAudioHeader.frameSize, l5);
                return xingSeeker;
            }
            long l6 = parsableByteArray.readUnsignedIntToInt();
            long[] arrl = new long[100];
            for (int i2 = 0; i2 < 100; ++i2) {
                arrl[i2] = parsableByteArray.readUnsignedByte();
            }
            if (l2 != -1L && l2 != (l4 = l3 + l6)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("XING data size mismatch: ");
                stringBuilder.append(l2);
                stringBuilder.append(", ");
                stringBuilder.append(l4);
                Log.w((String)TAG, (String)stringBuilder.toString());
            }
            XingSeeker xingSeeker = new XingSeeker(l3, mpegAudioHeader.frameSize, l5, l6, arrl);
            return xingSeeker;
        }
        return null;
    }

    private long getTimeUsForTableIndex(int n2) {
        return this.durationUs * (long)n2 / 100L;
    }

    @Override
    public final long getDurationUs() {
        return this.durationUs;
    }

    @Override
    public final SeekMap.SeekPoints getSeekPoints(long l2) {
        if (!this.isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.dataStartPosition + (long)this.xingFrameSize));
        }
        long l3 = Util.constrainValue(l2, 0L, this.durationUs);
        double d2 = l3;
        Double.isNaN((double)d2);
        double d3 = d2 * 100.0;
        double d4 = this.durationUs;
        Double.isNaN((double)d4);
        double d5 = d3 / d4;
        double d6 = 0.0;
        if (!(d5 <= d6)) {
            if (d5 >= 100.0) {
                d6 = 256.0;
            } else {
                int n2 = (int)d5;
                long[] arrl = this.tableOfContents;
                double d7 = arrl[n2];
                double d8 = n2 == 99 ? 256.0 : (double)arrl[n2 + 1];
                double d9 = n2;
                Double.isNaN((double)d9);
                double d10 = d5 - d9;
                Double.isNaN((double)d7);
                double d11 = d10 * (d8 - d7);
                Double.isNaN((double)d7);
                d6 = d7 + d11;
            }
        }
        double d12 = d6 / 256.0;
        double d13 = this.dataSize;
        Double.isNaN((double)d13);
        return new SeekMap.SeekPoints(new SeekPoint(l3, Util.constrainValue(Math.round((double)(d12 * d13)), (long)this.xingFrameSize, this.dataSize - 1L) + this.dataStartPosition));
    }

    @Override
    public final long getTimeUs(long l2) {
        long l3 = l2 - this.dataStartPosition;
        if (this.isSeekable() && l3 > (long)this.xingFrameSize) {
            double d2;
            double d3 = l3;
            Double.isNaN((double)d3);
            double d4 = d3 * 256.0;
            double d5 = this.dataSize;
            Double.isNaN((double)d5);
            double d6 = d4 / d5;
            int n2 = Util.binarySearchFloor(this.tableOfContents, (long)d6, true, true);
            long l4 = this.getTimeUsForTableIndex(n2);
            long l5 = this.tableOfContents[n2];
            int n3 = n2 + 1;
            long l6 = this.getTimeUsForTableIndex(n3);
            long l7 = n2 == 99 ? 256L : this.tableOfContents[n3];
            if (l5 == l7) {
                d2 = 0.0;
            } else {
                double d7 = l5;
                Double.isNaN((double)d7);
                double d8 = d6 - d7;
                double d9 = l7 - l5;
                Double.isNaN((double)d9);
                d2 = d8 / d9;
            }
            double d10 = l6 - l4;
            Double.isNaN((double)d10);
            return l4 + Math.round((double)(d2 * d10));
        }
        return 0L;
    }

    @Override
    public final boolean isSeekable() {
        return this.tableOfContents != null;
    }
}

