/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.k.c
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.d;

import com.bytedance.sdk.component.f.a;
import com.bytedance.sdk.component.f.b;
import com.bytedance.sdk.component.f.b.d;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    public static void a(String string, long l2) {
        JSONObject jSONObject = c.b(string, l2);
        d d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        d2.a(ac.d("/api/ad/union/sdk/stats/"));
        d2.c(jSONObject.toString());
        d2.a(new com.bytedance.sdk.component.f.a.a(){

            public void a(com.bytedance.sdk.component.f.b.c c2, b b2) {
            }

            public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                l.c((String)"uploadFrequentEvent", (String)iOException.getMessage());
            }
        });
    }

    private static JSONObject b(String string, long l2) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("type", (Object)"over_freq");
            jSONObject.put("rit", (Object)string);
            jSONObject.put("ad_sdk_version", (Object)"5.5.0.9");
            jSONObject.put("timestamp", l2);
        }
        catch (JSONException jSONException) {}
        return jSONObject;
    }

}

