/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.PathEffect
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Xfermode
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.util.SparseArray;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class b {
    private static final byte[] a = new byte[]{0, 7, 8, 15};
    private static final byte[] b = new byte[]{0, 119, -120, -1};
    private static final byte[] c = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint d;
    private final Paint e;
    private final Canvas f;
    private final b g;
    private final a h;
    private final h i;
    private Bitmap j;

    public b(int n2, int n3) {
        b b2;
        Paint paint;
        Paint paint2;
        this.d = paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint2.setPathEffect(null);
        this.e = paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint.setPathEffect(null);
        this.f = new Canvas();
        this.g = b2 = new b(719, 575, 0, 719, 0, 575);
        this.h = new a(0, b.b(), b.c(), b.d());
        this.i = new h(n2, n3);
    }

    private static int a(int n2, int n3, int n4, int n5) {
        return n5 | (n2 << 24 | n3 << 16 | n4 << 8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int a(x x2, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            block9 : {
                block14 : {
                    block10 : {
                        block11 : {
                            int n7;
                            int n8;
                            block7 : {
                                block12 : {
                                    block13 : {
                                        block8 : {
                                            block5 : {
                                                block6 : {
                                                    block4 : {
                                                        if ((n5 = x2.c(2)) == 0) break block4;
                                                        bl2 = bl;
                                                        break block5;
                                                    }
                                                    if (!x2.e()) break block6;
                                                    n8 = 3 + x2.c(3);
                                                    n7 = x2.c(2);
                                                    break block7;
                                                }
                                                if (!x2.e()) break block8;
                                                bl2 = bl;
                                                n5 = 0;
                                            }
                                            n6 = 1;
                                            break block9;
                                        }
                                        int n9 = x2.c(2);
                                        if (n9 == 0) break block10;
                                        if (n9 == 1) break block11;
                                        if (n9 == 2) break block12;
                                        if (n9 == 3) break block13;
                                        bl2 = bl;
                                        break block14;
                                    }
                                    n8 = 29 + x2.c(8);
                                    n7 = x2.c(2);
                                    break block7;
                                }
                                n8 = 12 + x2.c(4);
                                n7 = x2.c(2);
                            }
                            bl2 = bl;
                            n6 = n8;
                            n5 = n7;
                            break block9;
                        }
                        bl2 = bl;
                        n6 = 2;
                        n5 = 0;
                        break block9;
                    }
                    bl2 = true;
                }
                n5 = 0;
                n6 = 0;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    private static b a(x x2) {
        int n2;
        int n3;
        int n4;
        int n5;
        x2.b(4);
        boolean bl = x2.e();
        x2.b(3);
        int n6 = x2.c(16);
        int n7 = x2.c(16);
        if (bl) {
            int n8 = x2.c(16);
            int n9 = x2.c(16);
            int n10 = x2.c(16);
            n5 = x2.c(16);
            n3 = n9;
            n4 = n10;
            n2 = n8;
        } else {
            n3 = n6;
            n5 = n7;
            n2 = 0;
            n4 = 0;
        }
        b b2 = new b(n6, n7, n2, n3, n4, n5);
        return b2;
    }

    private static d a(x x2, int n2) {
        int n3 = x2.c(8);
        int n4 = x2.c(4);
        int n5 = x2.c(2);
        x2.b(2);
        SparseArray sparseArray = new SparseArray();
        for (int i2 = n2 - 2; i2 > 0; i2 -= 6) {
            int n6 = x2.c(8);
            x2.b(8);
            int n7 = x2.c(16);
            int n8 = x2.c(16);
            sparseArray.put(n6, (Object)new e(n7, n8));
        }
        return new d(n3, n4, n5, (SparseArray<e>)sparseArray);
    }

    private static void a(c c2, a a2, int n2, int n3, int n4, Paint paint, Canvas canvas) {
        int[] arrn = n2 == 3 ? a2.d : (n2 == 2 ? a2.c : a2.b);
        byte[] arrby = c2.c;
        int[] arrn2 = arrn;
        b.a(arrby, arrn2, n2, n3, n4, paint, canvas);
        b.a(c2.d, arrn2, n2, n3, n4 + 1, paint, canvas);
    }

    private static void a(x x2, h h2) {
        int n2 = x2.c(8);
        int n3 = x2.c(16);
        int n4 = x2.c(16);
        int n5 = n4 + x2.c();
        if (n4 * 8 > x2.a()) {
            q.c((String)"DvbParser", (String)"Data field length exceeds limit");
            x2.b(x2.a());
            return;
        }
        switch (n2) {
            default: {
                break;
            }
            case 20: {
                if (n3 != h2.a) break;
                h2.h = b.a(x2);
                break;
            }
            case 19: {
                if (n3 == h2.a) {
                    c c2 = b.b(x2);
                    h2.e.put(c2.a, (Object)c2);
                    break;
                }
                if (n3 != h2.b) break;
                c c3 = b.b(x2);
                h2.g.put(c3.a, (Object)c3);
                break;
            }
            case 18: {
                if (n3 == h2.a) {
                    a a2 = b.c(x2, n4);
                    h2.d.put(a2.a, (Object)a2);
                    break;
                }
                if (n3 != h2.b) break;
                a a3 = b.c(x2, n4);
                h2.f.put(a3.a, (Object)a3);
                break;
            }
            case 17: {
                f f2;
                d d2 = h2.i;
                if (n3 != h2.a || d2 == null) break;
                f f3 = b.b(x2, n4);
                if (d2.c == 0 && (f2 = (f)h2.c.get(f3.a)) != null) {
                    f3.a(f2);
                }
                h2.c.put(f3.a, (Object)f3);
                break;
            }
            case 16: {
                if (n3 != h2.a) break;
                d d3 = h2.i;
                d d4 = b.a(x2, n4);
                if (d4.c != 0) {
                    h2.i = d4;
                    h2.c.clear();
                    h2.d.clear();
                    h2.e.clear();
                    break;
                }
                if (d3 == null || d3.b == d4.b) break;
                h2.i = d4;
            }
        }
        x2.e(n5 - x2.c());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static void a(byte[] var0, int[] var1_1, int var2_2, int var3_3, int var4_4, Paint var5_5, Canvas var6_6) {
        var7_7 = new x(var0);
        var8_8 = var3_3;
        var9_9 = var4_4;
        var10_10 = null;
        var11_11 = null;
        var12_12 = null;
        block10 : while (var7_7.a() != 0) {
            block15 : {
                block16 : {
                    var13_13 = var7_7.c(8);
                    if (var13_13 == 240) break block15;
                    switch (var13_13) {
                        default: {
                            switch (var13_13) {
                                default: {
                                    continue block10;
                                }
                                case 34: {
                                    var11_11 = b.a(16, 8, var7_7);
                                    continue block10;
                                }
                                case 33: {
                                    var10_10 = b.a(4, 8, var7_7);
                                    continue block10;
                                }
                                case 32: 
                            }
                            var12_12 = b.a(4, 4, var7_7);
                            continue block10;
                        }
                        case 18: {
                            var8_8 = b.c(var7_7, var1_1, null, var8_8, var9_9, var5_5, var6_6);
                            continue block10;
                        }
                        case 17: {
                            if (var2_2 == 3) {
                                var17_17 = var11_11 == null ? b.c : var11_11;
                                var16_16 = var17_17;
                            } else {
                                var16_16 = null;
                            }
                            var8_8 = b.b(var7_7, var1_1, var16_16, var8_8, var9_9, var5_5, var6_6);
                            var7_7.f();
                            continue block10;
                        }
                        case 16: 
                    }
                    if (var2_2 != 3) break block16;
                    var15_15 = var10_10 == null ? b.b : var10_10;
                    ** GOTO lbl43
                }
                if (var2_2 == 2) {
                    var15_15 = var12_12 == null ? b.a : var12_12;
lbl43: // 2 sources:
                    var14_14 = var15_15;
                } else {
                    var14_14 = null;
                }
                var8_8 = b.a(var7_7, var1_1, var14_14, var8_8, var9_9, var5_5, var6_6);
                var7_7.f();
                continue;
            }
            var9_9 += 2;
            var8_8 = var3_3;
        }
    }

    private static byte[] a(int n2, int n3, x x2) {
        byte[] arrby = new byte[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrby[i2] = (byte)x2.c(n3);
        }
        return arrby;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int b(x x2, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            block8 : {
                block5 : {
                    block12 : {
                        block13 : {
                            int n7;
                            block11 : {
                                block14 : {
                                    block15 : {
                                        block9 : {
                                            block10 : {
                                                block6 : {
                                                    block7 : {
                                                        block4 : {
                                                            if ((n5 = x2.c(4)) == 0) break block4;
                                                            bl2 = bl;
                                                            break block5;
                                                        }
                                                        if (x2.e()) break block6;
                                                        int n8 = x2.c(3);
                                                        if (n8 == 0) break block7;
                                                        int n9 = n8 + 2;
                                                        bl2 = bl;
                                                        n6 = n9;
                                                        n5 = 0;
                                                        break block8;
                                                    }
                                                    bl2 = true;
                                                    break block9;
                                                }
                                                if (x2.e()) break block10;
                                                n7 = 4 + x2.c(2);
                                                n5 = x2.c(4);
                                                break block11;
                                            }
                                            int n10 = x2.c(2);
                                            if (n10 == 0) break block12;
                                            if (n10 == 1) break block13;
                                            if (n10 == 2) break block14;
                                            if (n10 == 3) break block15;
                                            bl2 = bl;
                                        }
                                        n5 = 0;
                                        n6 = 0;
                                        break block8;
                                    }
                                    n7 = 25 + x2.c(8);
                                    n5 = x2.c(4);
                                    break block11;
                                }
                                n7 = 9 + x2.c(4);
                                n5 = x2.c(4);
                            }
                            bl2 = bl;
                            n6 = n7;
                            break block8;
                        }
                        bl2 = bl;
                        n6 = 2;
                        n5 = 0;
                        break block8;
                    }
                    bl2 = bl;
                    n5 = 0;
                }
                n6 = 1;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    private static c b(x x2) {
        int n2 = x2.c(16);
        x2.b(4);
        int n3 = x2.c(2);
        boolean bl = x2.e();
        x2.b(1);
        byte[] arrby = ai.f;
        byte[] arrby2 = ai.f;
        if (n3 == 1) {
            x2.b(16 * x2.c(8));
        } else if (n3 == 0) {
            int n4 = x2.c(16);
            int n5 = x2.c(16);
            if (n4 > 0) {
                arrby = new byte[n4];
                x2.b(arrby, 0, n4);
            }
            if (n5 > 0) {
                arrby2 = new byte[n5];
                x2.b(arrby2, 0, n5);
            } else {
                arrby2 = arrby;
            }
        }
        return new c(n2, bl, arrby, arrby2);
    }

    private static f b(x x2, int n2) {
        int n3 = x2.c(8);
        x2.b(4);
        boolean bl = x2.e();
        x2.b(3);
        int n4 = 16;
        int n5 = x2.c(n4);
        int n6 = x2.c(n4);
        int n7 = x2.c(3);
        int n8 = x2.c(3);
        int n9 = 2;
        x2.b(n9);
        int n10 = x2.c(8);
        int n11 = x2.c(8);
        int n12 = x2.c(4);
        int n13 = x2.c(n9);
        x2.b(n9);
        int n14 = n2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (n14 > 0) {
            int n15;
            int n16;
            int n17 = x2.c(n4);
            int n18 = x2.c(n9);
            int n19 = x2.c(n9);
            int n20 = x2.c(12);
            int n21 = n13;
            x2.b(4);
            int n22 = x2.c(12);
            n14 -= 6;
            if (n18 != 1 && n18 != 2) {
                n15 = 0;
                n16 = 0;
            } else {
                int n23 = x2.c(8);
                int n24 = x2.c(8);
                n14 -= 2;
                n15 = n23;
                n16 = n24;
            }
            g g2 = new g(n18, n19, n20, n22, n15, n16);
            sparseArray.put(n17, (Object)g2);
            n13 = n21;
            n9 = 2;
            n4 = 16;
        }
        int n25 = n13;
        f f2 = new f(n3, bl, n5, n6, n7, n8, n10, n11, n12, n25, (SparseArray<g>)sparseArray);
        return f2;
    }

    private static int[] b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int c(x x2, int[] arrn, byte[] arrby, int n2, int n3, Paint paint, Canvas canvas) {
        int n4 = n2;
        boolean bl = false;
        do {
            int n5;
            int n6;
            boolean bl2;
            if ((n5 = x2.c(8)) != 0) {
                bl2 = bl;
                n6 = 1;
            } else if (!x2.e()) {
                int n7 = x2.c(7);
                if (n7 != 0) {
                    bl2 = bl;
                    n6 = n7;
                    n5 = 0;
                } else {
                    bl2 = true;
                    n5 = 0;
                    n6 = 0;
                }
            } else {
                int n8 = x2.c(7);
                int n9 = x2.c(8);
                bl2 = bl;
                n6 = n8;
                n5 = n9;
            }
            if (n6 != 0 && paint != null) {
                if (arrby != null) {
                    n5 = arrby[n5];
                }
                paint.setColor(arrn[n5]);
                canvas.drawRect((float)n4, (float)n3, (float)(n4 + n6), (float)(n3 + 1), paint);
            }
            n4 += n6;
            if (bl2) {
                return n4;
            }
            bl = bl2;
        } while (true);
    }

    private static a c(x x2, int n2) {
        int n3 = 8;
        int n4 = x2.c(n3);
        x2.b(n3);
        int n5 = 2;
        int n6 = n2 - 2;
        int[] arrn = b.b();
        int[] arrn2 = b.c();
        int[] arrn3 = b.d();
        while (n6 > 0) {
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12 = x2.c(n3);
            int n13 = x2.c(n3);
            int n14 = n6 - 2;
            int[] arrn4 = (n13 & 128) != 0 ? arrn : ((n13 & 64) != 0 ? arrn2 : arrn3);
            if ((n13 & 1) != 0) {
                n9 = x2.c(n3);
                n8 = x2.c(n3);
                n11 = x2.c(n3);
                n10 = x2.c(n3);
                n7 = n14 - 4;
            } else {
                int n15 = x2.c(6) << n5;
                int n16 = x2.c(4) << 4;
                n11 = x2.c(4) << 4;
                int n17 = x2.c(n5) << 6;
                n7 = n14 - 2;
                n10 = n17;
                n9 = n15;
                n8 = n16;
            }
            if (n9 == 0) {
                n8 = 0;
                n11 = 0;
                n10 = 255;
            }
            byte by = (byte)(255 - (n10 & 255));
            int n18 = n7;
            double d2 = n9;
            int n19 = n8 - 128;
            int n20 = n4;
            double d3 = n19;
            Double.isNaN((double)d3);
            double d4 = 1.402 * d3;
            Double.isNaN((double)d2);
            int[] arrn5 = arrn4;
            int n21 = (int)(d2 + d4);
            double d5 = n11 - 128;
            Double.isNaN((double)d5);
            double d6 = 0.34414 * d5;
            Double.isNaN((double)d2);
            double d7 = d2 - d6;
            Double.isNaN((double)d3);
            int n22 = (int)(d7 - d3 * 0.71414);
            Double.isNaN((double)d5);
            double d8 = d5 * 1.772;
            Double.isNaN((double)d2);
            int n23 = (int)(d2 + d8);
            arrn5[n12] = b.a(by, ai.a((int)n21, (int)0, (int)255), ai.a((int)n22, (int)0, (int)255), ai.a((int)n23, (int)0, (int)255));
            n6 = n18;
            n4 = n20;
            n3 = 8;
            n5 = 2;
        }
        return new a(n4, arrn, arrn2, arrn3);
    }

    private static int[] c() {
        int[] arrn = new int[16];
        arrn[0] = 0;
        for (int i2 = 1; i2 < 16; ++i2) {
            if (i2 < 8) {
                int n2 = (i2 & 1) != 0 ? 255 : 0;
                int n3 = (i2 & 2) != 0 ? 255 : 0;
                int n4 = (i2 & 4) != 0 ? 255 : 0;
                arrn[i2] = b.a(255, n2, n3, n4);
                continue;
            }
            int n5 = i2 & 1;
            int n6 = 127;
            int n7 = n5 != 0 ? 127 : 0;
            int n8 = (i2 & 2) != 0 ? 127 : 0;
            if ((i2 & 4) == 0) {
                n6 = 0;
            }
            arrn[i2] = b.a(255, n7, n8, n6);
        }
        return arrn;
    }

    private static int[] d() {
        int[] arrn = new int[256];
        arrn[0] = 0;
        for (int i2 = 0; i2 < 256; ++i2) {
            int n2 = 255;
            if (i2 < 8) {
                int n3 = (i2 & 1) != 0 ? 255 : 0;
                int n4 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    n2 = 0;
                }
                arrn[i2] = b.a(63, n3, n4, n2);
                continue;
            }
            int n5 = i2 & 136;
            int n6 = 170;
            int n7 = 85;
            if (n5 != 0) {
                if (n5 != 8) {
                    int n8 = 43;
                    if (n5 != 128) {
                        if (n5 != 136) continue;
                        int n9 = (i2 & 1) != 0 ? 43 : 0;
                        int n10 = (i2 & 16) != 0 ? 85 : 0;
                        int n11 = n9 + n10;
                        int n12 = (i2 & 2) != 0 ? 43 : 0;
                        int n13 = (i2 & 32) != 0 ? 85 : 0;
                        int n14 = n12 + n13;
                        if ((i2 & 4) == 0) {
                            n8 = 0;
                        }
                        if ((i2 & 64) == 0) {
                            n7 = 0;
                        }
                        arrn[i2] = b.a(n2, n11, n14, n8 + n7);
                        continue;
                    }
                    int n15 = (i2 & 1) != 0 ? 43 : 0;
                    int n16 = n15 + 127;
                    int n17 = (i2 & 16) != 0 ? 85 : 0;
                    int n18 = n16 + n17;
                    int n19 = (i2 & 2) != 0 ? 43 : 0;
                    int n20 = n19 + 127;
                    int n21 = (i2 & 32) != 0 ? 85 : 0;
                    int n22 = n20 + n21;
                    if ((i2 & 4) == 0) {
                        n8 = 0;
                    }
                    int n23 = n8 + 127;
                    if ((i2 & 64) == 0) {
                        n7 = 0;
                    }
                    arrn[i2] = b.a(n2, n18, n22, n23 + n7);
                    continue;
                }
                int n24 = (i2 & 1) != 0 ? 85 : 0;
                int n25 = (i2 & 16) != 0 ? 170 : 0;
                int n26 = n24 + n25;
                int n27 = (i2 & 2) != 0 ? 85 : 0;
                int n28 = (i2 & 32) != 0 ? 170 : 0;
                int n29 = n27 + n28;
                if ((i2 & 4) == 0) {
                    n7 = 0;
                }
                if ((i2 & 64) == 0) {
                    n6 = 0;
                }
                arrn[i2] = b.a(127, n26, n29, n7 + n6);
                continue;
            }
            int n30 = (i2 & 1) != 0 ? 85 : 0;
            int n31 = (i2 & 16) != 0 ? 170 : 0;
            int n32 = n30 + n31;
            int n33 = (i2 & 2) != 0 ? 85 : 0;
            int n34 = (i2 & 32) != 0 ? 170 : 0;
            int n35 = n33 + n34;
            if ((i2 & 4) == 0) {
                n7 = 0;
            }
            if ((i2 & 64) == 0) {
                n6 = 0;
            }
            arrn[i2] = b.a(n2, n32, n35, n7 + n6);
        }
        return arrn;
    }

    public List<com.applovin.exoplayer2.i.a> a(byte[] arrby, int n2) {
        x x2 = new x(arrby, n2);
        while (x2.a() >= 48 && x2.c(8) == 15) {
            b.a(x2, this.i);
        }
        d d2 = this.i.i;
        if (d2 == null) {
            return Collections.emptyList();
        }
        b b2 = this.i.h != null ? this.i.h : this.g;
        if (this.j == null || 1 + b2.a != this.j.getWidth() || 1 + b2.b != this.j.getHeight()) {
            Bitmap bitmap;
            this.j = bitmap = Bitmap.createBitmap((int)(1 + b2.a), (int)(1 + b2.b), (Bitmap.Config)Bitmap.Config.ARGB_8888);
            this.f.setBitmap(bitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = d2.d;
        for (int i2 = 0; i2 < sparseArray.size(); ++i2) {
            this.f.save();
            e e2 = (e)sparseArray.valueAt(i2);
            int n3 = sparseArray.keyAt(i2);
            f f2 = (f)this.i.c.get(n3);
            int n4 = e2.a + b2.c;
            int n5 = e2.b + b2.e;
            int n6 = Math.min((int)(n4 + f2.c), (int)b2.d);
            int n7 = Math.min((int)(n5 + f2.d), (int)b2.f);
            this.f.clipRect(n4, n5, n6, n7);
            a a2 = (a)this.i.d.get(f2.g);
            if (a2 == null && (a2 = (a)this.i.f.get(f2.g)) == null) {
                a2 = this.h;
            }
            SparseArray<g> sparseArray2 = f2.k;
            int n8 = 0;
            while (n8 < sparseArray2.size()) {
                SparseArray<g> sparseArray3;
                int n9;
                int n10 = sparseArray2.keyAt(n8);
                g g2 = (g)sparseArray2.valueAt(n8);
                c c2 = (c)this.i.e.get(n10);
                c c3 = c2 == null ? (c)this.i.g.get(n10) : c2;
                if (c3 != null) {
                    Paint paint = c3.b ? null : this.d;
                    Paint paint2 = paint;
                    int n11 = f2.f;
                    int n12 = n4 + g2.c;
                    int n13 = n5 + g2.d;
                    Canvas canvas = this.f;
                    a a3 = a2;
                    n9 = n8;
                    sparseArray3 = sparseArray2;
                    b.a(c3, a3, n11, n12, n13, paint2, canvas);
                } else {
                    n9 = n8;
                    sparseArray3 = sparseArray2;
                }
                n8 = n9 + 1;
                sparseArray2 = sparseArray3;
            }
            if (f2.b) {
                int n14 = f2.f == 3 ? a2.d[f2.h] : (f2.f == 2 ? a2.c[f2.i] : a2.b[f2.j]);
                this.e.setColor(n14);
                this.f.drawRect((float)n4, (float)n5, (float)(n4 + f2.c), (float)(n5 + f2.d), this.e);
            }
            arrayList.add((Object)new a.a().a(Bitmap.createBitmap((Bitmap)this.j, (int)n4, (int)n5, (int)f2.c, (int)f2.d)).a((float)n4 / (float)b2.a).b(0).a((float)n5 / (float)b2.b, 0).a(0).b((float)f2.c / (float)b2.a).c((float)f2.d / (float)b2.b).e());
            this.f.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f.restore();
        }
        return Collections.unmodifiableList((List)arrayList);
    }

    public void a() {
        this.i.a();
    }

    private static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int n2, int[] arrn, int[] arrn2, int[] arrn3) {
            this.a = n2;
            this.b = arrn;
            this.c = arrn2;
            this.d = arrn3;
        }
    }

    private static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int n2, int n3, int n4, int n5, int n6, int n7) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
            this.e = n6;
            this.f = n7;
        }
    }

    private static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int n2, boolean bl, byte[] arrby, byte[] arrby2) {
            this.a = n2;
            this.b = bl;
            this.c = arrby;
            this.d = arrby2;
        }
    }

    private static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray<e> d;

        public d(int n2, int n3, int n4, SparseArray<e> sparseArray) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = sparseArray;
        }
    }

    private static final class e {
        public final int a;
        public final int b;

        public e(int n2, int n3) {
            this.a = n2;
            this.b = n3;
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int n2, boolean bl, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, SparseArray<g> sparseArray) {
            this.a = n2;
            this.b = bl;
            this.c = n3;
            this.d = n4;
            this.e = n5;
            this.f = n6;
            this.g = n7;
            this.h = n8;
            this.i = n9;
            this.j = n10;
            this.k = sparseArray;
        }

        public void a(f f2) {
            SparseArray<g> sparseArray = f2.k;
            for (int i2 = 0; i2 < sparseArray.size(); ++i2) {
                this.k.put(sparseArray.keyAt(i2), (Object)((g)sparseArray.valueAt(i2)));
            }
        }
    }

    private static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int n2, int n3, int n4, int n5, int n6, int n7) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
            this.e = n6;
            this.f = n7;
        }
    }

    private static final class h {
        public final int a;
        public final int b;
        public final SparseArray<f> c;
        public final SparseArray<a> d;
        public final SparseArray<c> e;
        public final SparseArray<a> f;
        public final SparseArray<c> g;
        public b h;
        public d i;

        public h(int n2, int n3) {
            this.a = n2;
            this.b = n3;
            this.c = new SparseArray();
            this.d = new SparseArray();
            this.e = new SparseArray();
            this.f = new SparseArray();
            this.g = new SparseArray();
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

}

