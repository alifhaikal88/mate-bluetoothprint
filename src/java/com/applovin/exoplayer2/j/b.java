/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.h.ac
 *  com.applovin.exoplayer2.j.b$
 *  com.applovin.exoplayer2.j.b$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.j.d$-CC
 *  com.applovin.exoplayer2.v
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.System
 *  java.util.Arrays
 *  java.util.Comparator
 */
package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.j.b$;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.Comparator;

public abstract class b
implements d {
    protected final ac a;
    protected final int b;
    protected final int[] c;
    private final int d;
    private final v[] e;
    private final long[] f;
    private int g;

    public static /* synthetic */ int $r8$lambda$K58I3XQzUC3t_6jlxm4f4o7ZcxY(v v2, v v3) {
        return b.a(v2, v3);
    }

    public b(ac ac2, int[] arrn, int n2) {
        int n3;
        int n4;
        int n5 = arrn.length;
        int n6 = 0;
        boolean bl = n5 > 0;
        a.b(bl);
        this.d = n2;
        this.a = a.b(ac2);
        this.b = n4 = arrn.length;
        this.e = new v[n4];
        for (int i2 = 0; i2 < arrn.length; ++i2) {
            this.e[i2] = ac2.a(arrn[i2]);
        }
        Arrays.sort((Object[])this.e, (Comparator)$ExternalSyntheticLambda0.INSTANCE);
        this.c = new int[this.b];
        while (n6 < (n3 = this.b)) {
            this.c[n6] = ac2.a(this.e[n6]);
            ++n6;
        }
        this.f = new long[n3];
    }

    private static /* synthetic */ int a(v v2, v v3) {
        return v3.h - v2.h;
    }

    public final v a(int n2) {
        return this.e[n2];
    }

    public void a() {
    }

    public void a(float f2) {
    }

    public /* synthetic */ void a(boolean bl) {
        d.-CC.$default$a((d)this, (boolean)bl);
    }

    public final int b(int n2) {
        return this.c[n2];
    }

    public void b() {
    }

    public final ac d() {
        return this.a;
    }

    public final int e() {
        return this.c.length;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            b b2 = (b)object;
            return this.a == b2.a && Arrays.equals((int[])this.c, (int[])b2.c);
        }
        return false;
    }

    public final v f() {
        return this.e[this.c()];
    }

    public /* synthetic */ void g() {
        d.-CC.$default$g((d)this);
    }

    public /* synthetic */ void h() {
        d.-CC.$default$h((d)this);
    }

    public int hashCode() {
        if (this.g == 0) {
            this.g = 31 * System.identityHashCode((Object)this.a) + Arrays.hashCode((int[])this.c);
        }
        return this.g;
    }
}

