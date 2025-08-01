/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.c.a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$b
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Set
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class a {
    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static c a(Context var0, XmlPullParser var1_1) throws IOException, XmlPullParserException {
        if (var0 == null) {
            e.a(var1_1);
            return null;
        }
        var2_2 = var0.getResources().getDisplayMetrics();
        var3_3 = var2_2.widthPixels;
        var4_4 = var2_2.heightPixels;
        var5_5 = (int)((float)var3_3 / var2_2.density);
        var6_6 = (int)((float)var4_4 / var2_2.density);
        var7_7 = Float.MIN_VALUE;
        var8_8 = null;
        block16 : do {
            block31 : {
                block32 : {
                    block30 : {
                        if ((var9_9 = var1_1.getEventType()) == (var10_10 = 3)) {
                            if (var1_1.getName().equals((Object)"CompanionAds") != false) return var8_8;
                        }
                        var1_1.next();
                        var12_11 = var1_1.getEventType();
                        var13_12 = 2;
                        if (var12_11 != var13_12 || !(var14_13 = var1_1.getName()).equals((Object)(var15_14 = "Companion"))) break block30;
                        var17_16 = e.b(var1_1.getAttributeValue(e.g, "width"));
                        var18_17 = e.b(var1_1.getAttributeValue(e.g, "height"));
                        if (var17_16 >= 300 && var18_17 >= 250) break block31;
                        var16_15 = var8_8;
                        e.a(var1_1);
                        break block32;
                    }
                    var16_15 = var8_8;
                }
                var8_8 = var16_15;
                continue;
            }
            var19_18 = new e.a();
            do {
                block29 : {
                    block33 : {
                        if (var1_1.getEventType() == var10_10 && var1_1.getName().equals((Object)var15_14)) {
                            if (TextUtils.isEmpty((CharSequence)var19_18.a) || !(var19_18.g >= var7_7)) continue block16;
                            var51_49 = var19_18.b;
                            var52_50 = var19_18.c;
                            var53_51 = var19_18.a;
                            var54_52 = var19_18.e;
                            var55_53 = var19_18.f;
                            var56_54 = var19_18.d;
                            var57_55 = new c(var17_16, var18_17, var51_49, var52_50, var53_51, var54_52, var55_53, var56_54);
                            var58_56 = var19_18.g;
                            var8_8 = var57_55;
                            var7_7 = var58_56;
                            continue block16;
                        }
                        var1_1.next();
                        if (var1_1.getEventType() != var13_12) continue;
                        var21_19 = var1_1.getName();
                        var21_19.hashCode();
                        var23_20 = var21_19.hashCode();
                        var24_21 = var8_8;
                        var25_22 = var15_14;
                        switch (var23_20) {
                            case 1928285401: {
                                if (!var21_19.equals((Object)"HTMLResource")) break;
                                var26_23 = 5;
                                ** break;
                            }
                            case 1877773523: {
                                if (!var21_19.equals((Object)"CompanionClickTracking")) break;
                                var26_23 = 4;
                                ** break;
                            }
                            case 676623548: {
                                if (!var21_19.equals((Object)"StaticResource")) break;
                                var26_23 = 3;
                                ** break;
                            }
                            case 611554000: {
                                if (!var21_19.equals((Object)"TrackingEvents")) break;
                                var26_23 = 2;
                                ** break;
                            }
                            case -348198615: {
                                if (!var21_19.equals((Object)"CompanionClickThrough")) break;
                                var26_23 = 1;
                                ** break;
                            }
                            case -375340334: {
                                if (var21_19.equals((Object)"IFrameResource")) break block33;
                            }
                        }
                        var26_23 = -1;
                        ** break;
                    }
                    var26_23 = 0;
lbl79: // 7 sources:
                    switch (var26_23) {
                        default: {
                            e.a(var1_1);
                            var27_24 = var19_18;
                            var28_25 = var18_17;
                            var29_26 = var17_16;
                            break block29;
                        }
                        case 5: {
                            var43_41 = com.bytedance.sdk.openadsdk.core.g.c.a.a((Context)var0, (int)var17_16, (int)var18_17, (a.b)a.b.a);
                            var44_42 = var43_41.x;
                            var45_43 = var43_41.y;
                            var46_44 = a.b.a;
                            var47_45 = a.a.a;
                            var34_31 = var19_18;
                            var48_46 = var18_17;
                            var42_40 = var17_16;
                            var49_47 = c.a(var5_5, var6_6, var44_42, var45_43, var46_44, var47_45);
                            var50_48 = e.b(var1_1, "HTMLResource");
                            if (TextUtils.isEmpty((CharSequence)var50_48) || var49_47 <= var34_31.g || var49_47 <= var7_7) ** GOTO lbl102
                            var34_31.g = var49_47;
                            var34_31.a(var50_48, a.a.a, a.b.a);
                            var28_25 = var48_46;
                            ** GOTO lbl111
lbl102: // 1 sources:
                            e.a(var1_1, "HTMLResource", 3);
                            var28_25 = var48_46;
                            var29_26 = var42_40;
                            ** GOTO lbl131
                        }
                        case 4: {
                            var34_31 = var19_18;
                            var28_25 = var18_17;
                            var42_40 = var17_16;
                            var34_31.a(e.b(var1_1, "CompanionClickTracking"));
lbl111: // 2 sources:
                            var29_26 = var42_40;
                            ** GOTO lbl-1000
                        }
                        case 3: {
                            var34_31 = var19_18;
                            var28_25 = var18_17;
                            var29_26 = var17_16;
                            var36_32 = var1_1.getAttributeValue(e.g, "creativeType").toLowerCase();
                            var37_33 = com.bytedance.sdk.openadsdk.core.g.c.a.a.contains((Object)var36_32) != false ? a.a.b : a.a.c;
                            var38_34 = var37_33;
                            var39_35 = com.bytedance.sdk.openadsdk.core.g.c.a.a((Context)var0, (int)var29_26, (int)var28_25, (a.b)a.b.b);
                            var40_36 = c.a(var5_5, var6_6, var39_35.x, var39_35.y, a.b.b, var38_34);
                            if (!com.bytedance.sdk.openadsdk.core.g.c.a.a.contains((Object)var36_32) && !com.bytedance.sdk.openadsdk.core.g.c.a.b.contains((Object)var36_32)) {
                                var41_38 = null;
                            } else {
                                var41_39 = e.b(var1_1, "StaticResource");
                            }
                            if (var40_36 < var34_31.g || var40_36 <= var7_7 || TextUtils.isEmpty((CharSequence)var41_37)) ** GOTO lbl130
                            var34_31.g = var40_36;
                            var34_31.a((String)var41_37, var38_34, a.b.b);
                            ** GOTO lbl-1000
lbl130: // 1 sources:
                            e.a(var1_1, "StaticResource", 3);
lbl131: // 2 sources:
                            var27_24 = var34_31;
                            break block29;
                        }
                        case 2: {
                            var34_31 = var19_18;
                            var28_25 = var18_17;
                            var29_26 = var17_16;
                            do {
                                if (var1_1.next() != 3 || !var1_1.getName().equals((Object)"TrackingEvents")) {
                                    if (var1_1.getEventType() != 2) {
                                        continue;
                                    }
                                } else lbl-1000: // 3 sources:
                                {
                                    var27_24 = var34_31;
                                    break block29;
                                }
                                if (!var1_1.getName().equals((Object)"Tracking")) continue;
                                var34_31.b(e.b(var1_1, "Tracking"));
                            } while (true);
                        }
                        case 1: {
                            var33_30 = var19_18;
                            var28_25 = var18_17;
                            var29_26 = var17_16;
                            var33_30.d = e.b(var1_1, "CompanionClickThrough");
                            var27_24 = var33_30;
                            break block29;
                        }
                        case 0: 
                    }
                    var27_24 = var19_18;
                    var28_25 = var18_17;
                    var29_26 = var17_16;
                    var30_27 = com.bytedance.sdk.openadsdk.core.g.c.a.a((Context)var0, (int)var29_26, (int)var28_25, (a.b)a.b.a);
                    var31_28 = c.a(var5_5, var6_6, var30_27.x, var30_27.y, a.b.c, a.a.a);
                    var32_29 = e.b(var1_1, "IFrameResource");
                    if (!(TextUtils.isEmpty((CharSequence)var32_29) || var31_28 <= var27_24.g || var31_28 <= var7_7)) {
                        var27_24.g = var31_28;
                        var27_24.a(var32_29, a.a.a, a.b.c);
                    } else {
                        e.a(var1_1, "IFrameResource", 3);
                    }
                }
                var17_16 = var29_26;
                var18_17 = var28_25;
                var19_18 = var27_24;
                var8_8 = var24_21;
                var15_14 = var25_22;
                var10_10 = 3;
                var13_12 = 2;
            } while (true);
            break;
        } while (true);
    }
}

