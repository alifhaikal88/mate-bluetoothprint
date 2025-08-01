/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.y
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.y
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.y;
import com.applovin.exoplayer2.l.q;
import java.util.Arrays;

public final class z {
    public static int a(int n2) {
        int n3 = 0;
        while (n2 > 0) {
            ++n3;
            n2 >>>= 1;
        }
        return n3;
    }

    private static long a(long l2, long l3) {
        double d2 = l2;
        double d3 = l3;
        Double.isNaN((double)d3);
        return (long)Math.floor((double)Math.pow((double)d2, (double)(1.0 / d3)));
    }

    public static b a(com.applovin.exoplayer2.l.y y2, boolean bl, boolean bl2) throws ai {
        int n2 = 0;
        if (bl) {
            z.a(3, y2, false);
        }
        String string2 = y2.f((int)y2.p());
        int n3 = 11 + string2.length();
        long l2 = y2.p();
        String[] arrstring = new String[(int)l2];
        int n4 = n3 + 4;
        while ((long)n2 < l2) {
            int n5 = (int)y2.p();
            int n6 = n4 + 4;
            arrstring[n2] = y2.f(n5);
            n4 = n6 + arrstring[n2].length();
            ++n2;
        }
        if (bl2 && (1 & y2.h()) == 0) {
            throw ai.b((String)"framing bit expected to be set", null);
        }
        return new b(string2, arrstring, n4 + 1);
    }

    public static d a(com.applovin.exoplayer2.l.y y2) throws ai {
        int n2;
        int n3;
        boolean bl = true;
        z.a((int)bl, y2, false);
        int n4 = y2.x();
        int n5 = y2.h();
        int n6 = y2.x();
        int n7 = y2.r();
        if (n7 <= 0) {
            n7 = -1;
        }
        if ((n3 = y2.r()) <= 0) {
            n3 = -1;
        }
        if ((n2 = y2.r()) <= 0) {
            n2 = -1;
        }
        int n8 = y2.h();
        int n9 = (int)Math.pow((double)2.0, (double)(n8 & 15));
        int n10 = (int)Math.pow((double)2.0, (double)((n8 & 240) >> 4));
        if ((bl & y2.h()) <= 0) {
            bl = false;
        }
        byte[] arrby = Arrays.copyOf((byte[])y2.d(), (int)y2.b());
        d d2 = new d(n4, n5, n6, n7, n3, n2, n9, n10, bl, arrby);
        return d2;
    }

