/*
 * Decompiled with CFR 0.0.
 */
package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.q;
import com.applovin.exoplayer2.l.a;

final class c
extends q {
    private final long a;

    public c(i i2, long l2) {
        super(i2);
        boolean bl = i2.c() >= l2;
        a.a(bl);
        this.a = l2;
    }

    @Override
    public long b() {
        return super.b() - this.a;
    }

    @Override
    public long c() {
        return super.c() - this.a;
    }

    @Override
    public long d() {
        return super.d() - this.a;
    }
}

