/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$a
 *  com.applovin.exoplayer2.e.w
 *  com.applovin.exoplayer2.l.ai
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;

public abstract class a {
    protected final a a;
    protected final f b;
    protected c c;
    private final int d;

    protected a(d d2, f f2, long l2, long l3, long l4, long l5, long l6, long l7, int n2) {
        a a2;
        this.b = f2;
        this.d = n2;
        this.a = a2 = new a(d2, l2, l3, l4, l5, l6, l7);
    }

    protected final int a(i i2, long l2, u u2) {
        if (l2 == i2.c()) {
            return 0;
        }
        u2.a = l2;
        return 1;
    }

    public int a(i i2, u u2) throws IOException {
        long l2;
        do {
            c c2 = com.applovin.exoplayer2.l.a.a(this.c);
            long l3 = c2.a();
            long l4 = c2.b();
            l2 = c2.e();
            if (l4 - l3 <= (long)this.d) {
                this.a(false, l3);
                return this.a(i2, l3, u2);
            }
            if (!this.a(i2, l2)) {
                return this.a(i2, l2, u2);
            }
            i2.a();
            e e2 = this.b.a(i2, c2.c());
            int n2 = e2.b;
            if (n2 == -3) break;
            if (n2 != -2) {
                if (n2 != -1) {
                    if (n2 == 0) {
                        this.a(i2, e2.d);
                        this.a(true, e2.d);
                        return this.a(i2, e2.d, u2);
                    }
                    throw new IllegalStateException("Invalid case");
                }
                c2.b(e2.c, e2.d);
                continue;
            }
            c2.a(e2.c, e2.d);
        } while (true);
        this.a(false, l2);
        return this.a(i2, l2, u2);
    }

    public final v a() {
        return this.a;
    }

    public final void a(long l2) {
        c c2 = this.c;
        if (c2 != null && c2.d() == l2) {
            return;
        }
        this.c = this.b(l2);
    }

    protected final void a(boolean bl, long l2) {
        this.c = null;
        this.b.a();
        this.b(bl, l2);
    }

    protected final boolean a(i i2, long l2) throws IOException {
        long l3 = l2 - i2.c();
        if (l3 >= 0L && l3 <= 262144L) {
            i2.b((int)l3);
            return true;
        }
        return false;
    }

    protected c b(long l2) {
        c c2 = new c(l2, this.a.b(l2), this.a.c, this.a.d, this.a.e, this.a.f, this.a.g);
        return c2;
    }

    protected void b(boolean bl, long l2) {
    }

    public final boolean b() {
        return this.c != null;
    }

    public static class a
    implements v {
        private final d a;
        private final long b;
        private final long c;
        private final long d;
        private final long e;
        private final long f;
        private final long g;

        public a(d d2, long l2, long l3, long l4, long l5, long l6, long l7) {
            this.a = d2;
            this.b = l2;
            this.c = l3;
            this.d = l4;
            this.e = l5;
            this.f = l6;
            this.g = l7;
        }

        public v.a a(long l2) {
            return new v.a(new w(l2, c.a(this.a.timeUsToTargetTime(l2), this.c, this.d, this.e, this.f, this.g)));
        }

        public boolean a() {
            return true;
        }

        public long b() {
            return this.b;
        }

        public long b(long l2) {
            return this.a.timeUsToTargetTime(l2);
        }
    }

    public static final class b
    implements d {
        @Override
        public long timeUsToTargetTime(long l2) {
            return l2;
        }
    }

    protected static class c {
        private final long a;
        private final long b;
        private final long c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;

        protected c(long l2, long l3, long l4, long l5, long l6, long l7, long l8) {
            this.a = l2;
            this.b = l3;
            this.d = l4;
            this.e = l5;
            this.f = l6;
            this.g = l7;
            this.c = l8;
            this.h = c.a(l3, l4, l5, l6, l7, l8);
        }

        private long a() {
            return this.f;
        }

        protected static long a(long l2, long l3, long l4, long l5, long l6, long l7) {
            if (l5 + 1L < l6) {
                if (l3 + 1L >= l4) {
                    return l5;
                }
                long l8 = l2 - l3;
                long l9 = (long)((float)(l6 - l5) / (float)(l4 - l3) * (float)l8);
                long l10 = l9 / 20L;
                return ai.a((long)(l9 + l5 - l7 - l10), (long)l5, (long)(l6 - 1L));
            }
            return l5;
        }

        private void a(long l2, long l3) {
            this.d = l2;
            this.f = l3;
            this.f();
        }

        private long b() {
            return this.g;
        }

        private void b(long l2, long l3) {
            this.e = l2;
            this.g = l3;
            this.f();
        }

        private long c() {
            return this.b;
        }

        private long d() {
            return this.a;
        }

        private long e() {
            return this.h;
        }

        private void f() {
            this.h = c.a(this.b, this.d, this.e, this.f, this.g, this.c);
        }
    }

    protected static interface d {
        public long timeUsToTargetTime(long var1);
    }

    public static final class e {
        public static final e a;
        private final int b;
        private final long c;
        private final long d;

        static {
            e e2;
            a = e2 = new e(-3, -9223372036854775807L, -1L);
        }

        private e(int n2, long l2, long l3) {
            this.b = n2;
            this.c = l2;
            this.d = l3;
        }

        public static e a(long l2) {
            e e2 = new e(0, -9223372036854775807L, l2);
            return e2;
        }

        public static e a(long l2, long l3) {
            e e2 = new e(-1, l2, l3);
            return e2;
        }

        public static e b(long l2, long l3) {
            e e2 = new e(-2, l2, l3);
            return e2;
        }
    }

    protected static interface f {
        public e a(i var1, long var2) throws IOException;

        public void a();
    }

}

