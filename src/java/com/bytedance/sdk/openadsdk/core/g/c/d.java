/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.g.c;

import java.util.Arrays;
import java.util.List;

public class d {
    public static final List<String> a = Arrays.asList((Object[])new String[]{"video/mp4", "video/3gpp"});

    private static double a(int n2) {
        int n3 = Math.max((int)n2, (int)0);
        if (700 <= n3 && n3 <= 1500) {
            return 0.0;
        }
        return Math.min((double)((float)Math.abs((int)(700 - n3)) / 700.0f), (double)((float)Math.abs((int)(1500 - n3)) / 1500.0f));
    }

    private static double a(int n2, double d2, int n3, int n4) {
        double d3;
        double d4 = 0.0;
        if (n4 > 0) {
            double d5 = n3;
            double d6 = n4;
            Double.isNaN((double)d5);
            Double.isNaN((double)d6);
            d3 = d5 / d6;
        } else {
            d3 = d4;
        }
        double d7 = d2 > d4 ? Math.abs((double)(d2 - d3)) : d4;
        if (n2 > 0) {
            d4 = Math.abs((int)((n2 - n3) / n2));
        }
        return d7 + d4;
    }

    public static double a(int n2, double d2, int n3, int n4, int n5, String string) {
        double d3 = d.a(n2, d2, n3, n4);
        double d4 = d.a(n5);
        return d.a(string) * (1.0 / (d4 + (d3 + 1.0)));
    }

    private static double a(String string) {
        if (string == null) {
            string = "";
        }
        int n2 = -1;
        int n3 = string.hashCode();
        if (n3 != -1664118616) {
            if (n3 == 1331848029 && string.equals((Object)"video/mp4")) {
                n2 = 0;
            }
        } else if (string.equals((Object)"video/3gpp")) {
            n2 = 1;
        }
        if (n2 != 0) {
            return 1.0;
        }
        return 1.5;
    }
}

