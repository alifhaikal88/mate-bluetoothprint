/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.e;

import com.applovin.exoplayer2.e.i;
import java.io.IOException;

final class f {
    private static final long[] a = new long[]{128L, 64L, 32L, 16L, 8L, 4L, 2L, 1L};
    private final byte[] b = new byte[8];
    private int c;
    private int d;

    public static int a(int n2) {
        long[] arrl;
        for (int i2 = 0; i2 < (arrl = a).length; ++i2) {
            if ((arrl[i2] & (long)n2) == 0L) continue;
            return i2 + 1;
        }
        return -1;
    }

    public static long a(byte[] arrby, int n2, boolean bl) {
        long l2 = 255L & (long)arrby[0];
        if (bl) {
            l2 &= -1L ^ a[n2 - 1];
        }
        for (int i2 = 1; i2 < n2; ++i2) {
            l2 = l2 << 8 | 255L & (long)arrby[i2];
        }
        return l2;
    }

    public long a(i i2, boolean bl, boolean bl2, int n2) throws IOException {
        int n3;
        if (this.c == 0) {
            int n4;
            if (!i2.a(this.b, 0, 1, bl)) {
                return -1L;
            }
            this.d = n4 = f.a(255 & this.b[0]);
            if (n4 != -1) {
                this.c = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        if ((n3 = this.d) > n2) {
            this.c = 0;
            return -2L;
        }
        if (n3 != 1) {
            i2.b(this.b, 1, n3 - 1);
        }
        this.c = 0;
        return f.a(this.b, this.d, bl2);
    }

    public void a() {
        this.c = 0;
        this.d = 0;
    }

    public int b() {
        return this.d;
    }
}

