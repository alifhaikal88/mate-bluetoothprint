/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.x;
import java.nio.charset.Charset;
import java.util.Arrays;

public final class y {
    private byte[] a;
    private int b;
    private int c;

    public y() {
        this.a = ai.f;
    }

    public y(int n2) {
        this.a = new byte[n2];
        this.c = n2;
    }

    public y(byte[] arrby) {
        this.a = arrby;
        this.c = arrby.length;
    }

    public y(byte[] arrby, int n2) {
        this.a = arrby;
        this.c = n2;
    }

    public double A() {
        return Double.longBitsToDouble((long)this.s());
    }

    public String B() {
        return this.a('\u0000');
    }

    public String C() {
        int n2;
        int n3;
        byte[] arrby;
        if (this.a() == 0) {
            return null;
        }
        for (n2 = this.b; n2 < this.c && !ai.a((int)this.a[n2]); ++n2) {
        }
        int n4 = this.b;
        if (n2 - n4 >= 3 && (arrby = this.a)[n4] == -17 && arrby[n4 + 1] == -69 && arrby[n4 + 2] == -65) {
            this.b = n4 + 3;
        }
        byte[] arrby2 = this.a;
        int n5 = this.b;
        String string = ai.a((byte[])arrby2, (int)n5, (int)(n2 - n5));
        this.b = n2;
        int n6 = this.c;
        if (n2 == n6) {
            return string;
        }
        byte[] arrby3 = this.a;
        if (arrby3[n2] == 13) {
            int n7;
            this.b = n7 = n2 + 1;
            if (n7 == n6) {
                return string;
            }
        }
        if (arrby3[n3 = this.b] == 10) {
            this.b = n3 + 1;
        }
        return string;
    }

    public long D() {
        NumberFormatException numberFormatException;
        int n2;
        int n3;
        long l2;
        block7 : {
            l2 = this.a[this.b];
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
                byte by = this.a[n2 + this.b];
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
            this.b = n3 + this.b;
            return l2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid UTF-8 sequence first byte: ");
        stringBuilder.append(l2);
        numberFormatException = new NumberFormatException(stringBuilder.toString());
        throw numberFormatException;
    }

    public int a() {
        return this.c - this.b;
    }

    public String a(char c2) {
        int n2;
        if (this.a() == 0) {
            return null;
        }
        for (n2 = this.b; n2 < this.c && this.a[n2] != c2; ++n2) {
        }
        byte[] arrby = this.a;
        int n3 = this.b;
        String string = ai.a((byte[])arrby, (int)n3, (int)(n2 - n3));
        this.b = n2;
        if (n2 < this.c) {
            this.b = n2 + 1;
        }
        return string;
    }

    public String a(int n2, Charset charset) {
        String string = new String(this.a, this.b, n2, charset);
        this.b = n2 + this.b;
        return string;
    }

    public void a(int n2) {
        byte[] arrby = this.e() < n2 ? new byte[n2] : this.a;
        this.a(arrby, n2);
    }

    public void a(x x2, int n2) {
        this.a(x2.a, 0, n2);
        x2.a(0);
    }

    public void a(byte[] arrby) {
        this.a(arrby, arrby.length);
    }

    public void a(byte[] arrby, int n2) {
        this.a = arrby;
        this.c = n2;
        this.b = 0;
    }

    public void a(byte[] arrby, int n2, int n3) {
        System.arraycopy((Object)this.a, (int)this.b, (Object)arrby, (int)n2, (int)n3);
        this.b = n3 + this.b;
    }

    public int b() {
        return this.c;
    }

    public void b(int n2) {
        if (n2 > this.e()) {
            this.a = Arrays.copyOf((byte[])this.a, (int)n2);
        }
    }

    public int c() {
        return this.b;
    }

    public void c(int n2) {
        boolean bl = n2 >= 0 && n2 <= this.a.length;
        a.a((boolean)bl);
        this.c = n2;
    }

    public void d(int n2) {
        boolean bl = n2 >= 0 && n2 <= this.c;
        a.a((boolean)bl);
        this.b = n2;
    }

    public byte[] d() {
        return this.a;
    }

    public int e() {
        return this.a.length;
    }

    public void e(int n2) {
        this.d(n2 + this.b);
    }

    public int f() {
        return 255 & this.a[this.b];
    }

    public String f(int n2) {
        return this.a(n2, Charsets.UTF_8);
    }

    public char g() {
        byte[] arrby = this.a;
        int n2 = this.b;
        return (char)((255 & arrby[n2]) << 8 | 255 & arrby[n2 + 1]);
    }

    public String g(int n2) {
        if (n2 == 0) {
            return "";
        }
        int n3 = this.b;
        int n4 = -1 + (n3 + n2);
        int n5 = n4 < this.c && this.a[n4] == 0 ? n2 - 1 : n2;
        String string = ai.a((byte[])this.a, (int)n3, (int)n5);
        this.b = n2 + this.b;
        return string;
    }

    public int h() {
        byte[] arrby = this.a;
        int n2 = this.b;
        this.b = n2 + 1;
        return 255 & arrby[n2];
    }

    public int i() {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        int n4 = (255 & arrby[n3]) << 8;
        this.b = n2 + 1;
        return n4 | 255 & arrby[n2];
    }

    public int j() {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        int n4 = 255 & arrby[n3];
        this.b = n2 + 1;
        return n4 | (255 & arrby[n2]) << 8;
    }

    public short k() {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        int n4 = (255 & arrby[n3]) << 8;
        this.b = n2 + 1;
        return (short)(n4 | 255 & arrby[n2]);
    }

    public short l() {
        int n2;
        byte[] arrby = this.a;
        int n3 = this.b;
        this.b = n2 = n3 + 1;
        int n4 = 255 & arrby[n3];
        this.b = n2 + 1;
        return (short)(n4 | (255 & arrby[n2]) << 8);
    }

    public int m() {
        int n2;
        int n3;
        byte[] arrby = this.a;
        int n4 = this.b;
        this.b = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 16;
        this.b = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.b = n2 + 1;
        return n6 | 255 & arrby[n2];
    }

    public int n() {
        int n2;
        int n3;
        byte[] arrby = this.a;
        int n4 = this.b;
        this.b = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 24 >> 8;
        this.b = n2 = n3 + 1;
        int n6 = n5 | (255 & arrby[n3]) << 8;
        this.b = n2 + 1;
        return n6 | 255 & arrby[n2];
    }

    public long o() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.a;
        int n5 = this.b;
        this.b = n3 = n5 + 1;
        long l2 = (255L & (long)arrby[n5]) << 24;
        this.b = n2 = n3 + 1;
        long l3 = l2 | (255L & (long)arrby[n3]) << 16;
        this.b = n4 = n2 + 1;
        long l4 = l3 | (255L & (long)arrby[n2]) << 8;
        this.b = n4 + 1;
        return l4 | 255L & (long)arrby[n4];
    }

