/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.k
 *  com.applovin.exoplayer2.e.p
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.y
 *  java.io.IOException
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.k;
import com.applovin.exoplayer2.e.p;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

public final class m {
    public static int a(y y2, int n2) {
        switch (n2) {
            default: {
                return -1;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                return 256 << n2 - 8;
            }
            case 7: {
                return 1 + y2.i();
            }
            case 6: {
                return 1 + y2.h();
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return 576 << n2 - 2;
            }
            case 1: 
        }
        return 192;
    }

    public static long a(i i2, p p2) throws IOException {
        i2.a();
        int n2 = 1;
        i2.c(n2);
        byte[] arrby = new byte[n2];
        i2.d(arrby, 0, n2);
        if ((n2 & arrby[0]) != n2) {
            n2 = 0;
        }
        i2.c(2);
        int n3 = n2 != 0 ? 7 : 6;
        y y2 = new y(n3);
        y2.c(k.a((i)i2, (byte[])y2.d(), (int)0, (int)n3));
        i2.a();
        a a2 = new a();
        if (m.a(y2, p2, (boolean)n2, a2)) {
            return a2.a;
        }
        throw ai.b(null, null);
    }

    private static boolean a(int n2, p p2) {
        if (n2 <= 7) {
            int n3 = p2.g - 1;
            boolean bl = false;
            if (n2 == n3) {
                bl = true;
            }
            return bl;
        }
        boolean bl = false;
        if (n2 <= 10) {
            int n4 = p2.g;
            bl = false;
            if (n4 == 2) {
                bl = true;
            }
        }
        return bl;
    }

    public static boolean a(i i2, p p2, int n2, a a2) throws IOException {
        long l2 = i2.b();
        byte[] arrby = new byte[2];
        i2.d(arrby, 0, 2);
        if (((255 & arrby[0]) << 8 | 255 & arrby[1]) != n2) {
            i2.a();
            i2.c((int)(l2 - i2.c()));
            return false;
        }
        y y2 = new y(16);
        System.arraycopy((Object)arrby, (int)0, (Object)y2.d(), (int)0, (int)2);
        y2.c(k.a((i)i2, (byte[])y2.d(), (int)2, (int)14));
        i2.a();
        i2.c((int)(l2 - i2.c()));
        return m.a(y2, p2, n2, a2);
    }

    private static boolean a(y y2, p p2, int n2) {
        int n3 = m.a(y2, n2);
        return n3 != -1 && n3 <= p2.b;
    }

    public static boolean a(y y2, p p2, int n2, a a2) {
        int n3 = y2.c();
        long l2 = y2.o();
        long l3 = l2 >>> 16;
        if (l3 != (long)n2) {
            return false;
        }
        boolean bl = (l3 & 1L) == 1L;
        int n4 = (int)(15L & l2 >> 12);
        int n5 = (int)(15L & l2 >> 8);
        int n6 = (int)(15L & l2 >> 4);
        int n7 = (int)(7L & l2 >> 1);
        boolean bl2 = (l2 & 1L) == 1L;
        boolean bl3 = m.a(n6, p2);
        boolean bl4 = false;
        if (bl3) {
            boolean bl5 = m.b(n7, p2);
            bl4 = false;
            if (bl5) {
                bl4 = false;
                if (!bl2) {
                    boolean bl6 = m.a(y2, p2, bl, a2);
                    bl4 = false;
                    if (bl6) {
                        boolean bl7 = m.a(y2, p2, n4);
                        bl4 = false;
                        if (bl7) {
                            boolean bl8 = m.b(y2, p2, n5);
                            bl4 = false;
                            if (bl8) {
                                boolean bl9 = m.b(y2, n3);
                                bl4 = false;
                                if (bl9) {
                                    bl4 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bl4;
    }

    private static boolean a(y y2, p p2, boolean bl, a a2) {
        long l2;
        block2 : {
            try {
                l2 = y2.D();
                if (bl) break block2;
            }
            catch (NumberFormatException numberFormatException) {
                return false;
            }
            l2 *= (long)p2.b;
        }
        a2.a = l2;
        return true;
    }

    private static boolean b(int n2, p p2) {
        if (n2 == 0) {
            return true;
        }
        return n2 == p2.i;
    }

    private static boolean b(y y2, int n2) {
        int n3 = y2.h();
        int n4 = y2.c();
        return n3 == com.applovin.exoplayer2.l.ai.b((byte[])y2.d(), (int)n2, (int)(n4 - 1), (int)0);
    }

    private static boolean b(y y2, p p2, int n2) {
        int n3 = p2.e;
        if (n2 == 0) {
            return true;
        }
        if (n2 <= 11) {
            return n2 == p2.f;
        }
        if (n2 == 12) {
            return 1000 * y2.h() == n3;
        }
        if (n2 <= 14) {
            int n4 = y2.i();
            if (n2 == 14) {
                n4 *= 10;
            }
            return n4 == n3;
        }
        return false;
    }

    public static final class a {
        public long a;
    }

}

