/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.Layout;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class WebvttCssStyle {
    public static final int FONT_SIZE_UNIT_EM = 2;
    public static final int FONT_SIZE_UNIT_PERCENT = 3;
    public static final int FONT_SIZE_UNIT_PIXEL = 1;
    private static final int OFF = 0;
    private static final int ON = 1;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int UNSPECIFIED = -1;
    private int backgroundColor;
    private int bold;
    private int fontColor;
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;
    private int italic;
    private int linethrough;
    private List<String> targetClasses;
    private String targetId;
    private String targetTag;
    private String targetVoice;
    private Layout.Alignment textAlign;
    private int underline;

    public WebvttCssStyle() {
        this.reset();
    }

    private static int updateScoreForMatch(int n2, String string, String string2, int n3) {
        if (!string.isEmpty()) {
            int n4 = -1;
            if (n2 == n4) {
                return n2;
            }
            if (string.equals((Object)string2)) {
                n4 = n2 + n3;
            }
            return n4;
        }
        return n2;
    }

    public final void cascadeFrom(WebvttCssStyle webvttCssStyle) {
        int n2;
        String string;
        int n3;
        if (webvttCssStyle.hasFontColor) {
            this.setFontColor(webvttCssStyle.fontColor);
        }
        if ((n2 = webvttCssStyle.bold) != -1) {
            this.bold = n2;
        }
        if ((n3 = webvttCssStyle.italic) != -1) {
            this.italic = n3;
        }
        if ((string = webvttCssStyle.fontFamily) != null) {
            this.fontFamily = string;
        }
        if (this.linethrough == -1) {
            this.linethrough = webvttCssStyle.linethrough;
        }
        if (this.underline == -1) {
            this.underline = webvttCssStyle.underline;
        }
        if (this.textAlign == null) {
            this.textAlign = webvttCssStyle.textAlign;
        }
        if (this.fontSizeUnit == -1) {
            this.fontSizeUnit = webvttCssStyle.fontSizeUnit;
            this.fontSize = webvttCssStyle.fontSize;
        }
        if (webvttCssStyle.hasBackgroundColor) {
            this.setBackgroundColor(webvttCssStyle.backgroundColor);
        }
    }

    public final int getBackgroundColor() {
        if (this.hasBackgroundColor) {
            return this.backgroundColor;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public final int getFontColor() {
        if (this.hasFontColor) {
            return this.fontColor;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final int getFontSizeUnit() {
        return this.fontSizeUnit;
    }

    public final int getSpecificityScore(String string, String string2, String[] arrstring, String string3) {
        if (this.targetId.isEmpty() && this.targetTag.isEmpty() && this.targetClasses.isEmpty() && this.targetVoice.isEmpty()) {
            return (int)string2.isEmpty();
        }
        int n2 = WebvttCssStyle.updateScoreForMatch(WebvttCssStyle.updateScoreForMatch(WebvttCssStyle.updateScoreForMatch(0, this.targetId, string, 1073741824), this.targetTag, string2, 2), this.targetVoice, string3, 4);
        if (n2 != -1) {
            if (!Arrays.asList((Object[])arrstring).containsAll(this.targetClasses)) {
                return 0;
            }
            return n2 + 4 * this.targetClasses.size();
        }
        return 0;
    }

    public final int getStyle() {
        int n2 = this.bold;
        if (n2 == -1 && this.italic == -1) {
            return -1;
        }
        int n3 = n2 == 1 ? 1 : 0;
        int n4 = this.italic;
        int n5 = 0;
        if (n4 == 1) {
            n5 = 2;
        }
        return n3 | n5;
    }

    public final Layout.Alignment getTextAlign() {
        return this.textAlign;
    }

    public final boolean hasBackgroundColor() {
        return this.hasBackgroundColor;
    }

    public final boolean hasFontColor() {
        return this.hasFontColor;
    }

    public final boolean isLinethrough() {
        return this.linethrough == 1;
    }

    public final boolean isUnderline() {
        return this.underline == 1;
    }

    public final void reset() {
        this.targetId = "";
        this.targetTag = "";
        this.targetClasses = Collections.emptyList();
        this.targetVoice = "";
        this.fontFamily = null;
        this.hasFontColor = false;
        this.hasBackgroundColor = false;
        this.linethrough = -1;
        this.underline = -1;
        this.bold = -1;
        this.italic = -1;
        this.fontSizeUnit = -1;
        this.textAlign = null;
    }

    public final WebvttCssStyle setBackgroundColor(int n2) {
        this.backgroundColor = n2;
        this.hasBackgroundColor = true;
        return this;
    }

    public final WebvttCssStyle setBold(boolean bl) {
        this.bold = bl ? 1 : 0;
        return this;
    }

    public final WebvttCssStyle setFontColor(int n2) {
        this.fontColor = n2;
        this.hasFontColor = true;
        return this;
    }

    public final WebvttCssStyle setFontFamily(String string) {
        this.fontFamily = Util.toLowerInvariant((String)string);
        return this;
    }

    public final WebvttCssStyle setFontSize(float f2) {
        this.fontSize = f2;
        return this;
    }

    public final WebvttCssStyle setFontSizeUnit(short s) {
        this.fontSizeUnit = s;
        return this;
    }

    public final WebvttCssStyle setItalic(boolean bl) {
        this.italic = bl ? 1 : 0;
        return this;
    }

    public final WebvttCssStyle setLinethrough(boolean bl) {
        this.linethrough = bl ? 1 : 0;
        return this;
    }

    public final void setTargetClasses(String[] arrstring) {
        this.targetClasses = Arrays.asList((Object[])arrstring);
    }

    public final void setTargetId(String string) {
        this.targetId = string;
    }

    public final void setTargetTagName(String string) {
        this.targetTag = string;
    }

    public final void setTargetVoice(String string) {
        this.targetVoice = string;
    }

    public final WebvttCssStyle setTextAlign(Layout.Alignment alignment) {
        this.textAlign = alignment;
        return this;
    }

    public final WebvttCssStyle setUnderline(boolean bl) {
        this.underline = bl ? 1 : 0;
        return this;
    }

    public static @interface FontSizeUnit {
    }

    private static @interface OptionalBoolean {
    }

    public static @interface StyleFlags {
    }

}

