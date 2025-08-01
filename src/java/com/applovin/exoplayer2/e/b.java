/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;

public final class b {
    private static int a(y y2) {
        int n2;
        int n3 = 0;
        do {
            if (y2.a() == 0) {
                return -1;
            }
            n2 = y2.h();
            n3 += n2;
        } while (n2 == 255);
        return n3;
    }

    public static void a(long l2, y y2, x[] arrx) {
        int n2;
        int n3;
        while ((n2 = y2.a()) > (n3 = 1)) {
            int n4 = b.a(y2);
            int n5 = b.a(y2);
            int n6 = n5 + y2.c();
            if (n5 != -1 && n5 <= y2.a()) {
                if (n4 == 4 && n5 >= 8) {
                    int n7 = y2.h();
                    int n8 = y2.i();
                    int n9 = n8 == 49 ? y2.q() : 0;
                    int n10 = y2.h();
                    if (n8 == 47) {
                        y2.e(n3);
                    }
                    int n11 = n7 == 181 && (n8 == 49 || n8 == 47) && n10 == 3 ? 1 : 0;
                    if (n8 == 49) {
                        if (n9 != 1195456820) {
                            n3 = 0;
                        }
                        n11 &= n3;
                    }
                    if (n11 != 0) {
                        b.b(l2, y2, arrx);
                    }
                }
            } else {
                q.c((String)"CeaUtil", (String)"Skipping remainder of malformed SEI NAL unit.");
                n6 = y2.b();
            }
            y2.d(n6);
        }
    }

    public static void b(long l2, y y2, x[] arrx) {
        int n2 = y2.h();
        int n3 = n2 & 64;
        boolean bl = n3 != 0;
        if (!bl) {
            return;
        }
        int n4 = n2 & 31;
        y2.e(1);
        int n5 = n4 * 3;
        int n6 = y2.c();
        for (x x2 : arrx) {
            y2.d(n6);
            x2.a(y2, n5);
            if (l2 == -9223372036854775807L) continue;
            x2.a(l2, 1, n5, 0, null);
        }
    }
}

