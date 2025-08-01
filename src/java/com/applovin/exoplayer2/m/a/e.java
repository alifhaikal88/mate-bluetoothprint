/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.a
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.m.a;

final class e {
    public final a a;
    public final a b;
    public final int c;
    public final boolean d;

    public e(a a2, int n2) {
        this(a2, a2, n2);
    }

    public e(a a2, a a3, int n2) {
        this.a = a2;
        this.b = a3;
        this.c = n2;
        boolean bl = a2 == a3;
        this.d = bl;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static e a(float var0, int var1_1, int var2_2, float var3_3, float var4_4, int var5_5) {
        var6_6 = var1_1;
        var7_7 = var2_2;
        var8_8 = var0 > 0.0f;
        com.applovin.exoplayer2.l.a.a((boolean)var8_8);
        var9_9 = var6_6 >= 1;
        com.applovin.exoplayer2.l.a.a((boolean)var9_9);
        var10_10 = var7_7 >= 1;
        com.applovin.exoplayer2.l.a.a((boolean)var10_10);
        var11_11 = var3_3 > 0.0f && var3_3 <= 180.0f;
        com.applovin.exoplayer2.l.a.a((boolean)var11_11);
        var12_12 = var4_4 > 0.0f && var4_4 <= 360.0f;
        com.applovin.exoplayer2.l.a.a((boolean)var12_12);
        var13_13 = (float)Math.toRadians((double)var3_3);
        var14_14 = (float)Math.toRadians((double)var4_4);
        var15_15 = var13_13 / (float)var6_6;
        var16_16 = var14_14 / (float)var7_7;
        var17_17 = var7_7 + 1;
        var18_18 = var6_6 * (2 + var17_17 * 2);
        var19_19 = new float[var18_18 * 3];
        var20_20 = new float[var18_18 * 2];
        var21_21 = 0;
        var22_22 = 0;
        var23_23 = 0;
        block0 : do {
            if (var21_21 >= var6_6) {
                return new e(new a(new b[]{new b(0, var19_19, var20_20, 1)}), var5_5);
            }
            var24_24 = var15_15 * (float)var21_21;
            var25_25 = var13_13 / 2.0f;
            var26_26 = var24_24 - var25_25;
            var27_27 = var21_21 + 1;
            var28_28 = var15_15 * (float)var27_27 - var25_25;
            var29_29 = 0;
            do {
                if (var29_29 < var17_17) {
                    var31_31 = var26_26;
                    var32_32 = var27_27;
                    var33_33 = 0;
                } else {
                    var30_30 = var27_27;
                    var6_6 = var1_1;
                    var21_21 = var30_30;
                    continue block0;
                }
                while (var33_33 < 2) {
                    block10 : {
                        if (var33_33 == 0) {
                            var44_42 = var31_31;
                            var43_41 = var17_17;
                        } else {
                            var43_41 = var17_17;
                            var44_42 = var28_28;
                        }
                        var45_43 = var16_16 * (float)var29_29;
                        var46_44 = var45_43 + 3.1415927f;
                        var47_45 = var14_14 / 2.0f;
                        var48_46 = var16_16;
                        var49_47 = var46_44 - var47_45;
                        var50_48 = var22_22 + 1;
                        var51_49 = var29_29;
                        var52_50 = var0;
                        var54_51 = var15_15;
                        var55_52 = var33_33;
                        var56_53 = var49_47;
                        var58_54 = Math.sin((double)var56_53);
                        Double.isNaN((double)var52_50);
                        var61_55 = var58_54 * var52_50;
                        var63_56 = var44_42;
                        var65_57 = Math.cos((double)var63_56);
                        var67_58 = var20_20;
                        var68_59 = var28_28;
                        var19_19[var22_22] = -((float)(var61_55 * var65_57));
                        var69_60 = var50_48 + 1;
                        var70_61 = Math.sin((double)var63_56);
                        Double.isNaN((double)var52_50);
                        var73_62 = var21_21;
                        var19_19[var50_48] = (float)(var52_50 * var70_61);
                        var74_63 = var69_60 + 1;
                        var75_64 = Math.cos((double)var56_53);
                        Double.isNaN((double)var52_50);
                        var19_19[var69_60] = (float)(var52_50 * var75_64 * Math.cos((double)var63_56));
                        var78_65 = var23_23 + 1;
                        var67_58[var23_23] = var45_43 / var14_14;
                        var79_66 = var78_65 + 1;
                        var67_58[var78_65] = var54_51 * (float)(var73_62 + var55_52) / var13_13;
                        if (var51_49 != 0 || var55_52 != 0) break block10;
                        var80_67 = var2_2;
                        var81_68 = var51_49;
                        var82_69 = var55_52;
                        ** GOTO lbl-1000
                    }
                    var80_67 = var2_2;
                    var81_68 = var51_49;
                    var82_69 = var55_52;
                    if (var81_68 == var80_67 && var82_69 == 1) lbl-1000: // 2 sources:
                    {
                        System.arraycopy((Object)var19_19, (int)(var74_63 - 3), (Object)var19_19, (int)var74_63, (int)3);
                        var74_63 += 3;
                        var84_71 = var79_66 - 2;
                        var83_70 = var67_58;
                        System.arraycopy((Object)var83_70, (int)var84_71, (Object)var83_70, (int)var79_66, (int)2);
                        var79_66 += 2;
                    } else {
                        var83_70 = var67_58;
                    }
                    var23_23 = var79_66;
                    var22_22 = var74_63;
                    var33_33 = var82_69 + 1;
                    var7_7 = var80_67;
                    var29_29 = var81_68;
                    var20_20 = var83_70;
                    var21_21 = var73_62;
                    var17_17 = var43_41;
                    var16_16 = var48_46;
                    var15_15 = var54_51;
                    var28_28 = var68_59;
                }
                var34_34 = var15_15;
                var35_35 = var16_16;
                var36_36 = var17_17;
                var38_37 = var28_28;
                var40_38 = var29_29;
                var41_39 = var7_7;
                var42_40 = var40_38 + 1;
                var26_26 = var31_31;
                var27_27 = var32_32;
                var17_17 = var36_36;
                var16_16 = var35_35;
                var15_15 = var34_34;
                var28_28 = var38_37;
                var7_7 = var41_39;
                var29_29 = var42_40;
            } while (true);
            break;
        } while (true);
    }

    public static e a(int n2) {
        return e.a(50.0f, 36, 72, 180.0f, 360.0f, n2);
    }

    public static final class a {
        private final b[] a;

        public /* varargs */ a(b ... arrb) {
            this.a = arrb;
        }

        public int a() {
            return this.a.length;
        }

        public b a(int n2) {
            return this.a[n2];
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final float[] c;
        public final float[] d;

        public b(int n2, float[] arrf, float[] arrf2, int n3) {
            this.a = n2;
            boolean bl = 2L * (long)arrf.length == 3L * (long)arrf2.length;
            com.applovin.exoplayer2.l.a.a((boolean)bl);
            this.c = arrf;
            this.d = arrf2;
            this.b = n3;
        }
    }

}

