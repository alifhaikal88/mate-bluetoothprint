/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.c
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.System
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.mbridge.msdk.e;

import com.mbridge.msdk.e.c;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.i;
import com.mbridge.msdk.e.j;
import com.mbridge.msdk.e.l;
import com.mbridge.msdk.e.r;
import java.util.concurrent.atomic.AtomicLong;

final class g
implements l {
    private final c a;
    private final r b;
    private final j c;
    private final AtomicLong d;
    private final long[] e;

    public g(c c2, r r2, j j2) {
        this.a = c2;
        this.b = r2;
        this.c = j2;
        this.d = new AtomicLong(0L);
        this.e = new long[2];
    }

    @Override
    public final void a(e e2) {
        long l2 = this.d.incrementAndGet();
        this.e[0] = System.currentTimeMillis();
        this.e[1] = l2;
    }

    @Override
    public final long[] a() {
        long[] arrl = this.e;
        if (arrl.length == 0) {
            arrl = new long[]{0L, 0L};
        }
        return arrl;
    }

    @Override
    public final void b(final e e2) {
        Runnable runnable = new Runnable(){

            public final void run() {
                i i2 = new i(e2);
                i2.a(1);
                i2.b(0);
                i2.a(System.currentTimeMillis() + e2.h());
                g.this.b.c();
                if (g.this.a.a(i2) > 0L) {
                    g.this.b.a(e2);
                }
            }
        };
        this.c.b(runnable);
    }

}

