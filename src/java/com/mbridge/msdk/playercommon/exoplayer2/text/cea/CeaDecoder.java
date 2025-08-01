/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Comparable
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayDeque
 *  java.util.PriorityQueue
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

abstract class CeaDecoder
implements SubtitleDecoder {
    private static final int NUM_INPUT_BUFFERS = 10;
    private static final int NUM_OUTPUT_BUFFERS = 2;
    private final ArrayDeque<CeaInputBuffer> availableInputBuffers = new ArrayDeque();
    private final ArrayDeque<SubtitleOutputBuffer> availableOutputBuffers;
    private CeaInputBuffer dequeuedInputBuffer;
    private long playbackPositionUs;
    private long queuedInputBufferCount;
    private final PriorityQueue<CeaInputBuffer> queuedInputBuffers;

    public CeaDecoder() {
        int n = 0;
        for (int i = 0; i < 10; ++i) {
            this.availableInputBuffers.add((Object)new CeaInputBuffer());
        }
        this.availableOutputBuffers = new ArrayDeque();
        while (n < 2) {
            this.availableOutputBuffers.add((Object)new CeaOutputBuffer());
            ++n;
        }
        this.queuedInputBuffers = new PriorityQueue();
    }

    private void releaseInputBuffer(CeaInputBuffer ceaInputBuffer) {
        ceaInputBuffer.clear();
        this.availableInputBuffers.add((Object)ceaInputBuffer);
    }

    protected abstract Subtitle createSubtitle();

    protected abstract void decode(SubtitleInputBuffer var1);

    public SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        CeaInputBuffer ceaInputBuffer;
        boolean bl = this.dequeuedInputBuffer == null;
        Assertions.checkState((boolean)bl);
        if (this.availableInputBuffers.isEmpty()) {
            return null;
        }
        this.dequeuedInputBuffer = ceaInputBuffer = (CeaInputBuffer)((Object)this.availableInputBuffers.pollFirst());
        return ceaInputBuffer;
    }

    public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        if (this.availableOutputBuffers.isEmpty()) {
            return null;
        }
        while (!this.queuedInputBuffers.isEmpty() && ((CeaInputBuffer)this.queuedInputBuffers.peek()).timeUs <= this.playbackPositionUs) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer)((Object)this.queuedInputBuffers.poll());
            if (ceaInputBuffer.isEndOfStream()) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer)this.availableOutputBuffers.pollFirst();
                subtitleOutputBuffer.addFlag(4);
                this.releaseInputBuffer(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            this.decode(ceaInputBuffer);
            if (this.isNewSubtitleDataAvailable()) {
                Subtitle subtitle = this.createSubtitle();
                if (!ceaInputBuffer.isDecodeOnly()) {
                    SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer)this.availableOutputBuffers.pollFirst();
                    subtitleOutputBuffer.setContent(ceaInputBuffer.timeUs, subtitle, Long.MAX_VALUE);
                    this.releaseInputBuffer(ceaInputBuffer);
                    return subtitleOutputBuffer;
                }
            }
            this.releaseInputBuffer(ceaInputBuffer);
        }
        return null;
    }

    public void flush() {
        this.queuedInputBufferCount = 0L;
        this.playbackPositionUs = 0L;
        while (!this.queuedInputBuffers.isEmpty()) {
            this.releaseInputBuffer((CeaInputBuffer)((Object)this.queuedInputBuffers.poll()));
        }
        CeaInputBuffer ceaInputBuffer = this.dequeuedInputBuffer;
        if (ceaInputBuffer != null) {
            this.releaseInputBuffer(ceaInputBuffer);
            this.dequeuedInputBuffer = null;
        }
    }

    public abstract String getName();

    protected abstract boolean isNewSubtitleDataAvailable();

    public void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        boolean bl = subtitleInputBuffer == this.dequeuedInputBuffer;
        Assertions.checkArgument((boolean)bl);
        if (subtitleInputBuffer.isDecodeOnly()) {
            this.releaseInputBuffer(this.dequeuedInputBuffer);
        } else {
            CeaInputBuffer ceaInputBuffer = this.dequeuedInputBuffer;
            long l = this.queuedInputBufferCount;
            this.queuedInputBufferCount = 1L + l;
            ceaInputBuffer.queuedInputBufferCount = l;
            this.queuedInputBuffers.add((Object)((Object)this.dequeuedInputBuffer));
        }
        this.dequeuedInputBuffer = null;
    }

    public void release() {
    }

    protected void releaseOutputBuffer(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.clear();
        this.availableOutputBuffers.add((Object)subtitleOutputBuffer);
    }

    public void setPositionUs(long l) {
        this.playbackPositionUs = l;
    }

    private static final class CeaInputBuffer
    extends SubtitleInputBuffer
    implements Comparable<CeaInputBuffer> {
        private long queuedInputBufferCount;

        private CeaInputBuffer() {
        }

        public final int compareTo(CeaInputBuffer ceaInputBuffer) {
            if (this.isEndOfStream() != ceaInputBuffer.isEndOfStream()) {
                if (this.isEndOfStream()) {
                    return 1;
                }
                return -1;
            }
            long l = this.timeUs - ceaInputBuffer.timeUs;
            if (l == 0L && (l = this.queuedInputBufferCount - ceaInputBuffer.queuedInputBufferCount) == 0L) {
                return 0;
            }
            if (l > 0L) {
                return 1;
            }
            return -1;
        }
    }

    private final class CeaOutputBuffer
    extends SubtitleOutputBuffer {
        private CeaOutputBuffer() {
        }

        public final void release() {
            CeaDecoder.this.releaseOutputBuffer(this);
        }
    }

}

