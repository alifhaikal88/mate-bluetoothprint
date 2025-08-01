/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;

public final class MimeTypes {
    public static final String APPLICATION_CAMERA_MOTION = "application/x-camera-motion";
    public static final String APPLICATION_CEA608 = "application/cea-608";
    public static final String APPLICATION_CEA708 = "application/cea-708";
    public static final String APPLICATION_DVBSUBS = "application/dvbsubs";
    public static final String APPLICATION_EMSG = "application/x-emsg";
    public static final String APPLICATION_EXIF = "application/x-exif";
    public static final String APPLICATION_ID3 = "application/id3";
    public static final String APPLICATION_M3U8 = "application/x-mpegURL";
    public static final String APPLICATION_MP4 = "application/mp4";
    public static final String APPLICATION_MP4CEA608 = "application/x-mp4-cea-608";
    public static final String APPLICATION_MP4VTT = "application/x-mp4-vtt";
    public static final String APPLICATION_MPD = "application/dash+xml";
    public static final String APPLICATION_PGS = "application/pgs";
    public static final String APPLICATION_RAWCC = "application/x-rawcc";
    public static final String APPLICATION_SCTE35 = "application/x-scte35";
    public static final String APPLICATION_SS = "application/vnd.ms-sstr+xml";
    public static final String APPLICATION_SUBRIP = "application/x-subrip";
    public static final String APPLICATION_TTML = "application/ttml+xml";
    public static final String APPLICATION_TX3G = "application/x-quicktime-tx3g";
    public static final String APPLICATION_VOBSUB = "application/vobsub";
    public static final String APPLICATION_WEBM = "application/webm";
    public static final String AUDIO_AAC = "audio/mp4a-latm";
    public static final String AUDIO_AC3 = "audio/ac3";
    public static final String AUDIO_ALAC = "audio/alac";
    public static final String AUDIO_ALAW = "audio/g711-alaw";
    public static final String AUDIO_AMR_NB = "audio/3gpp";
    public static final String AUDIO_AMR_WB = "audio/amr-wb";
    public static final String AUDIO_DTS = "audio/vnd.dts";
    public static final String AUDIO_DTS_EXPRESS = "audio/vnd.dts.hd;profile=lbr";
    public static final String AUDIO_DTS_HD = "audio/vnd.dts.hd";
    public static final String AUDIO_E_AC3 = "audio/eac3";
    public static final String AUDIO_E_AC3_JOC = "audio/eac3-joc";
    public static final String AUDIO_FLAC = "audio/flac";
    public static final String AUDIO_MLAW = "audio/g711-mlaw";
    public static final String AUDIO_MP4 = "audio/mp4";
    public static final String AUDIO_MPEG = "audio/mpeg";
    public static final String AUDIO_MPEG_L1 = "audio/mpeg-L1";
    public static final String AUDIO_MPEG_L2 = "audio/mpeg-L2";
    public static final String AUDIO_MSGSM = "audio/gsm";
    public static final String AUDIO_OPUS = "audio/opus";
    public static final String AUDIO_RAW = "audio/raw";
    public static final String AUDIO_TRUEHD = "audio/true-hd";
    public static final String AUDIO_UNKNOWN = "audio/x-unknown";
    public static final String AUDIO_VORBIS = "audio/vorbis";
    public static final String AUDIO_WEBM = "audio/webm";
    public static final String BASE_TYPE_APPLICATION = "application";
    public static final String BASE_TYPE_AUDIO = "audio";
    public static final String BASE_TYPE_TEXT = "text";
    public static final String BASE_TYPE_VIDEO = "video";
    public static final String TEXT_SSA = "text/x-ssa";
    public static final String TEXT_VTT = "text/vtt";
    public static final String VIDEO_H263 = "video/3gpp";
    public static final String VIDEO_H264 = "video/avc";
    public static final String VIDEO_H265 = "video/hevc";
    public static final String VIDEO_MP4 = "video/mp4";
    public static final String VIDEO_MP4V = "video/mp4v-es";
    public static final String VIDEO_MPEG = "video/mpeg";
    public static final String VIDEO_MPEG2 = "video/mpeg2";
    public static final String VIDEO_UNKNOWN = "video/x-unknown";
    public static final String VIDEO_VC1 = "video/wvc1";
    public static final String VIDEO_VP8 = "video/x-vnd.on2.vp8";
    public static final String VIDEO_VP9 = "video/x-vnd.on2.vp9";
    public static final String VIDEO_WEBM = "video/webm";
    private static final ArrayList<CustomMimeType> customMimeTypes = new ArrayList();

    private MimeTypes() {
    }

