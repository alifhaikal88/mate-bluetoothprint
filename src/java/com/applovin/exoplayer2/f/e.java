/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.v
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.f;

import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.v;
import java.nio.ByteBuffer;

final class e {
    private long a;
    private long b;
    private boolean c;

    e() {
    }

    private long a(long l2) {
        return this.a + Math.max((long)0L, (long)(1000000L * (this.b - 529L) / l2));
    }

    public long a(v v2) {
        return this.a(v2.z);
    }

    public long a(v v2, g g2) {
        if (this.b == 0L) {
            this.a = g2.d;
        }
        if (this.c) {
            return g2.d;
        }
        ByteBuffer byteBuffer = (ByteBuffer)a.b((Object)g2.b);
        int n2 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            n2 = n2 << 8 | 255 & byteBuffer.get(i2);
        }
        int n3 = r.b((int)n2);
        if (n3 == -1) {
            this.c = true;
            this.b = 0L;
            this.a = g2.d;
            q.c((String)"C2Mp3TimestampTracker", (String)"MPEG audio header is invalid.");
            return g2.d;
        }
        long l2 = this.a(v2.z);
        this.b += (long)n3;
        return l2;
    }

    public void a() {
        this.a = 0L;
        this.b = 0L;
        this.c = false;
    }
}

