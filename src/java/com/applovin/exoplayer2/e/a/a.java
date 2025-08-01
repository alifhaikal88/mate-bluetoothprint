/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.a.a$
 *  com.applovin.exoplayer2.e.a.a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.d
 *  com.applovin.exoplayer2.e.h
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.io.EOFException
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e.a;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.a.a$;
import com.applovin.exoplayer2.e.d;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.v;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class a
implements h {
    public static final l a = $ExternalSyntheticLambda0.INSTANCE;
    private static final int[] b = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] c;
    private static final byte[] d;
    private static final byte[] e;
    private static final int f;
    private final byte[] g;
    private final int h;
    private boolean i;
    private long j;
    private int k;
    private int l;
    private boolean m;
    private long n;
    private int o;
    private int p;
    private long q;
    private j r;
    private x s;
    private v t;
    private boolean u;

    public static /* synthetic */ h[] $r8$lambda$-dAKx2ct7wXlDJYTSLKPfY9ZA9A() {
        return arrh = new h[]{new a()};
    }

    static {
        int[] arrn = new int[]{18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        c = arrn;
        d = com.applovin.exoplayer2.l.ai.c((String)"#!AMR\n");
        e = com.applovin.exoplayer2.l.ai.c((String)"#!AMR-WB\n");
        f = arrn[8];
    }

    public a() {
        this(0);
    }

    public a(int n2) {
        if ((n2 & 2) != 0) {
            n2 |= 1;
        }
        this.h = n2;
        this.g = new byte[1];
        this.o = -1;
    }

    private int a(int n2) throws ai {
        if (!this.b(n2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal AMR ");
            String string = this.i ? "WB" : "NB";
            stringBuilder.append(string);
            stringBuilder.append(" frame type ");
            stringBuilder.append(n2);
            throw ai.b((String)stringBuilder.toString(), null);
        }
        if (this.i) {
            return c[n2];
        }
        return b[n2];
    }

    private static int a(int n2, long l2) {
        return (int)(1000000L * (long)(n2 * 8) / l2);
    }

    private v a(long l2, boolean bl) {
        int n2 = a.a(this.o, 20000L);
        d d2 = new d(l2, this.n, n2, this.o, bl);
        return d2;
    }

    private void a() {
        if (!this.u) {
            this.u = true;
            boolean bl = this.i;
            String string = bl ? "audio/amr-wb" : "audio/3gpp";
            int n2 = bl ? 16000 : 8000;
            this.s.a(new v.a().f(string).f(f).k(1).l(n2).a());
        }
    }

    private void a(long l2, int n2) {
        int n3;
        if (this.m) {
            return;
        }
        int n4 = this.h;
        if ((n4 & 1) != 0 && l2 != -1L && ((n3 = this.o) == -1 || n3 == this.k)) {
            if (this.p >= 20 || n2 == -1) {
                v v2;
                boolean bl = (n4 & 2) != 0;
                this.t = v2 = this.a(l2, bl);
                this.r.a(v2);
                this.m = true;
                return;
            }
        } else {
            v.b b2 = new v.b(-9223372036854775807L);
            this.t = b2;
            this.r.a((v)b2);
            this.m = true;
        }
    }

    private static boolean a(i i2, byte[] arrby) throws IOException {
        i2.a();
        byte[] arrby2 = new byte[arrby.length];
        i2.d(arrby2, 0, arrby.length);
        return Arrays.equals((byte[])arrby2, (byte[])arrby);
    }

    private void b() {
        com.applovin.exoplayer2.l.a.a(this.s);
        com.applovin.exoplayer2.l.ai.a((Object)this.r);
    }

    private boolean b(int n2) {
        return n2 >= 0 && n2 <= 15 && (this.c(n2) || this.d(n2));
    }

    private boolean b(i i2) throws IOException {
        byte[] arrby = d;
        if (a.a(i2, arrby)) {
            this.i = false;
            i2.b(arrby.length);
            return true;
        }
        byte[] arrby2 = e;
        if (a.a(i2, arrby2)) {
            this.i = true;
            i2.b(arrby2.length);
            return true;
        }
        return false;
    }

    private int c(i i2) throws IOException {
        int n2;
        int n3;
        if (this.l == 0) {
            int n4;
            try {
                this.k = n4 = this.d(i2);
            }
            catch (EOFException eOFException) {
                return -1;
            }
            this.l = n4;
            if (this.o == -1) {
                this.n = i2.c();
                this.o = this.k;
            }
            if (this.o == this.k) {
                this.p = 1 + this.p;
            }
        }
        if ((n2 = this.s.a((g)i2, this.l, true)) == -1) {
            return -1;
        }
        this.l = n3 = this.l - n2;
        if (n3 > 0) {
            return 0;
        }
        this.s.a(this.q + this.j, 1, this.k, 0, null);
        this.j = 20000L + this.j;
        return 0;
    }

    private boolean c(int n2) {
        return this.i && (n2 < 10 || n2 > 13);
    }

    private int d(i i2) throws IOException {
        i2.a();
        i2.d(this.g, 0, 1);
        byte by = this.g[0];
        if ((by & 131) <= 0) {
            return this.a(15 & by >> 3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid padding bits for frame header ");
        stringBuilder.append((int)by);
        throw ai.b((String)stringBuilder.toString(), null);
    }

    private boolean d(int n2) {
        return !this.i && (n2 < 12 || n2 > 14);
    }

    public int a(i i2, u u2) throws IOException {
        this.b();
        if (i2.c() == 0L && !this.b(i2)) {
            throw ai.b((String)"Could not find AMR header.", null);
        }
        this.a();
        int n2 = this.c(i2);
        this.a(i2.d(), n2);
        return n2;
    }

    public void a(long l2, long l3) {
        v v2;
        this.j = 0L;
        this.k = 0;
        this.l = 0;
        if (l2 != 0L && (v2 = this.t) instanceof d) {
            this.q = ((d)v2).b(l2);
            return;
        }
        this.q = 0L;
    }

    public void a(j j2) {
        this.r = j2;
        this.s = j2.a(0, 1);
        j2.a();
    }

    public boolean a(i i2) throws IOException {
        return this.b(i2);
    }

    public void c() {
    }
}

