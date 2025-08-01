/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ac
 *  com.applovin.exoplayer2.l.d
 *  com.applovin.exoplayer2.l.s
 *  com.applovin.exoplayer2.p
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 */
package com.applovin.exoplayer2;

import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.l.ac;
import com.applovin.exoplayer2.l.d;
import com.applovin.exoplayer2.l.s;
import com.applovin.exoplayer2.p;

final class m
implements s {
    private final ac a;
    private final a b;
    private ar c;
    private s d;
    private boolean e;
    private boolean f;

    public m(a a2, d d2) {
        this.b = a2;
        this.a = new ac(d2);
        this.e = true;
    }

    private void b(boolean bl) {
        if (this.c(bl)) {
            this.e = true;
            if (this.f) {
                this.a.a();
            }
            return;
        }
        s s2 = (s)com.applovin.exoplayer2.l.a.b((Object)this.d);
        long l2 = s2.c_();
        if (this.e) {
            if (l2 < this.a.c_()) {
                this.a.b();
                return;
            }
            this.e = false;
            if (this.f) {
                this.a.a();
            }
        }
        this.a.a(l2);
        am am2 = s2.d();
        if (!am2.equals((Object)this.a.d())) {
            this.a.a(am2);
            this.b.a(am2);
        }
    }

    private boolean c(boolean bl) {
        ar ar2 = this.c;
        return ar2 == null || ar2.A() || !this.c.z() && (bl || this.c.g());
        {
        }
    }

    public long a(boolean bl) {
        this.b(bl);
        return this.c_();
    }

    public void a() {
        this.f = true;
        this.a.a();
    }

    public void a(long l2) {
        this.a.a(l2);
    }

    public void a(am am2) {
        s s2 = this.d;
        if (s2 != null) {
            s2.a(am2);
            am2 = this.d.d();
        }
        this.a.a(am2);
    }

    public void a(ar ar2) throws p {
        s s2;
        s s3 = ar2.c();
        if (s3 != null && s3 != (s2 = this.d)) {
            if (s2 == null) {
                this.d = s3;
                this.c = ar2;
                s3.a(this.a.d());
                return;
            }
            throw p.a((RuntimeException)((Object)new IllegalStateException("Multiple renderer media clocks enabled.")));
        }
    }

    public void b() {
        this.f = false;
        this.a.b();
    }

    public void b(ar ar2) {
        if (ar2 == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    public long c_() {
        if (this.e) {
            return this.a.c_();
        }
        return ((s)com.applovin.exoplayer2.l.a.b((Object)this.d)).c_();
    }

    public am d() {
        s s2 = this.d;
        if (s2 != null) {
            return s2.d();
        }
        return this.a.d();
    }

    public static interface a {
        public void a(am var1);
    }

}

