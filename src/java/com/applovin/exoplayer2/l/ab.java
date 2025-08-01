/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.l;

public final class ab {
    public static int a(int n2, int n3) {
        for (int i2 = 1; i2 <= 2; ++i2) {
            int n4 = (n2 + i2) % 3;
            if (!ab.b(n4, n3)) continue;
            return n4;
        }
        return n2;
    }

    public static boolean b(int n2, int n3) {
        int n4 = 1;
        if (n2 != 0) {
            if (n2 != n4) {
                if (n2 != 2) {
                    return false;
                }
                if ((n3 & 2) != 0) {
                    return n4;
                }
                return false;
            }
            if ((n3 & 1) != 0) {
                return n4;
            }
            n4 = 0;
        }
        return n4;
    }
}

