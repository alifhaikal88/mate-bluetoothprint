/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Object
 */
package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.l.ai;

public final class k {
    public final int a;
    public final at[] b;
    public final d[] c;
    public final Object d;

    public k(at[] arrat, d[] arrd, Object object) {
        this.b = arrat;
        this.c = (d[])arrd.clone();
        this.d = object;
        this.a = arrat.length;
    }

    public boolean a(int n2) {
        return this.b[n2] != null;
    }

    public boolean a(k k2) {
        if (k2 != null) {
            if (k2.c.length != this.c.length) {
                return false;
            }
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                if (this.a(k2, i2)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean a(k k2, int n2) {
        if (k2 == null) {
            return false;
        }
        boolean bl = ai.a((Object)this.b[n2], (Object)k2.b[n2]);
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = ai.a((Object)this.c[n2], (Object)k2.c[n2]);
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }
}

