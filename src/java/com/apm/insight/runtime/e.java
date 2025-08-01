/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.l.l
 *  com.apm.insight.l.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.apm.insight.runtime;

import com.apm.insight.l.l;
import com.apm.insight.l.q;
import java.util.HashMap;
import org.json.JSONObject;

public class e {
    private static HashMap<String, e> a = new HashMap();
    private JSONObject b = null;
    private JSONObject c = null;
    private boolean d = false;
    private String e;

    public e(JSONObject jSONObject, String string) {
        this.e = string;
        this.a(jSONObject);
        a.put((Object)this.e, (Object)this);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("after update aid ");
        stringBuilder.append(string);
        q.a((Object)stringBuilder.toString());
    }

    public static void a(String string, JSONObject jSONObject) {
        e e2 = (e)a.get((Object)string);
        if (e2 != null) {
            e2.a(jSONObject);
            return;
        }
        new e(jSONObject, string);
    }

    private void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        this.b = jSONObject;
        if (jSONObject != null && (jSONObject2 = jSONObject.optJSONObject("error_module")) != null) {
            int n2 = jSONObject2.optInt("switcher");
            int n3 = jSONObject2.optInt("err_sampling_rate");
            int n4 = 1;
            if (n2 != n4 || n3 != n4) {
                n4 = 0;
            }
            this.d = n4;
        }
    }

    public static boolean b(String string) {
        return a.get((Object)string) != null;
    }

    public static JSONObject c(String string) {
        e e2 = (e)a.get((Object)string);
        if (e2 != null) {
            return e2.a();
        }
        return null;
    }

    public static e d(String string) {
        return (e)a.get((Object)string);
    }

    /*
     * Exception decompiling
     */
    public static long e(String var0) {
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

    public static boolean f(String string) {
        e e2 = (e)a.get((Object)string);
        return e2 != null && e2.b();
    }

    public static boolean g(String string) {
        e e2 = (e)a.get((Object)string);
        return e2 != null && e2.c();
    }

    public static boolean h(String string) {
        e e2 = (e)a.get((Object)string);
        return e2 != null && e2.d();
    }

    public JSONObject a() {
        return this.b;
    }

    public boolean a(String string) {
        if (this.b == null) {
            return false;
        }
        return this.d;
    }

    public boolean b() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            if (1 == l.a((JSONObject)jSONObject, (int)0, (String[])new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }

    public boolean c() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            if (1 == l.a((JSONObject)jSONObject, (int)0, (String[])new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }

    public boolean d() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            if (1 == l.a((JSONObject)jSONObject, (int)0, (String[])new String[]{"crash_module", "switcher"})) {
                return true;
            }
        }
        return false;
    }
}

