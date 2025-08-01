/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.e.x;

public final class d
implements j {
    private final long b;
    private final j c;

    public d(long l2, j j2) {
        this.b = l2;
        this.c = j2;
    }

    @Override
    public x a(int n2, int n3) {
        return this.c.a(n2, n3);
    }

    @Override
    public void a() {
        this.c.a();
    }

    @Override
    public void a(final v v2) {
        this.c.a(new v(){

            @Override
            public v.a a(long l2) {
                v.a a2 = v2.a(l2);
                return new v.a(new w(a2.a.b, a2.a.c + d.this.b), new w(a2.b.b, a2.b.c + d.this.b));
            }

            @Override
            public boolean a() {
                return v2.a();
            }

            @Override
            public long b() {
                return v2.b();
            }
        });
    }

}

