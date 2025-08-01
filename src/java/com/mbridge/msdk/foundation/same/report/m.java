/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.e
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ThreadFactory
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.e.a;
import com.mbridge.msdk.e.a.a.g;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.f;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.same.report.c;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.i;
import com.mbridge.msdk.foundation.same.report.t;
import com.mbridge.msdk.foundation.same.report.u;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.out.MBridgeIds;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONObject;

public class m {
    private static volatile m a;
    private String b = "";
    private ConcurrentHashMap<String, Map<String, String>> c = new ConcurrentHashMap();
    private ConcurrentHashMap<String, c> d = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Map<String, String>> e = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Map<String, Map<String, String>>> f = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Map<String, String>> g = new ConcurrentHashMap();
    private ConcurrentHashMap<String, Map<String, com.mbridge.msdk.foundation.entity.e>> h = new ConcurrentHashMap();
    private ConcurrentHashMap<String, String> i = new ConcurrentHashMap();
    private Executor j = Executors.newSingleThreadExecutor((ThreadFactory)new ThreadFactory(){

        public final Thread newThread(Runnable runnable) {
            Thread thread = Executors.defaultThreadFactory().newThread(runnable);
            thread.setName("mb-common-report-thread");
            return thread;
        }
    });
    private volatile com.mbridge.msdk.e.m k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static m a() {
        if (a != null) return a;
        Class<m> class_ = m.class;
        synchronized (m.class) {
            if (a != null) return a;
            a = new m();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    private void a(String string2, b b2) {
        if (this.d.containsKey((Object)string2)) {
            c c2 = (c)this.d.get((Object)string2);
            if (c2 != null) {
                c2.a(b2);
                return;
            }
        } else {
            c c3 = new c();
            c3.a(b2);
            this.d.put((Object)string2, (Object)c3);
        }
    }

    private void a(String string2, String string3, Map<String, String> map, boolean bl) {
        this.a(string2, string3, map, bl, 0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(String var1_1, String var2_2, Map<String, String> var3_3, boolean var4_4, int var5_5) {
        if (TextUtils.isEmpty((CharSequence)var2_2)) {
            this.b(var1_1, (Map<String, String>)var3_3);
            return;
        }
        if (var3_3 == null) {
            var3_3 = new HashMap();
        }
        if (var5_5 == 1) ** GOTO lbl16
        try {
            block37 : {
                var25_6 = this.g;
                var8_7 = null;
                if (var25_6 != null) {
                    var26_8 = var25_6.containsKey((Object)var2_2);
                    var8_7 = null;
                    if (var26_8) {
                        var8_7 = (Map)this.g.get((Object)var2_2);
                    }
                }
                break block37;
lbl16: // 1 sources:
                var7_9 = this.e;
                var8_7 = null;
                if (var7_9 != null) {
                    var9_10 = var7_9.containsKey((Object)var2_2);
                    var8_7 = null;
                    if (var9_10) {
                        var8_7 = (Map)this.e.get((Object)var2_2);
                    }
                }
            }
            if (var8_7 != null) {
                var3_3.putAll(var8_7);
            }
            if ((var10_11 = this.f.containsKey((Object)var2_2)) && (var22_12 = (Map)this.f.get((Object)var2_2)) != null) {
                if ((var22_12.containsKey((Object)"2000127") || var22_12.containsKey((Object)"2000048") || var22_12.containsKey((Object)"2000152")) && (var23_13 = (Map)var22_12.get((Object)var1_1)) != null) {
                    var3_3.putAll(var23_13);
                }
                if ((var24_14 = (Map)var22_12.get((Object)"0")) != null && !var24_14.isEmpty()) {
                    var3_3.putAll(var24_14);
                }
            }
            if ((var11_15 = this.b(var1_1, var2_2)) == null) {
                return;
            }
            var11_15.a((Map<String, String>)var3_3);
            if ((var1_1.equals((Object)"2000127") || var1_1.equals((Object)"2000128") || var1_1.equals((Object)"2000129") || var1_1.equals((Object)"2000130") || var1_1.equals((Object)"2000137")) && this.e.containsKey((Object)var2_2)) {
                var20_16 = (Map)this.e.get((Object)var2_2);
                if (var11_15 != null && var20_16 != null) {
                    var11_15.a((Map<String, String>)var20_16);
                }
            }
            var11_15.b(var4_4);
            if (var1_1.equals((Object)"2000047") || var1_1.equals((Object)"2000048")) {
                var11_15.a(true);
            }
            if ((var15_17 = var11_15.a()) == null) {
                return;
            }
            if (var1_1.equals((Object)"2000127")) {
                this.a(var2_2, var15_17);
            }
            if ((var16_18 = this.d) != null && var16_18.containsKey((Object)var2_2)) {
                var17_19 = (c)this.d.get((Object)var2_2);
                if (var17_19 != null) {
                    var18_20 = var1_1.equals((Object)"2000125");
                    if (var18_20) {
                        var17_19.a(var15_17, "2000123", false, false).b();
                    } else if (var1_1.equals((Object)"2000126")) {
                        var17_19.a(var15_17, "2000125", false, true).b();
                    } else if (var1_1.equals((Object)"2000127")) {
                        var17_19.a(var15_17, "2000123", false, false).b();
                    } else {
                        var19_21 = var1_1.equals((Object)"2000133");
                        if (var19_21) {
                            var17_19.a(var15_17, "2000154", false, true).b();
                        } else if (var1_1.equals((Object)"2000047")) {
                            var17_19.a(var15_17, "2000123", false, true).b();
                        } else if (var1_1.equals((Object)"2000048")) {
                            var17_19.a(var15_17, "2000123", false, true).b();
                        } else if (var1_1.equals((Object)"2000154")) {
                            var17_19.a(var15_17, "2000127", false, false).b();
                        } else if (var1_1.equals((Object)"2000155")) {
                            var17_19.a(var15_17, "2000154", false, true).b();
                        } else {
                            var15_17.b();
                        }
                    }
                }
            } else {
                var15_17.b();
            }
            if ("2000151".equals((Object)var1_1) == false) return;
            this.b(var2_2);
            return;
        }
        catch (Exception var6_22) {
            aa.a("MetricsReportUtil", var6_22.getMessage());
        }
    }

    private boolean a(String string2) {
        String string3;
        block6 : {
            block5 : {
                block4 : {
                    ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.c;
                    if (concurrentHashMap == null) break block4;
                    if (!concurrentHashMap.containsKey((Object)string2)) break block4;
                    Map map = (Map)this.c.get((Object)string2);
                    if (map == null) break block5;
                    try {
                        string3 = (String)map.get((Object)"adtp");
                        break block6;
                    }
                    catch (Exception exception) {
                        aa.d("MetricsReportUtil", exception.getMessage());
                    }
                }
                return false;
            }
            string3 = "";
        }
        return this.c(string3, "");
    }

    private b.a b(String string2, String string3) {
        HashMap hashMap = new HashMap();
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.c;
        b.a a2 = null;
        if (concurrentHashMap != null) {
            boolean bl = concurrentHashMap.containsKey((Object)string3);
            a2 = null;
            if (bl) {
                String string4;
                String string5;
                Map map = (Map)this.c.get((Object)string3);
                if (map != null) {
                    String string6 = (String)map.get((Object)"unitId");
                    String string7 = (String)map.get((Object)"adtp");
                    hashMap.putAll(map);
                    string5 = string6;
                    string4 = string7;
                } else {
                    string5 = null;
                    string4 = null;
                }
                a2 = this.b(string2, string3, "", string5, string4, (Map<String, String>)hashMap);
            }
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private b.a b(String string2, String string3, String string4, String string5, String string6, Map<String, String> map) {
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        boolean bl = TextUtils.isEmpty((CharSequence)string2);
        b.a a2 = null;
        if (!bl) {
            if (context == null) {
                return null;
            }
            try {
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap;
                String string7 = com.mbridge.msdk.foundation.controller.b.d().h();
                HashMap hashMap = new HashMap();
                long l2 = System.currentTimeMillis();
                hashMap.put((Object)"ts", (Object)String.valueOf((long)l2));
                HashMap hashMap2 = new HashMap();
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.e;
                if (concurrentHashMap2 != null) {
                    hashMap2 = (Map)concurrentHashMap2.get((Object)string3);
                }
                if ((hashMap2 == null || hashMap2.size() == 0) && (concurrentHashMap = this.g) != null) {
                    hashMap2 = (Map)concurrentHashMap.get((Object)string3);
                }
                String string8 = "";
                if (hashMap2 != null && hashMap2.size() > 0 && hashMap2.containsKey((Object)"lrid")) {
                    string8 = (String)hashMap2.get((Object)"lrid");
                }
                if (TextUtils.isEmpty((CharSequence)string8)) {
                    hashMap.put((Object)"lrid", (Object)string3);
                } else {
                    hashMap.put((Object)"lrid", (Object)string8);
                }
                b.a a3 = b.a(string2, string4).a(context).d(string5).b(string7).e(string6).a(string2).c(this.b).b(l2).a(this.j).a((Map<String, String>)hashMap).a(map);
                if (a3 == null) {
                    return null;
                }
                a2 = a3;
            }
            catch (Exception exception) {
                aa.a("MetricsReportUtil", exception.getMessage());
            }
            if (a2 != null) {
                a2.a(map);
            }
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(CampaignEx campaignEx) {
        if (campaignEx == null) return;
        try {
            if (TextUtils.isEmpty((CharSequence)campaignEx.getCurrentLRid())) {
                return;
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = this.c;
            if (concurrentHashMap == null || concurrentHashMap.containsKey((Object)campaignEx.getCurrentLRid())) return;
            {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"unitId", (Object)campaignEx.getCampaignUnitId());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(campaignEx.getAdType());
                stringBuilder.append("");
                hashMap.put((Object)"adtp", (Object)stringBuilder.toString());
                String string2 = campaignEx.isBidCampaign() ? "1" : "0";
                hashMap.put((Object)"hb", (Object)string2);
                if (!TextUtils.isEmpty((CharSequence)campaignEx.getBidToken())) {
                    hashMap.put((Object)"bid_tk", (Object)campaignEx.getBidToken());
                }
                this.c.put((Object)campaignEx.getCurrentLRid(), (Object)hashMap);
                return;
            }
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return;
            exception.printStackTrace();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        try {
            ConcurrentHashMap<String, c> concurrentHashMap;
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2;
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap3;
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap4;
            ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap5 = this.f;
            if (concurrentHashMap5 != null && concurrentHashMap5.containsKey((Object)string2)) {
                this.f.remove((Object)string2);
            }
            if ((concurrentHashMap2 = this.c) != null && concurrentHashMap2.containsKey((Object)string2)) {
                this.c.remove((Object)string2);
            }
            if ((concurrentHashMap = this.d) != null && concurrentHashMap.containsKey((Object)string2)) {
                this.d.remove((Object)string2);
            }
            if ((concurrentHashMap4 = this.e) != null && concurrentHashMap4.containsKey((Object)string2)) {
                this.e.remove((Object)string2);
            }
            if ((concurrentHashMap3 = this.g) == null) return;
            if (!concurrentHashMap3.containsKey((Object)string2)) return;
            this.g.remove((Object)string2);
            return;
        }
        catch (Exception exception) {
            aa.d("MetricsReportUtil", exception.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(String string2, Map<String, String> map) {
        if (map == null) return;
        {
            try {
                String string3;
                ConcurrentHashMap<String, String> concurrentHashMap;
                String string4;
                boolean bl;
                if (!map.containsKey((Object)"unit_id") || !this.c(string3 = !(bl = TextUtils.isEmpty((CharSequence)(string4 = (String)map.get((Object)"unit_id")))) && (concurrentHashMap = this.i) != null && concurrentHashMap.containsKey((Object)string4) ? (String)this.i.get((Object)string4) : "", "")) return;
                {
                    map.remove((Object)"unit_id");
                    this.b(string2, "", string4, string3, map);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(String string2, String string3) {
        block7 : {
            block6 : {
                block5 : {
                    try {
                        if (TextUtils.isEmpty((CharSequence)string3)) break block5;
                        if (string3.equals((Object)"bid")) return true;
                        if (string3.equals((Object)"buyer_id")) return true;
                        if (string3.equals((Object)"roas")) return true;
                        if (!string3.equals((Object)"InitSDK")) break block5;
                        return true;
                    }
                    catch (Exception exception) {
                        aa.d("MetricsReportUtil", exception.getMessage());
                        return false;
                    }
                }
                if (!TextUtils.isEmpty((CharSequence)string2)) break block6;
                return false;
            }
            int n2 = Integer.parseInt((String)string2);
            if (n2 == 94) return ac.a().a("r_l_b_m_t_r_i", true);
            if (n2 == 279) return ac.a().a("r_l_b_m_t_r_i", true);
            if (n2 == 296) break block7;
            if (n2 == 287) return ac.a().a("r_l_b_m_t_r_i", true);
            if (n2 == 288) return ac.a().a("r_l_b_m_t_r_i", true);
            return false;
        }
        return ac.a().a("r_l_b_m_t_b", false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private w e() {
        int n2 = ac.a().a("metrics", "t_m_e_t", ac.a().a("t_m_e_t", 604800000));
        int n3 = ac.a().a("metrics", "t_m_e_s", ac.a().a("t_m_e_s", 50));
        int n4 = ac.a().a("metrics", "t_m_r_c", ac.a().a("t_m_r_c", 50));
        int n5 = ac.a().a("metrics", "t_m_t", ac.a().a("t_m_t", 15000));
        int n6 = ac.a().a("metrics", "t_m_r_t_s", ac.a().a("t_m_r_t_s", 2));
        int n7 = ac.a().a("metrics", "t_r_t", ac.a().a("t_r_t", 0));
        if (n7 != 0 && n7 != 1) {
            n7 = 0;
        }
        try {
            w.a a2 = new w.a().e(n2).a(n3).d(n4).b(n5).c(n6).a(new i()).a(h.a()).a(new u());
            o o2 = n7 == 1 ? new o(new t(2), d.a().h, d.a().l) : new o(new g(), DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS, 0);
            w.a a3 = a2.a(n7, o2);
            a.a = MBridgeConstans.DEBUG;
            return a3.a();
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("configTrackManager error: ");
            stringBuilder.append(exception.getMessage());
            aa.d("EventLibraryReport", stringBuilder.toString());
            return null;
        }
    }

    public final com.mbridge.msdk.foundation.entity.e a(String string2, String string3) {
        Map map;
        ConcurrentHashMap<String, Map<String, com.mbridge.msdk.foundation.entity.e>> concurrentHashMap = this.h;
        if (concurrentHashMap != null && concurrentHashMap.containsKey((Object)string2) && (map = (Map)this.h.get((Object)string2)) != null && map.containsKey((Object)string3)) {
            return (com.mbridge.msdk.foundation.entity.e)map.get((Object)string3);
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Map<String, String> a(List<CampaignEx> list) {
        String string2 = "ec_temp_id";
        String string3 = "endcard_crid";
        String string4 = "video_crid";
        String string5 = "vtid";
        String string6 = "crid";
        HashMap hashMap = new HashMap();
        try {
            for (CampaignEx campaignEx : list) {
                CampaignEx.c c2;
                String string7;
                int n2;
                if (campaignEx == null) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("");
                hashMap.put((Object)"rid", (Object)stringBuilder.toString());
                if (campaignEx.getMof_tplid() != 0) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(campaignEx.getMof_tplid());
                    stringBuilder2.append("");
                    hashMap.put((Object)"stid", (Object)stringBuilder2.toString());
                }
                if ((c2 = campaignEx.getRewardTemplateMode()) != null && c2.b() != 0) {
                    if (hashMap.containsKey((Object)string5)) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append((String)hashMap.get((Object)string5));
                        stringBuilder3.append(",");
                        stringBuilder3.append(c2.b());
                        hashMap.put((Object)string5, (Object)stringBuilder3.toString());
                    } else {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(c2.b());
                        stringBuilder4.append("");
                        hashMap.put((Object)string5, (Object)stringBuilder4.toString());
                    }
                }
                if (campaignEx.getCreativeId() != 0L) {
                    if (hashMap.containsKey((Object)string6)) {
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append((String)hashMap.get((Object)string6));
                        stringBuilder5.append(",");
                        stringBuilder5.append(campaignEx.getCreativeId());
                        hashMap.put((Object)string6, (Object)stringBuilder5.toString());
                    } else {
                        StringBuilder stringBuilder6 = new StringBuilder();
                        stringBuilder6.append(campaignEx.getCreativeId());
                        stringBuilder6.append("");
                        hashMap.put((Object)string6, (Object)stringBuilder6.toString());
                    }
                }
                if (campaignEx.getVidCrtvId() != 0L) {
                    if (hashMap.containsKey((Object)string4)) {
                        StringBuilder stringBuilder7 = new StringBuilder();
                        stringBuilder7.append((String)hashMap.get((Object)string4));
                        stringBuilder7.append(",");
                        stringBuilder7.append(campaignEx.getVidCrtvId());
                        hashMap.put((Object)string4, (Object)stringBuilder7.toString());
                    } else {
                        StringBuilder stringBuilder8 = new StringBuilder();
                        stringBuilder8.append(campaignEx.getVidCrtvId());
                        stringBuilder8.append("");
                        hashMap.put((Object)string4, (Object)stringBuilder8.toString());
                    }
                }
                if (campaignEx.getEcCrtvId() != 0L) {
                    if (hashMap.containsKey((Object)string3)) {
                        StringBuilder stringBuilder9 = new StringBuilder();
                        stringBuilder9.append((String)hashMap.get((Object)string3));
                        stringBuilder9.append(",");
                        stringBuilder9.append(campaignEx.getEcCrtvId());
                        hashMap.put((Object)string3, (Object)stringBuilder9.toString());
                    } else {
                        StringBuilder stringBuilder10 = new StringBuilder();
                        stringBuilder10.append(campaignEx.getEcCrtvId());
                        stringBuilder10.append("");
                        hashMap.put((Object)string3, (Object)stringBuilder10.toString());
                    }
                }
                if (campaignEx.getEcTemplateId() != 0L) {
                    if (hashMap.containsKey((Object)string2)) {
                        StringBuilder stringBuilder11 = new StringBuilder();
                        stringBuilder11.append((String)hashMap.get((Object)string2));
                        stringBuilder11.append(",");
                        stringBuilder11.append(campaignEx.getEcTemplateId());
                        hashMap.put((Object)string2, (Object)stringBuilder11.toString());
                    } else {
                        StringBuilder stringBuilder12 = new StringBuilder();
                        stringBuilder12.append(campaignEx.getEcTemplateId());
                        stringBuilder12.append("");
                        hashMap.put((Object)string2, (Object)stringBuilder12.toString());
                    }
                }
                boolean bl = campaignEx.isDynamicView();
                String string8 = string2;
                String string9 = string3;
                String string10 = "1";
                String string11 = string4;
                String string12 = string5;
                String string13 = string6;
                if (bl) {
                    if (!TextUtils.isEmpty((CharSequence)campaignEx.getMof_template_url())) {
                        hashMap.put((Object)"sdyv", (Object)string10);
                    }
                    if (hashMap.containsKey((Object)"vdyv")) {
                        StringBuilder stringBuilder13 = new StringBuilder();
                        stringBuilder13.append((String)hashMap.get((Object)"vdyv"));
                        stringBuilder13.append(",1");
                        hashMap.put((Object)"vdyv", (Object)stringBuilder13.toString());
                    } else {
                        hashMap.put((Object)"vdyv", (Object)string10);
                    }
                    boolean bl2 = af.j(campaignEx.getendcard_url());
                    if (hashMap.containsKey((Object)"edyv")) {
                        if (bl2) {
                            StringBuilder stringBuilder14 = new StringBuilder();
                            stringBuilder14.append((String)hashMap.get((Object)"edyv"));
                            stringBuilder14.append(",2");
                            hashMap.put((Object)"edyv", (Object)stringBuilder14.toString());
                        } else {
                            StringBuilder stringBuilder15 = new StringBuilder();
                            stringBuilder15.append((String)hashMap.get((Object)"edyv"));
                            stringBuilder15.append(",1");
                            hashMap.put((Object)"edyv", (Object)stringBuilder15.toString());
                        }
                    } else if (bl2) {
                        hashMap.put((Object)"edyv", (Object)"2");
                    } else {
                        hashMap.put((Object)"edyv", (Object)string10);
                    }
                } else {
                    if (!TextUtils.isEmpty((CharSequence)campaignEx.getMof_template_url())) {
                        hashMap.put((Object)"sdyv", (Object)"2");
                    }
                    if (hashMap.containsKey((Object)"vdyv")) {
                        StringBuilder stringBuilder16 = new StringBuilder();
                        stringBuilder16.append((String)hashMap.get((Object)"vdyv"));
                        stringBuilder16.append(",2");
                        hashMap.put((Object)"vdyv", (Object)stringBuilder16.toString());
                    } else {
                        hashMap.put((Object)"vdyv", (Object)"2");
                    }
                    if (hashMap.containsKey((Object)"edyv")) {
                        StringBuilder stringBuilder17 = new StringBuilder();
                        stringBuilder17.append((String)hashMap.get((Object)"edyv"));
                        stringBuilder17.append(",2");
                        hashMap.put((Object)"edyv", (Object)stringBuilder17.toString());
                    } else {
                        hashMap.put((Object)"edyv", (Object)"2");
                    }
                }
                if (!TextUtils.isEmpty((CharSequence)campaignEx.getExt_data())) {
                    JSONObject jSONObject = new JSONObject(campaignEx.getExt_data());
                    boolean bl3 = hashMap.containsKey((Object)"dspid");
                    if (bl3) {
                        StringBuilder stringBuilder18 = new StringBuilder();
                        stringBuilder18.append((String)hashMap.get((Object)"dspid"));
                        stringBuilder18.append(",");
                        stringBuilder18.append(jSONObject.optString("par_dspid"));
                        hashMap.put((Object)"dspid", (Object)stringBuilder18.toString());
                    } else {
                        hashMap.put((Object)"dspid", (Object)jSONObject.optString("par_dspid"));
                    }
                }
                if ((n2 = campaignEx.getPlayable_ads_without_video()) == 2) {
                    if (hashMap.containsKey((Object)"only_ec")) {
                        StringBuilder stringBuilder19 = new StringBuilder();
                        stringBuilder19.append((String)hashMap.get((Object)"only_ec"));
                        stringBuilder19.append(",2");
                        hashMap.put((Object)"only_ec", (Object)stringBuilder19.toString());
                    } else {
                        hashMap.put((Object)"only_ec", (Object)"2");
                    }
                } else if (hashMap.containsKey((Object)"only_ec")) {
                    StringBuilder stringBuilder20 = new StringBuilder();
                    stringBuilder20.append((String)hashMap.get((Object)"only_ec"));
                    stringBuilder20.append(",1");
                    hashMap.put((Object)"only_ec", (Object)stringBuilder20.toString());
                } else {
                    hashMap.put((Object)"only_ec", (Object)string10);
                }
                if (!TextUtils.isEmpty((CharSequence)campaignEx.getExpIds())) {
                    hashMap.put((Object)"exp_ids", (Object)campaignEx.getExpIds());
                }
                if (hashMap.containsKey((Object)"cid")) {
                    StringBuilder stringBuilder21 = new StringBuilder();
                    stringBuilder21.append((String)hashMap.get((Object)"cid"));
                    stringBuilder21.append(",");
                    stringBuilder21.append(campaignEx.getId());
                    hashMap.put((Object)"cid", (Object)stringBuilder21.toString());
                } else {
                    hashMap.put((Object)"cid", (Object)campaignEx.getId());
                }
                if (hashMap.containsKey((Object)"rid_n")) {
                    StringBuilder stringBuilder22 = new StringBuilder();
                    stringBuilder22.append((String)hashMap.get((Object)"rid_n"));
                    stringBuilder22.append(",");
                    stringBuilder22.append(campaignEx.getRequestIdNotice());
                    hashMap.put((Object)"rid_n", (Object)stringBuilder22.toString());
                } else {
                    hashMap.put((Object)"rid_n", (Object)campaignEx.getRequestIdNotice());
                }
                StringBuilder stringBuilder23 = new StringBuilder();
                stringBuilder23.append(campaignEx.getBidToken());
                stringBuilder23.append("");
                hashMap.put((Object)"bid_tk", (Object)stringBuilder23.toString());
                if (!campaignEx.isBidCampaign()) {
                    string10 = "0";
                }
                hashMap.put((Object)"hb", (Object)string10);
                StringBuilder stringBuilder24 = new StringBuilder();
                stringBuilder24.append(campaignEx.getAdSpaceT());
                stringBuilder24.append("");
                hashMap.put((Object)"adspace_t", (Object)stringBuilder24.toString());
                hashMap.put((Object)"n_rid", (Object)campaignEx.getNRid());
                hashMap.put((Object)"n_lrid", (Object)campaignEx.getNLRid());
                hashMap.put((Object)"lrid", (Object)campaignEx.getLocalRequestId());
                if (com.mbridge.msdk.foundation.controller.b.c != null && !TextUtils.isEmpty((CharSequence)(string7 = (String)com.mbridge.msdk.foundation.controller.b.c.get((Object)campaignEx.getCampaignUnitId())))) {
                    hashMap.put((Object)"u_stid", (Object)string7);
                }
                string2 = string8;
                string3 = string9;
                string4 = string11;
                string5 = string12;
                string6 = string13;
            }
            return hashMap;
        }
        catch (Exception exception) {
            aa.a("MetricsReportUtil", exception.getMessage());
        }
        return hashMap;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void a(Context var1_1, String var2_2, String var3_3, String var4_4, String var5_5, int var6_6) {
        block10 : {
            var7_7 = m.a().d();
            if (var7_7 == null) {
                return;
            }
            if (!var7_7.a("2000105")) {
                aa.a("MetricsReportUtil", "reportClickImpException can not track");
                return;
            }
            var8_8 = new JSONObject();
            var10_9 = TextUtils.isEmpty((CharSequence)var3_3);
            if (var10_9) {
                var8_8.put("url", (Object)"");
            } else {
                var8_8.put("url", (Object)URLEncoder.encode((String)var3_3, (String)"utf-8"));
            }
            var8_8.put("type", var6_6);
            if (!TextUtils.isEmpty((CharSequence)var4_4)) {
                var8_8.put("rid", (Object)var4_4);
            }
            if (TextUtils.isEmpty((CharSequence)var5_5)) break block10;
            var8_8.put("rid_n", (Object)var5_5);
            {
                catch (Exception var9_12) {
                    aa.d("MetricsReportUtil", var9_12.getMessage());
                    return;
                }
            }
        }
        try {
            var16_10 = var7_7.f();
            var8_8.put("track_time", var16_10[0]);
            var8_8.put("track_count", var16_10[1]);
            var8_8.put("session_id", (Object)var7_7.b());
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            var8_8.put("reason", (Object)URLEncoder.encode((String)var2_2, (String)"utf-8"));
            var15_11 = new e("2000105");
            var15_11.a(var8_8);
            var15_11.b(0);
            var15_11.a(0);
            var15_11.a(h.b());
            var7_7.a(var15_11);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            Map map;
            this.b(campaignEx);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(campaignEx.getAdType());
            stringBuilder.append("");
            if (!this.c(stringBuilder.toString(), "")) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((Object)campaignEx);
            Map<String, String> map2 = this.a((List<CampaignEx>)arrayList);
            if (this.g.containsKey((Object)campaignEx.getCurrentLRid()) && (map = (Map)this.g.get((Object)campaignEx.getCurrentLRid())) != null && map.size() > 0) {
                map.putAll(map2);
                this.g.put((Object)campaignEx.getCurrentLRid(), (Object)map);
                return;
            }
            this.g.put((Object)campaignEx.getCurrentLRid(), map2);
            return;
        }
        catch (Exception exception) {
            aa.d("MetricsReportUtil", exception.getMessage());
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(CampaignEx var1, Context var2, String var3, String var4, boolean var5, String var6, String var7, long var8, String var10) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl145.1 : ALOAD_1 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(n n2, CampaignEx campaignEx) {
        if (n2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2.C());
        stringBuilder.append("");
        hashMap.put((Object)"result", (Object)stringBuilder.toString());
        boolean bl = TextUtils.isEmpty((CharSequence)n2.x());
        String string2 = "0";
        if (!bl && !n2.x().equals((Object)string2)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(n2.x());
            stringBuilder2.append("");
            hashMap.put((Object)"duration", (Object)stringBuilder2.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)n2.n())) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(n2.n());
            stringBuilder3.append("");
            hashMap.put((Object)"rus_rid", (Object)stringBuilder3.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)n2.m())) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(n2.m());
            stringBuilder4.append("");
            hashMap.put((Object)"rs_rid", (Object)stringBuilder4.toString());
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(n2.w());
        stringBuilder5.append("");
        hashMap.put((Object)"reason", (Object)stringBuilder5.toString());
        hashMap.put((Object)"endcard_url", (Object)n2.g());
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(n2.z());
        stringBuilder6.append("");
        hashMap.put((Object)"network_type", (Object)stringBuilder6.toString());
        hashMap.put((Object)"network_str", (Object)n2.A());
        hashMap.put((Object)"rid_n", (Object)n2.p());
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(n2.r());
        stringBuilder7.append("");
        hashMap.put((Object)"cid", (Object)stringBuilder7.toString());
        if (n2.s().equals((Object)"2000022")) {
            hashMap.put((Object)"image_url", (Object)n2.e());
            hashMap.put((Object)"template_url", (Object)n2.j());
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append(n2.u());
            stringBuilder8.append("");
            hashMap.put((Object)"video_length", (Object)stringBuilder8.toString());
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append(n2.y());
            stringBuilder9.append("");
            hashMap.put((Object)"video_size", (Object)stringBuilder9.toString());
            hashMap.put((Object)"video_url", (Object)n2.f());
        } else {
            boolean bl2 = n2.s().equals((Object)"2000043");
            if (bl2) {
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append(n2.k());
                stringBuilder10.append("");
                hashMap.put((Object)"mraid_type", (Object)stringBuilder10.toString());
                StringBuilder stringBuilder11 = new StringBuilder();
                stringBuilder11.append(n2.h());
                stringBuilder11.append("");
                hashMap.put((Object)"type", (Object)stringBuilder11.toString());
            } else if (n2.s().equals((Object)"2000045")) {
                StringBuilder stringBuilder12 = new StringBuilder();
                stringBuilder12.append(n2.d());
                stringBuilder12.append("");
                hashMap.put((Object)"type", (Object)stringBuilder12.toString());
                if (n2.d() == 1 || n2.d() == 2) {
                    hashMap.remove((Object)"duration");
                }
            }
        }
        String string3 = n2.s();
        try {
            String string4 = campaignEx.getCurrentLRid();
            String string5 = campaignEx.getCampaignUnitId();
            int n3 = campaignEx.getAdType();
            if (campaignEx.isBidCampaign()) {
                string2 = "1";
            }
            hashMap.put((Object)"hb", (Object)string2);
            hashMap.put((Object)"bid_tk", (Object)campaignEx.getBidToken());
            ArrayList arrayList = new ArrayList();
            arrayList.add((Object)campaignEx);
            Map<String, String> map = this.a((List<CampaignEx>)arrayList);
            if (map != null) {
                hashMap.putAll(map);
            }
            StringBuilder stringBuilder13 = new StringBuilder();
            stringBuilder13.append(n3);
            stringBuilder13.append("");
            b.a a2 = this.b(string3, string4, "", string5, stringBuilder13.toString(), (Map<String, String>)hashMap);
            if (a2 == null) return;
            b b2 = a2.a();
            if (b2 == null) return;
            b2.b();
            return;
        }
        catch (Exception exception) {
            try {
                aa.d("MetricsReportUtil", exception.getMessage());
                return;
            }
            catch (Exception exception2) {
                if (!MBridgeConstans.DEBUG) return;
                exception2.printStackTrace();
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void a(String var1_1, CampaignEx var2_2, Map<String, String> var3_3) {
        if (var2_2 == null) {
            return;
        }
        var4_4 = new StringBuilder();
        var4_4.append(var2_2.getAdType());
        var4_4.append("");
        if (!this.c(var4_4.toString(), "")) {
            return;
        }
        if (var3_3 == null) ** GOTO lbl13
        try {
            if (var3_3.containsKey((Object)"update")) {
                this.a(var2_2);
                var3_3.remove((Object)"update");
            }
lbl13: // 4 sources:
            if (TextUtils.isEmpty((CharSequence)var2_2.getCurrentLRid())) {
                var8_5 = var2_2.getCampaignUnitId();
                var9_6 = new StringBuilder();
                var9_6.append(var2_2.getAdType());
                var9_6.append("");
                this.b(var1_1, "", var8_5, var9_6.toString(), var3_3);
                return;
            }
            this.a(var1_1, var2_2.getCurrentLRid(), var3_3, false);
            return;
        }
        catch (Exception var7_7) {
            aa.a("MetricsReportUtil", var7_7.getMessage());
            return;
        }
    }

    public final void a(String string2, com.mbridge.msdk.foundation.entity.e e2) {
        String string3;
        if (e2 == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "unknown_unit_id";
        }
        if (this.h == null) {
            this.h = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty((CharSequence)(string3 = e2.d()))) {
            return;
        }
        if (!this.h.containsKey((Object)string2)) {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)string3, (Object)e2);
            this.h.put((Object)string2, (Object)hashMap);
            return;
        }
        Map map = (Map)this.h.get((Object)string2);
        if (map == null) {
            map = new HashMap();
        }
        if (map.size() >= 200) {
            map.clear();
        }
        map.put((Object)string3, (Object)e2);
    }

    public final void a(String string2, MBridgeIds mBridgeIds, Map<String, String> map) {
        if (mBridgeIds != null && !TextUtils.isEmpty((CharSequence)mBridgeIds.getLocalRequestId())) {
            if (!this.a(mBridgeIds.getLocalRequestId())) {
                return;
            }
            this.a(string2, mBridgeIds.getLocalRequestId(), map, false);
            return;
        }
        this.b(string2, map);
    }

    public final void a(String string2, String string3, String string4) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"unitId", (Object)string3);
        hashMap.put((Object)"adtp", (Object)string4);
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        this.c.put((Object)string2, (Object)hashMap);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, String string3, String string4, String string5, String string6, Map<String, String> hashMap) {
        ConcurrentHashMap<String, String> concurrentHashMap = this.i;
        if (concurrentHashMap != null) {
            concurrentHashMap.put((Object)string5, (Object)string6);
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            this.b(string2, string4, string5, string6, (Map<String, String>)hashMap);
            return;
        }
        if (!this.c(string6, string4)) {
            return;
        }
        HashMap hashMap2 = hashMap == null ? new HashMap() : hashMap;
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        try {
            b b2;
            Map map;
            HashMap hashMap3 = new HashMap();
            hashMap3.put((Object)"unitId", (Object)string5);
            hashMap3.put((Object)"adtp", (Object)string6);
            if (hashMap2 != null) {
                if (hashMap2.containsKey((Object)"hb") && hashMap2.get((Object)"hb") != null) {
                    hashMap3.put((Object)"hb", hashMap2.get((Object)"hb"));
                } else {
                    hashMap3.put((Object)"hb", (Object)"0");
                }
                if (hashMap2.containsKey((Object)"bid_tk") && hashMap2.get((Object)"bid_tk") != null) {
                    hashMap3.put((Object)"bid_tk", hashMap2.get((Object)"bid_tk"));
                }
            }
            this.c.put((Object)string3, (Object)hashMap3);
            b.a a2 = this.b(string2, string3, string4, string5, string6, (Map<String, String>)hashMap2);
            if (a2 == null) return;
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return;
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = this.g;
            if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0 && this.g.containsKey((Object)string3) && hashMap2 != null && (map = (Map)this.g.get((Object)string3)) != null) {
                hashMap2.putAll(map);
            }
            if (hashMap2 != null && hashMap2.size() > 0) {
                a2.a((Map<String, String>)hashMap2);
            }
            if (string2.equals((Object)"2000123")) {
                a2.a(true);
            }
            if ((b2 = a2.a()) == null) {
                return;
            }
            if (string2.equals((Object)"2000123") && !TextUtils.isEmpty((CharSequence)string4)) {
                this.a(string3, b2);
                if (string4.equals((Object)"auto_load")) return;
                if (string4.equals((Object)"self_load")) {
                    return;
                }
            }
            b2.b();
            return;
        }
        catch (Exception exception) {
            aa.a("MetricsReportUtil", exception.getMessage());
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void a(String var1_1, String var2_2, String var3_3, String var4_4, Map<String, String> var5_5) {
        var6_6 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (TextUtils.isEmpty((CharSequence)var1_1) != false) return;
        if (var6_6 == null) {
            return;
        }
        if (var5_5 != null) ** GOTO lbl8
        try {
            var5_5 = new HashMap();
lbl8: // 2 sources:
            var8_7 = System.currentTimeMillis();
            var5_5.put((Object)"ts", (Object)String.valueOf((long)var8_7));
            var11_8 = com.mbridge.msdk.foundation.controller.b.d().h();
            var12_9 = b.a(var1_1, var2_2).a(var6_6).d(var3_3).b(var11_8).e(var4_4).a(false).b(var8_7).a(this.j);
            if (var12_9 == null) {
                return;
            }
            var12_9.a((Map<String, String>)var5_5);
            var14_10 = var12_9.a();
            if (var14_10 == null) {
                return;
            }
            var14_10.b();
            return;
        }
        catch (Exception var7_11) {
            aa.a("MetricsReportUtil", var7_11.getMessage());
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1_1, String var2_2, List<CampaignEx> var3_3, String var4_4, String var5_5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public final void a(String string2, String string3, Map<String, String> map) {
        if (TextUtils.isEmpty((CharSequence)string3)) {
            this.b(string2, map);
            return;
        }
        if (!this.a(string3)) {
            return;
        }
        this.a(string2, string3, map, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, List<CampaignEx> list, Map<String, String> map) {
        if (list != null) {
            if (list.size() == 0) {
                return;
            }
            CampaignEx campaignEx = (CampaignEx)list.get(0);
            if (campaignEx == null) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(campaignEx.getAdType());
            stringBuilder.append("");
            if (!this.c(stringBuilder.toString(), "")) {
                return;
            }
            try {
                Map<String, String> map2 = this.a(list);
                if (list.size() > 1) {
                    this.e.put((Object)campaignEx.getCurrentLRid(), map2);
                } else {
                    this.g.put((Object)campaignEx.getCurrentLRid(), map2);
                }
                if (map2 != null) {
                    map.putAll(map2);
                }
                if (TextUtils.isEmpty((CharSequence)campaignEx.getCurrentLRid())) {
                    String string3 = campaignEx.getCampaignUnitId();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(campaignEx.getAdType());
                    stringBuilder2.append("");
                    this.b(string2, "", string3, stringBuilder2.toString(), map);
                    return;
                }
                this.a(string2, campaignEx.getCurrentLRid(), map, false, 1);
                return;
            }
            catch (Exception exception) {
                aa.a("MetricsReportUtil", exception.getMessage());
            }
        }
    }

    public final void a(String string2, Map<String, String> map) {
        if (map != null && map.containsKey((Object)"r_stid")) {
            this.b = (String)map.get((Object)"r_stid");
            map.remove((Object)"r_stid");
        }
        this.c(string2, "0", map);
    }

    public final void b() {
        if (this.k != null) {
            this.k.e();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void b(String var1_1, String var2_2, String var3_3, String var4_4, Map<String, String> var5_5) {
        var6_6 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (TextUtils.isEmpty((CharSequence)var1_1) != false) return;
        if (var6_6 == null) {
            return;
        }
        if (!this.c(var4_4, var2_2)) {
            return;
        }
        if (var5_5 != null) ** GOTO lbl10
        try {
            var5_5 = new HashMap();
lbl10: // 2 sources:
            var8_7 = System.currentTimeMillis();
            var5_5.put((Object)"ts", (Object)String.valueOf((long)var8_7));
            var11_8 = com.mbridge.msdk.foundation.controller.b.d().h();
            var12_9 = b.a(var1_1, var2_2).a(var6_6).d(var3_3).b(var11_8).e(var4_4).a(false).b(var8_7).a(this.j);
            if (var12_9 == null) {
                return;
            }
            var12_9.a((Map<String, String>)var5_5);
            var14_10 = var12_9.a();
            if (var14_10 == null) {
                return;
            }
            var14_10.b();
            return;
        }
        catch (Exception var7_11) {
            aa.a("MetricsReportUtil", var7_11.getMessage());
        }
    }

    public final void b(String string2, String string3, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty((CharSequence)string3)) {
                this.b(string2, map);
                return;
            }
            if (!this.a(string3)) {
                return;
            }
            this.a(string2, string3, map, false, 1);
            return;
        }
        catch (Exception exception) {
            aa.d("MetricsReportUtil", exception.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(List<CampaignEx> list) {
        if (list != null) {
            if (list.size() == 0) {
                return;
            }
            try {
                Map map;
                CampaignEx campaignEx = (CampaignEx)list.get(0);
                String string2 = campaignEx != null ? campaignEx.getCurrentLRid() : "";
                this.b(campaignEx);
                if (!this.a(string2)) {
                    return;
                }
                Map<String, String> map2 = this.a(list);
                if (this.e.containsKey((Object)string2) && (map = (Map)this.e.get((Object)string2)) != null && map.size() > 0) {
                    map.putAll(map2);
                    this.e.put((Object)string2, (Object)map);
                    return;
                }
                this.e.put((Object)string2, map2);
                return;
            }
            catch (Exception exception) {
                aa.d("MetricsReportUtil", exception.getMessage());
            }
        }
    }

    public final void c() {
        int n2 = ac.a().a("e_t_l", 0);
        int n3 = ac.a().a("metrics", "e_t_l", n2);
        boolean bl = false;
        if (n3 == 1) {
            bl = true;
        }
        if (bl) {
            this.d().e();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(String string2, String string3, Map<String, String> map) {
        if (!this.a(string2)) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        try {
            HashMap hashMap;
            ConcurrentHashMap<String, Map<String, Map<String, String>>> concurrentHashMap = this.f;
            if (concurrentHashMap == null) return;
            if (concurrentHashMap.containsKey((Object)string2)) {
                hashMap = (Map)this.f.get((Object)string2);
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
            } else {
                hashMap = new HashMap();
            }
            hashMap.put((Object)string3, map);
            this.f.put((Object)string2, (Object)hashMap);
            return;
        }
        catch (Exception exception) {
            aa.a("MetricsReportUtil", exception.getMessage());
        }
    }

    public final com.mbridge.msdk.e.m d() {
        if (this.k == null) {
            this.k = com.mbridge.msdk.e.m.a("mtg_sdk", com.mbridge.msdk.foundation.controller.b.d().g(), this.e());
            JSONObject jSONObject = h.c();
            this.k.a(jSONObject);
            this.k.a();
        }
        return this.k;
    }

}

