/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.accounts.NetworkErrorException
 *  android.content.Context
 *  android.os.SystemClock
 *  com.bykv.vk.openvk.preload.geckox.c.b
 *  com.bykv.vk.openvk.preload.geckox.e.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel
 *  com.bykv.vk.openvk.preload.geckox.utils.a
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.e
 *  com.bykv.vk.openvk.preload.geckox.utils.h
 *  com.bykv.vk.openvk.preload.geckox.utils.j
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.geckox.a.b;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class a {
    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(final Context var0, Map<String, ComponentModel.b> var1_1, File var2_2, com.bykv.vk.openvk.preload.geckox.e.a var3_3) {
        block13 : {
            if (var1_1 == null) return;
            if (var1_1.isEmpty()) {
                return;
            }
            try {
                var4_4 = new ArrayList();
                var7_5 = var1_1.entrySet().iterator();
                do lbl-1000: // 2 sources:
                {
                    block14 : {
                        if (!var7_5.hasNext()) break block14;
                        var8_6 = (Map.Entry)var7_5.next();
                        var9_7 = (String)var8_6.getKey();
                        var10_8 = new File(var2_2, var9_7);
                        if (!var10_8.isDirectory() || (var11_9 = (ComponentModel.b)var8_6.getValue()) == null || var11_9.a == null || var11_9.a.isEmpty()) ** GOTO lbl-1000
                        var12_10 = var11_9.a;
                        var13_11 = new HashSet();
                        var14_12 = var12_10.iterator();
                        break block13;
                    }
                    var6_54 = var4_4;
                    break;
                } while (true);
            }
            catch (Exception var5_55) {
                var5_55.printStackTrace();
                return;
            }
            if (var6_54 == null) {
                return;
            }
            e.a().execute(new Runnable((List)var6_54, var3_3){
                final /* synthetic */ List b;
                final /* synthetic */ com.bykv.vk.openvk.preload.geckox.e.a c;
                {
                    this.b = list;
                    this.c = a2;
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final void run() {
                    try {
                        Context context = var0;
                        List list = this.b;
                        if (list != null) {
                            if (list.isEmpty()) {
                                return;
                            }
                            for (a a2 : list) {
                                File file = a2.e;
                                long l2 = SystemClock.uptimeMillis();
                                boolean bl = c.a((File)file);
                                long l3 = SystemClock.uptimeMillis();
                                if (bl) {
                                    b.a(context).a(a2.a, a2.b, a2.c, 200, a2.d, 0, null, l3 - l2);
                                    continue;
                                }
                                b.a(context).a(a2.a, a2.b, a2.c, 201, a2.d, 601, "delete failed", l3 - l2);
                            }
                        }
                        return;
                    }
                    catch (Exception exception) {
                        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"clean-channel", (String)"", (Throwable)exception);
                        return;
                    }
                }
            });
            return;
        }
        do {
            block19 : {
                block20 : {
                    block18 : {
                        block15 : {
                            block17 : {
                                block16 : {
                                    if (!var14_12.hasNext()) ** continue;
                                    var15_13 = (ComponentModel.a)var14_12.next();
                                    var16_14 = var15_13.a;
                                    if (var13_11.contains((Object)var16_14)) ** continue;
                                    var13_11.add((Object)var16_14);
                                    var18_15 = var15_13.b;
                                    var19_16 = var15_13.c;
                                    var20_17 = new File(var10_8, var16_14);
                                    var21_18 = "--pending-delete";
                                    if (var18_15 == 1) break block15;
                                    if (var18_15 == 2) break block16;
                                    if (var18_15 == 3) {
                                        var63_50 = new File(var10_8, var16_14);
                                        var64_51 = new StringBuilder();
                                        var64_51.append(var16_14);
                                        var64_51.append(var21_18);
                                        var67_52 = new File(var10_8, var64_51.toString());
                                        var63_50.renameTo(var67_52);
                                        var69_53 = new a(var9_7, var16_14, var18_15, 0L, var67_52);
                                        var4_4.add((Object)var69_53);
                                    }
                                    break block17;
                                }
                                if (var19_16 != null && (var44_36 = j.b((File)var20_17)) != null && !var44_36.isEmpty()) break block18;
                            }
                            var22_19 = var7_5;
                            var23_20 = var14_12;
                            break block19;
                        }
                        var22_19 = var7_5;
                        var23_20 = var14_12;
                        var24_21 = var21_18;
                        var25_22 = var19_16;
                        var26_23 = var20_17;
                        var27_24 = var18_15;
                        if (var25_22 == null || (var28_25 = j.b((File)var26_23)) == null || var28_25.isEmpty()) break block19;
                        var29_26 = var28_25.iterator();
                        break block20;
                    }
                    var45_37 = var44_36.iterator();
                    do {
                        if (!var45_37.hasNext()) ** continue;
                        var46_38 = (Long)var45_37.next();
                        if ((Long)var19_16.get(0) > var46_38) {
                            var47_39 = new StringBuilder();
                            var47_39.append((Object)var46_38);
                            var47_39.append(var21_18);
                            var50_40 = new File(var20_17, var47_39.toString());
                            new File(var20_17, String.valueOf((Object)var46_38)).renameTo(var50_40);
                            var52_41 = var46_38;
                            var54_42 = var7_5;
                            var55_43 = var21_18;
                            var56_44 = var18_15;
                            var57_45 = var14_12;
                            var58_46 = var19_16;
                            var59_47 = var20_17;
                            var60_48 = var18_15;
                            var61_49 = new a(var9_7, var16_14, var56_44, var52_41, var50_40);
                            var4_4.add((Object)var61_49);
                        } else {
                            var54_42 = var7_5;
                            var57_45 = var14_12;
                            var55_43 = var21_18;
                            var58_46 = var19_16;
                            var59_47 = var20_17;
                            var60_48 = var18_15;
                        }
                        var21_18 = var55_43;
                        var19_16 = var58_46;
                        var18_15 = var60_48;
                        var14_12 = var57_45;
                        var20_17 = var59_47;
                        var7_5 = var54_42;
                    } while (true);
                }
                while (var29_26.hasNext()) {
                    var30_27 = (Long)var29_26.next();
                    if (var25_22.contains((Object)var30_27)) {
                        var31_28 = new StringBuilder();
                        var31_28.append((Object)var30_27);
                        var31_28.append(var24_21);
                        var34_29 = var31_28.toString();
                        var35_30 = var26_23;
                        var36_31 = new File(var35_30, var34_29);
                        new File(var35_30, String.valueOf((Object)var30_27)).renameTo(var36_31);
                        var38_32 = var30_27;
                        var40_33 = var29_26;
                        var41_34 = var35_30;
                        var42_35 = new a(var9_7, var16_14, var27_24, var38_32, var36_31);
                        var4_4.add((Object)var42_35);
                    } else {
                        var41_34 = var26_23;
                        var40_33 = var29_26;
                    }
                    var29_26 = var40_33;
                    var26_23 = var41_34;
                }
            }
            var7_5 = var22_19;
            var14_12 = var23_20;
        } while (true);
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b b2) {
        if (!b2.q) {
            return;
        }
        Common common = new Common(b2.j, b2.k, b2.l, com.bykv.vk.openvk.preload.geckox.utils.a.b((Context)b2.a), h.a((Context)b2.a), b2.o, b2.n);
        StatisticModel statisticModel = new StatisticModel();
        statisticModel.common = common;
        statisticModel.packages.addAll(b.a(b2.a).a());
        if (statisticModel.packages.isEmpty()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("https://");
        stringBuilder.append(b2.m);
        stringBuilder.append("/gecko/server/packages/stats");
        String string2 = stringBuilder.toString();
        try {
            String string3 = com.bykv.vk.openvk.preload.geckox.c.b.a().a.a((Object)statisticModel);
            Response response = b2.f.doPost(string2, string3);
            if (response.code == 200) {
                if (new JSONObject(response.body).getInt("status") == 0) {
                    return;
                }
                throw new RuntimeException("upload failed");
            }
            StringBuilder stringBuilder2 = new StringBuilder("net work get failed, code: ");
            stringBuilder2.append(response.code);
            stringBuilder2.append(", url:");
            stringBuilder2.append(string2);
            throw new NetworkErrorException(stringBuilder2.toString());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    static final class a {
        String a;
        String b;
        int c;
        long d;
        File e;

        a(String string2, String string3, int n2, long l2, File file) {
            this.a = string2;
            this.b = string3;
            this.c = n2;
            this.d = l2;
            this.e = file;
        }
    }

}

