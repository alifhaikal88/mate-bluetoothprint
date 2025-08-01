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

public class h
implements c {
    private long a;
    private long b;
    private int c;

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
            jSONObject.put("video_start_duration", this.a);
            jSONObject.put("video_cache_size", this.b);
            jSONObject.put("is_auto_play", this.c);
            return;
        }
        catch (Throwable throwable) {
            l.e("FeedPlayModel", throwable.getMessage());
            return;
        }
    }

    public void b(long l2) {
        this.b = l2;
    }
}

