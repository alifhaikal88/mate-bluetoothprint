/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.d.d;

public class g {
    public static String a() {
        return g.b("any_door_id", null);
    }

    public static void a(String string) {
        g.a("any_door_id", string);
    }

    private static void a(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        try {
            d.a(null, string, string2);
        }
        catch (Throwable throwable) {}
    }

    private static String b(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        try {
            String string3 = d.b(null, string, string2);
            return string3;
        }
        catch (Throwable throwable) {
            return string2;
        }
    }
}

