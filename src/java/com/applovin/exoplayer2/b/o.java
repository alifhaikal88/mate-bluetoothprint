/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.x
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.v;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class o {
    private static final int[] a = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] b = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] c = new int[]{64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static int a(ByteBuffer byteBuffer) {
        int n2;
        int n3;
        block5 : {
            byte by;
            block3 : {
                int n4;
                block0 : {
                    byte by2;
                    block4 : {
                        block1 : {
                            block2 : {
                                n4 = byteBuffer.position();
                                byte by3 = byteBuffer.get(n4);
                                if (by3 == -2) break block0;
                                if (by3 == -1) break block1;
                                if (by3 == 31) break block2;
                                n3 = (1 & byteBuffer.get(n4 + 4)) << 6;
                                by = byteBuffer.get(n4 + 5);
                                break block3;
                            }
                            n3 = (7 & byteBuffer.get(n4 + 5)) << 4;
                            by2 = byteBuffer.get(n4 + 6);
                            break block4;
                        }
                        n3 = (7 & byteBuffer.get(n4 + 4)) << 4;
                        by2 = byteBuffer.get(n4 + 7);
                    }
                    n2 = by2 & 60;
                    break block5;
                }
                n3 = (1 & byteBuffer.get(n4 + 5)) << 6;
                by = byteBuffer.get(n4 + 4);
            }
            n2 = by & 252;
        }
        return 32 * (1 + (n3 | n2 >> 2));
    }

    public static int a(byte[] arrby) {
        int n2;
        int n3;
        block5 : {
            byte by;
            block3 : {
                block0 : {
                    byte by2;
                    block4 : {
                        block1 : {
                            block2 : {
                                byte by3 = arrby[0];
                                if (by3 == -2) break block0;
                                if (by3 == -1) break block1;
                                if (by3 == 31) break block2;
                                n3 = (1 & arrby[4]) << 6;
                                by = arrby[5];
                                break block3;
                            }
                            n3 = (7 & arrby[5]) << 4;
                            by2 = arrby[6];
                            break block4;
                        }
                        n3 = (7 & arrby[4]) << 4;
                        by2 = arrby[7];
                    }
                    n2 = by2 & 60;
                    break block5;
                }
                n3 = (1 & arrby[5]) << 6;
                by = arrby[4];
            }
            n2 = by & 252;
        }
        return 32 * (1 + (n3 | n2 >> 2));
    }

    public static v a(byte[] arrby, String string, String string2, e e2) {
        x x2 = o.c(arrby);
        x2.b(60);
        int n2 = x2.c(6);
        int n3 = a[n2];
        int n4 = x2.c(4);
        int n5 = b[n4];
        int n6 = x2.c(5);
        int[] arrn = c;
        int n7 = n6 >= arrn.length ? -1 : 1000 * arrn[n6] / 2;
        x2.b(10);
        int n8 = x2.c(2) > 0 ? 1 : 0;
        int n9 = n3 + n8;
        return new v.a().a(string).f("audio/vnd.dts").d(n7).k(n9).l(n5).a(e2).c(string2).a();
    }

    public static boolean a(int n2) {
        return n2 == 2147385345 || n2 == -25230976 || n2 == 536864768 || n2 == -14745368;
        {
        }
    }

    public static int b(byte[] arrby) {
        boolean bl;
        int n2;
        block6 : {
            byte by;
            int n3;
            block4 : {
                block1 : {
                    byte by2;
                    int n4;
                    block5 : {
                        block2 : {
                            block3 : {
                                bl = false;
                                byte by3 = arrby[0];
                                if (by3 == -2) break block1;
                                if (by3 == -1) break block2;
                                if (by3 == 31) break block3;
                                n3 = (3 & arrby[5]) << 12 | (255 & arrby[6]) << 4;
                                by = arrby[7];
                                break block4;
                            }
                            n4 = (3 & arrby[6]) << 12 | (255 & arrby[7]) << 4;
                            by2 = arrby[8];
                            break block5;
                        }
                        n4 = (3 & arrby[7]) << 12 | (255 & arrby[6]) << 4;
                        by2 = arrby[9];
                    }
                    n2 = 1 + (n4 | (by2 & 60) >> 2);
                    bl = true;
                    break block6;
                }
                n3 = (3 & arrby[4]) << 12 | (255 & arrby[7]) << 4;
                by = arrby[6];
            }
            n2 = 1 + (n3 | (by & 240) >> 4);
        }
        if (bl) {
            n2 = n2 * 16 / 14;
        }
        return n2;
    }

    private static x c(byte[] arrby) {
        if (arrby[0] == 127) {
            return new x(arrby);
        }
        byte[] arrby2 = Arrays.copyOf((byte[])arrby, (int)arrby.length);
        if (o.d(arrby2)) {
            for (int i2 = 0; i2 < -1 + arrby2.length; i2 += 2) {
                byte by = arrby2[i2];
                int n2 = i2 + 1;
                arrby2[i2] = arrby2[n2];
                arrby2[n2] = by;
            }
        }
        x x2 = new x(arrby2);
        if (arrby2[0] == 31) {
            x x3 = new x(arrby2);
            while (x3.a() >= 16) {
                x3.b(2);
                x2.a(x3.c(14), 14);
            }
        }
        x2.a(arrby2);
        return x2;
    }

    private static boolean d(byte[] arrby) {
        boolean bl;
        block3 : {
            block2 : {
                if (arrby[0] == -2) break block2;
                byte by = arrby[0];
                bl = false;
                if (by != -1) break block3;
            }
            bl = true;
        }
        return bl;
    }
}

