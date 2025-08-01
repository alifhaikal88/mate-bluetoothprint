/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebvttParserUtil {
    private static final Pattern COMMENT = Pattern.compile((String)"^NOTE(( |\t).*)?$");
    private static final Pattern HEADER = Pattern.compile((String)"^\ufeff?WEBVTT(( |\t).*)?$");

    private WebvttParserUtil() {
    }

    public static Matcher findNextCueHeader(ParsableByteArray parsableByteArray) {
        String string;
        while ((string = parsableByteArray.readLine()) != null) {
            if (COMMENT.matcher((CharSequence)string).matches()) {
                String string2;
                while ((string2 = parsableByteArray.readLine()) != null && !string2.isEmpty()) {
                }
                continue;
            }
            Matcher matcher = WebvttCueParser.CUE_HEADER_PATTERN.matcher((CharSequence)string);
            if (!matcher.matches()) continue;
            return matcher;
        }
        return null;
    }

    public static float parsePercentage(String string) throws NumberFormatException {
        if (string.endsWith("%")) {
            return Float.parseFloat((String)string.substring(0, -1 + string.length())) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String string) throws NumberFormatException {
        String[] arrstring = Util.splitAtFirst((String)string, (String)"\\.");
        String[] arrstring2 = Util.split((String)arrstring[0], (String)":");
        int n2 = arrstring2.length;
        long l2 = 0L;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = arrstring2[i2];
            l2 = l2 * 60L + Long.parseLong((String)string2);
        }
        long l3 = l2 * 1000L;
        if (arrstring.length == 2) {
            l3 += Long.parseLong((String)arrstring[1]);
        }
        return l3 * 1000L;
    }

    public static void validateWebvttHeaderLine(ParsableByteArray parsableByteArray) throws SubtitleDecoderException {
        String string = parsableByteArray.readLine();
        if (string != null && HEADER.matcher((CharSequence)string).matches()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected WEBVTT. Got ");
        stringBuilder.append(string);
        throw new SubtitleDecoderException(stringBuilder.toString());
    }
}

