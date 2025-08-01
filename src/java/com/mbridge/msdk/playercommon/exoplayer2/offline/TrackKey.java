/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.offline;

public final class TrackKey {
    public final int groupIndex;
    public final int periodIndex;
    public final int trackIndex;

    public TrackKey(int n2, int n3, int n4) {
        this.periodIndex = n2;
        this.groupIndex = n3;
        this.trackIndex = n4;
    }
}

