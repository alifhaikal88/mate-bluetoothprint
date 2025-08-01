/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.h;

public class o {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    protected o(o o2) {
        this.a = o2.a;
        this.b = o2.b;
        this.c = o2.c;
        this.d = o2.d;
        this.e = o2.e;
    }

    public o(Object object) {
        this(object, -1L);
    }

    public o(Object object, int n2, int n3, long l2) {
        this(object, n2, n3, l2, -1);
    }

    private o(Object object, int n2, int n3, long l2, int n4) {
        this.a = object;
        this.b = n2;
        this.c = n3;
        this.d = l2;
        this.e = n4;
    }

    public o(Object object, long l2) {
        this(object, -1, -1, l2, -1);
    }

    public o(Object object, long l2, int n2) {
        this(object, -1, -1, l2, n2);
    }

    public o a(Object object) {
        if (this.a.equals(object)) {
            return this;
        }
        o o2 = new o(object, this.b, this.c, this.d, this.e);
        return o2;
    }

    public boolean a() {
        return this.b != -1;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof o)) {
            return false;
        }
        o o2 = (o)object;
        return this.a.equals(o2.a) && this.b == o2.b && this.c == o2.c && this.d == o2.d && this.e == o2.e;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (31 * (527 + this.a.hashCode()) + this.b) + this.c) + (int)this.d) + this.e;
    }
}

