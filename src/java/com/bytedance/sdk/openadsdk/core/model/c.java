/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.l;
import org.json.JSONObject;

public class c {
    private String a = "";
    private String b = "";
    private String c = "";
    private double d = -1.0;
    private int e = -1;
    private int f;

    public String a() {
        return this.a;
    }

    public void a(double d2) {
        if (!(d2 < 1.0) && !(d2 > 5.0)) {
            this.d = d2;
            return;
        }
        this.d = -1.0;
    }

    public void a(int n2) {
        if (n2 <= 0) {
            this.e = -1;
            return;
        }
        this.e = n2;
    }

    public void a(String string) {
        this.a = string;
    }

    public String b() {
        return this.b;
    }

    public void b(int n2) {
        this.f = n2;
    }

    public void b(String string) {
        this.b = string;
    }

    public String c() {
        return this.c;
    }

    public void c(String string) {
        this.c = string;
    }

    public double d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", (Object)this.b());
            jSONObject.put("app_size", this.f());
            jSONObject.put("comment_num", this.e());
            jSONObject.put("download_url", (Object)this.a());
            jSONObject.put("package_name", (Object)this.c());
            jSONObject.put("score", this.d());
            return jSONObject;
        }
        catch (Exception exception) {
            l.d((String)exception.toString());
            return jSONObject;
        }
    }
}

