/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.b.c$b
 *  com.bytedance.sdk.openadsdk.core.g.c.a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$b
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g;

import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    protected int a;
    protected int b;
    protected a$a c;
    protected a$b d;
    protected String e;
    protected List<com.bytedance.sdk.openadsdk.core.g.b.c> f = new ArrayList();
    protected List<com.bytedance.sdk.openadsdk.core.g.b.c> g = new ArrayList();
    protected String h;
    protected String i;
    private String j;
    private final AtomicBoolean k = new AtomicBoolean(false);
    private q l;

    public c(int n2, int n3, a$a a2, a$b b2, String string, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, List<com.bytedance.sdk.openadsdk.core.g.b.c> list2, String string2) {
        this.a = n2;
        this.b = n3;
        this.c = a2;
        this.d = b2;
        this.e = string;
        this.f = list;
        this.g = list2;
        this.h = string2;
        this.i = "endcard_click";
    }

    public static float a(int n2, int n3, int n4, int n5, a$b b2, a$a a2) {
        if (n3 != 0 && n5 != 0) {
            float f2 = n2;
            float f3 = f2 / (float)n3;
            float f4 = n4;
            float f5 = Math.abs((float)(f3 - f4 / (float)n5)) + Math.abs((float)((f2 - f4) / f2));
            return c.a(b2, a2) / (f5 + 1.0f);
        }
        return 0.0f;
    }

    private static float a(a$b b2, a$a a2) {
        int n2 = 1.a[b2.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return 0.0f;
                }
                return 1.0f;
            }
            return 1.2f;
        }
        if (a$a.c.equals((Object)a2)) {
            return 1.0f;
        }
        if (a$a.b.equals((Object)a2)) {
            return 0.8f;
        }
        return 0.0f;
    }

    public static c b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int n2 = jSONObject.optInt("width");
        int n3 = jSONObject.optInt("height");
        String string = jSONObject.optString("creativeType", a$a.a.toString());
        String string2 = jSONObject.optString("resourceType", a$b.a.toString());
        String string3 = jSONObject.optString("contentUrl");
        String string4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        int n4 = 0;
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            arrayList.add((Object)new c.a(jSONArray.optString(i2)).a());
        }
        ArrayList arrayList2 = new ArrayList();
        while (n4 < jSONArray2.length()) {
            arrayList2.add((Object)new c.a(jSONArray2.optString(n4)).a());
            ++n4;
        }
        c c2 = new c(n2, n3, a$a.valueOf((String)string), a$b.valueOf((String)string2), string3, (List<com.bytedance.sdk.openadsdk.core.g.b.c>)arrayList, (List<com.bytedance.sdk.openadsdk.core.g.b.c>)arrayList2, string4);
        return c2;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.a);
        jSONObject.put("height", this.b);
        jSONObject.put("creativeType", (Object)this.c.toString());
        jSONObject.put("resourceType", (Object)this.d.toString());
        jSONObject.put("contentUrl", (Object)this.e);
        jSONObject.put("clickThroughUri", (Object)this.h);
        jSONObject.put("clickTrackers", (Object)com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f));
        jSONObject.put("creativeViewTrackers", (Object)com.bytedance.sdk.openadsdk.core.g.b.c.a(this.g));
        return jSONObject;
    }

    public void a(long l2) {
        com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f, null, (long)l2, (String)this.j, (c.b)new c.b(this.i, this.l));
    }

    public void a(q q2) {
        this.l = q2;
    }

    public void a(String string) {
        this.j = string;
    }

    public int b() {
        return this.a;
    }

    public void b(long l2) {
        if (this.k.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.g.b.c.b(this.g, null, (long)l2, (String)this.j);
        }
    }

    public int c() {
        return this.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String d() {
        int n2 = 1.a[this.d.ordinal()];
        if (n2 != 1) {
            if (n2 == 2) return this.e;
            if (n2 != 3) return null;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
            stringBuilder.append(this.a);
            stringBuilder.append("\" height=\"");
            stringBuilder.append(this.b);
            stringBuilder.append("\" src=\"");
            stringBuilder.append(this.e);
            stringBuilder.append("\"></iframe>");
            return stringBuilder.toString();
        }
        if (this.c == a$a.b) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<html><head></head><body style=\"margin:0;padding:0\"><img src=\"");
            stringBuilder.append(this.e);
            stringBuilder.append("\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>");
            return stringBuilder.toString();
        }
        if (this.c != a$a.c) return null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<script src=\"");
        stringBuilder.append(this.e);
        stringBuilder.append("\"></script>");
        return stringBuilder.toString();
    }

    public String e() {
        if (this.d == a$b.b && this.c == a$a.b) {
            return this.e;
        }
        return null;
    }

    public String f() {
        return this.e;
    }

}

