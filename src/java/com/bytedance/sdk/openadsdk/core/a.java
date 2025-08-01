/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Base64
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;
import com.bytedance.sdk.openadsdk.core.o;

public final class a {
    private static final String a = a.c();
    private static final String b = o.d().c();

    public static String a() {
        return new String(Base64.decode((String)a, (int)0)).substring(2);
    }

    public static String b() {
        return new String(Base64.decode((String)b, (int)0)).substring(2);
    }

    private static String c() {
        char[] arrc = new char[]{'\u00cb', '\u00b6', '\u00a8', '\u00b0', '\u00cf', '\u0094', '\u0095', '\u00b2', '\u00cd', '\u00b6', '\u0095', '\u00a6', '\u0086', '\u00b2', '\u00b8', '\u00b0', '\u00ce', '\u00ae', '\u00bb', '\u00b2', '\u0096', '\u00b9', '\u00a7', '\u00a6'};
        char[] arrc2 = new char[24];
        for (int i2 = 23; i2 >= 0; --i2) {
            arrc2[23 - i2] = (char)(255 ^ arrc[i2]);
        }
        return new String(arrc2);
    }
}

