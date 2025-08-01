/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.exoplayer2.aq
 *  com.applovin.exoplayer2.x$
 *  com.applovin.exoplayer2.x$$ExternalSyntheticLambda0
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2;

import android.os.Bundle;
import com.applovin.exoplayer2.aq;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.x$;

public final class x
extends aq {
    public static final g.a<x> a = $ExternalSyntheticLambda0.INSTANCE;
    private final boolean c;
    private final boolean d;

    public static /* synthetic */ x $r8$lambda$1x0fkBQOvI02WvY5FrZ2N3LQI18(Bundle bundle) {
        return x.a(bundle);
    }

    public x() {
        this.c = false;
        this.d = false;
    }

    public x(boolean bl) {
        this.c = true;
        this.d = bl;
    }

    private static x a(Bundle bundle) {
        boolean bl = bundle.getInt(x.a(0), -1) == 0;
        a.a(bl);
        if (bundle.getBoolean(x.a(1), false)) {
            return new x(bundle.getBoolean(x.a(2), false));
        }
        return new x();
    }

    private static String a(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public boolean equals(Object object) {
        if (!(object instanceof x)) {
            return false;
        }
        x x2 = (x)((Object)object);
        boolean bl = this.d;
        boolean bl2 = x2.d;
        boolean bl3 = false;
        if (bl == bl2) {
            boolean bl4 = this.c;
            boolean bl5 = x2.c;
            bl3 = false;
            if (bl4 == bl5) {
                bl3 = true;
            }
        }
        return bl3;
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.c, this.d};
        return Objects.hashCode(arrobject);
    }
}

