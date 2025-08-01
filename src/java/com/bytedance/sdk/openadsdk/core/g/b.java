/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.c.a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$b
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g;

import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class b
extends com.bytedance.sdk.openadsdk.core.g.c {
    private long j;
    private long k;

    public b(int n2, int n3, long l2, long l3, a.a a2, a.b b2, String string, List<c> list, List<c> list2, String string2) {
        super(n2, n3, a2, b2, string, list, list2, string2);
        this.j = l2;
        this.k = l3;
        this.i = "icon_click";
    }

    public static b a(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.g.c c2 = com.bytedance.sdk.openadsdk.core.g.c.b(jSONObject);
        if (c2 == null) {
            return null;
        }
        long l2 = jSONObject.optLong("offset", -1L);
        long l3 = jSONObject.optLong("duration", -1L);
        b b2 = new b(c2.a, c2.b, l2, l3, c2.c, c2.d, c2.e, c2.f, c2.g, c2.h);
        return b2;
    }

    @Override
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = super.a();
        if (jSONObject != null) {
            jSONObject.put("offset", this.j);
            jSONObject.put("duration", this.k);
        }
        return jSONObject;
    }
}

