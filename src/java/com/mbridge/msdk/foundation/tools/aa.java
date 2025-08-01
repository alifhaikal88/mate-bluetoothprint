/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

public final class aa {
    public static boolean a = true;
    public static boolean b = true;
    public static boolean c = true;
    public static boolean d = true;
    public static boolean e = true;
    public static boolean f = false;
    public static boolean g = true;
    public static boolean h;

    static {
        if (!MBridgeConstans.DEBUG) {
            a = false;
            b = false;
            c = false;
            d = false;
            e = false;
            f = false;
            g = false;
            h = false;
        }
    }

    private static String a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MBRIDGE_");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        return string;
    }

    public static void a(String string, String string2) {
        if (b && !TextUtils.isEmpty((CharSequence)string2)) {
            Log.d((String)aa.a(string), (String)string2);
        }
    }

    public static void a(String string, String string2, Throwable throwable) {
        if (d && !TextUtils.isEmpty((CharSequence)string2)) {
            Log.w((String)aa.a(string), (String)string2, (Throwable)throwable);
        }
    }

    public static void a(String string, Throwable throwable) {
        if (d && throwable != null) {
            Log.w((String)aa.a(string), (Throwable)throwable);
        }
    }

    public static void b(String string, String string2) {
        if (c && !TextUtils.isEmpty((CharSequence)string2)) {
            Log.i((String)aa.a(string), (String)string2);
        }
    }

    public static void b(String string, String string2, Throwable throwable) {
        if (e && string2 != null && throwable != null) {
            Log.e((String)aa.a(string), (String)string2, (Throwable)throwable);
        }
    }

    public static void c(String string, String string2) {
        if (d && !TextUtils.isEmpty((CharSequence)string2)) {
            Log.w((String)aa.a(string), (String)string2);
        }
    }

    public static void d(String string, String string2) {
        if (e && string2 != null) {
            Log.e((String)aa.a(string), (String)string2);
        }
    }
}

