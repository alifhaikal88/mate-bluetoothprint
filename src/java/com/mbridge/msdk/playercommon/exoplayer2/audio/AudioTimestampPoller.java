/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioTimestamp
 *  android.media.AudioTrack
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;

final class AudioTimestampPoller {
    private static final int ERROR_POLL_INTERVAL_US = 500000;
    private static final int FAST_POLL_INTERVAL_US = 5000;
    private static final int INITIALIZING_DURATION_US = 500000;
    private static final int SLOW_POLL_INTERVAL_US = 10000000;
    private static final int STATE_ERROR = 4;
    private static final int STATE_INITIALIZING = 0;
    private static final int STATE_NO_TIMESTAMP = 3;
    private static final int STATE_TIMESTAMP = 1;
    private static final int STATE_TIMESTAMP_ADVANCING = 2;
    private final AudioTimestampV19 audioTimestamp;
    private long initialTimestampPositionFrames;
    private long initializeSystemTimeUs;
    private long lastTimestampSampleTimeUs;
    private long sampleIntervalUs;
    private int state;

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (Util.SDK_INT >= 19) {
            this.audioTimestamp = new Object(audioTrack){
                private final AudioTimestamp audioTimestamp;
                private final AudioTrack audioTrack;
                private long lastTimestampPositionFrames;
                private long lastTimestampRawPositionFrames;
                private long rawTimestampFramePositionWrapCount;
                {
                    this.audioTrack = audioTrack;
                    this.audioTimestamp = new AudioTimestamp();
                }

                public final long getTimestampPositionFrames() {
                    return this.lastTimestampPositionFrames;
                }

                public final long getTimestampSystemTimeUs() {
                    return this.audioTimestamp.nanoTime / 1000L;
                }

                public final boolean maybeUpdateTimestamp() {
                    boolean bl = this.audioTrack.getTimestamp(this.audioTimestamp);
                    if (bl) {
                        long l = this.audioTimestamp.framePosition;
                        if (this.lastTimestampRawPositionFrames > l) {
                            this.rawTimestampFramePositionWrapCount = 1L + this.rawTimestampFramePositionWrapCount;
                        }
                        this.lastTimestampRawPositionFrames = l;
                        this.lastTimestampPositionFrames = l + (this.rawTimestampFramePositionWrapCount << 32);
                    }
                    return bl;
                }
            };
            this.reset();
            return;
        }
        this.audioTimestamp = null;
        this.updateState(3);
    }

    private void updateState(int n) {
        this.state = n;
        if (n != 0) {
            if (n != 1) {
                if (n != 2 && n != 3) {
                    if (n == 4) {
                        this.sampleIntervalUs = 500000L;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.sampleIntervalUs = 10000000L;
                return;
            }
            this.sampleIntervalUs = 5000L;
            return;
        }
        this.lastTimestampSampleTimeUs = 0L;
        this.initialTimestampPositionFrames = -1L;
        this.initializeSystemTimeUs = System.nanoTime() / 1000L;
        this.sampleIntervalUs = 5000L;
    }

    public final void acceptTimestamp() {
        if (this.state == 4) {
            this.reset();
        }
    }

    public final long getTimestampPositionFrames() {
        AudioTimestampV19 audioTimestampV19 = this.audioTimestamp;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.getTimestampPositionFrames();
        }
        return -1L;
    }

    public final long getTimestampSystemTimeUs() {
        AudioTimestampV19 audioTimestampV19 = this.audioTimestamp;
        if (audioTimestampV19 != null) {
            return audioTimestampV19.getTimestampSystemTimeUs();
        }
        return -9223372036854775807L;
    }

    public final boolean hasTimestamp() {
        int n = this.state;
        int n2 = 1;
        if (n != n2) {
            if (n == 2) {
                return (boolean)n2;
            }
            n2 = 0;
        }
        return (boolean)n2;
    }

    public final boolean isTimestampAdvancing() {
        return this.state == 2;
    }

    public final boolean maybePollTimestamp(long l) {
        boolean bl;
        block14 : {
            boolean bl2;
            block16 : {
                block17 : {
                    block15 : {
                        AudioTimestampV19 audioTimestampV19 = this.audioTimestamp;
                        bl = false;
                        if (audioTimestampV19 == null) break block14;
                        if (l - this.lastTimestampSampleTimeUs < this.sampleIntervalUs) {
                            return false;
                        }
                        this.lastTimestampSampleTimeUs = l;
                        bl2 = audioTimestampV19.maybeUpdateTimestamp();
                        int n = this.state;
                        if (n == 0) break block15;
                        if (n != 1) {
                            if (n != 2) {
                                if (n != 3) {
                                    if (n != 4) {
                                        throw new IllegalStateException();
                                    }
                                } else if (bl2) {
                                    this.reset();
                                }
                            } else if (!bl2) {
                                this.reset();
                            }
                        } else if (bl2) {
                            if (this.audioTimestamp.getTimestampPositionFrames() > this.initialTimestampPositionFrames) {
                                this.updateState(2);
                            }
                        } else {
                            this.reset();
                        }
                        break block16;
                    }
                    if (!bl2) break block17;
                    long l2 = this.audioTimestamp.getTimestampSystemTimeUs() LCMP this.initializeSystemTimeUs;
                    bl = false;
                    if (l2 < 0) break block14;
                    this.initialTimestampPositionFrames = this.audioTimestamp.getTimestampPositionFrames();
                    this.updateState(1);
                    break block16;
                }
                if (l - this.initializeSystemTimeUs > 500000L) {
                    this.updateState(3);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    public final void rejectTimestamp() {
        this.updateState(4);
    }

    public final void reset() {
        if (this.audioTimestamp != null) {
            this.updateState(0);
        }
    }

    private static @interface State {
    }

}

