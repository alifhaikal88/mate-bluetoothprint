/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  org.json.JSONObject
 */
package com.ironsource.sdk;

import com.ironsource.sdk.b;
import com.ironsource.sdk.g.d;
import org.json.JSONObject;

public final class d {
    private static String a = "ManRewInst_";

    public static String a() {
        return String.valueOf((long)System.currentTimeMillis());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(b b2) {
        d.e e2;
        if (b2.a()) {
            e2 = d.e.a;
            do {
                return e2.toString();
                break;
            } while (true);
        }
        if (b2.a) {
            e2 = d.e.e;
            return e2.toString();
        }
        e2 = d.e.c;
        return e2.toString();
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject.optBoolean("rewarded")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(a);
            stringBuilder.append(jSONObject.optString("name"));
            return stringBuilder.toString();
        }
        return jSONObject.optString("name");
    }
}

