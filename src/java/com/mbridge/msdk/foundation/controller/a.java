/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.b.d
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.controller;

import com.mbridge.msdk.foundation.b.d;
import java.util.HashMap;
import org.json.JSONArray;

public final class a {
    public volatile boolean a = false;
    private HashMap<String, d> b = new HashMap();

    private a() {
    }

    public static a a() {
        return a.a;
    }

    public final d a(String string, JSONArray jSONArray) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        if (!this.b.containsKey((Object)string)) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            if (this.b.containsKey((Object)string)) {
                return (d)this.b.get((Object)string);
            }
            d d2 = new d(string, jSONArray);
            this.b.put((Object)string, (Object)d2);
            return d2;
        }
        return (d)this.b.get((Object)string);
    }

    static final class a {
        static a a = new a();
    }

}

