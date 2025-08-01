/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.d.b
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.services.a$a
 *  java.lang.Integer
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.mediationsdk.services;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.services.a;
import java.util.HashMap;
import java.util.Map;

final class b
implements a,
a.a {
    private final Map<IronSource.AD_UNIT, Integer> a = new HashMap();
    private final com.ironsource.d.b b = new com.ironsource.d.b();

    b() {
        IronSource.AD_UNIT[] arraD_UNIT = IronSource.AD_UNIT.values();
        int n2 = arraD_UNIT.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(arraD_UNIT[i2], 1);
        }
    }

    private void a(IronSource.AD_UNIT aD_UNIT, int n2) {
        this.a.put((Object)aD_UNIT, (Object)n2);
        int n3 = 1.a[aD_UNIT.ordinal()];
        if (n3 != 1) {
            if (n3 != 2) {
                if (n3 != 3) {
                    if (n3 != 4) {
                        return;
                    }
                    this.b.d(n2);
                    return;
                }
                this.b.c(n2);
                return;
            }
            this.b.a(n2);
            return;
        }
        this.b.b(n2);
    }

    public final int a(IronSource.AD_UNIT aD_UNIT) {
        b b2 = this;
        synchronized (b2) {
            Integer n2;
            block5 : {
                if (aD_UNIT == null) {
                    return -1;
                }
                n2 = (Integer)this.a.get((Object)aD_UNIT);
                if (n2 != null) break block5;
                return -1;
            }
            int n3 = n2;
            return n3;
        }
    }

    public final void b(IronSource.AD_UNIT aD_UNIT) {
        b b2 = this;
        synchronized (b2) {
            if (aD_UNIT == null) {
                return;
            }
            this.a(aD_UNIT, 1 + (Integer)this.a.get((Object)aD_UNIT));
            return;
        }
    }

}

