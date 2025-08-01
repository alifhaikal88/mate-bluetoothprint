/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.n.a;

import org.json.JSONObject;

public class a {
    private final int a;
    private final int b;
    private final float c;

    public a(int n2, int n3, float f2) {
        this.a = n2;
        this.b = n3;
        this.c = f2;
    }

    public static JSONObject a(a a2) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", a2.a);
        jSONObject.put("height", a2.b);
        jSONObject.put("alpha", (double)a2.c);
        return jSONObject;
    }
}

