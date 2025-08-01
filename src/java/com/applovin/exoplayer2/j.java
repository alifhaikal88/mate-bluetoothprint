/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.an
 *  java.lang.Deprecated
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2;

import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.i;

@Deprecated
public class j
implements i {
    private final long a = -9223372036854775807L;
    private final long b = -9223372036854775807L;
    private final boolean c = false;

    private static void a(an an2, long l2) {
        long l3 = l2 + an2.I();
        long l4 = an2.H();
        if (l4 != -9223372036854775807L) {
            l3 = Math.min((long)l3, (long)l4);
        }
        an2.a(Math.max((long)l3, (long)0L));
    }

    @Override
    public boolean a() {
        return !this.c || this.a > 0L;
        {
        }
    }

    @Override
    public boolean a(an an2) {
        an2.w();
        return true;
    }

    @Override
    public boolean a(an an2, int n2) {
        an2.c(n2);
        return true;
    }

    @Override
    public boolean a(an an2, int n2, long l2) {
        an2.a(n2, l2);
        return true;
    }

    @Override
    public boolean a(an an2, boolean bl) {
        an2.a(bl);
        return true;
    }

    @Override
    public boolean b() {
        return !this.c || this.b > 0L;
        {
        }
    }

    @Override
    public boolean b(an an2) {
        an2.g();
        return true;
    }

    @Override
    public boolean b(an an2, boolean bl) {
        an2.b(bl);
        return true;
    }

    @Override
    public boolean c(an an2) {
        an2.j();
        return true;
    }

    @Override
    public boolean d(an an2) {
        if (!this.c) {
            an2.c();
        } else if (this.a() && an2.o()) {
            j.a(an2, -this.a);
        }
        return true;
    }

    @Override
    public boolean e(an an2) {
        if (!this.c) {
            an2.d();
        } else if (this.b() && an2.o()) {
            j.a(an2, this.b);
        }
        return true;
    }
}

