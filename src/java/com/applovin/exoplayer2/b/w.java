/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.nio.ShortBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.v;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

public final class w
implements f {
    private int b;
    private float c = 1.0f;
    private float d = 1.0f;
    private f.a e = f.a.a;
    private f.a f = f.a.a;
    private f.a g = f.a.a;
    private f.a h = f.a.a;
    private boolean i;
    private v j;
    private ByteBuffer k;
    private ShortBuffer l;
    private ByteBuffer m;
    private long n;
    private long o;
    private boolean p;

    public w() {
        ByteBuffer byteBuffer;
        this.k = byteBuffer = a;
        this.l = byteBuffer.asShortBuffer();
        this.m = a;
        this.b = -1;
    }

    public long a(long l2) {
        if (this.o >= 1024L) {
            long l3 = this.n - (long)a.b(this.j).a();
            if (this.h.b == this.g.b) {
                return ai.d((long)l2, (long)l3, (long)this.o);
            }
            return ai.d((long)l2, (long)(l3 * (long)this.h.b), (long)(this.o * (long)this.g.b));
        }
        double d2 = this.c;
        double d3 = l2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return (long)(d2 * d3);
    }

    @Override
    public f.a a(f.a a2) throws f.b {
        if (a2.d == 2) {
            f.a a3;
            int n2 = this.b;
            if (n2 == -1) {
                n2 = a2.b;
            }
            this.e = a2;
            this.f = a3 = new f.a(n2, a2.c, 2);
            this.i = true;
            return a3;
        }
        throw new f.b(a2);
    }

    public void a(float f2) {
        if (this.c != f2) {
            this.c = f2;
            this.i = true;
        }
    }

    @Override
    public void a(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        v v2 = a.b(this.j);
        ShortBuffer shortBuffer = byteBuffer.asShortBuffer();
        int n2 = byteBuffer.remaining();
        this.n += (long)n2;
        v2.a(shortBuffer);
        byteBuffer.position(n2 + byteBuffer.position());
    }

    @Override
    public boolean a() {
        return this.f.b != -1 && (Math.abs((float)(this.c - 1.0f)) >= 1.0E-4f || Math.abs((float)(this.d - 1.0f)) >= 1.0E-4f || this.f.b != this.e.b);
    }

    @Override
    public void b() {
        v v2 = this.j;
        if (v2 != null) {
            v2.b();
        }
        this.p = true;
    }

    public void b(float f2) {
        if (this.d != f2) {
            this.d = f2;
            this.i = true;
        }
    }

    @Override
    public ByteBuffer c() {
        int n2;
        v v2 = this.j;
        if (v2 != null && (n2 = v2.d()) > 0) {
            if (this.k.capacity() < n2) {
                ByteBuffer byteBuffer;
                this.k = byteBuffer = ByteBuffer.allocateDirect((int)n2).order(ByteOrder.nativeOrder());
                this.l = byteBuffer.asShortBuffer();
            } else {
                this.k.clear();
                this.l.clear();
            }
            v2.b(this.l);
            this.o += (long)n2;
            this.k.limit(n2);
            this.m = this.k;
        }
        ByteBuffer byteBuffer = this.m;
        this.m = a;
        return byteBuffer;
    }

    @Override
    public boolean d() {
        v v2;
        return this.p && ((v2 = this.j) == null || v2.d() == 0);
    }

    @Override
    public void e() {
        if (this.a()) {
            f.a a2;
            this.g = a2 = this.e;
            this.h = this.f;
            if (this.i) {
                v v2;
                this.j = v2 = new v(a2.b, this.g.c, this.c, this.d, this.h.b);
            } else {
                v v3 = this.j;
                if (v3 != null) {
                    v3.c();
                }
            }
        }
        this.m = a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override
    public void f() {
        ByteBuffer byteBuffer;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = f.a.a;
        this.f = f.a.a;
        this.g = f.a.a;
        this.h = f.a.a;
        this.k = byteBuffer = a;
        this.l = byteBuffer.asShortBuffer();
        this.m = a;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}

