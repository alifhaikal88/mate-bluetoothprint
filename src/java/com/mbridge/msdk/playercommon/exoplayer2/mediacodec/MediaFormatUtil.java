/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaFormat
 *  com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.media.MediaFormat;
import com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

public final class MediaFormatUtil {
    private MediaFormatUtil() {
    }

    public static void maybeSetByteBuffer(MediaFormat mediaFormat, String string, byte[] arrby) {
        if (arrby != null) {
            mediaFormat.setByteBuffer(string, ByteBuffer.wrap((byte[])arrby));
        }
    }

    public static void maybeSetColorInfo(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, "color-transfer", colorInfo.colorTransfer);
            MediaFormatUtil.maybeSetInteger(mediaFormat, "color-standard", colorInfo.colorSpace);
            MediaFormatUtil.maybeSetInteger(mediaFormat, "color-range", colorInfo.colorRange);
            MediaFormatUtil.maybeSetByteBuffer(mediaFormat, "hdr-static-info", colorInfo.hdrStaticInfo);
        }
    }

    public static void maybeSetFloat(MediaFormat mediaFormat, String string, float f2) {
        if (f2 != -1.0f) {
            mediaFormat.setFloat(string, f2);
        }
    }

    public static void maybeSetInteger(MediaFormat mediaFormat, String string, int n2) {
        if (n2 != -1) {
            mediaFormat.setInteger(string, n2);
        }
    }

    public static void setCsdBuffers(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i2 = 0; i2 < list.size(); ++i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("csd-");
            stringBuilder.append(i2);
            mediaFormat.setByteBuffer(stringBuilder.toString(), ByteBuffer.wrap((byte[])((byte[])list.get(i2))));
        }
    }

    public static void setString(MediaFormat mediaFormat, String string, String string2) {
        mediaFormat.setString(string, string2);
    }
}

