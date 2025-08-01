/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.d.a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.e.a.d.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.d.a.b;
import org.json.JSONException;
import org.json.JSONObject;

public class a
implements com.bytedance.sdk.component.e.a.d.a {
    protected JSONObject a;
    private b b;
    private byte c;
    private byte d;
    private long e;
    private long f;
    private long g;
    private String h;
    private String i;
    private byte j;
    private String k;

    private a() {
    }

    public a(String string, b b2) {
        this.i = string;
        this.b = b2;
    }

    public a(String string, JSONObject jSONObject) {
        this.i = string;
        this.a = jSONObject;
    }

    public static com.bytedance.sdk.component.e.a.d.a c(String string) {
        try {
            JSONObject jSONObject = new JSONObject(string);
            int n2 = jSONObject.optInt("type");
            int n3 = jSONObject.optInt("priority");
            a a2 = new a();
            a2.a((byte)n2);
            a2.b((byte)n3);
            a2.a(jSONObject.optJSONObject("event"));
            a2.a(jSONObject.optString("localId"));
            a2.b(jSONObject.optString("genTime"));
            return a2;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return null;
        }
    }

    public b a() {
        return this.b;
    }

    public void a(byte by) {
        this.c = by;
    }

    public void a(long l2) {
        this.e = l2;
    }

    public void a(String string) {
        this.i = string;
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public byte b() {
        return this.j;
    }

    public void b(byte by) {
        this.d = by;
    }

    public void b(long l2) {
        this.f = l2;
    }

    public void b(String string) {
        this.h = string;
    }

    public String c() {
        return this.i;
    }

    public void c(byte by) {
        this.j = by;
    }

    public void c(long l2) {
        this.g = l2;
    }

    public byte d() {
        return this.c;
    }

    public byte e() {
        return this.d;
    }

    public String f() {
        if (!TextUtils.isEmpty((CharSequence)this.i)) {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", (Object)this.i);
                jSONObject.put("event", (Object)this.g());
                jSONObject.put("genTime", (Object)this.k());
                jSONObject.put("priority", (int)this.d);
                jSONObject.put("type", (int)this.c);
            }
            catch (Throwable throwable) {}
            return jSONObject.toString();
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public JSONObject g() {
        a a2 = this;
        synchronized (a2) {
            if (this.a != null) return this.a;
            b b2 = this.b;
            if (b2 == null) return this.a;
            this.a = b2.a(this.j());
            return this.a;
        }
    }

    public long h() {
        return this.e;
    }

    public long i() {
        return this.f;
    }

    public String j() {
        return this.k;
    }

    public String k() {
        return this.h;
    }
}

