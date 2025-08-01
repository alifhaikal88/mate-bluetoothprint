/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.webkit.WebView
 *  com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.DomainNameUtils
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.net.b.a
 *  com.mbridge.msdk.foundation.same.report.p
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.Omid;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
import com.iab.omid.library.mmadbridge.adsession.Partner;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.a.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.b.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class b {
    public static final String a = DomainNameUtils.VERIFICATION_URL;

    public static AdSession a(Context context, WebView webView, String string, CampaignEx campaignEx) {
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = b.a();
        }
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = b.b();
        }
        if (!TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT) && !TextUtils.isEmpty((CharSequence)campaignEx.getOmid())) {
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            b.c(context);
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.JAVASCRIPT;
            Owner owner2 = creativeType != CreativeType.HTML_DISPLAY && creativeType != CreativeType.DEFINED_BY_JAVASCRIPT ? Owner.NATIVE : Owner.NONE;
            AdSession adSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner2, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("Mintegral", "MAL_16.5.41"), webView, null, null));
            adSession.registerAdView((View)webView);
            return adSession;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("createNativeAdSession: TextUtils.isEmpty(omid) = ");
        stringBuilder.append(TextUtils.isEmpty((CharSequence)campaignEx.getOmid()));
        stringBuilder.append(" TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = ");
        stringBuilder.append(TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT));
        aa.a("OMSDK", stringBuilder.toString());
        new p(context).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), campaignEx.getCampaignUnitId(), "failed, OMID_JS_SERVICE_CONTENT null or omid null");
        return null;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static AdSession a(Context context, boolean bl, String string, String string2, String string3, String string4, String string5, String string6) {
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = b.a();
        }
        boolean bl2 = TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT);
        AdSession adSession = null;
        if (!bl2 && !TextUtils.isEmpty((CharSequence)string)) {
            void var15_23;
            block9 : {
                void var20_20;
                block8 : {
                    b.c(context);
                    Partner partner = Partner.createPartner("Mintegral", "MAL_16.5.41");
                    CreativeType creativeType = CreativeType.NATIVE_DISPLAY;
                    ImpressionType impressionType = ImpressionType.LOADED;
                    Owner owner = Owner.NATIVE;
                    Owner owner2 = bl ? Owner.NONE : Owner.NATIVE;
                    AdSessionConfiguration adSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner2, false);
                    List<VerificationScriptResource> list = b.a(string, context, string2, string3, string4, string6);
                    String string7 = MBridgeConstans.OMID_JS_SERVICE_CONTENT;
                    try {
                        adSession = AdSession.createAdSession(adSessionConfiguration, AdSessionContext.createNativeAdSessionContext(partner, string7, list, string5, string2));
                        aa.a("OMSDK", "adSession create success");
                        return adSession;
                    }
                    catch (Exception exception) {
                        break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        break block9;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                aa.d("OMSDK", var20_20.getMessage());
                p p2 = new p(context);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("failed, exception ");
                stringBuilder.append(var20_20.getMessage());
                p2.a(string2, string6, string3, string4, stringBuilder.toString());
                return adSession;
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            }
            aa.d("OMSDK", var15_23.getMessage());
            p p3 = new p(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed, exception ");
            stringBuilder.append(var15_23.getMessage());
            p3.a(string2, string6, string3, string4, stringBuilder.toString());
            return adSession;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("createNativeAdSession: TextUtils.isEmpty(omid) = ");
        stringBuilder.append(TextUtils.isEmpty((CharSequence)string));
        stringBuilder.append(" TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = ");
        stringBuilder.append(TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_CONTENT));
        aa.a("OMSDK", stringBuilder.toString());
        new p(context).a(string2, string6, string3, string4, "failed, OMID_JS_SERVICE_CONTENT null or omid null");
        return null;
    }

    private static String a() {
        try {
            String string = y.a(new File(com.mbridge.msdk.foundation.same.b.e.b((c)c.i), "/omsdk/om_js_content.txt"));
            return string;
        }
        catch (Exception exception) {
            aa.a("OMSDK", exception.getMessage());
            return "";
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static List<VerificationScriptResource> a(String string, Context context, String string2, String string3, String string4, String string5) {
        int n2;
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = new JSONArray(string);
            if (string == null) return arrayList;
            n2 = 0;
        }
        catch (JSONException jSONException) {
            aa.d("OMSDK", jSONException.getMessage());
            p p2 = new p(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed, exception ");
            stringBuilder.append(jSONException.getMessage());
            p2.a(string2, string5, string3, string4, stringBuilder.toString());
            return arrayList;
        }
        catch (MalformedURLException malformedURLException) {
            aa.d("OMSDK", malformedURLException.getMessage());
            p p3 = new p(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed, exception ");
            stringBuilder.append(malformedURLException.getMessage());
            p3.a(string2, string5, string3, string4, stringBuilder.toString());
            return arrayList;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            aa.d("OMSDK", illegalArgumentException.getMessage());
            p p4 = new p(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed, exception ");
            stringBuilder.append(illegalArgumentException.getMessage());
            p4.a(string2, string5, string3, string4, stringBuilder.toString());
        }
        do {
            if (n2 >= jSONArray.length()) return arrayList;
            JSONObject jSONObject = jSONArray.optJSONObject(n2);
            String string6 = jSONObject.optString("vkey", "");
            URL uRL = new URL(jSONObject.optString("et_url", ""));
            String string7 = jSONObject.optString("verification_p", "");
            VerificationScriptResource verificationScriptResource = TextUtils.isEmpty((CharSequence)string7) ? (TextUtils.isEmpty((CharSequence)string6) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters((URL)uRL) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters((URL)uRL)) : VerificationScriptResource.createVerificationScriptResourceWithParameters((String)string6, (URL)uRL, (String)string7);
            arrayList.add((Object)verificationScriptResource);
            ++n2;
        } while (true);
        return arrayList;
    }

    public static void a(final Context context) {
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_SERVICE_URL)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = "";
            new p(context).a("", "", "", "", "fetch OM failed, OMID_JS_SERVICE_URL null");
            return;
        }
        if (context == null) {
            return;
        }
        try {
            new a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_SERVICE_URL, null, (e)new com.mbridge.msdk.foundation.same.net.b.a(){

                public final void a(String string) {
                    MBridgeConstans.OMID_JS_SERVICE_CONTENT = string;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fetch OMJSContent success, content = ");
                    stringBuilder.append(string);
                    aa.a("OMSDK", stringBuilder.toString());
                    b.a(string);
                }

                public final void b(String string) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fetch OMJSContent failed, errorCode = ");
                    stringBuilder.append(string);
                    aa.a("OMSDK", stringBuilder.toString());
                    new p(context).a("", "", "", "", "fetch OM failed, request failed");
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d("OMSDK", exception.getMessage());
            return;
        }
    }

    public static void a(final String string) {
        new Thread(new Runnable(){

            public final void run() {
                try {
                    File file = new File(com.mbridge.msdk.foundation.same.b.e.b((c)c.i), "/omsdk/om_js_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    y.a(string.getBytes(), file);
                    return;
                }
                catch (Exception exception) {
                    aa.a("OMSDK", exception.getMessage());
                    return;
                }
            }
        }).start();
    }

    private static String b() {
        try {
            File file = new File(com.mbridge.msdk.foundation.same.b.e.b((c)c.i), "/omsdk/om_js_h5_content.txt");
            if (file.exists()) {
                String string = y.a(file);
                return string;
            }
        }
        catch (Exception exception) {
            aa.a("OMSDK", exception.getMessage());
        }
        return "";
    }

    public static void b(final Context context) {
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_H5_URL)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = "";
            new p(context).a("", "", "", "", "fetch OM failed, OMID_JS_H5_URL null");
            return;
        }
        if (context == null) {
            return;
        }
        try {
            new a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_H5_URL, null, (e)new com.mbridge.msdk.foundation.same.net.b.a(){

                public final void a(String string) {
                    MBridgeConstans.OMID_JS_H5_CONTENT = string;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fetch OMJSH5Content success, content = ");
                    stringBuilder.append(string);
                    aa.a("OMSDK", stringBuilder.toString());
                    b.b(string);
                }

                public final void b(String string) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fetch OMJSH5Content failed, errorCode = ");
                    stringBuilder.append(string);
                    aa.a("OMSDK", stringBuilder.toString());
                    new p(context).a("", "", "", "", "fetch OM H5 failed, request failed");
                }
            });
            return;
        }
        catch (Exception exception) {
            aa.d("OMSDK", exception.getMessage());
            return;
        }
    }

    public static void b(final String string) {
        new Thread(new Runnable(){

            public final void run() {
                try {
                    File file = new File(com.mbridge.msdk.foundation.same.b.e.b((c)c.i), "/omsdk/om_js_h5_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    y.a(string.getBytes(), file);
                    return;
                }
                catch (Exception exception) {
                    aa.a("OMSDK", exception.getMessage());
                    return;
                }
            }
        }).start();
    }

    public static String c(String string) {
        if (TextUtils.isEmpty((CharSequence)MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = b.b();
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        return string.replace((CharSequence)"/*OMSDK_INSERT_HERE*/", (CharSequence)MBridgeConstans.OMID_JS_H5_CONTENT).replace((CharSequence)"[INSERT RESOURCE URL]", (CharSequence)a);
    }

    private static void c(Context context) {
        if (!Omid.isActive()) {
            Omid.activate(context);
        }
    }

}

