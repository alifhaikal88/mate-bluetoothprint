/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.e;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.openadsdk.core.x;
import org.json.JSONObject;

public class f
extends e<JSONObject, JSONObject> {
    private final x a;

    public f(x x2) {
        this.a = x2;
    }

    public static void a(r r2, x x2) {
        r2.a("overlayRenderFinish", new f(x2));
    }

    @Override
    public JSONObject a(JSONObject jSONObject, com.bytedance.sdk.component.a.f f2) throws Exception {
        this.a.n();
        return null;
    }
}

