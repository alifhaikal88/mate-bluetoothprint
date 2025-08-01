/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public static void a(q q2, String string, int n2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", n2);
        }
        catch (JSONException jSONException) {}
        c.b(q2, string, "convert_track", jSONObject);
    }
}

