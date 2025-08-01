/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.ShortBuffer
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int n2, int n3, float f2, float f3, int n4) {
        int n5;
        int n6;
        this.inputSampleRateHz = n2;
        this.channelCount = n3;
        this.speed = f2;
        this.pitch = f3;
        this.rate = (float)n2 / (float)n4;
        this.minPeriod = n2 / 400;
        this.maxPeriod = n6 = n2 / 65;
        this.maxRequiredFrameCount = n5 = n6 * 2;
        this.downSampleBuffer = new short[n5];
        this.inputBuffer = new short[n5 * n3];
        this.outputBuffer = new short[n5 * n3];
        this.pitchBuffer = new short[n5 * n3];
    }

    private void adjustRate(float f2, int n2) {
        if (this.outputFrameCount == n2) {
            return;
        }
        int n3 = this.inputSampleRateHz;
        int n4 = (int)((float)n3 / f2);
        do {
            if (n4 <= 16384 && n3 <= 16384) {
                int n5;
                int n6;
                this.moveNewSamplesToPitchBuffer(n2);
                int n7 = 0;
                do {
                    int n8;
                    int n9;
                    int n10;
                    int n11;
                    n6 = this.pitchFrameCount;
                    int n12 = n6 - 1;
                    n5 = 1;
                    if (n7 >= n12) break;
                    while ((n9 = n4 * ((n8 = this.oldRatePosition) + 1)) > (n10 = this.newRatePosition) * n3) {
                        int n13;
                        this.outputBuffer = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, n5);
                        for (int i2 = 0; i2 < (n13 = this.channelCount); ++i2) {
                            this.outputBuffer[i2 + n13 * this.outputFrameCount] = this.interpolate(this.pitchBuffer, i2 + n13 * n7, n3, n4);
                        }
                        this.newRatePosition = n5 + this.newRatePosition;
                        this.outputFrameCount = n5 + this.outputFrameCount;
                    }
                    this.oldRatePosition = n11 = n8 + 1;
                    if (n11 == n3) {
                        this.oldRatePosition = 0;
                        if (n10 != n4) {
                            n5 = 0;
                        }
                        Assertions.checkState((boolean)n5);
                        this.newRatePosition = 0;
                    }
                    ++n7;
                } while (true);
                this.removePitchFrames(n6 - n5);
                return;
            }
            n4 /= 2;
            n3 /= 2;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void changeSpeed(float f2) {
        int n2;
        int n3 = this.inputFrameCount;
        if (n3 < this.maxRequiredFrameCount) {
            return;
        }
        int n4 = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                n2 = this.copyInputToOutput(n4);
                continue;
            }
            int n5 = this.findPitchPeriod(this.inputBuffer, n4);
            n2 = (double)f2 > 1.0 ? n5 + this.skipPitchPeriod(this.inputBuffer, n4, f2, n5) : this.insertPitchPeriod(this.inputBuffer, n4, f2, n5);
        } while ((n4 += n2) + this.maxRequiredFrameCount <= n3);
        this.removeProcessedInputFrames(n4);
    }

    private int copyInputToOutput(int n2) {
        int n3 = Math.min((int)this.maxRequiredFrameCount, (int)this.remainingInputToCopyFrameCount);
        this.copyToOutput(this.inputBuffer, n2, n3);
        this.remainingInputToCopyFrameCount -= n3;
        return n3;
    }

    private void copyToOutput(short[] arrs, int n2, int n3) {
        short[] arrs2 = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, n3);
        this.outputBuffer = arrs2;
        int n4 = this.channelCount;
        System.arraycopy((Object)arrs, (int)(n2 * n4), (Object)arrs2, (int)(n4 * this.outputFrameCount), (int)(n4 * n3));
        this.outputFrameCount = n3 + this.outputFrameCount;
    }

    private void downSampleInput(short[] arrs, int n2, int n3) {
        int n4 = this.maxRequiredFrameCount / n3;
        int n5 = this.channelCount;
        int n6 = n3 * n5;
        int n7 = n2 * n5;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n8 = 0;
            for (int i3 = 0; i3 < n6; ++i3) {
                n8 += arrs[i3 + (n7 + i2 * n6)];
            }
            int n9 = n8 / n6;
            this.downSampleBuffer[i2] = (short)n9;
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] arrs, int n2, int n3) {
        int n4 = arrs.length;
        int n5 = this.channelCount;
        int n6 = n4 / n5;
        if (n2 + n3 <= n6) {
            return arrs;
        }
        return Arrays.copyOf((short[])arrs, (int)(n5 * (n3 + n6 * 3 / 2)));
    }

    private int findPitchPeriod(short[] arrs, int n2) {
        int n3;
        int n4 = this.inputSampleRateHz;
        int n5 = n4 > 4000 ? n4 / 4000 : 1;
        if (this.channelCount == 1 && n5 == 1) {
            n3 = this.findPitchPeriodInRange(arrs, n2, this.minPeriod, this.maxPeriod);
        } else {
            this.downSampleInput(arrs, n2, n5);
            int n6 = this.findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / n5, this.maxPeriod / n5);
            if (n5 != 1) {
                int n7;
                int n8 = n6 * n5;
                int n9 = n5 * 4;
                int n10 = n8 - n9;
                int n11 = n8 + n9;
                int n12 = this.minPeriod;
                if (n10 < n12) {
                    n10 = n12;
                }
                if (n11 > (n7 = this.maxPeriod)) {
                    n11 = n7;
                }
                if (this.channelCount == 1) {
                    n3 = this.findPitchPeriodInRange(arrs, n2, n10, n11);
                } else {
                    this.downSampleInput(arrs, n2, 1);
                    n3 = this.findPitchPeriodInRange(this.downSampleBuffer, 0, n10, n11);
                }
            } else {
                n3 = n6;
            }
        }
        int n13 = this.previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : n3;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = n3;
        return n13;
    }

    private int findPitchPeriodInRange(short[] arrs, int n2, int n3, int n4) {
        int n5 = n2 * this.channelCount;
        int n6 = 1;
        int n7 = 255;
        int n8 = 0;
        int n9 = 0;
        while (n3 <= n4) {
            int n10 = 0;
            for (int i2 = 0; i2 < n3; ++i2) {
                n10 += Math.abs((int)(arrs[n5 + i2] - arrs[i2 + (n5 + n3)]));
            }
            if (n10 * n8 < n6 * n3) {
                n8 = n3;
                n6 = n10;
            }
            if (n10 * n7 > n9 * n3) {
                n7 = n3;
                n9 = n10;
            }
            ++n3;
        }
        this.minDiff = n6 / n8;
        this.maxDiff = n9 / n7;
        return n8;
    }

    private int insertPitchPeriod(short[] arrs, int n2, float f2, int n3) {
        int n4;
        if (f2 < 0.5f) {
            n4 = (int)(f2 * (float)n3 / (1.0f - f2));
        } else {
            this.remainingInputToCopyFrameCount = (int)((float)n3 * (2.0f * f2 - 1.0f) / (1.0f - f2));
            n4 = n3;
        }
        short[] arrs2 = this.outputBuffer;
        int n5 = this.outputFrameCount;
        int n6 = n3 + n4;
        short[] arrs3 = this.ensureSpaceForAdditionalFrames(arrs2, n5, n6);
        this.outputBuffer = arrs3;
        int n7 = this.channelCount;
        System.arraycopy((Object)arrs, (int)(n2 * n7), (Object)arrs3, (int)(n7 * this.outputFrameCount), (int)(n7 * n3));
        int n8 = this.channelCount;
        short[] arrs4 = this.outputBuffer;
        int n9 = n3 + this.outputFrameCount;
        int n10 = n2 + n3;
        Sonic.overlapAdd(n4, n8, arrs4, n9, arrs, n10, arrs, n2);
        this.outputFrameCount = n6 + this.outputFrameCount;
        return n4;
    }

    private short interpolate(short[] arrs, int n2, int n3, int n4) {
        short s2 = arrs[n2];
        short s3 = arrs[n2 + this.channelCount];
        int n5 = n3 * this.newRatePosition;
        int n6 = this.oldRatePosition;
        int n7 = n6 * n4;
        int n8 = n4 * (n6 + 1);
        int n9 = n8 - n5;
        int n10 = n8 - n7;
        return (short)((s2 * n9 + s3 * (n10 - n9)) / n10);
    }

    private void moveNewSamplesToPitchBuffer(int n2) {
        int n3 = this.outputFrameCount - n2;
        short[] arrs = this.ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, n3);
        this.pitchBuffer = arrs;
        short[] arrs2 = this.outputBuffer;
        int n4 = this.channelCount;
        System.arraycopy((Object)arrs2, (int)(n2 * n4), (Object)arrs, (int)(n4 * this.pitchFrameCount), (int)(n4 * n3));
        this.outputFrameCount = n2;
        this.pitchFrameCount = n3 + this.pitchFrameCount;
    }

    private static void overlapAdd(int n2, int n3, short[] arrs, int n4, short[] arrs2, int n5, short[] arrs3, int n6) {
        for (int i2 = 0; i2 < n3; ++i2) {
            int n7 = i2 + n4 * n3;
            int n8 = i2 + n6 * n3;
            int n9 = i2 + n5 * n3;
            for (int i3 = 0; i3 < n2; ++i3) {
                arrs[n7] = (short)((arrs2[n9] * (n2 - i3) + i3 * arrs3[n8]) / n2);
                n7 += n3;
                n9 += n3;
                n8 += n3;
            }
        }
    }

    private boolean previousPeriodBetter(int n2, int n3) {
        if (n2 != 0) {
            if (this.prevPeriod == 0) {
                return false;
            }
            if (n3 > n2 * 3) {
                return false;
            }
            return n2 * 2 > 3 * this.prevMinDiff;
        }
        return false;
    }

    private void processStreamInput() {
        int n2 = this.outputFrameCount;
        float f2 = this.speed;
        float f3 = this.pitch;
        float f4 = f2 / f3;
        float f5 = f3 * this.rate;
        double d2 = f4;
        if (!(d2 > 1.00001) && !(d2 < 0.99999)) {
            this.copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        } else {
            this.changeSpeed(f4);
        }
        if (f5 != 1.0f) {
            this.adjustRate(f5, n2);
        }
    }

    private void removePitchFrames(int n2) {
        if (n2 == 0) {
            return;
        }
        short[] arrs = this.pitchBuffer;
        int n3 = this.channelCount;
        System.arraycopy((Object)arrs, (int)(n2 * n3), (Object)arrs, (int)0, (int)(n3 * (this.pitchFrameCount - n2)));
        this.pitchFrameCount -= n2;
    }

    private void removeProcessedInputFrames(int n2) {
        int n3 = this.inputFrameCount - n2;
        short[] arrs = this.inputBuffer;
        int n4 = this.channelCount;
        System.arraycopy((Object)arrs, (int)(n2 * n4), (Object)arrs, (int)0, (int)(n4 * n3));
        this.inputFrameCount = n3;
    }

    private int skipPitchPeriod(short[] arrs, int n2, float f2, int n3) {
        int n4;
        if (f2 >= 2.0f) {
            n4 = (int)((float)n3 / (f2 - 1.0f));
        } else {
            this.remainingInputToCopyFrameCount = (int)((float)n3 * (2.0f - f2) / (f2 - 1.0f));
            n4 = n3;
        }
        short[] arrs2 = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, n4);
        this.outputBuffer = arrs2;
        int n5 = this.channelCount;
        int n6 = this.outputFrameCount;
        int n7 = n2 + n3;
        Sonic.overlapAdd(n4, n5, arrs2, n6, arrs, n2, arrs, n7);
        this.outputFrameCount = n4 + this.outputFrameCount;
        return n4;
    }

    public final void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public final int getFramesAvailable() {
        return this.outputFrameCount;
    }

    public final void getOutput(ShortBuffer shortBuffer) {
        int n2;
        int n3 = Math.min((int)(shortBuffer.remaining() / this.channelCount), (int)this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, n3 * this.channelCount);
        this.outputFrameCount = n2 = this.outputFrameCount - n3;
        short[] arrs = this.outputBuffer;
        int n4 = this.channelCount;
        System.arraycopy((Object)arrs, (int)(n3 * n4), (Object)arrs, (int)0, (int)(n2 * n4));
    }

    public final void queueEndOfStream() {
        int n2;
        int n3;
        int n4;
        int n5 = this.inputFrameCount;
        float f2 = this.speed;
        float f3 = this.pitch;
        float f4 = f2 / f3;
        float f5 = f3 * this.rate;
        int n6 = this.outputFrameCount + (int)(0.5f + ((float)n5 / f4 + (float)this.pitchFrameCount) / f5);
        this.inputBuffer = this.ensureSpaceForAdditionalFrames(this.inputBuffer, n5, n5 + 2 * this.maxRequiredFrameCount);
        for (int i2 = 0; i2 < (n4 = (n2 = this.maxRequiredFrameCount) * 2) * (n3 = this.channelCount); ++i2) {
            this.inputBuffer[i2 + n3 * n5] = 0;
        }
        this.inputFrameCount += n2 * 2;
        this.processStreamInput();
        if (this.outputFrameCount > n6) {
            this.outputFrameCount = n6;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public final void queueInput(ShortBuffer shortBuffer) {
        int n2 = shortBuffer.remaining();
        int n3 = this.channelCount;
        int n4 = n2 / n3;
        int n5 = 2 * (n3 * n4);
        short[] arrs = this.ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, n4);
        this.inputBuffer = arrs;
        shortBuffer.get(arrs, this.inputFrameCount * this.channelCount, n5 / 2);
        this.inputFrameCount = n4 + this.inputFrameCount;
        this.processStreamInput();
    }
}

