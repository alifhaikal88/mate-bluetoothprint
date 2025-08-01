/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Point
 *  android.media.MediaCodecInfo
 *  android.media.MediaCodecInfo$AudioCapabilities
 *  android.media.MediaCodecInfo$CodecCapabilities
 *  android.media.MediaCodecInfo$CodecProfileLevel
 *  android.media.MediaCodecInfo$VideoCapabilities
 *  android.util.Log
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class MediaCodecInfo {
    public static final int MAX_SUPPORTED_INSTANCES_UNKNOWN = -1;
    public static final String TAG = "MediaCodecInfo";
    public final boolean adaptive;
    public final MediaCodecInfo.CodecCapabilities capabilities;
    public final String mimeType;
    public final String name;
    public final boolean passthrough;
    public final boolean secure;
    public final boolean tunneling;

    private MediaCodecInfo(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean bl, boolean bl2, boolean bl3) {
        this.name = (String)Assertions.checkNotNull((Object)string2);
        this.mimeType = string3;
        this.capabilities = codecCapabilities;
        this.passthrough = bl;
        boolean bl4 = true;
        boolean bl5 = !bl2 && codecCapabilities != null && MediaCodecInfo.isAdaptive(codecCapabilities);
        this.adaptive = bl5;
        boolean bl6 = codecCapabilities != null && MediaCodecInfo.isTunneling(codecCapabilities);
        this.tunneling = bl6;
        if (!(bl3 || codecCapabilities != null && MediaCodecInfo.isSecure(codecCapabilities))) {
            bl4 = false;
        }
        this.secure = bl4;
    }

    private static int adjustMaxInputChannelCount(String string2, String string3, int n2) {
        if (n2 <= 1) {
            if (Util.SDK_INT >= 26 && n2 > 0) {
                return n2;
            }
            if (!("audio/mpeg".equals((Object)string3) || "audio/3gpp".equals((Object)string3) || "audio/amr-wb".equals((Object)string3) || "audio/mp4a-latm".equals((Object)string3) || "audio/vorbis".equals((Object)string3) || "audio/opus".equals((Object)string3) || "audio/raw".equals((Object)string3) || "audio/flac".equals((Object)string3) || "audio/g711-alaw".equals((Object)string3) || "audio/g711-mlaw".equals((Object)string3))) {
                if ("audio/gsm".equals((Object)string3)) {
                    return n2;
                }
                int n3 = "audio/ac3".equals((Object)string3) ? 6 : ("audio/eac3".equals((Object)string3) ? 16 : 30);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AssumedMaxChannelAdjustment: ");
                stringBuilder.append(string2);
                stringBuilder.append(", [");
                stringBuilder.append(n2);
                stringBuilder.append(" to ");
                stringBuilder.append(n3);
                stringBuilder.append("]");
                Log.w((String)TAG, (String)stringBuilder.toString());
                return n3;
            }
        }
        return n2;
    }

    private static boolean areSizeAndRateSupportedV21(MediaCodecInfo.VideoCapabilities videoCapabilities, int n2, int n3, double d2) {
        if (d2 != -1.0 && !(d2 <= 0.0)) {
            return videoCapabilities.areSizeAndRateSupported(n2, n3, d2);
        }
        return videoCapabilities.isSizeSupported(n2, n3);
    }

    private static int getMaxSupportedInstancesV23(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }

    private static boolean isAdaptive(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.SDK_INT >= 19 && MediaCodecInfo.isAdaptiveV19(codecCapabilities);
    }

    private static boolean isAdaptiveV19(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean isSecure(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.SDK_INT >= 21 && MediaCodecInfo.isSecureV21(codecCapabilities);
    }

    private static boolean isSecureV21(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean isTunneling(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.SDK_INT >= 21 && MediaCodecInfo.isTunnelingV21(codecCapabilities);
    }

    private static boolean isTunnelingV21(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void logAssumedSupport(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AssumedSupport [");
        stringBuilder.append(string2);
        stringBuilder.append("] [");
        stringBuilder.append(this.name);
        stringBuilder.append(", ");
        stringBuilder.append(this.mimeType);
        stringBuilder.append("] [");
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append("]");
        Log.d((String)TAG, (String)stringBuilder.toString());
    }

    private void logNoSupport(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NoSupport [");
        stringBuilder.append(string2);
        stringBuilder.append("] [");
        stringBuilder.append(this.name);
        stringBuilder.append(", ");
        stringBuilder.append(this.mimeType);
        stringBuilder.append("] [");
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append("]");
        Log.d((String)TAG, (String)stringBuilder.toString());
    }

    public static MediaCodecInfo newInstance(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo mediaCodecInfo = new MediaCodecInfo(string2, string3, codecCapabilities, false, false, false);
        return mediaCodecInfo;
    }

    public static MediaCodecInfo newInstance(String string2, String string3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean bl, boolean bl2) {
        MediaCodecInfo mediaCodecInfo = new MediaCodecInfo(string2, string3, codecCapabilities, false, bl, bl2);
        return mediaCodecInfo;
    }

    public static MediaCodecInfo newPassthroughInstance(String string2) {
        MediaCodecInfo mediaCodecInfo = new MediaCodecInfo(string2, null, null, true, false, false);
        return mediaCodecInfo;
    }

    public final Point alignVideoSizeV21(int n2, int n3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null) {
            this.logNoSupport("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            this.logNoSupport("align.vCaps");
            return null;
        }
        int n4 = videoCapabilities.getWidthAlignment();
        int n5 = videoCapabilities.getHeightAlignment();
        return new Point(n4 * Util.ceilDivide(n2, n4), n5 * Util.ceilDivide(n3, n5));
    }

    public final int getMaxSupportedInstances() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (Util.SDK_INT >= 23 && (codecCapabilities = this.capabilities) != null) {
            return MediaCodecInfo.getMaxSupportedInstancesV23(codecCapabilities);
        }
        return -1;
    }

    public final MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities != null && codecCapabilities.profileLevels != null) {
            return this.capabilities.profileLevels;
        }
        return new MediaCodecInfo.CodecProfileLevel[0];
    }

    public final boolean isAudioChannelCountSupportedV21(int n2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null) {
            this.logNoSupport("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            this.logNoSupport("channelCount.aCaps");
            return false;
        }
        if (MediaCodecInfo.adjustMaxInputChannelCount(this.name, this.mimeType, audioCapabilities.getMaxInputChannelCount()) < n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("channelCount.support, ");
            stringBuilder.append(n2);
            this.logNoSupport(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public final boolean isAudioSampleRateSupportedV21(int n2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null) {
            this.logNoSupport("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            this.logNoSupport("sampleRate.aCaps");
            return false;
        }
        if (!audioCapabilities.isSampleRateSupported(n2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sampleRate.support, ");
            stringBuilder.append(n2);
            this.logNoSupport(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public final boolean isCodecSupported(String string2) {
        if (string2 != null) {
            if (this.mimeType == null) {
                return true;
            }
            String string3 = MimeTypes.getMediaMimeType(string2);
            if (string3 == null) {
                return true;
            }
            if (!this.mimeType.equals((Object)string3)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("codec.mime ");
                stringBuilder.append(string2);
                stringBuilder.append(", ");
                stringBuilder.append(string3);
                this.logNoSupport(stringBuilder.toString());
                return false;
            }
            Pair<Integer, Integer> pair = MediaCodecUtil.getCodecProfileAndLevel(string2);
            if (pair == null) {
                return true;
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : this.getProfileLevels()) {
                if (codecProfileLevel.profile != (Integer)pair.first || codecProfileLevel.level < (Integer)pair.second) continue;
                return true;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("codec.profileLevel, ");
            stringBuilder.append(string2);
            stringBuilder.append(", ");
            stringBuilder.append(string3);
            this.logNoSupport(stringBuilder.toString());
            return false;
        }
        return true;
    }

    public final boolean isVideoSizeAndRateSupportedV21(int n2, int n3, double d2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null) {
            this.logNoSupport("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            this.logNoSupport("sizeAndRate.vCaps");
            return false;
        }
        if (!MediaCodecInfo.areSizeAndRateSupportedV21(videoCapabilities, n2, n3, d2)) {
            if (n2 < n3 && MediaCodecInfo.areSizeAndRateSupportedV21(videoCapabilities, n3, n2, d2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("sizeAndRate.rotated, ");
                stringBuilder.append(n2);
                stringBuilder.append("x");
                stringBuilder.append(n3);
                stringBuilder.append("x");
                stringBuilder.append(d2);
                this.logAssumedSupport(stringBuilder.toString());
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("sizeAndRate.support, ");
                stringBuilder.append(n2);
                stringBuilder.append("x");
                stringBuilder.append(n3);
                stringBuilder.append("x");
                stringBuilder.append(d2);
                this.logNoSupport(stringBuilder.toString());
                return false;
            }
        }
        return true;
    }
}

