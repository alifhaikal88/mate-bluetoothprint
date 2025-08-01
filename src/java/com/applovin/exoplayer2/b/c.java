/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.d.e
 *  com.applovin.exoplayer2.l.x
 *  com.applovin.exoplayer2.l.y
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class c {
    private static final int[] a = new int[]{2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    private static int a(x x2, int n2) {
        int n3 = 0;
        do {
            int n4 = n3 + x2.c(n2);
            if (!x2.e()) {
                return n4;
            }
            n3 = n4 + 1 << n2;
        } while (true);
    }

    public static int a(ByteBuffer byteBuffer) {
        byte[] arrby = new byte[16];
        int n2 = byteBuffer.position();
        byteBuffer.get(arrby);
        byteBuffer.position(n2);
        return c.a((x)new x((byte[])arrby)).e;
    }

    public static int a(byte[] arrby, int n2) {
        int n3 = arrby.length;
        int n4 = 7;
        if (n3 < n4) {
            return -1;
        }
        int n5 = (255 & arrby[2]) << 8 | 255 & arrby[3];
        if (n5 == 65535) {
            n5 = (255 & arrby[4]) << 16 | (255 & arrby[5]) << 8 | 255 & arrby[6];
        } else {
            n4 = 4;
        }
        if (n2 == 44097) {
            n4 += 2;
        }
        return n5 + n4;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static a a(x x2) {
        int n2;
        int n3;
        int n4;
        int n5;
        block10 : {
            int n6;
            block13 : {
                block14 : {
                    int n7;
                    block11 : {
                        block12 : {
                            int n8;
                            int[] arrn;
                            int n9 = x2.c(16);
                            int n10 = x2.c(16);
                            if (n10 == 65535) {
                                n10 = x2.c(24);
                                n8 = 7;
                            } else {
                                n8 = 4;
                            }
                            int n11 = n10 + n8;
                            if (n9 == 44097) {
                                n11 += 2;
                            }
                            n2 = n11;
                            int n12 = x2.c(2);
                            if (n12 == 3) {
                                n12 += c.a(x2, 2);
                            }
                            n5 = n12;
                            int n13 = x2.c(10);
                            if (x2.e() && x2.c(3) > 0) {
                                x2.b(2);
                            }
                            n3 = x2.e() ? 48000 : 44100;
                            n7 = x2.c(4);
                            if (n3 == 44100 && n7 == 13) {
                                n4 = a[n7];
                                return new a(n5, 2, n3, n2, n4);
                            }
                            if (n3 != 48000 || n7 >= (arrn = a).length) break block10;
                            n6 = arrn[n7];
                            int n14 = n13 % 5;
                            if (n14 == 1) break block11;
                            if (n14 == 2) break block12;
                            if (n14 == 3) break block11;
                            if (n14 != 4 || n7 != 3 && n7 != 8 && n7 != 11) break block13;
                            break block14;
                        }
                        if (n7 != 8 && n7 != 11) break block13;
                        break block14;
                    }
                    if (n7 != 3 && n7 != 8) break block13;
                }
                ++n6;
            }
            n4 = n6;
            return new a(n5, 2, n3, n2, n4);
        }
        n4 = 0;
        return new a(n5, 2, n3, n2, n4);
    }

    public static v a(y y2, String string2, String string3, e e2) {
        y2.e(1);
        int n2 = (32 & y2.h()) >> 5 == 1 ? 48000 : 44100;
        return new v.a().a(string2).f("audio/ac4").k(2).l(n2).a(e2).c(string3).a();
    }

    public static void a(int n2, y y2) {
        y2.a(7);
        byte[] arrby = y2.d();
        arrby[0] = -84;
        arrby[1] = 64;
        arrby[2] = -1;
        arrby[3] = -1;
        arrby[4] = (byte)(255 & n2 >> 16);
        arrby[5] = (byte)(255 & n2 >> 8);
        arrby[6] = (byte)(n2 & 255);
    }

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private a(int n2, int n3, int n4, int n5, int n6) {
            this.a = n2;
            this.c = n3;
            this.b = n4;
            this.d = n5;
            this.e = n6;
        }
    }

}

