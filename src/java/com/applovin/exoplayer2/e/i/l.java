/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.i.af
 *  com.applovin.exoplayer2.e.i.j
 *  com.applovin.exoplayer2.e.i.r
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.l.x
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.af;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.r;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class l
implements j {
    private static final float[] a = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final af b;
    private final y c;
    private final boolean[] d;
    private final a e;
    private final r f;
    private b g;
    private long h;
    private String i;
    private x j;
    private boolean k;
    private long l;

    public l() {
        this(null);
    }

    l(af af2) {
        this.b = af2;
        this.d = new boolean[4];
        this.e = new a(128);
        this.l = -9223372036854775807L;
        if (af2 != null) {
            this.f = new r(178, 128);
            this.c = new y();
            return;
        }
        this.f = null;
        this.c = null;
    }

    private static v a(a a2, int n2, String string) {
        byte[] arrby = Arrays.copyOf((byte[])a2.c, (int)a2.a);
        com.applovin.exoplayer2.l.x x2 = new com.applovin.exoplayer2.l.x(arrby);
        x2.e(n2);
        x2.e(4);
        x2.d();
        x2.b(8);
        if (x2.e()) {
            x2.b(4);
            x2.b(3);
        }
        int n3 = x2.c(4);
        float f2 = 1.0f;
        if (n3 == 15) {
            int n4 = x2.c(8);
            int n5 = x2.c(8);
            if (n5 == 0) {
                q.c((String)"H263Reader", (String)"Invalid aspect ratio");
            } else {
                f2 = (float)n4 / (float)n5;
            }
        } else {
            float[] arrf = a;
            if (n3 < arrf.length) {
                f2 = arrf[n3];
            } else {
                q.c((String)"H263Reader", (String)"Invalid aspect ratio");
            }
        }
        if (x2.e()) {
            x2.b(2);
            x2.b(1);
            if (x2.e()) {
                x2.b(15);
                x2.d();
                x2.b(15);
                x2.d();
                x2.b(15);
                x2.d();
                x2.b(3);
                x2.b(11);
                x2.d();
                x2.b(15);
                x2.d();
            }
        }
        if (x2.c(2) != 0) {
            q.c((String)"H263Reader", (String)"Unhandled video object layer shape");
        }
        x2.d();
        int n6 = x2.c(16);
        x2.d();
        if (x2.e()) {
            if (n6 == 0) {
                q.c((String)"H263Reader", (String)"Invalid vop_increment_time_resolution");
            } else {
                int n7 = 0;
                for (int i2 = n6 - 1; i2 > 0; i2 >>= 1) {
                    ++n7;
                }
                x2.b(n7);
            }
        }
        x2.d();
        int n8 = x2.c(13);
        x2.d();
        int n9 = x2.c(13);
        x2.d();
        x2.d();
        return new v.a().a(string).f("video/mp4v-es").g(n8).h(n9).b(f2).a(Collections.singletonList((Object)arrby)).a();
    }

    public void a() {
        r r2;
        com.applovin.exoplayer2.l.v.a((boolean[])this.d);
        this.e.a();
        b b2 = this.g;
        if (b2 != null) {
            b2.a();
        }
        if ((r2 = this.f) != null) {
            r2.a();
        }
        this.h = 0L;
        this.l = -9223372036854775807L;
    }

    public void a(long l2, int n2) {
        if (l2 != -9223372036854775807L) {
            this.l = l2;
        }
    }

    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        x x2;
        d2.a();
        this.i = d2.c();
        this.j = x2 = j2.a(d2.b(), 2);
        this.g = new b(x2);
        af af2 = this.b;
        if (af2 != null) {
            af2.a(j2, d2);
        }
    }

    public void a(y y2) {
        com.applovin.exoplayer2.l.a.a(this.g);
        com.applovin.exoplayer2.l.a.a(this.j);
        int n2 = y2.c();
        int n3 = y2.b();
        byte[] arrby = y2.d();
        this.h += (long)y2.a();
        this.j.a(y2, y2.a());
        do {
            int n4;
            if ((n4 = com.applovin.exoplayer2.l.v.a((byte[])arrby, (int)n2, (int)n3, (boolean[])this.d)) == n3) {
                if (!this.k) {
                    this.e.a(arrby, n2, n3);
                }
                this.g.a(arrby, n2, n3);
                r r2 = this.f;
                if (r2 != null) {
                    r2.a(arrby, n2, n3);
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
                    this.e.a(arrby, n2, n4);
                }
                if (this.e.a(n6, n8 = n7 < 0 ? -n7 : 0)) {
                    x x2 = this.j;
                    a a2 = this.e;
                    x2.a(l.a(a2, a2.b, com.applovin.exoplayer2.l.a.b(this.i)));
                    this.k = true;
                }
            }
            this.g.a(arrby, n2, n4);
            r r3 = this.f;
            if (r3 != null) {
                int n9;
                if (n7 > 0) {
                    r3.a(arrby, n2, n4);
                    n9 = 0;
                } else {
                    n9 = -n7;
                }
                if (this.f.b(n9)) {
                    int n10 = com.applovin.exoplayer2.l.v.a((byte[])this.f.a, (int)this.f.b);
                    ((y)ai.a((Object)this.c)).a(this.f.a, n10);
                    ((af)ai.a((Object)this.b)).a(this.l, this.c);
                }
                if (n6 == 178 && y2.d()[n4 + 2] == 1) {
                    this.f.a(n6);
                }
            }
            int n11 = n3 - n4;
            long l2 = this.h - (long)n11;
            this.g.a(l2, n11, this.k);
            this.g.a(n6, this.l);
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
        private int f;

        public a(int n2) {
            this.c = new byte[n2];
        }

        public void a() {
            this.e = false;
            this.a = 0;
            this.f = 0;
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
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public boolean a(int n2, int n3) {
            int n4 = this.f;
            if (n4 != 0) {
                if (n4 != 1) {
                    if (n4 != 2) {
                        if (n4 != 3) {
                            if (n4 != 4) throw new IllegalStateException();
                            if (n2 == 179 || n2 == 181) {
                                this.a -= n3;
                                this.e = false;
                                return true;
                            }
                        } else if ((n2 & 240) != 32) {
                            q.c((String)"H263Reader", (String)"Unexpected start code value");
                            this.a();
                        } else {
                            this.b = this.a;
                            this.f = 4;
                        }
                    } else if (n2 > 31) {
                        q.c((String)"H263Reader", (String)"Unexpected start code value");
                        this.a();
                    } else {
                        this.f = 3;
                    }
                } else if (n2 != 181) {
                    q.c((String)"H263Reader", (String)"Unexpected start code value");
                    this.a();
                } else {
                    this.f = 2;
                }
            } else if (n2 == 176) {
                this.f = 1;
                this.e = true;
            }
            byte[] arrby = d;
            this.a(arrby, 0, arrby.length);
            return false;
        }
    }

    private static final class b {
        private final x a;
        private boolean b;
        private boolean c;
        private boolean d;
        private int e;
        private int f;
        private long g;
        private long h;

        public b(x x2) {
            this.a = x2;
        }

        public void a() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = -1;
        }

        public void a(int n2, long l2) {
            this.e = n2;
            this.d = false;
            boolean bl = true;
            boolean bl2 = n2 == 182 || n2 == 179;
            this.b = bl2;
            if (n2 != 182) {
                bl = false;
            }
            this.c = bl;
            this.f = 0;
            this.h = l2;
        }

        public void a(long l2, int n2, boolean bl) {
            long l3;
            if (this.e == 182 && bl && this.b && (l3 = this.h) != -9223372036854775807L) {
                int n3 = (int)(l2 - this.g);
                int n4 = this.d;
                this.a.a(l3, n4, n3, n2, null);
            }
            if (this.e != 179) {
                this.g = l2;
            }
        }

        public void a(byte[] arrby, int n2, int n3) {
            if (this.c) {
                int n4 = n2 + 1;
                int n5 = this.f;
                int n6 = n4 - n5;
                if (n6 < n3) {
                    boolean bl = (192 & arrby[n6]) >> 6 == 0;
                    this.d = bl;
                    this.c = false;
                    return;
                }
                this.f = n5 + (n3 - n2);
            }
        }
    }

}

