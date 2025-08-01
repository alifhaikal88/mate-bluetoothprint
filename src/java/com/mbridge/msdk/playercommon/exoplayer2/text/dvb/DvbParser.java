/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.PathEffect
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Region
 *  android.graphics.Region$Op
 *  android.graphics.Xfermode
 *  android.util.Log
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.graphics.Xfermode;
import android.util.Log;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class DvbParser {
    private static final int DATA_TYPE_24_TABLE_DATA = 32;
    private static final int DATA_TYPE_28_TABLE_DATA = 33;
    private static final int DATA_TYPE_2BP_CODE_STRING = 16;
    private static final int DATA_TYPE_48_TABLE_DATA = 34;
    private static final int DATA_TYPE_4BP_CODE_STRING = 17;
    private static final int DATA_TYPE_8BP_CODE_STRING = 18;
    private static final int DATA_TYPE_END_LINE = 240;
    private static final int OBJECT_CODING_PIXELS = 0;
    private static final int OBJECT_CODING_STRING = 1;
    private static final int PAGE_STATE_NORMAL = 0;
    private static final int REGION_DEPTH_4_BIT = 2;
    private static final int REGION_DEPTH_8_BIT = 3;
    private static final int SEGMENT_TYPE_CLUT_DEFINITION = 18;
    private static final int SEGMENT_TYPE_DISPLAY_DEFINITION = 20;
    private static final int SEGMENT_TYPE_OBJECT_DATA = 19;
    private static final int SEGMENT_TYPE_PAGE_COMPOSITION = 16;
    private static final int SEGMENT_TYPE_REGION_COMPOSITION = 17;
    private static final String TAG = "DvbParser";
    private static final byte[] defaultMap2To4 = new byte[]{0, 7, 8, 15};
    private static final byte[] defaultMap2To8 = new byte[]{0, 119, -120, -1};
    private static final byte[] defaultMap4To8 = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private Bitmap bitmap;
    private final Canvas canvas;
    private final ClutDefinition defaultClutDefinition;
    private final DisplayDefinition defaultDisplayDefinition;
    private final Paint defaultPaint;
    private final Paint fillRegionPaint;
    private final SubtitleService subtitleService;

    public DvbParser(int n2, int n3) {
        DisplayDefinition displayDefinition;
        Paint paint;
        Paint paint2;
        this.defaultPaint = paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint2.setPathEffect(null);
        this.fillRegionPaint = paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint.setPathEffect(null);
        this.canvas = new Canvas();
        this.defaultDisplayDefinition = displayDefinition = new DisplayDefinition(719, 575, 0, 719, 0, 575);
        this.defaultClutDefinition = new ClutDefinition(0, DvbParser.generateDefault2BitClutEntries(), DvbParser.generateDefault4BitClutEntries(), DvbParser.generateDefault8BitClutEntries());
        this.subtitleService = new SubtitleService(n2, n3);
    }

    private static byte[] buildClutMapTable(int n2, int n3, ParsableBitArray parsableBitArray) {
        byte[] arrby = new byte[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrby[i2] = (byte)parsableBitArray.readBits(n3);
        }
        return arrby;
    }

    private static int[] generateDefault2BitClutEntries() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] generateDefault4BitClutEntries() {
        int[] arrn = new int[16];
        arrn[0] = 0;
        for (int i2 = 1; i2 < 16; ++i2) {
            if (i2 < 8) {
                int n2 = (i2 & 1) != 0 ? 255 : 0;
                int n3 = (i2 & 2) != 0 ? 255 : 0;
                int n4 = (i2 & 4) != 0 ? 255 : 0;
                arrn[i2] = DvbParser.getColor(255, n2, n3, n4);
                continue;
            }
            int n5 = i2 & 1;
            int n6 = 127;
            int n7 = n5 != 0 ? 127 : 0;
            int n8 = (i2 & 2) != 0 ? 127 : 0;
            if ((i2 & 4) == 0) {
                n6 = 0;
            }
            arrn[i2] = DvbParser.getColor(255, n7, n8, n6);
        }
        return arrn;
    }

    private static int[] generateDefault8BitClutEntries() {
        int[] arrn = new int[256];
        arrn[0] = 0;
        for (int i2 = 0; i2 < 256; ++i2) {
            int n2 = 255;
            if (i2 < 8) {
                int n3 = (i2 & 1) != 0 ? 255 : 0;
                int n4 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    n2 = 0;
                }
                arrn[i2] = DvbParser.getColor(63, n3, n4, n2);
                continue;
            }
            int n5 = i2 & 136;
            int n6 = 170;
            int n7 = 85;
            if (n5 != 0) {
                if (n5 != 8) {
                    int n8 = 43;
                    if (n5 != 128) {
                        if (n5 != 136) continue;
                        int n9 = (i2 & 1) != 0 ? 43 : 0;
                        int n10 = (i2 & 16) != 0 ? 85 : 0;
                        int n11 = n9 + n10;
                        int n12 = (i2 & 2) != 0 ? 43 : 0;
                        int n13 = (i2 & 32) != 0 ? 85 : 0;
                        int n14 = n12 + n13;
                        if ((i2 & 4) == 0) {
                            n8 = 0;
                        }
                        if ((i2 & 64) == 0) {
                            n7 = 0;
                        }
                        arrn[i2] = DvbParser.getColor(n2, n11, n14, n8 + n7);
                        continue;
                    }
                    int n15 = (i2 & 1) != 0 ? 43 : 0;
                    int n16 = n15 + 127;
                    int n17 = (i2 & 16) != 0 ? 85 : 0;
                    int n18 = n16 + n17;
                    int n19 = (i2 & 2) != 0 ? 43 : 0;
                    int n20 = n19 + 127;
                    int n21 = (i2 & 32) != 0 ? 85 : 0;
                    int n22 = n20 + n21;
                    if ((i2 & 4) == 0) {
                        n8 = 0;
                    }
                    int n23 = n8 + 127;
                    if ((i2 & 64) == 0) {
                        n7 = 0;
                    }
                    arrn[i2] = DvbParser.getColor(n2, n18, n22, n23 + n7);
                    continue;
                }
                int n24 = (i2 & 1) != 0 ? 85 : 0;
                int n25 = (i2 & 16) != 0 ? 170 : 0;
                int n26 = n24 + n25;
                int n27 = (i2 & 2) != 0 ? 85 : 0;
                int n28 = (i2 & 32) != 0 ? 170 : 0;
                int n29 = n27 + n28;
                if ((i2 & 4) == 0) {
                    n7 = 0;
                }
                if ((i2 & 64) == 0) {
                    n6 = 0;
                }
                arrn[i2] = DvbParser.getColor(127, n26, n29, n7 + n6);
                continue;
            }
            int n30 = (i2 & 1) != 0 ? 85 : 0;
            int n31 = (i2 & 16) != 0 ? 170 : 0;
            int n32 = n30 + n31;
            int n33 = (i2 & 2) != 0 ? 85 : 0;
            int n34 = (i2 & 32) != 0 ? 170 : 0;
            int n35 = n33 + n34;
            if ((i2 & 4) == 0) {
                n7 = 0;
            }
            if ((i2 & 64) == 0) {
                n6 = 0;
            }
            arrn[i2] = DvbParser.getColor(n2, n32, n35, n7 + n6);
        }
        return arrn;
    }

    private static int getColor(int n2, int n3, int n4, int n5) {
        return n5 | (n2 << 24 | n3 << 16 | n4 << 8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int paint2BitPixelCodeString(ParsableBitArray parsableBitArray, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            block9 : {
                block14 : {
                    block10 : {
                        block11 : {
                            int n7;
                            int n8;
                            block7 : {
                                block12 : {
                                    block13 : {
                                        block8 : {
                                            block5 : {
                                                block6 : {
                                                    block4 : {
                                                        if ((n5 = parsableBitArray.readBits(2)) == 0) break block4;
                                                        bl2 = bl;
                                                        break block5;
                                                    }
                                                    if (!parsableBitArray.readBit()) break block6;
                                                    n8 = 3 + parsableBitArray.readBits(3);
                                                    n7 = parsableBitArray.readBits(2);
                                                    break block7;
                                                }
                                                if (!parsableBitArray.readBit()) break block8;
                                                bl2 = bl;
                                                n5 = 0;
                                            }
                                            n6 = 1;
                                            break block9;
                                        }
                                        int n9 = parsableBitArray.readBits(2);
                                        if (n9 == 0) break block10;
                                        if (n9 == 1) break block11;
                                        if (n9 == 2) break block12;
                                        if (n9 == 3) break block13;
                                        bl2 = bl;
                                        break block14;
                                    }
                                    n8 = 29 + parsableBitArray.readBits(8);
                                    n7 = parsableBitArray.readBits(2);
                                    break block7;
                                }
                                n8 = 12 + parsableBitArray.readBits(4);
                                n7 = parsableBitArray.readBits(2);
                            }
                            bl2 = bl;
                            n6 = n8;
                            n5 = n7;
                            break block9;
                        }
                        bl2 = bl;
                        n6 = 2;
                        n5 = 0;
                        break block9;
                    }
                    bl2 = true;
                }
                n5 = 0;
                n6 = 0;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int paint4BitPixelCodeString(ParsableBitArray parsableBitArray, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            block8 : {
                block5 : {
                    block12 : {
                        block13 : {
                            int n7;
                            block11 : {
                                block14 : {
                                    block15 : {
                                        block9 : {
                                            block10 : {
                                                block6 : {
                                                    block7 : {
                                                        block4 : {
                                                            if ((n5 = parsableBitArray.readBits(4)) == 0) break block4;
                                                            bl2 = bl;
                                                            break block5;
                                                        }
                                                        if (parsableBitArray.readBit()) break block6;
                                                        int n8 = parsableBitArray.readBits(3);
                                                        if (n8 == 0) break block7;
                                                        int n9 = n8 + 2;
                                                        bl2 = bl;
                                                        n6 = n9;
                                                        n5 = 0;
                                                        break block8;
                                                    }
                                                    bl2 = true;
                                                    break block9;
                                                }
                                                if (parsableBitArray.readBit()) break block10;
                                                n7 = 4 + parsableBitArray.readBits(2);
                                                n5 = parsableBitArray.readBits(4);
                                                break block11;
                                            }
                                            int n10 = parsableBitArray.readBits(2);
                                            if (n10 == 0) break block12;
                                            if (n10 == 1) break block13;
                                            if (n10 == 2) break block14;
                                            if (n10 == 3) break block15;
                                            bl2 = bl;
                                        }
                                        n5 = 0;
                                        n6 = 0;
                                        break block8;
                                    }
                                    n7 = 25 + parsableBitArray.readBits(8);
                                    n5 = parsableBitArray.readBits(4);
                                    break block11;
                                }
                                n7 = 9 + parsableBitArray.readBits(4);
                                n5 = parsableBitArray.readBits(4);
                            }
                            bl2 = bl;
                            n6 = n7;
                            break block8;
                        }
                        bl2 = bl;
                        n6 = 2;
                        n5 = 0;
                        break block8;
                    }
                    bl2 = bl;
                    n5 = 0;
                }
                n6 = 1;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    private static int paint8BitPixelCodeString(ParsableBitArray parsableBitArray, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            if ((n5 = parsableBitArray.readBits(8)) != 0) {
                bl2 = bl;
                n6 = 1;
            } else if (!parsableBitArray.readBit()) {
                int n7 = parsableBitArray.readBits(7);
                if (n7 != 0) {
                    bl2 = bl;
                    n6 = n7;
                    n5 = 0;
                } else {
                    bl2 = true;
                    n5 = 0;
                    n6 = 0;
                }
            } else {
                int n8 = parsableBitArray.readBits(7);
                int n9 = parsableBitArray.readBits(8);
                bl2 = bl;
                n6 = n8;
                n5 = n9;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static void paintPixelDataSubBlock(byte[] var0, int[] var1_1, int var2_2, int var3_3, int var4_4, Paint var5_5, Canvas var6_6) {
        var7_7 = new ParsableBitArray(var0);
        var8_8 = var3_3;
        var9_9 = var4_4;
        var10_10 = null;
        var11_11 = null;
        block10 : while (var7_7.bitsLeft() != 0) {
            block15 : {
                block16 : {
                    var12_12 = var7_7.readBits(8);
                    if (var12_12 == 240) break block15;
                    switch (var12_12) {
                        default: {
                            switch (var12_12) {
                                default: {
                                    continue block10;
                                }
                                case 34: {
                                    var10_10 = DvbParser.buildClutMapTable(16, 8, var7_7);
                                    continue block10;
                                }
                                case 33: {
                                    var10_10 = DvbParser.buildClutMapTable(4, 8, var7_7);
                                    continue block10;
                                }
                                case 32: 
                            }
                            var11_11 = DvbParser.buildClutMapTable(4, 4, var7_7);
                            continue block10;
                        }
                        case 18: {
                            var8_8 = DvbParser.paint8BitPixelCodeString(var7_7, var1_1, null, var8_8, var9_9, var5_5, var6_6);
                            continue block10;
                        }
                        case 17: {
                            if (var2_2 == 3) {
                                var15_16 = DvbParser.defaultMap4To8;
                            } else {
                                var15_17 = null;
                            }
                            var8_8 = DvbParser.paint4BitPixelCodeString(var7_7, var1_1, (byte[])var15_15, var8_8, var9_9, var5_5, var6_6);
                            var7_7.byteAlign();
                            continue block10;
                        }
                        case 16: 
                    }
                    if (var2_2 != 3) break block16;
                    var14_14 = var10_10 == null ? DvbParser.defaultMap2To8 : var10_10;
                    ** GOTO lbl41
                }
                if (var2_2 == 2) {
                    var14_14 = var11_11 == null ? DvbParser.defaultMap2To4 : var11_11;
lbl41: // 2 sources:
                    var13_13 = var14_14;
                } else {
                    var13_13 = null;
                }
                var8_8 = DvbParser.paint2BitPixelCodeString(var7_7, var1_1, var13_13, var8_8, var9_9, var5_5, var6_6);
                var7_7.byteAlign();
                continue;
            }
            var9_9 += 2;
            var8_8 = var3_3;
        }
    }

    private static void paintPixelDataSubBlocks(ObjectData objectData, ClutDefinition clutDefinition, int n2, int n3, int n4, Paint paint, Canvas canvas) {
        int[] arrn = n2 == 3 ? clutDefinition.clutEntries8Bit : (n2 == 2 ? clutDefinition.clutEntries4Bit : clutDefinition.clutEntries2Bit);
        byte[] arrby = objectData.topFieldData;
        int[] arrn2 = arrn;
        DvbParser.paintPixelDataSubBlock(arrby, arrn2, n2, n3, n4, paint, canvas);
        DvbParser.paintPixelDataSubBlock(objectData.bottomFieldData, arrn2, n2, n3, n4 + 1, paint, canvas);
    }

    private static ClutDefinition parseClutDefinition(ParsableBitArray parsableBitArray, int n2) {
        int n3 = 8;
        int n4 = parsableBitArray.readBits(n3);
        parsableBitArray.skipBits(n3);
        int n5 = 2;
        int n6 = n2 - 2;
        int[] arrn = DvbParser.generateDefault2BitClutEntries();
        int[] arrn2 = DvbParser.generateDefault4BitClutEntries();
        int[] arrn3 = DvbParser.generateDefault8BitClutEntries();
        while (n6 > 0) {
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12 = parsableBitArray.readBits(n3);
            int n13 = parsableBitArray.readBits(n3);
            int n14 = n6 - 2;
            int[] arrn4 = (n13 & 128) != 0 ? arrn : ((n13 & 64) != 0 ? arrn2 : arrn3);
            if ((n13 & 1) != 0) {
                n9 = parsableBitArray.readBits(n3);
                n8 = parsableBitArray.readBits(n3);
                n11 = parsableBitArray.readBits(n3);
                n10 = parsableBitArray.readBits(n3);
                n7 = n14 - 4;
            } else {
                int n15 = parsableBitArray.readBits(6) << n5;
                int n16 = parsableBitArray.readBits(4) << 4;
                n11 = parsableBitArray.readBits(4) << 4;
                int n17 = parsableBitArray.readBits(n5) << 6;
                n7 = n14 - 2;
                n10 = n17;
                n9 = n15;
                n8 = n16;
            }
            if (n9 == 0) {
                n8 = 0;
                n11 = 0;
                n10 = 255;
            }
            byte by = (byte)(255 - (n10 & 255));
            int n18 = n7;
            double d2 = n9;
            int n19 = n8 - 128;
            int n20 = n4;
            double d3 = n19;
            Double.isNaN((double)d3);
            double d4 = 1.402 * d3;
            Double.isNaN((double)d2);
            int[] arrn5 = arrn4;
            int n21 = (int)(d2 + d4);
            double d5 = n11 - 128;
            Double.isNaN((double)d5);
            double d6 = 0.34414 * d5;
            Double.isNaN((double)d2);
            double d7 = d2 - d6;
            Double.isNaN((double)d3);
            int n22 = (int)(d7 - d3 * 0.71414);
            Double.isNaN((double)d5);
            double d8 = d5 * 1.772;
            Double.isNaN((double)d2);
            int n23 = (int)(d2 + d8);
            arrn5[n12] = DvbParser.getColor(by, Util.constrainValue(n21, 0, 255), Util.constrainValue(n22, 0, 255), Util.constrainValue(n23, 0, 255));
            n6 = n18;
            n4 = n20;
            n3 = 8;
            n5 = 2;
        }
        return new ClutDefinition(n4, arrn, arrn2, arrn3);
    }

    private static DisplayDefinition parseDisplayDefinition(ParsableBitArray parsableBitArray) {
        int n2;
        int n3;
        int n4;
        int n5;
        parsableBitArray.skipBits(4);
        boolean bl = parsableBitArray.readBit();
        parsableBitArray.skipBits(3);
        int n6 = parsableBitArray.readBits(16);
        int n7 = parsableBitArray.readBits(16);
        if (bl) {
            int n8 = parsableBitArray.readBits(16);
            int n9 = parsableBitArray.readBits(16);
            int n10 = parsableBitArray.readBits(16);
            n5 = parsableBitArray.readBits(16);
            n3 = n9;
            n4 = n10;
            n2 = n8;
        } else {
            n3 = n6;
            n5 = n7;
            n2 = 0;
            n4 = 0;
        }
        DisplayDefinition displayDefinition = new DisplayDefinition(n6, n7, n2, n3, n4, n5);
        return displayDefinition;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static ObjectData parseObjectData(ParsableBitArray parsableBitArray) {
        byte[] arrby;
        byte[] arrby2;
        int n2 = parsableBitArray.readBits(16);
        parsableBitArray.skipBits(4);
        int n3 = parsableBitArray.readBits(2);
        boolean bl = parsableBitArray.readBit();
        parsableBitArray.skipBits(1);
        if (n3 == 1) {
            parsableBitArray.skipBits(16 * parsableBitArray.readBits(8));
            arrby = null;
        } else {
            arrby = null;
            if (n3 == 0) {
                int n4 = parsableBitArray.readBits(16);
                int n5 = parsableBitArray.readBits(16);
                arrby = null;
                if (n4 > 0) {
                    arrby = new byte[n4];
                    parsableBitArray.readBytes(arrby, 0, n4);
                }
                if (n5 > 0) {
                    arrby2 = new byte[n5];
                    parsableBitArray.readBytes(arrby2, 0, n5);
                    return new ObjectData(n2, bl, arrby, arrby2);
                }
            }
        }
        arrby2 = arrby;
        return new ObjectData(n2, bl, arrby, arrby2);
    }

    private static PageComposition parsePageComposition(ParsableBitArray parsableBitArray, int n2) {
        int n3 = parsableBitArray.readBits(8);
        int n4 = parsableBitArray.readBits(4);
        int n5 = parsableBitArray.readBits(2);
        parsableBitArray.skipBits(2);
        SparseArray sparseArray = new SparseArray();
        for (int i2 = n2 - 2; i2 > 0; i2 -= 6) {
            int n6 = parsableBitArray.readBits(8);
            parsableBitArray.skipBits(8);
            int n7 = parsableBitArray.readBits(16);
            int n8 = parsableBitArray.readBits(16);
            sparseArray.put(n6, (Object)new PageRegion(n7, n8));
        }
        return new PageComposition(n3, n4, n5, (SparseArray<PageRegion>)sparseArray);
    }

    private static RegionComposition parseRegionComposition(ParsableBitArray parsableBitArray, int n2) {
        int n3 = parsableBitArray.readBits(8);
        parsableBitArray.skipBits(4);
        boolean bl = parsableBitArray.readBit();
        parsableBitArray.skipBits(3);
        int n4 = 16;
        int n5 = parsableBitArray.readBits(n4);
        int n6 = parsableBitArray.readBits(n4);
        int n7 = parsableBitArray.readBits(3);
        int n8 = parsableBitArray.readBits(3);
        int n9 = 2;
        parsableBitArray.skipBits(n9);
        int n10 = parsableBitArray.readBits(8);
        int n11 = parsableBitArray.readBits(8);
        int n12 = parsableBitArray.readBits(4);
        int n13 = parsableBitArray.readBits(n9);
        parsableBitArray.skipBits(n9);
        int n14 = n2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (n14 > 0) {
            int n15;
            int n16;
            int n17 = parsableBitArray.readBits(n4);
            int n18 = parsableBitArray.readBits(n9);
            int n19 = parsableBitArray.readBits(n9);
            int n20 = parsableBitArray.readBits(12);
            int n21 = n13;
            parsableBitArray.skipBits(4);
            int n22 = parsableBitArray.readBits(12);
            n14 -= 6;
            if (n18 != 1 && n18 != 2) {
                n15 = 0;
                n16 = 0;
            } else {
                int n23 = parsableBitArray.readBits(8);
                int n24 = parsableBitArray.readBits(8);
                n14 -= 2;
                n15 = n23;
                n16 = n24;
            }
            RegionObject regionObject = new RegionObject(n18, n19, n20, n22, n15, n16);
            sparseArray.put(n17, (Object)regionObject);
            n13 = n21;
            n9 = 2;
            n4 = 16;
        }
        int n25 = n13;
        RegionComposition regionComposition = new RegionComposition(n3, bl, n5, n6, n7, n8, n10, n11, n12, n25, (SparseArray<RegionObject>)sparseArray);
        return regionComposition;
    }

    private static void parseSubtitlingSegment(ParsableBitArray parsableBitArray, SubtitleService subtitleService) {
        int n2 = parsableBitArray.readBits(8);
        int n3 = parsableBitArray.readBits(16);
        int n4 = parsableBitArray.readBits(16);
        int n5 = n4 + parsableBitArray.getBytePosition();
        if (n4 * 8 > parsableBitArray.bitsLeft()) {
            Log.w((String)TAG, (String)"Data field length exceeds limit");
            parsableBitArray.skipBits(parsableBitArray.bitsLeft());
            return;
        }
        switch (n2) {
            default: {
                break;
            }
            case 20: {
                if (n3 != subtitleService.subtitlePageId) break;
                subtitleService.displayDefinition = DvbParser.parseDisplayDefinition(parsableBitArray);
                break;
            }
            case 19: {
                if (n3 == subtitleService.subtitlePageId) {
                    ObjectData objectData = DvbParser.parseObjectData(parsableBitArray);
                    subtitleService.objects.put(objectData.id, (Object)objectData);
                    break;
                }
                if (n3 != subtitleService.ancillaryPageId) break;
                ObjectData objectData = DvbParser.parseObjectData(parsableBitArray);
                subtitleService.ancillaryObjects.put(objectData.id, (Object)objectData);
                break;
            }
            case 18: {
                if (n3 == subtitleService.subtitlePageId) {
                    ClutDefinition clutDefinition = DvbParser.parseClutDefinition(parsableBitArray, n4);
                    subtitleService.cluts.put(clutDefinition.id, (Object)clutDefinition);
                    break;
                }
                if (n3 != subtitleService.ancillaryPageId) break;
                ClutDefinition clutDefinition = DvbParser.parseClutDefinition(parsableBitArray, n4);
                subtitleService.ancillaryCluts.put(clutDefinition.id, (Object)clutDefinition);
                break;
            }
            case 17: {
                PageComposition pageComposition = subtitleService.pageComposition;
                if (n3 != subtitleService.subtitlePageId || pageComposition == null) break;
                RegionComposition regionComposition = DvbParser.parseRegionComposition(parsableBitArray, n4);
                if (pageComposition.state == 0) {
                    regionComposition.mergeFrom((RegionComposition)subtitleService.regions.get(regionComposition.id));
                }
                subtitleService.regions.put(regionComposition.id, (Object)regionComposition);
                break;
            }
            case 16: {
                if (n3 != subtitleService.subtitlePageId) break;
                PageComposition pageComposition = subtitleService.pageComposition;
                PageComposition pageComposition2 = DvbParser.parsePageComposition(parsableBitArray, n4);
                if (pageComposition2.state != 0) {
                    subtitleService.pageComposition = pageComposition2;
                    subtitleService.regions.clear();
                    subtitleService.cluts.clear();
                    subtitleService.objects.clear();
                    break;
                }
                if (pageComposition == null || pageComposition.version == pageComposition2.version) break;
                subtitleService.pageComposition = pageComposition2;
            }
        }
        parsableBitArray.skipBytes(n5 - parsableBitArray.getBytePosition());
    }

    public final List<Cue> decode(byte[] arrby, int n2) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(arrby, n2);
        while (parsableBitArray.bitsLeft() >= 48 && parsableBitArray.readBits(8) == 15) {
            DvbParser.parseSubtitlingSegment(parsableBitArray, this.subtitleService);
        }
        if (this.subtitleService.pageComposition == null) {
            return Collections.emptyList();
        }
        DisplayDefinition displayDefinition = this.subtitleService.displayDefinition != null ? this.subtitleService.displayDefinition : this.defaultDisplayDefinition;
        if (this.bitmap == null || 1 + displayDefinition.width != this.bitmap.getWidth() || 1 + displayDefinition.height != this.bitmap.getHeight()) {
            Bitmap bitmap;
            this.bitmap = bitmap = Bitmap.createBitmap((int)(1 + displayDefinition.width), (int)(1 + displayDefinition.height), (Bitmap.Config)Bitmap.Config.ARGB_8888);
            this.canvas.setBitmap(bitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<PageRegion> sparseArray = this.subtitleService.pageComposition.regions;
        for (int i2 = 0; i2 < sparseArray.size(); ++i2) {
            PageRegion pageRegion = (PageRegion)sparseArray.valueAt(i2);
            int n3 = sparseArray.keyAt(i2);
            RegionComposition regionComposition = (RegionComposition)this.subtitleService.regions.get(n3);
            int n4 = pageRegion.horizontalAddress + displayDefinition.horizontalPositionMinimum;
            int n5 = pageRegion.verticalAddress + displayDefinition.verticalPositionMinimum;
            int n6 = Math.min((int)(n4 + regionComposition.width), (int)displayDefinition.horizontalPositionMaximum);
            int n7 = Math.min((int)(n5 + regionComposition.height), (int)displayDefinition.verticalPositionMaximum);
            Canvas canvas = this.canvas;
            float f2 = n4;
            float f3 = n5;
            canvas.clipRect(f2, f3, (float)n6, (float)n7, Region.Op.REPLACE);
            ClutDefinition clutDefinition = (ClutDefinition)this.subtitleService.cluts.get(regionComposition.clutId);
            if (clutDefinition == null && (clutDefinition = (ClutDefinition)this.subtitleService.ancillaryCluts.get(regionComposition.clutId)) == null) {
                clutDefinition = this.defaultClutDefinition;
            }
            SparseArray<RegionObject> sparseArray2 = regionComposition.regionObjects;
            int n8 = 0;
            while (n8 < sparseArray2.size()) {
                SparseArray<RegionObject> sparseArray3;
                int n9;
                int n10 = sparseArray2.keyAt(n8);
                RegionObject regionObject = (RegionObject)sparseArray2.valueAt(n8);
                ObjectData objectData = (ObjectData)this.subtitleService.objects.get(n10);
                ObjectData objectData2 = objectData == null ? (ObjectData)this.subtitleService.ancillaryObjects.get(n10) : objectData;
                if (objectData2 != null) {
                    Paint paint = objectData2.nonModifyingColorFlag ? null : this.defaultPaint;
                    Paint paint2 = paint;
                    int n11 = regionComposition.depth;
                    int n12 = n4 + regionObject.horizontalPosition;
                    int n13 = n5 + regionObject.verticalPosition;
                    Canvas canvas2 = this.canvas;
                    ClutDefinition clutDefinition2 = clutDefinition;
                    n9 = n8;
                    sparseArray3 = sparseArray2;
                    DvbParser.paintPixelDataSubBlocks(objectData2, clutDefinition2, n11, n12, n13, paint2, canvas2);
                } else {
                    n9 = n8;
                    sparseArray3 = sparseArray2;
                }
                n8 = n9 + 1;
                sparseArray2 = sparseArray3;
            }
            if (regionComposition.fillFlag) {
                int n14 = regionComposition.depth == 3 ? clutDefinition.clutEntries8Bit[regionComposition.pixelCode8Bit] : (regionComposition.depth == 2 ? clutDefinition.clutEntries4Bit[regionComposition.pixelCode4Bit] : clutDefinition.clutEntries2Bit[regionComposition.pixelCode2Bit]);
                this.fillRegionPaint.setColor(n14);
                this.canvas.drawRect(f2, f3, (float)(n4 + regionComposition.width), (float)(n5 + regionComposition.height), this.fillRegionPaint);
            }
            Bitmap bitmap = Bitmap.createBitmap((Bitmap)this.bitmap, (int)n4, (int)n5, (int)regionComposition.width, (int)regionComposition.height);
            Cue cue = new Cue(bitmap, f2 / (float)displayDefinition.width, 0, f3 / (float)displayDefinition.height, 0, (float)regionComposition.width / (float)displayDefinition.width, (float)regionComposition.height / (float)displayDefinition.height);
            arrayList.add((Object)cue);
            this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    public final void reset() {
        this.subtitleService.reset();
    }

    private static final class ClutDefinition {
        public final int[] clutEntries2Bit;
        public final int[] clutEntries4Bit;
        public final int[] clutEntries8Bit;
        public final int id;

        public ClutDefinition(int n2, int[] arrn, int[] arrn2, int[] arrn3) {
            this.id = n2;
            this.clutEntries2Bit = arrn;
            this.clutEntries4Bit = arrn2;
            this.clutEntries8Bit = arrn3;
        }
    }

    private static final class DisplayDefinition {
        public final int height;
        public final int horizontalPositionMaximum;
        public final int horizontalPositionMinimum;
        public final int verticalPositionMaximum;
        public final int verticalPositionMinimum;
        public final int width;

        public DisplayDefinition(int n2, int n3, int n4, int n5, int n6, int n7) {
            this.width = n2;
            this.height = n3;
            this.horizontalPositionMinimum = n4;
            this.horizontalPositionMaximum = n5;
            this.verticalPositionMinimum = n6;
            this.verticalPositionMaximum = n7;
        }
    }

    private static final class ObjectData {
        public final byte[] bottomFieldData;
        public final int id;
        public final boolean nonModifyingColorFlag;
        public final byte[] topFieldData;

        public ObjectData(int n2, boolean bl, byte[] arrby, byte[] arrby2) {
            this.id = n2;
            this.nonModifyingColorFlag = bl;
            this.topFieldData = arrby;
            this.bottomFieldData = arrby2;
        }
    }

    private static final class PageComposition {
        public final SparseArray<PageRegion> regions;
        public final int state;
        public final int timeOutSecs;
        public final int version;

        public PageComposition(int n2, int n3, int n4, SparseArray<PageRegion> sparseArray) {
            this.timeOutSecs = n2;
            this.version = n3;
            this.state = n4;
            this.regions = sparseArray;
        }
    }

    private static final class PageRegion {
        public final int horizontalAddress;
        public final int verticalAddress;

        public PageRegion(int n2, int n3) {
            this.horizontalAddress = n2;
            this.verticalAddress = n3;
        }
    }

    private static final class RegionComposition {
        public final int clutId;
        public final int depth;
        public final boolean fillFlag;
        public final int height;
        public final int id;
        public final int levelOfCompatibility;
        public final int pixelCode2Bit;
        public final int pixelCode4Bit;
        public final int pixelCode8Bit;
        public final SparseArray<RegionObject> regionObjects;
        public final int width;

        public RegionComposition(int n2, boolean bl, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, SparseArray<RegionObject> sparseArray) {
            this.id = n2;
            this.fillFlag = bl;
            this.width = n3;
            this.height = n4;
            this.levelOfCompatibility = n5;
            this.depth = n6;
            this.clutId = n7;
            this.pixelCode8Bit = n8;
            this.pixelCode4Bit = n9;
            this.pixelCode2Bit = n10;
            this.regionObjects = sparseArray;
        }

        public final void mergeFrom(RegionComposition regionComposition) {
            if (regionComposition == null) {
                return;
            }
            SparseArray<RegionObject> sparseArray = regionComposition.regionObjects;
            for (int i2 = 0; i2 < sparseArray.size(); ++i2) {
                this.regionObjects.put(sparseArray.keyAt(i2), sparseArray.valueAt(i2));
            }
        }
    }

    private static final class RegionObject {
        public final int backgroundPixelCode;
        public final int foregroundPixelCode;
        public final int horizontalPosition;
        public final int provider;
        public final int type;
        public final int verticalPosition;

        public RegionObject(int n2, int n3, int n4, int n5, int n6, int n7) {
            this.type = n2;
            this.provider = n3;
            this.horizontalPosition = n4;
            this.verticalPosition = n5;
            this.foregroundPixelCode = n6;
            this.backgroundPixelCode = n7;
        }
    }

    private static final class SubtitleService {
        public final SparseArray<ClutDefinition> ancillaryCluts = new SparseArray();
        public final SparseArray<ObjectData> ancillaryObjects = new SparseArray();
        public final int ancillaryPageId;
        public final SparseArray<ClutDefinition> cluts = new SparseArray();
        public DisplayDefinition displayDefinition;
        public final SparseArray<ObjectData> objects = new SparseArray();
        public PageComposition pageComposition;
        public final SparseArray<RegionComposition> regions = new SparseArray();
        public final int subtitlePageId;

        public SubtitleService(int n2, int n3) {
            this.subtitlePageId = n2;
            this.ancillaryPageId = n3;
        }

        public final void reset() {
            this.regions.clear();
            this.cluts.clear();
            this.objects.clear();
            this.ancillaryCluts.clear();
            this.ancillaryObjects.clear();
            this.displayDefinition = null;
            this.pageComposition = null;
        }
    }

}

