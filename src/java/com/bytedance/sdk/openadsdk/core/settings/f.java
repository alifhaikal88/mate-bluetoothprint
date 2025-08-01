/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    public static final f a = new f(null);
    public static String b = "";
    public String c = "https://lf3-cdn-tos.bytegoofy.com/obj/goofy/bytecom/resource/tetrisIAB/3p_monitor.2424fa46.js";
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;

    public f(String string) {
        JSONObject jSONObject = new JSONObject(string).optJSONObject("performance_js");
        String string2 = jSONObject.optString("url", "https://lf3-cdn-tos.bytegoofy.com/obj/goofy/bytecom/resource/tetrisIAB/3p_monitor.2424fa46.js");
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.c = string2;
        }
        JSONArray jSONArray = jSONObject.optJSONArray("execute_time");
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        do {
            if (n2 >= jSONArray.length()) break;
            arrayList.add((Object)jSONArray.optString(n2));
            ++n2;
        } while (true);
        try {
            this.d = arrayList.contains((Object)"load_finish");
            this.f = arrayList.contains((Object)"load_fail");
            this.e = arrayList.contains((Object)"load");
        }
        catch (Exception exception) {}
    }
}

