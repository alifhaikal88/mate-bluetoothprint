/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.j.d
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.h.y;
import com.applovin.exoplayer2.j.d;
import java.io.IOException;

public interface n
extends y {
    public long a(long var1, av var3);

    public long a(d[] var1, boolean[] var2, x[] var3, boolean[] var4, long var5);

    public void a(long var1);

    public void a(long var1, boolean var3);

    public void a(a var1, long var2);

    public long b(long var1);

    public ad b();

    public long c();

    public boolean c(long var1);

    public long d();

    public long e();

    public void e_() throws IOException;

    public boolean f();

    public static interface a
    extends y.a<n> {
        @Override
        public void a(n var1);
    }

}

