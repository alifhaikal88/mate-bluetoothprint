/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.video.b;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    public static void a(q q2) {
        if (t.b(q2)) {
            c.b(q2, "playable_preload", "preload_start", null);
        }
    }

    public static void a(q q2, int n2, String string) {
        if (q2 != null && (t.k(q2) || t.b(q2))) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", n2);
                jSONObject.put("error_reason", (Object)string);
            }
            catch (JSONException jSONException) {
                l.c("PlayableEvent", "onFail json error", jSONException);
            }
            c.b(q2, "playable_preload", "preload_fail", jSONObject);
        }
    }

    public static void a(q q2, long l2, long l3) {
        if (q2 != null && (t.k(q2) || t.b(q2))) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("loadzip_success_time", l2);
                jSONObject.put("unzip_success_time", l3);
            }
            catch (JSONException jSONException) {
                l.c("PlayableEvent", "onSuccess json error", jSONException);
            }
            c.b(q2, "playable_preload", "preload_success", jSONObject);
        }
    }
}

