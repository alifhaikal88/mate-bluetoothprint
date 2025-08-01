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

public class j
implements c {
    private String a;
    private long b;
    private long c;
    private int d;
    private String e;
    private String f;

    public void a(int n2) {
        this.d = n2;
    }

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
            jSONObject.put("error_code", this.d);
            jSONObject.put("error_message", (Object)this.e);
            jSONObject.put("error_message_server", (Object)this.f);
            return;
        }
        catch (Throwable throwable) {
            l.e("LoadVideoErrorModel", throwable.getMessage());
            return;
        }
    }

    public void b(long l2) {
        this.c = l2;
    }

    public void b(String string) {
        this.e = string;
    }

    public void c(String string) {
        this.f = string;
    }
}

