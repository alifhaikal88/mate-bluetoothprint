/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.e;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

final class e {
    private final y a = new y(8);
    private int b;

    private long b(i i2) throws IOException {
        byte[] arrby = this.a.d();
        int n2 = 0;
        i2.d(arrby, 0, 1);
        int n3 = 255 & this.a.d()[0];
        if (n3 == 0) {
            return Long.MIN_VALUE;
        }
        int n4 = 128;
        int n5 = 0;
        while ((n3 & n4) == 0) {
            n4 >>= 1;
            ++n5;
        }
        int n6 = n3 & ~n4;
        i2.d(this.a.d(), 1, n5);
        while (n2 < n5) {
            int n7 = n6 << 8;
            byte[] arrby2 = this.a.d();
            n6 = n7 + (255 & arrby2[++n2]);
        }
        this.b += n5 + 1;
        return n6;
    }

    public boolean a(i i2) throws IOException {
        long l2 = i2.d();
        long l3 = 1024L;
        if (l2 != -1L && l2 <= l3) {
            l3 = l2;
        }
        int n2 = (int)l3;
        i2.d(this.a.d(), 0, 4);
        long l4 = this.a.o();
        this.b = 4;
        while (l4 != 440786851L) {
            int n3;
            this.b = n3 = 1 + this.b;
            if (n3 == n2) {
                return false;
            }
            i2.d(this.a.d(), 0, 1);
            l4 = -256L & l4 << 8 | (long)(255 & this.a.d()[0]);
        }
        long l5 = this.b(i2);
        long l6 = this.b;
        long l7 = l5 LCMP Long.MIN_VALUE;
        boolean bl = false;
        if (l7 != false) {
            long l8;
            int n4;
            long l9;
            if (l2 != -1L && l6 + l5 >= l2) {
                return false;
            }
            while ((l8 = (long)(n4 = this.b)) < (l9 = l6 + l5)) {
                if (this.b(i2) == Long.MIN_VALUE) {
                    return false;
                }
                long l10 = this.b(i2);
                if (l10 >= 0L) {
                    if (l10 > Integer.MAX_VALUE) {
                        return false;
                    }
                    if (l10 == 0L) continue;
                    int n5 = (int)l10;
                    i2.c(n5);
                    this.b = n5 + this.b;
                    continue;
                }
                return false;
            }
            long l11 = (long)n4 LCMP l9;
            bl = false;
            if (l11 == false) {
                bl = true;
            }
        }
        return bl;
    }
}

