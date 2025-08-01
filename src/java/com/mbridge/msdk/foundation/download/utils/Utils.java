/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download.utils;

public final class Utils {
    private Utils() {
    }

    public static int getDownloadRate(long l2, long l3) {
        if (l2 != 0L && l3 != 0L) {
            if (l2 == l3) {
                return 100;
            }
            double d2 = l3;
            Double.isNaN((double)d2);
            double d3 = d2 * 1.0;
            double d4 = l2;
            Double.isNaN((double)d4);
            return (int)(100.0 * (d3 / (d4 * 1.0)));
        }
        return 0;
    }
}

