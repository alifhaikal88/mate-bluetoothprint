/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.m;

import android.os.Bundle;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.m.o$$ExternalSyntheticLambda0;

public final class o
implements g {
    public static final o a = new o(0, 0);
    public static final g.a<o> f = o$$ExternalSyntheticLambda0.INSTANCE;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public static /* synthetic */ o $r8$lambda$NkS76DanaIFHiDfXDrBHP6_5DtY(Bundle bundle) {
        return o.a(bundle);
    }

    public o(int n2, int n3) {
        this(n2, n3, 0, 1.0f);
    }

    public o(int n2, int n3, int n4, float f2) {
        this.b = n2;
        this.c = n3;
        this.d = n4;
        this.e = f2;
    }

    private static /* synthetic */ o a(Bundle bundle) {
        return new o(bundle.getInt(o.a(0), 0), bundle.getInt(o.a(1), 0), bundle.getInt(o.a(2), 0), bundle.getFloat(o.a(3), 1.0f));
    }

    private static String a(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof o) {
            o o2 = (o)object;
            return this.b == o2.b && this.c == o2.c && this.d == o2.d && this.e == o2.e;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (217 + this.b) + this.c) + this.d) + Float.floatToRawIntBits((float)this.e);
    }
}

