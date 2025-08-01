/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.f.c.c;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.f.c.g;
import com.bytedance.sdk.component.f.d.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class d {
    private static final Object d = new Object();
    private Context a;
    private c b;
    private boolean c = true;
    private int e;

    public d(Context context, boolean bl, int n2) {
        this.a = context;
        this.c = bl;
        this.e = n2;
        this.b = new c();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private c b(JSONObject var1_1) {
        block13 : {
            block14 : {
                block11 : {
                    block12 : {
                        try {
                            var2_2 = new c();
                            var4_3 = var1_1.has("local_enable");
                            var5_4 = true;
                            if (var4_3) {
                                var6_5 = var1_1.getInt("local_enable") != 0;
                                var2_2.a = var6_5;
                            }
                            if (var1_1.has("probe_enable")) {
                                if (var1_1.getInt("probe_enable") == 0) {
                                    var5_4 = false;
                                }
                                var2_2.b = var5_4;
                            }
                            if (var1_1.has("local_host_filter")) {
                                var13_6 = var1_1.getJSONArray("local_host_filter");
                                var14_7 = new HashMap();
                                if (var13_6.length() <= 0) break block11;
                                break block12;
                            }
                            var2_2.c = null;
lbl18: // 2 sources:
                            do {
                                if (var1_1.has("host_replace_map")) {
                                    var7_10 = var1_1.getJSONObject("host_replace_map");
                                    var8_11 = new HashMap();
                                    if (var7_10.length() <= 0) break block13;
                                    var9_12 = var7_10.keys();
                                    break block14;
                                }
                                var2_2.d = null;
lbl26: // 2 sources:
                                do {
                                    var2_2.e = var1_1.optInt("req_to_cnt", var2_2.e);
                                    var2_2.f = var1_1.optInt("req_to_api_cnt", var2_2.f);
                                    var2_2.g = var1_1.optInt("req_to_ip_cnt", var2_2.g);
                                    var2_2.h = var1_1.optInt("req_err_cnt", var2_2.h);
                                    var2_2.i = var1_1.optInt("req_err_api_cnt", var2_2.i);
                                    var2_2.j = var1_1.optInt("req_err_ip_cnt", var2_2.j);
                                    var2_2.k = var1_1.optInt("update_interval", var2_2.k);
                                    var2_2.l = var1_1.optInt("update_random_range", var2_2.l);
                                    var2_2.m = var1_1.optString("http_code_black", var2_2.m);
                                    return var2_2;
                                    break;
                                } while (true);
                                break;
                            } while (true);
                        }
                        catch (Throwable var3_15) {
                            var3_15.printStackTrace();
                            return null;
                        }
                    }
                    for (var15_8 = 0; var15_8 < var13_6.length(); ++var15_8) {
                        var16_9 = var13_6.getString(var15_8);
                        if (TextUtils.isEmpty((CharSequence)var16_9)) continue;
                        var14_7.put((Object)var16_9, (Object)0);
                    }
                }
                var2_2.c = var14_7;
                ** while (true)
            }
            while (var9_12.hasNext()) {
                var10_13 = (String)var9_12.next();
                var11_14 = var7_10.getString(var10_13);
                if (TextUtils.isEmpty((CharSequence)var10_13) || TextUtils.isEmpty((CharSequence)var11_14)) continue;
                var8_11.put((Object)var10_13, (Object)var11_14);
            }
        }
        var2_2.d = var8_11;
        ** while (true)
    }

    /*
     * Exception decompiling
     */
    public static String d1699434667873dc(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[CASE]], but top level block is 5[SWITCH]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        if (!this.c) {
            return;
        }
        String string = this.a.getSharedPreferences(g.a().a(this.e).a(), 0).getString("tnc_config_str", null);
        if (TextUtils.isEmpty((CharSequence)string)) {
            b.b("TNCConfigHandler", "loadLocalConfig: no existed");
            return;
        }
        try {
            c c2 = this.b(new JSONObject(string));
            if (c2 != null) {
                this.b = c2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadLocalConfig: ");
            String string2 = c2 == null ? "null" : c2.toString();
            stringBuilder.append(string2);
            b.b("TNCConfigHandler", stringBuilder.toString());
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadLocalConfig: except: ");
            stringBuilder.append(throwable.getMessage());
            b.b("TNCConfigHandler", stringBuilder.toString());
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(JSONObject var1_1) {
        block31 : {
            if (!this.c) {
                b.b("TNCConfigHandler", "handleConfigChanged: no mainProc");
                return;
            }
            g.a().a(this.e).e();
            try {
                block29 : {
                    block30 : {
                        var8_2 = var1_1.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
                        var9_3 = var1_1.optJSONArray("ttnet_dispatch_actions");
                        var10_4 = g.a().a(this.e).c();
                        var11_5 = null;
                        if (!var10_4) ** GOTO lbl34
                        var11_5 = null;
                        if (!var8_2) ** GOTO lbl34
                        var11_5 = null;
                        if (var9_3 == null) ** GOTO lbl34
                        var12_6 = new ArrayList();
                        var13_7 = 0;
                        do {
                            if (var13_7 < var9_3.length()) {
                                var33_8 = ((JSONObject)var9_3.get(var13_7)).getJSONObject("param");
                                if (var33_8.optString("service_name", "").equals((Object)"idc_selection")) {
                                    var12_6.add((Object)var33_8.getJSONObject("strategy_info"));
                                }
                            } else {
                                var14_9 = var12_6.isEmpty();
                                var11_5 = null;
                                if (!var14_9) {
                                    var11_5 = new JSONObject();
                                    for (JSONObject var29_11 : var12_6) {
                                        var30_12 = var29_11.keys();
                                        while (var30_12.hasNext()) {
                                            var31_13 = (String)var30_12.next();
                                            var11_5.put(var31_13, (Object)var29_11.getString(var31_13));
                                        }
                                    }
                                }
lbl34: // 6 sources:
                                if ((var16_14 = var1_1.optJSONObject("tnc_config")) == null && var11_5 == null) {
                                    b.a("TNCConfigHandler", " tnc host_replace_map config is null");
                                    break block29;
                                }
                                if (var16_14 != null) break;
                                var16_14 = new JSONObject();
                                var17_15 = "host_replace_map";
                                break block30;
                            }
                            ++var13_7;
                        } while (true);
                        if (var11_5 == null) break block29;
                        var17_15 = "host_replace_map";
                    }
                    var16_14.put(var17_15, var11_5);
                }
                var19_16 = this.b(var16_14);
                var20_17 = new StringBuilder();
                var20_17.append("handleConfigChanged, newConfig: ");
                var22_18 = var19_16 == null ? "null" : var19_16.toString();
                var20_17.append(var22_18);
                b.b("TNCConfigHandler", var20_17.toString());
                if (var19_16 != null) break block31;
                var35_20 = var27_19 = d.d;
            }
            catch (Throwable var2_24) {
                try {
                    var2_24.printStackTrace();
                    this.b = new c();
                    var37_26 = var6_25 = d.d;
                }
                catch (Throwable var3_27) {
                    var38_29 = var4_28 = d.d;
                    // MONITORENTER : var38_29
                    this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.f.d.c.a(this.a, 1, "", this.e);
                    // MONITOREXIT : var38_29
                    {
                        catch (Throwable var5_30) {}
                        {
                            // MONITOREXIT : var38_29
                            throw var5_30;
                        }
                    }
                    throw var3_27;
                }
                this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
                com.bytedance.sdk.component.f.d.c.a(this.a, 1, "", this.e);
                // MONITOREXIT : var37_26
                return;
            }
            this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
            com.bytedance.sdk.component.f.d.c.a(this.a, 1, "", this.e);
            // MONITOREXIT : var35_20
            return;
        }
        this.b = var19_16;
        var24_21 = var16_14.toString();
        var36_23 = var25_22 = d.d;
        // MONITORENTER : var36_23
        this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", var24_21).apply();
        com.bytedance.sdk.component.f.d.c.a(this.a, 1, var24_21, this.e);
        // MONITOREXIT : var36_23
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        try {
            String string = com.bytedance.sdk.component.f.d.c.a(this.a, 1, this.e);
            if (TextUtils.isEmpty((CharSequence)string)) {
                b.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            c c2 = this.b(new JSONObject(string));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadLocalConfigForOtherProcess, config: ");
            String string2 = c2 == null ? "null" : c2.toString();
            stringBuilder.append(string2);
            b.b("TNCConfigHandler", stringBuilder.toString());
            if (c2 == null) return;
            this.b = c2;
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadLocalConfigForOtherProcess, except: ");
            stringBuilder.append(throwable.getMessage());
            b.b("TNCConfigHandler", stringBuilder.toString());
        }
    }

    public c c() {
        return this.b;
    }
}

