/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.g.c;
import com.applovin.exoplayer2.e.g.l;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

final class m {
    public c a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g = new long[0];
    public int[] h = new int[0];
    public int[] i = new int[0];
    public int[] j = new int[0];
    public long[] k = new long[0];
    public boolean[] l = new boolean[0];
    public boolean m;
    public boolean[] n = new boolean[0];
    public l o;
    public final y p = new y();
    public boolean q;
    public long r;
    public boolean s;

    public void a() {
        this.e = 0;
        this.r = 0L;
        this.s = false;
        this.m = false;
        this.q = false;
        this.o = null;
    }

    public void a(int n2) {
        this.p.a(n2);
        this.m = true;
        this.q = true;
    }

    public void a(int n2, int n3) {
        this.e = n2;
        this.f = n3;
        if (this.h.length < n2) {
            this.g = new long[n2];
            this.h = new int[n2];
        }
        if (this.i.length < n3) {
            int n4 = n3 * 125 / 100;
            this.i = new int[n4];
            this.j = new int[n4];
            this.k = new long[n4];
            this.l = new boolean[n4];
            this.n = new boolean[n4];
        }
    }

    public void a(i i2) throws IOException {
        i2.b(this.p.d(), 0, this.p.b());
        this.p.d(0);
        this.q = false;
    }

    public void a(y y2) {
        y2.a(this.p.d(), 0, this.p.b());
        this.p.d(0);
        this.q = false;
    }

    public long b(int n2) {
        return this.k[n2] + (long)this.j[n2];
    }

    public boolean c(int n2) {
        return this.m && this.n[n2];
    }
}

