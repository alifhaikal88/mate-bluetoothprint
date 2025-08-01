/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentLinkedQueue
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class c {
    private static ConcurrentLinkedQueue<c> a = new ConcurrentLinkedQueue();

    static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<c> concurrentLinkedQueue = a;
        if (concurrentLinkedQueue != null) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            a a2 = new a(jSONObject, crashType);
            while (!a.isEmpty()) {
                c c2 = (c)a.poll();
                if (c2 == null) continue;
                c2.a(crashType, a2);
            }
            a = null;
        }
    }

    public abstract void a(CrashType var1, a var2);

    public static class a {
        private JSONObject a;
        private JSONObject b;
        private CrashType c;

        a(JSONObject jSONObject, CrashType crashType) {
            this.c = crashType;
            this.a = crashType == CrashType.LAUNCH ? ((JSONArray)jSONObject.opt("data")).optJSONObject(0) : jSONObject;
            this.b = jSONObject.optJSONObject("header");
        }

        public String a() {
            return this.a.optString("crash_thread_name", null);
        }

        public long b() {
            return this.a.optInt("app_start_time", -1);
        }

        public String c() {
            int n2 = 1.a[this.c.ordinal()];
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return null;
                    }
                    return this.a.optString("data", null);
                }
                return this.a.optString("stack", null);
            }
            return this.a.optString("data", null);
        }
    }

}

