/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.MpegAudioHeader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap$SeekPoints
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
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

final class VbriSeeker
implements Mp3Extractor.Seeker {
    private static final String TAG = "VbriSeeker";
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] arrl, long[] arrl2, long l2) {
        this.timesUs = arrl;
        this.positions = arrl2;
        this.durationUs = l2;
    }

    public static VbriSeeker create(long l2, long l3, MpegAudioHeader mpegAudioHeader, ParsableByteArray parsableByteArray) {
        parsableByteArray.skipBytes(10);
        int n2 = parsableByteArray.readInt();
        if (n2 <= 0) {
            return null;
        }
        int n3 = mpegAudioHeader.sampleRate;
        long l4 = n2;
        int n4 = n3 >= 32000 ? 1152 : 576;
        long l5 = Util.scaleLargeTimestamp((long)l4, (long)(1000000L * (long)n4), (long)n3);
        int n5 = parsableByteArray.readUnsignedShort();
        int n6 = parsableByteArray.readUnsignedShort();
        int n7 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(2);
        long l6 = l3 + (long)mpegAudioHeader.frameSize;
        long[] arrl = new long[n5];
        long[] arrl2 = new long[n5];
        long l7 = l3;
        for (int i2 = 0; i2 < n5; ++i2) {
            int n8;
            long l8 = l6;
            long l9 = l5 * (long)i2;
            long l10 = l5;
            arrl[i2] = l9 / (long)n5;
            arrl2[i2] = Math.max((long)l7, (long)l8);
            if (n7 != 1) {
                if (n7 != 2) {
                    if (n7 != 3) {
                        if (n7 != 4) {
                            return null;
                        }
                        n8 = parsableByteArray.readUnsignedIntToInt();
                    } else {
                        n8 = parsableByteArray.readUnsignedInt24();
                    }
                } else {
                    n8 = parsableByteArray.readUnsignedShort();
                }
            } else {
                n8 = parsableByteArray.readUnsignedByte();
            }
            l7 += (long)(n8 * n6);
            l6 = l8;
            l5 = l10;
        }
        long l11 = l5;
        if (l2 != -1L && l2 != l7) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("VBRI data size mismatch: ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l7);
            Log.w((String)TAG, (String)stringBuilder.toString());
        }
        return new VbriSeeker(arrl, arrl2, l11);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final SeekMap.SeekPoints getSeekPoints(long l2) {
        int n2 = Util.binarySearchFloor((long[])this.timesUs, (long)l2, (boolean)true, (boolean)true);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[n2], this.positions[n2]);
        if (seekPoint.timeUs < l2 && n2 != this.timesUs.length - 1) {
            long[] arrl = this.timesUs;
            int n3 = n2 + 1;
            return new SeekMap.SeekPoints(seekPoint, new SeekPoint(arrl[n3], this.positions[n3]));
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override
    public final long getTimeUs(long l2) {
        return this.timesUs[Util.binarySearchFloor((long[])this.positions, (long)l2, (boolean)true, (boolean)true)];
    }

    public final boolean isSeekable() {
        return true;
    }
}

