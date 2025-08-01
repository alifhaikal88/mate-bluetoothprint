/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.h
 *  com.bytedance.sdk.openadsdk.utils.y
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileWriter
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.bytedance.sdk.openadsdk.utils.h;
import com.bytedance.sdk.openadsdk.utils.y;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap();

    public static a a(String string) {
        a a2 = (a)a.get((Object)string);
        if (a2 == null) {
            a2 = b.b(string);
        }
        return a2;
    }

    private static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new a(jSONObject);
    }

    public static void a() {
        File file = b.b();
        if (file.exists()) {
            file.delete();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(JSONArray var0) {
        block15 : {
            block14 : {
                if (var0 == null) {
                    return;
                }
                var1_1 = b.b();
                var2_2 = var1_1.getParent();
                var3_3 = new StringBuilder();
                var3_3.append(var1_1.getName());
                var3_3.append(".tmp");
                var6_4 = new File(var2_2, var3_3.toString());
                var7_5 = null;
                var20_6 = var6_4.exists();
                var7_5 = null;
                if (var20_6) {
                    var6_4.delete();
                }
                var22_7 = new FileWriter(var6_4);
                try {
                    var22_7.write(var0.toString());
                    var6_4.renameTo(var1_1);
                    y.a((String)"tt_sdk_settings", (Context)o.a()).a("ad_slot_conf");
                }
                catch (Throwable var18_8) {
                    var7_5 = var22_7;
                    break block14;
                }
                catch (Exception var8_11) {
                    var7_5 = var22_7;
                    ** GOTO lbl-1000
                }
                if (var6_4.exists()) {
                    var6_4.delete();
                }
                h.a((Closeable)var22_7);
                break block15;
                catch (Throwable var18_9) {
                    break block14;
                }
                catch (Exception var8_12) {
                    // empty catch block
                }
lbl-1000: // 2 sources:
                {
                    Log.e((String)"SdkSettings.AdSlot", (String)"saveAdSlotToLocal: ", (Throwable)var8_13);
                }
                if (var6_4.exists()) {
                    var6_4.delete();
                }
                h.a(var7_5);
                break block15;
            }
            if (var6_4.exists()) {
                var6_4.delete();
            }
            h.a(var7_5);
            throw var18_10;
        }
        var10_14 = b.b(var0);
        if (var10_14.isEmpty() != false) return;
        var11_15 = var10_14.entrySet().iterator();
        while (var11_15.hasNext() != false) {
            var12_16 = (Map.Entry)var11_15.next();
            var13_17 = (String)var12_16.getKey();
            var14_18 = (a)var12_16.getValue();
            if (var14_18.G) {
                var16_19 = (a)b.a.get((Object)var13_17);
                if (var16_19 == null) continue;
                var16_19.N = var14_18.M;
                continue;
            }
            b.a.put((Object)var13_17, (Object)var14_18);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(boolean var0) {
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

    private static a b(String string) {
        return new a(string, 1);
    }

    private static File b() {
        return new File(o.a().getFilesDir(), "tt_ads_conf");
    }

    /*
     * Exception decompiling
     */
    private static HashMap<String, a> b(JSONArray var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ALOAD_1 : trying to set 1 previously set to 0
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
}

