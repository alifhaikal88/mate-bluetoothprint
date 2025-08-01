/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.j
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.mbridge.msdk.mbnative.d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.click.a.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbnative.controller.NativeController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

public final class b {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static List<String> a(CampaignEx campaignEx) {
        JSONArray jSONArray;
        int n2;
        ArrayList arrayList = new ArrayList();
        if (campaignEx == null) {
            return arrayList;
        }
        String string = campaignEx.getAd_url_list();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return arrayList;
        }
        try {
            jSONArray = new JSONArray(string);
            n2 = 0;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        do {
            if (n2 >= jSONArray.length()) return arrayList;
            arrayList.add((Object)((String)jSONArray.get(n2)));
            ++n2;
        } while (true);
        return arrayList;
    }

    private static void a(final CampaignEx campaignEx, final Context context, String string) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            com.mbridge.msdk.foundation.controller.b.d().a(context);
            if (!TextUtils.isEmpty((CharSequence)campaignEx.getImpressionURL())) {
                com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable(){

                    public final void run() {
                        try {
                            k.a((g)h.a((Context)context)).b(campaignEx.getId());
                            return;
                        }
                        catch (Exception exception) {
                            aa.d((String)"NativeReportUtils", (String)"campain can't insert db");
                            return;
                        }
                    }
                });
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)campaignEx.getImpressionURL(), (boolean)false, (boolean)true, (int)a.g);
            }
            if (!TextUtils.isEmpty((CharSequence)string) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().p() != null) {
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String[])campaignEx.getNativeVideoTracking().p(), (boolean)false, (boolean)false);
            }
            // ** MonitorExit[var4_3] (shouldn't be in output)
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void a(CampaignEx var0, Context var1_1, String var2_2, com.mbridge.msdk.mbnative.c.a var3_3) {
        block17 : {
            block16 : {
                block15 : {
                    var15_4 = b.class;
                    // MONITORENTER : com.mbridge.msdk.mbnative.d.b.class
                    if (var0 == null) {
                        // MONITOREXIT : var15_4
                        return;
                    }
                    var5_5 = d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
                    if (var5_5 != null) {
                        var6_6 = var5_5.av() == 1;
                    }
                    break block15;
                    var7_7 = var6_6;
                    break block16;
                }
                var7_7 = true;
            }
            if (var0.isReport()) ** GOTO lbl27
            var0.setReport(true);
            b.a(var0, var1_1, var2_2);
            b.a(var0, var1_1, var2_2, var3_3, var7_7);
            var11_8 = b.a(var0);
            if (var11_8 != null && var11_8.size() != 0) break block17;
            do {
                b.b(var0, var1_1, var2_2);
lbl27: // 2 sources:
                if (var3_3 != null && !(var8_12 = var0.isCallBackImpression())) {
                    if (!var7_7) {
                        try {
                            var3_3.onLoggingImpression(var0.getType());
                        }
                        catch (Exception var9_13) {
                            Log.e((String)"NativeReportUtils", (String)var9_13.getMessage());
                        }
                    }
                    var0.setCallBackImpression(true);
                }
                // MONITOREXIT : var15_4
                return;
                break;
            } while (true);
        }
        var12_9 = 0;
        do {
            if (var12_9 >= var11_8.size()) ** continue;
            var13_10 = (String)var11_8.get(var12_9);
            if (!TextUtils.isEmpty((CharSequence)var13_10)) {
                var14_11 = var12_9;
                com.mbridge.msdk.click.a.a((Context)var1_1, (CampaignEx)var0, (String)var2_2, (String)var13_10, (boolean)false, (boolean)false);
            } else {
                var14_11 = var12_9;
            }
            var12_9 = var14_11 + 1;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(CampaignEx campaignEx, Context context, String string, com.mbridge.msdk.mbnative.c.a a2, boolean bl) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            boolean bl2;
            if (!TextUtils.isEmpty((CharSequence)campaignEx.getOnlyImpressionURL()) && NativeController.c != null && !(bl2 = NativeController.c.containsKey((Object)campaignEx.getOnlyImpressionURL()))) {
                if (bl && a2 != null && campaignEx != null) {
                    try {
                        a2.onLoggingImpression(campaignEx.getAdType());
                    }
                    catch (Exception exception) {
                        Log.e((String)"NativeReportUtils", (String)exception.getMessage());
                    }
                }
                NativeController.c.put((Object)campaignEx.getOnlyImpressionURL(), (Object)System.currentTimeMillis());
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)campaignEx.getOnlyImpressionURL(), (boolean)false, (boolean)true, (int)a.h);
            }
            // ** MonitorExit[var10_5] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void b(CampaignEx campaignEx, Context context, String string) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (campaignEx == null) return;
            List list = campaignEx.getPv_urls();
            if (list == null) return;
            try {
                if (list.size() <= 0) return;
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)((String)iterator.next()), (boolean)false, (boolean)true);
                }
                return;
            }
            catch (Throwable throwable) {
                aa.a((String)"NativeReportUtils", (String)throwable.getMessage());
                return;
            }
        }
    }

}

