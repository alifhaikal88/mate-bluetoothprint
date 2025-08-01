/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

public final class MpegAudioHeader {
    private static final int[] BITRATE_V1_L1;
    private static final int[] BITRATE_V1_L2;
    private static final int[] BITRATE_V1_L3;
    private static final int[] BITRATE_V2;
    private static final int[] BITRATE_V2_L1;
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final String[] MIME_TYPE_BY_LAYER;
    private static final int[] SAMPLING_RATE_V1;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;

    static {
        MIME_TYPE_BY_LAYER = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        SAMPLING_RATE_V1 = new int[]{44100, 48000, 32000};
        BITRATE_V1_L1 = new int[]{32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};
        BITRATE_V2_L1 = new int[]{32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};
        BITRATE_V1_L2 = new int[]{32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384};
        BITRATE_V1_L3 = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
        BITRATE_V2 = new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};
    }

    public static int getFrameSize(int n2) {
        if ((n2 & -2097152) != -2097152) {
            return -1;
        }
        int n3 = 3 & n2 >>> 19;
        if (n3 == 1) {
            return -1;
        }
        int n4 = 3 & n2 >>> 17;
        if (n4 == 0) {
            return -1;
        }
        int n5 = 15 & n2 >>> 12;
        if (n5 != 0) {
            if (n5 == 15) {
                return -1;
            }
            int n6 = 3 & n2 >>> 10;
            if (n6 == 3) {
                return -1;
            }
            int n7 = SAMPLING_RATE_V1[n6];
            if (n3 == 2) {
                n7 /= 2;
            } else if (n3 == 0) {
                n7 /= 4;
            }
            int n8 = 1 & n2 >>> 9;
            if (n4 == 3) {
                int n9 = n3 == 3 ? BITRATE_V1_L1[n5 - 1] : BITRATE_V2_L1[n5 - 1];
                return 4 * (n8 + n9 * 12000 / n7);
            }
            int n10 = n3 == 3 ? (n4 == 2 ? BITRATE_V1_L2[n5 - 1] : BITRATE_V1_L3[n5 - 1]) : BITRATE_V2[n5 - 1];
            int n11 = 144000;
            if (n3 == 3) {
                return n8 + n10 * n11 / n7;
            }
            if (n4 == 1) {
                n11 = 72000;
            }
            return n8 + n11 * n10 / n7;
        }
        return -1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static boolean populateHeader(int var0, MpegAudioHeader var1_1) {
        block12 : {
            block13 : {
                block11 : {
                    if ((var0 & -2097152) != -2097152) {
                        return false;
                    }
                    var2_2 = 3 & var0 >>> 19;
                    if (var2_2 == 1) {
                        return false;
                    }
                    var3_3 = 3 & var0 >>> 17;
                    if (var3_3 == 0) {
                        return false;
                    }
                    var4_4 = 15 & var0 >>> 12;
                    if (var4_4 == 0) return false;
                    if (var4_4 == 15) {
                        return false;
                    }
                    var5_5 = 3 & var0 >>> 10;
                    if (var5_5 == 3) {
                        return false;
                    }
                    var6_6 = MpegAudioHeader.SAMPLING_RATE_V1[var5_5];
                    if (var2_2 == 2) {
                        var6_6 /= 2;
                    } else if (var2_2 == 0) {
                        var6_6 /= 4;
                    }
                    var7_7 = var6_6;
                    var8_8 = 1 & var0 >>> 9;
                    if (var3_3 != 3) break block11;
                    var10_9 = var2_2 == 3 ? MpegAudioHeader.BITRATE_V1_L1[var4_4 - 1] : MpegAudioHeader.BITRATE_V2_L1[var4_4 - 1];
                    var14_10 = 4 * (var8_8 + var10_9 * 12000 / var7_7);
                    var13_11 = 384;
                    break block12;
                }
                var9_12 = 1152;
                if (var2_2 != 3) break block13;
                var10_9 = var3_3 == 2 ? MpegAudioHeader.BITRATE_V1_L2[var4_4 - 1] : MpegAudioHeader.BITRATE_V1_L3[var4_4 - 1];
                ** GOTO lbl-1000
            }
            var10_9 = MpegAudioHeader.BITRATE_V2[var4_4 - 1];
            if (var3_3 == 1) {
                var9_12 = 576;
            }
            if (var3_3 == 1) {
                var11_13 = 72000;
            } else lbl-1000: // 2 sources:
            {
                var11_13 = 144000;
            }
            var12_14 = var8_8 + var11_13 * var10_9 / var7_7;
            var13_11 = var9_12;
            var14_10 = var12_14;
        }
        var15_15 = MpegAudioHeader.MIME_TYPE_BY_LAYER[3 - var3_3];
        var16_16 = (3 & var0 >> 6) == 3 ? 1 : 2;
        var17_17 = var10_9 * 1000;
        var1_1.setValues(var2_2, var15_15, var14_10, var7_7, var16_16, var17_17, var13_11);
        return true;
    }

    private void setValues(int n2, String string2, int n3, int n4, int n5, int n6, int n7) {
        this.version = n2;
        this.mimeType = string2;
        this.frameSize = n3;
        this.sampleRate = n4;
        this.channels = n5;
        this.bitrate = n6;
        this.samplesPerFrame = n7;
    }
}

