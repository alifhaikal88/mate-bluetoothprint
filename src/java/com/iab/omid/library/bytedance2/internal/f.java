/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 */
package com.iab.omid.library.bytedance2.internal;

import android.content.Context;

public class f {
    private static f b = new f();
    private Context a;

    private f() {
    }

    public static f b() {
        return b;
    }

    public Context a() {
        return this.a;
    }

    public void a(Context context) {
        Context context2 = context != null ? context.getApplicationContext() : null;
        this.a = context2;
    }
}

