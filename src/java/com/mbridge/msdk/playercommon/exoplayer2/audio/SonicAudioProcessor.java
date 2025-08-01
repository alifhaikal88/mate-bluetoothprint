/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor$UnhandledFormatException
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.Sonic
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.nio.ShortBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Sonic;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

public final class SonicAudioProcessor
implements AudioProcessor {
    private static final float CLOSE_THRESHOLD = 0.01f;
    public static final float MAXIMUM_PITCH = 8.0f;
    public static final float MAXIMUM_SPEED = 8.0f;
    public static final float MINIMUM_PITCH = 0.1f;
    public static final float MINIMUM_SPEED = 0.1f;
    private static final int MIN_BYTES_FOR_SPEEDUP_CALCULATION = 1024;
    public static final int SAMPLE_RATE_NO_CHANGE = -1;
    private ByteBuffer buffer;
    private int channelCount = -1;
    private long inputBytes;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private long outputBytes;
    private int outputSampleRateHz = -1;
    private int pendingOutputSampleRateHz;
    private float pitch = 1.0f;
    private int sampleRateHz = -1;
    private ShortBuffer shortBuffer;
    private Sonic sonic;
    private float speed = 1.0f;

    public SonicAudioProcessor() {
        ByteBuffer byteBuffer;
        this.buffer = byteBuffer = EMPTY_BUFFER;
        this.shortBuffer = byteBuffer.asShortBuffer();
        this.outputBuffer = EMPTY_BUFFER;
        this.pendingOutputSampleRateHz = -1;
    }

    public final boolean configure(int n2, int n3, int n4) throws AudioProcessor.UnhandledFormatException {
        if (n4 == 2) {
            int n5 = this.pendingOutputSampleRateHz;
            if (n5 == -1) {
                n5 = n2;
            }
            if (this.sampleRateHz == n2 && this.channelCount == n3 && this.outputSampleRateHz == n5) {
                return false;
            }
            this.sampleRateHz = n2;
            this.channelCount = n3;
            this.outputSampleRateHz = n5;
            this.sonic = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(n2, n3, n4);
    }

    public final void flush() {
        if (this.isActive()) {
            Sonic sonic = this.sonic;
            if (sonic == null) {
                Sonic sonic2;
                this.sonic = sonic2 = new Sonic(this.sampleRateHz, this.channelCount, this.speed, this.pitch, this.outputSampleRateHz);
            } else {
                sonic.flush();
            }
        }
        this.outputBuffer = EMPTY_BUFFER;
        this.inputBytes = 0L;
        this.outputBytes = 0L;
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
        return this.outputSampleRateHz;
    }

    public final boolean isActive() {
        return this.sampleRateHz != -1 && (Math.abs((float)(this.speed - 1.0f)) >= 0.01f || Math.abs((float)(this.pitch - 1.0f)) >= 0.01f || this.outputSampleRateHz != this.sampleRateHz);
    }

    public final boolean isEnded() {
        Sonic sonic;
        return this.inputEnded && ((sonic = this.sonic) == null || sonic.getFramesAvailable() == 0);
    }

    public final void queueEndOfStream() {
        boolean bl = this.sonic != null;
        Assertions.checkState((boolean)bl);
        this.sonic.queueEndOfStream();
        this.inputEnded = true;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        int n2;
        boolean bl = this.sonic != null;
        Assertions.checkState((boolean)bl);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBuffer = byteBuffer.asShortBuffer();
            int n3 = byteBuffer.remaining();
            this.inputBytes += (long)n3;
            this.sonic.queueInput(shortBuffer);
            byteBuffer.position(n3 + byteBuffer.position());
        }
        if ((n2 = 2 * (this.sonic.getFramesAvailable() * this.channelCount)) > 0) {
            if (this.buffer.capacity() < n2) {
                ByteBuffer byteBuffer2;
                this.buffer = byteBuffer2 = ByteBuffer.allocateDirect((int)n2).order(ByteOrder.nativeOrder());
                this.shortBuffer = byteBuffer2.asShortBuffer();
            } else {
                this.buffer.clear();
                this.shortBuffer.clear();
            }
            this.sonic.getOutput(this.shortBuffer);
            this.outputBytes += (long)n2;
            this.buffer.limit(n2);
            this.outputBuffer = this.buffer;
        }
    }

    public final void reset() {
        ByteBuffer byteBuffer;
        this.speed = 1.0f;
        this.pitch = 1.0f;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.outputSampleRateHz = -1;
        this.buffer = byteBuffer = EMPTY_BUFFER;
        this.shortBuffer = byteBuffer.asShortBuffer();
        this.outputBuffer = EMPTY_BUFFER;
        this.pendingOutputSampleRateHz = -1;
        this.sonic = null;
        this.inputBytes = 0L;
        this.outputBytes = 0L;
        this.inputEnded = false;
    }

    public final long scaleDurationForSpeedup(long l2) {
        long l3 = this.outputBytes;
        if (l3 >= 1024L) {
            int n2 = this.outputSampleRateHz;
            int n3 = this.sampleRateHz;
            if (n2 == n3) {
                return Util.scaleLargeTimestamp((long)l2, (long)this.inputBytes, (long)l3);
            }
            return Util.scaleLargeTimestamp((long)l2, (long)(this.inputBytes * (long)n2), (long)(l3 * (long)n3));
        }
        double d2 = this.speed;
        double d3 = l2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return (long)(d2 * d3);
    }

    public final void setOutputSampleRateHz(int n2) {
        this.pendingOutputSampleRateHz = n2;
    }

    public final float setPitch(float f2) {
        float f3 = Util.constrainValue((float)f2, (float)0.1f, (float)8.0f);
        if (this.pitch != f3) {
            this.pitch = f3;
            this.sonic = null;
        }
        this.flush();
        return f3;
    }

    public final float setSpeed(float f2) {
        float f3 = Util.constrainValue((float)f2, (float)0.1f, (float)8.0f);
        if (this.speed != f3) {
            this.speed = f3;
            this.sonic = null;
        }
        this.flush();
        return f3;
    }
}

