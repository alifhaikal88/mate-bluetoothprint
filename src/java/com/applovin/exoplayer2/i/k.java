/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.i
 *  java.util.List
 */
package com.applovin.exoplayer2.i;

import com.applovin.exoplayer2.c.i;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.f;
import java.util.List;

public abstract class k
extends i
implements f {
    private f c;
    private long d;

    @Override
    public int a(long l2) {
        return com.applovin.exoplayer2.l.a.b(this.c).a(l2 - this.d);
    }

    @Override
    public long a(int n2) {
        return com.applovin.exoplayer2.l.a.b(this.c).a(n2) + this.d;
    }

    public void a() {
        super.a();
        this.c = null;
    }

    public void a(long l2, f f2, long l3) {
        this.a = l2;
        this.c = f2;
        if (l3 == Long.MAX_VALUE) {
            l3 = this.a;
        }
        this.d = l3;
    }

    @Override
    public List<a> b(long l2) {
        return com.applovin.exoplayer2.l.a.b(this.c).b(l2 - this.d);
    }

    @Override
    public int f_() {
        return com.applovin.exoplayer2.l.a.b(this.c).f_();
    }
}

