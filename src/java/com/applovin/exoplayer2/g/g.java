/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.g;

import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.b;
import com.applovin.exoplayer2.g.d;
import java.nio.ByteBuffer;

public abstract class g
implements b {
    @Override
    public final a a(d d2) {
        ByteBuffer byteBuffer = com.applovin.exoplayer2.l.a.b(d2.b);
        boolean bl = byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0;
        com.applovin.exoplayer2.l.a.a(bl);
        if (d2.b()) {
            return null;
        }
        return this.a(d2, byteBuffer);
    }

    protected abstract a a(d var1, ByteBuffer var2);
}

