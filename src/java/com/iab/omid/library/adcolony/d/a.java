/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.iab.omid.library.adcolony.d.b
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.d;

import android.os.Build;
import com.iab.omid.library.adcolony.d.b;
import org.json.JSONObject;

public final class a {
    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.MANUFACTURER);
        stringBuilder.append("; ");
        stringBuilder.append(Build.MODEL);
        return stringBuilder.toString();
    }

    public static String b() {
        return Integer.toString((int)Build.VERSION.SDK_INT);
    }

    public static String c() {
        return "Android";
    }

    public static JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        b.a((JSONObject)jSONObject, (String)"deviceType", (Object)a.a());
        b.a((JSONObject)jSONObject, (String)"osVersion", (Object)a.b());
        b.a((JSONObject)jSONObject, (String)"os", (Object)a.c());
        return jSONObject;
    }
}

