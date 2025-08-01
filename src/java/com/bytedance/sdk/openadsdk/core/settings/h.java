/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class h {
    public static final h a = new h("");
    private final HashMap<String, a> b;

    public h(String string) {
        block6 : {
            JSONArray jSONArray;
            int n2;
            this.b = new HashMap();
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            try {
                jSONArray = new JSONArray(string);
                n2 = 0;
            }
            catch (JSONException jSONException) {
                l.e((String)"MediationInitConfigs", (String)jSONException.getMessage());
            }
            do {
                block7 : {
                    if (n2 >= jSONArray.length()) break block6;
                    JSONObject jSONObject = jSONArray.optJSONObject(n2);
                    if (jSONObject == null) break block7;
                    a a2 = new a(jSONObject);
                    this.b.put((Object)a2.a, (Object)a2);
                }
                ++n2;
            } while (true);
        }
    }

    public static class a {
        public final String a;
        public String b;
        public int c;
        public int d;
        public String e;

        public a(JSONObject jSONObject) {
            this.a = jSONObject.optString("name");
            this.b = jSONObject.optString("app_id");
            this.c = jSONObject.optInt("init_thread", 2);
            this.d = jSONObject.optInt("request_after_init", 2);
            this.e = jSONObject.optString("class_name");
        }
    }

}

