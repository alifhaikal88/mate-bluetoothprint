/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.same.DomainNameUtils
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public String a = w.j();
    public String b = w.n();
    public String c = "android";
    public String d = w.a();
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public int s;
    public int t;
    public int u;
    public String v;
    public int w;
    public int x;

    public f(Context context) {
        int n2 = w.r(context);
        this.e = String.valueOf((int)n2);
        this.f = w.a(context, n2);
        this.g = w.q(context);
        this.h = b.d().j();
        this.i = b.d().h();
        this.j = String.valueOf((int)af.i(context));
        this.k = String.valueOf((int)af.h(context));
        this.o = String.valueOf((float)af.e(context));
        this.p = b.d().l().toString();
        this.r = w.k();
        this.s = af.f();
        this.l = context.getResources().getConfiguration().orientation == 2 ? "landscape" : "portrait";
        this.m = a.l;
        this.n = a.m;
        this.q = w.s();
        this.t = w.v();
        this.u = w.t();
        this.v = w.e();
        this.w = w.b();
        this.x = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? 1 : 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
            if (bl) {
                jSONObject.put("device", (Object)this.a);
                jSONObject.put("system_version", (Object)this.b);
                jSONObject.put("network_type", (Object)this.e);
                jSONObject.put("network_type_str", (Object)this.f);
                jSONObject.put("device_ua", (Object)this.g);
                jSONObject.put("has_wx", w.f(b.d().g()));
                jSONObject.put("integrated_wx", w.g());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(w.h());
                stringBuilder.append("");
                jSONObject.put("opensdk_ver", (Object)stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(w.c(b.d().i()));
                stringBuilder2.append("");
                jSONObject.put("wx_api_ver", (Object)stringBuilder2.toString());
                jSONObject.put("brand", (Object)this.r);
                jSONObject.put("mnc", (Object)w.e(b.d().g()));
                jSONObject.put("mcc", (Object)w.d(b.d().g()));
                jSONObject.put("adid_limit", this.w);
                jSONObject.put("adid_limit_dev", this.x);
            }
            jSONObject.put("plantform", (Object)this.c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
                jSONObject.put("google_ad_id", (Object)this.d);
                jSONObject.put("az_aid_info", (Object)this.v);
            }
            jSONObject.put("appkey", (Object)this.h);
            jSONObject.put("appId", (Object)this.i);
            jSONObject.put("screen_width", (Object)this.j);
            jSONObject.put("screen_height", (Object)this.k);
            jSONObject.put("orientation", (Object)this.l);
            jSONObject.put("scale", (Object)this.o);
            jSONObject.put("b", (Object)this.m);
            jSONObject.put("c", (Object)this.n);
            jSONObject.put("web_env", (Object)this.p);
            jSONObject.put("f", (Object)this.q);
            jSONObject.put("misk_spt", this.s);
            if (w.y() != 0) {
                jSONObject.put("tun", w.y());
            }
            String string = d.h;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().e());
            stringBuilder.append("");
            jSONObject.put(string, (Object)stringBuilder.toString());
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                JSONObject jSONObject2 = new JSONObject();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(this.t);
                stringBuilder3.append("");
                jSONObject2.put("dmt", (Object)stringBuilder3.toString());
                jSONObject2.put("dmf", this.u);
                jSONObject2.put("adid_limit", this.w);
                jSONObject2.put("adid_limit_dev", this.x);
                jSONObject.put("dvi", (Object)u.a(jSONObject2.toString()));
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                jSONObject.put("dev_source", (Object)"2");
            }
            if (!DomainNameUtils.getInstance().isExcludeCNDomain()) return jSONObject;
            {
                jSONObject.put("re_domain", (Object)"1");
                return jSONObject;
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return jSONObject;
    }
}

