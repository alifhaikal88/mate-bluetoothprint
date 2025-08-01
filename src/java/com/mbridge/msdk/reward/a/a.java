/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.b.a
 *  com.mbridge.msdk.foundation.b.a$a
 *  com.mbridge.msdk.foundation.b.b
 *  com.mbridge.msdk.foundation.b.c
 *  com.mbridge.msdk.foundation.b.d
 *  com.mbridge.msdk.foundation.controller.a
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.reward.adapter.c
 *  com.mbridge.msdk.videocommon.a.a
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.reward.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.b.a;
import com.mbridge.msdk.foundation.b.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.reward.adapter.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public final class a {
    private static String a = "RewardCandidateController";
    private d b;

    public a(String string, boolean bl) {
        try {
            this.b = com.mbridge.msdk.foundation.controller.a.a().a(string, com.mbridge.msdk.videocommon.d.b.a().a(b.d().h(), string, bl).H());
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private com.mbridge.msdk.foundation.b.c a(double d2, String string, c c2, String string2, String string3) {
        com.mbridge.msdk.foundation.b.c c3 = this.b.a();
        try {
            if (c3.a() > 0) {
                return c3;
            }
            JSONObject jSONObject = this.b.e(string);
            if (jSONObject != null) {
                int n2 = jSONObject.optInt("max_usage_limit", 10);
                int n3 = jSONObject.optInt("max_cache_num", 20);
                if (n3 > 0) {
                    List list = this.b.a(n2);
                    if (list != null && list.size() > 0) {
                        return this.a((List<com.mbridge.msdk.foundation.b.b>)list, jSONObject, n3, d2, c2, string2, string3, true);
                    }
                    c3.a("no cache");
                    c3.a(com.mbridge.msdk.foundation.b.c.d);
                } else {
                    c3.a("max cache num error");
                    c3.a(com.mbridge.msdk.foundation.b.c.d);
                }
            } else {
                c3.a("setting config not mapping");
                c3.a(com.mbridge.msdk.foundation.b.c.d);
            }
            this.a(string2, 1, d2, c3, null, jSONObject);
            return c3;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return c3;
        }
    }

    private com.mbridge.msdk.foundation.b.c a(List<com.mbridge.msdk.foundation.b.b> list, JSONObject jSONObject, int n2, double d2, c c2, String string, String string2, boolean bl) {
        List<com.mbridge.msdk.foundation.b.b> list2 = list;
        com.mbridge.msdk.foundation.b.c c3 = new com.mbridge.msdk.foundation.b.c();
        if (jSONObject == null) {
            c3.a("config is null");
            c3.a(com.mbridge.msdk.foundation.b.c.d);
            return c3;
        }
        if (list2 != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            double d3 = jSONObject.optDouble("t_disc", 0.8);
            double d4 = jSONObject.optDouble("u_disc", 0.95);
            double d5 = jSONObject.optDouble("max_ecppv_diff", 0.0);
            int n3 = jSONObject.optInt("time_interval", 1800);
            int n4 = list.size();
            ArrayList arrayList2 = new ArrayList();
            int n5 = 0;
            if (n4 > 0) {
                arrayList2 = com.mbridge.msdk.videocommon.a.a.a().c(((com.mbridge.msdk.foundation.b.b)list2.get(0)).c());
            }
            ArrayList arrayList3 = arrayList2;
            com.mbridge.msdk.foundation.b.b b2 = null;
            double d6 = 0.0;
            while (n5 < n4) {
                int n6;
                double d7;
                double d8;
                com.mbridge.msdk.foundation.b.b b3 = (com.mbridge.msdk.foundation.b.b)list2.get(n5);
                if (b3 != null) {
                    double d9 = b3.f();
                    long l2 = System.currentTimeMillis();
                    long l3 = b3.e();
                    n6 = n5;
                    double d10 = l2 - l3;
                    d8 = d5;
                    double d11 = n3;
                    Double.isNaN((double)d11);
                    double d12 = d11 * 1000.0;
                    Double.isNaN((double)d10);
                    double d13 = d9 * Math.pow((double)d3, (double)(d10 / d12)) * Math.pow((double)d4, (double)b3.g());
                    if (this.a(b3, c2, string2)) {
                        d7 = d3;
                        arrayList.add((Object)new a.a(d13, b3));
                        if ((arrayList3 == null || arrayList3.size() <= 0 || !arrayList3.contains((Object)b3.a())) && d13 >= d2 - d8 && d13 > d6) {
                            d6 = d13;
                            b2 = b3;
                        }
                    } else {
                        d7 = d3;
                    }
                } else {
                    n6 = n5;
                    d7 = d3;
                    d8 = d5;
                }
                n5 = n6 + 1;
                list2 = list;
                d3 = d7;
                d5 = d8;
            }
            d d14 = this.b;
            if (d14 != null) {
                d14.a((List)arrayList, n2);
            }
            if (b2 != null) {
                c3.a(b2.d());
                c3.a(com.mbridge.msdk.foundation.b.c.c);
            } else {
                c3.a("no match campaign");
                c3.a(com.mbridge.msdk.foundation.b.c.d);
            }
            if (bl) {
                this.a(string, 1, d2, c3, (List<a.a>)arrayList, jSONObject);
            }
            return c3;
        }
        c3.a("candidate is null");
        c3.a(com.mbridge.msdk.foundation.b.c.d);
        return c3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(String var1_1, int var2_2, double var3_3, com.mbridge.msdk.foundation.b.c var5_4, List<a.a> var6_5, JSONObject var7_6) {
        try {
            if (TextUtils.isEmpty((CharSequence)var1_1)) {
                aa.d((String)a.a, (String)"report lrid is null");
                return;
            }
            var9_7 = new HashMap();
            var10_8 = new StringBuilder();
            var10_8.append(var2_2);
            var10_8.append("");
            var9_7.put((Object)"type", (Object)var10_8.toString());
            if (this.b != null) {
                var14_9 = new StringBuilder();
                var14_9.append(var3_3);
                var14_9.append("");
                var9_7.put((Object)"bp", (Object)u.a((String)var14_9.toString()));
                if (var7_6 != null) {
                    var9_7.put((Object)"config", (Object)var7_6.toString());
                }
            }
            if (var5_4 != null) {
                if (var5_4.a() == com.mbridge.msdk.foundation.b.c.c) {
                    var9_7.put((Object)"result", (Object)"1");
                } else {
                    var9_7.put((Object)"result", (Object)"2");
                    var9_7.put((Object)"reason", (Object)var5_4.b());
                }
            } else {
                var9_7.put((Object)"result", (Object)"2");
                var9_7.put((Object)"reason", (Object)"candidate result is null");
            }
            if (var6_5 != null && var6_5.size() > 0) {
                var21_10 = new JSONArray();
                var22_11 = 0;
            }
            ** GOTO lbl48
        }
        catch (Exception var8_15) {
            var8_15.printStackTrace();
            return;
        }
        do {
            if (var22_11 < var6_5.size()) {
                var24_12 = ((a.a)var6_5.get(var22_11)).a();
                if (var24_12 != null) {
                    var25_13 = new JSONObject();
                    var26_14 = new StringBuilder();
                    var26_14.append(var24_12.f());
                    var26_14.append("");
                    var25_13.put("ecppv", (Object)u.a((String)var26_14.toString()));
                    var25_13.put("showCount", var24_12.g());
                    var25_13.put("intervalTime", System.currentTimeMillis() - var24_12.e());
                    var21_10.put((Object)var25_13);
                }
            } else {
                var9_7.put((Object)"data", (Object)var21_10.toString());
lbl48: // 2 sources:
                m.a().a("m_candidate_data", var1_1, (Map)var9_7);
                return;
            }
            ++var22_11;
        } while (true);
    }

    private boolean a(com.mbridge.msdk.foundation.b.b b2, c c2, String string) {
        if (b2 == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = b2.d();
        if (copyOnWriteArrayList != null) {
            if (copyOnWriteArrayList.size() == 0) {
                return false;
            }
            for (int i2 = 0; i2 < copyOnWriteArrayList.size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(i2);
                if (af.c(b.d().g(), campaignEx.getPackageName())) {
                    d d2 = this.b;
                    if (d2 != null) {
                        d2.a(b2.b(), b2.a(), 2, campaignEx.getEcppv());
                    }
                    return false;
                }
                if (c2 == null || c2.a((List)copyOnWriteArrayList, true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()))) continue;
                d d3 = this.b;
                if (d3 != null) {
                    d3.a(b2.b(), b2.a(), 2, campaignEx.getEcppv());
                }
                return false;
            }
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final com.mbridge.msdk.foundation.b.c a(String var1_1, String var2_2, CampaignEx var3_3, e var4_4, int var5_5, c var6_6) {
        block10 : {
            if (com.mbridge.msdk.foundation.controller.a.a().a == false) return null;
            com.mbridge.msdk.foundation.controller.a.a().a = false;
            var8_7 = "";
            if (var3_3 != null) break block10;
            var10_8 = var8_7;
            ** GOTO lbl11
        }
        try {
            var10_8 = var3_3.getRequestId();
lbl11: // 2 sources:
            if (var4_4 != null) {
                var11_9 = var4_4.c();
                var12_10 = var4_4.d();
                var13_11 = var11_9;
                var14_12 = var12_10;
            } else {
                var13_11 = 0;
                var14_12 = null;
            }
            if ((var15_13 = this.b) == null) {
                var16_14 = new com.mbridge.msdk.foundation.b.c();
                var16_14.a("can not get manager");
                var16_14.a(com.mbridge.msdk.foundation.b.c.d);
                return var16_14;
            }
            var17_15 = var15_13.d(var1_1);
            if (var17_15.a() > com.mbridge.msdk.foundation.b.c.a) {
                return var17_15;
            }
            var18_16 = u.b((String)var1_1.split("_")[3]).split("\\|");
            var19_17 = Double.parseDouble((String)var18_16[0]);
            if (var18_16.length > 1) {
                var8_7 = var18_16[1];
            }
            var16_14 = this.a(var19_17, var8_7, var6_6, var2_2, var1_1);
            this.b.a((List)var16_14.c(), var2_2, var10_8, var13_11, var14_12, var5_5, var19_17);
            return var16_14;
        }
        catch (Exception var9_18) {
            try {
                var9_18.printStackTrace();
                return null;
            }
            catch (Exception var7_19) {
                var7_19.printStackTrace();
            }
        }
        return null;
    }

    public final void a(String string, String string2, int n2, String string3) {
        d d2 = this.b;
        if (d2 != null) {
            d2.a(string, string2, n2, string3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(List<CampaignEx> list, String string, c c2) {
        d d2 = this.b;
        if (d2 == null) return;
        d2.a(list, string);
        d d3 = this.b;
        JSONObject jSONObject = d3.e(d3.b(string));
        if (jSONObject == null) return;
        try {
            if (!(this.b.c(string) > 0.0)) return;
            int n2 = jSONObject.optInt("max_usage_limit", 10);
            int n3 = jSONObject.optInt("max_cache_num", 20);
            this.a((List<com.mbridge.msdk.foundation.b.b>)this.b.a(n2), jSONObject, n3, -1.0, c2, "", string, false);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(String string) {
        d d2 = this.b;
        if (d2 == null) return false;
        JSONObject jSONObject = d2.e(d2.b(string));
        if (jSONObject == null) return false;
        try {
            int n2 = jSONObject.optInt("c_cb", 0);
            boolean bl = false;
            if (n2 != 1) return bl;
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }
}

