/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.text.SpannableStringBuilder
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.AlignmentSpan
 *  android.text.style.AlignmentSpan$Standard
 *  android.text.style.BackgroundColorSpan
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.RelativeSizeSpan
 *  android.text.style.StrikethroughSpan
 *  android.text.style.StyleSpan
 *  android.text.style.TypefaceSpan
 *  android.text.style.UnderlineSpan
 *  com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle;
import java.util.Map;

final class TtmlRenderUtil {
    private TtmlRenderUtil() {
    }

    public static void applyStylesToSpan(SpannableStringBuilder spannableStringBuilder, int n2, int n3, TtmlStyle ttmlStyle) {
        int n4;
        if (ttmlStyle.getStyle() != -1) {
            spannableStringBuilder.setSpan((Object)new StyleSpan(ttmlStyle.getStyle()), n2, n3, 33);
        }
        if (ttmlStyle.isLinethrough()) {
            spannableStringBuilder.setSpan((Object)new StrikethroughSpan(), n2, n3, 33);
        }
        if (ttmlStyle.isUnderline()) {
            spannableStringBuilder.setSpan((Object)new UnderlineSpan(), n2, n3, 33);
        }
        if (ttmlStyle.hasFontColor()) {
            spannableStringBuilder.setSpan((Object)new ForegroundColorSpan(ttmlStyle.getFontColor()), n2, n3, 33);
        }
        if (ttmlStyle.hasBackgroundColor()) {
            spannableStringBuilder.setSpan((Object)new BackgroundColorSpan(ttmlStyle.getBackgroundColor()), n2, n3, 33);
        }
        if (ttmlStyle.getFontFamily() != null) {
            spannableStringBuilder.setSpan((Object)new TypefaceSpan(ttmlStyle.getFontFamily()), n2, n3, 33);
        }
        if (ttmlStyle.getTextAlign() != null) {
            spannableStringBuilder.setSpan((Object)new AlignmentSpan.Standard(ttmlStyle.getTextAlign()), n2, n3, 33);
        }
        if ((n4 = ttmlStyle.getFontSizeUnit()) != 1) {
            if (n4 != 2) {
                if (n4 != 3) {
                    return;
                }
                spannableStringBuilder.setSpan((Object)new RelativeSizeSpan(ttmlStyle.getFontSize() / 100.0f), n2, n3, 33);
                return;
            }
            spannableStringBuilder.setSpan((Object)new RelativeSizeSpan(ttmlStyle.getFontSize()), n2, n3, 33);
            return;
        }
        spannableStringBuilder.setSpan((Object)new AbsoluteSizeSpan((int)ttmlStyle.getFontSize(), true), n2, n3, 33);
    }

    static String applyTextElementSpacePolicy(String string) {
        return string.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    static void endParagraph(SpannableStringBuilder spannableStringBuilder) {
        int n2;
        for (n2 = -1 + spannableStringBuilder.length(); n2 >= 0 && spannableStringBuilder.charAt(n2) == ' '; --n2) {
        }
        if (n2 >= 0 && spannableStringBuilder.charAt(n2) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    public static TtmlStyle resolveStyle(TtmlStyle ttmlStyle, String[] arrstring, Map<String, TtmlStyle> map) {
        int n2;
        if (ttmlStyle == null && arrstring == null) {
            return null;
        }
        if (ttmlStyle == null && arrstring.length == 1) {
            return (TtmlStyle)map.get((Object)arrstring[0]);
        }
        if (ttmlStyle == null && arrstring.length > 1) {
            TtmlStyle ttmlStyle2 = new TtmlStyle();
            int n3 = arrstring.length;
            for (n2 = 0; n2 < n3; ++n2) {
                ttmlStyle2.chain((TtmlStyle)map.get((Object)arrstring[n2]));
            }
            return ttmlStyle2;
        }
        if (ttmlStyle != null && arrstring != null && arrstring.length == 1) {
            return ttmlStyle.chain((TtmlStyle)map.get((Object)arrstring[0]));
        }
        if (ttmlStyle != null && arrstring != null && arrstring.length > 1) {
            int n4 = arrstring.length;
            while (n2 < n4) {
                ttmlStyle.chain((TtmlStyle)map.get((Object)arrstring[n2]));
                ++n2;
            }
        }
        return ttmlStyle;
    }
}

