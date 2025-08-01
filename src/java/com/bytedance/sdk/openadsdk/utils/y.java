/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class y {
    private static final Map<String, y> a = new HashMap();
    private SharedPreferences b;

    private y(String string, Context context) {
        if (context != null) {
            this.b = context.getSharedPreferences(string, 0);
        }
    }

    public static y a(String string, Context context) {
        y y2;
        Map<String, y> map;
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "tt_ad_sdk_sp";
        }
        if ((y2 = (y)(map = a).get((Object)string)) == null) {
            y2 = new y(string, context);
            map.put((Object)string, (Object)y2);
        }
        return y2;
    }

    public String a(String string, String string2) {
        try {
            String string3 = this.b.getString(string, string2);
            return string3;
        }
        catch (Throwable throwable) {
            return string2;
        }
    }

    public void a(String string) {
        try {
            this.b.edit().remove(string).apply();
        }
        catch (Throwable throwable) {}
    }
}

