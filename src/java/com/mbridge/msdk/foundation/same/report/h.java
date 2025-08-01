/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.a;
import com.mbridge.msdk.foundation.same.report.g;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import java.util.HashMap;
import org.json.JSONObject;

public class h {
    private static final String a = "h";

    public static f a() {
        return new f(){

            @Override
            public final boolean a(e e2) throws Exception {
                return h.a(e2);
            }
        };
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            jSONObject.remove("model");
            jSONObject.remove("brand");
            jSONObject.remove("screen_size");
            jSONObject.remove("sub_ip");
            jSONObject.remove("network_type");
            jSONObject.remove("useragent");
            jSONObject.remove("ua");
            jSONObject.remove("language");
            jSONObject.remove("network_str");
            jSONObject.remove("mnc");
            jSONObject.remove("mcc");
            jSONObject.remove("os_version");
            jSONObject.remove("gp_version");
            jSONObject.remove("country_code");
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) {
            jSONObject.remove(d.f);
            jSONObject.remove(d.g);
            jSONObject.remove("power_rate");
            jSONObject.remove("charging");
            jSONObject.remove("timezone");
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
            jSONObject.remove("gaid");
            jSONObject.remove("gaid2");
            jSONObject.remove("oaid");
            jSONObject.remove("az_aid_info");
        }
    }

    static /* synthetic */ boolean a(e e2) {
        boolean bl = false;
        if (e2 != null) {
            if (TextUtils.isEmpty((CharSequence)e2.a())) {
                return false;
            }
            String string2 = e2.a();
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return false;
            }
            c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
            if (c2 == null) {
                return true;
            }
            bl = g.a(c2, string2);
        }
        return bl;
    }

    public static com.mbridge.msdk.e.h b() {
        return new com.mbridge.msdk.e.h(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public final JSONObject a(e e2) {
                String string2 = "";
                if (e2 == null) {
                    return null;
                }
                JSONObject jSONObject = e2.d();
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    String string3;
                    jSONObject.put("key", (Object)e2.a());
                    Context context = b.d().g();
                    int n2 = w.r(context);
                    if (!jSONObject.has("network_type")) {
                        jSONObject.put("network_type", n2);
                        jSONObject.put("network_str", (Object)w.a(context, n2));
                    }
                    if (!jSONObject.has("st")) {
                        jSONObject.put("st", System.currentTimeMillis());
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string3 = jSONObject.optString("unit_id", string2)))) {
                        String string4 = (String)b.c.get((Object)string3);
                        if (string4 != null) {
                            string2 = string4;
                        }
                        jSONObject.put("u_stid", (Object)string2);
                    }
                    if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l) && !jSONObject.has("b")) {
                        jSONObject.put("b", (Object)com.mbridge.msdk.foundation.same.a.l);
                    }
                    if (TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m) || jSONObject.has("c")) return jSONObject;
                    {
                        jSONObject.put("c", (Object)com.mbridge.msdk.foundation.same.a.m);
                        return jSONObject;
                    }
                }
                catch (Exception exception) {
                    aa.d(a, exception.getMessage());
                }
                return jSONObject;
            }
        };
    }

    public static JSONObject c() {
        return a.a();
    }

}

