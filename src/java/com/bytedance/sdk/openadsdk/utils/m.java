/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.multipro.d.d;

public class m {
    public static String a() {
        return "sp_last_ad_show_cache_show_ad";
    }

    public static void a(String string, String string2) {
        try {
            d.a(m.a(), "show_time", (Long)System.currentTimeMillis());
            d.a(m.a(), "material_data", string);
            d.a(m.a(), "show_ad_tag", string2);
        }
        catch (Throwable throwable) {}
    }

    public static String b() {
        String string;
        string = null;
        try {
            string = d.b(m.a(), "material_data", null);
        }
        catch (Throwable throwable) {}
        return string;
    }

    public static String c() {
        String string;
        string = null;
        try {
            string = d.b(m.a(), "show_ad_tag", null);
        }
        catch (Throwable throwable) {}
        return string;
    }

    public static long d() {
        long l2;
        l2 = 0L;
        try {
            l2 = d.a(m.a(), "show_time", l2);
        }
        catch (Throwable throwable) {}
        return l2;
    }

    public static void e() {
        try {
            d.a(m.a());
        }
        catch (Throwable throwable) {}
    }
}

