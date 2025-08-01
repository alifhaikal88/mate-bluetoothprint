/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.os.Bundle
 *  android.os.Looper
 *  android.view.accessibility.CaptioningManager
 *  com.applovin.exoplayer2.common.a.w
 *  com.applovin.exoplayer2.common.b.c
 *  com.applovin.exoplayer2.common.base.MoreObjects
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  com.applovin.exoplayer2.j.i$
 *  com.applovin.exoplayer2.j.i$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Locale
 */
package com.applovin.exoplayer2.j;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.common.b.c;
import com.applovin.exoplayer2.common.base.MoreObjects;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.j.i$;
import com.applovin.exoplayer2.l.ai;
import java.util.Collection;
import java.util.Locale;

public class i
implements g {
    public static final g.a<i> N;
    public static final i o;
    @Deprecated
    public static final i p;
    public final boolean A;
    public final s<String> B;
    public final s<String> C;
    public final int D;
    public final int E;
    public final int F;
    public final s<String> G;
    public final s<String> H;
    public final int I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final w<Integer> M;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public static /* synthetic */ i $r8$lambda$XEXyrD0mfOjEIhe3hNXulCn8aAI(Bundle bundle) {
        return i.a(bundle);
    }

    static {
        i i2;
        o = i2 = new a().b();
        p = i2;
        N = $ExternalSyntheticLambda0.INSTANCE;
    }

    protected i(a a2) {
        this.q = a2.a;
        this.r = a2.b;
        this.s = a2.c;
        this.t = a2.d;
        this.u = a2.e;
        this.v = a2.f;
        this.w = a2.g;
        this.x = a2.h;
        this.y = a2.i;
        this.z = a2.j;
        this.A = a2.k;
        this.B = a2.l;
        this.C = a2.m;
        this.D = a2.n;
        this.E = a2.o;
        this.F = a2.p;
        this.G = a2.q;
        this.H = a2.r;
        this.I = a2.s;
        this.J = a2.t;
        this.K = a2.u;
        this.L = a2.v;
        this.M = a2.w;
    }

    private static /* synthetic */ i a(Bundle bundle) {
        return new a(bundle).b();
    }

    private static String a(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            i i2 = (i)object;
            return this.q == i2.q && this.r == i2.r && this.s == i2.s && this.t == i2.t && this.u == i2.u && this.v == i2.v && this.w == i2.w && this.x == i2.x && this.A == i2.A && this.y == i2.y && this.z == i2.z && this.B.equals(i2.B) && this.C.equals(i2.C) && this.D == i2.D && this.E == i2.E && this.F == i2.F && this.G.equals(i2.G) && this.H.equals(i2.H) && this.I == i2.I && this.J == i2.J && this.K == i2.K && this.L == i2.L && this.M.equals(i2.M);
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 + this.q) + this.r) + this.s) + this.t) + this.u) + this.v) + this.w) + this.x) + this.A) + this.y) + this.z) + this.B.hashCode()) + this.C.hashCode()) + this.D) + this.E) + this.F) + this.G.hashCode()) + this.H.hashCode()) + this.I) + this.J) + this.K) + this.L) + this.M.hashCode();
    }

    public static class a {
        private int a;
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private s<String> l;
        private s<String> m;
        private int n;
        private int o;
        private int p;
        private s<String> q;
        private s<String> r;
        private int s;
        private boolean t;
        private boolean u;
        private boolean v;
        private w<Integer> w;

        @Deprecated
        public a() {
            this.a = Integer.MAX_VALUE;
            this.b = Integer.MAX_VALUE;
            this.c = Integer.MAX_VALUE;
            this.d = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = Integer.MAX_VALUE;
            this.k = true;
            this.l = s.g();
            this.m = s.g();
            this.n = 0;
            this.o = Integer.MAX_VALUE;
            this.p = Integer.MAX_VALUE;
            this.q = s.g();
            this.r = s.g();
            this.s = 0;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = w.g();
        }

        public a(Context context) {
            this();
            this.b(context);
            this.b(context, true);
        }

        protected a(Bundle bundle) {
            this.a = bundle.getInt(i.a(6), i.o.q);
            this.b = bundle.getInt(i.a(7), i.o.r);
            this.c = bundle.getInt(i.a(8), i.o.s);
            this.d = bundle.getInt(i.a(9), i.o.t);
            this.e = bundle.getInt(i.a(10), i.o.u);
            this.f = bundle.getInt(i.a(11), i.o.v);
            this.g = bundle.getInt(i.a(12), i.o.w);
            this.h = bundle.getInt(i.a(13), i.o.x);
            this.i = bundle.getInt(i.a(14), i.o.y);
            this.j = bundle.getInt(i.a(15), i.o.z);
            this.k = bundle.getBoolean(i.a(16), i.o.A);
            this.l = s.a((String[])MoreObjects.firstNonNull((Object)bundle.getStringArray(i.a(17)), (Object)new String[0]));
            this.m = a.a((String[])MoreObjects.firstNonNull((Object)bundle.getStringArray(i.a(1)), (Object)new String[0]));
            this.n = bundle.getInt(i.a(2), i.o.D);
            this.o = bundle.getInt(i.a(18), i.o.E);
            this.p = bundle.getInt(i.a(19), i.o.F);
            this.q = s.a((String[])MoreObjects.firstNonNull((Object)bundle.getStringArray(i.a(20)), (Object)new String[0]));
            this.r = a.a((String[])MoreObjects.firstNonNull((Object)bundle.getStringArray(i.a(3)), (Object)new String[0]));
            this.s = bundle.getInt(i.a(4), i.o.I);
            this.t = bundle.getBoolean(i.a(5), i.o.J);
            this.u = bundle.getBoolean(i.a(21), i.o.K);
            this.v = bundle.getBoolean(i.a(22), i.o.L);
            this.w = w.a((Collection)c.a((int[])((int[])MoreObjects.firstNonNull((Object)bundle.getIntArray(i.a(23)), (Object)new int[0]))));
        }

        private static s<String> a(String[] arrstring) {
            s.a<String> a2 = s.i();
            String[] arrstring2 = com.applovin.exoplayer2.l.a.b(arrstring);
            int n2 = arrstring2.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                a2.b(ai.b((String)com.applovin.exoplayer2.l.a.b(arrstring2[i2])));
            }
            return a2.a();
        }

        private void a(Context context) {
            if (ai.a < 23 && Looper.myLooper() == null) {
                return;
            }
            CaptioningManager captioningManager = (CaptioningManager)context.getSystemService("captioning");
            if (captioningManager != null) {
                if (!captioningManager.isEnabled()) {
                    return;
                }
                this.s = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.r = s.a(ai.a((Locale)locale));
                }
            }
        }

        public a b(int n2, int n3, boolean bl) {
            this.i = n2;
            this.j = n3;
            this.k = bl;
            return this;
        }

        public a b(Context context) {
            if (ai.a >= 19) {
                this.a(context);
            }
            return this;
        }

        public a b(Context context, boolean bl) {
            Point point = ai.d((Context)context);
            return this.b(point.x, point.y, bl);
        }

        public i b() {
            return new i(this);
        }
    }

}

