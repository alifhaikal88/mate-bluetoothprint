/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.l;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public interface d {
    public static final b<JSONObject> a = new b<JSONObject>(){

        public JSONObject a(String string2) {
            try {
                JSONObject jSONObject = new JSONObject(string2);
                return jSONObject;
            }
            catch (Exception exception) {
                l.c((String)"ISettingsDataRepository", (String)"", (Throwable)exception);
                return null;
            }
        }

        @Override
        public /* synthetic */ Object b(String string2) {
            return this.a(string2);
        }
    };
    public static final b<Set<String>> b = new b<Set<String>>(){

        public Set<String> a(String string2) {
            HashSet hashSet = new HashSet();
            JSONArray jSONArray = new JSONArray(string2);
            int n2 = jSONArray.length();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    hashSet.add((Object)jSONArray.getString(i2));
                }
                catch (Exception exception) {
                    l.c((String)"ISettingsDataRepository", (String)"", (Throwable)exception);
                    break;
                }
                continue;
            }
            return hashSet;
        }

        @Override
        public /* synthetic */ Object b(String string2) {
            return this.a(string2);
        }
    };

    public void a(JSONObject var1);

    public static interface a {
        public a a(String var1);

        public a a(String var1, float var2);

        public a a(String var1, int var2);

        public a a(String var1, long var2);

        public a a(String var1, String var2);

        public a a(String var1, boolean var2);

        public void a();
    }

    public static interface b<T> {
        public T b(String var1);
    }

}

