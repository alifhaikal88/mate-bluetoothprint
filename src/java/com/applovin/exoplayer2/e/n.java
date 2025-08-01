/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.l.x
 *  java.io.IOException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.p;
import com.applovin.exoplayer2.e.s;
import com.applovin.exoplayer2.e.z;
import com.applovin.exoplayer2.g.e.g;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class n {
    private static p.a a(i i2, int n2) throws IOException {
        y y2 = new y(n2);
        i2.b(y2.d(), 0, n2);
        return n.a(y2);
    }

    public static p.a a(y y2) {
        y2.e(1);
        int n2 = y2.m();
        long l2 = (long)y2.c() + (long)n2;
        int n3 = n2 / 18;
        long[] arrl = new long[n3];
        long[] arrl2 = new long[n3];
        for (int i2 = 0; i2 < n3; ++i2) {
            long l3 = y2.s();
            if (l3 == -1L) {
                arrl = Arrays.copyOf((long[])arrl, (int)i2);
                arrl2 = Arrays.copyOf((long[])arrl2, (int)i2);
                break;
            }
            arrl[i2] = l3;
            arrl2[i2] = y2.s();
            y2.e(2);
        }
        y2.e((int)(l2 - (long)y2.c()));
        return new p.a(arrl, arrl2);
    }

    public static com.applovin.exoplayer2.g.a a(i i2, boolean bl) throws IOException {
        g.a a2 = bl ? null : g.a;
        com.applovin.exoplayer2.g.a a3 = new s().a(i2, a2);
        com.applovin.exoplayer2.g.a a4 = null;
        if (a3 != null) {
            if (a3.a() == 0) {
                return null;
            }
            a4 = a3;
        }
        return a4;
    }

    public static boolean a(i i2) throws IOException {
        y y2 = new y(4);
        i2.d(y2.d(), 0, 4);
        long l2 = y2.o() LCMP 1716281667L;
        boolean bl = false;
        if (l2 == false) {
            bl = true;
        }
        return bl;
    }

    public static boolean a(i i2, a a2) throws IOException {
        i2.a();
        x x2 = new x(new byte[4]);
        i2.d(x2.a, 0, 4);
        boolean bl = x2.e();
        int n2 = x2.c(7);
        int n3 = 4 + x2.c(24);
        if (n2 == 0) {
            a2.a = n.d(i2);
            return bl;
        }
        p p2 = a2.a;
        if (p2 != null) {
            if (n2 == 3) {
                a2.a = p2.a(n.a(i2, n3));
                return bl;
            }
            if (n2 == 4) {
                a2.a = p2.a(n.b(i2, n3));
                return bl;
            }
            if (n2 == 6) {
                a2.a = p2.b((List<com.applovin.exoplayer2.g.c.a>)Collections.singletonList((Object)n.c(i2, n3)));
                return bl;
            }
            i2.b(n3);
            return bl;
        }
        throw new IllegalArgumentException();
    }

    public static com.applovin.exoplayer2.g.a b(i i2, boolean bl) throws IOException {
        i2.a();
        long l2 = i2.b();
        com.applovin.exoplayer2.g.a a2 = n.a(i2, bl);
        i2.b((int)(i2.b() - l2));
        return a2;
    }

    private static List<String> b(i i2, int n2) throws IOException {
        y y2 = new y(n2);
        i2.b(y2.d(), 0, n2);
        y2.e(4);
        return Arrays.asList((Object[])z.a((y)y2, (boolean)false, (boolean)false).b);
    }

    public static void b(i i2) throws IOException {
        y y2 = new y(4);
        i2.b(y2.d(), 0, 4);
        if (y2.o() == 1716281667L) {
            return;
        }
        throw ai.b((String)"Failed to read FLAC stream marker.", null);
    }

    public static int c(i i2) throws IOException {
        i2.a();
        y y2 = new y(2);
        i2.d(y2.d(), 0, 2);
        int n2 = y2.i();
        if (n2 >> 2 == 16382) {
            i2.a();
            return n2;
        }
        i2.a();
        throw ai.b((String)"First frame does not start with sync code.", null);
    }

    private static com.applovin.exoplayer2.g.c.a c(i i2, int n2) throws IOException {
        y y2 = new y(n2);
        i2.b(y2.d(), 0, n2);
        y2.e(4);
        int n3 = y2.q();
        String string = y2.a(y2.q(), Charsets.US_ASCII);
        String string2 = y2.f(y2.q());
        int n4 = y2.q();
        int n5 = y2.q();
        int n6 = y2.q();
        int n7 = y2.q();
        int n8 = y2.q();
        byte[] arrby = new byte[n8];
        y2.a(arrby, 0, n8);
        com.applovin.exoplayer2.g.c.a a2 = new com.applovin.exoplayer2.g.c.a(n3, string, string2, n4, n5, n6, n7, arrby);
        return a2;
    }

    private static p d(i i2) throws IOException {
        byte[] arrby = new byte[38];
        i2.b(arrby, 0, 38);
        return new p(arrby, 4);
    }

    public static final class a {
        public p a;

        public a(p p2) {
            this.a = p2;
        }
    }

}

