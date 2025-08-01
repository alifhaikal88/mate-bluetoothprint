/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.pgs;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import java.util.List;

final class PgsSubtitle
implements Subtitle {
    private final List<Cue> cues;

    public PgsSubtitle(List<Cue> list) {
        this.cues = list;
    }

    @Override
    public final List<Cue> getCues(long l2) {
        return this.cues;
    }

    @Override
    public final long getEventTime(int n2) {
        return 0L;
    }

    @Override
    public final int getEventTimeCount() {
        return 1;
    }

    @Override
    public final int getNextEventTimeIndex(long l2) {
        return -1;
    }
}

