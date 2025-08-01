/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.k.g
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.e.x$-CC;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.EOFException;
import java.io.IOException;

public final class g
implements x {
    private final byte[] a = new byte[4096];

    @Override
    public /* synthetic */ int a(com.applovin.exoplayer2.k.g g2, int n2, boolean bl) {
        return x$-CC.$default$a(this, g2, n2, bl);
    }

    @Override
    public int a(com.applovin.exoplayer2.k.g g2, int n2, boolean bl, int n3) throws IOException {
        int n4 = Math.min((int)this.a.length, (int)n2);
        int n5 = g2.a(this.a, 0, n4);
        if (n5 == -1) {
            if (bl) {
                return -1;
            }
            throw new EOFException();
        }
        return n5;
    }

    @Override
    public void a(long l2, int n2, int n3, int n4, x.a a2) {
    }

    @Override
    public /* synthetic */ void a(y y2, int n2) {
        x$-CC.$default$a(this, y2, n2);
    }

    @Override
    public void a(y y2, int n2, int n3) {
        y2.e(n2);
    }

    @Override
    public void a(v v2) {
    }
}

