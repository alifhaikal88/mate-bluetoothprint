/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.g;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public JSONObject d;

    public f() {
        this.d = new JSONObject();
    }

    public f(String string2) {
        try {
            this.d = new JSONObject(string2);
            return;
        }
        catch (Exception exception) {
            this.d = new JSONObject();
            return;
        }
    }

    private Object a(Object object) {
        if (object == JSONObject.NULL) {
            return null;
        }
        if (object instanceof JSONObject) {
            return this.a((JSONObject)object);
        }
        if (object instanceof JSONArray) {
            object = this.a((JSONArray)object);
        }
        return object;
    }

    private Map<String, Object> a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            hashMap.put((Object)string2, this.a(jSONObject.get(string2)));
        }
        return hashMap;
    }

    public final int a(String string2, int n2) {
        return this.d.optInt(string2, 0);
    }

    public final List a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            arrayList.add(this.a(jSONArray.get(i2)));
        }
        return arrayList;
    }

    public final void a(String string2, String string3) {
        try {
            this.d.put(string2, (Object)string3);
        }
        catch (Exception exception) {}
    }

    public final void a(String string2, JSONObject jSONObject) {
        try {
            this.d.put(string2, (Object)jSONObject);
        }
        catch (Exception exception) {}
    }

    public final boolean a(String string2) {
        return this.d.has(string2);
    }

    public final boolean b(String string2) {
        return this.d.isNull(string2);
    }

    public final Object c(String string2) {
        try {
            Object object = this.d.get(string2);
            return object;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    public final String d(String string2) {
        try {
            String string3 = this.d.getString(string2);
            return string3;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    public final boolean e(String string2) {
        try {
            boolean bl = this.d.getBoolean(string2);
            return bl;
        }
        catch (JSONException jSONException) {
            return false;
        }
    }

    public String toString() {
        JSONObject jSONObject = this.d;
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.toString();
    }
}