    private static void a(int n2, y y2) throws ai {
        int n3 = 1 + y2.a(6);
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = y2.a(16);
            if (n4 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("mapping type other than 0 not supported: ");
                stringBuilder.append(n4);
                q.d((String)"VorbisUtil", (String)stringBuilder.toString());
                continue;
            }
            int n5 = y2.a() ? 1 + y2.a(4) : 1;
            if (y2.a()) {
                int n6 = 1 + y2.a(8);
                for (int i3 = 0; i3 < n6; ++i3) {
                    int n7 = n2 - 1;
                    y2.b(z.a(n7));
                    y2.b(z.a(n7));
                }
            }
            if (y2.a(2) == 0) {
                if (n5 > 1) {
                    for (int i4 = 0; i4 < n2; ++i4) {
                        y2.b(4);
                    }
                }
                for (int i5 = 0; i5 < n5; ++i5) {
                    y2.b(8);
                    y2.b(8);
                    y2.b(8);
                }
                continue;
            }
            throw ai.b((String)"to reserved bits must be zero after mapping coupling steps", null);
        }
    }

    public static boolean a(int n2, com.applovin.exoplayer2.l.y y2, boolean bl) throws ai {
        if (y2.a() < 7) {
            if (bl) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("too short header: ");
            stringBuilder.append(y2.a());
            throw ai.b((String)stringBuilder.toString(), null);
        }
        if (y2.h() != n2) {
            if (bl) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected header type ");
            stringBuilder.append(Integer.toHexString((int)n2));
            throw ai.b((String)stringBuilder.toString(), null);
        }
        if (y2.h() == 118 && y2.h() == 111 && y2.h() == 114 && y2.h() == 98 && y2.h() == 105 && y2.h() == 115) {
            return true;
        }
        if (bl) {
            return false;
        }
        throw ai.b((String)"expected characters 'vorbis'", null);
    }

    private static c[] a(y y2) {
        int n2 = 1 + y2.a(6);
        c[] arrc = new c[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrc[i2] = new c(y2.a(), y2.a(16), y2.a(16), y2.a(8));
        }
        return arrc;
    }

    public static c[] a(com.applovin.exoplayer2.l.y y2, int n2) throws ai {
        ai ai2;
        int n3 = 0;
        z.a(5, y2, false);
        int n4 = 1 + y2.h();
        y y3 = new y(y2.d());
        y3.b(8 * y2.c());
        for (int i2 = 0; i2 < n4; ++i2) {
            z.d(y3);
        }
        int n5 = 1 + y3.a(6);
        while (n3 < n5) {
            if (y3.a(16) == 0) {
                ++n3;
                continue;
            }
            throw ai.b((String)"placeholder of time domain transforms not zeroed out", null);
        }
        z.c(y3);
        z.b(y3);
        z.a(n2, y3);
        c[] arrc = z.a(y3);
        if (y3.a()) {
            return arrc;
        }
        ai2 = ai.b((String)"framing bit after modes not set as expected", null);
        throw ai2;
    }

    public static b b(com.applovin.exoplayer2.l.y y2) throws ai {
        return z.a(y2, true, true);
    }

    private static void b(y y2) throws ai {
        int n2 = 1 + y2.a(6);
        for (int i2 = 0; i2 < n2; ++i2) {
            if (y2.a(16) <= 2) {
                y2.b(24);
                y2.b(24);
                y2.b(24);
                int n3 = 1 + y2.a(6);
                y2.b(8);
                int[] arrn = new int[n3];
                for (int i3 = 0; i3 < n3; ++i3) {
                    int n4 = y2.a(3);
                    int n5 = y2.a() ? y2.a(5) : 0;
                    arrn[i3] = n4 + n5 * 8;
                }
                for (int i4 = 0; i4 < n3; ++i4) {
                    for (int i5 = 0; i5 < 8; ++i5) {
                        if ((arrn[i4] & 1 << i5) == 0) continue;
                        y2.b(8);
                    }
                }
                continue;
            }
            throw ai.b((String)"residueType greater than 2 is not decodable", null);
        }
    }

    private static void c(y y2) throws ai {
        int n2 = 1 + y2.a(6);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = y2.a(16);
            if (n3 != 0) {
                if (n3 == 1) {
                    int n4 = y2.a(5);
                    int n5 = -1;
                    int[] arrn = new int[n4];
                    for (int i3 = 0; i3 < n4; ++i3) {
                        arrn[i3] = y2.a(4);
                        if (arrn[i3] <= n5) continue;
                        n5 = arrn[i3];
                    }
                    int n6 = n5 + 1;
                    int[] arrn2 = new int[n6];
                    for (int i4 = 0; i4 < n6; ++i4) {
                        arrn2[i4] = 1 + y2.a(3);
                        int n7 = y2.a(2);
                        if (n7 > 0) {
                            y2.b(8);
                        }
                        for (int i5 = 0; i5 < 1 << n7; ++i5) {
                            y2.b(8);
                        }
                    }
                    y2.b(2);
                    int n8 = y2.a(4);
                    int n9 = 0;
                    int n10 = 0;
                    for (int i6 = 0; i6 < n4; ++i6) {
                        while (n10 < (n9 += arrn2[arrn[i6]])) {
                            y2.b(n8);
                            ++n10;
                        }
                    }
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("floor type greater than 1 not decodable: ");
                stringBuilder.append(n3);
                throw ai.b((String)stringBuilder.toString(), null);
            }
            y2.b(8);
            y2.b(16);
            y2.b(16);
            y2.b(6);
            y2.b(8);
            int n11 = 1 + y2.a(4);
            for (int i7 = 0; i7 < n11; ++i7) {
                y2.b(8);
            }
        }
    }

    private static a d(y y2) throws ai {
        ai ai2;
        if (y2.a(24) == 5653314) {
            int n2;
            int n3 = y2.a(16);
            int n4 = y2.a(24);
            long[] arrl = new long[n4];
            boolean bl = y2.a();
            long l2 = 0L;
            if (!bl) {
                boolean bl2 = y2.a();
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (bl2) {
                        if (y2.a()) {
                            arrl[i2] = 1 + y2.a(5);
                            continue;
                        }
                        arrl[i2] = l2;
                        continue;
                    }
                    arrl[i2] = 1 + y2.a(5);
                }
            } else {
                int n5 = 1 + y2.a(5);
                int n6 = 0;
                while (n6 < n4) {
                    int n7 = y2.a(z.a(n4 - n6));
                    for (int i3 = 0; i3 < n7 && n6 < n4; ++n6, ++i3) {
                        arrl[n6] = n5;
                    }
                    ++n5;
                }
            }
            if ((n2 = y2.a(4)) <= 2) {
                if (n2 == 1 || n2 == 2) {
                    y2.b(32);
                    y2.b(32);
                    int n8 = 1 + y2.a(4);
                    y2.b(1);
                    if (n2 == 1) {
                        if (n3 != 0) {
                            l2 = z.a((long)n4, (long)n3);
                        }
                    } else {
                        l2 = (long)n4 * (long)n3;
                    }
                    y2.b((int)(l2 * (long)n8));
                }
                a a2 = new a(n3, n4, arrl, n2, bl);
                return a2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("lookup type greater than 2 not decodable: ");
            stringBuilder.append(n2);
            throw ai.b((String)stringBuilder.toString(), null);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected code book to start with [0x56, 0x43, 0x42] at ");
        stringBuilder.append(y2.b());
        ai2 = ai.b((String)stringBuilder.toString(), null);
        throw ai2;
    }

    private static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int n2, int n3, long[] arrl, int n4, boolean bl) {
            this.a = n2;
            this.b = n3;
            this.c = arrl;
            this.d = n4;
            this.e = bl;
        }
    }

    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String string2, String[] arrstring, int n2) {
            this.a = string2;
            this.b = arrstring;
            this.c = n2;
        }
    }

    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean bl, int n2, int n3, int n4) {
            this.a = bl;
            this.b = n2;
            this.c = n3;
            this.d = n4;
        }
    }

    public static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl, byte[] arrby) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
            this.e = n6;
            this.f = n7;
            this.g = n8;
            this.h = n9;
            this.i = bl;
            this.j = arrby;
        }
    }

}

