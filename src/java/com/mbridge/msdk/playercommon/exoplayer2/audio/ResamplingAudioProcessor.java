/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor$UnhandledFormatException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

final class ResamplingAudioProcessor
implements AudioProcessor {
    private ByteBuffer buffer = EMPTY_BUFFER;
    private int channelCount = -1;
    private int encoding = 0;
    private boolean inputEnded;
    private ByteBuffer outputBuffer = EMPTY_BUFFER;
    private int sampleRateHz = -1;

    public final boolean configure(int n2, int n3, int n4) throws AudioProcessor.UnhandledFormatException {
        if (n4 != 3 && n4 != 2 && n4 != Integer.MIN_VALUE && n4 != 1073741824) {
            throw new AudioProcessor.UnhandledFormatException(n2, n3, n4);
        }
        if (this.sampleRateHz == n2 && this.channelCount == n3 && this.encoding == n4) {
            return false;
        }
        this.sampleRateHz = n2;
        this.channelCount = n3;
        this.encoding = n4;
        return true;
    }

    public final void flush() {
        this.outputBuffer = EMPTY_BUFFER;
        this.inputEnded = false;
    }

    public final ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = EMPTY_BUFFER;
        return byteBuffer;
    }

    public final int getOutputChannelCount() {
        return this.channelCount;
    }

    public final int getOutputEncoding() {
        return 2;
    }

    public final int getOutputSampleRateHz() {
        return this.sampleRateHz;
    }

    public final boolean isActive() {
        int n2 = this.encoding;
        return n2 != 0 && n2 != 2;
    }

    public final boolean isEnded() {
        return this.inputEnded && this.outputBuffer == EMPTY_BUFFER;
    }

    public final void queueEndOfStream() {
        this.inputEnded = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void queueInput(ByteBuffer byteBuffer) {
        int n2;
        int n3;
        int n4;
        block11 : {
            int n5;
            block10 : {
                block9 : {
                    n2 = byteBuffer.position();
                    n3 = byteBuffer.limit();
                    n5 = n3 - n2;
                    int n6 = this.encoding;
                    if (n6 == Integer.MIN_VALUE) break block9;
                    if (n6 == 3) break block10;
                    if (n6 != 1073741824) throw new IllegalStateException();
                    n4 = n5 / 2;
                    break block11;
                }
                n5 /= 3;
            }
            n4 = n5 * 2;
        }
        if (this.buffer.capacity() < n4) {
            this.buffer = ByteBuffer.allocateDirect((int)n4).order(ByteOrder.nativeOrder());
        } else {
            this.buffer.clear();
        }
        int n7 = this.encoding;
        if (n7 != Integer.MIN_VALUE) {
            if (n7 != 3) {
                if (n7 != 1073741824) throw new IllegalStateException();
                while (n2 < n3) {
                    this.buffer.put(byteBuffer.get(n2 + 2));
                    this.buffer.put(byteBuffer.get(n2 + 3));
                    n2 += 4;
                }
            } else {
                while (n2 < n3) {
                    this.buffer.put((byte)0);
                    this.buffer.put((byte)(-128 + (255 & byteBuffer.get(n2))));
                    ++n2;
                }
            }
        } else {
            while (n2 < n3) {
                this.buffer.put(byteBuffer.get(n2 + 1));
                this.buffer.put(byteBuffer.get(n2 + 2));
                n2 += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    public final void reset() {
        this.flush();
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.encoding = 0;
        this.buffer = EMPTY_BUFFER;
    }
}

