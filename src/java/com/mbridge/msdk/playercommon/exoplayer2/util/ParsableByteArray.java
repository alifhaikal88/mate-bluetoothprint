/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.ByteBuffer
 *  java.nio.charset.Charset
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public ParsableByteArray(int n2) {
        this.data = new byte[n2];
        this.limit = n2;
    }

    public ParsableByteArray(byte[] arrby) {
        this.data = arrby;
        this.limit = arrby.length;
    }

    public ParsableByteArray(byte[] arrby, int n2) {
        this.data = arrby;
        this.limit = n2;
    }

    public final int bytesLeft() {
        return this.limit - this.position;
    }

    public final int capacity() {
        byte[] arrby = this.data;
        if (arrby == null) {
            return 0;
        }
        return arrby.length;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int limit() {
        return this.limit;
    }

    public final char peekChar() {
        byte[] arrby = this.data;
        int n2 = this.position;
        return (char)((255 & arrby[n2]) << 8 | 255 & arrby[n2 + 1]);
    }

    public final int peekUnsignedByte() {
        return 255 & this.data[this.position];
    }

    public final void readBytes(ParsableBitArray parsableBitArray, int n2) {
        this.readBytes(parsableBitArray.data, 0, n2);
        parsableBitArray.setPosition(0);
    }

    public final void readBytes(ByteBuffer byteBuffer, int n2) {
        byteBuffer.put(this.data, this.position, n2);
        this.position = n2 + this.position;
    }

    public final void readBytes(byte[] arrby, int n2, int n3) {
        System.arraycopy((Object)this.data, (int)this.position, (Object)arrby, (int)n2, (int)n3);
        this.position = n3 + this.position;
    }

    public final double readDouble() {
        return Double.longBitsToDouble((long)this.readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat((int)this.readInt());
    }

    public final int readInt() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.data;
        int n5 = this.position;
        this.position = n4 = n5 + 1;
        int n6 = (255 & arrby[n5]) << 24;
        this.position = n2 = n4 + 1;
        int n7 = n6 | (255 & arrby[n4]) << 16;
        this.position = n3 = n2 + 1;
        int n8 = n7 | (255 & arrby[n2]) << 8;
        this.position = n3 + 1;
        return n8 | 255 & arrby[n3];
    }

    public final int readInt24() {
        int n2;
        int n3;
        byte[] arrby = this.data;
        int n4 = this.position;
        this.position = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 24 >> 8;
        this.position = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return n6 | 255 & arrby[n2];
    }

    public final String readLine() {
        int n2;
        int n3;
        byte[] arrby;
        if (this.bytesLeft() == 0) {
            return null;
        }
        for (n2 = this.position; n2 < this.limit && !Util.isLinebreak((int)this.data[n2]); ++n2) {
        }
        int n4 = this.position;
        if (n2 - n4 >= 3 && (arrby = this.data)[n4] == -17 && arrby[n4 + 1] == -69 && arrby[n4 + 2] == -65) {
            this.position = n4 + 3;
        }
        byte[] arrby2 = this.data;
        int n5 = this.position;
        String string = Util.fromUtf8Bytes((byte[])arrby2, (int)n5, (int)(n2 - n5));
        this.position = n2;
        int n6 = this.limit;
        if (n2 == n6) {
            return string;
        }
        byte[] arrby3 = this.data;
        if (arrby3[n2] == 13) {
            int n7;
            this.position = n7 = n2 + 1;
            if (n7 == n6) {
                return string;
            }
        }
        if (arrby3[n3 = this.position] == 10) {
            this.position = n3 + 1;
        }
        return string;
    }

    public final int readLittleEndianInt() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.data;
        int n5 = this.position;
        this.position = n4 = n5 + 1;
        int n6 = 255 & arrby[n5];
        this.position = n2 = n4 + 1;
        int n7 = n6 | (255 & arrby[n4]) << 8;
        this.position = n3 = n2 + 1;
        int n8 = n7 | (255 & arrby[n2]) << 16;
        this.position = n3 + 1;
        return n8 | (255 & arrby[n3]) << 24;
    }

    public final int readLittleEndianInt24() {
        int n2;
        int n3;
        byte[] arrby = this.data;
        int n4 = this.position;
        this.position = n3 = n4 + 1;
        int n5 = 255 & arrby[n4];
        this.position = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return n6 | (255 & arrby[n2]) << 16;
    }

    public final long readLittleEndianLong() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        byte[] arrby = this.data;
        int n9 = this.position;
        this.position = n4 = n9 + 1;
        long l2 = 255L & (long)arrby[n9];
        this.position = n3 = n4 + 1;
        long l3 = l2 | (255L & (long)arrby[n4]) << 8;
        this.position = n6 = n3 + 1;
        long l4 = l3 | (255L & (long)arrby[n3]) << 16;
        this.position = n5 = n6 + 1;
        long l5 = l4 | (255L & (long)arrby[n6]) << 24;
        this.position = n2 = n5 + 1;
        long l6 = l5 | (255L & (long)arrby[n5]) << 32;
        this.position = n7 = n2 + 1;
        long l7 = l6 | (255L & (long)arrby[n2]) << 40;
        this.position = n8 = n7 + 1;
        long l8 = l7 | (255L & (long)arrby[n7]) << 48;
        this.position = n8 + 1;
        return l8 | (255L & (long)arrby[n8]) << 56;
    }

    public final short readLittleEndianShort() {
        int n2;
        byte[] arrby = this.data;
        int n3 = this.position;
        this.position = n2 = n3 + 1;
        int n4 = 255 & arrby[n3];
        this.position = n2 + 1;
        return (short)(n4 | (255 & arrby[n2]) << 8);
    }

    public final long readLittleEndianUnsignedInt() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.data;
        int n5 = this.position;
        this.position = n3 = n5 + 1;
        long l2 = 255L & (long)arrby[n5];
        this.position = n2 = n3 + 1;
        long l3 = l2 | (255L & (long)arrby[n3]) << 8;
        this.position = n4 = n2 + 1;
        long l4 = l3 | (255L & (long)arrby[n2]) << 16;
        this.position = n4 + 1;
        return l4 | (255L & (long)arrby[n4]) << 24;
    }

    public final int readLittleEndianUnsignedInt24() {
        int n2;
        int n3;
        byte[] arrby = this.data;
        int n4 = this.position;
        this.position = n3 = n4 + 1;
        int n5 = 255 & arrby[n4];
        this.position = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return n6 | (255 & arrby[n2]) << 16;
    }

    public final int readLittleEndianUnsignedIntToInt() {
        int n2 = this.readLittleEndianInt();
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(n2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public final int readLittleEndianUnsignedShort() {
        int n2;
        byte[] arrby = this.data;
        int n3 = this.position;
        this.position = n2 = n3 + 1;
        int n4 = 255 & arrby[n3];
        this.position = n2 + 1;
        return n4 | (255 & arrby[n2]) << 8;
    }

    public final long readLong() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        byte[] arrby = this.data;
        int n9 = this.position;
        this.position = n4 = n9 + 1;
        long l2 = (255L & (long)arrby[n9]) << 56;
        this.position = n3 = n4 + 1;
        long l3 = l2 | (255L & (long)arrby[n4]) << 48;
        this.position = n6 = n3 + 1;
        long l4 = l3 | (255L & (long)arrby[n3]) << 40;
        this.position = n5 = n6 + 1;
        long l5 = l4 | (255L & (long)arrby[n6]) << 32;
        this.position = n2 = n5 + 1;
        long l6 = l5 | (255L & (long)arrby[n5]) << 24;
        this.position = n7 = n2 + 1;
        long l7 = l6 | (255L & (long)arrby[n2]) << 16;
        this.position = n8 = n7 + 1;
        long l8 = l7 | (255L & (long)arrby[n7]) << 8;
        this.position = n8 + 1;
        return l8 | 255L & (long)arrby[n8];
    }

    public final String readNullTerminatedString() {
        int n2;
        if (this.bytesLeft() == 0) {
            return null;
        }
        for (n2 = this.position; n2 < this.limit && this.data[n2] != 0; ++n2) {
        }
        byte[] arrby = this.data;
        int n3 = this.position;
        String string = Util.fromUtf8Bytes((byte[])arrby, (int)n3, (int)(n2 - n3));
        this.position = n2;
        if (n2 < this.limit) {
            this.position = n2 + 1;
        }
        return string;
    }

    public final String readNullTerminatedString(int n2) {
        if (n2 == 0) {
            return "";
        }
        int n3 = this.position;
        int n4 = -1 + (n3 + n2);
        int n5 = n4 < this.limit && this.data[n4] == 0 ? n2 - 1 : n2;
        String string = Util.fromUtf8Bytes((byte[])this.data, (int)n3, (int)n5);
        this.position = n2 + this.position;
        return string;
    }

    public final short readShort() {
        int n2;
        byte[] arrby = this.data;
        int n3 = this.position;
        this.position = n2 = n3 + 1;
        int n4 = (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return (short)(n4 | 255 & arrby[n2]);
    }

    public final String readString(int n2) {
        return this.readString(n2, Charset.forName((String)"UTF-8"));
    }

    public final String readString(int n2, Charset charset) {
        String string = new String(this.data, this.position, n2, charset);
        this.position = n2 + this.position;
        return string;
    }

    public final int readSynchSafeInt() {
        int n2 = this.readUnsignedByte();
        int n3 = this.readUnsignedByte();
        int n4 = this.readUnsignedByte();
        return this.readUnsignedByte() | (n2 << 21 | n3 << 14 | n4 << 7);
    }

    public final int readUnsignedByte() {
        byte[] arrby = this.data;
        int n2 = this.position;
        this.position = n2 + 1;
        return 255 & arrby[n2];
    }

    public final int readUnsignedFixedPoint1616() {
        int n2;
        int n3;
        byte[] arrby = this.data;
        int n4 = this.position;
        this.position = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 8;
        this.position = n2 = n3 + 1;
        int n6 = n5 | 255 & arrby[n3];
        this.position = n2 + 2;
        return n6;
    }

    public final long readUnsignedInt() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.data;
        int n5 = this.position;
        this.position = n3 = n5 + 1;
        long l2 = (255L & (long)arrby[n5]) << 24;
        this.position = n2 = n3 + 1;
        long l3 = l2 | (255L & (long)arrby[n3]) << 16;
        this.position = n4 = n2 + 1;
        long l4 = l3 | (255L & (long)arrby[n2]) << 8;
        this.position = n4 + 1;
        return l4 | 255L & (long)arrby[n4];
    }

    public final int readUnsignedInt24() {
        int n2;
        int n3;
        byte[] arrby = this.data;
        int n4 = this.position;
        this.position = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 16;
        this.position = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return n6 | 255 & arrby[n2];
    }

    public final int readUnsignedIntToInt() {
        int n2 = this.readInt();
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(n2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public final long readUnsignedLongToLong() {
        long l2 = this.readLong();
        if (l2 >= 0L) {
            return l2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(l2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public final int readUnsignedShort() {
        int n2;
        byte[] arrby = this.data;
        int n3 = this.position;
        this.position = n2 = n3 + 1;
        int n4 = (255 & arrby[n3]) << 8;
        this.position = n2 + 1;
        return n4 | 255 & arrby[n2];
    }

    public final long readUtf8EncodedLong() {
        NumberFormatException numberFormatException;
        int n2;
        int n3;
        long l2;
        block7 : {
            l2 = this.data[this.position];
            int n4 = 7;
            do {
                n2 = 1;
                if (n4 < 0) break;
                int n5 = n2 << n4;
                if ((l2 & (long)n5) == 0L) {
                    if (n4 < 6) {
                        l2 &= (long)(n5 - n2);
                        n3 = 7 - n4;
                    } else {
                        if (n4 != 7) break;
                        n3 = 1;
                    }
                    break block7;
                }
                --n4;
            } while (true);
            n3 = 0;
        }
        if (n3 != 0) {
            while (n2 < n3) {
                byte by = this.data[n2 + this.position];
                if ((by & 192) == 128) {
                    l2 = l2 << 6 | (long)(by & 63);
                    ++n2;
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid UTF-8 sequence continuation byte: ");
                stringBuilder.append(l2);
                throw new NumberFormatException(stringBuilder.toString());
            }
            this.position = n3 + this.position;
            return l2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid UTF-8 sequence first byte: ");
        stringBuilder.append(l2);
        numberFormatException = new NumberFormatException(stringBuilder.toString());
        throw numberFormatException;
    }

    public final void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public final void reset(int n2) {
        byte[] arrby = this.capacity() < n2 ? new byte[n2] : this.data;
        this.reset(arrby, n2);
    }

    public final void reset(byte[] arrby, int n2) {
        this.data = arrby;
        this.limit = n2;
        this.position = 0;
    }

    public final void setLimit(int n2) {
        boolean bl = n2 >= 0 && n2 <= this.data.length;
        Assertions.checkArgument((boolean)bl);
        this.limit = n2;
    }

    public final void setPosition(int n2) {
        boolean bl = n2 >= 0 && n2 <= this.limit;
        Assertions.checkArgument((boolean)bl);
        this.position = n2;
    }

    public final void skipBytes(int n2) {
        this.setPosition(n2 + this.position);
    }
}

