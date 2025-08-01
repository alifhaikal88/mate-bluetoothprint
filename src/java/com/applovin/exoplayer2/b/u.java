/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.l;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class u
extends l {
    private final long d;
    private final long e;
    private final short f;
    private int g;
    private boolean h;
    private byte[] i;
    private byte[] j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private long o;

    public u() {
        this(150000L, 20000L, 1024);
    }

    public u(long l2, long l3, short s2) {
        boolean bl = l3 <= l2;
        a.a(bl);
        this.d = l2;
        this.e = l3;
        this.f = s2;
        this.i = ai.f;
        this.j = ai.f;
    }

    private int a(long l2) {
        return (int)(l2 * (long)this.b.b / 1000000L);
    }

    private void a(ByteBuffer byteBuffer, byte[] arrby, int n2) {
        int n3 = Math.min((int)byteBuffer.remaining(), (int)this.m);
        int n4 = this.m - n3;
        System.arraycopy((Object)arrby, (int)(n2 - n4), (Object)this.j, (int)0, (int)n4);
        byteBuffer.position(byteBuffer.limit() - n3);
        byteBuffer.get(this.j, n4, n3);
    }

    private void a(byte[] arrby, int n2) {
        this.a(n2).put(arrby, 0, n2).flip();
        if (n2 > 0) {
            this.n = true;
        }
    }

    private void b(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.limit();
        byteBuffer.limit(Math.min((int)n2, (int)(byteBuffer.position() + this.i.length)));
        int n3 = this.g(byteBuffer);
        if (n3 == byteBuffer.position()) {
            this.k = 1;
        } else {
            byteBuffer.limit(n3);
            this.e(byteBuffer);
        }
        byteBuffer.limit(n2);
    }

    private void c(ByteBuffer byteBuffer) {
        int n2;
        int n3 = byteBuffer.limit();
        int n4 = this.f(byteBuffer);
        int n5 = n4 - byteBuffer.position();
        byte[] arrby = this.i;
        int n6 = arrby.length;
        int n7 = this.l;
        int n8 = n6 - n7;
        if (n4 < n3 && n5 < n8) {
            this.a(arrby, n7);
            this.l = 0;
            this.k = 0;
            return;
        }
        int n9 = Math.min((int)n5, (int)n8);
        byteBuffer.limit(n9 + byteBuffer.position());
        byteBuffer.get(this.i, this.l, n9);
        this.l = n2 = n9 + this.l;
        byte[] arrby2 = this.i;
        if (n2 == arrby2.length) {
            if (this.n) {
                this.a(arrby2, this.m);
                this.o += (long)((this.l - 2 * this.m) / this.g);
            } else {
                this.o += (long)((n2 - this.m) / this.g);
            }
            this.a(byteBuffer, this.i, this.l);
            this.l = 0;
            this.k = 2;
        }
        byteBuffer.limit(n3);
    }

    private void d(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.limit();
        int n3 = this.f(byteBuffer);
        byteBuffer.limit(n3);
        this.o += (long)(byteBuffer.remaining() / this.g);
        this.a(byteBuffer, this.j, this.m);
        if (n3 < n2) {
            this.a(this.j, this.m);
            this.k = 0;
            byteBuffer.limit(n2);
        }
    }

    private void e(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.remaining();
        this.a(n2).put(byteBuffer).flip();
        if (n2 > 0) {
            this.n = true;
        }
    }

    private int f(ByteBuffer byteBuffer) {
        for (int i2 = byteBuffer.position(); i2 < byteBuffer.limit(); i2 += 2) {
            if (Math.abs((int)byteBuffer.getShort(i2)) <= this.f) continue;
            int n2 = this.g;
            return n2 * (i2 / n2);
        }
        return byteBuffer.limit();
    }

    private int g(ByteBuffer byteBuffer) {
        for (int i2 = -2 + byteBuffer.limit(); i2 >= byteBuffer.position(); i2 -= 2) {
            if (Math.abs((int)byteBuffer.getShort(i2)) <= this.f) continue;
            int n2 = this.g;
            return n2 + n2 * (i2 / n2);
        }
        return byteBuffer.position();
    }

    @Override
    public void a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.g()) {
            int n2 = this.k;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 == 2) {
                        this.d(byteBuffer);
                        continue;
                    }
                    throw new IllegalStateException();
                }
                this.c(byteBuffer);
                continue;
            }
            this.b(byteBuffer);
        }
    }

    public void a(boolean bl) {
        this.h = bl;
    }

    @Override
    public boolean a() {
        return this.h;
    }

    @Override
    public f.a b(f.a a2) throws f.b {
        if (a2.d == 2) {
            if (this.h) {
                return a2;
            }
            return f.a.a;
        }
        throw new f.b(a2);
    }

    @Override
    protected void h() {
        int n2 = this.l;
        if (n2 > 0) {
            this.a(this.i, n2);
        }
        if (!this.n) {
            this.o += (long)(this.m / this.g);
        }
    }

    @Override
    protected void i() {
        if (this.h) {
            int n2;
            this.g = this.b.e;
            int n3 = this.a(this.d) * this.g;
            if (this.i.length != n3) {
                this.i = new byte[n3];
            }
            this.m = n2 = this.a(this.e) * this.g;
            if (this.j.length != n2) {
                this.j = new byte[n2];
            }
        }
        this.k = 0;
        this.o = 0L;
        this.l = 0;
        this.n = false;
    }

    @Override
    protected void j() {
        this.h = false;
        this.m = 0;
        this.i = ai.f;
        this.j = ai.f;
    }

    public long k() {
        return this.o;
    }
}

