/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.environment;

import android.content.Context;
import android.content.SharedPreferences;

public class IronSourceSharedPreferencesUtilities {
    static boolean a(Context context, String string2, String string3, boolean bl) {
        if (context == null) {
            return true;
        }
        return context.getSharedPreferences(string2, 0).getBoolean(string3, true);
    }

    public static String getDefaultSharedPrefName(Context context, String string2) {
        if (context == null) {
            return string2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getPackageName());
        stringBuilder.append("_preferences");
        return stringBuilder.toString();
    }

    public static int getIntFromDefaultSharedPrefs(Context context, String string2, int n2) {
        String string3 = IronSourceSharedPreferencesUtilities.getDefaultSharedPrefName(context, "");
        if (context == null) {
            return n2;
        }
        return context.getSharedPreferences(string3, 0).getInt(string2, n2);
    }

    public static String getStringFromDefaultSharedPrefs(Context context, String string2, String string3) {
        return IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, IronSourceSharedPreferencesUtilities.getDefaultSharedPrefName(context, ""), string2, string3);
    }

    public static String getStringFromSharedPrefs(Context context, String string2, String string3, String string4) {
        if (context == null) {
            return string4;
        }
        return context.getSharedPreferences(string2, 0).getString(string3, string4);
    }

    public static void saveIntToSharedPrefs(Context context, String string2, String string3, int n2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editor = context.getSharedPreferences(string2, 0).edit();
        editor.putInt(string3, n2);
        editor.apply();
    }

    public static void saveStringToSharedPrefs(Context context, String string2, String string3, String string4) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editor = context.getSharedPreferences(string2, 0).edit();
        editor.putString(string3, string4);
        editor.apply();
    }
}

