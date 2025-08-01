/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Object
 */
package com.applovin.exoplayer2.b;

public final class k {
    public final int a;
    public final float b;

    public k(int n2, float f2) {
        this.a = n2;
        this.b = f2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            k k2 = (k)object;
            return this.a == k2.a && Float.compare((float)k2.b, (float)this.b) == 0;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (527 + this.a) + Float.floatToIntBits((float)this.b);
    }
}

