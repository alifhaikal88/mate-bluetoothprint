/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ironsource.sdk.g.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    private static b b;
    public SharedPreferences a;

    private b(Context context) {
        this.a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    public static b a() {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            b b2 = b;
            // ** MonitorExit[var2] (shouldn't be in output)
            return b2;
        }
    }

    public static b a(Context context) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (b == null) {
                b = new b(context);
            }
            b b2 = b;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return b2;
        }
    }

    public static boolean b(String string2) {
        return string2.matches("^\\d+_\\d+$");
    }

    private String c() {
        return this.a.getString("version", "-1");
    }

    public final void a(String string2) {
        if (this.c().equalsIgnoreCase(string2)) {
            return;
        }
        SharedPreferences.Editor editor = this.a.edit();
        editor.putString("version", string2);
        editor.apply();
    }

    public final boolean a(String string2, String string3, String string4) {
        String string5 = this.a.getString("ssaUserData", null);
        if (!TextUtils.isEmpty((CharSequence)string5)) {
            try {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject(string5);
                if (!jSONObject2.isNull(string3) && !(jSONObject = jSONObject2.getJSONObject(string3)).isNull(string4)) {
                    jSONObject.getJSONObject(string4).put("timestamp", (Object)string2);
                    SharedPreferences.Editor editor = this.a.edit();
                    editor.putString("ssaUserData", jSONObject2.toString());
                    editor.apply();
                    return true;
                }
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return false;
    }

    public final List<String> b() {
        f f2;
        String string2 = this.a.getString("search_keys", null);
        ArrayList arrayList = new ArrayList();
        if (string2 != null && (f2 = new f(string2)).a("searchKeys")) {
            JSONArray jSONArray = (JSONArray)f2.c("searchKeys");
            try {
                arrayList.addAll((Collection)f2.a(jSONArray));
                return arrayList;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return arrayList;
    }
}

