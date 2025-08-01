/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

final class j {
    private static final int[] a = new int[]{1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int n2, boolean bl) {
        if (n2 >>> 8 == 3368816) {
            return true;
        }
        if (n2 == 1751476579 && bl) {
            return true;
        }
        int[] arrn = a;
        int n3 = arrn.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (arrn[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public static boolean a(i i2) throws IOException {
        return j.a(i2, true, false);
    }

    public static boolean a(i i2, boolean bl) throws IOException {
        return j.a(i2, false, bl);
    }

    private static boolean a(i i2, boolean bl, boolean bl2) throws IOException {
        boolean bl3;
        boolean bl4;
        block16 : {
            long l2 = i2.d();
            long l3 = 4096L;
            long l4 = -1L;
            if (l2 != l4 && l2 <= l3) {
                l3 = l2;
            }
            int n2 = (int)l3;
            y y2 = new y(64);
            int n3 = 0;
            bl3 = false;
            while (n3 < n2) {
                y2.a(8);
                if (!i2.b(y2.d(), 0, 8, true)) break;
                long l5 = y2.o();
                int n4 = y2.q();
                int n5 = 16;
                if (l5 == 1L) {
                    i2.d(y2.d(), 8, 8);
                    y2.c(n5);
                    l5 = y2.s();
                } else {
                    long l6;
                    if (l5 == 0L && (l6 = i2.d()) != l4) {
                        l5 = l6 - i2.b() + (long)8;
                    }
                    n5 = 8;
                }
                long l7 = n5;
                if (l5 < l7) {
                    return false;
                }
                n3 += n5;
                if (n4 == 1836019574) {
                    if (l2 != -1L && (long)(n2 += (int)l5) > l2) {
                        n2 = (int)l2;
                    }
                    l4 = -1L;
                    continue;
                }
                if (n4 != 1836019558 && n4 != 1836475768) {
                    long l8 = l2;
                    long l9 = l5 + (long)n3 - l7;
                    int n6 = n3;
                    if (l9 >= (long)n2) break;
                    int n7 = (int)(l5 - l7);
                    n3 = n6 + n7;
                    if (n4 == 1718909296) {
                        if (n7 < 8) {
                            return false;
                        }
                        y2.a(n7);
                        i2.d(y2.d(), 0, n7);
                        int n8 = n7 / 4;
                        for (int i3 = 0; i3 < n8; ++i3) {
                            if (i3 == 1) {
                                y2.e(4);
                                continue;
                            }
                            if (!j.a(y2.q(), bl2)) continue;
                            bl3 = true;
                            break;
                        }
                        if (!bl3) {
                            return false;
                        }
                    } else if (n7 != 0) {
                        i2.c(n7);
                    }
                    l4 = -1L;
                    l2 = l8;
                    continue;
                }
                bl4 = true;
                break block16;
            }
            bl4 = false;
        }
        return bl3 && bl == bl4;
    }
}

