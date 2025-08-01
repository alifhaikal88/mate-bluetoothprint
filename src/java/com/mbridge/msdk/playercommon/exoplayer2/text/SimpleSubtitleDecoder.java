/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleOutputBuffer
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.text;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import java.nio.ByteBuffer;

public abstract class SimpleSubtitleDecoder
extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException>
implements SubtitleDecoder {
    private final String name;

    protected SimpleSubtitleDecoder(String string) {
        super((DecoderInputBuffer[])new SubtitleInputBuffer[2], (OutputBuffer[])new SubtitleOutputBuffer[2]);
        this.name = string;
        this.setInitialInputBufferSize(1024);
    }

    @Override
    protected final SubtitleInputBuffer createInputBuffer() {
        return new SubtitleInputBuffer();
    }

    @Override
    protected final SubtitleOutputBuffer createOutputBuffer() {
        return new SimpleSubtitleOutputBuffer(this);
    }

    @Override
    protected final SubtitleDecoderException createUnexpectedDecodeException(Throwable throwable) {
        return new SubtitleDecoderException("Unexpected decode error", throwable);
    }

    @Override
    protected abstract Subtitle decode(byte[] var1, int var2, boolean var3) throws SubtitleDecoderException;

    @Override
    protected final SubtitleDecoderException decode(SubtitleInputBuffer subtitleInputBuffer, SubtitleOutputBuffer subtitleOutputBuffer, boolean bl) {
        try {
            ByteBuffer byteBuffer = subtitleInputBuffer.data;
            Subtitle subtitle = this.decode(byteBuffer.array(), byteBuffer.limit(), bl);
            subtitleOutputBuffer.setContent(subtitleInputBuffer.timeUs, subtitle, subtitleInputBuffer.subsampleOffsetUs);
            subtitleOutputBuffer.clearFlag(Integer.MIN_VALUE);
            return null;
        }
        catch (SubtitleDecoderException subtitleDecoderException) {
            return subtitleDecoderException;
        }
    }

    @Override
    public final String getName() {
        return this.name;
    }

    @Override
    protected final void releaseOutputBuffer(SubtitleOutputBuffer subtitleOutputBuffer) {
        super.releaseOutputBuffer(subtitleOutputBuffer);
    }

    @Override
    public void setPositionUs(long l2) {
    }
}

