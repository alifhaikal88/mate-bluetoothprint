/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.a;

import android.text.TextUtils;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class p {
    private final Map<String, Object> a = new ConcurrentHashMap();

    private p() {
    }

    public static p a() {
        return new p();
    }

    public p a(String string2, Object object) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (object == null) {
                return this;
            }
            this.a.put((Object)string2, object);
        }
        return this;
    }

    public String b() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : this.a.entrySet()) {
                jSONObject.put((String)entry.getKey(), entry.getValue());
            }
            String string2 = jSONObject.toString();
            return string2;
        }
        catch (JSONException jSONException) {
            return "";
        }
    }
}

