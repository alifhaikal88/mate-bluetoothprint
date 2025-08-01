/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.d.b;

import com.bytedance.sdk.openadsdk.b.d.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONObject;

public class a<T extends c> {
    private q a;
    private String b;
    private JSONObject c;
    private T d = null;
    private boolean e = false;

    public a(q q2, String string, JSONObject jSONObject, T t2) {
        this.a = q2;
        this.b = string;
        this.c = jSONObject;
        this.d = t2;
    }

    public q a() {
        return this.a;
    }

    public void a(boolean bl) {
        this.e = bl;
    }

    public String b() {
        return this.b;
    }

    public JSONObject c() {
        if (this.c == null) {
            this.c = new JSONObject();
        }
        return this.c;
    }

    public T d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }
}

