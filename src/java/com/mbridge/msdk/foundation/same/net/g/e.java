/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.g;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import org.json.JSONObject;

public final class e {
    private static String a = "";
    private static String b = "";

    public static void a(d d2) {
        d2.a("api_version", a.a);
    }

    public static void a(d d2, Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(w.x());
            stringBuilder.append("");
            d2.a("withGP", stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(w.f(context));
            stringBuilder2.append("");
            d2.a("has_wx", stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(w.g());
            stringBuilder3.append("");
            d2.a("integrated_wx", stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(w.h());
            stringBuilder4.append("");
            d2.a("opensdk_ver", stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(w.c(b.d().i()));
            stringBuilder5.append("");
            d2.a("wx_api_ver", stringBuilder5.toString());
            d2.a("mnc", w.e(b.d().g()));
            d2.a("mcc", w.d(b.d().g()));
            String string = w.u();
            if (!TextUtils.isEmpty((CharSequence)string)) {
                d2.a("hardware", string);
            }
            com.mbridge.msdk.foundation.controller.authoritycontroller.a.a();
            int n2 = com.mbridge.msdk.foundation.a.a.a.a().b("authority_dnt", 0);
            String string2 = "1";
            if (n2 == 1) {
                d2.a("dnt", string2);
            }
            String string3 = d.h;
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().e());
            stringBuilder6.append("");
            d2.a(string3, stringBuilder6.toString());
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append(w.b());
            stringBuilder7.append("");
            d2.a("adid_limit", stringBuilder7.toString());
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
                string2 = "0";
            }
            d2.a("adid_limit_dev", string2);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
            String string = d.f;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(ad.b());
            stringBuilder.append("");
            d2.a(string, stringBuilder.toString());
            String string4 = d.g;
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append(ad.a());
            stringBuilder8.append("");
            d2.a(string4, stringBuilder8.toString());
            d2.a(d.d, w.s());
        }
        d2.a("pkg_source", w.a(w.o(context), context));
        if (b.d().l() != null) {
            d2.a("web_env", b.d().l().toString());
        }
        if (Build.VERSION.SDK_INT > 18) {
            d2.a("http_req", "2");
        }
        e.a(d2, true);
        e.g(d2);
        e.f(d2);
        c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
        if (c2 == null) {
            c2 = com.mbridge.msdk.c.d.a().b();
        }
        if (c2.aG() == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f());
            stringBuilder.append("");
            d2.a("gdpr_consent", stringBuilder.toString());
        } else if (c2.aB()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().f());
            stringBuilder.append("");
            d2.a("gdpr_consent", stringBuilder.toString());
        }
        e.h(d2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(d d2, boolean bl) {
        c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
        if (c2 == null) return;
        {
            if (!TextUtils.isEmpty((CharSequence)c2.c()) && bl) {
                d2.a("a_stid", c2.c());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(w.v());
                    stringBuilder.append("");
                    jSONObject.put("dmt", (Object)stringBuilder.toString());
                    jSONObject.put("dmf", w.t());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(w.b());
                    stringBuilder2.append("");
                    jSONObject.put("adid_limit", (Object)stringBuilder2.toString());
                    String string = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0";
                    jSONObject.put("adid_limit_dev", (Object)string);
                }
                if (c2.I() == 1 && !TextUtils.isEmpty((CharSequence)w.e()) && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
                    jSONObject.put("az_aid_info", (Object)w.e());
                }
                if (TextUtils.isEmpty((CharSequence)jSONObject.toString())) return;
                {
                    if (!jSONObject.equals((Object)a)) {
                        b = u.a(jSONObject.toString());
                    }
                    if (TextUtils.isEmpty((CharSequence)b)) return;
                    {
                        d2.a("dvi", b);
                        return;
                    }
                }
            }
            catch (Exception exception) {
                aa.d("CommonRequestParamsForAdd", exception.getMessage());
            }
        }
    }

    public static void b(d d2) {
        d2.a("dyview_type", a.b);
    }

    public static void c(d d2) {
        if (w.y() == 0) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(w.y());
        stringBuilder.append("");
        d2.a("tun", stringBuilder.toString());
    }

    public static void d(d d2) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(w.x());
            stringBuilder.append("");
            d2.a("withGP", stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(w.f(b.d().g()));
            stringBuilder2.append("");
            d2.a("has_wx", stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(w.g());
            stringBuilder3.append("");
            d2.a("integrated_wx", stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(w.h());
            stringBuilder4.append("");
            d2.a("opensdk_ver", stringBuilder4.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(w.c(b.d().i()));
            stringBuilder5.append("");
            d2.a("wx_api_ver", stringBuilder5.toString());
            d2.a("mnc", w.e(b.d().g()));
            d2.a("mcc", w.d(b.d().g()));
            String string = w.u();
            if (!TextUtils.isEmpty((CharSequence)string)) {
                d2.a("hardware", string);
            }
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(w.b());
            stringBuilder6.append("");
            d2.a("adid_limit", stringBuilder6.toString());
            String string2 = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0";
            d2.a("adid_limit_dev", string2);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
            d2.a(d.d, w.s());
        }
        e.a(d2, false);
        e.g(d2);
        e.f(d2);
        e.h(d2);
    }

    public static void e(d d2) {
        if (d2 != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                d2.a("model");
                d2.a("brand");
                d2.a("screen_size");
                d2.a("sub_ip");
                d2.a("network_type");
                d2.a("useragent");
                d2.a("ua");
                d2.a("language");
                d2.a("network_str");
                d2.a("os_version");
                d2.a("country_code");
                d2.a("adid_limit");
                d2.a("adid_limit_dev");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
                d2.a(d.f);
                d2.a(d.g);
                d2.a("power_rate");
                d2.a("charging");
                d2.a("timezone");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
                d2.a("gaid");
                d2.a("gaid2");
                d2.a("az_aid_info");
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(d d2) {
        try {
            boolean bl;
            boolean bl2 = TextUtils.isEmpty((CharSequence)a.l);
            if (bl2) {
                a.l = com.mbridge.msdk.foundation.a.a.a.a().b("b");
            }
            if (!TextUtils.isEmpty((CharSequence)a.l)) {
                d2.a("b", a.l);
            }
            if (bl = TextUtils.isEmpty((CharSequence)a.m)) {
                a.m = com.mbridge.msdk.foundation.a.a.a.a().b("c");
            }
            if (TextUtils.isEmpty((CharSequence)a.m)) return;
            d2.a("c", a.m);
            return;
        }
        catch (Exception exception) {
            aa.d("CommonRequestParamsForAdd", exception.getMessage());
        }
    }

    private static void g(d d2) {
        int n2 = w.w();
        if (n2 != -1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            d2.a("unknown_source", stringBuilder.toString());
        }
    }

    private static void h(d d2) {
        String string = w.d();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            d2.a("az_aid_info", string);
        }
    }
}

