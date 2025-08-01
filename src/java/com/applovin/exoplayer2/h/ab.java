/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.h;

import android.util.SparseArray;
import com.applovin.exoplayer2.h.ab$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.h;

final class ab<V> {
    private int a;
    private final SparseArray<V> b = new SparseArray();
    private final h<V> c;

    public static /* synthetic */ void $r8$lambda$r_AXj5iiU5VlYWJ1yvtIcCsxJHY(Object object) {
        ab.a(object);
    }

    public ab() {
        this(ab$$ExternalSyntheticLambda0.INSTANCE);
    }

    public ab(h<V> h2) {
        this.c = h2;
        this.a = -1;
    }

    private static /* synthetic */ void a(Object object) {
    }

    public V a() {
        SparseArray<V> sparseArray = this.b;
        return (V)sparseArray.valueAt(-1 + sparseArray.size());
    }

    public V a(int n2) {
        int n3;
        if (this.a == -1) {
            this.a = 0;
        }
        while ((n3 = this.a) > 0 && n2 < this.b.keyAt(n3)) {
            this.a = -1 + this.a;
        }
        while (this.a < -1 + this.b.size() && n2 >= this.b.keyAt(1 + this.a)) {
            this.a = 1 + this.a;
        }
        return (V)this.b.valueAt(this.a);
    }

    public void a(int n2, V v2) {
        if (this.a == -1) {
            boolean bl = this.b.size() == 0;
            a.b(bl);
            this.a = 0;
        }
        if (this.b.size() > 0) {
            SparseArray<V> sparseArray = this.b;
            int n3 = sparseArray.keyAt(sparseArray.size() - 1);
            boolean bl = false;
            if (n2 >= n3) {
                bl = true;
            }
            a.a(bl);
            if (n3 == n2) {
                h<V> h2 = this.c;
                SparseArray<V> sparseArray2 = this.b;
                h2.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.b.append(n2, v2);
    }

    public void b() {
        for (int i2 = 0; i2 < this.b.size(); ++i2) {
            this.c.accept(this.b.valueAt(i2));
        }
        this.a = -1;
        this.b.clear();
    }

    public void b(int n2) {
        int n3;
        SparseArray<V> sparseArray;
        int n4 = 0;
        while (n4 < -1 + this.b.size() && n2 >= (sparseArray = this.b).keyAt(n3 = n4 + 1)) {
            this.c.accept(this.b.valueAt(n4));
            this.b.removeAt(n4);
            int n5 = this.a;
            if (n5 > 0) {
                this.a = n5 - 1;
            }
            n4 = n3;
        }
    }

    public void c(int n2) {
        for (int i2 = -1 + this.b.size(); i2 >= 0 && n2 < this.b.keyAt(i2); --i2) {
            this.c.accept(this.b.valueAt(i2));
            this.b.removeAt(i2);
        }
        int n3 = this.b.size() > 0 ? Math.min((int)this.a, (int)(-1 + this.b.size())) : -1;
        this.a = n3;
    }

    public boolean c() {
        return this.b.size() == 0;
    }
}

