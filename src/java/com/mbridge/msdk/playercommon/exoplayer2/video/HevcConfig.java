/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil
 *  java.lang.ArrayIndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.video;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

public final class HevcConfig {
    public final List<byte[]> initializationData;
    public final int nalUnitLengthFieldLength;

    private HevcConfig(List<byte[]> list, int n2) {
        this.initializationData = list;
        this.nalUnitLengthFieldLength = n2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static HevcConfig parse(ParsableByteArray var0) throws ParserException {
        try {
            var0.skipBytes(21);
            var3_1 = 3 & var0.readUnsignedByte();
            var4_2 = var0.readUnsignedByte();
            var5_3 = var0.getPosition();
            var6_4 = 0;
            var7_5 = 0;
            do {
                if (var6_4 < var4_2) {
                    var0.skipBytes(1);
                    var8_6 = var0.readUnsignedShort();
                } else {
                    var0.setPosition(var5_3);
                    var11_9 = new byte[var7_5];
                    var12_10 = 0;
                    var13_11 = 0;
                    break;
                }
                for (var9_7 = 0; var9_7 < var8_6; var7_5 += var10_8 + 4, ++var9_7) {
                    var10_8 = var0.readUnsignedShort();
                    var0.skipBytes(var10_8);
                }
                ++var6_4;
            } while (true);
lbl24: // 2 sources:
            do {
                if (var12_10 < var4_2) {
                    var0.skipBytes(1);
                    var14_12 = var0.readUnsignedShort();
                    break;
                }
                var18_16 = var7_5 == 0 ? null : Collections.singletonList((Object)var11_9);
                return new HevcConfig((List<byte[]>)var18_16, var3_1 + 1);
                break;
            } while (true);
        }
        catch (ArrayIndexOutOfBoundsException var1_18) {
            var2_19 = new ParserException("Error parsing HEVC config", (Throwable)var1_18);
            throw var2_19;
        }
        for (var15_13 = 0; var15_13 < var14_12; ++var15_13) {
            var16_14 = var0.readUnsignedShort();
            System.arraycopy((Object)NalUnitUtil.NAL_START_CODE, (int)0, (Object)var11_9, (int)var13_11, (int)NalUnitUtil.NAL_START_CODE.length);
            var17_15 = var13_11 + NalUnitUtil.NAL_START_CODE.length;
            System.arraycopy((Object)var0.data, (int)var0.getPosition(), (Object)var11_9, (int)var17_15, (int)var16_14);
            var13_11 = var17_15 + var16_14;
            var0.skipBytes(var16_14);
        }
        ++var12_10;
        ** while (true)
    }
}

