/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bykv.vk.openvk.component.video.a.e;

import android.os.Build;
import android.view.View;

public class a {
    private static final int a = Build.VERSION.SDK_INT;

    public static int a(long l2, long l3) {
        int n2;
        if (l3 > 0L) {
            double d2 = l2;
            Double.isNaN((double)d2);
            double d3 = d2 * 1.0;
            double d4 = l3;
            Double.isNaN((double)d4);
            n2 = (int)(100.0 * (d3 / d4));
        } else {
            n2 = 0;
        }
        return Math.min((int)Math.max((int)0, (int)n2), (int)100);
    }

    public static String a(long l2) {
        StringBuilder stringBuilder = new StringBuilder();
        long l3 = l2 / 60000L;
        long l4 = l2 % 3600000L % 60000L / 1000L;
        if (l3 >= 10L) {
            stringBuilder.append(l3);
        } else if (l3 > 0L) {
            stringBuilder.append(0);
            stringBuilder.append(l3);
        } else {
            stringBuilder.append(0);
            stringBuilder.append(0);
        }
        stringBuilder.append(":");
        if (l4 >= 10L) {
            stringBuilder.append(l4);
        } else if (l4 > 0L) {
            stringBuilder.append(0);
            stringBuilder.append(l4);
        } else {
            stringBuilder.append(0);
            stringBuilder.append(0);
        }
        return stringBuilder.toString();
    }

    public static void a(View view, boolean bl) {
        if (view == null) {
            return;
        }
        if (bl) {
            view.setSystemUiVisibility(0);
            return;
        }
        int n2 = a;
        if (n2 >= 19) {
            view.setSystemUiVisibility(3846);
            return;
        }
        if (n2 >= 16) {
            view.setSystemUiVisibility(5);
            return;
        }
        view.setSystemUiVisibility(1);
    }
}

