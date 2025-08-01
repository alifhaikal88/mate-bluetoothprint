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
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;

public final class t
implements ad {
    private final j a;
    private final x b;
    private int c;
    private int d;
    private ag e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public t(j j2) {
        this.a = j2;
        this.b = new x(new byte[10]);
        this.c = 0;
    }

    private void a(int n2) {
        this.c = n2;
        this.d = 0;
    }

    private boolean a(y y2, byte[] arrby, int n2) {
        int n3;
        int n4 = Math.min((int)y2.a(), (int)(n2 - this.d));
        if (n4 <= 0) {
            return true;
        }
        if (arrby == null) {
            y2.e(n4);
        } else {
            y2.a(arrby, this.d, n4);
        }
        this.d = n3 = n4 + this.d;
        return n3 == n2;
    }

    private boolean b() {
        int n2;
        int n3;
        this.b.a(0);
        int n4 = this.b.c(24);
        if (n4 != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected start code prefix: ");
            stringBuilder.append(n4);
            q.c((String)"PesReader", (String)stringBuilder.toString());
            this.j = -1;
            return false;
        }
        this.b.b(8);
        int n5 = this.b.c(16);
        this.b.b(5);
        this.k = this.b.e();
        this.b.b(2);
        this.f = this.b.e();
        this.g = this.b.e();
        this.b.b(6);
        this.i = n3 = this.b.c(8);
        if (n5 == 0) {
            this.j = -1;
            return true;
        }
        this.j = n2 = -9 + (n5 + 6) - n3;
        if (n2 < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Found negative packet payload size: ");
            stringBuilder.append(this.j);
            q.c((String)"PesReader", (String)stringBuilder.toString());
            this.j = -1;
        }
        return true;
    }

    private void c() {
        this.b.a(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.b.b(4);
            long l2 = (long)this.b.c(3) << 30;
            this.b.b(1);
            long l3 = l2 | (long)(this.b.c(15) << 15);
            this.b.b(1);
            long l4 = l3 | (long)this.b.c(15);
            this.b.b(1);
            if (!this.h && this.g) {
                this.b.b(4);
                long l5 = (long)this.b.c(3) << 30;
                this.b.b(1);
                long l6 = l5 | (long)(this.b.c(15) << 15);
                this.b.b(1);
                long l7 = l6 | (long)this.b.c(15);
                this.b.b(1);
                this.e.b(l7);
                this.h = true;
            }
            this.l = this.e.b(l4);
        }
    }

    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.a();
    }

    public void a(ag ag2, com.applovin.exoplayer2.e.j j2, ad.d d2) {
        this.e = ag2;
        this.a.a(j2, d2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(y y2, int n2) throws ai {
        a.a(this.e);
        if ((n2 & 1) != 0) {
            int n3 = this.c;
            if (n3 != 0 && n3 != 1) {
                if (n3 != 2) {
                    if (n3 != 3) throw new IllegalStateException();
                    if (this.j != -1) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected start indicator: expected ");
                        stringBuilder.append(this.j);
                        stringBuilder.append(" more bytes");
                        q.c((String)"PesReader", (String)stringBuilder.toString());
                    }
                    this.a.b();
                } else {
                    q.c((String)"PesReader", (String)"Unexpected start indicator reading extended header");
                }
            }
            this.a(1);
        }
        while (y2.a() > 0) {
            int n4 = this.c;
            if (n4 != 0) {
                if (n4 != 1) {
                    if (n4 != 2) {
                        int n5;
                        if (n4 != 3) throw new IllegalStateException();
                        int n6 = y2.a();
                        int n7 = this.j;
                        int n8 = n7 == -1 ? 0 : n6 - n7;
                        if (n8 > 0) {
                            y2.c((n6 -= n8) + y2.c());
                        }
                        this.a.a(y2);
                        int n9 = this.j;
                        if (n9 == -1) continue;
                        this.j = n5 = n9 - n6;
                        if (n5 != 0) continue;
                        this.a.b();
                        this.a(1);
                        continue;
                    }
                    int n10 = Math.min((int)10, (int)this.i);
                    if (!this.a(y2, this.b.a, n10) || !this.a(y2, null, this.i)) continue;
                    this.c();
                    boolean bl = this.k;
                    int n11 = 0;
                    if (bl) {
                        n11 = 4;
                    }
                    this.a.a(this.l, n2 |= n11);
                    this.a(3);
                    continue;
                }
                if (!this.a(y2, this.b.a, 9)) continue;
                boolean bl = this.b();
                int n12 = 0;
                if (bl) {
                    n12 = 2;
                }
                this.a(n12);
                continue;
            }
            y2.e(y2.a());
        }
    }
}

