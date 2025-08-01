/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.click.b;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;

public final class a {
    public static int a = 1;
    public static int b = 2;
    public static int c = 1500;
    private static String d = "2000109";
    private static String e = "DspFilterUtils";

    public static boolean a(CampaignEx campaignEx, String string, int n2) {
        boolean bl;
        block11 : {
            bl = false;
            if (campaignEx != null) {
                int n3 = campaignEx.getTpOffer();
                bl = false;
                if (n3 == 1) {
                    Context context;
                    StringBuffer stringBuffer;
                    block12 : {
                        String string2;
                        File file;
                        int n4 = campaignEx.getFac();
                        bl = false;
                        if (n4 != 0) {
                            bl = true;
                        }
                        context = b.d().g();
                        if (context == null || campaignEx == null) break block11;
                        if (URLUtil.isFileUrl((String)string) && (file = new File(string.replace((CharSequence)"file:////", (CharSequence)"").replace((CharSequence)"file:///", (CharSequence)"").replace((CharSequence)"file://", (CharSequence)""))).exists()) {
                            string = y.a(file);
                        }
                        stringBuffer = new StringBuffer();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("key=");
                        stringBuilder.append(d);
                        stringBuilder.append("&");
                        stringBuffer.append(stringBuilder.toString());
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("type=");
                        stringBuilder2.append(n2);
                        stringBuilder2.append("&");
                        stringBuffer.append(stringBuilder2.toString());
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("html=");
                        stringBuilder3.append(string);
                        stringBuilder3.append("&");
                        stringBuffer.append(stringBuilder3.toString());
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("network_type=");
                        stringBuilder4.append(w.r(context));
                        stringBuilder4.append("&");
                        stringBuffer.append(stringBuilder4.toString());
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append("unit_id=");
                        stringBuilder5.append(campaignEx.getCampaignUnitId());
                        stringBuilder5.append("&");
                        stringBuffer.append(stringBuilder5.toString());
                        String string3 = campaignEx.getRequestId();
                        if (!TextUtils.isEmpty((CharSequence)string3)) {
                            stringBuffer.append("rid=");
                            stringBuffer.append(string3);
                            stringBuffer.append("&");
                        }
                        if (campaignEx.isBidCampaign()) {
                            stringBuffer.append("hb=");
                            stringBuffer.append("1");
                            stringBuffer.append("&");
                        }
                        if (!TextUtils.isEmpty((CharSequence)(string2 = campaignEx.getRequestIdNotice()))) {
                            stringBuffer.append("rid_n=");
                            stringBuffer.append(string2);
                            stringBuffer.append("&");
                        }
                        StringBuilder stringBuilder6 = new StringBuilder();
                        stringBuilder6.append("cid=");
                        stringBuilder6.append(campaignEx.getId());
                        stringBuffer.append(stringBuilder6.toString());
                        if (!k.a().c()) break block12;
                        k.a().a(stringBuffer.toString());
                        return bl;
                    }
                    try {
                        q.b((Context)context, (String)stringBuffer.toString());
                        return bl;
                    }
                    catch (Throwable throwable) {
                        aa.d(e, throwable.getMessage());
                    }
                }
            }
        }
        return bl;
    }
}

