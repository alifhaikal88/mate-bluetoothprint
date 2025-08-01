/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class DtsUtil {
    private static final int[] CHANNELS_BY_AMODE = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = 127;
    private static final byte FIRST_BYTE_LE = -2;
    private static final int[] SAMPLE_RATE_BY_SFREQ = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = new int[]{64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    private DtsUtil() {
    }

    public static int getDtsFrameSize(byte[] arrby) {
        boolean bl;
        int n2;
        block6 : {
            byte by;
            int n3;
            block4 : {
                block1 : {
                    byte by2;
                    int n4;
                    block5 : {
                        block2 : {
                            block3 : {
                                bl = false;
                                byte by3 = arrby[0];
                                if (by3 == -2) break block1;
                                if (by3 == -1) break block2;
                                if (by3 == 31) break block3;
                                n3 = (3 & arrby[5]) << 12 | (255 & arrby[6]) << 4;
                                by = arrby[7];
                                break block4;
                            }
                            n4 = (3 & arrby[6]) << 12 | (255 & arrby[7]) << 4;
                            by2 = arrby[8];
                            break block5;
                        }
                        n4 = (3 & arrby[7]) << 12 | (255 & arrby[6]) << 4;
                        by2 = arrby[9];
                    }
                    n2 = 1 + (n4 | (by2 & 60) >> 2);
                    bl = true;
                    break block6;
                }
                n3 = (3 & arrby[4]) << 12 | (255 & arrby[7]) << 4;
                by = arrby[6];
            }
            n2 = 1 + (n3 | (by & 240) >> 4);
        }
        if (bl) {
            n2 = n2 * 16 / 14;
        }
        return n2;
    }

    private static ParsableBitArray getNormalizedFrameHeader(byte[] arrby) {
        if (arrby[0] == 127) {
            return new ParsableBitArray(arrby);
        }
        byte[] arrby2 = Arrays.copyOf((byte[])arrby, (int)arrby.length);
        if (DtsUtil.isLittleEndianFrameHeader(arrby2)) {
            for (int i2 = 0; i2 < -1 + arrby2.length; i2 += 2) {
                byte by = arrby2[i2];
                int n2 = i2 + 1;
                arrby2[i2] = arrby2[n2];
                arrby2[n2] = by;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(arrby2);
        if (arrby2[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(arrby2);
            while (parsableBitArray2.bitsLeft() >= 16) {
                parsableBitArray2.skipBits(2);
                parsableBitArray.putInt(parsableBitArray2.readBits(14), 14);
            }
        }
        parsableBitArray.reset(arrby2);
        return parsableBitArray;
    }

    private static boolean isLittleEndianFrameHeader(byte[] arrby) {
        boolean bl;
        block3 : {
            block2 : {
                if (arrby[0] == -2) break block2;
                byte by = arrby[0];
                bl = false;
                if (by != -1) break block3;
            }
            bl = true;
        }
        return bl;
    }

    public static boolean isSyncWord(int n2) {
        return n2 == 2147385345 || n2 == -25230976 || n2 == 536864768 || n2 == -14745368;
        {
        }
    }

    public static int parseDtsAudioSampleCount(ByteBuffer byteBuffer) {
        int n2;
        int n3;
        block5 : {
            byte by;
            block3 : {
                int n4;
                block0 : {
                    byte by2;
                    block4 : {
                        block1 : {
                            block2 : {
                                n4 = byteBuffer.position();
                                byte by3 = byteBuffer.get(n4);
                                if (by3 == -2) break block0;
                                if (by3 == -1) break block1;
                                if (by3 == 31) break block2;
                                n3 = (1 & byteBuffer.get(n4 + 4)) << 6;
                                by = byteBuffer.get(n4 + 5);
                                break block3;
                            }
                            n3 = (7 & byteBuffer.get(n4 + 5)) << 4;
                            by2 = byteBuffer.get(n4 + 6);
                            break block4;
                        }
                        n3 = (7 & byteBuffer.get(n4 + 4)) << 4;
                        by2 = byteBuffer.get(n4 + 7);
                    }
                    n2 = by2 & 60;
                    break block5;
                }
                n3 = (1 & byteBuffer.get(n4 + 5)) << 6;
                by = byteBuffer.get(n4 + 4);
            }
            n2 = by & 252;
        }
        return 32 * (1 + (n3 | n2 >> 2));
    }

    public static int parseDtsAudioSampleCount(byte[] arrby) {
        int n2;
        int n3;
        block5 : {
            byte by;
            block3 : {
                block0 : {
                    byte by2;
                    block4 : {
                        block1 : {
                            block2 : {
                                byte by3 = arrby[0];
                                if (by3 == -2) break block0;
                                if (by3 == -1) break block1;
                                if (by3 == 31) break block2;
                                n3 = (1 & arrby[4]) << 6;
                                by = arrby[5];
                                break block3;
                            }
                            n3 = (7 & arrby[5]) << 4;
                            by2 = arrby[6];
                            break block4;
                        }
                        n3 = (7 & arrby[4]) << 4;
                        by2 = arrby[7];
                    }
                    n2 = by2 & 60;
                    break block5;
                }
                n3 = (1 & arrby[5]) << 6;
                by = arrby[4];
            }
            n2 = by & 252;
        }
        return 32 * (1 + (n3 | n2 >> 2));
    }

    public static Format parseDtsFormat(byte[] arrby, String string, String string2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArray = DtsUtil.getNormalizedFrameHeader(arrby);
        parsableBitArray.skipBits(60);
        int n2 = parsableBitArray.readBits(6);
        int n3 = CHANNELS_BY_AMODE[n2];
        int n4 = parsableBitArray.readBits(4);
        int n5 = SAMPLE_RATE_BY_SFREQ[n4];
        int n6 = parsableBitArray.readBits(5);
        int[] arrn = TWICE_BITRATE_KBPS_BY_RATE;
        int n7 = n6 >= arrn.length ? -1 : 1000 * arrn[n6] / 2;
        parsableBitArray.skipBits(10);
        int n8 = parsableBitArray.readBits(2) > 0 ? 1 : 0;
        return Format.createAudioSampleFormat((String)string, (String)"audio/vnd.dts", null, (int)n7, (int)-1, (int)(n3 + n8), (int)n5, null, (DrmInitData)drmInitData, (int)0, (String)string2);
    }
}

