/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.LocaleList
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Locale
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Locale;

public class j {
    private static String a;
    private static String b;
    private static String c;
    private static String d;
    private static boolean e;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a() {
        Locale locale;
        String string;
        try {
            locale = Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault();
            string = locale != null ? locale.getLanguage() : "";
        }
        catch (Throwable throwable) {
            return "";
        }
        if (locale != null && "zh".equals((Object)string)) {
            String string2 = locale.toString();
            if (locale.toString().length() >= 5) {
                string2 = string2.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals((Object)string2)) {
                return "zh";
            }
            return "zh-Hant";
        }
        return string;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty((CharSequence)a)) {
            return a;
        }
        j.f(context);
        return a;
    }

    public static void a(Context context, String string) {
        if (!TextUtils.isEmpty((CharSequence)string) && !string.equals((Object)a)) {
            c.a(context).a("did", string);
            a = string;
        }
        if (!TextUtils.isEmpty((CharSequence)a)) {
            com.bytedance.sdk.openadsdk.core.e.c.a(a);
        }
    }

    private static String b() {
        StringBuilder stringBuilder;
        stringBuilder = new StringBuilder();
        try {
            if (t.e()) {
                stringBuilder.append("MIUI-");
            } else if (t.b()) {
                stringBuilder.append("FLYME-");
            } else {
                String string = t.n();
                if (t.a(string)) {
                    stringBuilder.append("EMUI-");
                }
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    stringBuilder.append(string);
                    stringBuilder.append("-");
                }
            }
            stringBuilder.append(Build.VERSION.INCREMENTAL);
        }
        catch (Exception exception) {}
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b(Context context) {
        if (c != null) return c;
        if (e) return c;
        Class<j> class_ = j.class;
        synchronized (j.class) {
            if (e) return c;
            j.e(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return c;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String c(Context context) {
        if (!TextUtils.isEmpty((CharSequence)d)) return d;
        if (e) return d;
        Class<j> class_ = j.class;
        synchronized (j.class) {
            if (e) return d;
            j.e(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return d;
        }
    }

    private static Context d(Context context) {
        if (context == null) {
            context = o.a();
        }
        return context;
    }

    private static void e(Context context) {
        if (e) {
            return;
        }
        Context context2 = j.d(context);
        if (context2 == null) {
            return;
        }
        b = j.b();
        c = String.valueOf((long)Build.TIME);
        d = c.a(context2).b("uuid", null);
        e = true;
    }

    private static void f(Context context) {
        Context context2 = j.d(context);
        if (context2 == null) {
            return;
        }
        a = c.a(context2).b("did", null);
    }
}

