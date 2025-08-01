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

import com.bytedance.sdk.openadsdk.b.d.b.c;
import org.json.JSONObject;

public class l
implements c {
    private String a;
    private long b;
    private long c;
    private long d;

    public void a(long l2) {
        this.b = l2;
    }

    public void a(String string) {
        this.a = string;
    }

    @Override
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", (Object)this.a);
            jSONObject.put("preload_size", this.b);
            jSONObject.put("load_time", this.c);
            jSONObject.put("local_cache", this.d);
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.e("LoadVideoSuccessModel", throwable.getMessage());
            return;
        }
    }

    public void b(long l2) {
        this.c = l2;
    }

    public void c(long l2) {
        this.d = l2;
    }
}

