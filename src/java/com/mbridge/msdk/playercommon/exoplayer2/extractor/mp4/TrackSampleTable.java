/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

final class TrackSampleTable {
    public final long durationUs;
    public final int[] flags;
    public final int maximumSize;
    public final long[] offsets;
    public final int sampleCount;
    public final int[] sizes;
    public final long[] timestampsUs;
    public final Track track;

    public TrackSampleTable(Track track, long[] arrl, int[] arrn, int n2, long[] arrl2, int[] arrn2, long l2) {
        int n3 = arrn.length;
        int n4 = arrl2.length;
        boolean bl = true;
        boolean bl2 = n3 == n4;
        Assertions.checkArgument((boolean)bl2);
        boolean bl3 = arrl.length == arrl2.length;
        Assertions.checkArgument((boolean)bl3);
        if (arrn2.length != arrl2.length) {
            bl = false;
        }
        Assertions.checkArgument((boolean)bl);
        this.track = track;
        this.offsets = arrl;
        this.sizes = arrn;
        this.maximumSize = n2;
        this.timestampsUs = arrl2;
        this.flags = arrn2;
        this.durationUs = l2;
        this.sampleCount = arrl.length;
    }

    public final int getIndexOfEarlierOrEqualSynchronizationSample(long l2) {
        for (int i2 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.binarySearchFloor((long[])this.timestampsUs, (long)l2, (boolean)true, (boolean)false); i2 >= 0; --i2) {
            if ((1 & this.flags[i2]) == 0) continue;
            return i2;
        }
        return -1;
    }

    public final int getIndexOfLaterOrEqualSynchronizationSample(long l2) {
        for (int i2 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.binarySearchCeil((long[])this.timestampsUs, (long)l2, (boolean)true, (boolean)false); i2 < this.timestampsUs.length; ++i2) {
            if ((1 & this.flags[i2]) == 0) continue;
            return i2;
        }
        return -1;
    }
}

