/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.CssParser
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue$Builder
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.CssParser;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttParserUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttSubtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

public final class WebvttDecoder
extends SimpleSubtitleDecoder {
    private static final String COMMENT_START = "NOTE";
    private static final int EVENT_COMMENT = 1;
    private static final int EVENT_CUE = 3;
    private static final int EVENT_END_OF_FILE = 0;
    private static final int EVENT_NONE = -1;
    private static final int EVENT_STYLE_BLOCK = 2;
    private static final String STYLE_START = "STYLE";
    private final CssParser cssParser = new CssParser();
    private final WebvttCueParser cueParser = new WebvttCueParser();
    private final List<WebvttCssStyle> definedStyles = new ArrayList();
    private final ParsableByteArray parsableWebvttData = new ParsableByteArray();
    private final WebvttCue.Builder webvttCueBuilder = new WebvttCue.Builder();

    public WebvttDecoder() {
        super("WebvttDecoder");
    }

    private static int getNextEvent(ParsableByteArray parsableByteArray) {
        int n2 = -1;
        int n3 = 0;
        while (n2 == -1) {
            n3 = parsableByteArray.getPosition();
            String string = parsableByteArray.readLine();
            if (string == null) {
                n2 = 0;
                continue;
            }
            if (STYLE_START.equals((Object)string)) {
                n2 = 2;
                continue;
            }
            if (COMMENT_START.startsWith(string)) {
                n2 = 1;
                continue;
            }
            n2 = 3;
        }
        parsableByteArray.setPosition(n3);
        return n2;
    }

    private static void skipComment(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty((CharSequence)parsableByteArray.readLine())) {
        }
    }

    @Override
    protected final WebvttSubtitle decode(byte[] arrby, int n2, boolean bl) throws SubtitleDecoderException {
        int n3;
        this.parsableWebvttData.reset(arrby, n2);
        this.webvttCueBuilder.reset();
        this.definedStyles.clear();
        WebvttParserUtil.validateWebvttHeaderLine(this.parsableWebvttData);
        while (!TextUtils.isEmpty((CharSequence)this.parsableWebvttData.readLine())) {
        }
        ArrayList arrayList = new ArrayList();
        while ((n3 = WebvttDecoder.getNextEvent(this.parsableWebvttData)) != 0) {
            if (n3 == 1) {
                WebvttDecoder.skipComment(this.parsableWebvttData);
                continue;
            }
            if (n3 == 2) {
                if (arrayList.isEmpty()) {
                    this.parsableWebvttData.readLine();
                    WebvttCssStyle webvttCssStyle = this.cssParser.parseBlock(this.parsableWebvttData);
                    if (webvttCssStyle == null) continue;
                    this.definedStyles.add((Object)webvttCssStyle);
                    continue;
                }
                throw new SubtitleDecoderException("A style block was found after the first cue.");
            }
            if (n3 != 3 || !this.cueParser.parseCue(this.parsableWebvttData, this.webvttCueBuilder, this.definedStyles)) continue;
            arrayList.add((Object)this.webvttCueBuilder.build());
            this.webvttCueBuilder.reset();
        }
        return new WebvttSubtitle((List<WebvttCue>)arrayList);
    }
}

