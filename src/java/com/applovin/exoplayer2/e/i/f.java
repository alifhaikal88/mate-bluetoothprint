/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.g;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class f
implements j {
    private static final byte[] a = new byte[]{73, 68, 51};
    private final boolean b;
    private final com.applovin.exoplayer2.l.x c = new com.applovin.exoplayer2.l.x(new byte[7]);
    private final y d = new y(Arrays.copyOf((byte[])a, (int)10));
    private final String e;
    private String f;
    private x g;
    private x h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private long r;
    private int s;
    private long t;
    private x u;
    private long v;

    public f(boolean bl) {
        this(bl, null);
    }

    public f(boolean bl, String string) {
        this.e();
        this.n = -1;
        this.o = -1;
        this.r = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.b = bl;
        this.e = string;
    }

    private void a(x x2, long l2, int n2, int n3) {
        this.i = 4;
        this.j = n2;
        this.u = x2;
        this.v = l2;
        this.s = n3;
    }

    private boolean a(byte by, byte by2) {
        return f.a((by & 255) << 8 | by2 & 255);
    }

    public static boolean a(int n2) {
        return (n2 & 65526) == 65520;
    }

    private boolean a(y y2, int n2) {
        y2.d(n2 + 1);
        if (!this.b(y2, this.c.a, 1)) {
            return false;
        }
        this.c.a(4);
        int n3 = this.c.c(1);
        int n4 = this.n;
        if (n4 != -1 && n3 != n4) {
            return false;
        }
        if (this.o != -1) {
            if (!this.b(y2, this.c.a, 1)) {
                return true;
            }
            this.c.a(2);
            if (this.c.c(4) != this.o) {
                return false;
            }
            y2.d(n2 + 2);
        }
        if (!this.b(y2, this.c.a, 4)) {
            return true;
        }
        this.c.a(14);
        int n5 = this.c.c(13);
        if (n5 < 7) {
            return false;
        }
        byte[] arrby = y2.d();
        int n6 = n2 + n5;
        int n7 = y2.b();
        if (n6 >= n7) {
            return true;
        }
        if (arrby[n6] == -1) {
            int n8 = n6 + 1;
            if (n8 == n7) {
                return true;
            }
            return this.a((byte)-1, arrby[n8]) && (8 & arrby[n8]) >> 3 == n3;
        }
        if (arrby[n6] != 73) {
            return false;
        }
        int n9 = n6 + 1;
        if (n9 == n7) {
            return true;
        }
        if (arrby[n9] != 68) {
            return false;
        }
        int n10 = n6 + 2;
        if (n10 == n7) {
            return true;
        }
        return arrby[n10] == 51;
    }

    private boolean a(y y2, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)y2.a(), (int)(n2 - this.j));
        y2.a(arrby, this.j, n4);
        this.j = n3 = n4 + this.j;
        return n3 == n2;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void b(y y2) {
        byte[] arrby = y2.d();
        int n2 = y2.c();
        int n3 = y2.b();
        do {
            if (n2 >= n3) {
                y2.d(n2);
                return;
            }
            int n4 = n2 + 1;
            int n5 = 255 & arrby[n2];
            if (this.k == 512 && this.a((byte)-1, (byte)n5) && (this.m || this.a(y2, n4 - 2))) {
                this.p = (n5 & 8) >> 3;
                int n6 = 1;
                if ((n5 & n6) != 0) {
                    n6 = 0;
                }
                this.l = n6;
                if (!this.m) {
                    this.h();
                } else {
                    this.g();
                }
                y2.d(n4);
                return;
            }
            int n7 = this.k;
            int n8 = n5 | n7;
            if (n8 != 329) {
                if (n8 != 511) {
                    if (n8 != 836) {
                        if (n8 == 1075) {
                            this.f();
                            y2.d(n4);
                            return;
                        }
                        if (n7 != 256) {
                            this.k = 256;
                        }
                    } else {
                        this.k = 1024;
                    }
                } else {
                    this.k = 512;
                }
            } else {
                this.k = 768;
            }
            n2 = --n4;
        } while (true);
    }

    private boolean b(y y2, byte[] arrby, int n2) {
        if (y2.a() < n2) {
            return false;
        }
        y2.a(arrby, 0, n2);
        return true;
    }

    private void c(y y2) {
        if (y2.a() == 0) {
            return;
        }
        this.c.a[0] = y2.d()[y2.c()];
        this.c.a(2);
        int n2 = this.c.c(4);
        int n3 = this.o;
        if (n3 != -1 && n2 != n3) {
            this.d();
            return;
        }
        if (!this.m) {
            this.m = true;
            this.n = this.p;
            this.o = n2;
        }
        this.g();
    }

    private void d() {
        this.m = false;
        this.e();
    }

    private void d(y y2) {
        int n2;
        int n3 = Math.min((int)y2.a(), (int)(this.s - this.j));
        this.u.a(y2, n3);
        this.j = n2 = n3 + this.j;
        int n4 = this.s;
        if (n2 == n4) {
            long l2 = this.t;
            if (l2 != -9223372036854775807L) {
                this.u.a(l2, 1, n4, 0, null);
                this.t += this.v;
            }
            this.e();
        }
    }

    private void e() {
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    private void f() {
        this.i = 2;
        this.j = a.length;
        this.s = 0;
        this.d.d(0);
    }

    private void g() {
        this.i = 3;
        this.j = 0;
    }

    private void h() {
        this.i = 1;
        this.j = 0;
    }

    private void i() {
        this.h.a(this.d, 10);
        this.d.d(6);
        this.a(this.h, 0L, 10, 10 + this.d.v());
    }

    private void j() throws ai {
        this.c.a(0);
        if (!this.q) {
            int n2 = 1 + this.c.c(2);
            if (n2 != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Detected audio object type: ");
                stringBuilder.append(n2);
                stringBuilder.append(", but assuming AAC LC.");
                q.c((String)"AdtsReader", (String)stringBuilder.toString());
                n2 = 2;
            }
            this.c.b(5);
            int n3 = this.c.c(3);
            byte[] arrby = com.applovin.exoplayer2.b.a.a(n2, this.o, n3);
            a.a a2 = com.applovin.exoplayer2.b.a.a(arrby);
            v v2 = new v.a().a(this.f).f("audio/mp4a-latm").d(a2.c).k(a2.b).l(a2.a).a((List<byte[]>)Collections.singletonList((Object)arrby)).c(this.e).a();
            this.r = 1024000000L / (long)v2.z;
            this.g.a(v2);
            this.q = true;
        } else {
            this.c.b(10);
        }
        this.c.b(4);
        int n4 = this.c.c(13) - 2 - 5;
        if (this.l) {
            n4 -= 2;
        }
        int n5 = n4;
        this.a(this.g, this.r, 0, n5);
    }

    private void k() {
        a.b(this.g);
        com.applovin.exoplayer2.l.ai.a(this.u);
        com.applovin.exoplayer2.l.ai.a(this.h);
    }

    @Override
    public void a() {
        this.t = -9223372036854775807L;
        this.d();
    }

    @Override
    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.t = l2;
        }
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        x x2;
        d2.a();
        this.f = d2.c();
        this.g = x2 = j2.a(d2.b(), 1);
        this.u = x2;
        if (this.b) {
            x x3;
            d2.a();
            this.h = x3 = j2.a(d2.b(), 5);
            x3.a(new v.a().a(d2.c()).f("application/id3").a());
            return;
        }
        this.h = new g();
    }

    @Override
    public void a(y y2) throws ai {
        this.k();
        while (y2.a() > 0) {
            int n2 = this.i;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 == 4) {
                                this.d(y2);
                                continue;
                            }
                            throw new IllegalStateException();
                        }
                        int n3 = this.l ? 7 : 5;
                        if (!this.a(y2, this.c.a, n3)) continue;
                        this.j();
                        continue;
                    }
                    if (!this.a(y2, this.d.d(), 10)) continue;
                    this.i();
                    continue;
                }
                this.c(y2);
                continue;
            }
            this.b(y2);
        }
    }

    @Override
    public void b() {
    }

    public long c() {
        return this.r;
    }
}

