/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.g
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.d.a
 *  com.mbridge.msdk.foundation.tools.ak
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbanner.common.util;

import android.content.Context;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.g;
import com.mbridge.msdk.foundation.same.a.d;
import com.mbridge.msdk.foundation.same.d.a;
import com.mbridge.msdk.foundation.tools.ak;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class BannerUtils {
    private static final String TAG = "BannerUtils";

    private static List<a> fillIdInList(List<a> arrayList, List<CampaignEx> list) {
        Class<BannerUtils> class_ = BannerUtils.class;
        synchronized (BannerUtils.class) {
            if (list != null) {
                if (list.size() > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx == null) continue;
                        a a2 = new a(campaignEx.getId(), campaignEx.getCreativeId());
                        if (arrayList.size() >= 20) {
                            arrayList.remove(0);
                        }
                        arrayList.add((Object)a2);
                    }
                }
            }
            return arrayList;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getCloseIds(String string) {
        if (d.b == null) return "";
        Map map = d.b;
        if (!ak.b((String)string)) return "";
        if (!map.containsKey((Object)string)) return "";
        List list = (List)map.get((Object)string);
        if (list == null) return "";
        if (list.size() <= 0) return "";
        JSONArray jSONArray = new JSONArray();
        int n2 = 0;
        do {
            if (n2 >= list.size()) break;
            JSONObject jSONObject = new JSONObject();
            a a2 = (a)list.get(n2);
            jSONObject.put("cid", (Object)a2.a());
            jSONObject.put("crid", a2.c());
            jSONArray.put((Object)jSONObject);
            ++n2;
        } while (true);
        try {
            return jSONArray.toString();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return "";
    }

    public static void inserCloseId(String string, List<CampaignEx> list) {
        Map map = d.b;
        if (map != null && list != null && list.size() > 0) {
            if (ak.b((String)string)) {
                if (map.containsKey((Object)string)) {
                    map.put((Object)string, BannerUtils.fillIdInList((List<a>)((List)map.get((Object)string)), list));
                } else {
                    map.put((Object)string, BannerUtils.fillIdInList((List<a>)new ArrayList(), list));
                }
            }
            d.b = map;
        }
    }

    /*
     * Exception decompiling
     */
    public static CampaignEx managerCampaignEX(String var0, CampaignEx var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static void uisList(Context context, List<CampaignEx> list) {
        if (context != null && list != null) {
            if (list.size() == 0) {
                return;
            }
            k k2 = k.a((com.mbridge.msdk.foundation.db.g)h.a((Context)context));
            for (int i2 = 0; i2 < list.size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)list.get(i2);
                if (k2 == null || k2.a(campaignEx.getId())) continue;
                g g2 = new g();
                g2.a(campaignEx.getId());
                g2.a(campaignEx.getFca());
                g2.b(campaignEx.getFcb());
                g2.d(0);
                g2.c(0);
                g2.a(System.currentTimeMillis());
                k2.a(g2);
            }
        }
    }
}

