/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.q
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

final class v {
    private final ag a = new ag(0L);
    private final y b = new y();
    private boolean c;
    private boolean d;
    private boolean e;
    private long f = -9223372036854775807L;
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;

    v() {
    }

    private int a(i i2) {
        this.b.a(ai.f);
        this.c = true;
        i2.a();
        return 0;
    }

    private int a(byte[] arrby, int n2) {
        return (255 & arrby[n2]) << 24 | (255 & arrby[n2 + 1]) << 16 | (255 & arrby[n2 + 2]) << 8 | 255 & arrby[n2 + 3];
    }

    public static long a(y y2) {
        int n2 = y2.c();
        if (y2.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] arrby = new byte[9];
        y2.a(arrby, 0, 9);
        y2.d(n2);
        if (!v.a(arrby)) {
            return -9223372036854775807L;
        }
        return v.b(arrby);
    }

    private static boolean a(byte[] arrby) {
        if ((196 & arrby[0]) != 68) {
            return false;
        }
        if ((4 & arrby[2]) != 4) {
            return false;
        }
        if ((4 & arrby[4]) != 4) {
            return false;
        }
        if ((1 & arrby[5]) != 1) {
            return false;
        }
        int n2 = 3 & arrby[8];
        boolean bl = false;
        if (n2 == 3) {
            bl = true;
        }
        return bl;
    }

    private int b(i i2, u u2) throws IOException {
        long l2;
        int n2 = (int)Math.min((long)20000L, (long)i2.d());
        long l3 = i2.c();
        if (l3 != (l2 = (long)0)) {
            u2.a = l2;
            return 1;
        }
        this.b.a(n2);
        i2.a();
        i2.d(this.b.d(), 0, n2);
        this.f = this.b(this.b);
        this.d = true;
        return 0;
    }

    private long b(y y2) {
        int n2 = y2.b();
        for (int i2 = y2.c(); i2 < n2 - 3; ++i2) {
            if (this.a(y2.d(), i2) != 442) continue;
            y2.d(i2 + 4);
            long l2 = v.a(y2);
            if (l2 == -9223372036854775807L) continue;
            return l2;
        }
        return -9223372036854775807L;
    }

    private static long b(byte[] arrby) {
        return (56L & (long)arrby[0]) >> 3 << 30 | (3L & (long)arrby[0]) << 28 | (255L & (long)arrby[1]) << 20 | (248L & (long)arrby[2]) >> 3 << 15 | (3L & (long)arrby[2]) << 13 | (255L & (long)arrby[3]) << 5 | (248L & (long)arrby[4]) >> 3;
    }

    private int c(i i2, u u2) throws IOException {
        long l2 = i2.d();
        int n2 = (int)Math.min((long)20000L, (long)l2);
        long l3 = l2 - (long)n2;
        if (i2.c() != l3) {
            u2.a = l3;
            return 1;
        }
        this.b.a(n2);
        i2.a();
        i2.d(this.b.d(), 0, n2);
        this.g = this.c(this.b);
        this.e = true;
        return 0;
    }

    private long c(y y2) {
        int n2 = y2.c();
        for (int i2 = -4 + y2.b(); i2 >= n2; --i2) {
            if (this.a(y2.d(), i2) != 442) continue;
            y2.d(i2 + 4);
            long l2 = v.a(y2);
            if (l2 == -9223372036854775807L) continue;
            return l2;
        }
        return -9223372036854775807L;
    }

    public int a(i i2, u u2) throws IOException {
        long l2;
        if (!this.e) {
            return this.c(i2, u2);
        }
        if (this.g == -9223372036854775807L) {
            return this.a(i2);
        }
        if (!this.d) {
            return this.b(i2, u2);
        }
        long l3 = this.f;
        if (l3 == -9223372036854775807L) {
            return this.a(i2);
        }
        long l4 = this.a.b(l3);
        this.h = l2 = this.a.b(this.g) - l4;
        if (l2 < 0L) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid duration: ");
            stringBuilder.append(this.h);
            stringBuilder.append(". Using TIME_UNSET instead.");
            q.c((String)"PsDurationReader", (String)stringBuilder.toString());
            this.h = -9223372036854775807L;
        }
        return this.a(i2);
    }

    public boolean a() {
        return this.c;
    }

    public ag b() {
        return this.a;
    }

    public long c() {
        return this.h;
    }
}

