/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.x
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.nio.ByteBuffer;

public final class b {
    private static final int[] a = new int[]{1, 2, 3, 6};
    private static final int[] b = new int[]{48000, 44100, 32000};
    private static final int[] c = new int[]{24000, 22050, 16000};
    private static final int[] d = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] f = new int[]{69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    private static int a(int n2, int n3) {
        int[] arrn;
        int[] arrn2;
        int n4 = n3 / 2;
        if (n2 >= 0 && n2 < (arrn2 = b).length && n3 >= 0 && n4 < (arrn = f).length) {
            int n5 = arrn2[n2];
            if (n5 == 44100) {
                return 2 * (arrn[n4] + n3 % 2);
            }
            int n6 = e[n4];
            if (n5 == 32000) {
                return n6 * 6;
            }
            return n6 * 4;
        }
        return -1;
    }

    public static int a(ByteBuffer byteBuffer) {
        int n2;
        int n3 = 248 & byteBuffer.get(5 + byteBuffer.position());
        boolean bl = n3 >> (n2 = 3) > 10;
        if (bl) {
            if ((192 & byteBuffer.get(4 + byteBuffer.position())) >> 6 != n2) {
                n2 = (48 & byteBuffer.get(4 + byteBuffer.position())) >> 4;
            }
            return 256 * a[n2];
        }
        return 1536;
    }

    public static int a(ByteBuffer byteBuffer, int n2) {
        boolean bl = (255 & byteBuffer.get(7 + (n2 + byteBuffer.position()))) == 187;
        int n3 = n2 + byteBuffer.position();
        int n4 = bl ? 9 : 8;
        return 40 << (7 & byteBuffer.get(n3 + n4) >> 4);
    }

    public static int a(byte[] arrby) {
        if (arrby.length < 6) {
            return -1;
        }
        boolean bl = (248 & arrby[5]) >> 3 > 10;
        if (bl) {
            return 2 * (1 + ((7 & arrby[2]) << 8 | 255 & arrby[3]));
        }
        return b.a((192 & arrby[4]) >> 6, 63 & arrby[4]);
    }

    public static a a(x x2) {
        int n2;
        int n3;
        int n4;
        String string;
        int n5;
        int n6;
        int n7 = x2.b();
        x2.b(40);
        boolean bl = x2.c(5) > 10;
        x2.a(n7);
        int n8 = -1;
        if (bl) {
            int n9;
            int n10;
            int n11;
            int n12;
            x2.b(16);
            int n13 = x2.c(2);
            if (n13 != 0) {
                if (n13 != 1) {
                    if (n13 == 2) {
                        n8 = 2;
                    }
                } else {
                    n8 = 1;
                }
            } else {
                n8 = 0;
            }
            x2.b(3);
            int n14 = 2 * (1 + x2.c(11));
            int n15 = x2.c(2);
            if (n15 == 3) {
                n9 = c[x2.c(2)];
                n12 = 3;
                n11 = 6;
            } else {
                n12 = x2.c(2);
                n11 = a[n12];
                n9 = b[n15];
            }
            int n16 = n11 * 256;
            int n17 = x2.c(3);
            int n18 = x2.e();
            int n19 = n18 + d[n17];
            x2.b(10);
            if (x2.e()) {
                x2.b(8);
            }
            if (n17 == 0) {
                x2.b(5);
                if (x2.e()) {
                    x2.b(8);
                }
            }
            if (n8 == 1 && x2.e()) {
                x2.b(16);
            }
            if (x2.e()) {
                int n20;
                if (n17 > 2) {
                    x2.b(2);
                }
                if ((n17 & 1) != 0 && n17 > 2) {
                    n20 = 6;
                    x2.b(n20);
                } else {
                    n20 = 6;
                }
                if ((n17 & 4) != 0) {
                    x2.b(n20);
                }
                if (n18 != 0 && x2.e()) {
                    x2.b(5);
                }
                if (n8 == 0) {
                    int n21;
                    int n22;
                    if (x2.e()) {
                        n21 = 6;
                        x2.b(n21);
                    } else {
                        n21 = 6;
                    }
                    if (n17 == 0 && x2.e()) {
                        x2.b(n21);
                    }
                    if (x2.e()) {
                        x2.b(n21);
                    }
                    if ((n22 = x2.c(2)) == 1) {
                        x2.b(5);
                    } else if (n22 == 2) {
                        x2.b(12);
                    } else if (n22 == 3) {
                        int n23 = x2.c(5);
                        if (x2.e()) {
                            x2.b(5);
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                x2.b(4);
                            }
                            if (x2.e()) {
                                if (x2.e()) {
                                    x2.b(4);
                                }
                                if (x2.e()) {
                                    x2.b(4);
                                }
                            }
                        }
                        if (x2.e()) {
                            x2.b(5);
                            if (x2.e()) {
                                x2.b(7);
                                if (x2.e()) {
                                    x2.b(8);
                                }
                            }
                        }
                        x2.b(8 * (n23 + 2));
                        x2.f();
                    }
                    if (n17 < 2) {
                        if (x2.e()) {
                            x2.b(14);
                        }
                        if (n17 == 0 && x2.e()) {
                            x2.b(14);
                        }
                    }
                    if (x2.e()) {
                        if (n12 == 0) {
                            x2.b(5);
                        } else {
                            for (int i2 = 0; i2 < n11; ++i2) {
                                if (!x2.e()) continue;
                                x2.b(5);
                            }
                        }
                    }
                }
            }
            if (x2.e()) {
                x2.b(5);
                if (n17 == 2) {
                    x2.b(4);
                }
                if (n17 >= 6) {
                    x2.b(2);
                }
                if (x2.e()) {
                    x2.b(8);
                }
                if (n17 == 0 && x2.e()) {
                    x2.b(8);
                }
                if (n15 < 3) {
                    x2.d();
                }
            }
            if (n8 == 0 && n12 != 3) {
                x2.d();
            }
            if (n8 == 2 && (n12 == 3 || x2.e())) {
                n10 = 6;
                x2.b(n10);
            } else {
                n10 = 6;
            }
            String string2 = x2.e() && x2.c(n10) == 1 && x2.c(8) == 1 ? "audio/eac3-joc" : "audio/eac3";
            string = string2;
            n3 = n8;
            n4 = n16;
            n2 = n14;
            n5 = n9;
            n6 = n19;
        } else {
            int[] arrn;
            x2.b(32);
            int n24 = x2.c(2);
            String string3 = n24 == 3 ? null : "audio/ac3";
            int n25 = b.a(n24, x2.c(6));
            x2.b(8);
            int n26 = x2.c(3);
            if ((n26 & 1) != 0 && n26 != 1) {
                x2.b(2);
            }
            if ((n26 & 4) != 0) {
                x2.b(2);
            }
            if (n26 == 2) {
                x2.b(2);
            }
            int n27 = n24 < (arrn = b).length ? arrn[n24] : -1;
            int n28 = x2.e() + d[n26];
            string = string3;
            n2 = n25;
            n5 = n27;
            n6 = n28;
            n3 = -1;
            n4 = 1536;
        }
        a a2 = new a(string, n3, n6, n5, n2, n4);
        return a2;
    }

    public static v a(y y2, String string, String string2, e e2) {
        int n2 = (192 & y2.h()) >> 6;
        int n3 = b[n2];
        int n4 = y2.h();
        int n5 = d[(n4 & 56) >> 3];
        if ((n4 & 4) != 0) {
            ++n5;
        }
        return new v.a().a(string).f("audio/ac3").k(n5).l(n3).a(e2).c(string2).a();
    }

    public static int b(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.position();
        int n3 = -10 + byteBuffer.limit();
        for (int i2 = n2; i2 <= n3; ++i2) {
            if ((-2 & ai.a((ByteBuffer)byteBuffer, (int)(i2 + 4))) != -126718022) continue;
            return i2 - n2;
        }
        return -1;
    }

    public static int b(byte[] arrby) {
        if (arrby[4] == -8 && arrby[5] == 114 && arrby[6] == 111) {
            if ((254 & arrby[7]) != 186) {
                return 0;
            }
            int n2 = 255 & arrby[7];
            boolean bl = false;
            if (n2 == 187) {
                bl = true;
            }
            int n3 = bl ? 9 : 8;
            return 40 << (7 & arrby[n3] >> 4);
        }
        return 0;
    }

    public static v b(y y2, String string, String string2, e e2) {
        y2.e(2);
        int n2 = (192 & y2.h()) >> 6;
        int n3 = b[n2];
        int n4 = y2.h();
        int n5 = d[(n4 & 14) >> 1];
        if ((n4 & 1) != 0) {
            ++n5;
        }
        if ((30 & y2.h()) >> 1 > 0 && (2 & y2.h()) != 0) {
            n5 += 2;
        }
        String string3 = y2.a() > 0 && (1 & y2.h()) != 0 ? "audio/eac3-joc" : "audio/eac3";
        return new v.a().a(string).f(string3).k(n5).l(n3).a(e2).c(string2).a();
    }

    public static final class a {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        private a(String string, int n2, int n3, int n4, int n5, int n6) {
            this.a = string;
            this.b = n2;
            this.d = n3;
            this.c = n4;
            this.e = n5;
            this.f = n6;
        }
    }

}

