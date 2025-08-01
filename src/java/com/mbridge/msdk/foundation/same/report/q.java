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
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.out.Campaign
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.report.d.a;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.same.report.g;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Campaign;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class q
extends g {
    public static final String a = "q";

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static com.mbridge.msdk.foundation.same.net.g.d a(Context context) {
        String string2;
        JSONObject jSONObject;
        com.mbridge.msdk.foundation.same.net.g.d d2;
        block5 : {
            String string3;
            block7 : {
                block6 : {
                    string3 = "1";
                    d2 = new com.mbridge.msdk.foundation.same.net.g.d();
                    try {
                        d2.a("platform", string3);
                        d2.a("package_name", URLEncoder.encode((String)w.o(context)));
                        boolean bl = com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
                        if (!bl) break block5;
                        d2.a("os_version", Build.VERSION.RELEASE);
                        d2.a("brand", URLEncoder.encode((String)w.k()));
                        d2.a("model", URLEncoder.encode((String)w.i()));
                        d2.a("gaid", w.a());
                        d2.a("mnc", w.e(context));
                        d2.a("mcc", w.d(context));
                        int n2 = w.r(context);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n2);
                        stringBuilder.append("");
                        d2.a("network_type", stringBuilder.toString());
                        d2.a("network_str", w.a(context, n2));
                        d2.a("language", URLEncoder.encode((String)w.g(context)));
                        d2.a("timezone", URLEncoder.encode((String)w.m()));
                        d2.a("ua", URLEncoder.encode((String)w.l()));
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(w.b());
                        stringBuilder2.append("");
                        d2.a("adid_limit", stringBuilder2.toString());
                        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) break block6;
                        break block7;
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) return d2;
                        {
                            exception.printStackTrace();
                            return d2;
                        }
                    }
                }
                string3 = "0";
            }
            d2.a("adid_limit_dev", string3);
        }
        d2.a("sdk_version", "MAL_16.5.41");
        d2.a("app_version_name", URLEncoder.encode((String)w.j(context)));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(w.h(context));
        stringBuilder.append("");
        d2.a("orientation", URLEncoder.encode((String)stringBuilder.toString()));
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(w.l(context));
        stringBuilder3.append("x");
        stringBuilder3.append(w.m(context));
        d2.a("screen_size", stringBuilder3.toString());
        c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) {
            c2 = com.mbridge.msdk.c.d.a().b();
        }
        if (c2 == null || TextUtils.isEmpty((CharSequence)(jSONObject = q.a(context, c2)).toString()) || TextUtils.isEmpty((CharSequence)(string2 = u.a(jSONObject.toString())))) return d2;
        {
            d2.a("dvi", string2);
            return d2;
        }
    }

    public static com.mbridge.msdk.foundation.same.net.g.d a(Context context, String string2) {
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().h());
        stringBuilder.append("");
        d2.a("app_id", stringBuilder.toString());
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            try {
                d2.a("data", URLEncoder.encode((String)string2, (String)"utf-8"));
                return d2;
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                unsupportedEncodingException.printStackTrace();
            }
        }
        return d2;
    }

    public static com.mbridge.msdk.foundation.same.net.g.d a(String string2, Context context) {
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().h());
        stringBuilder.append("");
        d2.a("app_id", stringBuilder.toString());
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            try {
                d2.a("data", URLEncoder.encode((String)string2, (String)"utf-8"));
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                unsupportedEncodingException.printStackTrace();
            }
        }
        d2.a("m_sdk", "msdk");
        return d2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static com.mbridge.msdk.foundation.same.net.g.d a(String string2, Context context, String string3) {
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(com.mbridge.msdk.foundation.controller.b.d().h());
        String string4 = "";
        stringBuilder.append(string4);
        d2.a("app_id", stringBuilder.toString());
        d2.a("unit_id", string3);
        try {
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                String string5 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string3);
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string2);
                    stringBuilder2.append("&");
                    stringBuilder2.append("u_stid");
                    stringBuilder2.append("=");
                    if (string5 != null) {
                        string4 = string5;
                    }
                    stringBuilder2.append(string4);
                    string2 = stringBuilder2.toString();
                } else {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("u_stid=");
                    if (string5 != null) {
                        string4 = string5;
                    }
                    stringBuilder3.append(string4);
                    string2 = stringBuilder3.toString();
                }
            }
            d2.a("data", URLEncoder.encode((String)string2, (String)"utf-8"));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
        }
        d2.a("m_sdk", "msdk");
        return d2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static com.mbridge.msdk.foundation.same.net.g.d a(String string2, String string3, Context context, String string4) {
        if (context != null) {
            context = context.getApplicationContext();
        }
        com.mbridge.msdk.foundation.same.net.g.d d2 = new com.mbridge.msdk.foundation.same.net.g.d();
        d2.a("m_device_info", q.c(context, string4));
        d2.a("m_action", string2);
        try {
            String string5;
            boolean bl = TextUtils.isEmpty((CharSequence)string3);
            if (!bl) {
                String string6 = Aa.a();
                String string7 = "";
                if (string6 == null) {
                    string6 = string7;
                }
                JSONObject jSONObject = new JSONObject(string3);
                jSONObject.put("channel", (Object)string6);
                String string8 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string4);
                if (!TextUtils.isEmpty((CharSequence)string8)) {
                    if (string8 != null) {
                        string7 = string8;
                    }
                    jSONObject.put("u_stid", (Object)string7);
                }
                string5 = jSONObject.toString();
            } else {
                JSONObject jSONObject = new JSONObject();
                String string9 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string4);
                if (!TextUtils.isEmpty((CharSequence)string9)) {
                    jSONObject.put("u_stid", (Object)string9);
                }
                string5 = jSONObject.toString();
            }
            string3 = string5;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        d2.a("m_data", string3);
        d2.a("m_sdk", "msdk");
        return d2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Campaign campaign, int n2, String string2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", (Object)"adtrack");
            jSONObject.put("action", (Object)string2);
            jSONObject.put("label", n2);
            if (campaign != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", (Object)campaign.getId());
                jSONObject2.put("title", (Object)campaign.getAppName());
                jSONObject.put("value", (Object)jSONObject2);
                return jSONObject.toString();
            }
            jSONObject.put("value", (Object)"");
            return jSONObject.toString();
        }
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
        }
        return jSONObject.toString();
    }

    public static String a(String string2, Map<String, Object> map) {
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("key=");
        stringBuilder2.append(string2);
        stringBuilder.append(stringBuilder2.toString());
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("&");
                stringBuilder3.append((String)entry.getKey());
                stringBuilder3.append("=");
                stringBuilder3.append(entry.getValue());
                stringBuilder.append(stringBuilder3.toString());
            }
        }
        stringBuilder.append("\n");
        return stringBuilder.toString();
    }

    public static JSONObject a(Context context, c c2) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            String string2;
            String string3;
            int n2;
            String string4;
            String string5 = w.q();
            if (!TextUtils.isEmpty((CharSequence)string5)) {
                jSONObject.put("manufacturer", (Object)string5);
            }
            if ((n2 = w.p()) != -1) {
                jSONObject.put("sdkint", n2);
            }
            if (!TextUtils.isEmpty((CharSequence)(string2 = w.t(context)))) {
                jSONObject.put("is24H", (Object)string2);
            }
            if (!TextUtils.isEmpty((CharSequence)(string3 = w.r()))) {
                jSONObject.put("totalram", (Object)string3);
            }
            if (!TextUtils.isEmpty((CharSequence)(string4 = w.u(context)))) {
                jSONObject.put("totalmemory", (Object)string4);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(w.b());
            stringBuilder.append("");
            jSONObject.put("adid_limit", (Object)stringBuilder.toString());
            String string6 = com.mbridge.msdk.foundation.controller.authoritycontroller.a.h() ? "1" : "0";
            jSONObject.put("adid_limit_dev", (Object)string6);
        }
        if (c2.I() == 1 && !TextUtils.isEmpty((CharSequence)w.e()) && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
            jSONObject.put("az_aid_info", (Object)w.e());
        }
        return jSONObject;
    }

    public static void a(int n2, String string2, String string3) {
        try {
            a a2 = new a(com.mbridge.msdk.foundation.controller.b.d().g());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append("2000080");
            stringBuilder.append("&");
            stringBuilder.append("reason=");
            stringBuilder.append(string3);
            stringBuilder.append("&");
            stringBuilder.append("ad_type=");
            stringBuilder.append(n2);
            stringBuilder.append("&");
            stringBuilder.append("url=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), "");
            a2.post(0, d.a().a, d2, null);
            return;
        }
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, CampaignEx campaignEx, int n2, String string2, String string3) {
        if (context != null && campaignEx != null) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("key=2000114&");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("network_type=");
                stringBuilder.append(w.r(context));
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("gh_id=");
                boolean bl = TextUtils.isEmpty((CharSequence)campaignEx.getGhId());
                String string4 = "";
                String string5 = bl ? string4 : URLEncoder.encode((String)campaignEx.getGhId(), (String)"utf-8");
                stringBuilder2.append(string5);
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("gh_path=");
                String string6 = TextUtils.isEmpty((CharSequence)campaignEx.getGhPath()) ? string4 : URLEncoder.encode((String)campaignEx.getGhPath(), (String)"utf-8");
                stringBuilder3.append(string6);
                stringBuilder3.append("&");
                stringBuffer.append(stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("unit_id=");
                stringBuilder4.append(string3);
                stringBuilder4.append("&");
                stringBuffer.append(stringBuilder4.toString());
                stringBuffer.append("rid=");
                stringBuffer.append(campaignEx.getRequestId());
                stringBuffer.append("&");
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("rid_n=");
                stringBuilder5.append(campaignEx.getRequestIdNotice());
                stringBuilder5.append("&");
                stringBuffer.append(stringBuilder5.toString());
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("result=");
                stringBuilder6.append(n2);
                stringBuilder6.append("&");
                stringBuffer.append(stringBuilder6.toString());
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("reason=");
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    string4 = URLEncoder.encode((String)string2, (String)"utf-8");
                }
                stringBuilder7.append(string4);
                stringBuilder7.append("&");
                stringBuffer.append(stringBuilder7.toString());
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("cid=");
                stringBuilder8.append(campaignEx.getId());
                stringBuffer.append(stringBuilder8.toString());
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                    return;
                }
                q.a(context, stringBuffer.toString(), string3);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, CampaignEx campaignEx, String string2, String string3) {
        if (context == null) return;
        if (campaignEx == null) return;
        try {
            int n2;
            if (TextUtils.isEmpty((CharSequence)string2)) return;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000054&");
            stringBuffer.append("network_type=");
            stringBuffer.append(w.r(context));
            stringBuffer.append("&");
            stringBuffer.append("unit_id=");
            stringBuffer.append(string2);
            stringBuffer.append("&");
            stringBuffer.append("cid=");
            stringBuffer.append(campaignEx.getId());
            stringBuffer.append("&");
            stringBuffer.append("reason=&");
            stringBuffer.append("result=2&");
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                stringBuffer.append(string3);
            }
            if ((n2 = campaignEx.getAdType()) == 287) {
                stringBuffer.append("creative=");
                stringBuffer.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                stringBuffer.append("&");
                stringBuffer.append("ad_type=3&");
            } else {
                int n3 = campaignEx.getAdType();
                if (n3 == 94) {
                    stringBuffer.append("creative=");
                    stringBuffer.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                    stringBuffer.append("&");
                    stringBuffer.append("ad_type=1&");
                } else if (campaignEx.getAdType() == 296) {
                    stringBuffer.append("ad_type=5&");
                    stringBuffer.append("creative=");
                    stringBuffer.append(campaignEx.getCreativeId());
                    stringBuffer.append("&");
                } else if (campaignEx.getAdType() == 297) {
                    stringBuffer.append("ad_type=6&");
                    stringBuffer.append("creative=");
                    stringBuffer.append(campaignEx.getCreativeId());
                    stringBuffer.append("&");
                } else if (campaignEx.getAdType() == 298) {
                    stringBuffer.append("ad_type=7&");
                    stringBuffer.append("creative=");
                    stringBuffer.append(campaignEx.getCreativeId());
                    stringBuffer.append("&");
                } else {
                    stringBuffer.append("creative=");
                    stringBuffer.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                    stringBuffer.append("&");
                    stringBuffer.append("ad_type=1&");
                }
            }
            stringBuffer.append("devid=");
            stringBuffer.append(w.a());
            stringBuffer.append("&");
            if (campaignEx != null) {
                if (campaignEx.isBidCampaign()) {
                    stringBuffer.append("hb=1&");
                }
                stringBuffer.append("rid=");
                stringBuffer.append(campaignEx.getRequestId());
                stringBuffer.append("&");
                stringBuffer.append("rid_n=");
                stringBuffer.append(campaignEx.getRequestIdNotice());
                stringBuffer.append("&");
                stringBuffer.append("adspace_t=");
                stringBuffer.append(campaignEx.getAdSpaceT());
            }
            if (k.a().c()) {
                k.a().a(stringBuffer.toString());
                return;
            }
            q.a(context, stringBuffer.toString(), string2);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String string2, String string3, int n2) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000074&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("network_type=");
                    stringBuilder.append(w.r(context));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unit_id=");
                    stringBuilder2.append(string3);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("cid=");
                    stringBuilder3.append(campaignEx.getId());
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("type=");
                    stringBuilder4.append(n2);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    stringBuffer.append("rid=");
                    stringBuffer.append(campaignEx.getRequestId());
                    stringBuffer.append("&");
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("rid_n=");
                    stringBuilder5.append(campaignEx.getRequestIdNotice());
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("url=");
                    stringBuilder6.append(URLEncoder.encode((String)string2, (String)"utf-8"));
                    stringBuffer.append(stringBuilder6.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    q.a(context, stringBuffer.toString(), string3);
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String string2, String string3, int n2, int n3) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000075&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("network_type=");
                    stringBuilder.append(w.r(context));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unit_id=");
                    stringBuilder2.append(string3);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("cid=");
                    stringBuilder3.append(campaignEx.getId());
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("type=");
                    stringBuilder4.append(n2);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    stringBuffer.append("rid=");
                    stringBuffer.append(campaignEx.getRequestId());
                    stringBuffer.append("&");
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("rid_n=");
                    stringBuilder5.append(campaignEx.getRequestIdNotice());
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("statue=");
                    stringBuilder6.append(n3);
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("url=");
                    stringBuilder7.append(URLEncoder.encode((String)string2, (String)"utf-8"));
                    stringBuffer.append(stringBuilder7.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    q.a(context, stringBuffer.toString(), string3);
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String string2, String string3, int n2, String string4) {
        if (context != null && campaignEx != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000073&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("network_type=");
                    stringBuilder.append(w.r(context));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unit_id=");
                    stringBuilder2.append(string3);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("cid=");
                    stringBuilder3.append(campaignEx.getId());
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("reason=");
                    stringBuilder4.append(string4);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("result=");
                    stringBuilder5.append(n2);
                    stringBuilder5.append("&");
                    stringBuffer.append(stringBuilder5.toString());
                    stringBuffer.append("rid=");
                    stringBuffer.append(campaignEx.getRequestId());
                    stringBuffer.append("&");
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("rid_n=");
                    stringBuilder6.append(campaignEx.getRequestIdNotice());
                    stringBuilder6.append("&");
                    stringBuffer.append(stringBuilder6.toString());
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append("url=");
                    stringBuilder7.append(URLEncoder.encode((String)string2, (String)"utf-8"));
                    stringBuffer.append(stringBuilder7.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    q.a(context, stringBuffer.toString(), string3);
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, e e2, String string2, boolean bl, CampaignEx campaignEx) {
        String string3;
        String string4;
        block8 : {
            string4 = "";
            if (e2 != null) {
                try {
                    string3 = e2.d();
                    break block8;
                }
                catch (Throwable throwable) {}
                throwable.printStackTrace();
                return;
            }
            string3 = string4;
        }
        if (context == null || TextUtils.isEmpty((CharSequence)string3) || TextUtils.isEmpty((CharSequence)string2)) return;
        {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000047&");
            boolean bl2 = TextUtils.isEmpty((CharSequence)string2);
            if (!bl2) {
                String string5 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("u_stid=");
                if (string5 != null) {
                    string4 = string5;
                }
                stringBuilder.append(string4);
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
            }
            if (campaignEx != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cid=");
                stringBuilder.append(campaignEx.getId());
                stringBuilder.append("&");
                stringBuffer.append(stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("adtp=");
                stringBuilder2.append(campaignEx.getAdType());
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
                String string6 = campaignEx.getRequestId();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("rid=");
                stringBuilder3.append(string6);
                stringBuffer.append(stringBuilder3.toString());
                stringBuffer.append("&");
                String string7 = campaignEx.getRequestIdNotice();
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("rid_n=");
                stringBuilder4.append(string7);
                stringBuilder4.append("&");
                stringBuffer.append(stringBuilder4.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("st=");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("network_type=");
            stringBuilder5.append(w.r(context));
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("unit_id=");
            stringBuilder6.append(string2);
            stringBuilder6.append("&");
            stringBuffer.append(stringBuilder6.toString());
            stringBuffer.append("hb=");
            int n2 = bl ? 1 : 0;
            stringBuffer.append(n2);
            stringBuffer.append("&");
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("reason=");
            stringBuilder7.append(string3);
            stringBuffer.append(stringBuilder7.toString());
            if (k.a().c()) {
                k.a().a(stringBuffer.toString());
                return;
            }
            q.d(context, stringBuffer.toString());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, e e2, String string2, boolean bl, CampaignUnit campaignUnit) {
        String string3;
        CampaignEx campaignEx;
        String string4;
        block8 : {
            string4 = "";
            if (e2 != null) {
                try {
                    string3 = e2.d();
                    break block8;
                }
                catch (Throwable throwable) {}
                throwable.printStackTrace();
                return;
            }
            string3 = string4;
        }
        if (context == null) return;
        if (TextUtils.isEmpty((CharSequence)string3)) return;
        if (TextUtils.isEmpty((CharSequence)string2)) return;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=m_campaign_filtered&");
        boolean bl2 = TextUtils.isEmpty((CharSequence)string2);
        if (!bl2) {
            String string5 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("u_stid=");
            if (string5 != null) {
                string4 = string5;
            }
            stringBuilder.append(string4);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0 && (campaignEx = (CampaignEx)campaignUnit.getAds().get(0)) != null) {
            bl = campaignEx.isBidCampaign();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cid=");
            stringBuilder.append(campaignEx.getId());
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("adtp=");
            stringBuilder2.append(campaignEx.getAdType());
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
            String string6 = campaignEx.getRequestId();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("rid=");
            stringBuilder3.append(string6);
            stringBuffer.append(stringBuilder3.toString());
            stringBuffer.append("&");
            String string7 = campaignEx.getRequestIdNotice();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("rid_n=");
            stringBuilder4.append(string7);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("st=");
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append("&");
        stringBuffer.append(stringBuilder.toString());
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("network_type=");
        stringBuilder5.append(w.r(context));
        stringBuilder5.append("&");
        stringBuffer.append(stringBuilder5.toString());
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("unit_id=");
        stringBuilder6.append(string2);
        stringBuilder6.append("&");
        stringBuffer.append(stringBuilder6.toString());
        stringBuffer.append("hb=");
        int n2 = 0;
        if (bl) {
            n2 = 1;
        }
        stringBuffer.append(n2);
        stringBuffer.append("&");
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("reason=");
        stringBuilder7.append(string3);
        stringBuffer.append(stringBuilder7.toString());
        aa.d("CommonReport", stringBuffer.toString());
        if (k.a().c()) {
            k.a().a(stringBuffer.toString());
            return;
        }
        q.d(context, stringBuffer.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, String string2, int n2, String string3, String string4, CampaignEx campaignEx) {
        String string5;
        String string6;
        String string7;
        StringBuffer stringBuffer;
        boolean bl;
        block9 : {
            String string8;
            StringBuilder stringBuilder;
            block11 : {
                block10 : {
                    block8 : {
                        if (campaignEx != null && context != null) {
                            try {
                                string7 = campaignEx.getCampaignUnitId();
                                bl = campaignEx.isBidCampaign();
                                string5 = campaignEx.getRequestId();
                                string6 = campaignEx.getId();
                                if (TextUtils.isEmpty((CharSequence)string3) || TextUtils.isEmpty((CharSequence)string7)) break block8;
                                stringBuffer = new StringBuffer();
                                stringBuffer.append("key=2000108&");
                                boolean bl2 = TextUtils.isEmpty((CharSequence)string7);
                                if (bl2) break block9;
                                string8 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string7);
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("u_stid=");
                                if (string8 == null) break block10;
                                break block11;
                            }
                            catch (Throwable throwable) {
                                throwable.printStackTrace();
                            }
                        }
                    }
                    return;
                }
                string8 = "";
            }
            stringBuilder.append(string8);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string5)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rid=");
            stringBuilder.append(string5);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string6)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cid=");
            stringBuilder.append(string6);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("template_id=");
        stringBuilder.append(n2);
        stringBuilder.append("&");
        stringBuffer.append(stringBuilder.toString());
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ad_type=");
            stringBuilder2.append(string2);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("process=");
            stringBuilder3.append(string4);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("unit_id=");
        stringBuilder4.append(string7);
        stringBuilder4.append("&");
        stringBuffer.append(stringBuilder4.toString());
        stringBuffer.append("hb=");
        int n3 = bl ? 1 : 0;
        stringBuffer.append(n3);
        stringBuffer.append("&");
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("reason=");
        stringBuilder5.append(string3);
        stringBuffer.append(stringBuilder5.toString());
        if (k.a().c()) {
            k.a().a(stringBuffer.toString());
            return;
        }
        q.d(context, stringBuffer.toString());
    }

    private static void a(final Context context, final String string2, String string3) {
        if (context != null && !TextUtils.isEmpty((CharSequence)string2) && !TextUtils.isEmpty((CharSequence)string3)) {
            try {
                a a2 = new a(context);
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string2, context, string3);
                a2.post(0, d.a().a, d2, new b(){

                    @Override
                    public final void onFailed(String string22) {
                        l l2 = new l();
                        l2.c(string2);
                        l2.a(System.currentTimeMillis());
                        l2.a(0);
                        l2.b("POST");
                        l2.a(d.a().a);
                        n.a(h.a(context)).a(l2);
                        aa.d(q.a, string22);
                    }

                    @Override
                    public final void onSuccess(String string22) {
                        aa.d(q.a, string22);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d(a, exception.getMessage());
            }
        }
    }

    public static void a(Context context, String string2, String string3, int n2, String string4) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000076&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("network_type=");
                    stringBuilder.append(w.r(context));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unit_id=");
                    stringBuilder2.append(string3);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("reason=");
                    stringBuilder3.append(string4);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("result=");
                    stringBuilder4.append(n2);
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("url=");
                    stringBuilder5.append(URLEncoder.encode((String)string2, (String)"utf-8"));
                    stringBuffer.append(stringBuilder5.toString());
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    q.a(context, stringBuffer.toString(), string3);
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, String string2, String string3, boolean bl, String string4, String string5, String string6, String string7) {
        StringBuffer stringBuffer;
        block9 : {
            StringBuilder stringBuilder;
            String string8;
            block11 : {
                block10 : {
                    block8 : {
                        if (context != null) {
                            try {
                                if (TextUtils.isEmpty((CharSequence)string2) || TextUtils.isEmpty((CharSequence)string3)) break block8;
                                stringBuffer = new StringBuffer();
                                stringBuffer.append("key=2000104&");
                                boolean bl2 = TextUtils.isEmpty((CharSequence)string3);
                                if (bl2) break block9;
                                string8 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)string3);
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("u_stid=");
                                if (string8 == null) break block10;
                                break block11;
                            }
                            catch (Throwable throwable) {
                                throwable.printStackTrace();
                            }
                        }
                    }
                    return;
                }
                string8 = "";
            }
            stringBuilder.append(string8);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("network_type=");
        stringBuilder.append(w.r(context));
        stringBuilder.append("&");
        stringBuffer.append(stringBuilder.toString());
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("rid=");
            stringBuilder2.append(string4);
            stringBuilder2.append("&");
            stringBuffer.append(stringBuilder2.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string5)) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("rid_n=");
            stringBuilder3.append(string5);
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string6)) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("cid=");
            stringBuilder4.append(string6);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)string7)) {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("template_id=");
            stringBuilder5.append(string7);
            stringBuilder5.append("&");
            stringBuffer.append(stringBuilder5.toString());
        }
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("unit_id=");
        stringBuilder6.append(string3);
        stringBuilder6.append("&");
        stringBuffer.append(stringBuilder6.toString());
        stringBuffer.append("hb=");
        int n2 = bl ? 1 : 0;
        stringBuffer.append(n2);
        stringBuffer.append("&");
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("reason=");
        stringBuilder7.append(string2);
        stringBuffer.append(stringBuilder7.toString());
        if (k.a().c()) {
            k.a().a(stringBuffer.toString());
            return;
        }
        q.d(context, stringBuffer.toString());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, List<CampaignEx> list, String string2, boolean bl) {
        StringBuffer stringBuffer;
        StringBuilder stringBuilder;
        int n2;
        block13 : {
            block12 : {
                if (context != null && list != null) {
                    try {
                        String string3;
                        String string4;
                        if (list.size() <= 0 || TextUtils.isEmpty((CharSequence)string2)) break block12;
                        stringBuffer = new StringBuffer();
                        stringBuffer.append("key=2000048&");
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("st=");
                        stringBuilder2.append(System.currentTimeMillis());
                        stringBuilder2.append("&");
                        stringBuffer.append(stringBuilder2.toString());
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("network_type=");
                        stringBuilder3.append(w.r(context));
                        stringBuilder3.append("&");
                        stringBuffer.append(stringBuilder3.toString());
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("unit_id=");
                        stringBuilder4.append(string2);
                        stringBuilder4.append("&");
                        stringBuffer.append(stringBuilder4.toString());
                        n2 = 0;
                        CampaignEx campaignEx = (CampaignEx)list.get(0);
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("cid=");
                        stringBuilder5.append(campaignEx.getId());
                        stringBuilder5.append("&");
                        stringBuffer.append(stringBuilder5.toString());
                        if (bl) {
                            stringBuffer.append("hb=");
                            stringBuffer.append(1);
                            stringBuffer.append("&");
                        }
                        if (!TextUtils.isEmpty((CharSequence)(string3 = campaignEx.getRequestId()))) {
                            stringBuffer.append("rid=");
                            stringBuffer.append(string3);
                            stringBuffer.append("&");
                        }
                        if (!TextUtils.isEmpty((CharSequence)(string4 = campaignEx.getRequestIdNotice()))) {
                            stringBuffer.append("rid_n=");
                            stringBuffer.append(string4);
                            stringBuffer.append("&");
                        }
                        stringBuilder = new StringBuilder("rtins_type=");
                        break block13;
                    }
                    catch (Throwable throwable) {
                        aa.d(a, throwable.getMessage());
                    }
                }
            }
            return;
        }
        do {
            if (n2 < list.size()) {
                CampaignEx campaignEx = (CampaignEx)list.get(n2);
                if (n2 < list.size() - 1) {
                    stringBuilder.append(campaignEx.getRtinsType());
                    stringBuilder.append(",");
                } else {
                    stringBuilder.append(campaignEx.getRtinsType());
                }
            } else {
                stringBuffer.append((CharSequence)stringBuilder);
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                    return;
                }
                q.a(context, stringBuffer.toString(), string2);
                return;
            }
            ++n2;
        } while (true);
    }

    public static void a(CampaignEx campaignEx, String string2, int n2, int n3, String string3) {
        try {
            a a2 = new a(com.mbridge.msdk.foundation.controller.b.d().g());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000121", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getRequestId(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getRequestIdNotice(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getId(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("type");
            stringBuilder.append("=");
            stringBuilder.append(n2);
            stringBuilder.append("&");
            stringBuilder.append("result");
            stringBuilder.append("=");
            stringBuilder.append(n3);
            stringBuilder.append("&");
            stringBuilder.append("reason");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string3, (String)"utf-8"));
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), string2);
            a2.post(0, d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string2) {
                }

                @Override
                public final void onSuccess(String string2) {
                }
            });
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(CampaignEx campaignEx, String string2, int n2, int n3, String string3, int n4, int n5, int n6, String string4) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"key", (Object)URLEncoder.encode((String)"2000094", (String)"utf-8"));
            if (campaignEx != null) {
                hashMap.put((Object)"rid", (Object)URLEncoder.encode((String)campaignEx.getRequestId(), (String)"utf-8"));
                hashMap.put((Object)"rid_n", (Object)URLEncoder.encode((String)campaignEx.getRequestIdNotice(), (String)"utf-8"));
                hashMap.put((Object)"cid", (Object)URLEncoder.encode((String)campaignEx.getId(), (String)"utf-8"));
                hashMap.put((Object)"lrid", (Object)campaignEx.getCurrentLRid());
                ArrayList arrayList = new ArrayList();
                arrayList.add((Object)campaignEx);
                hashMap.putAll(m.a().a((List<CampaignEx>)arrayList));
            }
            hashMap.put((Object)"unit_id", (Object)URLEncoder.encode((String)string2, (String)"utf-8"));
            if (n2 == 0) {
                if (TextUtils.isEmpty((CharSequence)string4)) {
                    string4 = "0";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append("");
                hashMap.put((Object)"video_prg", (Object)stringBuilder.toString());
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n2);
                stringBuilder.append("");
                hashMap.put((Object)"video_prg", (Object)stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n3);
            stringBuilder.append("");
            hashMap.put((Object)"phase", (Object)stringBuilder.toString());
            hashMap.put((Object)"feedback_content", (Object)URLEncoder.encode((String)string3, (String)"utf-8"));
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(n4);
            stringBuilder2.append("");
            hashMap.put((Object)"feedback_close", (Object)stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(n6);
            stringBuilder3.append("");
            hashMap.put((Object)"type", (Object)stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(n5);
            stringBuilder4.append("");
            hashMap.put((Object)"ad_type", (Object)stringBuilder4.toString());
            hashMap.put((Object)"network_type", (Object)URLEncoder.encode((String)String.valueOf((int)w.r(com.mbridge.msdk.foundation.controller.b.d().g())), (String)"utf-8"));
            m m2 = m.a();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(n5);
            stringBuilder5.append("");
            m2.a("2000094", "", string2, stringBuilder5.toString(), (Map<String, String>)hashMap);
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    public static void a(String string2) {
        a a2 = new a(com.mbridge.msdk.foundation.controller.b.d().g());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key=2000088&state=");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        aa.d(a, string3);
        c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 != null && !q.a(c2, string3)) {
            return;
        }
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string3, com.mbridge.msdk.foundation.controller.b.d().g(), "");
        a2.post(0, d.a().a, d2, null);
    }

    public static void a(String string2, int n2, int n3, String string3, int n4, String string4) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"key", (Object)URLEncoder.encode((String)"m_water_mark_result", (String)"utf-8"));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n3);
            stringBuilder.append("");
            hashMap.put((Object)"water_mark_result", (Object)stringBuilder.toString());
            hashMap.put((Object)"water_mark_error_msg", (Object)URLEncoder.encode((String)string3, (String)"utf-8"));
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(n4);
            stringBuilder2.append("");
            hashMap.put((Object)"render_result", (Object)stringBuilder2.toString());
            hashMap.put((Object)"water_mark_str", (Object)URLEncoder.encode((String)string4, (String)"utf-8"));
            m m2 = m.a();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(n2);
            stringBuilder3.append("");
            m2.a("m_water_mark_result", "", string2, stringBuilder3.toString(), (Map<String, String>)hashMap);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public static boolean a() {
        long l2;
        long l3;
        try {
            l3 = (Long)ai.b(com.mbridge.msdk.foundation.controller.b.d().g(), "privateAuthorityTimesTamp", 0L);
            l2 = System.currentTimeMillis();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (l2 - 86400000L > l3) {
            return true;
        }
        return false;
    }

    public static void b() {
        try {
            long l2 = System.currentTimeMillis();
            ai.a(com.mbridge.msdk.foundation.controller.b.d().g(), "privateAuthorityTimesTamp", l2);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Context context, CampaignEx campaignEx, String string2, String string3) {
        if (context == null) return;
        {
            try {
                boolean bl = !TextUtils.isEmpty((CharSequence)string2);
                if (!(bl & (true ^ TextUtils.isEmpty((CharSequence)string3)))) return;
                {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000054&");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("network_type=");
                    stringBuilder.append(w.r(context));
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("unit_id=");
                    stringBuilder2.append(string2);
                    stringBuilder2.append("&");
                    stringBuffer.append(stringBuilder2.toString());
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("reason=");
                    stringBuilder3.append(string3);
                    stringBuilder3.append("&");
                    stringBuffer.append(stringBuilder3.toString());
                    stringBuffer.append("result=1&");
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("devid=");
                    stringBuilder4.append(w.a());
                    stringBuilder4.append("&");
                    stringBuffer.append(stringBuilder4.toString());
                    if (campaignEx != null) {
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("cid=");
                        stringBuilder5.append(campaignEx.getId());
                        stringBuilder5.append("&");
                        stringBuffer.append(stringBuilder5.toString());
                        int n2 = campaignEx.getAdType();
                        if (n2 == 287) {
                            StringBuilder stringBuilder6 = new StringBuilder();
                            stringBuilder6.append("creative=");
                            stringBuilder6.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                            stringBuilder6.append("&");
                            stringBuffer.append(stringBuilder6.toString());
                            stringBuffer.append("ad_type=3&");
                        } else {
                            int n3 = campaignEx.getAdType();
                            if (n3 == 94) {
                                StringBuilder stringBuilder7 = new StringBuilder();
                                stringBuilder7.append("creative=");
                                stringBuilder7.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                                stringBuilder7.append("&");
                                stringBuffer.append(stringBuilder7.toString());
                                stringBuffer.append("ad_type=1&");
                            } else if (campaignEx.getAdType() == 296) {
                                stringBuffer.append("ad_type=5&");
                                StringBuilder stringBuilder8 = new StringBuilder();
                                stringBuilder8.append("creative=");
                                stringBuilder8.append(campaignEx.getCreativeId());
                                stringBuilder8.append("&");
                                stringBuffer.append(stringBuilder8.toString());
                            } else {
                                int n4 = campaignEx.getAdType();
                                if (n4 == 297) {
                                    stringBuffer.append("ad_type=6&");
                                    StringBuilder stringBuilder9 = new StringBuilder();
                                    stringBuilder9.append("ad_html=");
                                    stringBuilder9.append(campaignEx.getAdHtml());
                                    stringBuilder9.append("&");
                                    stringBuffer.append(stringBuilder9.toString());
                                    StringBuilder stringBuilder10 = new StringBuilder();
                                    stringBuilder10.append("ad_tpl_url=");
                                    stringBuilder10.append(URLEncoder.encode((String)campaignEx.getAdZip()));
                                    stringBuilder10.append("&");
                                    stringBuffer.append(stringBuilder10.toString());
                                } else if (campaignEx.getAdType() == 298) {
                                    stringBuffer.append("ad_type=7&");
                                    StringBuilder stringBuilder11 = new StringBuilder();
                                    stringBuilder11.append("ad_html=");
                                    stringBuilder11.append(campaignEx.getAdHtml());
                                    stringBuilder11.append("&");
                                    stringBuffer.append(stringBuilder11.toString());
                                    StringBuilder stringBuilder12 = new StringBuilder();
                                    stringBuilder12.append("ad_tpl_url=");
                                    stringBuilder12.append(URLEncoder.encode((String)campaignEx.getAdZip()));
                                    stringBuilder12.append("&");
                                    stringBuffer.append(stringBuilder12.toString());
                                } else {
                                    StringBuilder stringBuilder13 = new StringBuilder();
                                    stringBuilder13.append("creative=");
                                    stringBuilder13.append(URLEncoder.encode((String)campaignEx.getendcard_url()));
                                    stringBuilder13.append("&");
                                    stringBuffer.append(stringBuilder13.toString());
                                    stringBuffer.append("ad_type=1&");
                                }
                            }
                        }
                        stringBuffer.append("rid=");
                        stringBuffer.append(campaignEx.getRequestId());
                        stringBuffer.append("&");
                        StringBuilder stringBuilder14 = new StringBuilder();
                        stringBuilder14.append("rid_n=");
                        stringBuilder14.append(campaignEx.getRequestIdNotice());
                        stringBuffer.append(stringBuilder14.toString());
                    }
                    if (k.a().c()) {
                        k.a().a(stringBuffer.toString());
                        return;
                    }
                    q.a(context, stringBuffer.toString(), string2);
                    return;
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void b(Context context, String string2) {
        if (context != null && !TextUtils.isEmpty((CharSequence)string2)) {
            try {
                a a2 = new a(context);
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string2, context);
                a2.post(0, d.a().a, d2, new b(){

                    @Override
                    public final void onFailed(String string2) {
                        aa.d(q.a, string2);
                    }

                    @Override
                    public final void onSuccess(String string2) {
                        aa.d(q.a, string2);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d(a, exception.getMessage());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(String string2) {
        StringBuilder stringBuilder;
        a a2;
        boolean bl;
        try {
            a2 = new a(com.mbridge.msdk.foundation.controller.b.d().g());
            stringBuilder = new StringBuilder();
            stringBuilder.append("key=");
            stringBuilder.append("2000090");
            stringBuilder.append("&");
            stringBuilder.append("reason=");
            boolean bl2 = TextUtils.isEmpty((CharSequence)string2);
            String string3 = bl2 ? "" : string2;
            stringBuilder.append(string3);
            stringBuilder.append("&");
            stringBuilder.append("result=");
            bl = !TextUtils.isEmpty((CharSequence)string2);
        }
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
            return;
        }
        stringBuilder.append(bl);
        com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(stringBuilder.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), "");
        a2.post(0, d.a().a, d2, null);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String c(Context var0, String var1_1) {
        var2_2 = "1";
        if (var0 == null) return "";
        var3_3 = new JSONObject();
        var3_3.put("pf", (Object)var2_2);
        var3_3.put("ov", (Object)w.n());
        var3_3.put("pn", (Object)w.o(var0));
        var3_3.put("vn", (Object)w.j(var0));
        var3_3.put("vc", w.i(var0));
        var3_3.put("ot", w.h(var0));
        var3_3.put("dm", (Object)w.i());
        var3_3.put("bd", (Object)w.k());
        var3_3.put("gaid", (Object)w.a());
        var3_3.put("mnc", (Object)w.e(var0));
        var3_3.put("mcc", (Object)w.d(var0));
        var16_4 = w.r(var0);
        var3_3.put("nt", var16_4);
        var3_3.put("nts", (Object)w.a(var0, var16_4));
        var3_3.put("l", (Object)w.g(var0));
        var3_3.put("tz", (Object)w.m());
        var3_3.put("ua", (Object)w.l());
        var3_3.put("app_id", (Object)com.mbridge.msdk.foundation.controller.b.d().h());
        var3_3.put("unit_id", (Object)var1_1);
        var3_3.put("sv", (Object)"MAL_16.5.41");
        var25_5 = new StringBuilder();
        var25_5.append(w.l(var0));
        var25_5.append("x");
        var25_5.append(w.m(var0));
        var3_3.put("ss", (Object)var25_5.toString());
        var3_3.put("adid_limit", w.b());
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.h()) {
            var2_2 = "0";
        }
        var3_3.put("adid_limit_dev", (Object)var2_2);
        if (com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h()) == null) return var3_3.toString();
        var32_6 = new JSONObject();
        try {
            var39_7 = w.q();
            if (!TextUtils.isEmpty((CharSequence)var39_7)) {
                var32_6.put("manufacturer", (Object)var39_7);
            }
            if ((var40_8 = w.p()) != -1) {
                var32_6.put("sdkint", var40_8);
            }
            if (!TextUtils.isEmpty((CharSequence)(var42_9 = w.t(var0)))) {
                var32_6.put("is24H", (Object)var42_9);
            }
            if (!TextUtils.isEmpty((CharSequence)(var43_10 = w.r()))) {
                var32_6.put("totalram", (Object)var43_10);
            }
            if (!TextUtils.isEmpty((CharSequence)(var44_11 = w.u(var0)))) {
                var32_6.put("totalmemory", (Object)var44_11);
            }
            ** GOTO lbl55
        }
        catch (Throwable var38_12) {
            try {
                block14 : {
                    var38_12.printStackTrace();
                    break block14;
                    catch (Exception var33_13) {
                        var33_13.printStackTrace();
                    }
                }
                if (TextUtils.isEmpty((CharSequence)var32_6.toString()) != false) return var3_3.toString();
                var36_14 = u.a(var32_6.toString());
                if (TextUtils.isEmpty((CharSequence)var36_14) != false) return var3_3.toString();
                var3_3.put("dvi", (Object)URLEncoder.encode((String)var36_14, (String)"utf-8"));
                return var3_3.toString();
            }
            catch (Exception var34_15) {
                try {
                    var34_15.printStackTrace();
                    return var3_3.toString();
                }
                catch (Exception var4_17) {
                    var4_17.printStackTrace();
                }
            }
        }
        return "";
    }

    private static void d(final Context context, final String string2) {
        if (context != null && !TextUtils.isEmpty((CharSequence)string2)) {
            try {
                a a2 = new a(context);
                com.mbridge.msdk.foundation.same.net.g.d d2 = q.a(string2, context);
                a2.post(0, d.a().a, d2, new b(){

                    @Override
                    public final void onFailed(String string22) {
                        l l2 = new l();
                        l2.c(string2);
                        l2.a(System.currentTimeMillis());
                        l2.a(0);
                        l2.b("POST");
                        l2.a(d.a().a);
                        n.a(h.a(context)).a(l2);
                        aa.d(q.a, string22);
                    }

                    @Override
                    public final void onSuccess(String string22) {
                        aa.d(q.a, string22);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d(a, exception.getMessage());
            }
        }
    }

}

