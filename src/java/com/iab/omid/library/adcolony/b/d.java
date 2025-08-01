/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 */
package com.iab.omid.library.adcolony.b;

import android.content.Context;

public class d {
    private static d a = new d();
    private Context b;

    private d() {
    }

    public static d a() {
        return a;
    }

    public void a(Context context) {
        Context context2 = context != null ? context.getApplicationContext() : null;
        this.b = context2;
    }

    public Context b() {
        return this.b;
    }
}

