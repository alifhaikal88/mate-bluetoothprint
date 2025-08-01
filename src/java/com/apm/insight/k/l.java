/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import org.json.JSONObject;

public class l {
    private final int a;
    private String b;
    private JSONObject c;
    private byte[] d;

    public l(int n2) {
        this.a = n2;
    }

    public l(int n2, String string) {
        this.a = n2;
        this.b = string;
    }

    public l(int n2, Throwable throwable) {
        this.a = n2;
        if (throwable != null) {
            this.b = throwable.getMessage();
        }
    }

    public l(int n2, JSONObject jSONObject) {
        this.a = n2;
        this.c = jSONObject;
    }

    public l(int n2, byte[] arrby) {
        this.a = n2;
        this.d = arrby;
    }

    public boolean a() {
        return this.a != 207;
    }

    public byte[] b() {
        return this.d;
    }
}

