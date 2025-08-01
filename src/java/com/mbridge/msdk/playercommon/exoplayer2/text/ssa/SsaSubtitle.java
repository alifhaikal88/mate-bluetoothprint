/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.ssa;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

final class SsaSubtitle
implements Subtitle {
    private final long[] cueTimesUs;
    private final Cue[] cues;

    public SsaSubtitle(Cue[] arrcue, long[] arrl) {
        this.cues = arrcue;
        this.cueTimesUs = arrl;
    }

    @Override
    public final List<Cue> getCues(long l2) {
        Cue[] arrcue;
        int n2 = Util.binarySearchFloor((long[])this.cueTimesUs, (long)l2, (boolean)true, (boolean)false);
        if (n2 != -1 && (arrcue = this.cues)[n2] != null) {
            return Collections.singletonList((Object)arrcue[n2]);
        }
        return Collections.emptyList();
    }

    @Override
    public final long getEventTime(int n2) {
        boolean bl = true;
        boolean bl2 = n2 >= 0;
        Assertions.checkArgument((boolean)bl2);
        if (n2 >= this.cueTimesUs.length) {
            bl = false;
        }
        Assertions.checkArgument((boolean)bl);
        return this.cueTimesUs[n2];
    }

    @Override
    public final int getEventTimeCount() {
        return this.cueTimesUs.length;
    }

    @Override
    public final int getNextEventTimeIndex(long l2) {
        int n2 = Util.binarySearchCeil((long[])this.cueTimesUs, (long)l2, (boolean)false, (boolean)false);
        if (n2 < this.cueTimesUs.length) {
            return n2;
        }
        return -1;
    }
}

