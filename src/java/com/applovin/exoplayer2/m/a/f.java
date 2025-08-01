/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.zip.Inflater
 */
package com.applovin.exoplayer2.m.a;

import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.m.a.e;
import java.util.ArrayList;
import java.util.zip.Inflater;

final class f {
    private static int a(int n2) {
        return n2 >> 1 ^ -(n2 & 1);
    }

    /*
     * Exception decompiling
     */
    public static e a(byte[] var0, int var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : ALOAD_3 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private static boolean a(y y2) {
        y2.e(4);
        int n2 = y2.q();
        y2.d(0);
        boolean bl = false;
        if (n2 == 1886547818) {
            bl = true;
        }
        return bl;
    }

    private static ArrayList<e.a> b(y y2) {
        int n2;
        y2.e(8);
        int n3 = y2.c();
        int n4 = y2.b();
        while (n3 < n4 && (n2 = n3 + y2.q()) > n3) {
            if (n2 > n4) {
                return null;
            }
            int n5 = y2.q();
            if (n5 != 2037673328 && n5 != 1836279920) {
                y2.d(n2);
                n3 = n2;
                continue;
            }
            y2.c(n2);
            return f.c(y2);
        }
        return null;
    }

    private static ArrayList<e.a> c(y y2) {
        block6 : {
            int n2;
            block5 : {
                y y3;
                Inflater inflater;
                block4 : {
                    if (y2.h() != 0) {
                        return null;
                    }
                    y2.e(7);
                    n2 = y2.q();
                    if (n2 != 1684433976) break block5;
                    y3 = new y();
                    inflater = new Inflater(true);
                    try {
                        boolean bl = ai.a((y)y2, (y)y3, (Inflater)inflater);
                        if (bl) break block4;
                    }
                    catch (Throwable throwable) {
                        inflater.end();
                        throw throwable;
                    }
                    inflater.end();
                    return null;
                }
                inflater.end();
                y2 = y3;
                break block6;
            }
            if (n2 != 1918990112) {
                return null;
            }
        }
        return f.d(y2);
    }

    private static ArrayList<e.a> d(y y2) {
        ArrayList arrayList = new ArrayList();
        int n2 = y2.c();
        int n3 = y2.b();
        while (n2 < n3) {
            int n4 = n2 + y2.q();
            if (n4 > n2) {
                if (n4 > n3) {
                    return null;
                }
                if (y2.q() == 1835365224) {
                    e.a a2 = f.e(y2);
                    if (a2 == null) {
                        return null;
                    }
                    arrayList.add((Object)a2);
                }
                y2.d(n4);
                n2 = n4;
                continue;
            }
            return null;
        }
        return arrayList;
    }

    private static e.a e(y y2) {
        int n2 = y2.q();
        if (n2 > 10000) {
            return null;
        }
        float[] arrf = new float[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrf[i2] = y2.z();
        }
        int n3 = y2.q();
        if (n3 > 32000) {
            return null;
        }
        double d2 = 2.0;
        double d3 = Math.log((double)d2);
        double d4 = n2;
        Double.isNaN((double)d4);
        int n4 = (int)Math.ceil((double)(Math.log((double)(d4 * d2)) / d3));
        x x2 = new x(y2.d());
        int n5 = y2.c();
        int n6 = 8;
        x2.a(n5 * 8);
        float[] arrf2 = new float[n3 * 5];
        int n7 = 5;
        int[] arrn = new int[n7];
        int n8 = 0;
        for (int i3 = 0; i3 < n3; ++i3) {
            for (int i4 = 0; i4 < n7; ++i4) {
                int n9 = arrn[i4] + f.a(x2.c(n4));
                if (n9 < n2) {
                    if (n9 < 0) {
                        return null;
                    }
                    int n10 = n8 + 1;
                    arrf2[n8] = arrf[n9];
                    arrn[i4] = n9;
                    n8 = n10;
                    n7 = 5;
                    continue;
                }
                return null;
            }
            n7 = 5;
        }
        x2.a(-8 & 7 + x2.b());
        int n11 = 32;
        int n12 = x2.c(n11);
        e.b[] arrb = new e.b[n12];
        for (int i5 = 0; i5 < n12; ++i5) {
            int n13 = x2.c(n6);
            int n14 = x2.c(n6);
            int n15 = x2.c(n11);
            if (n15 > 128000) {
                return null;
            }
            double d5 = n3;
            Double.isNaN((double)d5);
            int n16 = (int)Math.ceil((double)(Math.log((double)(d5 * d2)) / d3));
            float[] arrf3 = new float[n15 * 3];
            float[] arrf4 = new float[n15 * 2];
            int n17 = 0;
            for (int i6 = 0; i6 < n15; ++i6) {
                if ((n17 += f.a(x2.c(n16))) >= 0) {
                    if (n17 >= n3) {
                        return null;
                    }
                    int n18 = i6 * 3;
                    int n19 = n17 * 5;
                    arrf3[n18] = arrf2[n19];
                    arrf3[n18 + 1] = arrf2[n19 + 1];
                    arrf3[n18 + 2] = arrf2[n19 + 2];
                    int n20 = i6 * 2;
                    arrf4[n20] = arrf2[n19 + 3];
                    arrf4[n20 + 1] = arrf2[n19 + 4];
                    continue;
                }
                return null;
            }
            arrb[i5] = new e.b(n13, arrf3, arrf4, n14);
            n11 = 32;
            d2 = 2.0;
            n6 = 8;
        }
        return new e.a(arrb);
    }
}

