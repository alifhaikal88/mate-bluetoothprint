/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import java.lang.annotation.Annotation;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class SilenceSkippingAudioProcessor
implements AudioProcessor {
    private static final long MINIMUM_SILENCE_DURATION_US = 150000L;
    private static final long PADDING_SILENCE_US = 20000L;
    private static final short SILENCE_THRESHOLD_LEVEL = 1024;
    private static final byte SILENCE_THRESHOLD_LEVEL_MSB = 4;
    private static final int STATE_MAYBE_SILENT = 1;
    private static final int STATE_NOISY = 0;
    private static final int STATE_SILENT = 2;
    private ByteBuffer buffer = EMPTY_BUFFER;
    private int bytesPerFrame;
    private int channelCount = -1;
    private boolean enabled;
    private boolean hasOutputNoise;
    private boolean inputEnded;
    private byte[] maybeSilenceBuffer = new byte[0];
    private int maybeSilenceBufferSize;
    private ByteBuffer outputBuffer = EMPTY_BUFFER;
    private byte[] paddingBuffer = new byte[0];
    private int paddingSize;
    private int sampleRateHz = -1;
    private long skippedFrames;
    private int state;

    private int durationUsToFrames(long l2) {
        return (int)(l2 * (long)this.sampleRateHz / 1000000L);
    }

    private int findNoiseLimit(ByteBuffer byteBuffer) {
        for (int i2 = -1 + byteBuffer.limit(); i2 >= byteBuffer.position(); i2 -= 2) {
            if (Math.abs((int)byteBuffer.get(i2)) <= 4) continue;
            int n2 = this.bytesPerFrame;
            return n2 + n2 * (i2 / n2);
        }
        return byteBuffer.position();
    }

    private int findNoisePosition(ByteBuffer byteBuffer) {
        for (int i2 = 1 + byteBuffer.position(); i2 < byteBuffer.limit(); i2 += 2) {
            if (Math.abs((int)byteBuffer.get(i2)) <= 4) continue;
            int n2 = this.bytesPerFrame;
            return n2 * (i2 / n2);
        }
        return byteBuffer.limit();
    }

    private void output(ByteBuffer byteBuffer) {
        this.prepareForOutput(byteBuffer.remaining());
        this.buffer.put(byteBuffer);
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    private void output(byte[] arrby, int n2) {
        this.prepareForOutput(n2);
        this.buffer.put(arrby, 0, n2);
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    private void prepareForOutput(int n2) {
        if (this.buffer.capacity() < n2) {
            this.buffer = ByteBuffer.allocateDirect((int)n2).order(ByteOrder.nativeOrder());
        } else {
            this.buffer.clear();
        }
        if (n2 > 0) {
            this.hasOutputNoise = true;
        }
    }

    private void processMaybeSilence(ByteBuffer byteBuffer) {
        int n2;
        int n3 = byteBuffer.limit();
        int n4 = this.findNoisePosition(byteBuffer);
        int n5 = n4 - byteBuffer.position();
        byte[] arrby = this.maybeSilenceBuffer;
        int n6 = arrby.length;
        int n7 = this.maybeSilenceBufferSize;
        int n8 = n6 - n7;
        if (n4 < n3 && n5 < n8) {
            this.output(arrby, n7);
            this.maybeSilenceBufferSize = 0;
            this.state = 0;
            return;
        }
        int n9 = Math.min((int)n5, (int)n8);
        byteBuffer.limit(n9 + byteBuffer.position());
        byteBuffer.get(this.maybeSilenceBuffer, this.maybeSilenceBufferSize, n9);
        this.maybeSilenceBufferSize = n2 = n9 + this.maybeSilenceBufferSize;
        byte[] arrby2 = this.maybeSilenceBuffer;
        if (n2 == arrby2.length) {
            if (this.hasOutputNoise) {
                this.output(arrby2, this.paddingSize);
                this.skippedFrames += (long)((this.maybeSilenceBufferSize - 2 * this.paddingSize) / this.bytesPerFrame);
            } else {
                this.skippedFrames += (long)((n2 - this.paddingSize) / this.bytesPerFrame);
            }
            this.updatePaddingBuffer(byteBuffer, this.maybeSilenceBuffer, this.maybeSilenceBufferSize);
            this.maybeSilenceBufferSize = 0;
            this.state = 2;
        }
        byteBuffer.limit(n3);
    }

    private void processNoisy(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.limit();
        byteBuffer.limit(Math.min((int)n2, (int)(byteBuffer.position() + this.maybeSilenceBuffer.length)));
        int n3 = this.findNoiseLimit(byteBuffer);
        if (n3 == byteBuffer.position()) {
            this.state = 1;
        } else {
            byteBuffer.limit(n3);
            this.output(byteBuffer);
        }
        byteBuffer.limit(n2);
    }

    private void processSilence(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.limit();
        int n3 = this.findNoisePosition(byteBuffer);
        byteBuffer.limit(n3);
        this.skippedFrames += (long)(byteBuffer.remaining() / this.bytesPerFrame);
        this.updatePaddingBuffer(byteBuffer, this.paddingBuffer, this.paddingSize);
        if (n3 < n2) {
            this.output(this.paddingBuffer, this.paddingSize);
            this.state = 0;
            byteBuffer.limit(n2);
        }
    }

    private void updatePaddingBuffer(ByteBuffer byteBuffer, byte[] arrby, int n2) {
        int n3 = Math.min((int)byteBuffer.remaining(), (int)this.paddingSize);
        int n4 = this.paddingSize - n3;
        System.arraycopy((Object)arrby, (int)(n2 - n4), (Object)this.paddingBuffer, (int)0, (int)n4);
        byteBuffer.position(byteBuffer.limit() - n3);
        byteBuffer.get(this.paddingBuffer, n4, n3);
    }

    @Override
    public final boolean configure(int n2, int n3, int n4) throws AudioProcessor.UnhandledFormatException {
        if (n4 == 2) {
            if (this.sampleRateHz == n2 && this.channelCount == n3) {
                return false;
            }
            this.sampleRateHz = n2;
            this.channelCount = n3;
            this.bytesPerFrame = n3 * 2;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(n2, n3, n4);
    }

    @Override
    public final void flush() {
        if (this.isActive()) {
            int n2;
            int n3 = this.durationUsToFrames(150000L) * this.bytesPerFrame;
            if (this.maybeSilenceBuffer.length != n3) {
                this.maybeSilenceBuffer = new byte[n3];
            }
            this.paddingSize = n2 = this.durationUsToFrames(20000L) * this.bytesPerFrame;
            if (this.paddingBuffer.length != n2) {
                this.paddingBuffer = new byte[n2];
            }
        }
        this.state = 0;
        this.outputBuffer = EMPTY_BUFFER;
        this.inputEnded = false;
        this.skippedFrames = 0L;
        this.maybeSilenceBufferSize = 0;
        this.hasOutputNoise = false;
    }

    @Override
    public final ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = EMPTY_BUFFER;
        return byteBuffer;
    }

    @Override
    public final int getOutputChannelCount() {
        return this.channelCount;
    }

    @Override
    public final int getOutputEncoding() {
        return 2;
    }

    @Override
    public final int getOutputSampleRateHz() {
        return this.sampleRateHz;
    }

    public final long getSkippedFrames() {
        return this.skippedFrames;
    }

    @Override
    public final boolean isActive() {
        return this.sampleRateHz != -1 && this.enabled;
    }

    @Override
    public final boolean isEnded() {
        return this.inputEnded && this.outputBuffer == EMPTY_BUFFER;
    }

    @Override
    public final void queueEndOfStream() {
        this.inputEnded = true;
        int n2 = this.maybeSilenceBufferSize;
        if (n2 > 0) {
            this.output(this.maybeSilenceBuffer, n2);
        }
        if (!this.hasOutputNoise) {
            this.skippedFrames += (long)(this.paddingSize / this.bytesPerFrame);
        }
    }

    @Override
    public final void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.outputBuffer.hasRemaining()) {
            int n2 = this.state;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        this.processSilence(byteBuffer);
                        continue;
                    }
                    throw new IllegalStateException();
                }
                this.processMaybeSilence(byteBuffer);
                continue;
            }
            this.processNoisy(byteBuffer);
        }
    }

    @Override
    public final void reset() {
        this.enabled = false;
        this.flush();
        this.buffer = EMPTY_BUFFER;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.paddingSize = 0;
        this.maybeSilenceBuffer = new byte[0];
        this.paddingBuffer = new byte[0];
    }

    public final void setEnabled(boolean bl) {
        this.enabled = bl;
        this.flush();
    }

    private static @interface State {
    }

}

