/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.e
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.m.a.a
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.w
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.m.a;

import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.e;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.m.a.a;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.nio.ByteBuffer;

public final class b
extends e {
    private final g a = new g(1);
    private final y b = new y();
    private long c;
    private a d;
    private long e;

    public b() {
        super(6);
    }

    private void B() {
        a a2 = this.d;
        if (a2 != null) {
            a2.a();
        }
    }

    private float[] a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.b.a(byteBuffer.array(), byteBuffer.limit());
        this.b.d(4 + byteBuffer.arrayOffset());
        float[] arrf = new float[3];
        for (int i2 = 0; i2 < 3; ++i2) {
            arrf[i2] = Float.intBitsToFloat((int)this.b.r());
        }
        return arrf;
    }

    public boolean A() {
        return this.g();
    }

    public int a(v v2) {
        if ("application/x-camera-motion".equals((Object)v2.l)) {
            return as.-CC.b((int)4);
        }
        return as.-CC.b((int)0);
    }

    public void a(int n2, Object object) throws p {
        if (n2 == 8) {
            this.d = (a)object;
            return;
        }
        super.a(n2, object);
    }

    public void a(long l2, long l3) {
        while (!this.g() && this.e < 100000L + l2) {
            this.a.a();
            if (this.a(this.t(), this.a, 0) != -4) break;
            if (this.a.c()) {
                return;
            }
            this.e = this.a.d;
            if (this.d == null || this.a.b()) continue;
            this.a.h();
            float[] arrf = this.a((ByteBuffer)ai.a((Object)this.a.b));
            if (arrf == null) continue;
            ((a)ai.a((Object)this.d)).a(this.e - this.c, arrf);
        }
    }

    protected void a(long l2, boolean bl) {
        this.e = Long.MIN_VALUE;
        this.B();
    }

    protected void a(v[] arrv, long l2, long l3) {
        this.c = l3;
    }

    protected void r() {
        this.B();
    }

    public String y() {
        return "CameraMotionRenderer";
    }

    public boolean z() {
        return true;
    }
}

