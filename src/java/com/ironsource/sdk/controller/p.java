/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.o;
import org.json.JSONObject;

public final class p {
    private A.d$a a;

    public p(A.d$a d$a2) {
        this.a = d$a2;
    }

    public final void a(o o2, JSONObject jSONObject) {
        this.a.a(true, o2.c, jSONObject);
    }

    public final void b(o o2, JSONObject jSONObject) {
        this.a.a(false, o2.d, jSONObject);
    }
}

