/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.b.a
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$b
 *  com.bytedance.sdk.openadsdk.core.g.c.d
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Set
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a;
import com.bytedance.sdk.openadsdk.core.g.a.a.e;
import com.bytedance.sdk.openadsdk.core.g.b;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.bytedance.sdk.openadsdk.core.g.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class c {
    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static b a(XmlPullParser var0) throws XmlPullParserException, IOException {
        var1_1 = null;
        block14 : do {
            block29 : {
                block30 : {
                    block28 : {
                        if ((var2_2 = var0.getEventType()) == (var3_3 = 3)) {
                            if (var0.getName().equals((Object)"Icons") != false) return var1_1;
                        }
                        var0.next();
                        var5_4 = var0.getEventType();
                        var6_5 = 2;
                        if (var5_4 != var6_5 || !var0.getName().equals((Object)"Icon")) break block28;
                        var8_7 = e.b(var0.getAttributeValue(e.g, "width"));
                        var9_8 = e.b(var0.getAttributeValue(e.g, "height"));
                        if (var8_7 > 0 && var8_7 <= 300 && var9_8 > 0 && var9_8 <= 300) break block29;
                        var7_6 = var1_1;
                        e.a(var0);
                        break block30;
                    }
                    var7_6 = var1_1;
                }
                var1_1 = var7_6;
                continue;
            }
            var10_9 = com.bytedance.sdk.openadsdk.core.g.b.a.a((String)var0.getAttributeValue(e.g, "offset"));
            var11_10 = com.bytedance.sdk.openadsdk.core.g.b.a.a((String)var0.getAttributeValue(e.g, "duration"));
            var12_11 = new ArrayList();
            var13_12 = new ArrayList();
            var14_13 = null;
            var15_14 = null;
            do {
                block32 : {
                    block33 : {
                        block31 : {
                            if (var0.next() == var3_3 && var0.getName().equals((Object)"Icon")) {
                                if (var14_13 == null || var1_1 != null && !TextUtils.isEmpty((CharSequence)var1_1.f())) continue block14;
                                var31_28 = var10_9;
                                var33_29 = var11_10;
                                var35_30 = var14_13.b;
                                var36_31 = var14_13.c;
                                var37_32 = var14_13.a;
                                var38_33 = var1_1;
                                var39_34 = var13_12;
                                super(var8_7, var9_8, var31_28, var33_29, var35_30, var36_31, var37_32, (List<com.bytedance.sdk.openadsdk.core.g.b.c>)var12_11, (List<com.bytedance.sdk.openadsdk.core.g.b.c>)var39_34, var15_14);
                                e.a(var0, "Icons", 3);
                                continue block14;
                            }
                            var16_15 = var13_12;
                            var17_16 = var12_11;
                            if (var0.getEventType() != var6_5) {
                                var12_11 = var17_16;
                                var13_12 = var16_15;
                                var3_3 = 3;
                                continue;
                            }
                            var18_17 = var0.getName();
                            var18_17.hashCode();
                            var20_18 = var18_17.hashCode();
                            var21_19 = var1_1;
                            switch (var20_18) {
                                case 1928285401: {
                                    if (!var18_17.equals((Object)"HTMLResource")) break;
                                    var22_20 = 4;
                                    ** break;
                                }
                                case 1030746596: {
                                    if (!var18_17.equals((Object)"IconClicks")) break;
                                    var22_20 = 3;
                                    ** break;
                                }
                                case 676623548: {
                                    if (!var18_17.equals((Object)"StaticResource")) break;
                                    var22_20 = 2;
                                    ** break;
                                }
                                case -375340334: {
                                    if (!var18_17.equals((Object)"IFrameResource")) break;
                                    var22_20 = 1;
                                    ** break;
                                }
                                case -1044238411: {
                                    if (var18_17.equals((Object)"IconViewTracking")) break block31;
                                }
                            }
                            var22_20 = -1;
                            ** break;
                        }
                        var22_20 = 0;
lbl74: // 6 sources:
                        switch (var22_20) {
                            default: {
                                e.a(var0);
                                ** GOTO lbl83
                            }
                            case 4: {
                                if (var14_13 != null && var14_13.c != a.b.c) {
                                    e.a(var0);
                                } else {
                                    var14_13 = new e.a(e.b(var0, "HTMLResource"), a.a.a, a.b.a);
                                }
lbl83: // 3 sources:
                                var24_22 = var16_15;
                                break block32;
                            }
                            case 3: {
                                break block33;
                            }
                            case 2: {
                                var27_23 = var0.getAttributeValue(e.g, "creativeType").toLowerCase();
                                if (!com.bytedance.sdk.openadsdk.core.g.c.a.a.contains((Object)var27_23) && !com.bytedance.sdk.openadsdk.core.g.c.a.b.contains((Object)var27_23)) {
                                    var28_25 = null;
                                } else {
                                    var28_26 = e.b(var0, "StaticResource");
                                }
                                var29_27 = com.bytedance.sdk.openadsdk.core.g.c.a.a.contains((Object)var27_23) != false ? a.a.b : a.a.c;
                                var14_13 = new e.a((String)var28_24, var29_27, a.b.b);
                                ** GOTO lbl101
                            }
                            case 1: {
                                if (var14_13 != null) {
                                    e.a(var0);
                                } else {
                                    var14_13 = new e.a(e.b(var0, "IFrameResource"), a.a.a, a.b.c);
                                }
lbl101: // 3 sources:
                                var24_22 = var16_15;
                                break block32;
                            }
                            case 0: 
                        }
                        var23_21 = new c.a(e.b(var0, "IconViewTracking")).a();
                        var24_22 = var16_15;
                        var24_22.add((Object)var23_21);
                        break block32;
                    }
                    do {
                        if (var0.next() == 3 && var0.getName().equals((Object)"IconClicks")) {
                            var24_22 = var16_15;
                            break;
                        }
                        if (var0.getEventType() != 2) continue;
                        if (var0.getName().equals((Object)"IconClickThrough")) {
                            var15_14 = e.b(var0, "IconClickThrough");
                            continue;
                        }
                        if (!var0.getName().equals((Object)"IconClickTracking")) continue;
                        var17_16.add((Object)new c.a(e.b(var0, "IconClickTracking")).a());
                    } while (true);
                }
                var13_12 = var24_22;
                var12_11 = var17_16;
                var1_1 = var21_19;
                var3_3 = 3;
                var6_5 = 2;
            } while (true);
            break;
        } while (true);
    }

    private static String a(XmlPullParser xmlPullParser, int n2, double d2, a a2) throws IOException, XmlPullParserException {
        int n3 = Integer.MIN_VALUE;
        String string = null;
        double d3 = Double.NEGATIVE_INFINITY;
        int n4 = Integer.MIN_VALUE;
        do {
            double d4;
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals((Object)"MediaFiles")) {
                if (!TextUtils.isEmpty(string)) {
                    a2.d(string);
                    a2.a(n3);
                    a2.b(n4);
                }
                return string;
            }
            if (xmlPullParser.getEventType() != 2 || !xmlPullParser.getName().equals((Object)"MediaFile")) continue;
            String string2 = xmlPullParser.getAttributeValue(e.g, "type");
            int n5 = e.b(xmlPullParser.getAttributeValue(e.g, "width"));
            int n6 = e.b(xmlPullParser.getAttributeValue(e.g, "height"));
            int n7 = e.b(xmlPullParser.getAttributeValue(e.g, "bitrate"));
            String string3 = e.b(xmlPullParser, "MediaFile");
            if (n5 <= 0 || n6 <= 0 || !com.bytedance.sdk.openadsdk.core.g.c.d.a.contains((Object)string2) || TextUtils.isEmpty((CharSequence)string3) || !((d4 = com.bytedance.sdk.openadsdk.core.g.c.d.a((int)n2, (double)d2, (int)n5, (int)n6, (int)n7, (String)string2)) > d3)) continue;
            string = string3;
            n3 = n5;
            d3 = d4;
            n4 = n6;
        } while (true);
    }

    private static void a(XmlPullParser xmlPullParser, a a2) throws IOException, XmlPullParserException {
        while (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals((Object)"VideoClicks")) {
            if (xmlPullParser.getEventType() != 2) continue;
            String string = xmlPullParser.getName();
            string.hashCode();
            if (!string.equals((Object)"ClickThrough")) {
                if (!string.equals((Object)"ClickTracking")) {
                    e.a(xmlPullParser);
                    continue;
                }
                a2.a().g(e.a(xmlPullParser, "ClickTracking"));
                continue;
            }
            a2.c(e.b(xmlPullParser, "ClickThrough"));
        }
        return;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static void a(XmlPullParser var0, a var1_1, int var2_2, double var3_3) throws IOException, XmlPullParserException {
        var5_4 = false;
        block14 : do {
            block18 : {
                block19 : {
                    if ((var6_5 = var0.next()) == (var7_6 = 3)) {
                        if (var0.getName().equals((Object)"Linear") != false) return;
                    }
                    if (var0.getEventType() != 2) continue;
                    if (var5_4 && TextUtils.isEmpty((CharSequence)var1_1.g())) {
                        e.a(var0);
                    }
                    var8_7 = var0.getName();
                    var8_7.hashCode();
                    switch (var8_7.hashCode()) {
                        case 611554000: {
                            if (!var8_7.equals((Object)"TrackingEvents")) break;
                            var7_6 = 4;
                            ** break;
                        }
                        case 70476538: {
                            if (!var8_7.equals((Object)"Icons")) {
                                break;
                            }
                            break block18;
                        }
                        case -385055469: {
                            if (!var8_7.equals((Object)"MediaFiles")) break;
                            var7_6 = 2;
                            ** break;
                        }
                        case -1927368268: {
                            if (!var8_7.equals((Object)"Duration")) break;
                            var7_6 = 1;
                            ** break;
                        }
                        case -2049897434: {
                            if (var8_7.equals((Object)"VideoClicks")) break block19;
                        }
                    }
                    var7_6 = -1;
                    ** break;
                }
                var7_6 = 0;
            }
            switch (var7_6) {
                default: {
                    e.a(var0);
                    continue block14;
                }
                case 4: {
                    c.a(var0, var1_1.a());
                    continue block14;
                }
                case 3: {
                    var11_8 = c.a(var0);
                    if (var11_8 == null || var1_1.b() != null) continue block14;
                    var1_1.a(var11_8);
                    continue block14;
                }
                case 2: {
                    c.a(var0, var2_2, var3_3, var1_1);
                    var5_4 = true;
                    continue block14;
                }
                case 1: {
                    var1_1.a(c.b(var0));
                    continue block14;
                }
                case 0: 
            }
            c.a(var0, var1_1);
        } while (true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static void a(XmlPullParser var0, d var1_1) throws IOException, XmlPullParserException {
        block27 : do {
            block32 : {
                block33 : {
                    block34 : {
                        if ((var2_2 = var0.next()) == (var3_3 = 3)) {
                            if (var0.getName().equals((Object)"TrackingEvents") != false) return;
                        }
                        if (var0.getEventType() != 2) continue;
                        if (!"Tracking".equals((Object)var0.getName())) break block32;
                        var5_4 = var0.getAttributeValue(e.g, "event");
                        if (TextUtils.isEmpty((CharSequence)var5_4)) {
                            e.a(var0, "Tracking", var3_3);
                            continue;
                        }
                        var5_4.hashCode();
                        switch (var5_4.hashCode()) {
                            case 1778167540: {
                                if (!var5_4.equals((Object)"creativeView")) break;
                                var3_3 = 11;
                                ** break;
                            }
                            case 560220243: {
                                if (!var5_4.equals((Object)"firstQuartile")) break;
                                var3_3 = 10;
                                ** break;
                            }
                            case 109757538: {
                                if (!var5_4.equals((Object)"start")) break;
                                var3_3 = 9;
                                ** break;
                            }
                            case 106440182: {
                                if (!var5_4.equals((Object)"pause")) break;
                                var3_3 = 8;
                                ** break;
                            }
                            case 94756344: {
                                if (!var5_4.equals((Object)"close")) break;
                                var3_3 = 7;
                                ** break;
                            }
                            case 3532159: {
                                if (!var5_4.equals((Object)"skip")) break;
                                var3_3 = 6;
                                ** break;
                            }
                            case 3363353: {
                                if (!var5_4.equals((Object)"mute")) break;
                                var3_3 = 5;
                                ** break;
                            }
                            case -599445191: {
                                if (!var5_4.equals((Object)"complete")) break;
                                var3_3 = 4;
                                ** break;
                            }
                            case -840405966: {
                                if (!var5_4.equals((Object)"unmute")) {
                                    break;
                                }
                                break block33;
                            }
                            case -934426579: {
                                if (!var5_4.equals((Object)"resume")) break;
                                var3_3 = 2;
                                ** break;
                            }
                            case -1337830390: {
                                if (!var5_4.equals((Object)"thirdQuartile")) break;
                                var3_3 = 1;
                                ** break;
                            }
                            case -1638835128: {
                                if (var5_4.equals((Object)"midpoint")) break block34;
                            }
                        }
                        var3_3 = -1;
                        ** break;
                    }
                    var3_3 = 0;
                }
                switch (var3_3) {
                    default: {
                        continue block27;
                    }
                    case 10: {
                        var1_1.a(e.b(var0, "Tracking"), 0.25f);
                        continue block27;
                    }
                    case 9: 
                    case 11: {
                        var1_1.a(e.b(var0, "Tracking"), 0L);
                        continue block27;
                    }
                    case 8: {
                        var1_1.b(c.c(var0));
                        continue block27;
                    }
                    case 7: {
                        var1_1.e(c.c(var0));
                        continue block27;
                    }
                    case 6: {
                        var1_1.f(c.c(var0));
                        continue block27;
                    }
                    case 5: {
                        var1_1.k(c.c(var0));
                        continue block27;
                    }
                    case 4: {
                        var1_1.d(c.c(var0));
                        continue block27;
                    }
                    case 3: {
                        var1_1.l(c.c(var0));
                        continue block27;
                    }
                    case 2: {
                        var1_1.c(c.c(var0));
                        continue block27;
                    }
                    case 1: {
                        var1_1.a(e.b(var0, "Tracking"), 0.75f);
                        continue block27;
                    }
                    case 0: 
                }
                var1_1.a(e.b(var0, "Tracking"), 0.5f);
                continue;
            }
            if (var0.getEventType() == 4) {
                var0.nextTag();
                continue;
            }
            e.a(var0);
        } while (true);
    }

    /*
     * Exception decompiling
     */
    public static double b(XmlPullParser var0) throws IOException, XmlPullParserException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41.1 : DCONST_0 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private static List<com.bytedance.sdk.openadsdk.core.g.b.c> c(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        return e.a(xmlPullParser, "Tracking");
    }
}

