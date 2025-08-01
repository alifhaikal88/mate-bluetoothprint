/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.SharedPreferences;

public final class ah {
    public static void a(Context context, String string, Object object) {
        String string2 = object.getClass().getSimpleName();
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editor = context.getApplicationContext().getSharedPreferences("share_date_setting_filter", 0).edit();
        if ("String".equals((Object)string2)) {
            editor.putString(string, (String)object);
        } else if ("Integer".equals((Object)string2)) {
            editor.putInt(string, ((Integer)object).intValue());
        } else if ("Boolean".equals((Object)string2)) {
            editor.putBoolean(string, ((Boolean)object).booleanValue());
        } else if ("Float".equals((Object)string2)) {
            editor.putFloat(string, ((Float)object).floatValue());
        } else if ("Long".equals((Object)string2)) {
            editor.putLong(string, ((Long)object).longValue());
        }
        editor.apply();
    }
}

