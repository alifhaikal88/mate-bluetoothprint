/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.wav.WavHeader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

final class WavHeaderReader {
    private static final String TAG = "WavHeaderReader";
    private static final int TYPE_FLOAT = 3;
    private static final int TYPE_PCM = 1;
    private static final int TYPE_WAVE_FORMAT_EXTENSIBLE = 65534;

    private WavHeaderReader() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static WavHeader peek(ExtractorInput var0) throws IOException, InterruptedException {
        Assertions.checkNotNull((Object)var0);
        var2_1 = new ParsableByteArray(16);
        if (ChunkHeader.peek((ExtractorInput)var0, (ParsableByteArray)var2_1).id != Util.getIntegerCodeForString("RIFF")) {
            return null;
        }
        var0.peekFully(var2_1.data, 0, 4);
        var2_1.setPosition(0);
        var3_2 = var2_1.readInt();
        if (var3_2 != Util.getIntegerCodeForString("WAVE")) {
            var4_3 = new StringBuilder();
            var4_3.append("Unsupported RIFF format: ");
            var4_3.append(var3_2);
            Log.e((String)"WavHeaderReader", (String)var4_3.toString());
            return null;
        }
        do {
            var8_4 = ChunkHeader.peek(var0, var2_1);
            if (var8_4.id == Util.getIntegerCodeForString("fmt ")) break;
            var0.advancePeekPosition((int)var8_4.size);
        } while (true);
        var9_5 = var8_4.size >= 16L;
        Assertions.checkState((boolean)var9_5);
        var0.peekFully(var2_1.data, 0, 16);
        var2_1.setPosition(0);
        var10_6 = var2_1.readLittleEndianUnsignedShort();
        var11_7 = var2_1.readLittleEndianUnsignedShort();
        var12_8 = var2_1.readLittleEndianUnsignedIntToInt();
        var13_9 = var2_1.readLittleEndianUnsignedIntToInt();
        var14_10 = var2_1.readLittleEndianUnsignedShort();
        var15_11 = var2_1.readLittleEndianUnsignedShort();
        var16_12 = var11_7 * var15_11 / 8;
        if (var14_10 != var16_12) {
            var17_18 = new StringBuilder();
            var17_18.append("Expected block alignment: ");
            var17_18.append(var16_12);
            var17_18.append("; got: ");
            var17_18.append(var14_10);
            var22_19 = new ParserException(var17_18.toString());
            throw var22_19;
        }
        if (var10_6 == 1) ** GOTO lbl51
        if (var10_6 == 3) {
            var31_14 = 0;
            if (var15_11 == 32) {
                var31_14 = 4;
            }
            var23_15 = var31_14;
        } else {
            if (var10_6 != 65534) {
                var32_13 = new StringBuilder();
                var32_13.append("Unsupported WAV format type: ");
                var32_13.append(var10_6);
                Log.e((String)"WavHeaderReader", (String)var32_13.toString());
                return null;
            }
lbl51: // 3 sources:
            var23_15 = Util.getPcmEncoding(var15_11);
        }
        if (var23_15 == 0) {
            var24_16 = new StringBuilder();
            var24_16.append("Unsupported WAV bit depth ");
            var24_16.append(var15_11);
            var24_16.append(" for type ");
            var24_16.append(var10_6);
            Log.e((String)"WavHeaderReader", (String)var24_16.toString());
            return null;
        }
        var0.advancePeekPosition((int)var8_4.size - 16);
        return new WavHeader(var11_7, var12_8, var13_9, var14_10, var15_11, var23_15);
    }

    public static void skipToData(ExtractorInput extractorInput, WavHeader wavHeader) throws IOException, InterruptedException {
        Assertions.checkNotNull((Object)extractorInput);
        Assertions.checkNotNull((Object)wavHeader);
        extractorInput.resetPeekPosition();
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeader = ChunkHeader.peek(extractorInput, parsableByteArray);
        while (chunkHeader.id != Util.getIntegerCodeForString("data")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring unknown WAV chunk: ");
            stringBuilder.append(chunkHeader.id);
            Log.w((String)TAG, (String)stringBuilder.toString());
            long l2 = 8L + chunkHeader.size;
            if (chunkHeader.id == Util.getIntegerCodeForString("RIFF")) {
                l2 = 12L;
            }
            if (l2 <= Integer.MAX_VALUE) {
                extractorInput.skipFully((int)l2);
                chunkHeader = ChunkHeader.peek(extractorInput, parsableByteArray);
                continue;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Chunk is too large (~2GB+) to skip; id: ");
            stringBuilder2.append(chunkHeader.id);
            throw new ParserException(stringBuilder2.toString());
        }
        extractorInput.skipFully(8);
        wavHeader.setDataBounds(extractorInput.getPosition(), chunkHeader.size);
    }

    private static final class ChunkHeader {
        public static final int SIZE_IN_BYTES = 8;
        public final int id;
        public final long size;

        private ChunkHeader(int n2, long l2) {
            this.id = n2;
            this.size = l2;
        }

        public static ChunkHeader peek(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException, InterruptedException {
            extractorInput.peekFully(parsableByteArray.data, 0, 8);
            parsableByteArray.setPosition(0);
            return new ChunkHeader(parsableByteArray.readInt(), parsableByteArray.readLittleEndianUnsignedInt());
        }
    }

}

