/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.a$
 *  com.applovin.exoplayer2.e.i.a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.i.a$;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.b;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

public final class a
implements h {
    public static final l a = $ExternalSyntheticLambda0.INSTANCE;
    private final b b = new b();
    private final y c = new y(2786);
    private boolean d;

    public static /* synthetic */ h[] $r8$lambda$RFOquNPG13AgQmwIDXKWdEXiaeI() {
        return arrh = new h[]{new a()};
    }

    @Override
    public int a(i i2, u u2) throws IOException {
        int n2 = i2.a(this.c.d(), 0, 2786);
        if (n2 == -1) {
            return -1;
        }
        this.c.d(0);
        this.c.c(n2);
        if (!this.d) {
            this.b.a(0L, 4);
            this.d = true;
        }
        this.b.a(this.c);
        return 0;
    }

    @Override
    public void a(long l2, long l3) {
        this.d = false;
        this.b.a();
    }

    @Override
    public void a(j j2) {
        this.b.a(j2, new ad.d(0, 1));
        j2.a();
        j2.a((v)new v.b(-9223372036854775807L));
    }

    @Override
    public boolean a(i i2) throws IOException {
        y y2 = new y(10);
        int n2 = 0;
        do {
            i2.d(y2.d(), 0, 10);
            y2.d(0);
            if (y2.m() != 4801587) {
                i2.a();
                i2.c(n2);
                int n3 = n2;
                block1 : do {
                    int n4 = 0;
                    do {
                        i2.d(y2.d(), 0, 6);
                        y2.d(0);
                        if (y2.i() != 2935) {
                            i2.a();
                            if (++n3 - n2 >= 8192) {
                                return false;
                            }
                            i2.c(n3);
                            continue block1;
                        }
                        if (++n4 >= 4) {
                            return true;
                        }
                        int n5 = com.applovin.exoplayer2.b.b.a(y2.d());
                        if (n5 == -1) {
                            return false;
                        }
                        i2.c(n5 - 6);
                    } while (true);
                    break;
                } while (true);
            }
            y2.e(3);
            int n6 = y2.v();
            n2 += n6 + 10;
            i2.c(n6);
        } while (true);
    }

    @Override
    public void c() {
    }
}

