/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.nio.ShortBuffer
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.l.a;
import java.nio.ShortBuffer;
import java.util.Arrays;

final class v {
    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public v(int n2, int n3, float f2, float f3, int n4) {
        int n5;
        int n6;
        this.a = n2;
        this.b = n3;
        this.c = f2;
        this.d = f3;
        this.e = (float)n2 / (float)n4;
        this.f = n2 / 400;
        this.g = n6 = n2 / 65;
        this.h = n5 = n6 * 2;
        this.i = new short[n5];
        this.j = new short[n5 * n3];
        this.l = new short[n5 * n3];
        this.n = new short[n5 * n3];
    }

    private int a(short[] arrs, int n2) {
        int n3;
        int n4 = this.a;
        int n5 = n4 > 4000 ? n4 / 4000 : 1;
        if (this.b == 1 && n5 == 1) {
            n3 = this.a(arrs, n2, this.f, this.g);
        } else {
            this.c(arrs, n2, n5);
            int n6 = this.a(this.i, 0, this.f / n5, this.g / n5);
            if (n5 != 1) {
                int n7;
                int n8 = n6 * n5;
                int n9 = n5 * 4;
                int n10 = n8 - n9;
                int n11 = n8 + n9;
                int n12 = this.f;
                if (n10 < n12) {
                    n10 = n12;
                }
                if (n11 > (n7 = this.g)) {
                    n11 = n7;
                }
                if (this.b == 1) {
                    n3 = this.a(arrs, n2, n10, n11);
                } else {
                    this.c(arrs, n2, 1);
                    n3 = this.a(this.i, 0, n10, n11);
                }
            } else {
                n3 = n6;
            }
        }
        int n13 = this.a(this.u, this.v) ? this.s : n3;
        this.t = this.u;
        this.s = n3;
        return n13;
    }

    private int a(short[] arrs, int n2, float f2, int n3) {
        int n4;
        if (f2 >= 2.0f) {
            n4 = (int)((float)n3 / (f2 - 1.0f));
        } else {
            this.r = (int)((float)n3 * (2.0f - f2) / (f2 - 1.0f));
            n4 = n3;
        }
        short[] arrs2 = this.a(this.l, this.m, n4);
        this.l = arrs2;
        int n5 = this.b;
        int n6 = this.m;
        int n7 = n2 + n3;
        v.a(n4, n5, arrs2, n6, arrs, n2, arrs, n7);
        this.m = n4 + this.m;
        return n4;
    }

