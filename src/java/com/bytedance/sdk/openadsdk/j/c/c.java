/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.j.a
 *  java.lang.Class
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.j.c;

import com.bytedance.sdk.openadsdk.j.a;

class c
implements com.bytedance.sdk.openadsdk.j.c.a {
    private static volatile c a;

    private c() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c b() {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    @Override
    public void a() {
    }

    @Override
    public void a(a a2) {
    }

    @Override
    public void a(a a2, boolean bl) {
    }
}

