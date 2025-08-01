/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Parcelable
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2;

import android.os.Bundle;
import android.os.Parcelable;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.c;
import com.applovin.exoplayer2.m.b;
import com.applovin.exoplayer2.v$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class v
implements g {
    public static final g.a<v> F;
    private static final v G;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    private int H;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final com.applovin.exoplayer2.g.a j;
    public final String k;
    public final String l;
    public final int m;
    public final List<byte[]> n;
    public final e o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;
    public final byte[] v;
    public final int w;
    public final b x;
    public final int y;
    public final int z;

    public static /* synthetic */ v $r8$lambda$dBbEKk5-e-xWWhQWcXUpiOL0wEY(Bundle bundle) {
        return v.a(bundle);
    }

    static {
        G = new a().a();
        F = v$$ExternalSyntheticLambda0.INSTANCE;
    }

    private v(a a2) {
        e e2;
        int n2;
        int n3;
        this.a = a2.a;
        this.b = a2.b;
        this.c = ai.b(a2.c);
        this.d = a2.d;
        this.e = a2.e;
        this.f = n2 = a2.f;
        this.g = n3 = a2.g;
        if (n3 != -1) {
            n2 = n3;
        }
        this.h = n2;
        this.i = a2.h;
        this.j = a2.i;
        this.k = a2.j;
        this.l = a2.k;
        this.m = a2.l;
        List list = a2.m == null ? Collections.emptyList() : a2.m;
        this.n = list;
        this.o = e2 = a2.n;
        this.p = a2.o;
        this.q = a2.p;
        this.r = a2.q;
        this.s = a2.r;
        int n4 = a2.s == -1 ? 0 : a2.s;
        this.t = n4;
        float f2 = a2.t == -1.0f ? 1.0f : a2.t;
        this.u = f2;
        this.v = a2.u;
        this.w = a2.v;
        this.x = a2.w;
        this.y = a2.x;
        this.z = a2.y;
        this.A = a2.z;
        int n5 = a2.A == -1 ? 0 : a2.A;
        this.B = n5;
        int n6 = a2.B == -1 ? 0 : a2.B;
        this.C = n6;
        this.D = a2.C;
        if (a2.D == 0 && e2 != null) {
            this.E = 1;
            return;
        }
        this.E = a2.D;
    }

    private static v a(Bundle bundle) {
        a a2 = new a();
        c.a(bundle);
        int n2 = 0;
        String string = bundle.getString(v.b(0));
        v v2 = G;
        a2.a(v.a(string, v2.a)).b(v.a(bundle.getString(v.b(1)), v2.b)).c(v.a(bundle.getString(v.b(2)), v2.c)).b(bundle.getInt(v.b(3), v2.d)).c(bundle.getInt(v.b(4), v2.e)).d(bundle.getInt(v.b(5), v2.f)).e(bundle.getInt(v.b(6), v2.g)).d(v.a(bundle.getString(v.b(7)), v2.i)).a(v.a((com.applovin.exoplayer2.g.a)bundle.getParcelable(v.b(8)), v2.j)).e(v.a(bundle.getString(v.b(9)), v2.k)).f(v.a(bundle.getString(v.b(10)), v2.l)).f(bundle.getInt(v.b(11), v2.m));
        ArrayList arrayList = new ArrayList();
        do {
            byte[] arrby;
            if ((arrby = bundle.getByteArray(v.c(n2))) == null) {
                a a3 = a2.a((List<byte[]>)arrayList).a((e)bundle.getParcelable(v.b(13)));
                String string2 = v.b(14);
                v v3 = G;
                a3.a(bundle.getLong(string2, v3.p)).g(bundle.getInt(v.b(15), v3.q)).h(bundle.getInt(v.b(16), v3.r)).a(bundle.getFloat(v.b(17), v3.s)).i(bundle.getInt(v.b(18), v3.t)).b(bundle.getFloat(v.b(19), v3.u)).a(bundle.getByteArray(v.b(20))).j(bundle.getInt(v.b(21), v3.w)).a(c.a(b.e, bundle.getBundle(v.b(22)))).k(bundle.getInt(v.b(23), v3.y)).l(bundle.getInt(v.b(24), v3.z)).m(bundle.getInt(v.b(25), v3.A)).n(bundle.getInt(v.b(26), v3.B)).o(bundle.getInt(v.b(27), v3.C)).p(bundle.getInt(v.b(28), v3.D)).q(bundle.getInt(v.b(29), v3.E));
                return a2.a();
            }
            arrayList.add((Object)arrby);
            ++n2;
        } while (true);
    }

    private static <T> T a(T t2, T t3) {
        if (t2 != null) {
            return t2;
        }
        return t3;
    }

    private static String b(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    private static String c(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(v.b(12));
        stringBuilder.append("_");
        stringBuilder.append(Integer.toString((int)n2, (int)36));
        return stringBuilder.toString();
    }

    public a a() {
        return new a(this);
    }

    public v a(int n2) {
        return this.a().q(n2).a();
    }

    public boolean a(v v2) {
        if (this.n.size() != v2.n.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.n.size(); ++i2) {
            if (Arrays.equals((byte[])((byte[])this.n.get(i2)), (byte[])((byte[])v2.n.get(i2)))) continue;
            return false;
        }
        return true;
    }

    public int b() {
        int n2 = this.q;
        int n3 = -1;
        if (n2 != n3) {
            int n4 = this.r;
            if (n4 == n3) {
                return n3;
            }
            n3 = n2 * n4;
        }
        return n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            int n2;
            if (this.getClass() != object.getClass()) {
                return false;
            }
            v v2 = (v)object;
            int n3 = this.H;
            if (n3 != 0 && (n2 = v2.H) != 0 && n3 != n2) {
                return false;
            }
            return this.d == v2.d && this.e == v2.e && this.f == v2.f && this.g == v2.g && this.m == v2.m && this.p == v2.p && this.q == v2.q && this.r == v2.r && this.t == v2.t && this.w == v2.w && this.y == v2.y && this.z == v2.z && this.A == v2.A && this.B == v2.B && this.C == v2.C && this.D == v2.D && this.E == v2.E && Float.compare((float)this.s, (float)v2.s) == 0 && Float.compare((float)this.u, (float)v2.u) == 0 && ai.a((Object)this.a, (Object)v2.a) && ai.a((Object)this.b, (Object)v2.b) && ai.a((Object)this.i, (Object)v2.i) && ai.a((Object)this.k, (Object)v2.k) && ai.a((Object)this.l, (Object)v2.l) && ai.a((Object)this.c, (Object)v2.c) && Arrays.equals((byte[])this.v, (byte[])v2.v) && ai.a(this.j, (Object)v2.j) && ai.a(this.x, (Object)v2.x) && ai.a(this.o, (Object)v2.o) && this.a(v2);
        }
        return false;
    }

    public int hashCode() {
        if (this.H == 0) {
            String string = this.a;
            int n2 = string == null ? 0 : string.hashCode();
            int n3 = 31 * (527 + n2);
            String string2 = this.b;
            int n4 = string2 != null ? string2.hashCode() : 0;
            int n5 = 31 * (n3 + n4);
            String string3 = this.c;
            int n6 = string3 == null ? 0 : string3.hashCode();
            int n7 = 31 * (31 * (31 * (31 * (31 * (n5 + n6) + this.d) + this.e) + this.f) + this.g);
            String string4 = this.i;
            int n8 = string4 == null ? 0 : string4.hashCode();
            int n9 = 31 * (n7 + n8);
            com.applovin.exoplayer2.g.a a2 = this.j;
            int n10 = a2 == null ? 0 : a2.hashCode();
            int n11 = 31 * (n9 + n10);
            String string5 = this.k;
            int n12 = string5 == null ? 0 : string5.hashCode();
            int n13 = 31 * (n11 + n12);
            String string6 = this.l;
            int n14 = string6 == null ? 0 : string6.hashCode();
            this.H = 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (n13 + n14) + this.m) + (int)this.p) + this.q) + this.r) + Float.floatToIntBits((float)this.s)) + this.t) + Float.floatToIntBits((float)this.u)) + this.w) + this.y) + this.z) + this.A) + this.B) + this.C) + this.D) + this.E;
        }
        return this.H;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Format(");
        stringBuilder.append(this.a);
        stringBuilder.append(", ");
        stringBuilder.append(this.b);
        stringBuilder.append(", ");
        stringBuilder.append(this.k);
        stringBuilder.append(", ");
        stringBuilder.append(this.l);
        stringBuilder.append(", ");
        stringBuilder.append(this.i);
        stringBuilder.append(", ");
        stringBuilder.append(this.h);
        stringBuilder.append(", ");
        stringBuilder.append(this.c);
        stringBuilder.append(", [");
        stringBuilder.append(this.q);
        stringBuilder.append(", ");
        stringBuilder.append(this.r);
        stringBuilder.append(", ");
        stringBuilder.append(this.s);
        stringBuilder.append("], [");
        stringBuilder.append(this.y);
        stringBuilder.append(", ");
        stringBuilder.append(this.z);
        stringBuilder.append("])");
        return stringBuilder.toString();
    }

    public static final class a {
        private int A;
        private int B;
        private int C;
        private int D;
        private String a;
        private String b;
        private String c;
        private int d;
        private int e;
        private int f;
        private int g;
        private String h;
        private com.applovin.exoplayer2.g.a i;
        private String j;
        private String k;
        private int l;
        private List<byte[]> m;
        private e n;
        private long o;
        private int p;
        private int q;
        private float r;
        private int s;
        private float t;
        private byte[] u;
        private int v;
        private b w;
        private int x;
        private int y;
        private int z;

        public a() {
            this.f = -1;
            this.g = -1;
            this.l = -1;
            this.o = Long.MAX_VALUE;
            this.p = -1;
            this.q = -1;
            this.r = -1.0f;
            this.t = 1.0f;
            this.v = -1;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.C = -1;
            this.D = 0;
        }

        private a(v v2) {
            this.a = v2.a;
            this.b = v2.b;
            this.c = v2.c;
            this.d = v2.d;
            this.e = v2.e;
            this.f = v2.f;
            this.g = v2.g;
            this.h = v2.i;
            this.i = v2.j;
            this.j = v2.k;
            this.k = v2.l;
            this.l = v2.m;
            this.m = v2.n;
            this.n = v2.o;
            this.o = v2.p;
            this.p = v2.q;
            this.q = v2.r;
            this.r = v2.s;
            this.s = v2.t;
            this.t = v2.u;
            this.u = v2.v;
            this.v = v2.w;
            this.w = v2.x;
            this.x = v2.y;
            this.y = v2.z;
            this.z = v2.A;
            this.A = v2.B;
            this.B = v2.C;
            this.C = v2.D;
            this.D = v2.E;
        }

        public a a(float f2) {
            this.r = f2;
            return this;
        }

        public a a(int n2) {
            this.a = Integer.toString((int)n2);
            return this;
        }

        public a a(long l2) {
            this.o = l2;
            return this;
        }

        public a a(e e2) {
            this.n = e2;
            return this;
        }

        public a a(com.applovin.exoplayer2.g.a a2) {
            this.i = a2;
            return this;
        }

        public a a(b b2) {
            this.w = b2;
            return this;
        }

        public a a(String string) {
            this.a = string;
            return this;
        }

        public a a(List<byte[]> list) {
            this.m = list;
            return this;
        }

        public a a(byte[] arrby) {
            this.u = arrby;
            return this;
        }

        public v a() {
            return new v(this);
        }

        public a b(float f2) {
            this.t = f2;
            return this;
        }

        public a b(int n2) {
            this.d = n2;
            return this;
        }

        public a b(String string) {
            this.b = string;
            return this;
        }

        public a c(int n2) {
            this.e = n2;
            return this;
        }

        public a c(String string) {
            this.c = string;
            return this;
        }

        public a d(int n2) {
            this.f = n2;
            return this;
        }

        public a d(String string) {
            this.h = string;
            return this;
        }

        public a e(int n2) {
            this.g = n2;
            return this;
        }

        public a e(String string) {
            this.j = string;
            return this;
        }

        public a f(int n2) {
            this.l = n2;
            return this;
        }

        public a f(String string) {
            this.k = string;
            return this;
        }

        public a g(int n2) {
            this.p = n2;
            return this;
        }

        public a h(int n2) {
            this.q = n2;
            return this;
        }

        public a i(int n2) {
            this.s = n2;
            return this;
        }

        public a j(int n2) {
            this.v = n2;
            return this;
        }

        public a k(int n2) {
            this.x = n2;
            return this;
        }

        public a l(int n2) {
            this.y = n2;
            return this;
        }

        public a m(int n2) {
            this.z = n2;
            return this;
        }

        public a n(int n2) {
            this.A = n2;
            return this;
        }

        public a o(int n2) {
            this.B = n2;
            return this;
        }

        public a p(int n2) {
            this.C = n2;
            return this;
        }

        public a q(int n2) {
            this.D = n2;
            return this;
        }
    }

}

