/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.environment.c;

import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private int a = -1;
    private long b = -1L;
    private JSONObject c;

    public a(int n2, long l2, JSONObject jSONObject) {
        this.a = n2;
        this.b = l2;
        this.c = jSONObject;
    }

    public a(int n2, JSONObject jSONObject) {
        this.a = n2;
        this.b = System.currentTimeMillis();
        if (jSONObject == null) {
            this.c = new JSONObject();
            return;
        }
        this.c = jSONObject;
    }

    public int a() {
        return this.a;
    }

    public void a(int n2) {
        this.a = n2;
    }

    public void a(String string, Object object) {
        try {
            this.c.put(string, object);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    public long b() {
        return this.b;
    }

    public String c() {
        return this.c.toString();
    }

    public JSONObject d() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{\"eventId\":");
        stringBuilder.append(this.a());
        stringBuilder.append(",\"timestamp\":");
        stringBuilder.append(this.b());
        stringBuilder.append(",");
        stringBuilder.append(this.c().substring(1));
        stringBuilder.append("}");
        return stringBuilder.toString().replace((CharSequence)",", (CharSequence)"\n");
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        private static final /* synthetic */ a[] f;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a = a5 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = a6 = new a();
            e = a3 = new a();
            f = new a[]{a5, a2, a4, a6, a3};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])f.clone();
        }
    }

}

