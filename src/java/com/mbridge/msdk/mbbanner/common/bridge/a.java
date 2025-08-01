/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.db.p
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.m
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ae
 *  com.mbridge.msdk.foundation.tools.e
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.mbbanner.common.b.a
 *  com.mbridge.msdk.mbsignalcommon.base.d
 *  com.mbridge.msdk.mbsignalcommon.communication.a
 *  com.mbridge.msdk.mbsignalcommon.communication.b
 *  com.mbridge.msdk.videocommon.download.g
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbanner.common.bridge;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.e;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbbanner.common.bridge.BannerExpandDialog;
import com.mbridge.msdk.mbsignalcommon.base.d;
import com.mbridge.msdk.videocommon.download.g;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class a
extends com.mbridge.msdk.mbsignalcommon.communication.a {
    private WeakReference<Context> b;
    private List<CampaignEx> c;
    private String d;
    private String e;
    private int f;
    private com.mbridge.msdk.mbbanner.common.b.a g;
    private BannerExpandDialog h;
    private boolean i = false;

    public a(Context context, String string, String string2) {
        this.d = string;
        this.e = string2;
        this.b = new WeakReference((Object)context);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static void a(Object var0, JSONObject var1_1) {
        block28 : {
            var2_2 = new JSONObject();
            var3_3 = "message";
            var4_4 = "code";
            var5_5 = 1;
            if (var1_1 == null) {
                try {
                    var2_2.put(var4_4, var5_5);
                    var2_2.put(var3_3, (Object)"params is null");
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(var0, Base64.encodeToString((byte[])var2_2.toString().getBytes(), (int)2));
                    return;
                }
                catch (JSONException var72_6) {
                    aa.a((String)"BannerSignalCommunicationImpl", (String)var72_6.getMessage());
                    return;
                }
            }
            try {
                var2_2.put(var4_4, 0);
                var2_2.put(var3_3, (Object)"");
                var14_7 = var1_1.getJSONArray("resource");
                if (var14_7 != null && var14_7.length() > 0) {
                    var15_8 = new JSONArray();
                    var16_9 = var14_7.length();
                    var17_10 = 0;
                    break block28;
                }
                var23_16 = var3_3;
                var8_43 = var4_4;
            }
            catch (Throwable var6_39) {
                var7_41 = var3_3;
                var8_43 = var4_4;
                ** GOTO lbl141
            }
            var2_2.put(var8_43, 1);
            var7_41 = var23_16;
            try {
                block32 : {
                    try {
                        var2_2.put(var7_41, (Object)"resource is null");
                        com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(var0, Base64.encodeToString((byte[])var2_2.toString().getBytes(), (int)2));
                        return;
                    }
                    catch (JSONException var69_44) {}
                    break block32;
                    catch (Throwable var6_36) {}
                    ** GOTO lbl-1000
                    catch (JSONException var69_45) {
                        var7_42 = var23_16;
                    }
                }
                aa.a((String)"BannerSignalCommunicationImpl", (String)var69_46.getMessage());
                return;
            }
            catch (Throwable var6_38) {
            }
        }
        do {
            block29 : {
                block31 : {
                    block30 : {
                        block34 : {
                            block33 : {
                                if (var17_10 >= var16_9) ** GOTO lbl129
                                var18_11 = var14_7.getJSONObject(var17_10);
                                var19_12 = var18_11.optString("ref", "");
                                var20_13 = var18_11.getInt("type");
                                var21_14 = new JSONObject();
                                var22_15 = var14_7;
                                if (var20_13 != var5_5 || TextUtils.isEmpty((CharSequence)var19_12)) ** GOTO lbl92
                                var53_30 = new JSONObject();
                                var54_31 = p.a((com.mbridge.msdk.foundation.db.g)h.a((Context)b.d().g())).a(var19_12);
                                if (var54_31 == null) ** GOTO lbl87
                                var25_18 = var16_9;
                                aa.a((String)"BannerSignalCommunicationImpl", (String)"VideoBean not null");
                                var53_30.put("type", 1);
                                var23_16 = var3_3;
                                var53_30.put("videoDataLength", var54_31.c());
                                var57_32 = var54_31.e();
                                var58_33 = TextUtils.isEmpty((CharSequence)var57_32);
                                var24_17 = var4_4;
                                if (!var58_33) ** GOTO lbl75
                                aa.a((String)"BannerSignalCommunicationImpl", (String)"VideoPath null");
                                var53_30.put("path", (Object)"");
                                var53_30.put("path4Web", (Object)"");
                                break block33;
lbl75: // 1 sources:
                                aa.a((String)"BannerSignalCommunicationImpl", (String)"VideoPath not null");
                                var53_30.put("path", (Object)var57_32);
                                var53_30.put("path4Web", (Object)var57_32);
                            }
                            var61_34 = var54_31.d();
                            if (var61_34 == 5) {
                                var53_30.put("downloaded", 1);
                            } else {
                                var53_30.put("downloaded", 0);
                            }
                            var21_14.put(var19_12, (Object)var53_30);
                            var15_8.put((Object)var21_14);
                            break block29;
lbl87: // 1 sources:
                            var23_16 = var3_3;
                            var24_17 = var4_4;
                            var25_18 = var16_9;
                            aa.a((String)"BannerSignalCommunicationImpl", (String)"VideoBean null");
                            break block29;
lbl92: // 1 sources:
                            var23_16 = var3_3;
                            var24_17 = var4_4;
                            var25_18 = var16_9;
                            if (var20_13 == 2 && !TextUtils.isEmpty((CharSequence)var19_12)) {
                                var26_19 = new JSONObject();
                                var26_19.put("type", 2);
                                var28_20 = g.a().a(var19_12) == null ? "" : g.a().b(var19_12);
                                var26_19.put("path", (Object)var28_20);
                                var21_14.put(var19_12, (Object)var26_19);
                                var15_8.put((Object)var21_14);
                                break block29;
                            }
                            if (var20_13 != 3 || (var32_21 = TextUtils.isEmpty((CharSequence)var19_12))) ** GOTO lbl121
                            try {
                                var39_24 = new File(var19_12);
                                if (!var39_24.exists() || !var39_24.isFile() || !var39_24.canRead()) break block30;
                                var47_28 = new StringBuilder();
                                var47_28.append("getFileInfo Mraid file ");
                                var47_28.append(var19_12);
                                aa.a((String)"BannerSignalCommunicationImpl", (String)var47_28.toString());
                                var50_29 = new StringBuilder();
                                var50_29.append("file:////");
                                var50_29.append(var19_12);
                                var41_26 = var50_29.toString();
                                break block31;
                            }
                            catch (Throwable var40_25) {
                                try {
                                    if (MBridgeConstans.DEBUG) {
                                        var40_25.printStackTrace();
                                    }
                                    break block30;
lbl121: // 1 sources:
                                    if (var20_13 == 4 && !TextUtils.isEmpty((CharSequence)var19_12)) {
                                        var33_22 = new JSONObject();
                                        var33_22.put("type", 4);
                                        var35_23 = ae.a((String)var19_12) == null ? "" : ae.a((String)var19_12);
                                        var33_22.put("path", (Object)var35_23);
                                        var21_14.put(var19_12, (Object)var33_22);
                                        var15_8.put((Object)var21_14);
                                    }
                                    break block29;
lbl129: // 1 sources:
                                    var23_16 = var3_3;
                                    var24_17 = var4_4;
                                    var2_2.put("resource", (Object)var15_8);
                                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(var0, Base64.encodeToString((byte[])var2_2.toString().getBytes(), (int)2));
                                    return;
                                }
                                catch (Throwable var6_35) {
                                    var7_41 = var23_16;
                                    var8_43 = var24_17;
                                }
                            }
                            break block34;
                            catch (Throwable var6_40) {
                                var8_43 = var4_4;
                            }
lbl-1000: // 2 sources:
                            {
                                var7_41 = var23_16;
                            }
                        }
                        try {
                            var2_2.put(var8_43, 1);
                            var2_2.put(var7_41, (Object)var6_37.getLocalizedMessage());
                            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(var0, Base64.encodeToString((byte[])var2_2.toString().getBytes(), (int)2));
                            return;
                        }
                        catch (JSONException var9_47) {
                            aa.a((String)"BannerSignalCommunicationImpl", (String)var9_47.getMessage());
                            return;
                        }
                    }
                    var41_26 = "";
                }
                var42_27 = new JSONObject();
                var42_27.put("type", 3);
                var42_27.put("path", (Object)var41_26);
                var21_14.put(var19_12, (Object)var42_27);
                var15_8.put((Object)var21_14);
            }
            ++var17_10;
            var14_7 = var22_15;
            var16_9 = var25_18;
            var3_3 = var23_16;
            var4_4 = var24_17;
            var5_5 = 1;
        } while (true);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    public final void a() {
        if (this.g != null) {
            this.g = null;
        }
        if (this.h != null) {
            this.h = null;
        }
    }

    public final void a(int n2) {
        this.f = n2;
    }

    public final void a(com.mbridge.msdk.mbbanner.common.b.a a2) {
        if (a2 != null) {
            this.g = a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Object object, String string) {
        try {
            JSONObject jSONObject = new JSONObject();
            e e2 = new e(b.d().g());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f);
            jSONObject.put("sdkSetting", (Object)jSONObject2);
            jSONObject.put("device", (Object)e2.a());
            jSONObject.put("campaignList", (Object)CampaignEx.parseCamplistToJson(this.c));
            f f2 = com.mbridge.msdk.c.d.a().e(b.d().h(), this.e);
            if (f2 == null) {
                f2 = f.d((String)this.e);
            }
            if (!TextUtils.isEmpty((CharSequence)this.d)) {
                f2.g(this.d);
            }
            jSONObject.put("unitSetting", (Object)f2.t());
            String string2 = com.mbridge.msdk.c.d.a().c(b.d().h());
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                jSONObject.put("appSetting", (Object)new JSONObject(string2));
            }
            jSONObject.put("sdk_info", (Object)d.a);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("init");
            stringBuilder.append(jSONObject.toString());
            aa.d((String)"BannerSignalCommunicationImpl", (String)stringBuilder.toString());
            String string3 = Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2);
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(object, string3);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"init", (Throwable)throwable);
            return;
        }
    }

    public final void a(List<CampaignEx> list) {
        this.c = list;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(Object object, String string) {
        aa.d((String)"BannerSignalCommunicationImpl", (String)"click");
        if (this.c == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string)) return;
        CampaignEx campaignEx = CampaignEx.parseCampaignWithBackData((JSONObject)new JSONObject(string).getJSONObject("pt"));
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.a(campaignEx);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"click", (Throwable)throwable);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(Object object, String string) {
        if (object == null) return;
        int n2 = new JSONObject(string).optInt("isReady", 1);
        com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(object, com.mbridge.msdk.mbsignalcommon.communication.b.a((int)0));
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.b(n2);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"readyStatus", (Throwable)throwable);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void close() {
        aa.d((String)"BannerSignalCommunicationImpl", (String)"close");
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.a();
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"close", (Throwable)throwable);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void d(Object object, String string) {
        aa.d((String)"BannerSignalCommunicationImpl", (String)"toggleCloseBtn");
        if (TextUtils.isEmpty((CharSequence)string)) return;
        int n2 = new JSONObject(string).optInt("state");
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.a(n2);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"toggleCloseBtn", (Throwable)throwable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e(Object object, String string) {
        aa.d((String)"BannerSignalCommunicationImpl", (String)"triggerCloseBtn");
        try {
            if (TextUtils.isEmpty((CharSequence)string)) return;
            String string2 = new JSONObject(string).optString("state");
            com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
            if (a2 != null) {
                a2.a(string2);
            }
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(object, com.mbridge.msdk.mbsignalcommon.communication.b.a((int)0));
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"triggerCloseBtn", (Throwable)throwable);
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(object, com.mbridge.msdk.mbsignalcommon.communication.b.a((int)-1));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void expand(String string, boolean bl) {
        String string2;
        com.mbridge.msdk.mbbanner.common.b.a a2;
        Bundle bundle;
        Context context;
        block8 : {
            string2 = "";
            try {
                if (this.getMraidCampaign() != null) {
                    if (TextUtils.isEmpty((CharSequence)this.getMraidCampaign().getBannerHtml())) {
                        string2 = this.getMraidCampaign().getBannerUrl();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("file:////");
                        stringBuilder.append(this.getMraidCampaign().getBannerHtml());
                        string2 = stringBuilder.toString();
                    }
                }
                bundle = new Bundle();
                if (TextUtils.isEmpty((CharSequence)string)) break block8;
            }
            catch (Throwable throwable) {
                aa.b((String)"BannerSignalCommunicationImpl", (String)"expand", (Throwable)throwable);
                return;
            }
            string2 = string;
        }
        bundle.putString("url", string2);
        bundle.putBoolean("shouldUseCustomClose", bl);
        WeakReference<Context> weakReference = this.b;
        if (weakReference != null && (context = (Context)weakReference.get()) != null) {
            BannerExpandDialog bannerExpandDialog;
            BannerExpandDialog bannerExpandDialog2 = this.h;
            if (bannerExpandDialog2 != null && bannerExpandDialog2.isShowing()) {
                return;
            }
            this.h = bannerExpandDialog = new BannerExpandDialog(context, bundle, this.g);
            bannerExpandDialog.setCampaignList(this.e, this.c);
            this.h.show();
        }
        if ((a2 = this.g) != null) {
            a2.a(true);
        }
        com.mbridge.msdk.mbbanner.common.d.a.a(this.e, this.getMraidCampaign(), string);
    }

    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.c;
        if (list != null && list.size() > 0) {
            return (CampaignEx)this.c.get(0);
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void i(Object object, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendImpressions:");
        stringBuilder.append(string);
        aa.a((String)"BannerSignalCommunicationImpl", (String)stringBuilder.toString());
        if (TextUtils.isEmpty((CharSequence)string)) return;
        JSONArray jSONArray = new JSONArray(string);
        final ArrayList arrayList = new ArrayList();
        int n2 = 0;
        do {
            block6 : {
                try {
                    if (n2 < jSONArray.length()) {
                        String string2 = jSONArray.getString(n2);
                        for (CampaignEx campaignEx : this.c) {
                            if (!campaignEx.getId().equals((Object)string2)) continue;
                            com.mbridge.msdk.foundation.same.a.d.a((String)this.e, (CampaignEx)campaignEx, (String)"banner");
                            arrayList.add((Object)string2);
                        }
                        break block6;
                    }
                    new Thread(new Runnable(){

                        public final void run() {
                            try {
                                k k2 = k.a((com.mbridge.msdk.foundation.db.g)h.a((Context)b.d().g()));
                                Iterator iterator = arrayList.iterator();
                                while (iterator.hasNext()) {
                                    k2.b((String)iterator.next());
                                }
                            }
                            catch (Exception exception) {
                                aa.d((String)"BannerSignalCommunicationImpl", (String)exception.getMessage());
                            }
                        }
                    }).start();
                    return;
                }
                catch (Throwable throwable) {
                    aa.b((String)"BannerSignalCommunicationImpl", (String)"sendImpressions", (Throwable)throwable);
                }
                return;
            }
            ++n2;
        } while (true);
    }

    public final void j(Object object, String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            com.mbridge.msdk.mbsignalcommon.communication.b.a((Object)object, (String)"params is empty");
            return;
        }
        try {
            a.a(object, new JSONObject(string));
            return;
        }
        catch (Throwable throwable) {
            aa.a((String)"BannerSignalCommunicationImpl", (String)throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void k(Object object, String string) {
        JSONArray jSONArray;
        int n2;
        block10 : {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("reportUrls:");
            stringBuilder.append(string);
            aa.a((String)"BannerSignalCommunicationImpl", (String)stringBuilder.toString());
            if (TextUtils.isEmpty((CharSequence)string)) {
                com.mbridge.msdk.mbsignalcommon.communication.b.a((Object)object, (String)"params is null");
                return;
            }
            if (!TextUtils.isEmpty((CharSequence)string)) {
                try {
                    jSONArray = new JSONArray(string);
                    n2 = 0;
                    break block10;
                }
                catch (Throwable throwable) {
                    aa.b((String)"BannerSignalCommunicationImpl", (String)"reportUrls", (Throwable)throwable);
                }
            }
            return;
        }
        do {
            if (n2 >= jSONArray.length()) {
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(object, com.mbridge.msdk.mbsignalcommon.communication.b.a((int)0));
                return;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(n2);
            int n3 = jSONObject.optInt("type");
            String string2 = jSONObject.optString("url");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(w.y());
            stringBuilder.append("");
            String string3 = af.a(string2, "&tun=", stringBuilder.toString());
            int n4 = jSONObject.optInt("report");
            if (n4 == 0) {
                Context context = b.d().g();
                List<CampaignEx> list = this.c;
                CampaignEx campaignEx = null;
                if (list != null) {
                    campaignEx = (CampaignEx)list.get(0);
                }
                CampaignEx campaignEx2 = campaignEx;
                boolean bl = n3 != 0;
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx2, (String)"", (String)string3, (boolean)false, (boolean)bl);
            } else {
                Context context = b.d().g();
                List<CampaignEx> list = this.c;
                CampaignEx campaignEx = null;
                if (list != null) {
                    campaignEx = (CampaignEx)list.get(0);
                }
                CampaignEx campaignEx3 = campaignEx;
                boolean bl = n3 != 0;
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx3, (String)"", (String)string3, (boolean)false, (boolean)bl, (int)n4);
            }
            ++n2;
        } while (true);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void open(String string) {
        block4 : {
            aa.d((String)"BannerSignalCommunicationImpl", (String)"open");
            aa.d((String)"BannerSignalCommunicationImpl", (String)string);
            if (this.c.size() <= 1) break block4;
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(b.d().g(), new Intent("android.intent.action.VIEW", Uri.parse((String)string)));
            string = null;
        }
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.a(true, string);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"open", (Throwable)throwable);
        }
    }

    public final void unload() {
        this.close();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void useCustomClose(boolean bl) {
        int n2 = bl ? 2 : 1;
        com.mbridge.msdk.mbbanner.common.b.a a2 = this.g;
        if (a2 == null) return;
        try {
            a2.a(n2);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerSignalCommunicationImpl", (String)"useCustomClose", (Throwable)throwable);
        }
    }

}

