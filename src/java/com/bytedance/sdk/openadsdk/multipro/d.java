/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.o;

public class d {
    public static String a = "com.bytedance.openadsdk";
    public static String b;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(a);
        stringBuilder.append(".TTMultiProvider");
        b = stringBuilder.toString();
        d.a();
    }

    public static void a() {
        if (o.a() != null) {
            a = o.a().getPackageName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("content://");
            stringBuilder.append(a);
            stringBuilder.append(".TTMultiProvider");
            b = stringBuilder.toString();
        }
    }
}

