/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodecInfo
 *  android.media.MediaCodecInfo$CodecCapabilities
 *  android.media.MediaCodecInfo$CodecProfileLevel
 *  android.media.MediaCodecList
 *  android.text.TextUtils
 *  android.util.Log
 *  android.util.Pair
 *  android.util.SparseIntArray
 *  com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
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
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MediaCodecUtil {
    private static final SparseIntArray AVC_LEVEL_NUMBER_TO_CONST;
    private static final SparseIntArray AVC_PROFILE_NUMBER_TO_CONST;
    private static final String CODEC_ID_AVC1 = "avc1";
    private static final String CODEC_ID_AVC2 = "avc2";
    private static final String CODEC_ID_HEV1 = "hev1";
    private static final String CODEC_ID_HVC1 = "hvc1";
    private static final String GOOGLE_RAW_DECODER_NAME = "OMX.google.raw.decoder";
    private static final Map<String, Integer> HEVC_CODEC_STRING_TO_PROFILE_LEVEL;
    private static final String MTK_RAW_DECODER_NAME = "OMX.MTK.AUDIO.DECODER.RAW";
    private static final MediaCodecInfo PASSTHROUGH_DECODER_INFO;
    private static final Pattern PROFILE_PATTERN;
    private static final String TAG = "MediaCodecUtil";
    private static final HashMap<CodecKey, List<MediaCodecInfo>> decoderInfosCache;
    private static int maxH264DecodableFrameSize;

    static {
        SparseIntArray sparseIntArray;
        HashMap hashMap;
        SparseIntArray sparseIntArray2;
        PASSTHROUGH_DECODER_INFO = MediaCodecInfo.newPassthroughInstance((String)GOOGLE_RAW_DECODER_NAME);
        PROFILE_PATTERN = Pattern.compile((String)"^\\D?(\\d+)$");
        decoderInfosCache = new HashMap();
        maxH264DecodableFrameSize = -1;
        AVC_PROFILE_NUMBER_TO_CONST = sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(66, 1);
        sparseIntArray2.put(77, 2);
        sparseIntArray2.put(88, 4);
        sparseIntArray2.put(100, 8);
        AVC_LEVEL_NUMBER_TO_CONST = sparseIntArray = new SparseIntArray();
        sparseIntArray.put(10, 1);
        sparseIntArray.put(11, 4);
        sparseIntArray.put(12, 8);
        sparseIntArray.put(13, 16);
        sparseIntArray.put(20, 32);
        sparseIntArray.put(21, 64);
        sparseIntArray.put(22, 128);
        sparseIntArray.put(30, 256);
        sparseIntArray.put(31, 512);
        sparseIntArray.put(32, 1024);
        sparseIntArray.put(40, 2048);
        sparseIntArray.put(41, 4096);
        sparseIntArray.put(42, 8192);
        sparseIntArray.put(50, 16384);
        sparseIntArray.put(51, 32768);
        sparseIntArray.put(52, 65536);
        HEVC_CODEC_STRING_TO_PROFILE_LEVEL = hashMap = new HashMap();
        hashMap.put((Object)"L30", (Object)1);
        hashMap.put((Object)"L60", (Object)4);
        hashMap.put((Object)"L63", (Object)16);
        hashMap.put((Object)"L90", (Object)64);
        hashMap.put((Object)"L93", (Object)256);
        hashMap.put((Object)"L120", (Object)1024);
        hashMap.put((Object)"L123", (Object)4096);
        hashMap.put((Object)"L150", (Object)16384);
        hashMap.put((Object)"L153", (Object)65536);
        hashMap.put((Object)"L156", (Object)262144);
        hashMap.put((Object)"L180", (Object)1048576);
        hashMap.put((Object)"L183", (Object)4194304);
        hashMap.put((Object)"L186", (Object)16777216);
        hashMap.put((Object)"H30", (Object)2);
        hashMap.put((Object)"H60", (Object)8);
        hashMap.put((Object)"H63", (Object)32);
        hashMap.put((Object)"H90", (Object)128);
        hashMap.put((Object)"H93", (Object)512);
        hashMap.put((Object)"H120", (Object)2048);
        hashMap.put((Object)"H123", (Object)8192);
        hashMap.put((Object)"H150", (Object)32768);
        hashMap.put((Object)"H153", (Object)131072);
        hashMap.put((Object)"H156", (Object)524288);
        hashMap.put((Object)"H180", (Object)2097152);
        hashMap.put((Object)"H183", (Object)8388608);
        hashMap.put((Object)"H186", (Object)33554432);
    }

    private MediaCodecUtil() {
    }

    private static void applyWorkarounds(List<MediaCodecInfo> list) {
        int n2;
        int n3;
        if (Util.SDK_INT < 26 && (n2 = list.size()) > (n3 = 1) && MTK_RAW_DECODER_NAME.equals((Object)((MediaCodecInfo)list.get((int)0)).name)) {
            while (n3 < list.size()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo)list.get(n3);
                if (GOOGLE_RAW_DECODER_NAME.equals((Object)mediaCodecInfo.name)) {
                    list.remove(n3);
                    list.add(0, (Object)mediaCodecInfo);
                    return;
                }
                ++n3;
            }
        }
    }

    private static int avcLevelToMaxFrameSize(int n2) {
        if (n2 != 1 && n2 != 2) {
            switch (n2) {
                default: {
                    return -1;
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

    private static boolean codecNeedsDisableAdaptationWorkaround(String string) {
        return !(Util.SDK_INT > 22 || !"ODROID-XU3".equals((Object)Util.MODEL) && !"Nexus 10".equals((Object)Util.MODEL) || !"OMX.Exynos.AVC.Decoder".equals((Object)string) && !"OMX.Exynos.AVC.Decoder.secure".equals((Object)string));
    }

    private static Pair<Integer, Integer> getAvcProfileAndLevel(String string, String[] arrstring) {
        block8 : {
            Integer n2;
            Integer n3;
            block7 : {
                if (arrstring.length < 2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed AVC codec string: ");
                    stringBuilder.append(string);
                    Log.w((String)TAG, (String)stringBuilder.toString());
                    return null;
                }
                try {
                    if (arrstring[1].length() == 6) {
                        n3 = Integer.parseInt((String)arrstring[1].substring(0, 2), (int)16);
                        n2 = Integer.parseInt((String)arrstring[1].substring(4), (int)16);
                        break block7;
                    }
                    if (arrstring.length < 3) break block8;
                    Integer n4 = Integer.parseInt((String)arrstring[1]);
                    n2 = Integer.parseInt((String)arrstring[2]);
                    n3 = n4;
                }
                catch (NumberFormatException numberFormatException) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ignoring malformed AVC codec string: ");
                    stringBuilder.append(string);
                    Log.w((String)TAG, (String)stringBuilder.toString());
                    return null;
                }
            }
            int n5 = AVC_PROFILE_NUMBER_TO_CONST.get(n3.intValue(), -1);
            if (n5 == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown AVC profile: ");
                stringBuilder.append((Object)n3);
                Log.w((String)TAG, (String)stringBuilder.toString());
                return null;
            }
            int n6 = AVC_LEVEL_NUMBER_TO_CONST.get(n2.intValue(), -1);
            if (n6 == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown AVC level: ");
                stringBuilder.append((Object)n2);
                Log.w((String)TAG, (String)stringBuilder.toString());
                return null;
            }
            return new Pair((Object)n5, (Object)n6);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ignoring malformed AVC codec string: ");
        stringBuilder.append(string);
        Log.w((String)TAG, (String)stringBuilder.toString());
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static Pair<Integer, Integer> getCodecProfileAndLevel(String var0) {
        block11 : {
            if (var0 == null) {
                return null;
            }
            var1_1 = var0.split("\\.");
            var2_2 = var1_1[0];
            var2_2.hashCode();
            switch (var2_2.hashCode()) {
                case 3214780: {
                    if (!var2_2.equals((Object)"hvc1")) break;
                    var5_3 = 3;
                    ** break;
                }
                case 3199032: {
                    if (!var2_2.equals((Object)"hev1")) break;
                    var5_3 = 2;
                    ** break;
                }
                case 3006244: {
                    if (!var2_2.equals((Object)"avc2")) break;
                    var5_3 = 1;
                    ** break;
                }
                case 3006243: {
                    var4_4 = var2_2.equals((Object)"avc1");
                    var5_3 = 0;
                    if (var4_4) break block11;
                }
            }
            var5_3 = -1;
            ** break;
        }
        switch (var5_3) {
            default: {
                return null;
            }
            case 2: 
            case 3: {
                return MediaCodecUtil.getHevcProfileAndLevel(var0, var1_1);
            }
            case 0: 
            case 1: 
        }
        return MediaCodecUtil.getAvcProfileAndLevel(var0, var1_1);
    }

    public static MediaCodecInfo getDecoderInfo(String string, boolean bl) throws DecoderQueryException {
        List<MediaCodecInfo> list = MediaCodecUtil.getDecoderInfos(string, bl);
        if (list.isEmpty()) {
            return null;
        }
        return (MediaCodecInfo)list.get(0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<MediaCodecInfo> getDecoderInfos(String string, boolean bl) throws DecoderQueryException {
        Class<MediaCodecUtil> class_ = MediaCodecUtil.class;
        synchronized (MediaCodecUtil.class) {
            void var6_8;
            MediaCodecListCompatV16 mediaCodecListCompatV16;
            CodecKey codecKey = new CodecKey(string, bl);
            HashMap<CodecKey, List<MediaCodecInfo>> hashMap = decoderInfosCache;
            List list = (List)hashMap.get((Object)codecKey);
            if (list != null) {
                // ** MonitorExit[var17_2] (shouldn't be in output)
                return list;
            }
            if (Util.SDK_INT >= 21) {
                MediaCodecListCompatV21 mediaCodecListCompatV21 = new MediaCodecListCompatV21(bl);
            } else {
                MediaCodecListCompatV16 mediaCodecListCompatV162 = new MediaCodecListCompatV16();
            }
            ArrayList<MediaCodecInfo> arrayList = MediaCodecUtil.getDecoderInfosInternal(codecKey, (MediaCodecListCompat)var6_8, string);
            if (bl && arrayList.isEmpty() && 21 <= Util.SDK_INT && Util.SDK_INT <= 23 && !(arrayList = MediaCodecUtil.getDecoderInfosInternal(codecKey, mediaCodecListCompatV16 = new MediaCodecListCompatV16(), string)).isEmpty()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MediaCodecList API didn't list secure decoder for: ");
                stringBuilder.append(string);
                stringBuilder.append(". Assuming: ");
                stringBuilder.append(((MediaCodecInfo)arrayList.get((int)0)).name);
                Log.w((String)TAG, (String)stringBuilder.toString());
            }
            if ("audio/eac3-joc".equals((Object)string)) {
                void var6_10;
                arrayList.addAll(MediaCodecUtil.getDecoderInfosInternal(new CodecKey("audio/eac3", codecKey.secure), (MediaCodecListCompat)var6_10, string));
            }
            MediaCodecUtil.applyWorkarounds(arrayList);
            List list2 = Collections.unmodifiableList(arrayList);
            hashMap.put((Object)codecKey, (Object)list2);
            // ** MonitorExit[var17_2] (shouldn't be in output)
            return list2;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static ArrayList<MediaCodecInfo> getDecoderInfosInternal(CodecKey var0, MediaCodecListCompat var1_1, String var2_2) throws DecoderQueryException {
        block21 : {
            var3_3 = var1_1;
            var4_4 = new ArrayList();
            var7_5 = var0.mimeType;
            var8_6 = var1_1.getCodecCount();
            var9_7 = var1_1.secureDecodersExplicit();
            for (var10_8 = 0; var10_8 < var8_6; ++var10_8) {
                block19 : {
                    var11_12 = var3_3.getCodecInfoAt(var10_8);
                    var12_13 = var11_12.getName();
                    if (!MediaCodecUtil.isCodecUsableDecoder(var11_12, var12_13, var9_7, var2_2)) break block19;
                    var14_15 = var11_12.getSupportedTypes();
                    var15_16 = var14_15.length;
                    for (var16_17 = 0; var16_17 < var15_16; ++var16_17) {
                        block23 : {
                            block20 : {
                                var17_18 = var14_15[var16_17];
                                var18_19 = var17_18.equalsIgnoreCase(var7_5);
                                if (!var18_19) break block20;
                                var34_9 = var11_12.getCapabilitiesForType(var17_18);
                                var35_10 = var3_3.isSecurePlaybackSupported(var7_5, var34_9);
                                var36_11 = MediaCodecUtil.codecNeedsDisableAdaptationWorkaround(var12_13);
                                if (!var9_7) break block21;
                                var19_20 = var8_6;
                                if (var0.secure == var35_10) ** GOTO lbl-1000
lbl27: // 2 sources:
                                do {
                                    block22 : {
                                        if (!var9_7) {
                                            if (var0.secure) break block22;
                                        }
                                        break block22;
lbl-1000: // 2 sources:
                                        {
                                            var4_4.add((Object)MediaCodecInfo.newInstance((String)var12_13, (String)var7_5, (MediaCodecInfo.CodecCapabilities)var34_9, (boolean)var36_11, (boolean)false));
                                            break block23;
                                        }
                                    }
                                    if (!var9_7 && var35_10) {
                                        var38_26 = new StringBuilder();
                                        var38_26.append(var12_13);
                                        var38_26.append(".secure");
                                        var4_4.add((Object)MediaCodecInfo.newInstance((String)var38_26.toString(), (String)var7_5, (MediaCodecInfo.CodecCapabilities)var34_9, (boolean)var36_11, (boolean)true));
                                        return var4_4;
                                    }
                                    break block23;
                                    break;
                                } while (true);
                                catch (Exception var20_22) {
                                    var19_20 = var8_6;
lbl45: // 2 sources:
                                    do {
                                        var21_24 = Util.SDK_INT;
                                        if (var21_24 > 23) ** GOTO lbl57
                                        if (!var4_4.isEmpty()) {
                                            var29_25 = new StringBuilder();
                                            var29_25.append("Skipping codec ");
                                            var29_25.append(var12_13);
                                            var29_25.append(" (failed to query capabilities)");
                                            Log.e((String)"MediaCodecUtil", (String)var29_25.toString());
                                            break block23;
                                        }
lbl57: // 3 sources:
                                        var22_27 = new StringBuilder();
                                        var22_27.append("Failed to query codec ");
                                        var22_27.append(var12_13);
                                        var22_27.append(" (");
                                        var22_27.append(var17_18);
                                        var22_27.append(")");
                                        Log.e((String)"MediaCodecUtil", (String)var22_27.toString());
                                        throw var20_21;
                                        break;
                                    } while (true);
                                }
                            }
                            var19_20 = var8_6;
                        }
                        var3_3 = var1_1;
                        var8_6 = var19_20;
                    }
                }
                var13_14 = var8_6;
                var3_3 = var1_1;
                var8_6 = var13_14;
            }
            return var4_4;
            {
                catch (Exception var5_28) {
                    var6_29 = new DecoderQueryException(var5_28);
                    throw var6_29;
                }
            }
            catch (Exception var20_23) {
                ** continue;
            }
        }
        var19_20 = var8_6;
        ** while (true)
    }

    private static Pair<Integer, Integer> getHevcProfileAndLevel(String string, String[] arrstring) {
        String string2;
        block8 : {
            int n2;
            Matcher matcher;
            block7 : {
                block6 : {
                    if (arrstring.length < 4) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ignoring malformed HEVC codec string: ");
                        stringBuilder.append(string);
                        Log.w((String)TAG, (String)stringBuilder.toString());
                        return null;
                    }
                    matcher = PROFILE_PATTERN.matcher((CharSequence)arrstring[1]);
                    if (!matcher.matches()) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ignoring malformed HEVC codec string: ");
                        stringBuilder.append(string);
                        Log.w((String)TAG, (String)stringBuilder.toString());
                        return null;
                    }
                    string2 = matcher.group(1);
                    if (!"1".equals((Object)string2)) break block6;
                    n2 = 1;
                    break block7;
                }
                if (!"2".equals((Object)string2)) break block8;
                n2 = 2;
            }
            Integer n3 = (Integer)HEVC_CODEC_STRING_TO_PROFILE_LEVEL.get((Object)arrstring[3]);
            if (n3 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown HEVC level string: ");
                stringBuilder.append(matcher.group(1));
                Log.w((String)TAG, (String)stringBuilder.toString());
                return null;
            }
            return new Pair((Object)n2, (Object)n3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown HEVC profile string: ");
        stringBuilder.append(string2);
        Log.w((String)TAG, (String)stringBuilder.toString());
        return null;
    }

    public static MediaCodecInfo getPassthroughDecoderInfo() {
        return PASSTHROUGH_DECODER_INFO;
    }

    private static boolean isCodecUsableDecoder(android.media.MediaCodecInfo mediaCodecInfo, String string, boolean bl, String string2) {
        if (!mediaCodecInfo.isEncoder()) {
            if (!bl && string.endsWith(".secure")) {
                return false;
            }
            if (Util.SDK_INT < 21 && ("CIPAACDecoder".equals((Object)string) || "CIPMP3Decoder".equals((Object)string) || "CIPVorbisDecoder".equals((Object)string) || "CIPAMRNBDecoder".equals((Object)string) || "AACDecoder".equals((Object)string) || "MP3Decoder".equals((Object)string))) {
                return false;
            }
            if (Util.SDK_INT < 18 && "OMX.SEC.MP3.Decoder".equals((Object)string)) {
                return false;
            }
            if (Util.SDK_INT < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals((Object)string) && ("a70".equals((Object)Util.DEVICE) || "Xiaomi".equals((Object)Util.MANUFACTURER) && Util.DEVICE.startsWith("HM"))) {
                return false;
            }
            if (Util.SDK_INT == 16 && "OMX.qcom.audio.decoder.mp3".equals((Object)string) && ("dlxu".equals((Object)Util.DEVICE) || "protou".equals((Object)Util.DEVICE) || "ville".equals((Object)Util.DEVICE) || "villeplus".equals((Object)Util.DEVICE) || "villec2".equals((Object)Util.DEVICE) || Util.DEVICE.startsWith("gee") || "C6602".equals((Object)Util.DEVICE) || "C6603".equals((Object)Util.DEVICE) || "C6606".equals((Object)Util.DEVICE) || "C6616".equals((Object)Util.DEVICE) || "L36h".equals((Object)Util.DEVICE) || "SO-02E".equals((Object)Util.DEVICE))) {
                return false;
            }
            if (Util.SDK_INT == 16 && "OMX.qcom.audio.decoder.aac".equals((Object)string) && ("C1504".equals((Object)Util.DEVICE) || "C1505".equals((Object)Util.DEVICE) || "C1604".equals((Object)Util.DEVICE) || "C1605".equals((Object)Util.DEVICE))) {
                return false;
            }
            if (Util.SDK_INT < 24 && ("OMX.SEC.aac.dec".equals((Object)string) || "OMX.Exynos.AAC.Decoder".equals((Object)string)) && "samsung".equals((Object)Util.MANUFACTURER) && (Util.DEVICE.startsWith("zeroflte") || Util.DEVICE.startsWith("zerolte") || Util.DEVICE.startsWith("zenlte") || "SC-05G".equals((Object)Util.DEVICE) || "marinelteatt".equals((Object)Util.DEVICE) || "404SC".equals((Object)Util.DEVICE) || "SC-04G".equals((Object)Util.DEVICE) || "SCV31".equals((Object)Util.DEVICE))) {
                return false;
            }
            if (Util.SDK_INT <= 19 && "OMX.SEC.vp8.dec".equals((Object)string) && "samsung".equals((Object)Util.MANUFACTURER) && (Util.DEVICE.startsWith("d2") || Util.DEVICE.startsWith("serrano") || Util.DEVICE.startsWith("jflte") || Util.DEVICE.startsWith("santos") || Util.DEVICE.startsWith("t0"))) {
                return false;
            }
            if (Util.SDK_INT <= 19 && Util.DEVICE.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals((Object)string)) {
                return false;
            }
            return !"audio/eac3-joc".equals((Object)string2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals((Object)string);
        }
        return false;
    }

    public static int maxH264DecodableFrameSize() throws DecoderQueryException {
        if (maxH264DecodableFrameSize == -1) {
            int n2;
            MediaCodecInfo mediaCodecInfo = MediaCodecUtil.getDecoderInfo("video/avc", false);
            if (mediaCodecInfo != null) {
                MediaCodecInfo.CodecProfileLevel[] arrcodecProfileLevel = mediaCodecInfo.getProfileLevels();
                int n3 = arrcodecProfileLevel.length;
                int n4 = 0;
                for (n2 = 0; n2 < n3; ++n2) {
                    n4 = Math.max((int)MediaCodecUtil.avcLevelToMaxFrameSize(arrcodecProfileLevel[n2].level), (int)n4);
                }
                int n5 = Util.SDK_INT >= 21 ? 345600 : 172800;
                n2 = Math.max((int)n4, (int)n5);
            }
            maxH264DecodableFrameSize = n2;
        }
        return maxH264DecodableFrameSize;
    }

    public static void warmDecoderInfoCache(String string, boolean bl) {
        try {
            MediaCodecUtil.getDecoderInfos(string, bl);
            return;
        }
        catch (DecoderQueryException decoderQueryException) {
            Log.e((String)TAG, (String)"Codec warming failed", (Throwable)decoderQueryException);
            return;
        }
    }

    private static final class CodecKey {
        public final String mimeType;
        public final boolean secure;

        public CodecKey(String string, boolean bl) {
            this.mimeType = string;
            this.secure = bl;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (object.getClass() != CodecKey.class) {
                    return false;
                }
                CodecKey codecKey = (CodecKey)object;
                return TextUtils.equals((CharSequence)this.mimeType, (CharSequence)codecKey.mimeType) && this.secure == codecKey.secure;
            }
            return false;
        }

        public final int hashCode() {
            String string = this.mimeType;
            int n2 = string == null ? 0 : string.hashCode();
            int n3 = 31 * (n2 + 31);
            int n4 = this.secure ? 1231 : 1237;
            return n3 + n4;
        }
    }

    public static class DecoderQueryException
    extends Exception {
        private DecoderQueryException(Throwable throwable) {
            super("Failed to query underlying media codecs", throwable);
        }
    }

    private static interface MediaCodecListCompat {
        public int getCodecCount();

        public android.media.MediaCodecInfo getCodecInfoAt(int var1);

        public boolean isSecurePlaybackSupported(String var1, MediaCodecInfo.CodecCapabilities var2);

        public boolean secureDecodersExplicit();
    }

    private static final class MediaCodecListCompatV16
    implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        @Override
        public final int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override
        public final android.media.MediaCodecInfo getCodecInfoAt(int n2) {
            return MediaCodecList.getCodecInfoAt((int)n2);
        }

        @Override
        public final boolean isSecurePlaybackSupported(String string, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals((Object)string);
        }

        @Override
        public final boolean secureDecodersExplicit() {
            return false;
        }
    }

    private static final class MediaCodecListCompatV21
    implements MediaCodecListCompat {
        private final int codecKind;
        private android.media.MediaCodecInfo[] mediaCodecInfos;

        public MediaCodecListCompatV21(boolean bl) {
            this.codecKind = bl ? 1 : 0;
        }

        private void ensureMediaCodecInfosInitialized() {
            if (this.mediaCodecInfos == null) {
                this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
            }
        }

        @Override
        public final int getCodecCount() {
            this.ensureMediaCodecInfosInitialized();
            return this.mediaCodecInfos.length;
        }

        @Override
        public final android.media.MediaCodecInfo getCodecInfoAt(int n2) {
            this.ensureMediaCodecInfosInitialized();
            return this.mediaCodecInfos[n2];
        }

        @Override
        public final boolean isSecurePlaybackSupported(String string, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }

        @Override
        public final boolean secureDecodersExplicit() {
            return true;
        }
    }

}

