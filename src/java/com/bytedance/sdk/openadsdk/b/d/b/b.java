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

public class b
implements c {
    private long a;
    private long b;
    private int c;
    private int d;

    public void a(int n2) {
        this.c = n2;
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
            jSONObject.put("vbtt_skip_type", this.c);
            jSONObject.put("skip_reason", this.d);
            return;
        }
        catch (Throwable throwable) {
            l.e("EndcardSkipModel", throwable.getMessage());
            return;
        }
    }

    public void b(int n2) {
        this.d = n2;
    }

    public void b(long l2) {
        this.b = l2;
    }
}

