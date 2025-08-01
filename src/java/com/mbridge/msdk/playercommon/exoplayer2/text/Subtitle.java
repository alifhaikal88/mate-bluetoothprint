/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import java.util.List;

public interface Subtitle {
    public List<Cue> getCues(long var1);

    public long getEventTime(int var1);

    public int getEventTimeCount();

    public int getNextEventTimeIndex(long var1);
}

