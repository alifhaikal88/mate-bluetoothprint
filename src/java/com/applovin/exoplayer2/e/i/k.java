/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.i.af
 *  com.applovin.exoplayer2.e.i.j
 *  com.applovin.exoplayer2.e.i.r
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Double
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import android.util.Pair;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.af;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.r;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class k
implements j {
    private static final double[] c = new double[]{23.976023976023978, 24.0, 25.0, 29.97002997002997, 30.0, 50.0, 59.94005994005994, 60.0};
    private String a;
    private x b;
    private final af d;
    private final y e;
    private final r f;
    private final boolean[] g;
    private final a h;
    private long i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;

    public k() {
        this(null);
    }

    k(af af2) {
        this.d = af2;
        this.g = new boolean[4];
        this.h = new a(128);
        if (af2 != null) {
            this.f = new r(178, 128);
            this.e = new y();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    private static Pair<v, Long> a(a a2, String string) {
        double[] arrd;
        int n2;
        float f2;
        int n3;
        byte[] arrby;
        block5 : {
            float f3;
            int n4;
            block6 : {
                block2 : {
                    block3 : {
                        block4 : {
                            arrby = Arrays.copyOf((byte[])a2.c, (int)a2.a);
                            int n5 = 255 & arrby[4];
                            int n6 = 255 & arrby[5];
                            int n7 = 255 & arrby[6];
                            n2 = n5 << 4 | n6 >> 4;
                            n3 = n7 | (n6 & 15) << 8;
                            int n8 = (240 & arrby[7]) >> 4;
                            if (n8 == 2) break block2;
                            if (n8 == 3) break block3;
                            if (n8 == 4) break block4;
                            f2 = 1.0f;
                            break block5;
                        }
                        f3 = n3 * 121;
                        n4 = n2 * 100;
                        break block6;
                    }
                    f3 = n3 * 16;
                    n4 = n2 * 9;
                    break block6;
                }
                f3 = n3 * 4;
                n4 = n2 * 3;
            }
            f2 = f3 / (float)n4;
        }
        v v2 = new v.a().a(string).f("video/mpeg2").g(n2).h(n3).b(f2).a(Collections.singletonList((Object)arrby)).a();
        long l2 = 0L;
        int n9 = -1 + (15 & arrby[7]);
        if (n9 >= 0 && n9 < (arrd = c).length) {
            double d2 = arrd[n9];
            int n10 = 9 + a2.b;
            int n11 = (96 & arrby[n10]) >> 5;
            int n12 = 31 & arrby[n10];
            if (n11 != n12) {
                double d3 = n11;
                Double.isNaN((double)d3);
                double d4 = d3 + 1.0;
                double d5 = n12 + 1;
                Double.isNaN((double)d5);
                d2 *= d4 / d5;
            }
            l2 = (long)(1000000.0 / d2);
        }
        return Pair.create((Object)v2, (Object)l2);
    }

    public void a() {
        com.applovin.exoplayer2.l.v.a((boolean[])this.g);
        this.h.a();
        r r2 = this.f;
        if (r2 != null) {
            r2.a();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    public void a(long l2, int n2) {
        this.m = l2;
    }

    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        d2.a();
        this.a = d2.c();
        this.b = j2.a(d2.b(), 2);
        af af2 = this.d;
        if (af2 != null) {
            af2.a(j2, d2);
        }
    }

    public void a(y y2) {
        com.applovin.exoplayer2.l.a.a(this.b);
        int n2 = y2.c();
        int n3 = y2.b();
        byte[] arrby = y2.d();
        this.i += (long)y2.a();
        this.b.a(y2, y2.a());
        do {
            r r2;
            int n4;
            if ((n4 = com.applovin.exoplayer2.l.v.a((byte[])arrby, (int)n2, (int)n3, (boolean[])this.g)) == n3) {
                r r3;
                if (!this.k) {
                    this.h.a(arrby, n2, n3);
                }
                if ((r3 = this.f) != null) {
                    r3.a(arrby, n2, n3);
                }
                return;
            }
            byte[] arrby2 = y2.d();
            int n5 = n4 + 3;
            int n6 = 255 & arrby2[n5];
            int n7 = n4 - n2;
            if (!this.k) {
                int n8;
                if (n7 > 0) {
                    this.h.a(arrby, n2, n4);
                }
                if (this.h.a(n6, n8 = n7 < 0 ? -n7 : 0)) {
                    Pair<v, Long> pair = k.a(this.h, com.applovin.exoplayer2.l.a.b(this.a));
                    this.b.a((v)pair.first);
                    this.l = (Long)pair.second;
                    this.k = true;
                }
            }
            if ((r2 = this.f) != null) {
                int n9;
                if (n7 > 0) {
                    r2.a(arrby, n2, n4);
                    n9 = 0;
                } else {
                    n9 = -n7;
                }
                if (this.f.b(n9)) {
                    int n10 = com.applovin.exoplayer2.l.v.a((byte[])this.f.a, (int)this.f.b);
                    ((y)ai.a((Object)this.e)).a(this.f.a, n10);
                    ((af)ai.a((Object)this.d)).a(this.o, this.e);
                }
                if (n6 == 178 && y2.d()[n4 + 2] == 1) {
                    this.f.a(n6);
                }
            }
            if (n6 != 0 && n6 != 179) {
                if (n6 == 184) {
                    this.p = true;
                }
            } else {
                int n11;
                long l2;
                int n12 = n3 - n4;
                if (this.q && this.k && (l2 = this.o) != -9223372036854775807L) {
                    int n13 = this.p;
                    long l3 = this.i;
                    n11 = n6;
                    int n14 = (int)(l3 - this.n) - n12;
                    this.b.a(l2, n13, n14, n12, null);
                } else {
                    n11 = n6;
                }
                if (!this.j || this.q) {
                    this.n = this.i - (long)n12;
                    long l4 = this.m;
                    if (l4 == -9223372036854775807L) {
                        long l5 = this.o;
                        l4 = l5 != -9223372036854775807L ? l5 + this.l : -9223372036854775807L;
                    }
                    this.o = l4;
                    this.p = false;
                    this.m = -9223372036854775807L;
                    this.j = true;
                }
                boolean bl = false;
                if (n11 == 0) {
                    bl = true;
                }
                this.q = bl;
            }
            n2 = n5;
        } while (true);
    }

    public void b() {
    }

    private static final class a {
        private static final byte[] d = new byte[]{0, 0, 1};
        public int a;
        public int b;
        public byte[] c;
        private boolean e;

        public a(int n2) {
            this.c = new byte[n2];
        }

        public void a() {
            this.e = false;
            this.a = 0;
            this.b = 0;
        }

        public void a(byte[] arrby, int n2, int n3) {
            if (!this.e) {
                return;
            }
            byte[] arrby2 = this.c;
            int n4 = arrby2.length;
            int n5 = this.a;
            int n6 = n3 - n2;
            if (n4 < n5 + n6) {
                this.c = Arrays.copyOf((byte[])arrby2, (int)(2 * (n5 + n6)));
            }
            System.arraycopy((Object)arrby, (int)n2, (Object)this.c, (int)this.a, (int)n6);
            this.a = n6 + this.a;
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Lifted jumps to return sites
         */
        public boolean a(int var1_1, int var2_2) {
            if (!this.e) ** GOTO lbl8
            this.a = var4_3 = this.a - var2_2;
            if (this.b == 0 && var1_1 == 181) {
                this.b = var4_3;
            } else {
                this.e = false;
                return true;
lbl8: // 1 sources:
                if (var1_1 == 179) {
                    this.e = true;
                }
            }
            var3_4 = a.d;
            this.a(var3_4, 0, var3_4.length);
            return false;
        }
    }

}

