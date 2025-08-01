/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.multipro.b;

import org.json.JSONObject;

public class a {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public long f;
    public long g;

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a a2 = new a();
        a2.b(jSONObject.optBoolean("isCompleted"));
        a2.c(jSONObject.optBoolean("isFromVideoDetailPage"));
        a2.d(jSONObject.optBoolean("isFromDetailPage"));
        a2.a(jSONObject.optLong("duration"));
        a2.b(jSONObject.optLong("totalPlayDuration"));
        a2.c(jSONObject.optLong("currentPlayPosition"));
        a2.a(jSONObject.optBoolean("isAutoPlay"));
        return a2;
    }

    public a a(long l2) {
        this.e = l2;
        return this;
    }

    public a a(boolean bl) {
        this.d = bl;
        return this;
    }

    public JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.a);
            jSONObject.put("isFromVideoDetailPage", this.b);
            jSONObject.put("isFromDetailPage", this.c);
            jSONObject.put("duration", this.e);
            jSONObject.put("totalPlayDuration", this.f);
            jSONObject.put("currentPlayPosition", this.g);
            jSONObject.put("isAutoPlay", this.d);
        }
        catch (Exception exception) {}
        return jSONObject;
    }

    public a b(long l2) {
        this.f = l2;
        return this;
    }

    public a b(boolean bl) {
        this.a = bl;
        return this;
    }

    public a c(long l2) {
        this.g = l2;
        return this;
    }

    public a c(boolean bl) {
        this.b = bl;
        return this;
    }

    public a d(boolean bl) {
        this.c = bl;
        return this;
    }

    public static interface a {
        public a g();
    }

}

