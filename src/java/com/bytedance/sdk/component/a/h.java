/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Type
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.a;

import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.l;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class h {
    private l a;

    private h(l l2) {
        this.a = l2;
    }

    static h a(l l2) {
        return new h(l2);
    }

    private static void a(String string2) {
        if (!string2.startsWith("{") || !string2.endsWith("}")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Param is not allowed to be List or JSONArray, rawString:\n ");
            stringBuilder.append(string2);
            i.a((RuntimeException)new IllegalArgumentException(stringBuilder.toString()));
        }
    }

    <T> T a(String string2, Type type) throws JSONException {
        h.a(string2);
        if (!(type.equals(JSONObject.class) || type instanceof Class && JSONObject.class.isAssignableFrom((Class)type))) {
            return this.a.a(string2, type);
        }
        return (T)new JSONObject(string2);
    }

    <T> String a(T t2) {
        if (t2 == null) {
            return "{}";
        }
        String string2 = !(t2 instanceof JSONObject) && !(t2 instanceof JSONArray) ? this.a.a(t2) : t2.toString();
        h.a(string2);
        return string2;
    }
}

