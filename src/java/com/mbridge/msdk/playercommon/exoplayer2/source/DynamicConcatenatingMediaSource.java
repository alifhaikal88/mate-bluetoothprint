/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ConcatenatingMediaSource
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.source.ConcatenatingMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder;

public final class DynamicConcatenatingMediaSource
extends ConcatenatingMediaSource {
    public DynamicConcatenatingMediaSource() {
    }

    public DynamicConcatenatingMediaSource(boolean bl) {
        super(bl);
    }

    public DynamicConcatenatingMediaSource(boolean bl, ShuffleOrder shuffleOrder) {
        super(bl, shuffleOrder);
    }
}

