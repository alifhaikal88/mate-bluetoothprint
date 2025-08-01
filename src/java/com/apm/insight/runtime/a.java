/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.entity.b
 *  com.apm.insight.i
 *  com.apm.insight.k.a
 *  com.apm.insight.l.l
 *  com.apm.insight.runtime.o
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentLinkedQueue
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.runtime;

import com.apm.insight.entity.b;
import com.apm.insight.i;
import com.apm.insight.l.l;
import com.apm.insight.runtime.e;
import com.apm.insight.runtime.o;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private static ConcurrentLinkedQueue<Object> a = new ConcurrentLinkedQueue();

    public static /* varargs */ int a(int n2, String ... arrstring) {
        return l.a((JSONObject)a.a(), (int)n2, (String[])arrstring);
    }

    public static /* varargs */ int a(String ... arrstring) {
        return l.a((JSONObject)a.a(), (int)-1, (String[])arrstring);
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject("exception_modules");
        if (jSONObject2 != null) {
            return jSONObject2.optString("npth");
        }
        return null;
    }

    public static JSONObject a() {
        return e.c(i.a().e());
    }

    public static JSONObject a(JSONArray jSONArray, String string) {
        if (jSONArray != null) {
            if (jSONArray.length() == 0) {
                return null;
            }
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                JSONObject jSONObject = jSONArray.optJSONObject(i2).optJSONObject(string);
                if (jSONObject == null) continue;
                return jSONObject;
            }
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public static void a(JSONArray var0, boolean var1) {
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

    public static boolean a(Object object) {
        String string = b.b((Object)object);
        if (string != null) {
            return e.b(string);
        }
        return false;
    }

    public static boolean a(Object object, String string) {
        String string2 = b.b((Object)object);
        if (string2 != null) {
            e e2 = e.d(string2);
            if (e2 == null) {
                return false;
            }
            return e2.a(string);
        }
        return false;
    }

    public static boolean a(String string) {
        if (!e.b(string)) {
            com.apm.insight.k.a.b();
        }
        return e.f(string);
    }

    public static boolean b() {
        return o.e();
    }

    public static boolean b(String string) {
        if (!e.b(string)) {
            com.apm.insight.k.a.b();
        }
        return e.h(string);
    }

    public static JSONArray c() {
        return l.a((JSONObject)a.a(), (String[])new String[]{"custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore"});
    }

    public static boolean c(String string) {
        if (!e.b(string)) {
            com.apm.insight.k.a.b();
        }
        return e.g(string);
    }

    public static boolean d() {
        return a.a("custom_event_settings", "npth_simple_setting", "disable_looper_monitor") == 1;
    }

    public static boolean e() {
        return a.a("custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native") == 1;
    }

    public static boolean f() {
        return a.a("custom_event_settings", "npth_simple_setting", "anr_with_traces_txt") == 1;
    }

    public static boolean g() {
        return a.a("custom_event_settings", "npth_simple_setting", "upload_crash_crash") == 1;
    }

    public static boolean h() {
        return a.a("custom_event_settings", "npth_simple_setting", "force_apm_crash") == 1;
    }

    public static boolean i() {
        return a.a("custom_event_settings", "npth_simple_setting", "enable_killed_anr") == 1;
    }

    public static boolean j() {
        return a.a("custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace") == 1;
    }
}

