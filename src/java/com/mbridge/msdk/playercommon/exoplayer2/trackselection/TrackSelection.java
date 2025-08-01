/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import java.util.List;

public interface TrackSelection {
    public boolean blacklist(int var1, long var2);

    public void disable();

    public void enable();

    public int evaluateQueueSize(long var1, List<? extends MediaChunk> var3);

    public Format getFormat(int var1);

    public int getIndexInTrackGroup(int var1);

    public Format getSelectedFormat();

    public int getSelectedIndex();

    public int getSelectedIndexInTrackGroup();

    public Object getSelectionData();

    public int getSelectionReason();

    public TrackGroup getTrackGroup();

    public int indexOf(int var1);

    public int indexOf(Format var1);

    public int length();

    public void onPlaybackSpeed(float var1);

    public void updateSelectedTrack(long var1, long var3, long var5);

    public static interface Factory {
        public /* varargs */ TrackSelection createTrackSelection(TrackGroup var1, int ... var2);
    }

}

