/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import com.bytedance.sdk.component.adexpress.b;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class h {
    public static String a(String string) {
        JSONObject jSONObject = b.ai(string);
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject("values");
        if (jSONObject2 == null) {
            return null;
        }
        return jSONObject2.optString("data");
    }

    public static String a(String string, String string2) {
        JSONObject jSONObject = b.ai(string);
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject("values");
        if (jSONObject2 == null) {
            return null;
        }
        return jSONObject2.optString(string2);
    }

    public static JSONObject a(String string, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = b.ai(string);
        if (jSONObject3 == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return h.a(jSONObject2, jSONObject3.optJSONObject("themeValues"), jSONObject);
    }

    public static JSONObject a(JSONArray jSONArray) {
        if (jSONArray != null) {
            if (jSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = jSONArray.optJSONObject(0);
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optJSONObject("values");
        }
        return null;
    }

    public static /* varargs */ JSONObject a(JSONObject ... arrjSONObject) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : arrjSONObject) {
            if (jSONObject2 == null) continue;
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                try {
                    jSONObject.put(string, jSONObject2.opt(string));
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    public static void a(String string, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = b.ai(string);
        if (jSONObject3 == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if ((jSONObject2 = jSONObject3.optJSONObject("values")) == null) {
            return;
        }
        h.a(jSONObject2, jSONObject);
    }

    private static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            if (jSONObject2.has(string)) continue;
            try {
                jSONObject2.put(string, jSONObject.opt(string));
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
    }

    public static String b(String string) {
        if (string.indexOf(46) < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(".png");
            string = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }
}

