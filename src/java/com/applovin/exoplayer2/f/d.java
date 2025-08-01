/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.l.a
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.f;

import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.l.a;
import java.nio.ByteBuffer;

final class d
extends g {
    private long f;
    private int g;
    private int h = 32;

    public d() {
        super(2);
    }

    private boolean b(g g2) {
        if (!this.l()) {
            return true;
        }
        if (this.g >= this.h) {
            return false;
        }
        if (g2.b() != this.b()) {
            return false;
        }
        ByteBuffer byteBuffer = g2.b;
        return byteBuffer == null || this.b == null || this.b.position() + byteBuffer.remaining() <= 3072000;
    }

    public void a() {
        super.a();
        this.g = 0;
    }

    public boolean a(g g2) {
        ByteBuffer byteBuffer;
        a.a((boolean)(true ^ g2.g()));
        a.a((boolean)(true ^ g2.e()));
        a.a((boolean)(true ^ g2.c()));
        if (!this.b(g2)) {
            return false;
        }
        int n2 = this.g;
        this.g = n2 + 1;
        if (n2 == 0) {
            this.d = g2.d;
            if (g2.d()) {
                this.a_(1);
            }
        }
        if (g2.b()) {
            this.a_(Integer.MIN_VALUE);
        }
        if ((byteBuffer = g2.b) != null) {
            this.f(byteBuffer.remaining());
            this.b.put(byteBuffer);
        }
        this.f = g2.d;
        return true;
    }

    public void g(int n2) {
        boolean bl = n2 > 0;
        a.a((boolean)bl);
        this.h = n2;
    }

    public long i() {
        return this.d;
    }

    public long j() {
        return this.f;
    }

    public int k() {
        return this.g;
    }

    public boolean l() {
        return this.g > 0;
    }
}

