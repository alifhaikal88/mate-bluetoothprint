/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.b
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.b;
import com.bytedance.sdk.openadsdk.core.model.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private String a;
    private int b;
    private String c;
    private a d;
    private boolean e;
    private List<q> f = new ArrayList();
    private List<g> g = new ArrayList();
    private String h;
    private long i;
    private boolean j;
    private volatile boolean k = false;

    public static Map<String, q> a(a a2) {
        if (a2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (q q2 : a2.c()) {
            if (TextUtils.isEmpty((CharSequence)q2.af())) continue;
            hashMap.put((Object)q2.af(), (Object)q2);
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray;
            a a2 = new a();
            JSONObject jSONObject2 = jSONObject.optJSONObject("choose_ui_data");
            if (jSONObject2 != null) {
                a2.a(jSONObject2);
            }
            if ((jSONArray = jSONObject.optJSONArray("creatives")) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                    arrayList.add((Object)b.a((JSONObject)jSONArray.optJSONObject(i2)));
                }
                a2.a((List<q>)arrayList);
            }
            a2.a(jSONObject.optBoolean("is_choose_ad_original", false));
            return a2;
        }
        catch (Throwable throwable) {
            l.c((String)"AdInfo", (String)"fromJson: ", (Throwable)throwable);
            return null;
        }
    }

    public String a() {
        q q2 = this.e();
        if (q2 != null) {
            return q2.bc();
        }
        return "";
    }

    public void a(int n2) {
        this.b = n2;
    }

    public void a(long l2) {
        this.i = l2;
    }

    public void a(a a2) {
        this.d = a2;
        if (a2 == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.a.b.a.a(q.a.a(a2, ""));
    }

    public void a(g g2) {
        this.g.add((Object)g2);
    }

    public void a(q q2) {
        this.f.add((Object)q2);
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(List<q> list) {
        this.f = list;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a(a.a(jSONObject.optJSONObject("tpl_info")));
    }

    public void a(boolean bl) {
        this.j = bl;
    }

    public int b() {
        return this.b;
    }

    public void b(String string) {
        this.c = string;
    }

    public List<q> c() {
        return this.f;
    }

    public void c(String string) {
        this.h = string;
    }

    public boolean d() {
        List<q> list = this.f;
        return list != null && list.size() > 0;
    }

    public q e() {
        if (this.f.size() > 0) {
            return (q)this.f.get(0);
        }
        return null;
    }

    public boolean f() {
        if (this.h() != null && this.c() != null && this.c().size() > 1) {
            this.e = true;
        } else {
            this.e = false;
            this.a((a)null);
        }
        return this.e;
    }

    public boolean g() {
        return this.j;
    }

    public a h() {
        return this.d;
    }

    public boolean i() {
        return this.k;
    }

    public void j() {
        this.k = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject k() {
        try {
            List<q> list;
            JSONObject jSONObject = new JSONObject();
            a a2 = this.h();
            if (a2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = a2.b();
                if (jSONObject3 != null) {
                    jSONObject2.put("tpl_info", (Object)jSONObject3);
                    jSONObject.put("choose_ui_data", (Object)jSONObject2);
                }
            }
            if ((list = this.f) != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < this.f.size(); ++i2) {
                    jSONArray.put((Object)((q)this.f.get(i2)).ao());
                }
                jSONObject.put("creatives", (Object)jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.j);
            return jSONObject;
        }
        catch (Throwable throwable) {
            l.c((String)"AdInfo", (String)"toJsonObj: ", (Throwable)throwable);
            return null;
        }
    }

    public static class a
    extends q.a {
        private int a;

        public static a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a a2 = new a();
            a2.b(jSONObject.optString("id"));
            a2.c(jSONObject.optString("md5"));
            a2.d(jSONObject.optString("url"));
            a2.e(jSONObject.optString("data"));
            a2.f(jSONObject.optString("diff_data"));
            a2.a(jSONObject.optString("version"));
            a2.g(jSONObject.optString("dynamic_creative"));
            a2.a(jSONObject.optInt("count_down_time"));
            if (a.a(a2)) {
                return a2;
            }
            return null;
        }

        private static boolean a(a a2) {
            if (a2 == null) {
                return false;
            }
            if (TextUtils.isEmpty((CharSequence)a2.e())) {
                return false;
            }
            return true ^ TextUtils.isEmpty((CharSequence)a2.g());
        }

        public int a() {
            return this.a;
        }

        public void a(int n2) {
            this.a = n2;
        }

        public JSONObject b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", (Object)this.e());
                jSONObject.put("md5", (Object)this.f());
                jSONObject.put("url", (Object)this.g());
                jSONObject.put("data", (Object)this.h());
                jSONObject.put("diff_data", (Object)this.i());
                jSONObject.put("version", (Object)this.d());
                jSONObject.put("dynamic_creative", (Object)this.j());
                jSONObject.put("count_down_time", this.a());
                return jSONObject;
            }
            catch (Throwable throwable) {
                return null;
            }
        }
    }

}

