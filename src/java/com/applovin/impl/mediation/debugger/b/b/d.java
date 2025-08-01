/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.b.b;

import android.content.Context;
import com.applovin.impl.sdk.utils.g;

public class d {
    private final String a;
    private final String b;
    private final boolean c;

    d(String string, String string2, Context context) {
        this.a = string.replace((CharSequence)"android.permission.", (CharSequence)"");
        this.b = string2;
        this.c = g.a(string, context);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }
}

