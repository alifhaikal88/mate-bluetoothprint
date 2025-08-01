/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.ICommonParams
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.ICommonParams;
import java.util.Map;

public class d {
    private Context a;
    private ICommonParams b;
    private ICommonParams c;

    public d(Context context, ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    public d(Context context, ICommonParams iCommonParams, d d2) {
        this.a = context;
        this.b = iCommonParams;
        ICommonParams iCommonParams2 = d2 == null ? null : d2.b;
        this.c = iCommonParams2;
    }

    public static String a(Map<String, Object> map, String string) {
        Object object;
        if (map != null && (object = map.get((Object)string)) != null) {
            return String.valueOf((Object)object);
        }
        return null;
    }

    public static boolean a(Map<String, Object> map) {
        return map == null || map.isEmpty() || !map.containsKey((Object)"app_version") && !map.containsKey((Object)"version_name") || !map.containsKey((Object)"version_code") || !map.containsKey((Object)"update_version_code");
        {
        }
    }

    public Map<String, Object> a() {
        Map<String, Object> map = this.b();
        if (d.a(map, "aid") == null) {
            map.put((Object)"aid", (Object)4444);
        }
        return map;
    }

    /*
     * Exception decompiling
     */
    public Map<String, Object> b() {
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

    public ICommonParams c() {
        return this.b;
    }

    public String d() {
        try {
            String string = this.b.getDeviceId();
            return string;
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    public String e() {
        try {
            String string = String.valueOf((Object)this.b.getCommonParams().get((Object)"aid"));
            return string;
        }
        catch (Throwable throwable) {
            return "4444";
        }
    }

    public long f() {
        try {
            long l2 = this.b.getUserId();
            return l2;
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }
}

