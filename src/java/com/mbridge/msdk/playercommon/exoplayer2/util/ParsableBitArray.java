/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] arrby) {
        this(arrby, arrby.length);
    }

    public ParsableBitArray(byte[] arrby, int n2) {
        this.data = arrby;
        this.byteLimit = n2;
    }

    private void assertValidOffset() {
        int n2;
        int n3 = this.byteOffset;
        boolean bl = n3 >= 0 && (n3 < (n2 = this.byteLimit) || n3 == n2 && this.bitOffset == 0);
        Assertions.checkState((boolean)bl);
    }

    public final int bitsLeft() {
        return 8 * (this.byteLimit - this.byteOffset) - this.bitOffset;
    }

    public final void byteAlign() {
        if (this.bitOffset == 0) {
            return;
        }
        this.bitOffset = 0;
        this.byteOffset = 1 + this.byteOffset;
        this.assertValidOffset();
    }

    public final int getBytePosition() {
        boolean bl = this.bitOffset == 0;
        Assertions.checkState((boolean)bl);
        return this.byteOffset;
    }

    public final int getPosition() {
        return 8 * this.byteOffset + this.bitOffset;
    }

    public final void putInt(int n2, int n3) {
        int n4;
        if (n3 < 32) {
            n2 &= (1 << n3) - 1;
        }
        int n5 = Math.min((int)(8 - this.bitOffset), (int)n3);
        int n6 = this.bitOffset;
        int n7 = 8 - n6 - n5;
        int n8 = 65280 >> n6 | (1 << n7) - 1;
        byte[] arrby = this.data;
        int n9 = this.byteOffset;
        arrby[n9] = (byte)(n8 & arrby[n9]);
        int n10 = n2 >>> n4;
        arrby[n9] = (byte)(arrby[n9] | n10 << n7);
        int n11 = n9 + 1;
        for (n4 = n3 - n5; n4 > 8; n4 -= 8) {
            byte[] arrby2 = this.data;
            int n12 = n11 + 1;
            arrby2[n11] = (byte)(n2 >>> n4 - 8);
            n11 = n12;
        }
        int n13 = 8 - n4;
        byte[] arrby3 = this.data;
        arrby3[n11] = (byte)(arrby3[n11] & (1 << n13) - 1);
        int n14 = n2 & (1 << n4) - 1;
        arrby3[n11] = (byte)(arrby3[n11] | n14 << n13);
        this.skipBits(n3);
        this.assertValidOffset();
    }

    public final boolean readBit() {
        boolean bl = (this.data[this.byteOffset] & 128 >> this.bitOffset) != 0;
        this.skipBit();
        return bl;
    }

    public final int readBits(int n2) {
        int n3;
        if (n2 == 0) {
            return 0;
        }
        this.bitOffset = n2 + this.bitOffset;
        int n4 = 0;
        while ((n3 = this.bitOffset) > 8) {
            int n5;
            this.bitOffset = n5 = n3 - 8;
            byte[] arrby = this.data;
            int n6 = this.byteOffset;
            this.byteOffset = n6 + 1;
            n4 |= (255 & arrby[n6]) << n5;
        }
        byte[] arrby = this.data;
        int n7 = this.byteOffset;
        int n8 = (n4 | (255 & arrby[n7]) >> 8 - n3) & -1 >>> 32 - n2;
        if (n3 == 8) {
            this.bitOffset = 0;
            this.byteOffset = n7 + 1;
        }
        this.assertValidOffset();
        return n8;
    }

    public final void readBits(byte[] arrby, int n2, int n3) {
        int n4;
        int n5 = n2 + (n3 >> 3);
        while (n2 < n5) {
            int n6;
            byte[] arrby2 = this.data;
            int n7 = this.byteOffset;
            this.byteOffset = n6 = n7 + 1;
            byte by = arrby2[n7];
            int n8 = this.bitOffset;
            arrby[n2] = (byte)(by << n8);
            arrby[n2] = (byte)(arrby[n2] | (255 & arrby2[n6]) >> 8 - n8);
            ++n2;
        }
        int n9 = n3 & 7;
        if (n9 == 0) {
            return;
        }
        arrby[n5] = (byte)(arrby[n5] & 255 >> n9);
        int n10 = this.bitOffset;
        if (n10 + n9 > 8) {
            byte by = arrby[n5];
            byte[] arrby3 = this.data;
            int n11 = this.byteOffset;
            this.byteOffset = n11 + 1;
            arrby[n5] = (byte)(by | (255 & arrby3[n11]) << n10);
            this.bitOffset = n10 - 8;
        }
        this.bitOffset = n4 = n9 + this.bitOffset;
        byte[] arrby4 = this.data;
        int n12 = this.byteOffset;
        int n13 = (255 & arrby4[n12]) >> 8 - n4;
        arrby[n5] = (byte)(arrby[n5] | (byte)(n13 << 8 - n9));
        if (n4 == 8) {
            this.bitOffset = 0;
            this.byteOffset = n12 + 1;
        }
        this.assertValidOffset();
    }

    public final void readBytes(byte[] arrby, int n2, int n3) {
        boolean bl = this.bitOffset == 0;
        Assertions.checkState((boolean)bl);
        System.arraycopy((Object)this.data, (int)this.byteOffset, (Object)arrby, (int)n2, (int)n3);
        this.byteOffset = n3 + this.byteOffset;
        this.assertValidOffset();
    }

    public final void reset(ParsableByteArray parsableByteArray) {
        this.reset(parsableByteArray.data, parsableByteArray.limit());
        this.setPosition(8 * parsableByteArray.getPosition());
    }

    public final void reset(byte[] arrby) {
        this.reset(arrby, arrby.length);
    }

    public final void reset(byte[] arrby, int n2) {
        this.data = arrby;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = n2;
    }

    public final void setPosition(int n2) {
        int n3;
        this.byteOffset = n3 = n2 / 8;
        this.bitOffset = n2 - n3 * 8;
        this.assertValidOffset();
    }

    public final void skipBit() {
        int n2;
        this.bitOffset = n2 = 1 + this.bitOffset;
        if (n2 == 8) {
            this.bitOffset = 0;
            this.byteOffset = 1 + this.byteOffset;
        }
        this.assertValidOffset();
    }

    public final void skipBits(int n2) {
        int n3;
        int n4;
        int n5 = n2 / 8;
        this.byteOffset = n4 = n5 + this.byteOffset;
        this.bitOffset = n3 = this.bitOffset + (n2 - n5 * 8);
        if (n3 > 7) {
            this.byteOffset = n4 + 1;
            this.bitOffset = n3 - 8;
        }
        this.assertValidOffset();
    }

    public final void skipBytes(int n2) {
        boolean bl = this.bitOffset == 0;
        Assertions.checkState((boolean)bl);
        this.byteOffset = n2 + this.byteOffset;
        this.assertValidOffset();
    }
}

