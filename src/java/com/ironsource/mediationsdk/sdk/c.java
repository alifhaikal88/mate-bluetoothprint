/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.sdk;

import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class c {
    private static c a;
    private JSONObject b = new JSONObject();

    private c() {
    }

    public static c a() {
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a == null) {
                a = new c();
            }
            c c2 = a;
            // ** MonitorExit[var2] (shouldn't be in output)
            return c2;
        }
    }

    public final String a(String string2) {
        c c2 = this;
        synchronized (c2) {
            String string3 = this.b.optString(string2);
            return string3;
        }
    }

    public final void a(String string2, Object object) {
        c c2 = this;
        synchronized (c2) {
            try {
                this.b.put(string2, object);
                return;
            }
            catch (Exception exception) {
                return;
            }
            finally {
            }
        }
    }

    public final void a(Map<String, Object> map) {
        c c2 = this;
        synchronized (c2) {
            if (map != null) {
                for (String string2 : map.keySet()) {
                    this.a(string2, map.get((Object)string2));
                }
            }
            return;
        }
    }

    public final JSONObject b() {
        c c2 = this;
        synchronized (c2) {
            JSONObject jSONObject = this.b;
            return jSONObject;
        }
    }
}

