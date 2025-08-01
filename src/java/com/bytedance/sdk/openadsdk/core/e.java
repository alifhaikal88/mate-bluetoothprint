/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.f;

public class e
extends f {
    private static volatile e a;

    private e(Context context) {
        super(context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a(Context context) {
        if (a != null) return a;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a != null) return a;
            a = new e(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }
}

