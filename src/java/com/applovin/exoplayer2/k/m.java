/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.k.a;
import com.applovin.exoplayer2.k.b;
import com.applovin.exoplayer2.l.ai;
import java.util.Arrays;

public final class m
implements b {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final a[] d;
    private int e;
    private int f;
    private int g;
    private a[] h;

    public m(boolean bl, int n2) {
        this(bl, n2, 0);
    }

    public m(boolean bl, int n2, int n3) {
        boolean bl2 = n2 > 0;
        com.applovin.exoplayer2.l.a.a(bl2);
        boolean bl3 = n3 >= 0;
        com.applovin.exoplayer2.l.a.a(bl3);
        this.a = bl;
        this.b = n2;
        this.g = n3;
        this.h = new a[n3 + 100];
        if (n3 > 0) {
            this.c = new byte[n3 * n2];
            for (int i2 = 0; i2 < n3; ++i2) {
                int n4 = i2 * n2;
                this.h[i2] = new a(this.c, n4);
            }
        } else {
            this.c = null;
        }
        this.d = new a[1];
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public a a() {
        m m2 = this;
        synchronized (m2) {
            this.f = 1 + this.f;
            int n2 = this.g;
            if (n2 <= 0) return new a(new byte[this.b], 0);
            a[] arra = this.h;
            int n3 = n2 - 1;
            this.g = n3;
            a a2 = com.applovin.exoplayer2.l.a.b(arra[n3]);
            this.h[this.g] = null;
            return a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2) {
        m m2 = this;
        synchronized (m2) {
            boolean bl = n2 < this.e;
            this.e = n2;
            if (bl) {
                this.b();
            }
            return;
        }
    }

    @Override
    public void a(a a2) {
        m m2 = this;
        synchronized (m2) {
            a[] arra = this.d;
            arra[0] = a2;
            this.a(arra);
            return;
        }
    }

    @Override
    public void a(a[] arra) {
        m m2 = this;
        synchronized (m2) {
            int n2 = this.g;
            int n3 = n2 + arra.length;
            Object[] arrobject = this.h;
            if (n3 >= arrobject.length) {
                this.h = (a[])Arrays.copyOf((Object[])arrobject, (int)Math.max((int)(2 * arrobject.length), (int)(n2 + arra.length)));
            }
            int n4 = arra.length;
            for (int i2 = 0; i2 < n4; ++i2) {
                a a2 = arra[i2];
                a[] arra2 = this.h;
                int n5 = this.g;
                this.g = n5 + 1;
                arra2[n5] = a2;
            }
            try {
                this.f -= arra.length;
                this.notifyAll();
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    @Override
    public void b() {
        m m2 = this;
        synchronized (m2) {
            int n2;
            block14 : {
                int n3;
                int n4;
                block13 : {
                    int n5 = ai.a(this.e, this.b) - this.f;
                    n4 = 0;
                    n2 = Math.max((int)0, (int)n5);
                    n3 = this.g;
                    if (n2 < n3) break block13;
                    return;
                }
                if (this.c == null) break block14;
                int n6 = n3 - 1;
                while (n4 <= n6) {
                    a a2;
                    a a3;
                    block16 : {
                        block15 : {
                            a2 = com.applovin.exoplayer2.l.a.b(this.h[n4]);
                            if (a2.a != this.c) break block15;
                            ++n4;
                            continue;
                        }
                        a3 = com.applovin.exoplayer2.l.a.b(this.h[n6]);
                        if (a3.a == this.c) break block16;
                        --n6;
                        continue;
                    }
                    a[] arra = this.h;
                    int n7 = n4 + 1;
                    arra[n4] = a3;
                    int n8 = n6 - 1;
                    arra[n6] = a2;
                    n6 = n8;
                    n4 = n7;
                }
                try {
                    n2 = Math.max((int)n2, (int)n4);
                    int n9 = this.g;
                    if (n2 < n9) break block14;
                }
                catch (Throwable throwable) {}
                {
                    throw throwable;
                }
                return;
            }
            Arrays.fill((Object[])this.h, (int)n2, (int)this.g, null);
            this.g = n2;
            return;
        }
    }

    @Override
    public int c() {
        return this.b;
    }

    public void d() {
        m m2 = this;
        synchronized (m2) {
            if (this.a) {
                this.a(0);
            }
            return;
        }
    }

    public int e() {
        m m2 = this;
        synchronized (m2) {
            int n2 = this.f;
            int n3 = this.b;
            int n4 = n2 * n3;
            return n4;
        }
    }
}

