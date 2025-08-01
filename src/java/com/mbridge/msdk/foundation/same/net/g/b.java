/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.a
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.db.a.a
 *  com.mbridge.msdk.foundation.same.DomainNameUtils
 *  com.mbridge.msdk.foundation.same.net.Aa
 *  com.mbridge.msdk.foundation.same.net.d.b
 *  com.mbridge.msdk.foundation.same.net.d.b$a
 *  com.mbridge.msdk.foundation.same.net.d.c
 *  com.mbridge.msdk.foundation.same.net.d.d
 *  com.mbridge.msdk.foundation.same.net.d.f
 *  com.mbridge.msdk.foundation.same.net.f.c
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.m
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.g;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.net.d.b;
import com.mbridge.msdk.foundation.same.net.d.f;
import com.mbridge.msdk.foundation.same.net.f.c;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.net.g.e;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.same.net.m;
import com.mbridge.msdk.foundation.same.net.n;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.CustomInfoManager;
import java.io.File;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static final String TAG = "b";
    protected Context mContext;

    public b(Context context) {
        if (context == null) {
            this.mContext = com.mbridge.msdk.foundation.controller.b.d().g();
            return;
        }
        this.mContext = context.getApplicationContext();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String asUrlParams(Map<String, String> map) {
        if (map == null) return null;
        if (map.size() == 0) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        try {
            for (String string : map.keySet()) {
                if (TextUtils.isEmpty((CharSequence)string)) continue;
                String string2 = (String)map.get((Object)string);
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    string2 = "";
                }
                stringBuilder.append("&");
                stringBuilder.append(string);
                stringBuilder.append("=");
                stringBuilder.append(string2);
            }
        }
        catch (Exception exception) {
            if (!MBridgeConstans.DEBUG) return null;
            aa.d(TAG, exception.getMessage());
            return null;
        }
        if (stringBuilder == null) return null;
        if (stringBuilder.length() <= 0) return null;
        return stringBuilder.toString();
    }

    public static void downloadFile(File file, String string, com.mbridge.msdk.foundation.same.net.e e2) {
        n.a().a(file, string, e2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void post(int var1_1, String var2_2, d var3_3, l var4_4, com.mbridge.msdk.foundation.same.net.e var5_5, boolean var6_6, boolean var7_7) {
        block38 : {
            block37 : {
                block41 : {
                    block39 : {
                        block40 : {
                            block36 : {
                                block35 : {
                                    block34 : {
                                        block33 : {
                                            block32 : {
                                                if (var3_3 == null) {
                                                    try {
                                                        var8_9 = var38_8 = new d();
                                                        break block32;
                                                    }
                                                    catch (Exception var9_10) {
                                                        var8_9 = var3_3;
                                                        break block33;
                                                    }
                                                }
                                                var8_9 = var3_3;
                                            }
                                            try {
                                                this.addExtraParams(var2_2, var8_9);
                                                e.e(var8_9);
                                                var37_13 = c.a().a(var8_9);
                                                if (var37_13 != null && var5_5 != null) {
                                                    var5_5.onSuccess(var37_13);
                                                    return;
                                                }
                                                break block34;
                                            }
                                            catch (Exception var9_11) {
                                                // empty catch block
                                            }
                                        }
                                        aa.a(b.TAG, var9_12.getMessage());
                                    }
                                    var10_14 = var8_9;
                                    if (!var2_2.contains((CharSequence)com.mbridge.msdk.foundation.same.net.f.d.a().a)) ** GOTO lbl76
                                    var24_15 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                                    var25_16 = "";
                                    var26_17 = 0;
                                    if (var24_15 == null) break block39;
                                    var31_18 = var24_15.aq();
                                    var27_19 = var24_15.aH();
                                    var35_20 = (String)var10_14.c().get((Object)"data");
                                    if (var7_7) break block35;
                                    try {
                                        var36_21 = q.a((com.mbridge.msdk.c.c)var24_15, (String)var35_20);
                                        if (!var36_21) {
                                            return;
                                        }
                                    }
                                    catch (Exception var32_22) {
                                        var25_16 = var35_20;
                                        break block36;
                                    }
                                }
                                var25_16 = var35_20;
                                break block40;
                                catch (Exception var32_23) {
                                    // empty catch block
                                }
                            }
                            var32_24.printStackTrace();
                        }
                        var33_25 = var24_15.v();
                        var10_14.a("a_stid", var24_15.c());
                        var34_26 = var25_16;
                        var29_27 = var33_25;
                        var26_17 = var31_18;
                        var28_28 = var34_26;
                        break block41;
                    }
                    var27_19 = "UNKNOWN";
                    var28_28 = var25_16;
                    var29_27 = 0;
                }
                var10_14.a("country_code", var27_19);
                if (var26_17 != 2) ** GOTO lbl72
                try {
                    block42 : {
                        if (TextUtils.isEmpty((CharSequence)var28_28) != false) return;
                        if (q.a((com.mbridge.msdk.c.c)var24_15, (String)var28_28)) {
                            if (var29_27 == 1 || var29_27 == 3) {
                                m.a().a(com.mbridge.msdk.foundation.same.net.f.d.a().h, com.mbridge.msdk.foundation.same.net.f.d.a().l, var10_14.toString(), false, var5_5);
                                return;
                            }
                            break block37;
                        }
                        break block42;
lbl72: // 1 sources:
                        if (var26_17 == 1) {
                            m.a().a(com.mbridge.msdk.foundation.same.net.f.d.a().h, com.mbridge.msdk.foundation.same.net.f.d.a().l, var10_14.toString(), false, var5_5);
                            return;
                        }
                        break block37;
lbl76: // 1 sources:
                        if (var2_2.contains((CharSequence)com.mbridge.msdk.foundation.same.net.f.d.a().b)) {
                            var22_30 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                            if (var22_30 != null && (var23_31 = var22_30.h()) != null && var23_31.e() == 1) {
                                m.a().a(com.mbridge.msdk.foundation.same.net.f.d.a().i, com.mbridge.msdk.foundation.same.net.f.d.a().m, var10_14.toString(), false, var5_5);
                                return;
                            }
                            break block37;
                        }
                        if (!var2_2.contains((CharSequence)com.mbridge.msdk.foundation.same.net.f.d.a().v)) break block37;
                        if (var10_14 != null) {
                            var15_32 = new StringBuilder();
                            var15_32.append(var2_2);
                            var15_32.append("?");
                            var15_32.append(var10_14.toString());
                            var19_33 = var15_32.toString();
                        } else {
                            var19_33 = var2_2;
                        }
                        var20_34 = com.mbridge.msdk.foundation.db.a.a.a().b();
                        if (var20_34 != null) {
                            var21_35 = var20_34.toString();
                            var10_14 = new d();
                            var10_14.a(d.e, var21_35);
                        }
                        var11_36 = var19_33;
                        break block38;
                    }
                    if (var7_7) {
                        if (var29_27 != 1) {
                            if (var29_27 != 3) return;
                        }
                        m.a().a(com.mbridge.msdk.foundation.same.net.f.d.a().h, com.mbridge.msdk.foundation.same.net.f.d.a().l, var10_14.toString(), false, var5_5);
                        return;
                    }
                    break block37;
                }
                catch (Exception var30_29) {}
                var30_29.printStackTrace();
            }
            var11_36 = var2_2;
        }
        if (var1_1 != 0) {
            if (var1_1 != 1) {
                if (var1_1 != 2) {
                    var12_37 = null;
                } else {
                    var12_37 = new com.mbridge.msdk.foundation.same.net.d.c(1, var11_36, var10_14.toString(), var5_5);
                    var12_37.a("Content-Type", "application/x-www-form-urlencoded");
                }
            } else {
                if (var6_6) {
                    var14_38 = var10_14.toString();
                    var12_37 = new com.mbridge.msdk.foundation.same.net.d.d(1, var11_36, var14_38, var5_5, true);
                } else {
                    var12_37 = new com.mbridge.msdk.foundation.same.net.d.d(1, var11_36, var10_14.toString(), var5_5);
                }
                var12_37.a("Content-Type", "application/x-www-form-urlencoded");
            }
        } else {
            var12_37 = new f(1, var11_36, var10_14.toString(), var5_5);
            var12_37.a("Content-Type", "application/x-www-form-urlencoded");
        }
        if (var12_37 == null) return;
        var12_37.a(var4_4);
        if (var6_6) {
            n.a((i)var12_37);
            return;
        }
        n.b((i)var12_37);
    }

    public void addExtraParams(String string, d d2) {
        if (d2 != null) {
            d2.a("open", a.v);
            String string2 = Aa.a();
            if (string2 == null) {
                string2 = "";
            }
            d2.a("channel", string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.mbridge.msdk.foundation.same.net.a.a().e());
            stringBuilder.append("");
            d2.a("band_width", stringBuilder.toString());
            String string3 = (String)d2.c().get((Object)"unit_id");
            if (string3 != null) {
                com.mbridge.msdk.c.f f2;
                String string4 = CustomInfoManager.getInstance().getCustomInfoByUnitId(string3, string);
                if (!TextUtils.isEmpty((CharSequence)string4)) {
                    d2.a("ch_info", string4);
                }
                if ((f2 = com.mbridge.msdk.c.d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), string3)) != null && !TextUtils.isEmpty((CharSequence)f2.a())) {
                    d2.a("u_stid", f2.a());
                }
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.g()) {
                d2.a("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                d2.a("re_domain", "1");
            }
        }
    }

    public void choiceV3OrV5BySetting(int n2, d d2, com.mbridge.msdk.foundation.same.net.e e2, String string) {
        this.choiceV3OrV5BySetting(n2, d2, e2, string, new com.mbridge.msdk.foundation.same.net.b());
    }

    public void choiceV3OrV5BySetting(int n2, d d2, com.mbridge.msdk.foundation.same.net.e e2, String string, l l2) {
        com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        int n3 = TextUtils.isEmpty((CharSequence)string) ? c2.aJ() : c2.aI();
        String string2 = com.mbridge.msdk.foundation.same.net.f.d.a().a(string, n3);
        if (n3 < 2) {
            if (l2 == null) {
                this.postV5(n2, string2, d2, e2);
                return;
            }
            this.postV5(n2, string2, d2, e2, l2, false);
            return;
        }
        if (n3 % 2 == 0) {
            JSONArray jSONArray;
            if (d2 == null) {
                d2 = new d();
            }
            if ((jSONArray = com.mbridge.msdk.foundation.db.a.a.a().b()) != null) {
                String string3 = jSONArray.toString();
                int n4 = com.mbridge.msdk.foundation.same.net.f.d.a().b();
                if (n4 > 0 && string3.length() > n4) {
                    this.post(n2, string2, d2, e2);
                    return;
                }
                d2.a(d.e, string3);
            }
        }
        d d3 = d2;
        if (l2 == null) {
            this.getLoadOrSetting(n2, string2, d3, e2);
            return;
        }
        this.getLoadOrSetting(n2, string2, d3, l2, e2, true);
    }

    public void get(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2) {
        this.get(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, false, false);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void get(int var1_1, String var2_2, d var3_3, l var4_4, com.mbridge.msdk.foundation.same.net.e var5_5, boolean var6_6, boolean var7_7) {
        block22 : {
            block23 : {
                block19 : {
                    block24 : {
                        block20 : {
                            block21 : {
                                block18 : {
                                    block17 : {
                                        block16 : {
                                            block15 : {
                                                if (var3_3 == null) {
                                                    try {
                                                        var8_9 = var41_8 = new d();
                                                        break block15;
                                                    }
                                                    catch (Exception var9_10) {
                                                        var8_9 = var3_3;
                                                        break block16;
                                                    }
                                                }
                                                var8_9 = var3_3;
                                            }
                                            try {
                                                this.addExtraParams(var2_2, var8_9);
                                                e.e(var8_9);
                                                var31_13 = (String)var8_9.c().get((Object)"sign");
                                                if (var31_13 == null) {
                                                    var31_13 = "";
                                                }
                                                var32_14 = System.currentTimeMillis();
                                                var34_15 = new StringBuilder();
                                                var34_15.append(var32_14);
                                                var34_15.append("");
                                                var8_9.a("ts", var34_15.toString());
                                                var37_16 = new StringBuilder();
                                                var37_16.append(var32_14);
                                                var37_16.append(var31_13);
                                                var8_9.a("st", SameMD5.getMD5(var37_16.toString()));
                                                var40_17 = c.a().a(var8_9);
                                                if (var40_17 != null && var5_5 != null) {
                                                    var5_5.onSuccess(var40_17);
                                                    return;
                                                }
                                                break block17;
                                            }
                                            catch (Exception var9_11) {
                                                // empty catch block
                                            }
                                        }
                                        aa.a(b.TAG, var9_12.getMessage());
                                    }
                                    var10_18 = var8_9;
                                    if (!var2_2.contains((CharSequence)com.mbridge.msdk.foundation.same.net.f.d.a().e) || !com.mbridge.msdk.foundation.same.net.f.d.a().p) break block18;
                                    var21_19 = new JSONObject();
                                    try {
                                        var24_20 = com.mbridge.msdk.foundation.same.net.f.d.a().f;
                                        var25_21 = Uri.parse((String)var2_2).getPath();
                                        var26_22 = new StringBuilder();
                                        var26_22.append(var24_20);
                                        var26_22.append(var25_21);
                                        var21_19.put("uri", (Object)var26_22.toString());
                                        var21_19.put("data", (Object)var10_18.a());
                                        ** GOTO lbl51
                                    }
                                    catch (Throwable var22_23) {
                                        try {
                                            aa.d(b.TAG, var22_23.getMessage());
lbl51: // 2 sources:
                                            m.a().a(com.mbridge.msdk.foundation.same.net.f.d.a().f, com.mbridge.msdk.foundation.same.net.f.d.a().n, var21_19.toString(), true, var5_5);
                                            return;
                                        }
                                        catch (Throwable var23_24) {
                                            aa.d(b.TAG, var23_24.getMessage());
                                        }
                                    }
                                }
                                var11_25 = new StringBuilder();
                                var11_25.append(var2_2);
                                var11_25.append("?");
                                var11_25.append(var10_18.toString());
                                var15_26 = var11_25.toString();
                                var16_27 = com.mbridge.msdk.c.d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
                                if (var15_26.length() >= var16_27.n() && var15_26.contains((CharSequence)com.mbridge.msdk.foundation.same.net.f.d.a().e)) {
                                    this.post(var1_1, var2_2, var10_18, var4_4, var5_5, var7_7, false);
                                    return;
                                }
                                if (var15_26.length() >= var16_27.o() && var6_6) {
                                    this.post(var1_1, var2_2, var10_18, var4_4, var5_5, var7_7, false);
                                    return;
                                }
                                if (var1_1 == 0) break block19;
                                if (var1_1 == 1) break block20;
                                if (var1_1 == 2) break block21;
                                var18_28 = null;
                                break block22;
                            }
                            var17_29 = new com.mbridge.msdk.foundation.same.net.d.c(0, var15_26, null, var5_5);
                            break block23;
                        }
                        if (!var7_7) break block24;
                        var20_30 = new com.mbridge.msdk.foundation.same.net.d.d(0, var15_26, null, var5_5, true);
                        var18_28 = var20_30;
                        break block22;
                    }
                    var17_29 = new com.mbridge.msdk.foundation.same.net.d.d(0, var15_26, null, var5_5);
                    break block23;
                }
                var17_29 = new f(0, var15_26, null, var5_5);
            }
            var18_28 = var17_29;
        }
        if (var18_28 == null) return;
        var18_28.a(var4_4);
        var18_28.b(var18_28.g());
        if (var7_7) {
            n.a((i)var18_28);
            return;
        }
        n.b((i)var18_28);
    }

    /*
     * Exception decompiling
     */
    public void get(int var1, String var2, Map<String, String> var3, l var4, com.mbridge.msdk.foundation.same.net.e var5) {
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void getCampaign(int var1_1, String var2_2, d var3_3, l var4_4, com.mbridge.msdk.foundation.same.net.e var5_5) {
        block6 : {
            block5 : {
                try {
                    var7_6 = com.mbridge.msdk.c.d.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
                    var8_7 = TextUtils.isEmpty((CharSequence)var2_2) != false ? var7_6.aJ() : var7_6.aI();
                    var9_8 = com.mbridge.msdk.foundation.same.net.f.d.a().a(var2_2, var8_7);
                    if (var4_4 == null) {
                        var4_4 = new com.mbridge.msdk.foundation.same.net.b();
                    }
                    if (var8_7 >= 2) break block5;
                    this.postV5(var1_1, var9_8, var3_3, var5_5, var4_4, true);
                    return;
                }
                catch (Exception var6_13) {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d(b.TAG, var6_13.getMessage());
                    return;
                }
            }
            if (var8_7 % 2 != 0) break block6;
            if (var3_3 != null) ** GOTO lbl19
            var3_3 = new d();
lbl19: // 2 sources:
            var10_9 = var3_3;
            var11_10 = com.mbridge.msdk.foundation.db.a.a.a().b();
            if (var11_10 == null) ** GOTO lbl31
            var12_11 = var11_10.toString();
            var13_12 = com.mbridge.msdk.foundation.same.net.f.d.a().b();
            if (var13_12 > 0 && var12_11.length() > var13_12) {
                this.post(var1_1, var9_8, var10_9, var4_4, var5_5, true, false);
                return;
            }
            var10_9.a(d.e, var12_11);
        }
        var10_9 = var3_3;
lbl31: // 3 sources:
        this.get(var1_1, var9_8, var10_9, var4_4, var5_5, true, true);
    }

    public void getLoadOrSetting(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2) {
        this.getLoadOrSetting(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, true);
    }

    public void getLoadOrSetting(int n2, String string, d d2, l l2, com.mbridge.msdk.foundation.same.net.e e2, boolean bl) {
        this.get(n2, string, d2, l2, e2, bl, false);
    }

    public void post(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2) {
        this.post(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, false, false);
    }

    public void postFocusReport(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2) {
        this.post(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, false, true);
    }

    public void postV5(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2) {
        String string2 = (String)d2.c().get((Object)"sign");
        if (string2 == null) {
            string2 = "";
        }
        long l2 = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l2);
        stringBuilder.append("");
        d2.a("ts", stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(l2);
        stringBuilder2.append(string2);
        d2.a("st", SameMD5.getMD5(stringBuilder2.toString()));
        this.post(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, false, false);
    }

    public void postV5(int n2, String string, d d2, com.mbridge.msdk.foundation.same.net.e e2, l l2, boolean bl) {
        String string2 = (String)d2.c().get((Object)"sign");
        if (string2 == null) {
            string2 = "";
        }
        long l3 = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l3);
        stringBuilder.append("");
        d2.a("ts", stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(l3);
        stringBuilder2.append(string2);
        d2.a("st", SameMD5.getMD5(stringBuilder2.toString()));
        if (l2 != null) {
            this.post(n2, string, d2, l2, e2, bl, false);
            return;
        }
        this.post(n2, string, d2, new com.mbridge.msdk.foundation.same.net.b(), e2, bl, false);
    }
}

