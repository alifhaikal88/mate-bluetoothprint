/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.b
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.d.g$a
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import com.applovin.exoplayer2.c.b;
import com.applovin.exoplayer2.d.g;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

public interface f {
    public void a(g.a var1);

    public boolean a(String var1);

    public void b(g.a var1);

    public int c();

    public boolean d();

    public a e();

    public UUID f();

    public b g();

    public Map<String, String> h();

    public static class a
    extends IOException {
        public final int a;

        public a(Throwable throwable, int n2) {
            super(throwable);
            this.a = n2;
        }
    }

}

