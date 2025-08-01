/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Clock
 *  com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock;

public final class StandaloneMediaClock
implements MediaClock {
    private long baseElapsedMs;
    private long baseUs;
    private final Clock clock;
    private PlaybackParameters playbackParameters;
    private boolean started;

    public StandaloneMediaClock(Clock clock) {
        this.clock = clock;
        this.playbackParameters = PlaybackParameters.DEFAULT;
    }

    public final PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    public final long getPositionUs() {
        long l = this.baseUs;
        if (this.started) {
            long l2 = this.clock.elapsedRealtime() - this.baseElapsedMs;
            long l3 = this.playbackParameters.speed == 1.0f ? C.msToUs((long)l2) : this.playbackParameters.getMediaTimeUsForPlayoutTimeMs(l2);
            l += l3;
        }
        return l;
    }

    public final void resetPosition(long l) {
        this.baseUs = l;
        if (this.started) {
            this.baseElapsedMs = this.clock.elapsedRealtime();
        }
    }

    public final PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (this.started) {
            this.resetPosition(this.getPositionUs());
        }
        this.playbackParameters = playbackParameters;
        return playbackParameters;
    }

    public final void start() {
        if (!this.started) {
            this.baseElapsedMs = this.clock.elapsedRealtime();
            this.started = true;
        }
    }

    public final void stop() {
        if (this.started) {
            this.resetPosition(this.getPositionUs());
            this.started = false;
        }
    }
}

