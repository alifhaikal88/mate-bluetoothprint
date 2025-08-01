/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.c
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.h.w
 *  com.applovin.exoplayer2.h.w$a
 *  com.applovin.exoplayer2.k.a
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.y
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.ByteBuffer
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.c.c;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.h.w;
import com.applovin.exoplayer2.k.b;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

class v {
    private final b a;
    private final int b;
    private final y c;
    private a d;
    private a e;
    private a f;
    private long g;

    public v(b b2) {
        int n2;
        a a2;
        this.a = b2;
        this.b = n2 = b2.c();
        this.c = new y(32);
        this.d = a2 = new a(0L, n2);
        this.e = a2;
        this.f = a2;
    }

    private int a(int n2) {
        if (!this.f.c) {
            this.f.a(this.a.a(), new a(this.f.b, this.b));
        }
        return Math.min((int)n2, (int)((int)(this.f.b - this.g)));
    }

    private static a a(a a2, long l2) {
        while (l2 >= a2.b) {
            a2 = a2.e;
        }
        return a2;
    }

    private static a a(a a2, long l2, ByteBuffer byteBuffer, int n2) {
        a a3 = v.a(a2, l2);
        while (n2 > 0) {
            int n3 = Math.min((int)n2, (int)((int)(a3.b - l2)));
            byteBuffer.put(a3.d.a, a3.a(l2), n3);
            n2 -= n3;
            if ((l2 += (long)n3) != a3.b) continue;
            a3 = a3.e;
        }
        return a3;
    }

    private static a a(a a2, long l2, byte[] arrby, int n2) {
        int n3;
        a a3 = v.a(a2, l2);
        for (int i2 = n2; i2 > 0; i2 -= n3) {
            n3 = Math.min((int)i2, (int)((int)(a3.b - l2)));
            System.arraycopy((Object)a3.d.a, (int)a3.a(l2), (Object)arrby, (int)(n2 - i2), (int)n3);
            if ((l2 += (long)n3) != a3.b) continue;
            a3 = a3.e;
        }
        return a3;
    }

    private static a a(a a2, com.applovin.exoplayer2.c.g g2, w.a a3, y y2) {
        if (g2.g()) {
            a2 = v.b(a2, g2, a3, y2);
        }
        if (g2.e()) {
            y2.a(4);
            a a4 = v.a(a2, a3.b, y2.d(), 4);
            int n2 = y2.w();
            a3.b = 4L + a3.b;
            a3.a -= 4;
            g2.f(n2);
            a a5 = v.a(a4, a3.b, g2.b, n2);
            a3.b += (long)n2;
            a3.a -= n2;
            g2.e(a3.a);
            return v.a(a5, a3.b, g2.e, a3.a);
        }
        g2.f(a3.a);
        return v.a(a2, a3.b, g2.b, a3.a);
    }

    private void a(a a2) {
        if (!a2.c) {
            return;
        }
        int n2 = this.f.c + (int)(this.f.a - a2.a) / this.b;
        com.applovin.exoplayer2.k.a[] arra = new com.applovin.exoplayer2.k.a[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arra[i2] = a2.d;
            a2 = a2.a();
        }
        this.a.a(arra);
    }

    private static a b(a a2, com.applovin.exoplayer2.c.g g2, w.a a3, y y2) {
        int n2;
        long l2 = a3.b;
        y2.a(1);
        a a4 = v.a(a2, l2, y2.d(), 1);
        long l3 = l2 + 1L;
        byte[] arrby = y2.d();
        int n3 = 0;
        byte by = arrby[0];
        boolean bl = (by & 128) != 0;
        int n4 = by & 127;
        c c2 = g2.a;
        if (c2.a == null) {
            c2.a = new byte[16];
        } else {
            Arrays.fill((byte[])c2.a, (byte)0);
        }
        a a5 = v.a(a4, l3, c2.a, n4);
        long l4 = l3 + (long)n4;
        if (bl) {
            y2.a(2);
            a5 = v.a(a5, l4, y2.d(), 2);
            l4 += 2L;
            n2 = y2.i();
        } else {
            n2 = 1;
        }
        int[] arrn = c2.d;
        if (arrn == null || arrn.length < n2) {
            arrn = new int[n2];
        }
        int[] arrn2 = arrn;
        int[] arrn3 = c2.e;
        if (arrn3 == null || arrn3.length < n2) {
            arrn3 = new int[n2];
        }
        int[] arrn4 = arrn3;
        if (bl) {
            int n5 = n2 * 6;
            y2.a(n5);
            a5 = v.a(a5, l4, y2.d(), n5);
            l4 += (long)n5;
            y2.d(0);
            while (n3 < n2) {
                arrn2[n3] = y2.i();
                arrn4[n3] = y2.w();
                ++n3;
            }
        } else {
            arrn2[0] = 0;
            arrn4[0] = a3.a - (int)(l4 - a3.b);
        }
        x.a a6 = (x.a)ai.a((Object)a3.c);
        c2.a(n2, arrn2, arrn4, a6.b, c2.a, a6.a, a6.c, a6.d);
        int n6 = (int)(l4 - a3.b);
        a3.b += (long)n6;
        a3.a -= n6;
        return a5;
    }

    private void b(int n2) {
        long l2;
        this.g = l2 = this.g + (long)n2;
        if (l2 == this.f.b) {
            this.f = this.f.e;
        }
    }

    public int a(g g2, int n2, boolean bl) throws IOException {
        int n3 = this.a(n2);
        int n4 = g2.a(this.f.d.a, this.f.a(this.g), n3);
        if (n4 == -1) {
            if (bl) {
                return -1;
            }
            throw new EOFException();
        }
        this.b(n4);
        return n4;
    }

    public void a() {
        a a2;
        this.a(this.d);
        this.d = a2 = new a(0L, this.b);
        this.e = a2;
        this.f = a2;
        this.g = 0L;
        this.a.b();
    }

    public void a(long l2) {
        if (l2 == -1L) {
            return;
        }
        while (l2 >= this.d.b) {
            this.a.a(this.d.d);
            this.d = this.d.a();
        }
        if (this.e.a < this.d.a) {
            this.e = this.d;
        }
    }

    public void a(com.applovin.exoplayer2.c.g g2, w.a a2) {
        this.e = v.a(this.e, g2, a2, this.c);
    }

    public void a(y y2, int n2) {
        while (n2 > 0) {
            int n3 = this.a(n2);
            y2.a(this.f.d.a, this.f.a(this.g), n3);
            n2 -= n3;
            this.b(n3);
        }
    }

    public void b() {
        this.e = this.d;
    }

    public void b(com.applovin.exoplayer2.c.g g2, w.a a2) {
        v.a(this.e, g2, a2, this.c);
    }

    public long c() {
        return this.g;
    }

    private static final class a {
        public final long a;
        public final long b;
        public boolean c;
        public com.applovin.exoplayer2.k.a d;
        public a e;

        public a(long l2, int n2) {
            this.a = l2;
            this.b = l2 + (long)n2;
        }

        public int a(long l2) {
            return (int)(l2 - this.a) + this.d.b;
        }

        public a a() {
            this.d = null;
            a a2 = this.e;
            this.e = null;
            return a2;
        }

        public void a(com.applovin.exoplayer2.k.a a2, a a3) {
            this.d = a2;
            this.e = a3;
            this.c = true;
        }
    }

}

