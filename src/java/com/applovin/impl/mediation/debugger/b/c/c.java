/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.b.c;

import android.content.Context;
import com.applovin.impl.sdk.utils.h;

public class c {
    private final String a;
    private final String b;
    private final boolean c;

    c(String string2, String string3, Context context) {
        this.a = string2.replace((CharSequence)"android.permission.", (CharSequence)"");
        this.b = string3;
        this.c = h.a(string2, context);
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

