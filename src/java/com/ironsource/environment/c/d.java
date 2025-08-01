/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.ironsource.environment.c;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public final class d {
    static {
        new d();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static HashMap<String, Object> a(ConcurrentHashMap<String, Object> concurrentHashMap) {
        HashMap hashMap = new HashMap();
        Iterator iterator = concurrentHashMap.entrySet().iterator();
        do {
            Map.Entry entry;
            block8 : {
                Map<String, Object> map;
                block6 : {
                    block7 : {
                        block5 : {
                            if (!iterator.hasNext()) {
                                return hashMap;
                            }
                            entry = (Map.Entry)iterator.next();
                            if (!(entry.getValue() instanceof JSONObject)) break block5;
                            map = d.b((JSONObject)entry.getValue());
                            break block6;
                        }
                        if (!(entry.getValue() instanceof JSONArray)) break block7;
                        map = d.a((JSONArray)entry.getValue());
                        break block6;
                    }
                    if (!(entry.getValue() instanceof Map)) break block8;
                    map = d.a((Map<String, Object>)((Map)entry.getValue()));
                }
                hashMap.put(entry.getKey(), (Object)map);
                continue;
            }
            hashMap.put(entry.getKey(), entry.getValue());
        } while (true);
    }

    private static Map<String, Object> a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        for (String string : map.keySet()) {
            hashMap.put((Object)string, map.get((Object)string));
        }
        return hashMap;
    }

    private static JSONArray a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            jSONArray2.put(jSONArray.opt(i2));
        }
        return jSONArray2;
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                Object object = jSONObject.opt(string);
                if (!(object instanceof List)) continue;
                jSONObject.put(string, (Object)TextUtils.join((CharSequence)",", (Iterable)((List)object)));
            }
        }
        return jSONObject;
    }

    private static JSONObject b(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            jSONObject2.put(string, jSONObject.opt(string));
        }
        return jSONObject2;
    }
}

