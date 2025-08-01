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

import com.bykv.vk.openvk.component.video.api.c.a;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.d.b.c;
import org.json.JSONObject;

public class n
implements c {
    private long a;
    private long b;
    private final int c;
    private final int d;
    private final String e;

    public n(a a2) {
        this.c = a2.a();
        this.d = a2.b();
        this.e = a2.c();
    }

    public void a(long l2) {
        this.a = l2;
    }

    @Override
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.a);
            jSONObject.put("total_duration", this.b);
            jSONObject.put("error_code", this.c);
            jSONObject.put("extra_error_code", this.d);
            jSONObject.put("error_message", (Object)this.e);
            return;
        }
        catch (Throwable throwable) {
            l.e("PlayErrorModel", throwable.getMessage());
            return;
        }
    }

    public void b(long l2) {
        this.b = l2;
    }
}

