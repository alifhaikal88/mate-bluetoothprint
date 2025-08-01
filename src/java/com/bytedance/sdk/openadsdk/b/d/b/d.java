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

public class d
implements c {
    public long a;
    public long b;
    public int c;
    public int d = 0;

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
            jSONObject.put("total_duration", this.a);
            jSONObject.put("buffers_time", this.b);
            jSONObject.put("break_reason", this.c);
            jSONObject.put("video_backup", this.d);
            return;
        }
        catch (Throwable throwable) {
            l.e("FeedBreakModel", throwable.getMessage());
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

