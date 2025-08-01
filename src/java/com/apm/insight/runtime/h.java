/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.c
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.r
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.c;
import com.apm.insight.l.i;
import com.apm.insight.l.o;
import com.apm.insight.l.r;
import com.apm.insight.runtime.a;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class h {
    private Context a;
    private HashMap<String, Long> b = null;
    private int c = 50;
    private int d = 100;

    public h(Context context) {
        this.a = context;
        this.b = this.c();
        this.b();
    }

    private void a(File file) {
        File file2 = o.g((Context)this.a);
        file.renameTo(new File(file2, String.valueOf((long)System.currentTimeMillis())));
        Object[] arrobject = file2.list();
        if (arrobject == null) {
            return;
        }
        if (arrobject.length > 5) {
            Arrays.sort((Object[])arrobject);
            new File(file2, (String)arrobject[0]).delete();
        }
    }

    private void b() {
        this.c = a.a(this.c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.d = a.a(this.d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    /*
     * Exception decompiling
     */
    private HashMap<String, Long> c() {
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

    public void a() {
        HashMap<String, Long> hashMap = this.b;
        Long l2 = (Long)hashMap.remove((Object)"time");
        if (l2 == null) {
            c.a().a("NPTH_CATCH", (Throwable)new RuntimeException("err times, no time"));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)l2);
        stringBuilder.append('\n');
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuilder.append((String)entry.getKey());
            stringBuilder.append(' ');
            stringBuilder.append(entry.getValue());
            stringBuilder.append('\n');
        }
        try {
            i.a((File)o.h((Context)this.a), (String)stringBuilder.toString(), (boolean)false);
        }
        catch (IOException iOException) {}
    }

    public boolean a(String string) {
        if (string == null) {
            string = "default";
        }
        long l2 = r.a(this.b, (String)"all", (Long)1L);
        return r.a(this.b, (String)string, (Long)1L) < (long)this.c && l2 < (long)this.d;
    }
}

