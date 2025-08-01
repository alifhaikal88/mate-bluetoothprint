/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.a.s;

class y {
    private static boolean a;

    static String a() {
        return "";
    }

    static String a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return "{\"code\":1}";
        }
        String string3 = a ? string2.substring(1, string2.length() - 1) : "";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{\"code\":1,\"__data\":");
        stringBuilder.append(string2);
        String string4 = stringBuilder.toString();
        if (!string3.isEmpty()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string4);
            stringBuilder2.append(",");
            stringBuilder2.append(string3);
            stringBuilder2.append("}");
            return stringBuilder2.toString();
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string4);
        stringBuilder3.append("}");
        return stringBuilder3.toString();
    }

    static String a(Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{\"code\":");
        int n2 = throwable instanceof s ? ((s)throwable).a : 0;
        stringBuilder.append(n2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    static void a(boolean bl) {
        a = bl;
    }
}

