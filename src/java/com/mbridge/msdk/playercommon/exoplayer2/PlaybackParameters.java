/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public final class PlaybackParameters {
    public static final PlaybackParameters DEFAULT = new PlaybackParameters(1.0f);
    public final float pitch;
    private final int scaledUsPerMs;
    public final boolean skipSilence;
    public final float speed;

    public PlaybackParameters(float f2) {
        this(f2, 1.0f, false);
    }

    public PlaybackParameters(float f2, float f3) {
        this(f2, f3, false);
    }

    public PlaybackParameters(float f2, float f3, boolean bl) {
        boolean bl2 = true;
        boolean bl3 = f2 > 0.0f;
        Assertions.checkArgument((boolean)bl3);
        if (!(f3 > 0.0f)) {
            bl2 = false;
        }
        Assertions.checkArgument((boolean)bl2);
        this.speed = f2;
        this.pitch = f3;
        this.skipSilence = bl;
        this.scaledUsPerMs = Math.round((float)(f2 * 1000.0f));
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            PlaybackParameters playbackParameters = (PlaybackParameters)object;
            return this.speed == playbackParameters.speed && this.pitch == playbackParameters.pitch && this.skipSilence == playbackParameters.skipSilence;
        }
        return false;
    }

    public final long getMediaTimeUsForPlayoutTimeMs(long l2) {
        return l2 * (long)this.scaledUsPerMs;
    }

    public final int hashCode() {
        return 31 * (31 * (527 + Float.floatToRawIntBits((float)this.speed)) + Float.floatToRawIntBits((float)this.pitch)) + this.skipSilence;
    }
}

