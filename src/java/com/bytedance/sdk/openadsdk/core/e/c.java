/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.e.b;
import com.bytedance.sdk.openadsdk.core.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private static boolean a;

    public static Map<String, String> a(String string, String string2) {
        if (o.d().S()) {
            b b2 = b.a();
            byte[] arrby = string2 != null ? string2.getBytes() : new byte[0];
            return b2.a(string, arrby);
        }
        return new HashMap();
    }

    public static void a() {
        if (a) {
            return;
        }
        if (o.d().S()) {
            b.a();
            a = b.a().b();
        }
    }

    public static void a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string) && o.d().S()) {
            b.a().a(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!o.d().S()) return;
        try {
            jSONObject.put("sec_did", (Object)b.a().c());
            String string = e.a((String)jSONObject.toString());
            b b2 = b.a();
            byte[] arrby = string != null ? string.getBytes() : new byte[0];
            Map<String, String> map = b2.a("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", arrby);
            if (map == null) return;
            if (map.size() <= 0) return;
            Iterator iterator = map.keySet().iterator();
            do {
                if (!iterator.hasNext()) {
                    jSONObject.put("url", (Object)"https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                    jSONObject.put("pangle_m", (Object)string);
                    return;
                }
                String string2 = (String)iterator.next();
                jSONObject.put(string2, map.get((Object)string2));
            } while (true);
        }
        catch (JSONException jSONException) {
            l.e((String)"SecSdkHelperUtil", (String)jSONException.getMessage());
        }
    }

    public static void b() {
        if (o.d().S()) {
            b.a().b("AdShow");
        }
    }

    public static String c() {
        if (o.d().S()) {
            return b.a().c();
        }
        return null;
    }
}

