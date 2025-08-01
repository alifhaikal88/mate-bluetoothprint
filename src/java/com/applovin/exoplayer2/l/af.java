/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.System
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.l.a;
import java.util.Arrays;

public final class af<V> {
    private long[] a;
    private V[] b;
    private int c;
    private int d;

    public af() {
        this(10);
    }

    public af(int n2) {
        this.a = new long[n2];
        this.b = af.a(n2);
    }

    private V a(long l2, boolean bl) {
        V v2 = null;
        long l3 = Long.MAX_VALUE;
        while (this.d > 0) {
            long l4 = l2 - this.a[this.c];
            if (l4 < 0L) {
                if (bl) break;
                if (-l4 >= l3) {
                    return v2;
                }
            }
            v2 = this.d();
            l3 = l4;
        }
        return v2;
    }

    private static <V> V[] a(int n2) {
        return new Object[n2];
    }

    private void b(long l2) {
        int n2;
        int n3 = this.d;
        if (n3 > 0 && l2 <= this.a[n2 = (-1 + (n3 + this.c)) % this.b.length]) {
            this.a();
        }
    }

    private void b(long l2, V v2) {
        int n2 = this.c;
        int n3 = this.d;
        int n4 = n2 + n3;
        V[] arrV = this.b;
        int n5 = n4 % arrV.length;
        this.a[n5] = l2;
        arrV[n5] = v2;
        this.d = n3 + 1;
    }

    private V d() {
        boolean bl = this.d > 0;
        a.b(bl);
        V[] arrV = this.b;
        int n2 = this.c;
        V v2 = arrV[n2];
        arrV[n2] = null;
        this.c = (n2 + 1) % arrV.length;
        --this.d;
        return v2;
    }

    private void e() {
        int n2 = this.b.length;
        if (this.d < n2) {
            return;
        }
        int n3 = n2 * 2;
        long[] arrl = new long[n3];
        V[] arrV = af.a(n3);
        int n4 = this.c;
        int n5 = n2 - n4;
        System.arraycopy((Object)this.a, (int)n4, (Object)arrl, (int)0, (int)n5);
        System.arraycopy(this.b, (int)this.c, arrV, (int)0, (int)n5);
        int n6 = this.c;
        if (n6 > 0) {
            System.arraycopy((Object)this.a, (int)0, (Object)arrl, (int)n5, (int)n6);
            System.arraycopy(this.b, (int)0, arrV, (int)n5, (int)this.c);
        }
        this.a = arrl;
        this.b = arrV;
        this.c = 0;
    }

    public V a(long l2) {
        af af2 = this;
        synchronized (af2) {
            V v2 = this.a(l2, true);
            return v2;
        }
    }

    public void a() {
        af af2 = this;
        synchronized (af2) {
            this.c = 0;
            this.d = 0;
            Arrays.fill((Object[])this.b, null);
            return;
        }
    }

    public void a(long l2, V v2) {
        af af2 = this;
        synchronized (af2) {
            this.b(l2);
            this.e();
            this.b(l2, v2);
            return;
        }
    }

    public int b() {
        af af2 = this;
        synchronized (af2) {
            int n2 = this.d;
            return n2;
        }
    }

    public V c() {
        af af2 = this;
        synchronized (af2) {
            V v2;
            block5 : {
                block4 : {
                    if (this.d != 0) break block4;
                    v2 = null;
                    break block5;
                }
                v2 = this.d();
            }
            return v2;
        }
    }
}

