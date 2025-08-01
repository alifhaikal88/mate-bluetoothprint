/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.d.g
 *  com.bykv.vk.openvk.preload.geckox.d.h
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel$DownloadFailRecords
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.a
 *  com.bykv.vk.openvk.preload.geckox.utils.h
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.preload.geckox.statistic;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.d.g;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.statistic.a;
import com.bykv.vk.openvk.preload.geckox.statistic.c;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.h;
import java.util.List;
import org.json.JSONObject;

public final class b {
    public static com.bykv.vk.openvk.preload.b.b.a a(final Context context) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
                super.a(b2, d2);
                Pair pair = (Pair)b2.b(g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                a2.v = ((Uri)pair.first).toString();
                a2.p = h.a((Context)context);
                a2.x = SystemClock.uptimeMillis();
                a2.r = ((UpdatePackage)pair.second).getFullPackage().getId();
                a2.c = ((UpdatePackage)pair.second).getChannel();
                if (!TextUtils.isEmpty((CharSequence)((UpdatePackage)pair.second).getAccessKey())) {
                    a2.a = ((UpdatePackage)pair.second).getAccessKey();
                }
                if (!TextUtils.isEmpty((CharSequence)((UpdatePackage)pair.second).getGroupName())) {
                    a2.b = ((UpdatePackage)pair.second).getGroupName();
                }
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
                super.a(b2, d2, throwable);
                Pair pair = (Pair)b2.b(g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                String string = ((Uri)pair.first).toString();
                a2.B = false;
                a2.y = SystemClock.uptimeMillis();
                a2.w.add((Object)new StatisticModel.PackageStatisticModel.DownloadFailRecords(string, throwable.getMessage()));
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
                super.b(b2, d2);
                Pair pair = (Pair)b2.b(g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                a2.B = true;
                a2.y = SystemClock.uptimeMillis();
            }
        };
    }

    public static com.bykv.vk.openvk.preload.b.b.a a(final com.bykv.vk.openvk.preload.geckox.b b2) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.a(b22, d2);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onStart");
                    jSONObject.put(stringBuilder.toString(), (Object)"");
                }
                catch (Throwable throwable) {}
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.a(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                    c.a(b2, a.a(d2.f));
                }
                catch (Throwable throwable2) {}
            }

            /*
             * Exception decompiling
             */
            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> var1, d var2) {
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
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b22, d d2, Throwable throwable) {
                super.b(b22, d2, throwable);
                try {
                    JSONObject jSONObject = b2.r;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(d2.getClass().getSimpleName());
                    stringBuilder.append("onChainException");
                    jSONObject.put(stringBuilder.toString(), (Object)throwable.toString());
                    c.a(b2, a.a(d2.f));
                }
                catch (Throwable throwable2) {}
            }

            @Override
            public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> b22, d d2) {
                super.c(b22, d2);
                try {
                    c.a(b2, a.a(d2.f));
                }
                catch (Throwable throwable) {}
            }
        };
    }

    public static com.bykv.vk.openvk.preload.b.b.a b(final Context context) {
        return new com.bykv.vk.openvk.preload.b.b.a(){

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
                super.a(b2, d2);
                Pair pair = (Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                a2.d = ((Uri)pair.first).toString();
                a2.p = h.a((Context)context);
                a2.f = SystemClock.uptimeMillis();
                a2.q = ((UpdatePackage)pair.second).getPatch().getId();
                a2.r = ((UpdatePackage)pair.second).getFullPackage().getId();
                a2.c = ((UpdatePackage)pair.second).getChannel();
            }

            @Override
            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
                super.a(b2, d2, throwable);
                Pair pair = (Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                String string = ((Uri)pair.first).toString();
                a2.h = false;
                a2.g = SystemClock.uptimeMillis();
                a2.e.add((Object)new StatisticModel.PackageStatisticModel.DownloadFailRecords(string, throwable.getMessage()));
            }

            @Override
            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
                super.b(b2, d2);
                Pair pair = (Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = a.a(d2.f).a(((UpdatePackage)pair.second).getChannel());
                a2.h = true;
                a2.g = SystemClock.uptimeMillis();
            }
        };
    }

}

