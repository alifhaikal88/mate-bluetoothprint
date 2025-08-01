/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.dynamic.b.b
 *  com.bytedance.sdk.component.adexpress.dynamic.b.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.f
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.b.i
 *  com.bytedance.sdk.component.adexpress.dynamic.c.a
 *  com.bytedance.sdk.component.adexpress.dynamic.c.a$c
 *  com.bytedance.sdk.component.adexpress.dynamic.c.i
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.b.b;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import com.bytedance.sdk.component.adexpress.dynamic.c.i;
import com.bytedance.sdk.component.utils.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class d {
    public b a;
    protected com.bytedance.sdk.component.adexpress.dynamic.c.a b;
    private h c;
    private a d;

    public d(double d2, int n2, double d3, String string, m m2) {
        com.bytedance.sdk.component.adexpress.dynamic.c.a a2;
        this.b = a2 = new com.bytedance.sdk.component.adexpress.dynamic.c.a(d2, n2, d3, string, m2);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.b.i a(b b2, f f2, float f3, float f4) {
        float f5;
        float f6;
        block14 : {
            String string;
            float f7;
            boolean bl;
            boolean bl2;
            float f8;
            float f9;
            float f10;
            block16 : {
                float f11;
                float f12;
                block15 : {
                    boolean bl3;
                    block17 : {
                        float f13;
                        float f14;
                        block13 : {
                            boolean bl4;
                            block11 : {
                                block12 : {
                                    f5 = b2.a;
                                    f6 = b2.b;
                                    f7 = f2.ag();
                                    f13 = f2.ai();
                                    f10 = f2.ah();
                                    f11 = f2.aj();
                                    bl2 = f2.X();
                                    bl = f2.Y();
                                    bl4 = f2.Z();
                                    bl3 = f2.aa();
                                    string = f2.W();
                                    f8 = b2.c;
                                    f9 = b2.d;
                                    if (!TextUtils.equals((CharSequence)string, (CharSequence)"0")) break block11;
                                    if (bl2) {
                                        f5 = f7 + b2.a;
                                    } else if (bl) {
                                        f5 = f8 + b2.a - f10 - f3;
                                    }
                                    if (!bl4) break block12;
                                    f14 = b2.b;
                                    break block13;
                                }
                                if (!bl3) break block14;
                                f12 = b2.b;
                                break block15;
                            }
                            if (!TextUtils.equals((CharSequence)string, (CharSequence)"1")) break block16;
                            f5 = b2.a + (f8 - f3) / 2.0f;
                            if (!bl4) break block17;
                            f14 = b2.b;
                        }
                        f6 = f14 + f13;
                        break block14;
                    }
                    if (!bl3) break block14;
                    f12 = b2.b;
                }
                f6 = f12 + f9 - f11 - f4;
                break block14;
            }
            if (TextUtils.equals((CharSequence)string, (CharSequence)"2")) {
                f6 = b2.b + (f9 - f4) / 2.0f;
                if (bl2) {
                    f5 = f7 + b2.a;
                } else if (bl) {
                    f5 = f8 + b2.a - f10 - f3;
                }
            } else if (TextUtils.equals((CharSequence)string, (CharSequence)"3")) {
                f5 = b2.a + (f8 - f3) / 2.0f;
                f6 = b2.b + (f9 - f4) / 2.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.b.i(f5, f6);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.b.i a(f f2, a.c c2, a.c c3) {
        float f3 = f2.ag();
        float f4 = f2.ai();
        float f5 = f2.ah();
        float f6 = f2.aj();
        boolean bl = f2.X();
        boolean bl2 = f2.Y();
        boolean bl3 = f2.Z();
        boolean bl4 = f2.aa();
        if (!bl) {
            if (bl2) {
                float f7 = this.d.a != 0.0f ? this.d.a : c2.a;
                f3 = f7 - f5 - c3.a;
            } else {
                f3 = 0.0f;
            }
        }
        if (!bl3) {
            if (bl4) {
                float f8 = this.d.b != 0.0f ? this.d.b : c2.b;
                f4 = f8 - f6 - c3.b;
            } else {
                f4 = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.b.i(f3, f4);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public b a(b var1_1, float var2_2) {
        block33 : {
            block32 : {
                var3_3 = var1_1;
                var4_4 = var3_3.f;
                if (var4_4 == null) {
                    return var3_3;
                }
                var4_4.s();
                var5_5 = var4_4.q();
                if (var5_5 == null) return var3_3;
                if (var5_5.size() <= 0) {
                    return var3_3;
                }
                var6_6 = var4_4.j().e();
                var7_7 = var6_6.q();
                var8_8 = var6_6.p();
                var9_9 = var6_6.n();
                var10_10 = var6_6.o();
                var11_11 = var6_6.l();
                var12_12 = var6_6.I();
                var13_13 = var6_6.J();
                var14_14 = var10_10 + var3_3.a;
                var15_15 = var7_7 + var3_3.b;
                var16_16 = var3_3.c - var10_10 - var8_8;
                var17_17 = var11_11 * 2.0f;
                var18_18 = var16_16 - var17_17;
                var19_19 = var3_3.d - var7_7 - var9_9 - var17_17;
                var20_20 = new com.bytedance.sdk.component.adexpress.dynamic.b.i(var14_14, var15_15);
                if (var3_3.g == null) {
                    var3_3.g = new ArrayList();
                }
                var21_21 = var5_5.iterator();
                var22_22 = 0.0f;
                while (var21_21.hasNext()) {
                    var129_23 = (List)var21_21.next();
                    var130_24 = this.b.a(var129_23);
                    if (var130_24 == null) continue;
                    var22_22 += var130_24.b;
                }
                var23_25 = "space-between";
                var24_26 = "space-around";
                if (!(var22_22 < var19_19)) ** GOTO lbl-1000
                if (!TextUtils.equals((CharSequence)var13_13, (CharSequence)"center")) break block32;
                var25_27 = (var19_19 - var22_22) / 2.0f;
                ** GOTO lbl54
            }
            if (!TextUtils.equals((CharSequence)var13_13, (CharSequence)"flex-end")) break block33;
            var25_27 = var19_19 - var22_22;
            ** GOTO lbl54
        }
        if (TextUtils.equals((CharSequence)var13_13, (CharSequence)var24_26)) {
            var26_28 = var25_27 = i.a((float)((var19_19 - var22_22) / (float)(1 + var5_5.size())));
        } else if (TextUtils.equals((CharSequence)var13_13, (CharSequence)var23_25) && var5_5.size() > 1) {
            var26_28 = i.a((float)((var19_19 - var22_22) / (float)(var5_5.size() - 1)));
            var25_27 = 0.0f;
        } else lbl-1000: // 2 sources:
        {
            var25_27 = 0.0f;
lbl54: // 3 sources:
            var26_28 = 0.0f;
        }
        var20_20.b = var25_27 + var20_20.b;
        var27_29 = var2_2;
        var28_30 = 0;
        while (var28_30 < var5_5.size()) {
            block35 : {
                block34 : {
                    var29_31 = (List)var5_5.get(var28_30);
                    var30_32 = var28_30 + 1;
                    var31_33 = var5_5;
                    if (var30_32 >= var3_3.g.size()) {
                        var123_117 = 1 + (var30_32 - var3_3.g.size());
                        var33_35 = var27_29;
                        for (var124_118 = 0; var124_118 < var123_117; ++var124_118) {
                            var125_119 = var123_117;
                            var126_120 = var3_3.g;
                            var127_121 = var26_28;
                            var126_120.add((Object)new ArrayList());
                            var123_117 = var125_119;
                            var26_28 = var127_121;
                        }
                        var32_34 = var26_28;
                    } else {
                        var32_34 = var26_28;
                        var33_35 = var27_29;
                    }
                    var34_36 = var29_31.iterator();
                    var35_37 = 0.0f;
                    do {
                        var36_38 = var34_36.hasNext();
                        var37_39 = var6_6;
                        if (!var36_38) break;
                        var117_111 = (h)var34_36.next();
                        var118_112 = var117_111.j().e();
                        var119_113 = var118_112.A();
                        var120_114 = var34_36;
                        var121_115 = var118_112.V();
                        if (!TextUtils.equals((CharSequence)var119_113, (CharSequence)"flex") && var121_115 != 1 && var121_115 != 2 && (var122_116 = this.b.a(var117_111)) != null) {
                            var35_37 += var122_116.a;
                        }
                        var6_6 = var37_39;
                        var34_36 = var120_114;
                    } while (true);
                    var38_40 = Math.max((float)(var18_18 - var35_37), (float)0.0f);
                    var39_41 = var29_31.iterator();
                    var40_42 = 0.0f;
                    while (var39_41.hasNext()) {
                        var112_106 = (h)var39_41.next();
                        var113_107 = var112_106.j().e();
                        var114_108 = var113_107.V();
                        var115_109 = var39_41;
                        if (var114_108 != 1 && var113_107.V() != 2 && (var116_110 = this.b.a(var112_106)) != null) {
                            var40_42 += var116_110.a;
                        }
                        var39_41 = var115_109;
                    }
                    if (!(var40_42 < var18_18)) ** GOTO lbl-1000
                    if (!TextUtils.equals((CharSequence)var12_12, (CharSequence)"center")) break block34;
                    var41_43 = (var18_18 - var40_42) / 2.0f;
                    ** GOTO lbl122
                }
                if (!TextUtils.equals((CharSequence)var12_12, (CharSequence)"flex-end")) break block35;
                var41_43 = var18_18 - var40_42;
                ** GOTO lbl122
            }
            if (TextUtils.equals((CharSequence)var12_12, (CharSequence)var24_26)) {
                var42_44 = var41_43 = i.a((float)((var18_18 - var40_42) / (float)(1 + var29_31.size())));
            } else if (TextUtils.equals((CharSequence)var12_12, (CharSequence)var23_25) && var29_31.size() > 1) {
                var42_44 = i.a((float)((var18_18 - var40_42) / ((float)var29_31.size() - 1.0f)));
                var41_43 = 0.0f;
            } else lbl-1000: // 2 sources:
            {
                var41_43 = 0.0f;
lbl122: // 3 sources:
                var42_44 = 0.0f;
            }
            var20_20.a = var41_43 + var20_20.a;
            var43_45 = var29_31.iterator();
            var44_46 = 0.0f;
            while (var43_45.hasNext()) {
                var104_98 = (h)var43_45.next();
                var105_99 = var43_45;
                var106_100 = this.b.a(var104_98) != null ? this.b.a((h)var104_98).b : 0.0f;
                var107_101 = var104_98.j().e();
                var108_102 = var106_100;
                var109_103 = var107_101.V();
                var110_104 = var23_25;
                var111_105 = var109_103 != 1 && var107_101.V() != 2 ? var108_102 : 0.0f;
                var44_46 = Math.max((float)var44_46, (float)var111_105);
                var43_45 = var105_99;
                var23_25 = var110_104;
            }
            var45_47 = var23_25;
            var46_48 = var29_31.iterator();
            var27_29 = var33_35;
            while (var46_48.hasNext()) {
                block38 : {
                    block36 : {
                        block37 : {
                            var54_53 = (h)var46_48.next();
                            var55_54 = var46_48;
                            var56_55 = this.b.a(var54_53);
                            var57_56 = var54_53.j();
                            var58_57 = var24_26;
                            var59_58 = var57_56.e();
                            var60_59 = var12_12;
                            var61_60 = var59_58.M();
                            var62_61 = var27_29;
                            var63_62 = var59_58.P();
                            var64_63 = var18_18;
                            var65_64 = var59_58.N();
                            var66_65 = var42_44;
                            var67_66 = var59_58.O();
                            var68_67 = var20_20;
                            var69_68 = var56_55 == null ? 0.0f : var56_55.a;
                            if (var56_55 == null) {
                                var71_70 = var29_31;
                                var70_69 = 0.0f;
                            } else {
                                var70_69 = var56_55.b;
                                var71_70 = var29_31;
                            }
                            var72_71 = var4_4.c();
                            var73_72 = var4_4;
                            var74_73 = TextUtils.equals((CharSequence)var72_71, (CharSequence)"root") != false ? (float)var30_32 : var62_61;
                            var75_74 = var59_58.V();
                            var76_75 = var30_32;
                            if (var75_74 == 1) {
                                var102_96 = var69_68 - var63_62 - var67_66;
                                var103_97 = var70_69 - var61_60 - var65_64;
                                var77_76 = var74_73;
                                var78_77 = var1_1;
                                var79_78 = this.a(var78_77, var59_58, var102_96, var103_97);
                            } else {
                                var77_76 = var74_73;
                                var78_77 = var1_1;
                                var79_78 = var68_67;
                            }
                            var80_79 = var59_58.V();
                            var81_80 = var79_78;
                            if (var80_79 == 2) {
                                var98_92 = this.b.a(this.c);
                                var99_93 = var69_68 - var63_62 - var67_66;
                                var100_94 = var70_69 - var61_60;
                                var82_81 = var38_40;
                                var101_95 = var100_94 - var65_64;
                                var83_82 = var54_53;
                                var84_83 = this.a(var59_58, var98_92, new a.c(var99_93, var101_95));
                            } else {
                                var82_81 = var38_40;
                                var83_82 = var54_53;
                                var84_83 = var81_80;
                            }
                            var85_84 = var37_39.ak();
                            if (!(var44_46 > var70_69) || TextUtils.equals((CharSequence)var85_84, (CharSequence)"flex-start")) break block36;
                            var85_84.hashCode();
                            if (var85_84.equals((Object)"center")) break block37;
                            if (!var85_84.equals((Object)"flex-end")) break block36;
                            var86_85 = var44_46 - var70_69;
                            break block38;
                        }
                        var86_85 = (var44_46 - var70_69) / 2.0f;
                        break block38;
                    }
                    var86_85 = 0.0f;
                }
                var87_86 = new b();
                var87_86.a = var67_66 + var84_83.a;
                var87_86.b = var86_85 + (var61_60 + var84_83.b);
                var87_86.c = var69_68 - var63_62 - var67_66;
                var87_86.d = var70_69 - var61_60 - var65_64;
                var88_87 = new StringBuilder();
                var88_87.append(var78_77.e);
                var88_87.append(".");
                var88_87.append(var83_82.c());
                var87_86.e = var88_87.toString();
                var87_86.h = var78_77;
                var87_86.f = var83_82;
                var87_86.i = var38_40 = var82_81;
                var87_86.j = var92_88 = var71_70;
                var87_86.f.c(var87_86.a);
                var87_86.f.d(var87_86.b);
                var87_86.f.e(var87_86.c);
                var87_86.f.f(var87_86.d);
                var93_89 = var77_76;
                var94_90 = this.a(var87_86, var93_89);
                ((List)var78_77.g.get(var76_75)).add((Object)var94_90);
                if (var59_58.V() != 1) {
                    if (var59_58.V() != 2) {
                        var96_91 = var68_67;
                        var96_91.a += var69_68 + var66_65;
                    } else {
                        var96_91 = var68_67;
                    }
                } else {
                    var96_91 = var68_67;
                }
                var29_31 = var92_88;
                var27_29 = var93_89;
                var20_20 = var96_91;
                var30_32 = var76_75;
                var12_12 = var60_59;
                var24_26 = var58_57;
                var18_18 = var64_63;
                var42_44 = var66_65;
                var4_4 = var73_72;
                var46_48 = var55_54;
            }
            var47_49 = var4_4;
            var48_50 = var20_20;
            var50_51 = var12_12;
            var53_52 = var30_32;
            var48_50.a = var14_14;
            var48_50.b += var44_46 + var32_34;
            var3_3 = var1_1;
            var28_30 = var53_52;
            var12_12 = var50_51;
            var5_5 = var31_33;
            var6_6 = var37_39;
            var26_28 = var32_34;
            var23_25 = var45_47;
            var4_4 = var47_49;
        }
        return var3_3;
    }

    public void a() {
        this.b.a();
    }

    public void a(b b2) {
        if (b2 == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("native parser: type = ");
        stringBuilder.append(b2.f.j().b());
        stringBuilder.append("; width = ");
        stringBuilder.append(b2.c);
        stringBuilder.append("; height = ");
        stringBuilder.append(b2.d);
        stringBuilder.append("; x = ");
        stringBuilder.append(b2.a);
        stringBuilder.append("; y = ");
        stringBuilder.append(b2.b);
        l.b((String)"DynamicCanvas", (String)stringBuilder.toString());
        List list = b2.g;
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            for (List list2 : list) {
                if (list2 == null || list2.size() <= 0) continue;
                Iterator iterator = list2.iterator();
                while (iterator.hasNext()) {
                    this.a((b)iterator.next());
                }
            }
        }
    }

    public void a(h h2, float f2, float f3) {
        b b2;
        if (h2 != null) {
            this.c = h2;
        }
        h h3 = this.c;
        float f4 = h3.h();
        float f5 = h3.i();
        float f6 = TextUtils.equals((CharSequence)h3.j().e().z(), (CharSequence)"fixed") ? f5 : 65536.0f;
        this.b.a();
        this.b.c(h3, f4, f6);
        a.c c2 = this.b.a(h3);
        b b3 = new b();
        b3.a = f2;
        b3.b = f3;
        if (c2 != null) {
            f4 = c2.a;
        }
        b3.c = f4;
        if (c2 != null) {
            f5 = c2.b;
        }
        b3.d = f5;
        b3.e = "root";
        b3.i = 1280.0f;
        b3.f = h3;
        b3.f.c(b3.a);
        b3.f.d(b3.b);
        b3.f.e(b3.c);
        b3.f.f(b3.d);
        this.a = b2 = this.a(b3, 0.0f);
        this.a(b2);
    }

    public void a(a a2) {
        this.d = a2;
    }

    static class a {
        float a;
        float b;
        float c;

        a() {
        }
    }

}

