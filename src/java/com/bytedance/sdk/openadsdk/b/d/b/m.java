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

public class m
implements c {
    public long a;
    public int b;
    public long c;

    public void a(int n2) {
        this.b = n2;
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
            jSONObject.put("buffers_count", this.b);
            jSONObject.put("total_duration", this.c);
            return;
        }
        catch (Throwable throwable) {
            l.e("PlayBufferModel", throwable.getMessage());
            return;
        }
    }

    public void b(long l2) {
        this.c = l2;
    }
}

