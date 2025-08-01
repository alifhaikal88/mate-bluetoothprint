/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.b;

import com.bytedance.sdk.openadsdk.b.b.b;
import org.json.JSONException;
import org.json.JSONObject;

public class c
implements b {
    b a;

    @Override
    public void a(JSONObject jSONObject, long l2) throws JSONException {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(jSONObject, l2);
        }
        if (l2 <= 0L) {
            l2 = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", l2);
    }
}

