/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  java.lang.Object
 */
package com.applovin.exoplayer2;

import android.util.Pair;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.z;

public abstract class a
extends ba {
    private final int c;
    private final z d;
    private final boolean e;

    public a(boolean bl, z z2) {
        this.e = bl;
        this.d = z2;
        this.c = z2.a();
    }

    private int a(int n2, boolean bl) {
        if (bl) {
            return this.d.a(n2);
        }
        if (n2 < -1 + this.c) {
            return n2 + 1;
        }
        return -1;
    }

    public static Object a(Object object) {
        return ((Pair)object).first;
    }

    public static Object a(Object object, Object object2) {
        return Pair.create((Object)object, (Object)object2);
    }

    private int b(int n2, boolean bl) {
        if (bl) {
            return this.d.b(n2);
        }
        if (n2 > 0) {
            return n2 - 1;
        }
        return -1;
    }

    public static Object b(Object object) {
        return ((Pair)object).second;
    }

    public int a(int n2, int n3, boolean bl) {
        int n4;
        int n5;
        if (this.e) {
            if (n3 == 1) {
                n3 = 2;
            }
            bl = false;
        }
        int n6 = this.c(n2);
        int n7 = this.f(n6);
        ba ba2 = this.d(n6);
        int n8 = ba2.a(n5 = n2 - n7, n4 = n3 == 2 ? 0 : n3, bl);
        if (n8 != -1) {
            return n7 + n8;
        }
        int n9 = this.a(n6, bl);
        while (n9 != -1 && this.d(n9).d()) {
            n9 = this.a(n9, bl);
        }
        if (n9 != -1) {
            return this.f(n9) + this.d(n9).b(bl);
        }
        if (n3 == 2) {
            return this.b(bl);
        }
        return -1;
    }

    public int a(boolean bl) {
        int n2 = this.c;
        if (n2 == 0) {
            return -1;
        }
        if (this.e) {
            bl = false;
        }
        int n3 = bl ? this.d.b() : n2 - 1;
        while (this.d(n3).d()) {
            if ((n3 = this.b(n3, bl)) != -1) continue;
            return -1;
        }
        return this.f(n3) + this.d(n3).a(bl);
    }

    public final ba.a a(int n2, ba.a a2, boolean bl) {
        int n3 = this.b(n2);
        int n4 = this.f(n3);
        int n5 = this.e(n3);
        this.d(n3).a(n2 - n5, a2, bl);
        a2.c = n4 + a2.c;
        if (bl) {
            a2.b = a.a(this.g(n3), com.applovin.exoplayer2.l.a.b(a2.b));
        }
        return a2;
    }

    public final ba.a a(Object object, ba.a a2) {
        Object object2 = a.a(object);
        Object object3 = a.b(object);
        int n2 = this.d(object2);
        int n3 = this.f(n2);
        this.d(n2).a(object3, a2);
        a2.c = n3 + a2.c;
        a2.b = object;
        return a2;
    }

    public final ba.c a(int n2, ba.c c2, long l2) {
        int n3 = this.c(n2);
        int n4 = this.f(n3);
        int n5 = this.e(n3);
        this.d(n3).a(n2 - n4, c2, l2);
        Object object = this.g(n3);
        if (!ba.c.a.equals(c2.b)) {
            object = a.a(object, c2.b);
        }
        c2.b = object;
        c2.p = n5 + c2.p;
        c2.q = n5 + c2.q;
        return c2;
    }

    public final Object a(int n2) {
        int n3 = this.b(n2);
        int n4 = this.e(n3);
        Object object = this.d(n3).a(n2 - n4);
        return a.a(this.g(n3), object);
    }

    protected abstract int b(int var1);

    public int b(int n2, int n3, boolean bl) {
        int n4;
        int n5;
        if (this.e) {
            if (n3 == 1) {
                n3 = 2;
            }
            bl = false;
        }
        int n6 = this.c(n2);
        int n7 = this.f(n6);
        ba ba2 = this.d(n6);
        int n8 = ba2.b(n5 = n2 - n7, n4 = n3 == 2 ? 0 : n3, bl);
        if (n8 != -1) {
            return n7 + n8;
        }
        int n9 = this.b(n6, bl);
        while (n9 != -1 && this.d(n9).d()) {
            n9 = this.b(n9, bl);
        }
        if (n9 != -1) {
            return this.f(n9) + this.d(n9).a(bl);
        }
        if (n3 == 2) {
            return this.a(bl);
        }
        return -1;
    }

    public int b(boolean bl) {
        if (this.c == 0) {
            return -1;
        }
        if (this.e) {
            bl = false;
        }
        int n2 = 0;
        if (bl) {
            n2 = this.d.c();
        }
        while (this.d(n2).d()) {
            if ((n2 = this.a(n2, bl)) != -1) continue;
            return -1;
        }
        return this.f(n2) + this.d(n2).b(bl);
    }

    protected abstract int c(int var1);

    public final int c(Object object) {
        if (!(object instanceof Pair)) {
            return -1;
        }
        Object object2 = a.a(object);
        Object object3 = a.b(object);
        int n2 = this.d(object2);
        if (n2 == -1) {
            return -1;
        }
        int n3 = this.d(n2).c(object3);
        if (n3 == -1) {
            return -1;
        }
        return n3 + this.e(n2);
    }

    protected abstract int d(Object var1);

    protected abstract ba d(int var1);

    protected abstract int e(int var1);

    protected abstract int f(int var1);

    protected abstract Object g(int var1);
}

