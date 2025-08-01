/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.a$f$-CC
 *  com.applovin.exoplayer2.e.b.a$
 *  com.applovin.exoplayer2.e.b.a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.p
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Objects
 */
package com.applovin.exoplayer2.e.b;

import com.applovin.exoplayer2.e.a;
import com.applovin.exoplayer2.e.b.a$;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.m;
import com.applovin.exoplayer2.e.p;
import java.io.IOException;
import java.util.Objects;

final class a
extends com.applovin.exoplayer2.e.a {
    public a(p p2, int n2, long l2, long l3) {
        Objects.requireNonNull((Object)p2);
        super((a.d)new $ExternalSyntheticLambda0(p2), new a(p2, n2), p2.a(), 0L, p2.j, l2, l3, p2.b(), Math.max((int)6, (int)p2.c));
    }

    private static final class a
    implements a.f {
        private final p a;
        private final int b;
        private final m.a c;

        private a(p p2, int n2) {
            this.a = p2;
            this.b = n2;
            this.c = new m.a();
        }

        private long a(i i2) throws IOException {
            while (i2.b() < i2.d() - 6L && !m.a(i2, this.a, this.b, this.c)) {
                i2.c(1);
            }
            if (i2.b() >= i2.d() - 6L) {
                i2.c((int)(i2.d() - i2.b()));
                return this.a.j;
            }
            return this.c.a;
        }

        @Override
        public a.e a(i i2, long l2) throws IOException {
            long l3 = i2.c();
            long l4 = this.a(i2);
            long l5 = i2.b();
            i2.c(Math.max((int)6, (int)this.a.c));
            long l6 = this.a(i2);
            long l7 = i2.b();
            if (l4 <= l2 && l6 > l2) {
                return a.e.a(l5);
            }
            if (l6 <= l2) {
                return a.e.b(l6, l7);
            }
            return a.e.a(l4, l3);
        }

        @Override
        public /* synthetic */ void a() {
            a.f.-CC.$default$a((a.f)this);
        }
    }

}

