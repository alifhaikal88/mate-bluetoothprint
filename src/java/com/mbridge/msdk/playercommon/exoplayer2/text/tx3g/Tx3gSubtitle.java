/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.tx3g;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

final class Tx3gSubtitle
implements Subtitle {
    public static final Tx3gSubtitle EMPTY = new Tx3gSubtitle();
    private final List<Cue> cues;

    private Tx3gSubtitle() {
        this.cues = Collections.emptyList();
    }

    public Tx3gSubtitle(Cue cue) {
        this.cues = Collections.singletonList((Object)cue);
    }

    @Override
    public final List<Cue> getCues(long l2) {
        if (l2 >= 0L) {
            return this.cues;
        }
        return Collections.emptyList();
    }

    @Override
    public final long getEventTime(int n2) {
        boolean bl = n2 == 0;
        Assertions.checkArgument((boolean)bl);
        return 0L;
    }

    @Override
    public final int getEventTimeCount() {
        return 1;
    }

    @Override
    public final int getNextEventTimeIndex(long l2) {
        if (l2 < 0L) {
            return 0;
        }
        return -1;
    }
}

