/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a.a.b;

public class a
extends b {
    private static volatile a a;

    private a(Context context) {
        super(context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a(Context context) {
        if (a != null) return a;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) return a;
            a = new a(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }
}

