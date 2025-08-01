/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.l.y
 *  com.applovin.exoplayer2.v
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.util.Arrays;

public interface x {
    public int a(g var1, int var2, boolean var3) throws IOException;

    public int a(g var1, int var2, boolean var3, int var4) throws IOException;

    public void a(long var1, int var3, int var4, int var5, a var6);

    public void a(y var1, int var2);

    public void a(y var1, int var2, int var3);

    public void a(v var1);

    public static final class a {
        public final int a;
        public final byte[] b;
        public final int c;
        public final int d;

        public a(int n2, byte[] arrby, int n3, int n4) {
            this.a = n2;
            this.b = arrby;
            this.c = n3;
            this.d = n4;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                a a2 = (a)object;
                return this.a == a2.a && this.c == a2.c && this.d == a2.d && Arrays.equals((byte[])this.b, (byte[])a2.b);
            }
            return false;
        }

        public int hashCode() {
            return 31 * (31 * (31 * this.a + Arrays.hashCode((byte[])this.b)) + this.c) + this.d;
        }
    }

}

