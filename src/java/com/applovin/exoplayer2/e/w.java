/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.e;

public final class w {
    public static final w a = new w(0L, 0L);
    public final long b;
    public final long c;

    public w(long l2, long l3) {
        this.b = l2;
        this.c = l3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            w w2 = (w)object;
            return this.b == w2.b && this.c == w2.c;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (int)this.b + (int)this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[timeUs=");
        stringBuilder.append(this.b);
        stringBuilder.append(", position=");
        stringBuilder.append(this.c);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

