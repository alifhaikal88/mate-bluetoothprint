/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.same.report.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

public final class e
implements d {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Map<String, String> map) {
        Iterator iterator;
        if (map == null) return null;
        if (map.size() == 0) {
            return null;
        }
        if (map.containsKey((Object)"unitId") && map.containsKey((Object)"unit_id")) {
            map.remove((Object)"unitId");
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        try {
            iterator = map.keySet().iterator();
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return null;
            aa.d("CommonReport", exception.getMessage());
            return null;
        }
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            if (TextUtils.isEmpty((CharSequence)string2)) continue;
            String string3 = (String)map.get((Object)string2);
            if (n2 == 0) {
                stringBuilder.append(string2);
                stringBuilder.append("=");
                if (string3 == null) {
                    string3 = "";
                }
                stringBuilder.append(string3);
            } else {
                stringBuilder.append("&");
                stringBuilder.append(string2);
                stringBuilder.append("=");
                if (string3 == null) {
                    string3 = "";
                }
                stringBuilder.append(string3);
            }
            ++n2;
        }
        if (stringBuilder == null) return null;
        if (stringBuilder.length() <= 0) return null;
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Map<String, String> a(b b2, Context context, String string2, String string3) {
        String string4;
        if (b2 == null) {
            return null;
        }
        HashMap hashMap = b2.m();
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        if (!TextUtils.isEmpty((CharSequence)b2.h())) {
            hashMap.put((Object)"adtp", (Object)b2.h());
        }
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            f f2;
            String string5;
            block18 : {
                String string6;
                block17 : {
                    String string7;
                    JSONArray jSONArray;
                    c c2;
                    hashMap.put((Object)"unit_id", (Object)string3);
                    string5 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string3);
                    if (TextUtils.isEmpty((CharSequence)string2)) {
                        string2 = com.mbridge.msdk.foundation.controller.b.d().h();
                    }
                    if ((c2 = com.mbridge.msdk.c.d.a().b(string2)) == null) {
                        c2 = com.mbridge.msdk.c.d.a().b();
                    }
                    if (!TextUtils.isEmpty((CharSequence)c2.k())) {
                        hashMap.put((Object)"as_rid", (Object)c2.k());
                    }
                    try {
                        string7 = b2.i();
                        string6 = c2.l();
                        jSONArray = c2.w();
                        if (jSONArray == null) break block17;
                    }
                    catch (Exception exception) {
                        if (MBridgeConstans.DEBUG) {
                            exception.printStackTrace();
                        }
                        break block18;
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                        if (!string7.equals((Object)jSONArray.getString(i2))) continue;
                        string6 = "1.0";
                        break;
                    }
                }
                if (!TextUtils.isEmpty((CharSequence)string6)) {
                    hashMap.put((Object)"log_rate", (Object)string6);
                }
            }
            if ((f2 = com.mbridge.msdk.c.d.a().e(string2, string3)) != null && !TextUtils.isEmpty((CharSequence)f2.b())) {
                hashMap.put((Object)"us_rid", (Object)f2.b());
            }
            if (TextUtils.isEmpty((CharSequence)string5)) {
                string5 = "";
            }
            hashMap.put((Object)"u_stid", (Object)string5);
        }
        if (!TextUtils.isEmpty((CharSequence)(string4 = b2.i()))) {
            hashMap.put((Object)"key", (Object)string4);
        }
        if (context != null) {
            hashMap.put((Object)"network_type", (Object)String.valueOf((int)w.r(context)));
            hashMap.put((Object)"network_available", (Object)String.valueOf((boolean)af.d(context)));
        }
        if (b2.o()) {
            hashMap.put((Object)"duration", (Object)String.valueOf((long)b2.n()));
        }
        return hashMap;
    }

    @Override
    public final com.mbridge.msdk.foundation.same.net.g.d a(b b2) throws Exception {
        String string2;
        String string3;
        Context context;
        String string4;
        String string5;
        block8 : {
            if (b2 == null) {
                return null;
            }
            context = b2.d() == null ? com.mbridge.msdk.foundation.controller.b.d().g() : b2.d();
            string2 = b2.g();
            string4 = b2.e();
            string5 = b2.f();
            try {
                string3 = this.a(this.a(b2, context, string4, string2));
                b2.a(string3);
                if (!TextUtils.isEmpty((CharSequence)string3)) break block8;
                if (MBridgeConstans.DEBUG) {
                    aa.d("CommonReport", "decorate report data is null");
                    return null;
                }
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("decorate report data error: ");
                    stringBuilder.append(exception.getMessage());
                    aa.d("CommonReport", stringBuilder.toString());
                }
                return null;
            }
        }
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a((Context)context);
        d2.a("data", URLEncoder.encode((String)string3, (String)"utf-8"));
        if (TextUtils.isEmpty((CharSequence)string4)) {
            string4 = com.mbridge.msdk.foundation.controller.b.d().h();
        }
        d2.a("app_id", string4);
        d2.a("m_sdk", "msdk");
        d2.a("r_stid", string5);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            d2.a("unit_id", string2);
        }
        return d2;
        return null;
    }
}

