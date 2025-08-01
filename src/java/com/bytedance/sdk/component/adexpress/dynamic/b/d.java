/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public List<a> a;
    public String b;
    public String c;
    public String d;

    public static d a(JSONObject jSONObject) {
        ArrayList arrayList;
        d d2;
        block6 : {
            int n2;
            JSONArray jSONArray;
            if (jSONObject == null) {
                return null;
            }
            d2 = new d();
            String string = jSONObject.optString("custom_components");
            arrayList = new ArrayList();
            try {
                jSONArray = new JSONArray(string);
                n2 = 0;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
            do {
                block7 : {
                    if (n2 >= jSONArray.length()) break block6;
                    JSONObject jSONObject2 = jSONArray.optJSONObject(n2);
                    if (jSONObject2 == null) break block7;
                    a a2 = new a();
                    a2.a = jSONObject2.optInt("id");
                    a2.b = new JSONObject(jSONObject2.optString("componentLayout"));
                    arrayList.add((Object)a2);
                }
                ++n2;
            } while (true);
        }
        d2.a = arrayList;
        d2.b = jSONObject.optString("diff_data");
        d2.c = jSONObject.optString("style_diff");
        d2.d = jSONObject.optString("tag_diff");
        return d2;
    }

    public static class a {
        public int a;
        public JSONObject b;
    }

}

