/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue$Builder
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.Mp4WebvttSubtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCueParser;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Mp4WebvttDecoder
extends SimpleSubtitleDecoder {
    private static final int BOX_HEADER_SIZE = 8;
    private static final int TYPE_payl = Util.getIntegerCodeForString((String)"payl");
    private static final int TYPE_sttg = Util.getIntegerCodeForString((String)"sttg");
    private static final int TYPE_vttc = Util.getIntegerCodeForString((String)"vttc");
    private final WebvttCue.Builder builder = new WebvttCue.Builder();
    private final ParsableByteArray sampleData = new ParsableByteArray();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    private static Cue parseVttCueBox(ParsableByteArray parsableByteArray, WebvttCue.Builder builder, int n2) throws SubtitleDecoderException {
        builder.reset();
        while (n2 > 0) {
            if (n2 >= 8) {
                int n3 = parsableByteArray.readInt();
                int n4 = parsableByteArray.readInt();
                int n5 = n2 - 8;
                int n6 = n3 - 8;
                String string = Util.fromUtf8Bytes((byte[])parsableByteArray.data, (int)parsableByteArray.getPosition(), (int)n6);
                parsableByteArray.skipBytes(n6);
                n2 = n5 - n6;
                if (n4 == TYPE_sttg) {
                    WebvttCueParser.parseCueSettingsList((String)string, (WebvttCue.Builder)builder);
                    continue;
                }
                if (n4 != TYPE_payl) continue;
                WebvttCueParser.parseCueText(null, (String)string.trim(), (WebvttCue.Builder)builder, (List)Collections.emptyList());
                continue;
            }
            throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
        }
        return builder.build();
    }

    @Override
    protected final Mp4WebvttSubtitle decode(byte[] arrby, int n2, boolean bl) throws SubtitleDecoderException {
        this.sampleData.reset(arrby, n2);
        ArrayList arrayList = new ArrayList();
        while (this.sampleData.bytesLeft() > 0) {
            if (this.sampleData.bytesLeft() >= 8) {
                int n3 = this.sampleData.readInt();
                if (this.sampleData.readInt() == TYPE_vttc) {
                    arrayList.add((Object)Mp4WebvttDecoder.parseVttCueBox(this.sampleData, this.builder, n3 - 8));
                    continue;
                }
                this.sampleData.skipBytes(n3 - 8);
                continue;
            }
            throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
        }
        return new Mp4WebvttSubtitle((List<Cue>)arrayList);
    }
}

