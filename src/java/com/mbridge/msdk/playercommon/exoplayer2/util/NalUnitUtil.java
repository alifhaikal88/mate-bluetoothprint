/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ParsableNalUnitBitArray
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableNalUnitBitArray;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class NalUnitUtil {
    public static final float[] ASPECT_RATIO_IDC_VALUES;
    public static final int EXTENDED_SAR = 255;
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] NAL_START_CODE;
    private static final String TAG = "NalUnitUtil";
    private static int[] scratchEscapePositions;
    private static final Object scratchEscapePositionsLock;

    static {
        NAL_START_CODE = new byte[]{0, 0, 0, 1};
        ASPECT_RATIO_IDC_VALUES = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        scratchEscapePositionsLock = new Object();
        scratchEscapePositions = new int[10];
    }

    private NalUnitUtil() {
    }

    public static void clearPrefixFlags(boolean[] arrbl) {
        arrbl[0] = false;
        arrbl[1] = false;
        arrbl[2] = false;
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int n2;
        int n3 = byteBuffer.position();
        int n4 = 0;
        int n5 = 0;
        while ((n2 = n4 + 1) < n3) {
            int n6 = 255 & byteBuffer.get(n4);
            if (n5 == 3) {
                if (n6 == 1 && (31 & byteBuffer.get(n2)) == 7) {
                    ByteBuffer byteBuffer2 = byteBuffer.duplicate();
                    byteBuffer2.position(n4 - 3);
                    byteBuffer2.limit(n3);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBuffer2);
                    return;
                }
            } else if (n6 == 0) {
                ++n5;
            }
            if (n6 != 0) {
                n5 = 0;
            }
            n4 = n2;
        }
        byteBuffer.clear();
    }

    public static int findNalUnit(byte[] arrby, int n2, int n3, boolean[] arrbl) {
        int n4 = n3 - n2;
        boolean bl = n4 >= 0;
        Assertions.checkState((boolean)bl);
        if (n4 == 0) {
            return n3;
        }
        if (arrbl != null) {
            if (arrbl[0]) {
                NalUnitUtil.clearPrefixFlags(arrbl);
                return n2 - 3;
            }
            if (n4 > 1 && arrbl[1] && arrby[n2] == 1) {
                NalUnitUtil.clearPrefixFlags(arrbl);
                return n2 - 2;
            }
            if (n4 > 2 && arrbl[2] && arrby[n2] == 0 && arrby[n2 + 1] == 1) {
                NalUnitUtil.clearPrefixFlags(arrbl);
                return n2 - 1;
            }
        }
        int n5 = n3 - 1;
        for (int i2 = n2 + 2; i2 < n5; i2 += 3) {
            if ((254 & arrby[i2]) != 0) continue;
            int n6 = i2 - 2;
            if (arrby[n6] == 0 && arrby[i2 - 1] == 0 && arrby[i2] == 1) {
                if (arrbl != null) {
                    NalUnitUtil.clearPrefixFlags(arrbl);
                }
                return n6;
            }
            i2 -= 2;
        }
        if (arrbl != null) {
            boolean bl2 = n4 > 2 ? arrby[n3 - 3] == 0 && arrby[n3 - 2] == 0 && arrby[n5] == 1 : (n4 == 2 ? arrbl[2] && arrby[n3 - 2] == 0 && arrby[n5] == 1 : arrbl[1] && arrby[n5] == 1);
            arrbl[0] = bl2;
            boolean bl3 = n4 > 1 ? arrby[n3 - 2] == 0 && arrby[n5] == 0 : arrbl[2] && arrby[n5] == 0;
            arrbl[1] = bl3;
            byte by = arrby[n5];
            boolean bl4 = false;
            if (by == 0) {
                bl4 = true;
            }
            arrbl[2] = bl4;
        }
        return n3;
    }

    private static int findNextUnescapeIndex(byte[] arrby, int n2, int n3) {
        while (n2 < n3 - 2) {
            if (arrby[n2] == 0 && arrby[n2 + 1] == 0 && arrby[n2 + 2] == 3) {
                return n2;
            }
            ++n2;
        }
        return n3;
    }

    public static int getH265NalUnitType(byte[] arrby, int n2) {
        return (126 & arrby[n2 + 3]) >> 1;
    }

    public static int getNalUnitType(byte[] arrby, int n2) {
        return 31 & arrby[n2 + 3];
    }

    public static boolean isNalUnitSei(String string2, byte by) {
        boolean bl = "video/avc".equals((Object)string2);
        boolean bl2 = true;
        if (!bl || (by & 31) != 6) {
            if ("video/hevc".equals((Object)string2) && (by & 126) >> bl2 == 39) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    public static PpsData parsePpsNalUnit(byte[] arrby, int n2, int n3) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(arrby, n2, n3);
        parsableNalUnitBitArray.skipBits(8);
        int n4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int n5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        return new PpsData(n4, n5, parsableNalUnitBitArray.readBit());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static SpsData parseSpsNalUnit(byte[] var0, int var1_1, int var2_2) {
        block17 : {
            var3_3 = new ParsableNalUnitBitArray(var0, var1_1, var2_2);
            var3_3.skipBits(8);
            var4_4 = var3_3.readBits(8);
            var3_3.skipBits(16);
            var5_5 = var3_3.readUnsignedExpGolombCodedInt();
            var6_6 = 1;
            if (var4_4 != 100 && var4_4 != 110 && var4_4 != 122 && var4_4 != 244 && var4_4 != 44 && var4_4 != 83 && var4_4 != 86 && var4_4 != 118 && var4_4 != 128 && var4_4 != 138) {
                var7_7 = 1;
                var11_8 = false;
            } else {
                var7_7 = var3_3.readUnsignedExpGolombCodedInt();
                var8_9 = var7_7 == 3 ? var3_3.readBit() : false;
                var3_3.readUnsignedExpGolombCodedInt();
                var3_3.readUnsignedExpGolombCodedInt();
                var3_3.skipBit();
                if (var3_3.readBit()) {
                    var51_10 = var7_7 != 3 ? 8 : 12;
                    for (var52_11 = 0; var52_11 < var51_10; ++var52_11) {
                        if (!var3_3.readBit()) continue;
                        var53_12 = var52_11 < 6 ? 16 : 64;
                        NalUnitUtil.skipScalingList(var3_3, var53_12);
                    }
                }
                var11_8 = var8_9;
            }
            var12_13 = 4 + var3_3.readUnsignedExpGolombCodedInt();
            var13_14 = var3_3.readUnsignedExpGolombCodedInt();
            if (var13_14 != 0) break block17;
            var50_15 = 4 + var3_3.readUnsignedExpGolombCodedInt();
            var14_16 = var5_5;
            var15_17 = var50_15;
            ** GOTO lbl48
        }
        if (var13_14 == var6_6) {
            var43_18 = var3_3.readBit();
            var3_3.readSignedExpGolombCodedInt();
            var3_3.readSignedExpGolombCodedInt();
            var46_19 = var3_3.readUnsignedExpGolombCodedInt();
            var14_16 = var5_5;
            var48_20 = 0;
            while ((long)var48_20 < var46_19) {
                var3_3.readUnsignedExpGolombCodedInt();
                ++var48_20;
            }
            var16_21 = var43_18;
            var15_17 = 0;
        } else {
            var14_16 = var5_5;
            var15_17 = 0;
lbl48: // 2 sources:
            var16_21 = false;
        }
        var3_3.readUnsignedExpGolombCodedInt();
        var3_3.skipBit();
        var18_22 = var6_6 + var3_3.readUnsignedExpGolombCodedInt();
        var19_23 = var6_6 + var3_3.readUnsignedExpGolombCodedInt();
        var20_24 = var3_3.readBit();
        var21_25 = var19_23 * (2 - var20_24);
        if (var20_24 == 0) {
            var3_3.skipBit();
        }
        var3_3.skipBit();
        var22_26 = var18_22 * 16;
        var23_27 = var21_25 * 16;
        if (var3_3.readBit()) {
            var37_28 = var3_3.readUnsignedExpGolombCodedInt();
            var38_29 = var3_3.readUnsignedExpGolombCodedInt();
            var39_30 = var3_3.readUnsignedExpGolombCodedInt();
            var40_31 = var3_3.readUnsignedExpGolombCodedInt();
            if (var7_7 == 0) {
                var42_32 = 2 - var20_24;
            } else {
                var41_33 = var7_7 == 3 ? 1 : 2;
                if (var7_7 == var6_6) {
                    var6_6 = 2;
                }
                var42_32 = var6_6 * (2 - var20_24);
                var6_6 = var41_33;
            }
            var22_26 -= var6_6 * (var37_28 + var38_29);
            var23_27 -= var42_32 * (var39_30 + var40_31);
        }
        var24_34 = var23_27;
        var25_35 = var22_26;
        var26_36 = 1.0f;
        if (!var3_3.readBit() || !var3_3.readBit()) ** GOTO lbl95
        var29_37 = var3_3.readBits(8);
        if (var29_37 == 255) {
            var35_38 = var3_3.readBits(16);
            var36_39 = var3_3.readBits(16);
            if (var35_38 != 0 && var36_39 != 0) {
                var26_36 = (float)var35_38 / (float)var36_39;
            }
            var27_40 = var26_36;
            return new SpsData(var14_16, var25_35, var24_34, var27_40, var11_8, (boolean)var20_24, var12_13, var13_14, var15_17, var16_21);
        } else {
            var30_41 = NalUnitUtil.ASPECT_RATIO_IDC_VALUES;
            if (var29_37 < var30_41.length) {
                var27_40 = var30_41[var29_37];
                return new SpsData(var14_16, var25_35, var24_34, var27_40, var11_8, (boolean)var20_24, var12_13, var13_14, var15_17, var16_21);
            } else {
                var31_42 = new StringBuilder();
                var31_42.append("Unexpected aspect_ratio_idc value: ");
                var31_42.append(var29_37);
                Log.w((String)"NalUnitUtil", (String)var31_42.toString());
lbl95: // 2 sources:
                var27_40 = 1.0f;
            }
        }
        return new SpsData(var14_16, var25_35, var24_34, var27_40, var11_8, (boolean)var20_24, var12_13, var13_14, var15_17, var16_21);
    }

    private static void skipScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray, int n2) {
        int n3 = 8;
        int n4 = 8;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (n3 != 0) {
                n3 = (256 + (n4 + parsableNalUnitBitArray.readSignedExpGolombCodedInt())) % 256;
            }
            if (n3 == 0) continue;
            n4 = n3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int unescapeStream(byte[] arrby, int n2) {
        Object object;
        Object object2 = object = scratchEscapePositionsLock;
        synchronized (object2) {
            int n3;
            int n4 = 0;
            int n5 = 0;
            while (n4 < n2) {
                if ((n4 = NalUnitUtil.findNextUnescapeIndex(arrby, n4, n2)) >= n2) continue;
                int[] arrn = scratchEscapePositions;
                if (arrn.length <= n5) {
                    scratchEscapePositions = Arrays.copyOf((int[])arrn, (int)(2 * arrn.length));
                }
                int[] arrn2 = scratchEscapePositions;
                int n6 = n5 + 1;
                arrn2[n5] = n4;
                n4 += 3;
                n5 = n6;
            }
            int n7 = n2 - n5;
            int n8 = 0;
            int n9 = 0;
            for (int i2 = 0; i2 < n5; n9 += n3 + 3, ++i2) {
                n3 = scratchEscapePositions[i2] - n9;
                System.arraycopy((Object)arrby, (int)n9, (Object)arrby, (int)n8, (int)n3);
                int n10 = n8 + n3;
                int n11 = n10 + 1;
                arrby[n10] = 0;
                n8 = n11 + 1;
                arrby[n11] = 0;
                continue;
            }
            try {
                System.arraycopy((Object)arrby, (int)n9, (Object)arrby, (int)n8, (int)(n7 - n8));
                return n7;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int n2, int n3, boolean bl) {
            this.picParameterSetId = n2;
            this.seqParameterSetId = n3;
            this.bottomFieldPicOrderInFramePresentFlag = bl;
        }
    }

    public static final class SpsData {
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int n2, int n3, int n4, float f2, boolean bl, boolean bl2, int n5, int n6, int n7, boolean bl3) {
            this.seqParameterSetId = n2;
            this.width = n3;
            this.height = n4;
            this.pixelWidthAspectRatio = f2;
            this.separateColorPlaneFlag = bl;
            this.frameMbsOnlyFlag = bl2;
            this.frameNumLength = n5;
            this.picOrderCountType = n6;
            this.picOrderCntLsbLength = n7;
            this.deltaPicOrderAlwaysZeroFlag = bl3;
        }
    }

}