    private int a(short[] arrs, int n2, int n3, int n4) {
        int n5 = n2 * this.b;
        int n6 = 1;
        int n7 = 255;
        int n8 = 0;
        int n9 = 0;
        while (n3 <= n4) {
            int n10 = 0;
            for (int i2 = 0; i2 < n3; ++i2) {
                n10 += Math.abs((int)(arrs[n5 + i2] - arrs[i2 + (n5 + n3)]));
            }
            if (n10 * n8 < n6 * n3) {
                n8 = n3;
                n6 = n10;
            }
            if (n10 * n7 > n9 * n3) {
                n7 = n3;
                n9 = n10;
            }
            ++n3;
        }
        this.u = n6 / n8;
        this.v = n9 / n7;
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void a(float f2) {
        int n2;
        int n3 = this.k;
        if (n3 < this.h) {
            return;
        }
        int n4 = 0;
        do {
            if (this.r > 0) {
                n2 = this.b(n4);
                continue;
            }
            int n5 = this.a(this.j, n4);
            n2 = (double)f2 > 1.0 ? n5 + this.a(this.j, n4, f2, n5) : this.b(this.j, n4, f2, n5);
        } while ((n4 += n2) + this.h <= n3);
        this.a(n4);
    }

    private void a(float f2, int n2) {
        if (this.m == n2) {
            return;
        }
        int n3 = this.a;
        int n4 = (int)((float)n3 / f2);
        do {
            if (n4 <= 16384 && n3 <= 16384) {
                int n5;
                int n6;
                this.c(n2);
                int n7 = 0;
                do {
                    int n8;
                    int n9;
                    int n10;
                    int n11;
                    n6 = this.o;
                    int n12 = n6 - 1;
                    n5 = 1;
                    if (n7 >= n12) break;
                    while ((n9 = n4 * ((n8 = this.p) + 1)) > (n10 = this.q) * n3) {
                        int n13;
                        this.l = this.a(this.l, this.m, n5);
                        for (int i2 = 0; i2 < (n13 = this.b); ++i2) {
                            this.l[i2 + n13 * this.m] = this.b(this.n, i2 + n13 * n7, n3, n4);
                        }
                        this.q = n5 + this.q;
                        this.m = n5 + this.m;
                    }
                    this.p = n11 = n8 + 1;
                    if (n11 == n3) {
                        this.p = 0;
                        if (n10 != n4) {
                            n5 = 0;
                        }
                        a.b((boolean)n5);
                        this.q = 0;
                    }
                    ++n7;
                } while (true);
                this.d(n6 - n5);
                return;
            }
            n4 /= 2;
            n3 /= 2;
        } while (true);
    }

    private void a(int n2) {
        int n3 = this.k - n2;
        short[] arrs = this.j;
        int n4 = this.b;
        System.arraycopy((Object)arrs, (int)(n2 * n4), (Object)arrs, (int)0, (int)(n4 * n3));
        this.k = n3;
    }

    private static void a(int n2, int n3, short[] arrs, int n4, short[] arrs2, int n5, short[] arrs3, int n6) {
        for (int i2 = 0; i2 < n3; ++i2) {
            int n7 = i2 + n4 * n3;
            int n8 = i2 + n6 * n3;
            int n9 = i2 + n5 * n3;
            for (int i3 = 0; i3 < n2; ++i3) {
                arrs[n7] = (short)((arrs2[n9] * (n2 - i3) + i3 * arrs3[n8]) / n2);
                n7 += n3;
                n9 += n3;
                n8 += n3;
            }
        }
    }

    private boolean a(int n2, int n3) {
        if (n2 != 0) {
            if (this.s == 0) {
                return false;
            }
            if (n3 > n2 * 3) {
                return false;
            }
            return n2 * 2 > 3 * this.t;
        }
        return false;
    }

    private short[] a(short[] arrs, int n2, int n3) {
        int n4 = arrs.length;
        int n5 = this.b;
        int n6 = n4 / n5;
        if (n2 + n3 <= n6) {
            return arrs;
        }
        return Arrays.copyOf((short[])arrs, (int)(n5 * (n3 + n6 * 3 / 2)));
    }

    private int b(int n2) {
        int n3 = Math.min((int)this.h, (int)this.r);
        this.b(this.j, n2, n3);
        this.r -= n3;
        return n3;
    }

    private int b(short[] arrs, int n2, float f2, int n3) {
        int n4;
        if (f2 < 0.5f) {
            n4 = (int)(f2 * (float)n3 / (1.0f - f2));
        } else {
            this.r = (int)((float)n3 * (2.0f * f2 - 1.0f) / (1.0f - f2));
            n4 = n3;
        }
        short[] arrs2 = this.l;
        int n5 = this.m;
        int n6 = n3 + n4;
        short[] arrs3 = this.a(arrs2, n5, n6);
        this.l = arrs3;
        int n7 = this.b;
        System.arraycopy((Object)arrs, (int)(n2 * n7), (Object)arrs3, (int)(n7 * this.m), (int)(n7 * n3));
        int n8 = this.b;
        short[] arrs4 = this.l;
        int n9 = n3 + this.m;
        int n10 = n2 + n3;
        v.a(n4, n8, arrs4, n9, arrs, n10, arrs, n2);
        this.m = n6 + this.m;
        return n4;
    }

    private short b(short[] arrs, int n2, int n3, int n4) {
        short s2 = arrs[n2];
        short s3 = arrs[n2 + this.b];
        int n5 = n3 * this.q;
        int n6 = this.p;
        int n7 = n6 * n4;
        int n8 = n4 * (n6 + 1);
        int n9 = n8 - n5;
        int n10 = n8 - n7;
        return (short)((s2 * n9 + s3 * (n10 - n9)) / n10);
    }

    private void b(short[] arrs, int n2, int n3) {
        short[] arrs2 = this.a(this.l, this.m, n3);
        this.l = arrs2;
        int n4 = this.b;
        System.arraycopy((Object)arrs, (int)(n2 * n4), (Object)arrs2, (int)(n4 * this.m), (int)(n4 * n3));
        this.m = n3 + this.m;
    }

    private void c(int n2) {
        int n3 = this.m - n2;
        short[] arrs = this.a(this.n, this.o, n3);
        this.n = arrs;
        short[] arrs2 = this.l;
        int n4 = this.b;
        System.arraycopy((Object)arrs2, (int)(n2 * n4), (Object)arrs, (int)(n4 * this.o), (int)(n4 * n3));
        this.m = n2;
        this.o = n3 + this.o;
    }

    private void c(short[] arrs, int n2, int n3) {
        int n4 = this.h / n3;
        int n5 = this.b;
        int n6 = n3 * n5;
        int n7 = n2 * n5;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n8 = 0;
            for (int i3 = 0; i3 < n6; ++i3) {
                n8 += arrs[i3 + (n7 + i2 * n6)];
            }
            int n9 = n8 / n6;
            this.i[i2] = (short)n9;
        }
    }

