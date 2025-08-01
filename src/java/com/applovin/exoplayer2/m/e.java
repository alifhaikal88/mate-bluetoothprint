/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.m;

import java.util.Arrays;

final class e {
    private a a = new a();
    private a b = new a();
    private boolean c;
    private boolean d;
    private long e = -9223372036854775807L;
    private int f;

    public void a() {
        this.a.a();
        this.b.a();
        this.c = false;
        this.e = -9223372036854775807L;
        this.f = 0;
    }

    public void a(long l2) {
        this.a.a(l2);
        if (this.a.b() && !this.d) {
            this.c = false;
        } else if (this.e != -9223372036854775807L) {
            if (!this.c || this.b.c()) {
                this.b.a();
                this.b.a(this.e);
            }
            this.c = true;
            this.b.a(l2);
        }
        if (this.c && this.b.b()) {
            a a2 = this.a;
            this.a = this.b;
            this.b = a2;
            this.c = false;
            this.d = false;
        }
        this.e = l2;
        int n2 = this.a.b() ? 0 : 1 + this.f;
        this.f = n2;
    }

    public boolean b() {
        return this.a.b();
    }

    public int c() {
        return this.f;
    }

    public long d() {
        if (this.b()) {
            return this.a.d();
        }
        return -9223372036854775807L;
    }

    public long e() {
        if (this.b()) {
            return this.a.e();
        }
        return -9223372036854775807L;
    }

    public float f() {
        if (this.b()) {
            double d2 = this.a.e();
            Double.isNaN((double)d2);
            return (float)(1.0E9 / d2);
        }
        return -1.0f;
    }

    private static final class a {
        private long a;
        private long b;
        private long c;
        private long d;
        private long e;
        private long f;
        private final boolean[] g = new boolean[15];
        private int h;

        private static int b(long l2) {
            return (int)(l2 % 15L);
        }

        public void a() {
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            this.h = 0;
            Arrays.fill((boolean[])this.g, (boolean)false);
        }

        public void a(long l2) {
            long l3 = this.d;
            if (l3 == 0L) {
                this.a = l2;
            } else if (l3 == 1L) {
                long l4;
                this.b = l4 = l2 - this.a;
                this.f = l4;
                this.e = 1L;
            } else {
                long l5 = l2 - this.c;
                int n2 = a.b(l3);
                if (Math.abs((long)(l5 - this.b)) <= 1000000L) {
                    this.e = 1L + this.e;
                    this.f = l5 + this.f;
                    boolean[] arrbl = this.g;
                    if (arrbl[n2]) {
                        arrbl[n2] = false;
                        --this.h;
                    }
                } else {
                    boolean[] arrbl = this.g;
                    if (!arrbl[n2]) {
                        arrbl[n2] = true;
                        this.h = 1 + this.h;
                    }
                }
            }
            this.d = 1L + this.d;
            this.c = l2;
        }

        public boolean b() {
            return this.d > 15L && this.h == 0;
        }

        public boolean c() {
            long l2 = this.d;
            if (l2 == 0L) {
                return false;
            }
            return this.g[a.b(l2 - 1L)];
        }

        public long d() {
            return this.f;
        }

        public long e() {
            long l2 = this.e;
            if (l2 == 0L) {
                return 0L;
            }
            return this.f / l2;
        }
    }

}

