/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.accounts.NetworkErrorException
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.a.a
 *  com.bykv.vk.openvk.preload.geckox.a.c
 *  com.bykv.vk.openvk.preload.geckox.b
 *  com.bykv.vk.openvk.preload.geckox.c.b
 *  com.bykv.vk.openvk.preload.geckox.e.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.model.Common
 *  com.bykv.vk.openvk.preload.geckox.model.ComponentModel
 *  com.bykv.vk.openvk.preload.geckox.model.Response
 *  com.bykv.vk.openvk.preload.geckox.model.UpdatePackage
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  com.bykv.vk.openvk.preload.geckox.statistic.c
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.b
 *  com.bykv.vk.openvk.preload.geckox.utils.a
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.h
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.Reader
 *  java.io.StringReader
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bykv.vk.openvk.preload.geckox.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import java.io.File;
import java.io.FileFilter;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class c
extends d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b g;
    private Map<String, Map<String, Object>> h;
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> i;
    private com.bykv.vk.openvk.preload.geckox.e.a j;
    private String k;
    private com.bykv.vk.openvk.preload.geckox.statistic.model.b l = new com.bykv.vk.openvk.preload.geckox.statistic.model.b();

    private static long a(List<Pair<String, Long>> list, String string) {
        for (Pair pair : list) {
            if (!((String)pair.first).equals((Object)string)) continue;
            return (Long)pair.second;
        }
        return 0L;
    }

    /*
     * Exception decompiling
     */
    private Object a(com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>> var1, Map<String, List<Pair<String, Long>>> var2) throws Throwable {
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
    private Map<String, List<UpdatePackage>> a(Map<String, List<Pair<String, Long>>> var1_1) throws Exception {
        block14 : {
            block15 : {
                block16 : {
                    block17 : {
                        var2_2 = this.b(var1_1);
                        var3_3 = new StringBuilder("https://");
                        var3_3.append(this.g.m);
                        var3_3.append("/gecko/server/v3/package");
                        var6_4 = var3_3.toString();
                        this.l.f = h.a((Context)this.g.a);
                        var13_5 = this.g.f.doPost(var6_4, var2_2);
                        this.l.g = var13_5.code;
                        this.l.d = var13_5.msg;
                        var14_6 = this.l;
                        var15_7 = var13_5.headers;
                        var16_8 = "";
                        if (var15_7 != null && !var15_7.isEmpty()) {
                            var44_9 = (String)var15_7.get((Object)"x-tt-logid");
                            if (TextUtils.isEmpty((CharSequence)var44_9) && TextUtils.isEmpty((CharSequence)(var44_9 = (String)var15_7.get((Object)"X-Tt-Logid")))) {
                                var45_10 = (String)var15_7.get((Object)"X-TT-LOGID");
                                if (!TextUtils.isEmpty((CharSequence)var45_10)) {
                                    var16_8 = var45_10;
                                }
                            } else {
                                var16_8 = var44_9;
                            }
                        }
                        var14_6.e = var16_8;
                        if (var13_5.code != 200) break block14;
                        var21_11 = var13_5.body;
                        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])new Object[]{"response:", var21_11});
                        try {
                            var30_12 = new com.bykv.vk.openvk.preload.a.c.a<com.bykv.vk.openvk.preload.geckox.model.Response<ComponentModel>>(){}.c;
                            var31_13 = com.bykv.vk.openvk.preload.geckox.c.b.a().a;
                            if (var21_11 == null) {
                                var32_14 = null;
                            } else {
                                var43_15 = new com.bykv.vk.openvk.preload.a.d.a((Reader)new StringReader(var21_11));
                                var43_15.a = var31_13.j;
                                var32_14 = var31_13.a(var43_15, var30_12);
                                f.a(var32_14, var43_15);
                            }
                            var33_16 = var32_14;
                            if (var33_16.status != 0) break block15;
                            if (var33_16.data == null) break block16;
                        }
                        catch (Throwable var22_25) {
                            var23_26 = this.l;
                            var24_27 = new StringBuilder("json parse failed\uff1a");
                            var24_27.append(var22_25.getMessage());
                            var23_26.d = var24_27.toString();
                            com.bykv.vk.openvk.preload.geckox.statistic.c.a((com.bykv.vk.openvk.preload.geckox.b)this.g, (com.bykv.vk.openvk.preload.geckox.statistic.model.b)this.l);
                            var26_28 = new StringBuilder("json parse failed\uff1a");
                            var26_28.append(var21_11);
                            var26_28.append(" caused by:");
                            var26_28.append(var22_25.getMessage());
                            throw new b(var26_28.toString(), var22_25);
                        }
                        com.bykv.vk.openvk.preload.geckox.a.a.a((Context)this.g.a, (Map)((ComponentModel)var33_16.data).getUniversalStrategies(), (File)this.g.p, (com.bykv.vk.openvk.preload.geckox.e.a)this.j);
                        var37_17 = ((ComponentModel)var33_16.data).getPackages();
                        if (var37_17 == null || var37_17.isEmpty()) break block17;
                        var38_18 = this.g.g.iterator();
                        block5 : do lbl-1000: // 3 sources:
                        {
                            if (var38_18.hasNext() == false) return var37_17;
                            var39_19 = (String)var38_18.next();
                            var40_20 = (List)var37_17.get((Object)var39_19);
                            if (var40_20 == null || var40_20.isEmpty()) ** GOTO lbl-1000
                            var41_21 = var40_20.iterator();
                            do {
                                if (!var41_21.hasNext()) continue block5;
                                var42_22 = (UpdatePackage)var41_21.next();
                                var42_22.setAccessKey(var39_19);
                                var42_22.setLocalVersion(c.a((List<Pair<String, Long>>)((List)var1_1.get((Object)var39_19)), var42_22.getChannel()));
                            } while (true);
                            break;
                        } while (true);
                    }
                    com.bykv.vk.openvk.preload.geckox.a.a.a((com.bykv.vk.openvk.preload.geckox.b)this.g);
                    return new HashMap();
                }
                this.l.d = "check update error\uff1aresponse.data==null";
                com.bykv.vk.openvk.preload.geckox.statistic.c.a((com.bykv.vk.openvk.preload.geckox.b)this.g, (com.bykv.vk.openvk.preload.geckox.statistic.model.b)this.l);
                throw new a("check update error\uff1aresponse.data==null");
            }
            if (var33_16.status == 2000) {
                com.bykv.vk.openvk.preload.geckox.a.a.a((com.bykv.vk.openvk.preload.geckox.b)this.g);
                return new HashMap();
            }
            var34_23 = new StringBuilder("check update error\uff0cunknow status code\uff0cresponse.status\uff1a");
            var34_23.append(var33_16.status);
            this.l.d = var36_24 = var34_23.toString();
            com.bykv.vk.openvk.preload.geckox.statistic.c.a((com.bykv.vk.openvk.preload.geckox.b)this.g, (com.bykv.vk.openvk.preload.geckox.statistic.model.b)this.l);
            throw new a(var36_24);
        }
        try {
            var17_29 = new StringBuilder("net work get failed, code: ");
            var17_29.append(var13_5.code);
            var17_29.append(", url:");
            var17_29.append(var6_4);
            throw new NetworkErrorException(var17_29.toString());
        }
        catch (Exception var7_30) {
            com.bykv.vk.openvk.preload.geckox.statistic.c.a((com.bykv.vk.openvk.preload.geckox.b)this.g, (com.bykv.vk.openvk.preload.geckox.statistic.model.b)this.l);
            var8_31 = new StringBuilder("request failed\uff1aurl:");
            var8_31.append(var6_4);
            var8_31.append(", caused by:");
            var8_31.append(var7_30.getMessage());
            var12_32 = new c(var8_31.toString(), var7_30);
            throw var12_32;
        }
    }

    private void a(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return;
        }
        for (UpdatePackage updatePackage : list) {
            com.bykv.vk.openvk.preload.geckox.a.c.a((String)new File(new File(this.g.p, updatePackage.getAccessKey()), updatePackage.getChannel()).getAbsolutePath());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String b(Map<String, List<Pair<String, Long>>> map) {
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        Context context = this.g.a;
        Common common = new Common(this.g.j.longValue(), this.g.k, this.g.l, com.bykv.vk.openvk.preload.geckox.utils.a.b((Context)context), h.a((Context)context), this.g.o, this.g.n);
        checkRequestBodyModel.setCommon(common);
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Pair pair : (List)entry.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long)pair.second;
                hashMap2.put(pair.first, (Object)localChannel);
            }
            hashMap.put(entry.getKey(), (Object)hashMap2);
        }
        try {
            f f2 = com.bykv.vk.openvk.preload.geckox.c.b.a().a;
            this.l.a = f2.a((Object)hashMap);
            checkRequestBodyModel.setLocal((Map<String, Map<String, CheckRequestBodyModel.LocalChannel>>)hashMap);
            HashMap hashMap3 = new HashMap();
            for (String string : this.g.g) {
                List list;
                CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
                group.groupName = this.k;
                Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = this.i;
                if (map2 != null && !map2.isEmpty() && (list = (List)this.i.get((Object)string)) != null && !list.isEmpty()) {
                    group.targetChannels = new ArrayList();
                    group.targetChannels.addAll((Collection)list);
                }
                hashMap3.put((Object)string, (Object)group);
            }
            this.l.b = f2.a((Object)hashMap3);
            checkRequestBodyModel.setDeployments((Map<String, Object>)hashMap3);
            Map<String, Map<String, Object>> map3 = this.h;
            if (map3 == null) return f2.a(checkRequestBodyModel);
            this.l.c = f2.a(map3);
            checkRequestBodyModel.setCustom(this.h);
            return f2.a(checkRequestBodyModel);
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    private static void b(List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> list) {
        if (list == null) {
            return;
        }
        for (Pair pair : list) {
            try {
                ((com.bykv.vk.openvk.preload.geckox.g.a)pair.second).a();
            }
            catch (Exception exception) {
                com.bykv.vk.openvk.preload.geckox.h.b.b((String)"gecko-debug-tag", (String)"releaseLock:", (Throwable)exception);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> c(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator = list.iterator();
        do {
            if (!iterator.hasNext()) {
                list.clear();
                list.addAll((Collection)arrayList2);
                return arrayList;
            }
            UpdatePackage updatePackage = (UpdatePackage)iterator.next();
            try {
                File file = new File(new File(this.g.p, updatePackage.getAccessKey()), updatePackage.getChannel());
                if (file.isFile()) {
                    com.bykv.vk.openvk.preload.geckox.utils.c.a((File)file);
                }
                if (!file.mkdirs() && !file.isDirectory()) {
                    Object[] arrobject = new Object[]{"can not create channel dir\uff1a", file.getAbsolutePath()};
                    com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
                    StringBuilder stringBuilder = new StringBuilder("can not create channel dir:");
                    stringBuilder.append(file.getAbsolutePath());
                    throw new RuntimeException(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(file.getAbsolutePath());
                stringBuilder.append(File.separator);
                stringBuilder.append("update.lock");
                com.bykv.vk.openvk.preload.geckox.g.a a2 = com.bykv.vk.openvk.preload.geckox.g.a.a(stringBuilder.toString());
                if (a2 != null) {
                    arrayList.add((Object)new Pair((Object)updatePackage.getChannel(), (Object)a2));
                    arrayList2.add((Object)updatePackage);
                    continue;
                }
                updatePackage.getChannel();
            }
            catch (Exception exception) {
                com.bykv.vk.openvk.preload.geckox.h.b.b((String)"gecko-debug-tag", (String)"filterChannel:", (Throwable)exception);
                updatePackage.getChannel();
                continue;
            }
            break;
        } while (true);
    }

    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (com.bykv.vk.openvk.preload.geckox.b)arrobject[0];
        this.h = (Map)arrobject[1];
        this.i = (Map)arrobject[2];
        this.j = (com.bykv.vk.openvk.preload.geckox.e.a)arrobject[3];
        this.k = (String)arrobject[4];
    }

    public static final class a
    extends RuntimeException {
        a(String string) {
            super(string);
        }
    }

    public static final class b
    extends RuntimeException {
        b(String string, Throwable throwable) {
            super(string, throwable);
        }
    }

    public static final class c
    extends RuntimeException {
        c(String string, Throwable throwable) {
            super(string, throwable);
        }
    }

}

