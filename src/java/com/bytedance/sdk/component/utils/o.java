/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.v;

public class o {
    public static boolean a(Context context) {
        return o.c(context) != 0;
    }

    public static boolean a(String string) {
        return !TextUtils.isEmpty((CharSequence)string) && (string.startsWith("http://") || string.startsWith("https://"));
    }

    public static int b(Context context) {
        int n2 = o.c(context);
        if (n2 != 1) {
            if (n2 != 4) {
                if (n2 != 5) {
                    if (n2 != 6) {
                        return n2;
                    }
                    return 6;
                }
                return 4;
            }
            return 1;
        }
        return 0;
    }

    public static int c(Context context) {
        return v.a(context, 60000L);
    }

    public static boolean d(Context context) {
        return o.c(context) == 4;
    }

    public static boolean e(Context context) {
        return o.c(context) == 5;
    }

    public static boolean f(Context context) {
        return o.c(context) == 6;
    }

    public static String g(Context context) {
        int n2 = o.c(context);
        if (n2 != 2) {
            if (n2 != 3) {
                if (n2 != 4) {
                    if (n2 != 5) {
                        if (n2 != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return "wifi";
            }
            return "3g";
        }
        return "2g";
    }
}

