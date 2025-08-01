/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.x;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;

public final class y
implements ad {
    private final x a;
    private final com.applovin.exoplayer2.l.y b;
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public y(x x2) {
        this.a = x2;
        this.b = new com.applovin.exoplayer2.l.y(32);
    }

    public void a() {
        this.f = true;
    }

    public void a(ag ag2, j j2, ad.d d2) {
        this.a.a(ag2, j2, d2);
        this.f = true;
    }

    public void a(com.applovin.exoplayer2.l.y y2, int n2) {
        boolean bl = (n2 & 1) != 0;
        int n3 = bl ? y2.h() + y2.c() : -1;
        if (this.f) {
            if (!bl) {
                return;
            }
            this.f = false;
            y2.d(n3);
            this.d = 0;
        }
        while (y2.a() > 0) {
            int n4;
            int n5 = this.d;
            if (n5 < 3) {
                int n6;
                int n7;
                if (n5 == 0) {
                    int n8 = y2.h();
                    y2.d(y2.c() - 1);
                    if (n8 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int n9 = Math.min((int)y2.a(), (int)(3 - this.d));
                y2.a(this.b.d(), this.d, n9);
                this.d = n6 = n9 + this.d;
                if (n6 != 3) continue;
                this.b.d(0);
                this.b.c(3);
                this.b.e(1);
                int n10 = this.b.h();
                int n11 = this.b.h();
                boolean bl2 = (n10 & 128) != 0;
                this.e = bl2;
                this.c = 3 + (n11 | (n10 & 15) << 8);
                int n12 = this.b.e();
                if (n12 >= (n7 = this.c)) continue;
                int n13 = Math.min((int)4098, (int)Math.max((int)n7, (int)(2 * this.b.e())));
                this.b.b(n13);
                continue;
            }
            int n14 = Math.min((int)y2.a(), (int)(this.c - this.d));
            y2.a(this.b.d(), this.d, n14);
            this.d = n4 = n14 + this.d;
            int n15 = this.c;
            if (n4 != n15) continue;
            if (this.e) {
                if (ai.a(this.b.d(), 0, this.c, -1) != 0) {
                    this.f = true;
                    return;
                }
                this.b.c(-4 + this.c);
            } else {
                this.b.c(n15);
            }
            this.b.d(0);
            this.a.a(this.b);
            this.d = 0;
        }
    }
}

