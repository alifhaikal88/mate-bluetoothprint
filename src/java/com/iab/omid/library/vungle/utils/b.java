/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.iab.omid.library.vungle.utils.c
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.utils;

import android.os.Build;
import com.iab.omid.library.vungle.utils.c;
import org.json.JSONObject;

public final class b {
    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.MANUFACTURER);
        stringBuilder.append("; ");
        stringBuilder.append(Build.MODEL);
        return stringBuilder.toString();
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString((int)Build.VERSION.SDK_INT);
    }

    public static JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"deviceType", (Object)b.a());
        c.a((JSONObject)jSONObject, (String)"osVersion", (Object)b.c());
        c.a((JSONObject)jSONObject, (String)"os", (Object)b.b());
        return jSONObject;
    }
}

