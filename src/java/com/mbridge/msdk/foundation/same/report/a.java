/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import org.json.JSONException;
import org.json.JSONObject;

public final class a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject a() {
        JSONObject jSONObject;
        Context context = b.d().g();
        try {
            jSONObject = q.a((Context)context).b();
        }
        catch (Exception exception) {
            aa.b("CommonDeviceInfo", "getCommonProperty error", exception);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            String string2;
            String string3;
            c c2;
            boolean bl;
            JSONObject jSONObject2;
            boolean bl2 = TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l);
            if (bl2) {
                com.mbridge.msdk.foundation.same.a.l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
            }
            if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l)) {
                jSONObject.put("b", (Object)com.mbridge.msdk.foundation.same.a.l);
            }
            if (bl = TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m)) {
                com.mbridge.msdk.foundation.same.a.m = com.mbridge.msdk.foundation.a.a.a.a().b("c");
            }
            if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m)) {
                jSONObject.put("c", (Object)com.mbridge.msdk.foundation.same.a.m);
            }
            jSONObject.put("open", (Object)com.mbridge.msdk.foundation.same.a.v);
            String string4 = Aa.a();
            if (string4 == null) {
                string4 = "";
            }
            jSONObject.put("channel", (Object)string4);
            jSONObject.put("band_width", com.mbridge.msdk.foundation.same.net.a.a().e());
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                jSONObject.put("dev_source", (Object)"2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", (Object)"1");
            }
            if ((c2 = d.a().b(b.d().h())) == null) {
                c2 = d.a().b();
            }
            if ((jSONObject2 = a.a(c2)) != null && !TextUtils.isEmpty((CharSequence)(string3 = jSONObject2.toString())) && !TextUtils.isEmpty((CharSequence)(string2 = u.a(string3)))) {
                jSONObject.put("dvi", (Object)string2);
            }
            jSONObject.put("app_id", (Object)b.d().h());
            jSONObject.put("m_sdk", (Object)"msdk");
            jSONObject.put("lqswt", (Object)String.valueOf((int)1));
            String string5 = "UNKNOWN";
            if (c2 != null) {
                string5 = c2.aH();
                jSONObject.put("a_stid", (Object)c2.c());
            }
            jSONObject.put("country_code", (Object)string5);
            return jSONObject;
        }
        catch (JSONException jSONException) {}
        return jSONObject;
    }

    private static JSONObject a(c c2) {
        try {
            JSONObject jSONObject = q.a((Context)b.d().g(), (c)c2);
            return jSONObject;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

