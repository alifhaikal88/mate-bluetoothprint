/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.n
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.l
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.d.a
 *  com.mbridge.msdk.foundation.same.report.d.b
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 */
package com.mbridge.msdk.mbnative.d;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;

public final class a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(final Context context, String string, String string2, boolean bl, CampaignEx campaignEx) {
        boolean bl2;
        StringBuffer stringBuffer;
        block10 : {
            String string3;
            StringBuilder stringBuilder;
            block12 : {
                block11 : {
                    if (context == null) return;
                    try {
                        if (TextUtils.isEmpty((CharSequence)string) || TextUtils.isEmpty((CharSequence)string2)) return;
                        stringBuffer = new StringBuffer();
                        stringBuffer.append("key=2000047&");
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("network_type=");
                        stringBuilder2.append(w.r((Context)context));
                        stringBuilder2.append("&");
                        stringBuffer.append(stringBuilder2.toString());
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("unit_id=");
                        stringBuilder3.append(string2);
                        stringBuilder3.append("&");
                        stringBuffer.append(stringBuilder3.toString());
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("st=");
                        stringBuilder4.append(System.currentTimeMillis());
                        stringBuilder4.append("&");
                        stringBuffer.append(stringBuilder4.toString());
                        if (campaignEx != null) {
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append("cid=");
                            stringBuilder5.append(campaignEx.getId());
                            stringBuilder5.append("&");
                            stringBuffer.append(stringBuilder5.toString());
                            StringBuilder stringBuilder6 = new StringBuilder();
                            stringBuilder6.append("adtp=");
                            stringBuilder6.append(campaignEx.getAdType());
                            stringBuilder6.append("&");
                            stringBuffer.append(stringBuilder6.toString());
                            String string4 = campaignEx.getRequestId();
                            StringBuilder stringBuilder7 = new StringBuilder();
                            stringBuilder7.append("rid=");
                            stringBuilder7.append(string4);
                            stringBuffer.append(stringBuilder7.toString());
                            stringBuffer.append("&");
                            String string5 = campaignEx.getRequestIdNotice();
                            StringBuilder stringBuilder8 = new StringBuilder();
                            stringBuilder8.append("rid_n=");
                            stringBuilder8.append(string5);
                            stringBuilder8.append("&");
                            stringBuffer.append(stringBuilder8.toString());
                        }
                        if (TextUtils.isEmpty((CharSequence)string2)) break block10;
                        string3 = (String)b.c.get((Object)string2);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("u_stid=");
                        if (string3 == null) break block11;
                        break block12;
                    }
                    catch (Throwable throwable) {
                        throwable.printStackTrace();
                        return;
                    }
                }
                string3 = "";
            }
            stringBuilder.append(string3);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("b=");
            stringBuilder.append(com.mbridge.msdk.foundation.same.a.l);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("c=");
            stringBuilder.append(com.mbridge.msdk.foundation.same.a.m);
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
        }
        if (bl) {
            stringBuffer.append("hb=1&");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("reason=");
        stringBuilder.append(string);
        stringBuffer.append(stringBuilder.toString());
        if (k.a().c()) {
            k.a().a(stringBuffer.toString());
            return;
        }
        final String string6 = stringBuffer.toString();
        if (context == null || (bl2 = TextUtils.isEmpty((CharSequence)string6))) return;
        {
            try {
                com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
                d d2 = q.a((String)string6, (Context)context);
                a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, (e)new com.mbridge.msdk.foundation.same.report.d.b(){

                    public final void onFailed(String string) {
                        l l2 = new l();
                        l2.c(string6);
                        l2.a(System.currentTimeMillis());
                        l2.a(0);
                        l2.b("POST");
                        l2.a(com.mbridge.msdk.foundation.same.net.f.d.a().a);
                        n.a((g)h.a((Context)context)).a(l2);
                        aa.d((String)"NativeReport", (String)string);
                    }

                    public final void onSuccess(String string) {
                        aa.d((String)"NativeReport", (String)string);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d((String)"NativeReport", (String)exception.getMessage());
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(final Context context, List<Campaign> list, String string) {
        if (context == null) return;
        if (list == null) return;
        try {
            if (list.size() <= 0) return;
            if (TextUtils.isEmpty((CharSequence)string)) return;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000048&");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("st=");
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append("&");
            stringBuffer.append(stringBuilder.toString());
            if (list != null && list.size() > 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("cid=");
                stringBuilder2.append(((Campaign)list.get(0)).getId());
                stringBuilder2.append("&");
                stringBuffer.append(stringBuilder2.toString());
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("network_type=");
            stringBuilder3.append(w.r((Context)context));
            stringBuilder3.append("&");
            stringBuffer.append(stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("unit_id=");
            stringBuilder4.append(string);
            stringBuilder4.append("&");
            stringBuffer.append(stringBuilder4.toString());
            if (list != null && list.size() > 1) {
                CampaignEx campaignEx = (CampaignEx)list.get(0);
                if (campaignEx.isBidCampaign()) {
                    stringBuffer.append("hb=");
                    stringBuffer.append(1);
                    stringBuffer.append("&");
                }
                if (af.b(campaignEx)) {
                    stringBuffer.append("rtins_type=");
                    stringBuffer.append(campaignEx.getRtinsType());
                    stringBuffer.append("&");
                }
                String string2 = campaignEx.getRequestId();
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("rid=");
                stringBuilder5.append(string2);
                stringBuilder5.append("&");
                stringBuffer.append(stringBuilder5.toString());
                String string3 = campaignEx.getRequestIdNotice();
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("rid_n=");
                stringBuilder6.append(string3);
                stringBuffer.append(stringBuilder6.toString());
            } else if (list.size() == 1) {
                CampaignEx campaignEx = (CampaignEx)list.get(0);
                if (campaignEx.isBidCampaign()) {
                    stringBuffer.append("hb=");
                    stringBuffer.append(1);
                    stringBuffer.append("&");
                }
                if (af.b(campaignEx)) {
                    stringBuffer.append("rtins_type=");
                    stringBuffer.append(campaignEx.getRtinsType());
                    stringBuffer.append("&");
                }
                String string4 = campaignEx.getRequestId();
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("rid=");
                stringBuilder7.append(string4);
                stringBuilder7.append("&");
                stringBuffer.append(stringBuilder7.toString());
                String string5 = campaignEx.getRequestIdNotice();
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("rid_n=");
                stringBuilder8.append(string5);
                stringBuffer.append(stringBuilder8.toString());
            }
            if (k.a().c()) {
                k.a().a(stringBuffer.toString());
                return;
            }
            final String string6 = stringBuffer.toString();
            if (context == null) return;
            if (TextUtils.isEmpty((CharSequence)string6)) return;
            boolean bl = TextUtils.isEmpty((CharSequence)string);
            if (bl) return;
            try {
                com.mbridge.msdk.foundation.same.report.d.a a2 = new com.mbridge.msdk.foundation.same.report.d.a(context);
                d d2 = q.a((String)string6, (Context)context, (String)string);
                a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, (e)new com.mbridge.msdk.foundation.same.report.d.b(){

                    public final void onFailed(String string) {
                        l l2 = new l();
                        l2.c(string6);
                        l2.a(System.currentTimeMillis());
                        l2.a(0);
                        l2.b("POST");
                        l2.a(com.mbridge.msdk.foundation.same.net.f.d.a().a);
                        n.a((g)h.a((Context)context)).a(l2);
                        aa.d((String)"NativeReport", (String)string);
                    }

                    public final void onSuccess(String string) {
                        aa.d((String)"NativeReport", (String)string);
                    }
                });
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                aa.d((String)"NativeReport", (String)exception.getMessage());
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

}