    private void d(int n2) {
        if (n2 == 0) {
            return;
        }
        short[] arrs = this.n;
        int n3 = this.b;
        System.arraycopy((Object)arrs, (int)(n2 * n3), (Object)arrs, (int)0, (int)(n3 * (this.o - n2)));
        this.o -= n2;
    }

    private void e() {
        int n2 = this.m;
        float f2 = this.c;
        float f3 = this.d;
        float f4 = f2 / f3;
        float f5 = f3 * this.e;
        double d2 = f4;
        if (!(d2 > 1.00001) && !(d2 < 0.99999)) {
            this.b(this.j, 0, this.k);
            this.k = 0;
        } else {
            this.a(f4);
        }
        if (f5 != 1.0f) {
            this.a(f5, n2);
        }
    }

    public int a() {
        return 2 * (this.k * this.b);
    }

    public void a(ShortBuffer shortBuffer) {
        int n2 = shortBuffer.remaining();
        int n3 = this.b;
        int n4 = n2 / n3;
        int n5 = 2 * (n3 * n4);
        short[] arrs = this.a(this.j, this.k, n4);
        this.j = arrs;
        shortBuffer.get(arrs, this.k * this.b, n5 / 2);
        this.k = n4 + this.k;
        this.e();
    }

    public void b() {
        int n2;
        int n3;
        int n4;
        int n5 = this.k;
        float f2 = this.c;
        float f3 = this.d;
        float f4 = f2 / f3;
        float f5 = f3 * this.e;
        int n6 = this.m + (int)(0.5f + ((float)n5 / f4 + (float)this.o) / f5);
        this.j = this.a(this.j, n5, n5 + 2 * this.h);
        for (int i2 = 0; i2 < (n4 = (n2 = this.h) * 2) * (n3 = this.b); ++i2) {
            this.j[i2 + n3 * n5] = 0;
        }
        this.k += n2 * 2;
        this.e();
        if (this.m > n6) {
            this.m = n6;
        }
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }

    public void b(ShortBuffer shortBuffer) {
        int n2;
        int n3 = Math.min((int)(shortBuffer.remaining() / this.b), (int)this.m);
        shortBuffer.put(this.l, 0, n3 * this.b);
        this.m = n2 = this.m - n3;
        short[] arrs = this.l;
        int n4 = this.b;
        System.arraycopy((Object)arrs, (int)(n3 * n4), (Object)arrs, (int)0, (int)(n2 * n4));
    }

    public void c() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
    }

    public int d() {
        return 2 * (this.m * this.b);
    }
}

