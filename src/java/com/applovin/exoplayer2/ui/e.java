/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.ui;

import android.graphics.Color;
import com.applovin.exoplayer2.l.ai;

final class e {
    public static String a(int n2) {
        Object[] arrobject = new Object[4];
        arrobject[0] = Color.red((int)n2);
        arrobject[1] = Color.green((int)n2);
        arrobject[2] = Color.blue((int)n2);
        double d2 = Color.alpha((int)n2);
        Double.isNaN((double)d2);
        arrobject[3] = d2 / 255.0;
        return ai.a((String)"rgba(%d,%d,%d,%.3f)", (Object[])arrobject);
    }

    public static String a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".");
        stringBuilder.append(string);
        stringBuilder.append(",.");
        stringBuilder.append(string);
        stringBuilder.append(" *");
        return stringBuilder.toString();
    }
}

