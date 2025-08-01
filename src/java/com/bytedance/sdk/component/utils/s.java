/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

public final class s {
    private static String a;
    private static Resources b;
    private static Context c;

    private static int a(Context context, String string, String string2) {
        if (b == null) {
            b = context.getResources();
        }
        return b.getIdentifier(string, string2, s.b(context));
    }

    public static String a(Context context, String string) {
        Context context2 = c;
        if (context2 == null) {
            return context.getResources().getString(s.b(context, string));
        }
        return context2.getResources().getString(s.b(c, string));
    }

    public static void a(Context context) {
        c = context;
    }

    public static void a(String string) {
        a = string;
    }

    public static int b(Context context, String string) {
        return s.a(context, string, "string");
    }

    private static String b(Context context) {
        if (a == null) {
            a = context.getPackageName();
        }
        return a;
    }

    public static Drawable c(Context context, String string) {
        return context.getResources().getDrawable(s.d(context, string));
    }

    public static int d(Context context, String string) {
        return s.a(context, string, "drawable");
    }

    public static int e(Context context, String string) {
        return s.a(context, string, "id");
    }

    public static int f(Context context, String string) {
        return s.a(context, string, "style");
    }

    public static int g(Context context, String string) {
        return s.a(context, string, "dimen");
    }

    public static int h(Context context, String string) {
        return context.getResources().getColor(s.i(context, string));
    }

    public static int i(Context context, String string) {
        return s.a(context, string, "color");
    }

    public static int j(Context context, String string) {
        return s.a(context, string, "anim");
    }

    public static int k(Context context, String string) {
        return s.a(context, string, "integer");
    }

    public static int l(Context context, String string) {
        return context.getResources().getInteger(s.k(context, string));
    }
}

