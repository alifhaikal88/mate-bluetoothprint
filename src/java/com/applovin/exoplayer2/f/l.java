/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodecInfo
 *  android.media.MediaCodecInfo$CodecCapabilities
 *  android.media.MediaCodecInfo$CodecProfileLevel
 *  android.media.MediaCodecList
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.applovin.exoplayer2.common.base.Ascii
 *  com.applovin.exoplayer2.f.l$
 *  com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda2
 *  com.applovin.exoplayer2.f.l$$ExternalSyntheticLambda3
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.m.b
 *  com.applovin.exoplayer2.v
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.List
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.l$;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class l {
    private static final Pattern a = Pattern.compile((String)"^\\D?(\\d+)$");
    private static final HashMap<a, List<i>> b = new HashMap();
    private static int c = -1;

    public static /* synthetic */ int $r8$lambda$-pbCzwY13BomNDzTFMzIZWgX7a4(v v2, i i2) {
        return l.a(v2, i2);
    }

    public static /* synthetic */ int $r8$lambda$XgPGeOcl0wKtfTV3PyqwexXN_QE(i i2) {
        return l.b(i2);
    }

    public static /* synthetic */ int $r8$lambda$fe_Su_TVyvUdCLVK6FSH4dvaoFw(f f2, Object object, Object object2) {
        return l.a(f2, object, object2);
    }

    public static /* synthetic */ int $r8$lambda$ynuLBuChxutfVuZwnzAkX6oWMuU(i i2) {
        return l.a(i2);
    }

    private static int a(int n2) {
        if (n2 != 1 && n2 != 2) {
            switch (n2) {
                default: {
                    return -1;
                }
                case 131072: 
                case 262144: 
                case 524288: {
                    return 35651584;
                }
                case 32768: 
                case 65536: {
                    return 9437184;
                }
                case 16384: {
                    return 5652480;
                }
                case 8192: {
                    return 2228224;
                }
                case 2048: 
                case 4096: {
                    return 2097152;
                }
                case 1024: {
                    return 1310720;
                }
                case 512: {
                    return 921600;
                }
                case 128: 
                case 256: {
                    return 414720;
                }
                case 64: {
                    return 202752;
                }
                case 8: 
                case 16: 
                case 32: 
            }
            return 101376;
        }
        return 25344;
    }

    private static /* synthetic */ int a(i i2) {
        return (int)i2.a.startsWith("OMX.google");
    }

    private static /* synthetic */ int a(f f2, Object object, Object object2) {
        return f2.getScore(object2) - f2.getScore(object);
    }

    private static /* synthetic */ int a(v v2, i i2) {
        try {
            int n2 = i2.a(v2);
            return n2;
        }
        catch (b b2) {
            return -1;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static Pair<Integer, Integer> a(v var0) {
        block18 : {
            if (var0.i == null) {
                return null;
            }
            var1_1 = var0.i.split("\\.");
            if ("video/dolby-vision".equals((Object)var0.l)) {
                return l.a(var0.i, var1_1);
            }
            var2_2 = var1_1[0];
            var2_2.hashCode();
            switch (var2_2.hashCode()) {
                case 3624515: {
                    if (!var2_2.equals((Object)"vp09")) break;
                    var5_3 = 6;
                    ** break;
                }
                case 3356560: {
                    if (!var2_2.equals((Object)"mp4a")) break;
                    var5_3 = 5;
                    ** break;
                }
                case 3214780: {
                    if (!var2_2.equals((Object)"hvc1")) break;
                    var5_3 = 4;
                    ** break;
                }
                case 3199032: {
                    if (!var2_2.equals((Object)"hev1")) break;
                    var5_3 = 3;
                    ** break;
                }
                case 3006244: {
                    if (!var2_2.equals((Object)"avc2")) break;
                    var5_3 = 2;
                    ** break;
                }
                case 3006243: {
                    if (!var2_2.equals((Object)"avc1")) break;
                    var5_3 = 1;
                    ** break;
                }
                case 3004662: {
                    var4_4 = var2_2.equals((Object)"av01");
                    var5_3 = 0;
                    if (var4_4) break block18;
                }
            }
            var5_3 = -1;
            ** break;
        }
        switch (var5_3) {
            default: {
                return null;
            }
            case 6: {
                return l.d(var0.i, var1_1);
            }
            case 5: {
                return l.e(var0.i, var1_1);
            }
            case 3: 
            case 4: {
                return l.b(var0.i, var1_1);
            }
            case 1: 
            case 2: {
                return l.c(var0.i, var1_1);
            }
            case 0: 
        }
        return l.a(var0.i, var1_1, var0.x);
    }

    private static Pair<Integer, Integer> a(String string2, String[] arrstring) {
        if (arrstring.length < 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring malformed Dolby Vision codec string: ");
            stringBuilder.append(string2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        Matcher matcher = a.matcher((CharSequence)arrstring[1]);
        if (!matcher.matches()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring malformed Dolby Vision codec string: ");
            stringBuilder.append(string2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        String string3 = matcher.group(1);
        Integer n2 = l.b(string3);
        if (n2 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown Dolby Vision profile string: ");
            stringBuilder.append(string3);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        String string4 = arrstring[2];
        Integer n3 = l.c(string4);
        if (n3 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown Dolby Vision level string: ");
            stringBuilder.append(string4);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        return new Pair((Object)n2, (Object)n3);
    }

    private static Pair<Integer, Integer> a(String string2, String[] arrstring, com.applovin.exoplayer2.m.b b2) {
        int n2;
        int n3;
        int n4;
        int n5;
        block6 : {
            int n6;
            if (arrstring.length < 4) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring malformed AV1 codec string: ");
                stringBuilder.append(string2);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                return null;
            }
            n4 = 1;
            try {
                n6 = Integer.parseInt((String)arrstring[n4]);
                n5 = Integer.parseInt((String)arrstring[2].substring(0, 2));
                n2 = Integer.parseInt((String)arrstring[3]);
                if (n6 == 0) break block6;
            }
            catch (NumberFormatException numberFormatException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ignoring malformed AV1 codec string: ");
                stringBuilder.append(string2);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown AV1 profile: ");
            stringBuilder.append(n6);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        if (n2 != 8 && n2 != 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown AV1 bit depth: ");
            stringBuilder.append(n2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        if (n2 != 8) {
            n4 = b2 != null && (b2.d != null || b2.c == 7 || b2.c == 6) ? 4096 : 2;
        }
        if ((n3 = l.f(n5)) == -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown AV1 level: ");
            stringBuilder.append(n5);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        return new Pair((Object)n4, (Object)n3);
    }

    public static i a() throws b {
        return l.a("audio/raw", false, false);
    }

    public static i a(String string2, boolean bl, boolean bl2) throws b {
        List<i> list = l.b(string2, bl, bl2);
        if (list.isEmpty()) {
            return null;
        }
        return (i)list.get(0);
    }

    private static Integer a(String string2) {
        if (string2 == null) {
            return null;
        }
        string2.hashCode();
        int n2 = -1;
        switch (string2.hashCode()) {
            default: {
                break;
            }
            case 2312995: {
                if (!string2.equals((Object)"L186")) break;
                n2 = 25;
                break;
            }
            case 2312992: {
                if (!string2.equals((Object)"L183")) break;
                n2 = 24;
                break;
            }
            case 2312989: {
                if (!string2.equals((Object)"L180")) break;
                n2 = 23;
                break;
            }
            case 2312902: {
                if (!string2.equals((Object)"L156")) break;
                n2 = 22;
                break;
            }
            case 2312899: {
                if (!string2.equals((Object)"L153")) break;
                n2 = 21;
                break;
            }
            case 2312896: {
                if (!string2.equals((Object)"L150")) break;
                n2 = 20;
                break;
            }
            case 2312806: {
                if (!string2.equals((Object)"L123")) break;
                n2 = 19;
                break;
            }
            case 2312803: {
                if (!string2.equals((Object)"L120")) break;
                n2 = 18;
                break;
            }
            case 2193831: {
                if (!string2.equals((Object)"H186")) break;
                n2 = 17;
                break;
            }
            case 2193828: {
                if (!string2.equals((Object)"H183")) break;
                n2 = 16;
                break;
            }
            case 2193825: {
                if (!string2.equals((Object)"H180")) break;
                n2 = 15;
                break;
            }
            case 2193738: {
                if (!string2.equals((Object)"H156")) break;
                n2 = 14;
                break;
            }
            case 2193735: {
                if (!string2.equals((Object)"H153")) break;
                n2 = 13;
                break;
            }
            case 2193732: {
                if (!string2.equals((Object)"H150")) break;
                n2 = 12;
                break;
            }
            case 2193642: {
                if (!string2.equals((Object)"H123")) break;
                n2 = 11;
                break;
            }
            case 2193639: {
                if (!string2.equals((Object)"H120")) break;
                n2 = 10;
                break;
            }
            case 74854: {
                if (!string2.equals((Object)"L93")) break;
                n2 = 9;
                break;
            }
            case 74851: {
                if (!string2.equals((Object)"L90")) break;
                n2 = 8;
                break;
            }
            case 74761: {
                if (!string2.equals((Object)"L63")) break;
                n2 = 7;
                break;
            }
            case 74758: {
                if (!string2.equals((Object)"L60")) break;
                n2 = 6;
                break;
            }
            case 74665: {
                if (!string2.equals((Object)"L30")) break;
                n2 = 5;
                break;
            }
            case 71010: {
                if (!string2.equals((Object)"H93")) break;
                n2 = 4;
                break;
            }
            case 71007: {
                if (!string2.equals((Object)"H90")) break;
                n2 = 3;
                break;
            }
            case 70917: {
                if (!string2.equals((Object)"H63")) break;
                n2 = 2;
                break;
            }
            case 70914: {
                if (!string2.equals((Object)"H60")) break;
                n2 = 1;
                break;
            }
            case 70821: {
                if (!string2.equals((Object)"H30")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                return null;
            }
            case 25: {
                return 16777216;
            }
            case 24: {
                return 4194304;
            }
            case 23: {
                return 1048576;
            }
            case 22: {
                return 262144;
            }
            case 21: {
                return 65536;
            }
            case 20: {
                return 16384;
            }
            case 19: {
                return 4096;
            }
            case 18: {
                return 1024;
            }
            case 17: {
                return 33554432;
            }
            case 16: {
                return 8388608;
            }
            case 15: {
                return 2097152;
            }
            case 14: {
                return 524288;
            }
            case 13: {
                return 131072;
            }
            case 12: {
                return 32768;
            }
            case 11: {
                return 8192;
            }
            case 10: {
                return 2048;
            }
            case 9: {
                return 256;
            }
            case 8: {
                return 64;
            }
            case 7: {
                return 16;
            }
            case 6: {
                return 4;
            }
            case 5: {
                return 1;
            }
            case 4: {
                return 512;
            }
            case 3: {
                return 128;
            }
            case 2: {
                return 32;
            }
            case 1: {
                return 8;
            }
            case 0: 
        }
        return 2;
    }

    private static String a(MediaCodecInfo mediaCodecInfo, String string2, String string3) {
        for (String string4 : mediaCodecInfo.getSupportedTypes()) {
            if (!string4.equalsIgnoreCase(string3)) continue;
            return string4;
        }
        if (string3.equals((Object)"video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals((Object)string2)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals((Object)string2) || "OMX.realtek.video.decoder.tunneled".equals((Object)string2)) {
                return "video/dv_hevc";
            }
        } else {
            if (string3.equals((Object)"audio/alac") && "OMX.lge.alac.decoder".equals((Object)string2)) {
                return "audio/x-lg-alac";
            }
            if (string3.equals((Object)"audio/flac") && "OMX.lge.flac.decoder".equals((Object)string2)) {
                return "audio/x-lg-flac";
            }
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static ArrayList<i> a(a var0, c var1_1) throws b {
        var2_2 = var0;
        var3_3 = new ArrayList();
        var6_4 = var2_2.a;
        var7_5 = var1_1.a();
        var8_6 = var1_1.b();
        var9_7 = 0;
        while (var9_7 < var7_5) {
            block29 : {
                block25 : {
                    block30 : {
                        block28 : {
                            block27 : {
                                block26 : {
                                    var10_8 = var1_1.a(var9_7);
                                    if (l.a(var10_8) || !l.a(var10_8, var14_12 = var10_8.getName(), var8_6, var6_4) || (var15_13 = l.a(var10_8, var14_12, var6_4)) == null) break block25;
                                    var30_24 = var10_8.getCapabilitiesForType(var15_13);
                                    var31_25 = var1_1.a("tunneled-playback", var15_13, var30_24);
                                    var32_26 = var1_1.b("tunneled-playback", var15_13, var30_24);
                                    if (!var2_2.c && var32_26) break block25;
                                    if (var2_2.c && !var31_25) break block25;
                                    var33_27 = var1_1.a("secure-playback", var15_13, var30_24);
                                    var34_28 = var1_1.b("secure-playback", var15_13, var30_24);
                                    if (!var2_2.b && var34_28) break block25;
                                    if (var2_2.b && !var33_27) break block25;
                                    var35_29 = l.c(var10_8);
                                    var36_30 = l.e(var10_8);
                                    var37_31 = l.g(var10_8);
                                    if (!var8_6) break block26;
                                    var38_32 = var2_2.b;
                                    if (var38_32 == var33_27) break block27;
                                }
                                if (!var8_6) {
                                    var48_38 = var2_2.b;
                                    if (var48_38) break block28;
                                }
                                break block28;
                            }
                            var17_20 = var15_13;
                            var39_33 = var14_12;
                            var11_9 = var9_7;
                            var12_10 = var8_6;
                            var13_11 = var7_5;
                            var3_3.add((Object)i.a(var14_12, var6_4, var15_13, var30_24, var35_29, var36_30, var37_31, false, false));
                            break block29;
                        }
                        var17_20 = var15_13;
                        var39_33 = var14_12;
                        var11_9 = var9_7;
                        var12_10 = var8_6;
                        var13_11 = var7_5;
                        if (var12_10 || !var33_27) break block29;
                        var41_34 = new StringBuilder();
                        var42_35 = var39_33;
                        var41_34.append(var42_35);
                        var41_34.append(".secure");
                        var45_36 = var41_34.toString();
                        var46_37 = var17_20;
                        var18_21 = var42_35;
                        try {
                            var3_3.add((Object)i.a(var45_36, var6_4, var46_37, var30_24, var35_29, var36_30, var37_31, false, true));
                            return var3_3;
                        }
                        catch (Exception var16_15) {}
                        break block30;
                        catch (Exception var16_16) {
                            var18_21 = var42_35;
                        }
                        break block30;
                        catch (Exception var16_17) {
                            var17_20 = var15_13;
                            var18_21 = var14_12;
                            var11_9 = var9_7;
                            var12_10 = var8_6;
                            var13_11 = var7_5;
                        }
                    }
lbl79: // 3 sources:
                    do {
                        var19_22 = ai.a;
                        if (var19_22 > 23) ** GOTO lbl94
                        break;
                    } while (true);
                    catch (Exception var4_40) {
                        var5_41 = new b(var4_40);
                        throw var5_41;
                    }
                    {
                        if (!var3_3.isEmpty()) {
                            var26_23 = new StringBuilder();
                            var26_23.append("Skipping codec ");
                            var26_23.append(var18_21);
                            var26_23.append(" (failed to query capabilities)");
                            q.d((String)"MediaCodecUtil", (String)var26_23.toString());
                            break block29;
                        }
lbl94: // 3 sources:
                        var20_39 = new StringBuilder();
                        var20_39.append("Failed to query codec ");
                        var20_39.append(var18_21);
                        var20_39.append(" (");
                        var20_39.append(var17_20);
                        var20_39.append(")");
                        q.d((String)"MediaCodecUtil", (String)var20_39.toString());
                        throw var16_14;
                    }
                }
                var11_9 = var9_7;
                var12_10 = var8_6;
                var13_11 = var7_5;
                break block29;
                catch (Exception var16_18) {
                    var18_21 = var39_33;
                }
                ** GOTO lbl79
                catch (Exception var16_19) {
                    var17_20 = var15_13;
                    var11_9 = var9_7;
                    var12_10 = var8_6;
                    var13_11 = var7_5;
                    var18_21 = var14_12;
                    ** continue;
                }
            }
            var9_7 = var11_9 + 1;
            var2_2 = var0;
            var7_5 = var13_11;
            var8_6 = var12_10;
        }
        return var3_3;
    }

    public static List<i> a(List<i> list, v v2) {
        ArrayList arrayList = new ArrayList(list);
        l.a(arrayList, new $ExternalSyntheticLambda0(v2));
        return arrayList;
    }

    private static void a(String string2, List<i> list) {
        String string3;
        if ("audio/raw".equals((Object)string2)) {
            if (ai.a < 26 && ai.b.equals((Object)"R9") && list.size() == 1 && ((i)list.get((int)0)).a.equals((Object)"OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add((Object)i.a("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            l.a(list, $ExternalSyntheticLambda1.INSTANCE);
        }
        if (ai.a < 21 && list.size() > 1 && ("OMX.SEC.mp3.dec".equals((Object)(string3 = ((i)list.get((int)0)).a)) || "OMX.SEC.MP3.Decoder".equals((Object)string3) || "OMX.brcm.audio.mp3.decoder".equals((Object)string3))) {
            l.a(list, $ExternalSyntheticLambda2.INSTANCE);
        }
        if (ai.a < 32 && list.size() > 1 && "OMX.qti.audio.decoder.flac".equals((Object)((i)list.get((int)0)).a)) {
            list.add((Object)((i)list.remove(0)));
        }
    }

    private static <T> void a(List<T> list, f<T> f2) {
        Collections.sort(list, (Comparator)new $ExternalSyntheticLambda3(f2));
    }

    private static boolean a(MediaCodecInfo mediaCodecInfo) {
        return ai.a >= 29 && l.b(mediaCodecInfo);
    }

    private static boolean a(MediaCodecInfo mediaCodecInfo, String string2, boolean bl, String string3) {
        if (!mediaCodecInfo.isEncoder()) {
            if (!bl && string2.endsWith(".secure")) {
                return false;
            }
            if (ai.a < 21 && ("CIPAACDecoder".equals((Object)string2) || "CIPMP3Decoder".equals((Object)string2) || "CIPVorbisDecoder".equals((Object)string2) || "CIPAMRNBDecoder".equals((Object)string2) || "AACDecoder".equals((Object)string2) || "MP3Decoder".equals((Object)string2))) {
                return false;
            }
            if (ai.a < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals((Object)string2) && ("a70".equals((Object)ai.b) || "Xiaomi".equals((Object)ai.c) && ai.b.startsWith("HM"))) {
                return false;
            }
            if (ai.a == 16 && "OMX.qcom.audio.decoder.mp3".equals((Object)string2) && ("dlxu".equals((Object)ai.b) || "protou".equals((Object)ai.b) || "ville".equals((Object)ai.b) || "villeplus".equals((Object)ai.b) || "villec2".equals((Object)ai.b) || ai.b.startsWith("gee") || "C6602".equals((Object)ai.b) || "C6603".equals((Object)ai.b) || "C6606".equals((Object)ai.b) || "C6616".equals((Object)ai.b) || "L36h".equals((Object)ai.b) || "SO-02E".equals((Object)ai.b))) {
                return false;
            }
            if (ai.a == 16 && "OMX.qcom.audio.decoder.aac".equals((Object)string2) && ("C1504".equals((Object)ai.b) || "C1505".equals((Object)ai.b) || "C1604".equals((Object)ai.b) || "C1605".equals((Object)ai.b))) {
                return false;
            }
            if (ai.a < 24 && ("OMX.SEC.aac.dec".equals((Object)string2) || "OMX.Exynos.AAC.Decoder".equals((Object)string2)) && "samsung".equals((Object)ai.c) && (ai.b.startsWith("zeroflte") || ai.b.startsWith("zerolte") || ai.b.startsWith("zenlte") || "SC-05G".equals((Object)ai.b) || "marinelteatt".equals((Object)ai.b) || "404SC".equals((Object)ai.b) || "SC-04G".equals((Object)ai.b) || "SCV31".equals((Object)ai.b))) {
                return false;
            }
            if (ai.a <= 19 && "OMX.SEC.vp8.dec".equals((Object)string2) && "samsung".equals((Object)ai.c) && (ai.b.startsWith("d2") || ai.b.startsWith("serrano") || ai.b.startsWith("jflte") || ai.b.startsWith("santos") || ai.b.startsWith("t0"))) {
                return false;
            }
            if (ai.a <= 19 && ai.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals((Object)string2)) {
                return false;
            }
            return !"audio/eac3-joc".equals((Object)string3) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals((Object)string2);
        }
        return false;
    }

    public static int b() throws b {
        if (c == -1) {
            int n2;
            i i2 = l.a("video/avc", false, false);
            if (i2 != null) {
                MediaCodecInfo.CodecProfileLevel[] arrcodecProfileLevel = i2.a();
                int n3 = arrcodecProfileLevel.length;
                int n4 = 0;
                for (n2 = 0; n2 < n3; ++n2) {
                    n4 = Math.max((int)l.a(arrcodecProfileLevel[n2].level), (int)n4);
                }
                int n5 = ai.a >= 21 ? 345600 : 172800;
                n2 = Math.max((int)n4, (int)n5);
            }
            c = n2;
        }
        return c;
    }

    private static int b(int n2) {
        if (n2 != 66) {
            if (n2 != 77) {
                if (n2 != 88) {
                    if (n2 != 100) {
                        if (n2 != 110) {
                            if (n2 != 122) {
                                if (n2 != 244) {
                                    return -1;
                                }
                                return 64;
                            }
                            return 32;
                        }
                        return 16;
                    }
                    return 8;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    private static /* synthetic */ int b(i i2) {
        String string2 = i2.a;
        if (!string2.startsWith("OMX.google") && !string2.startsWith("c2.android")) {
            if (ai.a < 26 && string2.equals((Object)"OMX.MTK.AUDIO.DECODER.RAW")) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    private static Pair<Integer, Integer> b(String string2, String[] arrstring) {
        String string3;
        block7 : {
            Integer n2;
            String string4;
            int n3;
            block6 : {
                if (arrstring.length < 4) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed HEVC codec string: ");
                    stringBuilder.append(string2);
                    q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                    return null;
                }
                Pattern pattern = a;
                n3 = 1;
                Matcher matcher = pattern.matcher((CharSequence)arrstring[n3]);
                if (!matcher.matches()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed HEVC codec string: ");
                    stringBuilder.append(string2);
                    q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                    return null;
                }
                string3 = matcher.group(n3);
                if ("1".equals((Object)string3)) break block6;
                if (!"2".equals((Object)string3)) break block7;
                n3 = 2;
            }
            if ((n2 = l.a(string4 = arrstring[3])) == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown HEVC level string: ");
                stringBuilder.append(string4);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                return null;
            }
            return new Pair((Object)n3, (Object)n2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown HEVC profile string: ");
        stringBuilder.append(string3);
        q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
        return null;
    }

    private static Integer b(String string2) {
        if (string2 == null) {
            return null;
        }
        string2.hashCode();
        int n2 = -1;
        switch (string2.hashCode()) {
            default: {
                break;
            }
            case 1545: {
                if (!string2.equals((Object)"09")) break;
                n2 = 9;
                break;
            }
            case 1544: {
                if (!string2.equals((Object)"08")) break;
                n2 = 8;
                break;
            }
            case 1543: {
                if (!string2.equals((Object)"07")) break;
                n2 = 7;
                break;
            }
            case 1542: {
                if (!string2.equals((Object)"06")) break;
                n2 = 6;
                break;
            }
            case 1541: {
                if (!string2.equals((Object)"05")) break;
                n2 = 5;
                break;
            }
            case 1540: {
                if (!string2.equals((Object)"04")) break;
                n2 = 4;
                break;
            }
            case 1539: {
                if (!string2.equals((Object)"03")) break;
                n2 = 3;
                break;
            }
            case 1538: {
                if (!string2.equals((Object)"02")) break;
                n2 = 2;
                break;
            }
            case 1537: {
                if (!string2.equals((Object)"01")) break;
                n2 = 1;
                break;
            }
            case 1536: {
                if (!string2.equals((Object)"00")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                return null;
            }
            case 9: {
                return 512;
            }
            case 8: {
                return 256;
            }
            case 7: {
                return 128;
            }
            case 6: {
                return 64;
            }
            case 5: {
                return 32;
            }
            case 4: {
                return 16;
            }
            case 3: {
                return 8;
            }
            case 2: {
                return 4;
            }
            case 1: {
                return 2;
            }
            case 0: 
        }
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<i> b(String string2, boolean bl, boolean bl2) throws b {
        Class<l> class_ = l.class;
        synchronized (l.class) {
            void var7_9;
            a a2 = new a(string2, bl, bl2);
            HashMap<a, List<i>> hashMap = b;
            List list = (List)hashMap.get((Object)a2);
            if (list != null) {
                // ** MonitorExit[var16_3] (shouldn't be in output)
                return list;
            }
            if (ai.a >= 21) {
                e e2 = new e(bl, bl2);
            } else {
                d d2 = new d();
            }
            ArrayList<i> arrayList = l.a(a2, (c)var7_9);
            if (bl && arrayList.isEmpty() && 21 <= ai.a && ai.a <= 23 && !(arrayList = l.a(a2, new d())).isEmpty()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MediaCodecList API didn't list secure decoder for: ");
                stringBuilder.append(string2);
                stringBuilder.append(". Assuming: ");
                stringBuilder.append(((i)arrayList.get((int)0)).a);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            }
            l.a(string2, arrayList);
            List list2 = Collections.unmodifiableList(arrayList);
            hashMap.put((Object)a2, (Object)list2);
            // ** MonitorExit[var16_3] (shouldn't be in output)
            return list2;
        }
    }

    private static boolean b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static int c(int n2) {
        switch (n2) {
            default: {
                switch (n2) {
                    default: {
                        switch (n2) {
                            default: {
                                switch (n2) {
                                    default: {
                                        switch (n2) {
                                            default: {
                                                return -1;
                                            }
                                            case 52: {
                                                return 65536;
                                            }
                                            case 51: {
                                                return 32768;
                                            }
                                            case 50: 
                                        }
                                        return 16384;
                                    }
                                    case 42: {
                                        return 8192;
                                    }
                                    case 41: {
                                        return 4096;
                                    }
                                    case 40: 
                                }
                                return 2048;
                            }
                            case 32: {
                                return 1024;
                            }
                            case 31: {
                                return 512;
                            }
                            case 30: 
                        }
                        return 256;
                    }
                    case 22: {
                        return 128;
                    }
                    case 21: {
                        return 64;
                    }
                    case 20: 
                }
                return 32;
            }
            case 13: {
                return 16;
            }
            case 12: {
                return 8;
            }
            case 11: {
                return 4;
            }
            case 10: 
        }
        return 1;
    }

    private static Pair<Integer, Integer> c(String string2, String[] arrstring) {
        block8 : {
            int n2;
            int n3;
            block7 : {
                if (arrstring.length < 2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed AVC codec string: ");
                    stringBuilder.append(string2);
                    q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                    return null;
                }
                try {
                    if (arrstring[1].length() == 6) {
                        n2 = Integer.parseInt((String)arrstring[1].substring(0, 2), (int)16);
                        n3 = Integer.parseInt((String)arrstring[1].substring(4), (int)16);
                        break block7;
                    }
                    if (arrstring.length < 3) break block8;
                    int n4 = Integer.parseInt((String)arrstring[1]);
                    n3 = Integer.parseInt((String)arrstring[2]);
                    n2 = n4;
                }
                catch (NumberFormatException numberFormatException) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed AVC codec string: ");
                    stringBuilder.append(string2);
                    q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                    return null;
                }
            }
            int n5 = l.b(n2);
            if (n5 == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown AVC profile: ");
                stringBuilder.append(n2);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                return null;
            }
            int n6 = l.c(n3);
            if (n6 == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown AVC level: ");
                stringBuilder.append(n3);
                q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
                return null;
            }
            return new Pair((Object)n5, (Object)n6);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ignoring malformed AVC codec string: ");
        stringBuilder.append(string2);
        q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
        return null;
    }

    private static Integer c(String string2) {
        if (string2 == null) {
            return null;
        }
        string2.hashCode();
        int n2 = -1;
        switch (string2.hashCode()) {
            default: {
                break;
            }
            case 1570: {
                if (!string2.equals((Object)"13")) break;
                n2 = 12;
                break;
            }
            case 1569: {
                if (!string2.equals((Object)"12")) break;
                n2 = 11;
                break;
            }
            case 1568: {
                if (!string2.equals((Object)"11")) break;
                n2 = 10;
                break;
            }
            case 1567: {
                if (!string2.equals((Object)"10")) break;
                n2 = 9;
                break;
            }
            case 1545: {
                if (!string2.equals((Object)"09")) break;
                n2 = 8;
                break;
            }
            case 1544: {
                if (!string2.equals((Object)"08")) break;
                n2 = 7;
                break;
            }
            case 1543: {
                if (!string2.equals((Object)"07")) break;
                n2 = 6;
                break;
            }
            case 1542: {
                if (!string2.equals((Object)"06")) break;
                n2 = 5;
                break;
            }
            case 1541: {
                if (!string2.equals((Object)"05")) break;
                n2 = 4;
                break;
            }
            case 1540: {
                if (!string2.equals((Object)"04")) break;
                n2 = 3;
                break;
            }
            case 1539: {
                if (!string2.equals((Object)"03")) break;
                n2 = 2;
                break;
            }
            case 1538: {
                if (!string2.equals((Object)"02")) break;
                n2 = 1;
                break;
            }
            case 1537: {
                if (!string2.equals((Object)"01")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                return null;
            }
            case 12: {
                return 4096;
            }
            case 11: {
                return 2048;
            }
            case 10: {
                return 1024;
            }
            case 9: {
                return 512;
            }
            case 8: {
                return 256;
            }
            case 7: {
                return 128;
            }
            case 6: {
                return 64;
            }
            case 5: {
                return 32;
            }
            case 4: {
                return 16;
            }
            case 3: {
                return 8;
            }
            case 2: {
                return 4;
            }
            case 1: {
                return 2;
            }
            case 0: 
        }
        return 1;
    }

    private static boolean c(MediaCodecInfo mediaCodecInfo) {
        if (ai.a >= 29) {
            return l.d(mediaCodecInfo);
        }
        return true ^ l.e(mediaCodecInfo);
    }

    private static int d(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return -1;
                    }
                    return 8;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    private static Pair<Integer, Integer> d(String string2, String[] arrstring) {
        int n2;
        int n3;
        if (arrstring.length < 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring malformed VP9 codec string: ");
            stringBuilder.append(string2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        try {
            n3 = Integer.parseInt((String)arrstring[1]);
            n2 = Integer.parseInt((String)arrstring[2]);
        }
        catch (NumberFormatException numberFormatException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring malformed VP9 codec string: ");
            stringBuilder.append(string2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        int n4 = l.d(n3);
        if (n4 == -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown VP9 profile: ");
            stringBuilder.append(n3);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        int n5 = l.e(n2);
        if (n5 == -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown VP9 level: ");
            stringBuilder.append(n2);
            q.c((String)"MediaCodecUtil", (String)stringBuilder.toString());
            return null;
        }
        return new Pair((Object)n4, (Object)n5);
    }

    private static boolean d(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static int e(int n2) {
        if (n2 != 10) {
            if (n2 != 11) {
                if (n2 != 20) {
                    if (n2 != 21) {
                        if (n2 != 30) {
                            if (n2 != 31) {
                                if (n2 != 40) {
                                    if (n2 != 41) {
                                        if (n2 != 50) {
                                            if (n2 != 51) {
                                                switch (n2) {
                                                    default: {
                                                        return -1;
                                                    }
                                                    case 62: {
                                                        return 8192;
                                                    }
                                                    case 61: {
                                                        return 4096;
                                                    }
                                                    case 60: 
                                                }
                                                return 2048;
                                            }
                                            return 512;
                                        }
                                        return 256;
                                    }
                                    return 128;
                                }
                                return 64;
                            }
                            return 32;
                        }
                        return 16;
                    }
                    return 8;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    /*
     * Exception decompiling
     */
    private static Pair<Integer, Integer> e(String var0, String[] var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl67 : ACONST_NULL : trying to set 1 previously set to 0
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

    private static boolean e(MediaCodecInfo mediaCodecInfo) {
        boolean bl;
        block6 : {
            block5 : {
                if (ai.a >= 29) {
                    return l.f(mediaCodecInfo);
                }
                String string2 = Ascii.toLowerCase((String)mediaCodecInfo.getName());
                if (string2.startsWith("arc.")) {
                    return false;
                }
                if (string2.startsWith("omx.google.") || string2.startsWith("omx.ffmpeg.") || string2.startsWith("omx.sec.") && string2.contains((CharSequence)".sw.") || string2.equals((Object)"omx.qcom.video.decoder.hevcswvdec") || string2.startsWith("c2.android.") || string2.startsWith("c2.google.")) break block5;
                boolean bl2 = string2.startsWith("omx.");
                bl = false;
                if (bl2) break block6;
                boolean bl3 = string2.startsWith("c2.");
                bl = false;
                if (bl3) break block6;
            }
            bl = true;
        }
        return bl;
    }

    private static int f(int n2) {
        switch (n2) {
            default: {
                return -1;
            }
            case 23: {
                return 8388608;
            }
            case 22: {
                return 4194304;
            }
            case 21: {
                return 2097152;
            }
            case 20: {
                return 1048576;
            }
            case 19: {
                return 524288;
            }
            case 18: {
                return 262144;
            }
            case 17: {
                return 131072;
            }
            case 16: {
                return 65536;
            }
            case 15: {
                return 32768;
            }
            case 14: {
                return 16384;
            }
            case 13: {
                return 8192;
            }
            case 12: {
                return 4096;
            }
            case 11: {
                return 2048;
            }
            case 10: {
                return 1024;
            }
            case 9: {
                return 512;
            }
            case 8: {
                return 256;
            }
            case 7: {
                return 128;
            }
            case 6: {
                return 64;
            }
            case 5: {
                return 32;
            }
            case 4: {
                return 16;
            }
            case 3: {
                return 8;
            }
            case 2: {
                return 4;
            }
            case 1: {
                return 2;
            }
            case 0: 
        }
        return 1;
    }

    private static boolean f(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static int g(int n2) {
        int n3 = 17;
        if (n2 != n3 && n2 != (n3 = 20) && n2 != (n3 = 23) && n2 != (n3 = 29) && n2 != (n3 = 39) && n2 != (n3 = 42)) {
            switch (n2) {
                default: {
                    return -1;
                }
                case 6: {
                    return 6;
                }
                case 5: {
                    return 5;
                }
                case 4: {
                    return 4;
                }
                case 3: {
                    return 3;
                }
                case 2: {
                    return 2;
                }
                case 1: 
            }
            return 1;
        }
        return n3;
    }

    private static boolean g(MediaCodecInfo mediaCodecInfo) {
        if (ai.a >= 29) {
            return l.h(mediaCodecInfo);
        }
        String string2 = Ascii.toLowerCase((String)mediaCodecInfo.getName());
        return !string2.startsWith("omx.google.") && !string2.startsWith("c2.android.") && !string2.startsWith("c2.google.");
    }

    private static boolean h(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    private static final class a {
        public final String a;
        public final boolean b;
        public final boolean c;

        public a(String string2, boolean bl, boolean bl2) {
            this.a = string2;
            this.b = bl;
            this.c = bl2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (object.getClass() != a.class) {
                    return false;
                }
                a a2 = (a)object;
                return TextUtils.equals((CharSequence)this.a, (CharSequence)a2.a) && this.b == a2.b && this.c == a2.c;
            }
            return false;
        }

        public int hashCode() {
            int n2 = 31 * (31 + this.a.hashCode());
            boolean bl = this.b;
            int n3 = 1231;
            int n4 = bl ? 1231 : 1237;
            int n5 = 31 * (n2 + n4);
            if (!this.c) {
                n3 = 1237;
            }
            return n5 + n3;
        }
    }

    public static class b
    extends Exception {
        private b(Throwable throwable) {
            super("Failed to query underlying media codecs", throwable);
        }
    }

    private static interface c {
        public int a();

        public MediaCodecInfo a(int var1);

        public boolean a(String var1, String var2, MediaCodecInfo.CodecCapabilities var3);

        public boolean b();

        public boolean b(String var1, String var2, MediaCodecInfo.CodecCapabilities var3);
    }

    private static final class d
    implements c {
        private d() {
        }

        @Override
        public int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override
        public MediaCodecInfo a(int n2) {
            return MediaCodecList.getCodecInfoAt((int)n2);
        }

        @Override
        public boolean a(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals((Object)string2) && "video/avc".equals((Object)string3);
        }

        @Override
        public boolean b() {
            return false;
        }

        @Override
        public boolean b(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }
    }

    private static final class e
    implements c {
        private final int a;
        private MediaCodecInfo[] b;

        public e(boolean bl, boolean bl2) {
            int n2 = !bl && !bl2 ? 0 : 1;
            this.a = n2;
        }

        private void c() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        @Override
        public int a() {
            this.c();
            return this.b.length;
        }

        @Override
        public MediaCodecInfo a(int n2) {
            this.c();
            return this.b[n2];
        }

        @Override
        public boolean a(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(string2);
        }

        @Override
        public boolean b() {
            return true;
        }

        @Override
        public boolean b(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(string2);
        }
    }

    private static interface f<T> {
        public int getScore(T var1);
    }

}

