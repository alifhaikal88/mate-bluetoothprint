/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.environment.c;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.c.a;
import com.ironsource.environment.c.b;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class e {
    public static void a(Context context) {
        b.a.a.b(context);
    }

    /*
     * Exception decompiling
     */
    public static void a(String var0, a.a var1) {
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

    public static void a(String string, Object object) {
        b.a.a.a(string, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(String string, Object object, a.a a2) {
        try {
            String string2 = a2.name();
            b b2 = b.a.a;
            JSONObject jSONObject = b2.a(ContextProvider.getInstance().getApplicationContext()).optJSONObject("adunit_data");
            if (jSONObject == null) {
                b2.a("adunit_data", (Object)new JSONObject().put(string2, (Object)new JSONObject().put(string, object)));
                return;
            }
            JSONObject jSONObject2 = jSONObject.optJSONObject(string2);
            if (jSONObject2 == null) {
                b2.a("adunit_data", (Object)jSONObject.put(string2, (Object)new JSONObject().put(string, object)));
                return;
            }
            b2.a("adunit_data", (Object)jSONObject.put(string2, (Object)jSONObject2.put(string, object)));
            return;
        }
        catch (JSONException jSONException) {}
    }

    public static void a(String string, JSONObject jSONObject) {
        b b2 = b.a.a;
        if (jSONObject == null) {
            return;
        }
        try {
            Object object = b2.a.get((Object)string);
            if (!(object instanceof JSONObject)) {
                b2.a(string, (Object)jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject)object;
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                jSONObject2.putOpt(string2, jSONObject.opt(string2));
            }
            b2.a(string, (Object)jSONObject2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static void a(Map<String, Object> map) {
        b b2 = b.a.a;
        if (map != null) {
            try {
                for (String string : map.keySet()) {
                    if (!map.containsKey((Object)string)) continue;
                    b2.a(string, map.get((Object)string));
                }
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

