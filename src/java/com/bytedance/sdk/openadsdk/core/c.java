/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.multipro.d.d
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.multipro.d.d;

public class c {
    private static volatile c a;

    private c() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a(Context context) {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c();
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    public void a(String string, int n2) {
        d.a((String)"ttopenadsdk", (String)string, (Integer)n2);
    }

    public void a(String string, long l2) {
        d.a((String)"ttopenadsdk", (String)string, (Long)l2);
    }

    public void a(String string, String string2) {
        d.a((String)"ttopenadsdk", (String)string, (String)string2);
    }

    public int b(String string, int n2) {
        return d.a((String)"ttopenadsdk", (String)string, (int)n2);
    }

    public Long b(String string, long l2) {
        return d.a((String)"ttopenadsdk", (String)string, (long)l2);
    }

    public String b(String string, String string2) {
        return d.b((String)"ttopenadsdk", (String)string, (String)string2);
    }
}

