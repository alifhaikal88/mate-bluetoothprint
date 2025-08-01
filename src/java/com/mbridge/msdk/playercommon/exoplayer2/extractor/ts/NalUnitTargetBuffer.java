/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.System
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;

final class NalUnitTargetBuffer {
    private boolean isCompleted;
    private boolean isFilling;
    public byte[] nalData;
    public int nalLength;
    private final int targetType;

    public NalUnitTargetBuffer(int n2, int n3) {
        this.targetType = n2;
        byte[] arrby = new byte[n3 + 3];
        this.nalData = arrby;
        arrby[2] = 1;
    }

    public final void appendToNalUnit(byte[] arrby, int n2, int n3) {
        if (!this.isFilling) {
            return;
        }
        byte[] arrby2 = this.nalData;
        int n4 = arrby2.length;
        int n5 = this.nalLength;
        int n6 = n3 - n2;
        if (n4 < n5 + n6) {
            this.nalData = Arrays.copyOf((byte[])arrby2, (int)(2 * (n5 + n6)));
        }
        System.arraycopy((Object)arrby, (int)n2, (Object)this.nalData, (int)this.nalLength, (int)n6);
        this.nalLength = n6 + this.nalLength;
    }

    public final boolean endNalUnit(int n2) {
        if (!this.isFilling) {
            return false;
        }
        this.nalLength -= n2;
        this.isFilling = false;
        this.isCompleted = true;
        return true;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final void reset() {
        this.isFilling = false;
        this.isCompleted = false;
    }

    public final void startNalUnit(int n2) {
        boolean bl = this.isFilling;
        boolean bl2 = true;
        Assertions.checkState((boolean)(bl ^ bl2));
        if (n2 != this.targetType) {
            bl2 = false;
        }
        this.isFilling = bl2;
        if (bl2) {
            this.nalLength = 3;
            this.isCompleted = false;
        }
    }
}

