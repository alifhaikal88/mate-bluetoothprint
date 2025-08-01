/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.text.TextUtils
 *  android.util.LruCache
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.Executor
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class v {
    private final Map<String, List<b>> a = new ConcurrentHashMap();
    private final LruCache<String, c> b;
    private final k.a c;
    private final String d;
    private volatile boolean e = false;

    v(String string2, int n2, k.a a2, final Executor executor, JSONObject jSONObject) {
        this.d = string2;
        this.b = n2 <= 0 ? new LruCache(16) : new LruCache(n2);
        this.c = a2;
        if (jSONObject == null) {
            a2.a(v.d(string2), new k.a.a(){});
            return;
        }
        this.a(jSONObject);
    }

    private c a(String string2) throws a {
        c c2 = new c();
        Uri uri = Uri.parse((String)string2);
        String string3 = uri.getScheme();
        String string4 = uri.getAuthority();
        String string5 = v.b(string4);
        if (!TextUtils.isEmpty((CharSequence)string3) && !TextUtils.isEmpty((CharSequence)string4) && string5 != null) {
            List<b> list = this.c(string5);
            if (list == null) {
                return c2;
            }
            for (b b2 : list) {
                if (!b2.a.matcher((CharSequence)string2).find()) continue;
                if (b2.b.compareTo((Enum)c2.a) >= 0) {
                    c2.a = b2.b;
                }
                c2.b.addAll(b2.c);
                c2.c.addAll(b2.d);
            }
            this.b.put((Object)string2, (Object)c2);
            return c2;
        }
        c2.a = x.a;
        return c2;
    }

    private static String b(String string2) {
        if (string2 == null) {
            return null;
        }
        String[] arrstring = string2.split("[.]");
        int n2 = arrstring.length;
        if (n2 < 2) {
            return null;
        }
        if (n2 == 2) {
            return string2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(arrstring[n2 - 2]);
        stringBuilder.append(".");
        stringBuilder.append(arrstring[n2 - 1]);
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(JSONObject jSONObject) {
        this.a.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(string2);
                LinkedList linkedList = new LinkedList();
                this.a.put((Object)string2, (Object)linkedList);
                for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                    linkedList.add((Object)v.c(jSONArray.getJSONObject(i2)));
                }
            }
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parse configurations failed, response: ");
            stringBuilder.append(jSONObject.toString());
            i.b(stringBuilder.toString(), jSONException);
        }
        this.e = true;
    }

    private static b c(JSONObject jSONObject) throws JSONException {
        b b2 = new b();
        b2.a = Pattern.compile((String)jSONObject.getString("pattern"));
        b2.b = x.a(jSONObject.getString("group"));
        b2.c = new ArrayList();
        JSONArray jSONArray = jSONObject.optJSONArray("included_methods");
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string2 = jSONArray.getString(i2);
                b2.c.add((Object)string2);
            }
        }
        b2.d = new ArrayList();
        JSONArray jSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); ++i3) {
                String string3 = jSONArray2.getString(i3);
                b2.d.add((Object)string3);
            }
        }
        return b2;
    }

    private List<b> c(String string2) throws a {
        if (this.e) {
            return (List)this.a.get((Object)string2);
        }
        throw new a("Permission config is outdated!");
    }

    private static String d(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.bytedance.ies.web.jsbridge2.PermissionConfig.");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    c a(String string2, Set<String> set) {
        Uri uri = Uri.parse((String)string2);
        String string3 = uri.getScheme();
        String string4 = uri.getAuthority();
        String string5 = uri.getPath();
        String string6 = new Uri.Builder().scheme(string3).authority(string4).path(string5).toString();
        c c2 = new c();
        if (string4 != null && !string4.isEmpty()) {
            for (String string7 : set) {
                if (!string4.equals((Object)string7)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(".");
                    stringBuilder.append(string7);
                    if (!string4.endsWith(stringBuilder.toString())) continue;
                }
                c2.a = x.c;
                return c2;
            }
            c c3 = (c)this.b.get((Object)string6);
            if (c3 != null) {
                return c3;
            }
            return this.a(string6);
        }
        c2.a = x.a;
        return c2;
    }

    void a(JSONObject jSONObject) {
        this.b(jSONObject);
        this.c.a(v.d(this.d), jSONObject.toString());
    }

    static class a
    extends IllegalStateException {
        a(String string2) {
            super(string2);
        }
    }

    private static final class b {
        Pattern a;
        x b;
        List<String> c;
        List<String> d;

        private b() {
        }
    }

    static final class c {
        x a = x.a;
        Set<String> b = new HashSet();
        Set<String> c = new HashSet();

        c() {
        }
    }

}

