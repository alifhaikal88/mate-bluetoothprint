/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;
    public final MediaSource.MediaPeriodId id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long l2, long l3, long l4, long l5, boolean bl, boolean bl2) {
        this.id = mediaPeriodId;
        this.startPositionUs = l2;
        this.endPositionUs = l3;
        this.contentPositionUs = l4;
        this.durationUs = l5;
        this.isLastInTimelinePeriod = bl;
        this.isFinal = bl2;
    }

    public final MediaPeriodInfo copyWithPeriodIndex(int n2) {
        MediaPeriodInfo mediaPeriodInfo = new MediaPeriodInfo(this.id.copyWithPeriodIndex(n2), this.startPositionUs, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
        return mediaPeriodInfo;
    }

    public final MediaPeriodInfo copyWithStartPositionUs(long l2) {
        MediaPeriodInfo mediaPeriodInfo = new MediaPeriodInfo(this.id, l2, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
        return mediaPeriodInfo;
    }
}

