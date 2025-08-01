/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader;

public class CompositeSequenceableLoader
implements SequenceableLoader {
    protected final SequenceableLoader[] loaders;

    public CompositeSequenceableLoader(SequenceableLoader[] arrsequenceableLoader) {
        this.loaders = arrsequenceableLoader;
    }

    @Override
    public boolean continueLoading(long l2) {
        boolean bl;
        boolean bl2 = false;
        do {
            long l3;
            if ((l3 = this.getNextLoadPositionUs()) == Long.MIN_VALUE) {
                return bl2;
            }
            SequenceableLoader[] arrsequenceableLoader = this.loaders;
            int n2 = arrsequenceableLoader.length;
            bl = false;
            for (int i2 = 0; i2 < n2; ++i2) {
                SequenceableLoader sequenceableLoader = arrsequenceableLoader[i2];
                long l4 = sequenceableLoader.getNextLoadPositionUs();
                boolean bl3 = l4 != Long.MIN_VALUE && l4 <= l2;
                if (l4 != l3 && !bl3) continue;
                bl |= sequenceableLoader.continueLoading(l2);
            }
            bl2 |= bl;
        } while (bl);
        return bl2;
    }

    @Override
    public final long getBufferedPositionUs() {
        SequenceableLoader[] arrsequenceableLoader = this.loaders;
        int n2 = arrsequenceableLoader.length;
        long l2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = arrsequenceableLoader[i2].getBufferedPositionUs();
            if (l3 == Long.MIN_VALUE) continue;
            l2 = Math.min((long)l2, (long)l3);
        }
        if (l2 == Long.MAX_VALUE) {
            l2 = Long.MIN_VALUE;
        }
        return l2;
    }

    @Override
    public final long getNextLoadPositionUs() {
        SequenceableLoader[] arrsequenceableLoader = this.loaders;
        int n2 = arrsequenceableLoader.length;
        long l2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = arrsequenceableLoader[i2].getNextLoadPositionUs();
            if (l3 == Long.MIN_VALUE) continue;
            l2 = Math.min((long)l2, (long)l3);
        }
        if (l2 == Long.MAX_VALUE) {
            l2 = Long.MIN_VALUE;
        }
        return l2;
    }

    @Override
    public final void reevaluateBuffer(long l2) {
        SequenceableLoader[] arrsequenceableLoader = this.loaders;
        int n2 = arrsequenceableLoader.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrsequenceableLoader[i2].reevaluateBuffer(l2);
        }
    }
}

