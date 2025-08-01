/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Parcelable
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CollectionUtils {
    public static <T> boolean addObjectIfExists(T t2, List<T> list) {
        if (t2 != null) {
            return list.add(t2);
        }
        return false;
    }

    public static List<String> explode(String string) {
        return CollectionUtils.explode(string, ",\\s*");
    }

    public static List<String> explode(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return Collections.emptyList();
        }
        return Arrays.asList((Object[])string.split(string2));
    }

    public static boolean getBoolean(Map<String, Object> map, String string) {
        return CollectionUtils.getBoolean(map, string, false);
    }

    public static boolean getBoolean(Map<String, Object> map, String string, boolean bl) {
        if (map != null && map.containsKey((Object)string)) {
            Object object = map.get((Object)string);
            if (object instanceof String) {
                return Boolean.parseBoolean((String)((String)object));
            }
            if (object instanceof Boolean) {
                return (Boolean)object;
            }
            if (object instanceof Number) {
                return ((Number)object).intValue() >= 1;
            }
        }
        return bl;
    }

    public static String implode(Collection<String> collection, int n2) {
        return CollectionUtils.implode(collection, ",", n2);
    }

    public static String implode(Collection<String> collection, String string, int n2) {
        IllegalArgumentException illegalArgumentException;
        if (string != null) {
            if (collection != null && collection.size() >= 1) {
                StringBuilder stringBuilder = new StringBuilder();
                int n3 = 0;
                for (String string2 : collection) {
                    if (n3 >= n2) break;
                    ++n3;
                    stringBuilder.append(string2);
                    stringBuilder.append(string);
                }
                if (stringBuilder.length() > string.length()) {
                    stringBuilder.setLength(stringBuilder.length() - string.length());
                }
                return stringBuilder.toString();
            }
            return "";
        }
        illegalArgumentException = new IllegalArgumentException("No glue specified");
        throw illegalArgumentException;
    }

    public static <K, V> Map<K, V> map(K k2, V v2) {
        HashMap hashMap = new HashMap(1);
        hashMap.put(k2, v2);
        return hashMap;
    }

    public static <K, V> Map<K, V> map(Map<K, V> map) {
        if (map == null) {
            return new HashMap();
        }
        return new HashMap(map);
    }

    public static void putBooleanIfValid(String string, Boolean bl, Map map) {
        if (StringUtils.isValidString(string) && bl != null) {
            map.put((Object)string, (Object)bl);
        }
    }

    public static void putDoubleIfValid(String string, Double d2, Map map) {
        if (StringUtils.isValidString(string) && d2 != null) {
            map.put((Object)string, (Object)d2);
        }
    }

    public static void putFloatIfValid(String string, Float f2, Map map) {
        if (StringUtils.isValidString(string) && f2 != null) {
            map.put((Object)string, (Object)f2);
        }
    }

    public static void putIntegerIfValid(String string, Integer n2, Map map) {
        if (StringUtils.isValidString(string) && n2 != null) {
            map.put((Object)string, (Object)n2);
        }
    }

    public static void putLongIfValid(String string, Long l2, Map map) {
        if (StringUtils.isValidString(string) && l2 != null) {
            map.put((Object)string, (Object)l2);
        }
    }

    public static void putStringIfValid(String string, String string2, Map map) {
        if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
            map.put((Object)string, (Object)string2);
        }
    }

    public static List<String> removeTrimmedEmptyStrings(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            String string = ((String)iterator.next()).trim();
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            arrayList.add((Object)string);
        }
        return arrayList;
    }

    public static <T> List<T> synchronizedList() {
        return CollectionUtils.synchronizedList(-1);
    }

    public static <T> List<T> synchronizedList(int n2) {
        if (n2 >= 0) {
            return Collections.synchronizedList((List)new ArrayList(n2));
        }
        return Collections.synchronizedList((List)new ArrayList());
    }

    public static Bundle toBundle(Map<String, ?> map) {
        if (map != null && map.size() != 0) {
            Bundle bundle = new Bundle();
            for (String string : map.keySet()) {
                Object object = map.get((Object)string);
                if (object instanceof Map) {
                    bundle.putBundle(string, CollectionUtils.toBundle((Map)object));
                    continue;
                }
                if (object instanceof Boolean) {
                    bundle.putBoolean(string, ((Boolean)object).booleanValue());
                    continue;
                }
                if (object instanceof String) {
                    bundle.putString(string, (String)object);
                    continue;
                }
                if (object instanceof Integer) {
                    bundle.putInt(string, ((Integer)object).intValue());
                    continue;
                }
                if (object instanceof Long) {
                    bundle.putLong(string, ((Long)object).longValue());
                    continue;
                }
                if (object instanceof Double) {
                    bundle.putDouble(string, ((Double)object).doubleValue());
                    continue;
                }
                if (!(object instanceof Parcelable)) continue;
                bundle.putParcelable(string, (Parcelable)object);
            }
            return bundle;
        }
        return new Bundle();
    }

    public static <T> JSONArray toJSONArray(List<T> list) throws JSONException {
        if (list == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            jSONArray.put(list.get(i2));
        }
        return jSONArray;
    }

    public static JSONObject toJson(Map<String, ?> map) throws JSONException {
        if (map == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String)entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static String toJsonString(Map<String, Object> map, String string) {
        try {
            String string2 = CollectionUtils.toJson(map).toString();
            return string2;
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to convert map '");
            stringBuilder.append(map);
            stringBuilder.append("' to JSON string.");
            y.c("CollectionUtils", stringBuilder.toString(), jSONException);
            return string;
        }
    }
}

