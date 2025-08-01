/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.j;

import com.applovin.exoplayer2.j.g;
import java.util.Arrays;

public final class h {
    public final int a;
    private final g[] b;
    private int c;

    public /* varargs */ h(g ... arrg) {
        this.b = arrg;
        this.a = arrg.length;
    }

    public g a(int n2) {
        return this.b[n2];
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            h h2 = (h)object;
            return Arrays.equals((Object[])this.b, (Object[])h2.b);
        }
        return false;
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = 527 + Arrays.hashCode((Object[])this.b);
        }
        return this.c;
    }
}

