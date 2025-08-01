/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.concurrent.atomic.AtomicLong
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

public class b {
    public AtomicInteger a = new AtomicInteger(0);
    public AtomicInteger b = new AtomicInteger(0);
    public AtomicLong c = new AtomicLong(0L);
    public int d;
    public AtomicInteger e = new AtomicInteger(0);
    public Map<Integer, Integer> f = new HashMap();
    public AtomicBoolean g = new AtomicBoolean(false);

    public b(int n2) {
        this.d = n2;
    }

    JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.a.get());
            jSONObject.put("fail", this.b.get());
            jSONObject.put("type", this.d);
            jSONObject.put("duration", this.c.get() / (long)this.a.get());
            JSONObject jSONObject2 = new JSONObject();
            if (this.f.size() > 0) {
                for (Map.Entry entry : this.f.entrySet()) {
                    jSONObject2.put(String.valueOf((Object)entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", (Object)jSONObject2);
            return jSONObject;
        }
        catch (Exception exception) {
            return null;
        }
    }

    JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.a.get());
            jSONObject.put("fail", this.b.get());
            jSONObject.put("type", this.d);
            jSONObject.put("time", this.e.get());
            return jSONObject;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

