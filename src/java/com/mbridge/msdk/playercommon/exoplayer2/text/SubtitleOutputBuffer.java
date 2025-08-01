/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import java.util.List;

public abstract class SubtitleOutputBuffer
extends OutputBuffer
implements Subtitle {
    private long subsampleOffsetUs;
    private Subtitle subtitle;

    public void clear() {
        super.clear();
        this.subtitle = null;
    }

    @Override
    public List<Cue> getCues(long l2) {
        return this.subtitle.getCues(l2 - this.subsampleOffsetUs);
    }

    @Override
    public long getEventTime(int n2) {
        return this.subtitle.getEventTime(n2) + this.subsampleOffsetUs;
    }

    @Override
    public int getEventTimeCount() {
        return this.subtitle.getEventTimeCount();
    }

    @Override
    public int getNextEventTimeIndex(long l2) {
        return this.subtitle.getNextEventTimeIndex(l2 - this.subsampleOffsetUs);
    }

    @Override
    public abstract void release();

    public void setContent(long l2, Subtitle subtitle, long l3) {
        this.timeUs = l2;
        this.subtitle = subtitle;
        if (l3 == Long.MAX_VALUE) {
            l3 = this.timeUs;
        }
        this.subsampleOffsetUs = l3;
    }
}

