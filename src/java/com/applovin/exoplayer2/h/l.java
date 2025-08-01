/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$e
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  com.applovin.exoplayer2.k.aa
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Void
 */
package com.applovin.exoplayer2.h;

import android.util.Pair;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.e;
import com.applovin.exoplayer2.h.h;
import com.applovin.exoplayer2.h.k;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.l.ai;

public final class l
extends e<Void> {
    private final p a;
    private final boolean b;
    private final ba.c c;
    private final ba.a d;
    private a e;
    private k f;
    private boolean g;
    private boolean h;
    private boolean i;

    public l(p p2, boolean bl) {
        this.a = p2;
        boolean bl2 = bl && p2.i();
        this.b = bl2;
        this.c = new ba.c();
        this.d = new ba.a();
        ba ba2 = p2.h();
        if (ba2 != null) {
            this.e = a.a(ba2, null, null);
            this.i = true;
            return;
        }
        this.e = a.a(p2.g());
    }

    private Object a(Object object) {
        if (this.e.f != null && object.equals(a.d)) {
            object = this.e.f;
        }
        return object;
    }

    private void a(long l2) {
        k k2 = this.f;
        int n2 = this.e.c(k2.a.a);
        if (n2 == -1) {
            return;
        }
        long l3 = this.e.a((int)n2, (ba.a)this.d).d;
        if (l3 != -9223372036854775807L && l2 >= l3) {
            l2 = Math.max((long)0L, (long)(l3 - 1L));
        }
        k2.d(l2);
    }

    private Object b(Object object) {
        if (this.e.f != null && this.e.f.equals(object)) {
            object = a.d;
        }
        return object;
    }

    public k a(p.a a2, com.applovin.exoplayer2.k.b b2, long l2) {
        k k2 = new k(a2, b2, l2);
        k2.a(this.a);
        if (this.h) {
            k2.a(a2.b(this.a(a2.a)));
            return k2;
        }
        this.f = k2;
        if (!this.g) {
            this.g = true;
            this.a(null, this.a);
        }
        return k2;
    }

    @Override
    protected p.a a(Void void_, p.a a2) {
        return a2.b(this.b(a2.a));
    }

    @Override
    public void a(n n2) {
        ((k)n2).i();
        if (n2 == this.f) {
            this.f = null;
        }
    }

    @Override
    public void a(aa aa2) {
        super.a(aa2);
        if (!this.b) {
            this.g = true;
            this.a(null, this.a);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    protected void a(Void var1_1, p var2_2, ba var3_3) {
        block6 : {
            block5 : {
                if (!this.h) break block5;
                this.e = this.e.a(var3_3);
                var24_4 = this.f;
                if (var24_4 != null) {
                    this.a(var24_4.h());
                }
                ** GOTO lbl-1000
            }
            if (!var3_3.d()) break block6;
            var23_5 = this.i != false ? this.e.a(var3_3) : a.a(var3_3, ba.c.a, a.d);
            this.e = var23_5;
            ** GOTO lbl-1000
        }
        var3_3.a(0, this.c);
        var5_6 = this.c.b();
        var7_7 = this.c.b;
        var8_8 = this.f;
        if (var8_8 == null) ** GOTO lbl-1000
        var18_9 = var8_8.g();
        this.e.a(this.f.a.a, this.d);
        var21_10 = var18_9 + this.d.c();
        if (var21_10 != this.e.a(0, this.c).b()) {
            var9_11 = var21_10;
        } else lbl-1000: // 2 sources:
        {
            var9_11 = var5_6;
        }
        var11_12 = var3_3.a(this.c, this.d, 0, var9_11);
        var12_13 = var11_12.first;
        var13_14 = (Long)var11_12.second;
        var15_15 = this.i != false ? this.e.a(var3_3) : a.a(var3_3, var7_7, var12_13);
        this.e = var15_15;
        var16_16 = this.f;
        if (var16_16 != null) {
            this.a(var13_14);
            var17_17 = var16_16.a.b(this.a(var16_16.a.a));
        } else lbl-1000: // 3 sources:
        {
            var17_17 = null;
        }
        this.i = true;
        this.h = true;
        this.a(this.e);
        if (var17_17 == null) return;
        com.applovin.exoplayer2.l.a.b(this.f).a(var17_17);
    }

    @Override
    public /* synthetic */ n b(p.a a2, com.applovin.exoplayer2.k.b b2, long l2) {
        return this.a(a2, b2, l2);
    }

    @Override
    public void c() {
        this.h = false;
        this.g = false;
        super.c();
    }

    @Override
    public void e() {
    }

    public ba f() {
        return this.e;
    }

    @Override
    public ab g() {
        return this.a.g();
    }

    private static final class a
    extends h {
        public static final Object d = new Object();
        private final Object e;
        private final Object f;

        private a(ba ba2, Object object, Object object2) {
            super(ba2);
            this.e = object;
            this.f = object2;
        }

        public static a a(ab ab2) {
            return new a(new b(ab2), ba.c.a, d);
        }

        public static a a(ba ba2, Object object, Object object2) {
            return new a(ba2, object, object2);
        }

        @Override
        public ba.a a(int n2, ba.a a2, boolean bl) {
            this.c.a(n2, a2, bl);
            if (ai.a(a2.b, this.f) && bl) {
                a2.b = d;
            }
            return a2;
        }

        @Override
        public ba.c a(int n2, ba.c c2, long l2) {
            this.c.a(n2, c2, l2);
            if (ai.a(c2.b, this.e)) {
                c2.b = ba.c.a;
            }
            return c2;
        }

        public a a(ba ba2) {
            return new a(ba2, this.e, this.f);
        }

        @Override
        public Object a(int n2) {
            Object object = this.c.a(n2);
            if (ai.a(object, this.f)) {
                object = d;
            }
            return object;
        }

        @Override
        public int c(Object object) {
            Object object2;
            ba ba2 = this.c;
            if (d.equals(object) && (object2 = this.f) != null) {
                object = object2;
            }
            return ba2.c(object);
        }
    }

    public static final class b
    extends ba {
        private final ab c;

        public b(ab ab2) {
            this.c = ab2;
        }

        public ba.a a(int n2, ba.a a2, boolean bl) {
            Integer n3 = bl ? Integer.valueOf((int)0) : null;
            Object object = null;
            if (bl) {
                object = a.d;
            }
            a2.a((Object)n3, object, 0, -9223372036854775807L, 0L, com.applovin.exoplayer2.h.a.a.a, true);
            return a2;
        }

        public ba.c a(int n2, ba.c c2, long l2) {
            c2.a(ba.c.a, this.c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            c2.m = true;
            return c2;
        }

        public Object a(int n2) {
            return a.d;
        }

        public int b() {
            return 1;
        }

        public int c() {
            return 1;
        }

        public int c(Object object) {
            if (object == a.d) {
                return 0;
            }
            return -1;
        }
    }

}

