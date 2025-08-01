/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private HashMap<String, Object> a = new HashMap();
    private JSONObject b;

    public c(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public Object a(String string) {
        if (this.a.containsKey((Object)string)) {
            return this.a.get((Object)string);
        }
        return null;
    }

    public void a() {
        Iterator iterator = this.b.keys();
        block4 : while (iterator.hasNext()) {
            String string = (String)iterator.next();
            Object object = this.b.opt(string);
            if (TextUtils.equals((CharSequence)"image", (CharSequence)string)) {
                JSONArray jSONArray;
                boolean bl = object instanceof JSONArray;
                if (!bl) continue;
                for (int i2 = 0; i2 < (jSONArray = (JSONArray)object).length(); ++i2) {
                    JSONObject jSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObject == null) continue;
                    Iterator iterator2 = jSONObject.keys();
                    while (iterator2.hasNext()) {
                        String string2 = (String)iterator2.next();
                        Object object2 = jSONObject.opt(string2);
                        HashMap<String, Object> hashMap = this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string);
                        stringBuilder.append(".");
                        stringBuilder.append(i2);
                        stringBuilder.append(".");
                        stringBuilder.append(string2);
                        hashMap.put((Object)stringBuilder.toString(), object2);
                    }
                }
                continue;
            }
            if (TextUtils.equals((CharSequence)"dynamic_creative", (CharSequence)string)) {
                String string3;
                int n2;
                Object object3;
                if (!(object instanceof String)) continue;
                JSONObject jSONObject = new JSONObject((String)object);
                Iterator iterator3 = jSONObject.keys();
                block7 : while (iterator3.hasNext()) {
                    string3 = (String)iterator3.next();
                    object3 = jSONObject.opt(string3);
                    if (!(object3 instanceof JSONArray) || TextUtils.equals((CharSequence)string3, (CharSequence)"short_phrase") || TextUtils.equals((CharSequence)string3, (CharSequence)"long_phrase")) break block13;
                    n2 = 0;
                }
                continue;
                {
                    block13 : {
                        do {
                            if (n2 >= ((JSONArray)object3).length()) continue block7;
                            HashMap<String, Object> hashMap = this.a;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(string);
                            stringBuilder.append(".");
                            stringBuilder.append(string3);
                            stringBuilder.append(".");
                            stringBuilder.append(n2);
                            hashMap.put((Object)stringBuilder.toString(), ((JSONArray)object3).opt(n2));
                            ++n2;
                        } while (true);
                    }
                    try {
                        HashMap<String, Object> hashMap = this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string);
                        stringBuilder.append(".");
                        stringBuilder.append(string3);
                        hashMap.put((Object)stringBuilder.toString(), object3);
                        continue;
                    }
                    catch (JSONException jSONException) {
                        jSONException.printStackTrace();
                        continue block4;
                        break;
                    }
                }
            }
            if (object instanceof JSONObject) {
                if (object == null) continue;
                JSONObject jSONObject = (JSONObject)object;
                Iterator iterator4 = jSONObject.keys();
                while (iterator4.hasNext()) {
                    String string4 = (String)iterator4.next();
                    Object object4 = jSONObject.opt(string4);
                    HashMap<String, Object> hashMap = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append(".");
                    stringBuilder.append(string4);
                    hashMap.put((Object)stringBuilder.toString(), object4);
                }
                continue;
            }
            this.a.put((Object)string, object);
            if (!(object instanceof String)) continue;
            this.a.put((Object)string, object);
        }
    }

    public boolean b(String string) {
        return this.a.containsKey((Object)string);
    }
}

