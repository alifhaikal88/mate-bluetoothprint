/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.l.y;

public final class c {
    public final int a;
    public final int b;
    public final String c;

    private c(int n2, int n3, String string) {
        this.a = n2;
        this.b = n3;
        this.c = string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static c a(y y2) {
        String string;
        y2.e(2);
        int n2 = y2.h();
        int n3 = n2 >> 1;
        int n4 = (n2 & 1) << 5 | 31 & y2.h() >> 3;
        if (n3 != 4 && n3 != 5 && n3 != 7) {
            if (n3 == 8) {
                string = "hev1";
            } else {
                if (n3 != 9) return null;
                string = "avc3";
            }
        } else {
            string = "dvhe";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        String string2 = ".0";
        stringBuilder.append(string2);
        stringBuilder.append(n3);
        if (n4 >= 10) {
            string2 = ".";
        }
        stringBuilder.append(string2);
        stringBuilder.append(n4);
        return new c(n3, n4, stringBuilder.toString());
    }
}

