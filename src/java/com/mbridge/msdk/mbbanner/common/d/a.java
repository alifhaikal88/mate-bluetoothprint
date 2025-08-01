/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.d.a
 *  com.mbridge.msdk.foundation.same.report.d.b
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.n
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.mbbanner.common.a.a
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.mbbanner.common.d;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.w;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

public final class a {
    public static void a(com.mbridge.msdk.mbbanner.common.a.a a2, String string) {
        if (a2 != null) {
            a2.a("2000068");
            if (k.a().c()) {
                k.a().a(a2.b());
                return;
            }
            n.a((String)a2.b(), (Context)b.d().g(), (String)string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(String string, CampaignEx campaignEx, String string2) {
        try {
            com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(b.d().g());
            StringBuilder stringBuilder = new StringBuilder();
            boolean bl = campaignEx.isBidCampaign();
            if (bl) {
                stringBuilder.append("hb=");
                stringBuilder.append(1);
                stringBuilder.append("&");
            }
            stringBuilder.append("key");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)"2000070", (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid_n");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getRequestIdNotice(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("rid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getRequestId(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("cid");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)campaignEx.getId(), (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("unit_id");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("click_url");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)string2, (String)"utf-8"));
            stringBuilder.append("&");
            stringBuilder.append("network_type");
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode((String)String.valueOf((int)w.r((Context)b.d().g())), (String)"utf-8"));
            if (k.a().c()) {
                k.a().a(stringBuilder.toString());
                return;
            }
            d d2 = q.a((String)stringBuilder.toString(), (Context)b.d().g(), (String)string);
            a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, (e)new com.mbridge.msdk.foundation.same.report.d.b(){

                public final void onFailed(String string) {
                }

                public final void onSuccess(String string) {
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

    public static void a(String string, String string2, String string3, String string4, int n2) {
        m m2 = m.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("");
        m2.a(string, string3, string4, string2, stringBuilder.toString(), (Map)new HashMap());
    }

}