    public long p() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.a;
        int n5 = this.b;
        this.b = n3 = n5 + 1;
        long l2 = 255L & (long)arrby[n5];
        this.b = n2 = n3 + 1;
        long l3 = l2 | (255L & (long)arrby[n3]) << 8;
        this.b = n4 = n2 + 1;
        long l4 = l3 | (255L & (long)arrby[n2]) << 16;
        this.b = n4 + 1;
        return l4 | (255L & (long)arrby[n4]) << 24;
    }

    public int q() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.a;
        int n5 = this.b;
        this.b = n4 = n5 + 1;
        int n6 = (255 & arrby[n5]) << 24;
        this.b = n2 = n4 + 1;
        int n7 = n6 | (255 & arrby[n4]) << 16;
        this.b = n3 = n2 + 1;
        int n8 = n7 | (255 & arrby[n2]) << 8;
        this.b = n3 + 1;
        return n8 | 255 & arrby[n3];
    }

    public int r() {
        int n2;
        int n3;
        int n4;
        byte[] arrby = this.a;
        int n5 = this.b;
        this.b = n4 = n5 + 1;
        int n6 = 255 & arrby[n5];
        this.b = n2 = n4 + 1;
        int n7 = n6 | (255 & arrby[n4]) << 8;
        this.b = n3 = n2 + 1;
        int n8 = n7 | (255 & arrby[n2]) << 16;
        this.b = n3 + 1;
        return n8 | (255 & arrby[n3]) << 24;
    }

    public long s() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        byte[] arrby = this.a;
        int n9 = this.b;
        this.b = n4 = n9 + 1;
        long l2 = (255L & (long)arrby[n9]) << 56;
        this.b = n3 = n4 + 1;
        long l3 = l2 | (255L & (long)arrby[n4]) << 48;
        this.b = n6 = n3 + 1;
        long l4 = l3 | (255L & (long)arrby[n3]) << 40;
        this.b = n5 = n6 + 1;
        long l5 = l4 | (255L & (long)arrby[n6]) << 32;
        this.b = n2 = n5 + 1;
        long l6 = l5 | (255L & (long)arrby[n5]) << 24;
        this.b = n7 = n2 + 1;
        long l7 = l6 | (255L & (long)arrby[n2]) << 16;
        this.b = n8 = n7 + 1;
        long l8 = l7 | (255L & (long)arrby[n7]) << 8;
        this.b = n8 + 1;
        return l8 | 255L & (long)arrby[n8];
    }

    public long t() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        byte[] arrby = this.a;
        int n9 = this.b;
        this.b = n4 = n9 + 1;
        long l2 = 255L & (long)arrby[n9];
        this.b = n3 = n4 + 1;
        long l3 = l2 | (255L & (long)arrby[n4]) << 8;
        this.b = n6 = n3 + 1;
        long l4 = l3 | (255L & (long)arrby[n3]) << 16;
        this.b = n5 = n6 + 1;
        long l5 = l4 | (255L & (long)arrby[n6]) << 24;
        this.b = n2 = n5 + 1;
        long l6 = l5 | (255L & (long)arrby[n5]) << 32;
        this.b = n7 = n2 + 1;
        long l7 = l6 | (255L & (long)arrby[n2]) << 40;
        this.b = n8 = n7 + 1;
        long l8 = l7 | (255L & (long)arrby[n7]) << 48;
        this.b = n8 + 1;
        return l8 | (255L & (long)arrby[n8]) << 56;
    }

    public int u() {
        int n2;
        int n3;
        byte[] arrby = this.a;
        int n4 = this.b;
        this.b = n3 = n4 + 1;
        int n5 = (255 & arrby[n4]) << 8;
        this.b = n2 = n3 + 1;
        int n6 = n5 | 255 & arrby[n3];
        this.b = n2 + 2;
        return n6;
    }

    public int v() {
        int n2 = this.h();
        int n3 = this.h();
        int n4 = this.h();
        return this.h() | (n2 << 21 | n3 << 14 | n4 << 7);
    }

    public int w() {
        int n2 = this.q();
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(n2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public int x() {
        int n2 = this.r();
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(n2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public long y() {
        long l2 = this.s();
        if (l2 >= 0L) {
            return l2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Top bit not zero: ");
        stringBuilder.append(l2);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public float z() {
        return Float.intBitsToFloat((int)this.q());
    }
}

