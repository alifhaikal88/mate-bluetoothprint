/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.accounts.NetworkErrorException
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel$DownloadFailRecords
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.a
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.b
 *  com.bykv.vk.openvk.preload.geckox.utils.a
 *  com.bykv.vk.openvk.preload.geckox.utils.h
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.UUID
 *  java.util.concurrent.Executor
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.vk.openvk.preload.geckox.statistic.a;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.statistic.model.b;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public final class c {
    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list != null && !list.isEmpty()) {
            return list.size();
        }
        return null;
    }

    private static JSONObject a(StatisticModel.PackageStatisticModel packageStatisticModel, Common common) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", (Object)"gecko");
        jSONObject.put("region", (Object)common.region);
        jSONObject.put("err_code", (Object)packageStatisticModel.errCode);
        jSONObject.put("err_msg", (Object)packageStatisticModel.errMsg);
        jSONObject.put("sdk_version", (Object)common.sdkVersion);
        jSONObject.put("access_key", (Object)packageStatisticModel.accessKey);
        jSONObject.put("stats_type", (Object)packageStatisticModel.statsType);
        jSONObject.put("device_id", (Object)common.deviceId);
        Long l2 = packageStatisticModel.patchId;
        long l3 = 0L;
        long l4 = l2 == null ? l3 : packageStatisticModel.patchId;
        jSONObject.put("patch_id", l4);
        jSONObject.put("group_name", (Object)packageStatisticModel.groupName);
        jSONObject.put("os", common.os);
        jSONObject.put("app_version", (Object)common.appVersion);
        jSONObject.put("device_model", (Object)common.deviceModel);
        jSONObject.put("channel", (Object)packageStatisticModel.channel);
        long l5 = packageStatisticModel.id == null ? l3 : packageStatisticModel.id;
        jSONObject.put("id", l5);
        jSONObject.put("ac", (Object)common.ac);
        int n2 = packageStatisticModel.downloadRetryTimes == null ? 0 : packageStatisticModel.downloadRetryTimes;
        jSONObject.put("download_retry_times", n2);
        String string = packageStatisticModel.downloadUrl;
        String string2 = "";
        String string3 = string == null ? string2 : packageStatisticModel.downloadUrl;
        jSONObject.put("download_url", (Object)string3);
        jSONObject.put("download_duration", (Object)packageStatisticModel.downloadDuration);
        if (packageStatisticModel.downloadFailRecords != null) {
            string2 = packageStatisticModel.downloadFailRecords;
        }
        jSONObject.put("download_fail_records", (Object)string2);
        jSONObject.put("log_id", (Object)packageStatisticModel.logId);
        long l6 = packageStatisticModel.activeCheckDuration == null ? l3 : packageStatisticModel.activeCheckDuration;
        jSONObject.put("active_check_duration", l6);
        if (packageStatisticModel.applyDuration != null) {
            l3 = packageStatisticModel.applyDuration;
        }
        jSONObject.put("apply_duration", l3);
        return jSONObject;
    }

    /*
     * Exception decompiling
     */
    public static void a(com.bykv.vk.openvk.preload.geckox.b var0, a var1) {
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

    public static void a(com.bykv.vk.openvk.preload.geckox.b b2, b b3) {
        IStatisticMonitor iStatisticMonitor = b2.e;
        if (iStatisticMonitor != null) {
            try {
                iStatisticMonitor.upload("geckosdk_query_pkgs", c.b(b2, b3));
                return;
            }
            catch (Throwable throwable) {
                com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (String)"UploadStatistic.upload:", (Throwable)throwable);
            }
        }
    }

    private static void a(final com.bykv.vk.openvk.preload.geckox.b b2, final String string) {
        StringBuilder stringBuilder = new StringBuilder("https://");
        stringBuilder.append(b2.m);
        stringBuilder.append("/gecko/server/packages/stats");
        final String string2 = stringBuilder.toString();
        b2.b.execute(new Runnable(){

            public final void run() {
                for (int i2 = 0; i2 < 3; ++i2) {
                    try {
                        Response response = b2.f.doPost(string2, string);
                        if (response.code == 200) {
                            if (new JSONObject(response.body).getInt("status") != 0) continue;
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder("net work get failed, code: ");
                        stringBuilder.append(response.code);
                        stringBuilder.append(", url:");
                        stringBuilder.append(string2);
                        throw new NetworkErrorException(stringBuilder.toString());
                    }
                    catch (Exception exception) {
                        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (String)"upload statistic:", (Throwable)exception);
                    }
                }
            }
        });
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a a2, List<StatisticModel.PackageStatisticModel> list) {
        if (a2.B && a2.C) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add((Object)packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = a2.a;
            packageStatisticModel.groupName = a2.b;
            packageStatisticModel.channel = a2.c;
            packageStatisticModel.ac = a2.p;
            packageStatisticModel.id = a2.r;
            packageStatisticModel.downloadRetryTimes = c.a((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a2.w);
            packageStatisticModel.downloadUrl = a2.v;
            packageStatisticModel.downloadFailRecords = c.b((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a2.w);
            packageStatisticModel.downloadDuration = a2.y - a2.x;
            if (a2.D) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add((Object)packageStatisticModel2);
                packageStatisticModel2.accessKey = a2.a;
                packageStatisticModel2.groupName = a2.b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.id = a2.r;
                packageStatisticModel2.channel = a2.c;
                packageStatisticModel2.activeCheckDuration = a2.z - a2.y;
                packageStatisticModel2.applyDuration = a2.A - a2.z;
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add((Object)packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = a2.a;
            packageStatisticModel3.groupName = a2.b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.id = a2.r;
            packageStatisticModel3.channel = a2.c;
            packageStatisticModel3.errMsg = a2.F;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
        list.add((Object)packageStatisticModel);
        packageStatisticModel.statsType = 1;
        packageStatisticModel.accessKey = a2.a;
        packageStatisticModel.groupName = a2.b;
        packageStatisticModel.channel = a2.c;
        packageStatisticModel.ac = a2.p;
        packageStatisticModel.id = a2.r;
        packageStatisticModel.downloadRetryTimes = c.a((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a2.w);
        packageStatisticModel.downloadUrl = a2.v;
        packageStatisticModel.downloadFailRecords = c.b((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a2.w);
        if (!a2.B) {
            packageStatisticModel.errCode = "300";
            if (a2.w != null && !a2.w.isEmpty()) {
                packageStatisticModel.errMsg = ((StatisticModel.PackageStatisticModel.DownloadFailRecords)a2.w.get((int)0)).reason;
                return;
            }
        } else if (!a2.C) {
            packageStatisticModel.errCode = "450";
            packageStatisticModel.errMsg = a2.E;
        }
    }

    private static StatisticModel b(com.bykv.vk.openvk.preload.geckox.b b2, a a2) {
        ArrayList arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a a3 : a2.a()) {
            block13 : {
                block14 : {
                    block12 : {
                        if (a3.d == null && a3.f == 0L) break block12;
                        if (!a3.h || !a3.i) break block13;
                        StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                        arrayList.add((Object)packageStatisticModel);
                        packageStatisticModel.statsType = 100;
                        packageStatisticModel.groupName = a3.b;
                        packageStatisticModel.accessKey = a3.a;
                        packageStatisticModel.channel = a3.c;
                        packageStatisticModel.ac = a3.p;
                        packageStatisticModel.id = a3.r;
                        packageStatisticModel.patchId = a3.q;
                        packageStatisticModel.downloadRetryTimes = c.a((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
                        packageStatisticModel.downloadUrl = a3.d;
                        packageStatisticModel.downloadFailRecords = c.b((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
                        packageStatisticModel.downloadDuration = a3.g - a3.f;
                        if (a3.j) break block14;
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add((Object)packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = a3.c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = a3.t;
                        packageStatisticModel2.ac = a3.p;
                        packageStatisticModel2.patchId = a3.q;
                        packageStatisticModel2.id = a3.r;
                        packageStatisticModel2.downloadRetryTimes = c.a((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
                        packageStatisticModel2.downloadUrl = a3.d;
                        packageStatisticModel2.downloadFailRecords = c.b((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
                    }
                    c.a(a3, (List<StatisticModel.PackageStatisticModel>)arrayList);
                    continue;
                }
                if (a3.k) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add((Object)packageStatisticModel);
                    packageStatisticModel.accessKey = a3.a;
                    packageStatisticModel.groupName = a3.b;
                    packageStatisticModel.statsType = 102;
                    packageStatisticModel.patchId = a3.q;
                    packageStatisticModel.id = a3.r;
                    packageStatisticModel.channel = a3.c;
                    packageStatisticModel.activeCheckDuration = a3.n - a3.g;
                    packageStatisticModel.applyDuration = a3.o - a3.n;
                    continue;
                }
                StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                arrayList.add((Object)packageStatisticModel);
                packageStatisticModel.accessKey = a3.a;
                packageStatisticModel.groupName = a3.b;
                packageStatisticModel.statsType = 103;
                packageStatisticModel.errCode = "501";
                packageStatisticModel.channel = a3.c;
                packageStatisticModel.patchId = a3.q;
                packageStatisticModel.id = a3.r;
                packageStatisticModel.errMsg = a3.u;
                c.a(a3, (List<StatisticModel.PackageStatisticModel>)arrayList);
                continue;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            arrayList.add((Object)packageStatisticModel);
            packageStatisticModel.statsType = 101;
            packageStatisticModel.accessKey = a3.a;
            packageStatisticModel.groupName = a3.b;
            packageStatisticModel.channel = a3.c;
            packageStatisticModel.ac = a3.p;
            packageStatisticModel.patchId = a3.q;
            packageStatisticModel.id = a3.r;
            packageStatisticModel.downloadRetryTimes = c.a((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
            packageStatisticModel.downloadUrl = a3.d;
            packageStatisticModel.downloadFailRecords = c.b((List<StatisticModel.PackageStatisticModel.DownloadFailRecords>)a3.e);
            if (!a3.h) {
                packageStatisticModel.errCode = "301";
                if (a3.e != null && !a3.e.isEmpty()) {
                    packageStatisticModel.errMsg = ((StatisticModel.PackageStatisticModel.DownloadFailRecords)a3.e.get((int)0)).reason;
                }
            } else if (!a3.i) {
                packageStatisticModel.errCode = "402";
                packageStatisticModel.errMsg = a3.s;
            }
            c.a(a3, (List<StatisticModel.PackageStatisticModel>)arrayList);
        }
        Context context = b2.a;
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.b.a(context).a());
        if (arrayList.isEmpty()) {
            return null;
        }
        String string = com.bykv.vk.openvk.preload.geckox.utils.a.b((Context)context);
        String string2 = h.a((Context)context);
        Common common = new Common(b2.j, b2.k, b2.l, string, string2, b2.o, b2.n);
        StatisticModel statisticModel = new StatisticModel();
        statisticModel.common = common;
        statisticModel.packages = arrayList;
        String string3 = UUID.randomUUID().toString();
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            ((StatisticModel.PackageStatisticModel)iterator.next()).logId = string3;
        }
        return statisticModel;
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list != null && !list.isEmpty()) {
            return list;
        }
        return null;
    }

    private static JSONObject b(com.bykv.vk.openvk.preload.geckox.b b2, b b3) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", (Object)"gecko");
        jSONObject.put("device_id", (Object)b2.l);
        jSONObject.put("os", 0);
        jSONObject.put("app_version", (Object)b2.k);
        jSONObject.put("api_version", (Object)"v3");
        jSONObject.put("aid", b2.j.longValue());
        jSONObject.put("x_tt_logid", (Object)b3.e);
        jSONObject.put("http_status", b3.g);
        jSONObject.put("err_msg", (Object)b3.d);
        if (TextUtils.isEmpty((CharSequence)b3.e)) {
            jSONObject.put("deployments_info", (Object)b3.b);
            jSONObject.put("local_info", (Object)b3.a);
            jSONObject.put("custom_info", (Object)b3.c);
        } else {
            jSONObject.put("deployments_info", (Object)"");
            jSONObject.put("local_info", (Object)"");
            jSONObject.put("custom_info", (Object)"");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.VERSION.SDK_INT);
        jSONObject.put("os_version", (Object)stringBuilder.toString());
        jSONObject.put("device_platform", (Object)"android");
        jSONObject.put("device_model", (Object)Build.MODEL);
        jSONObject.put("ac", (Object)b3.f);
        return jSONObject;
    }

}