    public static String getAudioMediaMimeType(String string) {
        if (string == null) {
            return null;
        }
        String[] arrstring = Util.split((String)string, (String)",");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = MimeTypes.getMediaMimeType(arrstring[i2]);
            if (string2 == null || !MimeTypes.isAudio(string2)) continue;
            return string2;
        }
        return null;
    }

    private static String getCustomMimeTypeForCodec(String string) {
        int n2 = customMimeTypes.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            CustomMimeType customMimeType = (CustomMimeType)customMimeTypes.get(i2);
            if (!string.startsWith(customMimeType.codecPrefix)) continue;
            return customMimeType.mimeType;
        }
        return null;
    }

    public static int getEncoding(String string) {
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1556697186: {
                if (!string.equals((Object)AUDIO_TRUEHD)) break;
                n3 = 5;
                break;
            }
            case 1505942594: {
                if (!string.equals((Object)AUDIO_DTS_HD)) break;
                n3 = 4;
                break;
            }
            case 1504578661: {
                if (!string.equals((Object)AUDIO_E_AC3)) break;
                n3 = 3;
                break;
            }
            case 187078296: {
                if (!string.equals((Object)AUDIO_AC3)) break;
                n3 = 2;
                break;
            }
            case -1095064472: {
                if (!string.equals((Object)AUDIO_DTS)) break;
                n3 = 1;
                break;
            }
            case -2123537834: {
                if (!string.equals((Object)AUDIO_E_AC3_JOC)) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return 0;
            }
            case 5: {
                return 14;
            }
            case 4: {
                return 8;
            }
            case 2: {
                return 5;
            }
            case 1: {
                return 7;
            }
            case 0: 
            case 3: 
        }
        return 6;
    }

    /*
     * Exception decompiling
     */
    public static String getMediaMimeType(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl78.1 : ALOAD_3 : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    public static String getMimeTypeFromMp4ObjectType(int var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    private static String getTopLevelType(String string) {
        if (string == null) {
            return null;
        }
        int n2 = string.indexOf(47);
        if (n2 != -1) {
            return string.substring(0, n2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid mime type: ");
        stringBuilder.append(string);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static int getTrackType(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return -1;
        }
        if (MimeTypes.isAudio(string)) {
            return 1;
        }
        if (MimeTypes.isVideo(string)) {
            return 2;
        }
        if (!(MimeTypes.isText(string) || APPLICATION_CEA608.equals((Object)string) || APPLICATION_CEA708.equals((Object)string) || APPLICATION_MP4CEA608.equals((Object)string) || APPLICATION_SUBRIP.equals((Object)string) || APPLICATION_TTML.equals((Object)string) || APPLICATION_TX3G.equals((Object)string) || APPLICATION_MP4VTT.equals((Object)string) || APPLICATION_RAWCC.equals((Object)string) || APPLICATION_VOBSUB.equals((Object)string) || APPLICATION_PGS.equals((Object)string) || APPLICATION_DVBSUBS.equals((Object)string))) {
            if (!(APPLICATION_ID3.equals((Object)string) || APPLICATION_EMSG.equals((Object)string) || APPLICATION_SCTE35.equals((Object)string) || APPLICATION_CAMERA_MOTION.equals((Object)string))) {
                return MimeTypes.getTrackTypeForCustomMimeType(string);
            }
            return 4;
        }
        return 3;
    }

    private static int getTrackTypeForCustomMimeType(String string) {
        int n2 = customMimeTypes.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            CustomMimeType customMimeType = (CustomMimeType)customMimeTypes.get(i2);
            if (!string.equals((Object)customMimeType.mimeType)) continue;
            return customMimeType.trackType;
        }
        return -1;
    }

    public static int getTrackTypeOfCodec(String string) {
        return MimeTypes.getTrackType(MimeTypes.getMediaMimeType(string));
    }

    public static String getVideoMediaMimeType(String string) {
        if (string == null) {
            return null;
        }
        String[] arrstring = Util.split((String)string, (String)",");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = MimeTypes.getMediaMimeType(arrstring[i2]);
            if (string2 == null || !MimeTypes.isVideo(string2)) continue;
            return string2;
        }
        return null;
    }

    public static boolean isApplication(String string) {
        return BASE_TYPE_APPLICATION.equals((Object)MimeTypes.getTopLevelType(string));
    }

    public static boolean isAudio(String string) {
        return BASE_TYPE_AUDIO.equals((Object)MimeTypes.getTopLevelType(string));
    }

    public static boolean isText(String string) {
        return BASE_TYPE_TEXT.equals((Object)MimeTypes.getTopLevelType(string));
    }

    public static boolean isVideo(String string) {
        return BASE_TYPE_VIDEO.equals((Object)MimeTypes.getTopLevelType(string));
    }

    public static void registerCustomMimeType(String string, String string2, int n2) {
        CustomMimeType customMimeType = new CustomMimeType(string, string2, n2);
        int n3 = customMimeTypes.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ArrayList<CustomMimeType> arrayList = customMimeTypes;
            if (!string.equals((Object)((CustomMimeType)arrayList.get((int)i2)).mimeType)) continue;
            arrayList.remove(i2);
            break;
        }
        customMimeTypes.add((Object)customMimeType);
    }

    private static final class CustomMimeType {
        public final String codecPrefix;
        public final String mimeType;
        public final int trackType;

        public CustomMimeType(String string, String string2, int n2) {
            this.mimeType = string;
            this.codecPrefix = string2;
            this.trackType = n2;
        }
    }

}

