/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.c.b;
import com.bytedance.sdk.component.adexpress.dynamic.c.c;
import com.bytedance.sdk.component.adexpress.dynamic.c.d;
import com.bytedance.sdk.component.adexpress.dynamic.c.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class e {
    private static HashMap<String, String> g;
    private JSONObject a;
    private JSONObject b;
    private com.bytedance.sdk.component.adexpress.dynamic.b.c c;
    private a d;
    private b e;
    private com.bytedance.sdk.component.adexpress.dynamic.b.d f;

    static {
        HashMap hashMap;
        g = hashMap = new HashMap();
        hashMap.put((Object)"subtitle", (Object)"description");
        g.put((Object)"source", (Object)"source|app.app_name");
        g.put((Object)"screenshot", (Object)"dynamic_creative.screenshot");
    }

    public e(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = new com.bytedance.sdk.component.adexpress.dynamic.b.c(jSONObject2);
        this.d = a.a(jSONObject3);
        this.f = com.bytedance.sdk.component.adexpress.dynamic.b.d.a(jSONObject4);
    }

    private String a() {
        com.bytedance.sdk.component.adexpress.dynamic.b.c c2 = this.c;
        if (c2 == null) {
            return "";
        }
        return String.valueOf((Object)c2.a("adx_name"));
    }

    private String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        for (String string2 : string.split("\\|")) {
            String string3;
            if (!this.c.b(string2) || TextUtils.isEmpty((CharSequence)(string3 = String.valueOf((Object)this.c.a(string2))))) continue;
            return string3;
        }
        return "";
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.e e2, int n2) {
        if (n2 != 5 && n2 != 15 && n2 != 50 && n2 != 154) {
            int n3;
            e2.a("image");
            String string = h.a("image");
            e2.e().t(string);
            e2.g().t(string);
            String string2 = h.a("image", "clickArea");
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                e2.e().o(string2);
                e2.g().o(string2);
            }
            e2.b(string);
            if (string != null && (n3 = string.lastIndexOf(".")) > 0) {
                String string3 = string.substring(0, n3);
                JSONObject jSONObject = new JSONObject();
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append(".width");
                    jSONObject.put("width", (Object)this.a(stringBuilder.toString()));
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string3);
                    stringBuilder2.append(".height");
                    jSONObject.put("height", (Object)this.a(stringBuilder2.toString()));
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
                e2.c(jSONObject.toString());
            }
            e2.e().aE();
            return;
        }
        e2.a("video");
        String string = h.a("video");
        e2.e().t(string);
        String string4 = h.a("video", "clickArea");
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            e2.e().o(string4);
            e2.g().o(string4);
        }
        e2.g().t(string);
        e2.b(string);
        e2.e().aD();
    }

    private void a(f f2) {
        if (f2 == null) {
            return;
        }
        String string = f2.B();
        if (d.b()) {
            String string2;
            String string3 = com.bytedance.sdk.component.adexpress.c.e.c(d.a());
            if ("zh".equals((Object)string3)) {
                string3 = "cn";
            }
            if (!TextUtils.isEmpty((CharSequence)string3) && f2.f() != null && !TextUtils.isEmpty((CharSequence)(string2 = f2.f().optString(string3)))) {
                string = string2;
            }
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        int n2 = string.indexOf("{{");
        int n3 = string.indexOf("}}");
        if (n2 >= 0 && n3 >= 0 && n3 >= n2) {
            String string4 = this.a(string.substring(n2 + 2, n3));
            StringBuilder stringBuilder = new StringBuilder(string.substring(0, n2));
            if (!TextUtils.isEmpty((CharSequence)string4)) {
                stringBuilder.append(string4);
            }
            stringBuilder.append(string.substring(n3 + 2));
            f2.l(stringBuilder.toString());
            return;
        }
        f2.l(string);
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        if (h2 == null) {
            return;
        }
        int n2 = com.bytedance.sdk.component.adexpress.c.e.b(d.a(), com.bytedance.sdk.component.adexpress.c.e.a(d.a()));
        float f2 = this.d.c ? this.d.a : Math.min((float)this.d.a, (float)n2);
        if (this.d.b == 0.0f) {
            h2.e(f2);
            h2.j().e().j("auto");
            h2.f(0.0f);
            return;
        }
        h2.e(f2);
        int n3 = com.bytedance.sdk.component.adexpress.c.e.b(d.a(), com.bytedance.sdk.component.adexpress.c.e.b(d.a()));
        float f3 = this.d.c ? this.d.b : Math.min((float)this.d.b, (float)n3);
        h2.f(f3);
        h2.j().e().j("fixed");
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(double d2, int n2, double d3, String string, m m2) {
        JSONObject jSONObject;
        this.c.a();
        try {
            jSONObject = new JSONObject(this.f.b);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.h h2 = this.a(c.a(this.a, jSONObject), null);
        this.a(h2);
        com.bytedance.sdk.component.adexpress.dynamic.c.d d4 = new com.bytedance.sdk.component.adexpress.dynamic.c.d(d2, n2, d3, string, m2);
        d.a a2 = new d.a();
        a2.a = this.d.a;
        a2.b = this.d.b;
        a2.c = 0.0f;
        d4.a(a2);
        d4.a(h2, 0.0f, 0.0f);
        d4.a();
        if (d4.a.d == 65536.0f) {
            return null;
        }
        return d4.a.f;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(JSONObject jSONObject) {
        String string = jSONObject.optString("type");
        String string2 = jSONObject.optString("id");
        JSONObject jSONObject2 = jSONObject.optJSONObject("values");
        h.a(string, jSONObject2);
        JSONObject jSONObject3 = h.a(string, h.a(jSONObject.optJSONArray("sceneValues")), jSONObject2);
        com.bytedance.sdk.component.adexpress.dynamic.b.h h2 = new com.bytedance.sdk.component.adexpress.dynamic.b.h();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            h2.b(String.valueOf((int)h2.hashCode()));
        } else {
            h2.b(string2);
        }
        if (jSONObject2 != null) {
            JSONObject jSONObject4;
            h2.c((float)jSONObject2.optDouble("x"));
            h2.d((float)jSONObject2.optDouble("y"));
            h2.e((float)jSONObject2.optDouble("width"));
            h2.f((float)jSONObject2.optDouble("height"));
            h2.g(jSONObject2.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.b.e e2 = new com.bytedance.sdk.component.adexpress.dynamic.b.e();
            e2.a(string);
            e2.b(jSONObject2.optString("data"));
            e2.c(jSONObject2.optString("dataExtraInfo"));
            f f2 = f.a(jSONObject2);
            e2.a(f2);
            f f3 = f.a(jSONObject3);
            if (f3 == null) {
                e2.b(f2);
            } else {
                e2.b(f3);
            }
            this.a(f2);
            this.a(f3);
            if (TextUtils.equals((CharSequence)string, (CharSequence)"video-image-budget") && (jSONObject4 = this.b) != null) {
                this.a(e2, jSONObject4.optInt("image_mode"));
            }
            String string3 = e2.b();
            f f4 = e2.e();
            if (g.containsKey((Object)string3) && !f4.S()) {
                f4.t((String)g.get((Object)string3));
            }
            String string4 = f4.S() ? e2.c() : this.a(e2.c());
            if (d.b()) {
                if (TextUtils.equals((CharSequence)string3, (CharSequence)"star") || TextUtils.equals((CharSequence)string3, (CharSequence)"text_star")) {
                    string4 = this.a("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals((CharSequence)string3, (CharSequence)"score-count") || TextUtils.equals((CharSequence)string3, (CharSequence)"score-count-type-1") || TextUtils.equals((CharSequence)string3, (CharSequence)"score-count-type-2")) {
                    string4 = this.a("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals((Object)string3) && f2.aw()) {
                    string4 = this.a("image.0.url");
                }
            }
            if (!TextUtils.isEmpty((CharSequence)this.a()) && (TextUtils.equals((CharSequence)"logo-union", (CharSequence)string) || TextUtils.equals((CharSequence)"logo", (CharSequence)string))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append("adx:");
                stringBuilder.append(this.a());
                e2.b(stringBuilder.toString());
            } else {
                e2.b(string4);
            }
            h2.a(e2);
        }
        return h2;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.b.h a(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        if (jSONObject == null) {
            return null;
        }
        String string = jSONObject.optString("type");
        if (TextUtils.equals((CharSequence)string, (CharSequence)"custom-component-vessel")) {
            int n2 = jSONObject.optInt("componentId");
            if (this.f != null) {
                b b2;
                this.e = b2 = new b();
                JSONObject jSONObject2 = b2.a(this.f.a, n2, jSONObject);
                if (jSONObject2 != null) {
                    jSONObject = jSONObject2;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.h h3 = this.a(jSONObject);
        h3.a(h2);
        JSONArray jSONArray = jSONObject.optJSONArray("children");
        if (jSONArray == null) {
            h3.a((List<com.bytedance.sdk.component.adexpress.dynamic.b.h>)null);
            return h3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONArray jSONArray2 = jSONArray.optJSONArray(i2);
            if (jSONArray2 == null) continue;
            ArrayList arrayList3 = new ArrayList();
            int n3 = TextUtils.equals((CharSequence)string, (CharSequence)"tag-group") ? h3.j().e().ac() : jSONArray2.length();
            for (int i3 = 0; i3 < n3; ++i3) {
                com.bytedance.sdk.component.adexpress.dynamic.b.h h4 = this.a(jSONArray2.optJSONObject(i3), h3);
                if (d.b() && "skip-with-time".equals((Object)h3.j().b()) && !"transparent".equals((Object)h3.u()) && !TextUtils.isEmpty((CharSequence)h3.u())) {
                    h4.c(h3.u());
                }
                arrayList.add((Object)h4);
                arrayList3.add((Object)h4);
            }
            arrayList2.add((Object)arrayList3);
        }
        if (arrayList.size() > 0) {
            h3.a((List<com.bytedance.sdk.component.adexpress.dynamic.b.h>)arrayList);
        }
        if (arrayList2.size() > 0) {
            h3.b((List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>>)arrayList2);
        }
        return h3;
    }

    static class a {
        float a;
        float b;
        boolean c;

        public static a a(JSONObject jSONObject) {
            a a2 = new a();
            if (jSONObject != null) {
                a2.a = (float)jSONObject.optDouble("width");
                a2.b = (float)jSONObject.optDouble("height");
                a2.c = jSONObject.optBoolean("isLandscape");
            }
            return a2;
        }
    }

}

