/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.l;
import com.applovin.exoplayer2.l.ai;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class x
extends l {
    private int d;
    private int e;
    private boolean f;
    private int g;
    private byte[] h = ai.f;
    private int i;
    private long j;

    public void a(int n2, int n3) {
        this.d = n2;
        this.e = n3;
    }

    @Override
    public void a(ByteBuffer byteBuffer) {
        int n2;
        int n3 = byteBuffer.position();
        int n4 = byteBuffer.limit();
        int n5 = n4 - n3;
        if (n5 == 0) {
            return;
        }
        int n6 = Math.min((int)n5, (int)this.g);
        this.j += (long)(n6 / this.b.e);
        this.g -= n6;
        byteBuffer.position(n3 + n6);
        if (this.g > 0) {
            return;
        }
        int n7 = n5 - n6;
        int n8 = n7 + this.i - this.h.length;
        ByteBuffer byteBuffer2 = this.a(n8);
        int n9 = ai.a((int)n8, (int)0, (int)this.i);
        byteBuffer2.put(this.h, 0, n9);
        int n10 = ai.a((int)(n8 - n9), (int)0, (int)n7);
        byteBuffer.limit(n10 + byteBuffer.position());
        byteBuffer2.put(byteBuffer);
        byteBuffer.limit(n4);
        int n11 = n7 - n10;
        this.i = n2 = this.i - n9;
        byte[] arrby = this.h;
        System.arraycopy((Object)arrby, (int)n9, (Object)arrby, (int)0, (int)n2);
        byteBuffer.get(this.h, this.i, n11);
        this.i = n11 + this.i;
        byteBuffer2.flip();
    }

    @Override
    public f.a b(f.a a2) throws f.b {
        if (a2.d == 2) {
            this.f = true;
            if (this.d == 0) {
                if (this.e != 0) {
                    return a2;
                }
                a2 = f.a.a;
            }
            return a2;
        }
        throw new f.b(a2);
    }

    @Override
    public ByteBuffer c() {
        int n2;
        if (super.d() && (n2 = this.i) > 0) {
            this.a(n2).put(this.h, 0, this.i).flip();
            this.i = 0;
        }
        return super.c();
    }

    @Override
    public boolean d() {
        return super.d() && this.i == 0;
    }

    @Override
    protected void h() {
        if (this.f) {
            int n2 = this.i;
            if (n2 > 0) {
                this.j += (long)(n2 / this.b.e);
            }
            this.i = 0;
        }
    }

    @Override
    protected void i() {
        if (this.f) {
            this.f = false;
            this.h = new byte[this.e * this.b.e];
            this.g = this.d * this.b.e;
        }
        this.i = 0;
    }

    @Override
    protected void j() {
        this.h = ai.f;
    }

    public void k() {
        this.j = 0L;
    }

    public long l() {
        return this.j;
    }
}

