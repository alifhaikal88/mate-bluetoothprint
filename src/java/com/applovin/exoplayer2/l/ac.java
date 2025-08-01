/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.l.s
 *  java.lang.Object
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.d;
import com.applovin.exoplayer2.l.s;

public final class ac
implements s {
    private final d a;
    private boolean b;
    private long c;
    private long d;
    private am e;

    public ac(d d2) {
        this.a = d2;
        this.e = am.a;
    }

    public void a() {
        if (!this.b) {
            this.d = this.a.a();
            this.b = true;
        }
    }

    public void a(long l2) {
        this.c = l2;
        if (this.b) {
            this.d = this.a.a();
        }
    }

    public void a(am am2) {
        if (this.b) {
            this.a(this.c_());
        }
        this.e = am2;
    }

    public void b() {
        if (this.b) {
            this.a(this.c_());
            this.b = false;
        }
    }

    public long c_() {
        long l2 = this.c;
        if (this.b) {
            long l3 = this.a.a() - this.d;
            long l4 = this.e.b == 1.0f ? h.b(l3) : this.e.a(l3);
            l2 += l4;
        }
        return l2;
    }

    public am d() {
        return this.e;
    }
}

