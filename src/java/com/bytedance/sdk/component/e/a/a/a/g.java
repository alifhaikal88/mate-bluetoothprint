/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.i;

public class g {
    public static String a = "com.bytedance.openadsdk";
    public static String b;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(a);
        stringBuilder.append(".TTMultiProvider");
        b = stringBuilder.toString();
        g.a();
    }

    public static void a() {
        if (i.e().d() != null) {
            a = i.e().d().getPackageName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("content://");
            stringBuilder.append(a);
            stringBuilder.append(".TTMultiProvider");
            b = stringBuilder.toString();
        }
    }
}

