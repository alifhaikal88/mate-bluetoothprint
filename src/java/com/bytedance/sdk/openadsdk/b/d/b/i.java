/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.d.b;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.d.b.c;
import org.json.JSONObject;

public class i
implements c {
    private final String a;
    private final long b;

    public i(String string, long l2) {
        this.a = string;
        this.b = l2;
    }

    @Override
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", (Object)this.a);
            jSONObject.put("preload_size", this.b);
            return;
        }
        catch (Throwable throwable) {
            l.e("LoadVideoCancelModel", throwable.getMessage());
            return;
        }
    }
}

