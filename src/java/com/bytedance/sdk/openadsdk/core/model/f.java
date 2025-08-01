/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    private String a = "";
    private List<String> b = new ArrayList();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public f(String string) {
        int n2;
        JSONArray jSONArray;
        HashMap hashMap = TextUtils.isEmpty((CharSequence)string) ? new HashMap() : f.a(string);
        try {
            this.a = (String)hashMap.get((Object)"auto_test_param");
            jSONArray = new JSONArray((String)hashMap.get((Object)"auto_test_hosts"));
            this.b = new ArrayList();
            n2 = 0;
        }
        catch (Exception exception) {
            l.e((String)"AutoTestModel", (String)exception.getMessage());
        }
        do {
            if (n2 >= jSONArray.length()) return;
            String string2 = jSONArray.optString(n2);
            this.b.add((Object)string2);
            ++n2;
        } while (true);
    }

    private static final HashMap<String, Object> a(String string) {
        JSONArray jSONArray;
        int n2;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        try {
            jSONArray = new JSONArray(string);
            n2 = 0;
        }
        catch (Exception exception) {
            return new HashMap();
        }
        do {
            if (n2 >= jSONArray.length()) break;
            JSONObject jSONObject = jSONArray.optJSONObject(n2);
            hashMap.put((Object)jSONObject.optString("name"), (Object)jSONObject.optString("value"));
            ++n2;
        } while (true);
        return hashMap;
    }

    public String a() {
        return this.a;
    }

    public List<String> b() {
        return this.b;
    }
}

