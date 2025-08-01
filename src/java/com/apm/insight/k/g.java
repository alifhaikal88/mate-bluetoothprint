/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.apm.insight.entity.c
 *  com.apm.insight.h
 *  com.apm.insight.k.a
 *  com.apm.insight.l.q
 *  com.apm.insight.runtime.a
 *  com.apm.insight.runtime.o
 *  com.apm.insight.runtime.p
 *  com.apm.insight.runtime.u
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ConcurrentLinkedQueue
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.entity.c;
import com.apm.insight.h;
import com.apm.insight.k.a;
import com.apm.insight.l.q;
import com.apm.insight.runtime.o;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.u;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

public final class g {
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<c>> a = new ConcurrentHashMap();
    private static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> b = new HashMap();
    private static volatile g c;
    private final u d = p.b();
    private volatile boolean e = false;
    private Runnable f = new Runnable(){

        public void run() {
            if (Npth.isStopUpload()) {
                return;
            }
            if (!b.isEmpty() && o.e()) {
                g.f();
            }
            g.this.c();
            g.this.d.a(g.this.f, 30000L);
        }
    };

    private g() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static g a() {
        if (c != null) return c;
        Class<g> class_ = g.class;
        synchronized (g.class) {
            if (c != null) return c;
            c = new g();
            // ** MonitorExit[var1] (shouldn't be in output)
            return c;
        }
    }

    public static void a(c c2) {
        g.a(h.a(), c2);
    }

    public static void a(final Object object, final c c2) {
        Handler handler = p.b().a();
        if (handler != null && handler.getLooper() == Looper.myLooper()) {
            if (object == null) {
                object = h.a();
            }
            if (!o.e()) {
                q.a((String)"EventUploadQueue", (Object)"enqueue before init.");
                g.c(object, c2);
                return;
            }
            if (!com.apm.insight.runtime.a.a((Object)object)) {
                a.b();
            }
            g.f();
            String string = null;
            try {
                string = c2.h().getString("log_type");
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
            if (!TextUtils.isEmpty((CharSequence)string) && com.apm.insight.runtime.a.a((Object)object, (String)string)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("logType ");
                stringBuilder.append(string);
                stringBuilder.append(" enqueued");
                q.a((String)"EventUploadQueue", (Object)stringBuilder.toString());
                g.b(object, c2);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("logType ");
            stringBuilder.append(string);
            stringBuilder.append(" not sampled");
            q.a((String)"EventUploadQueue", (Object)stringBuilder.toString());
            return;
        }
        p.b().a(new Runnable(){

            public void run() {
                g.a(object, c2);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object object, c c2) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<c>> concurrentHashMap;
        Object object2 = object;
        synchronized (object2) {
            concurrentHashMap = a;
            concurrentLinkedQueue = (ConcurrentLinkedQueue)concurrentHashMap.get(object);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                concurrentHashMap.put(object, (Object)concurrentLinkedQueue);
            }
        }
        concurrentLinkedQueue.add((Object)c2);
        int n2 = concurrentHashMap.size();
        boolean bl = n2 >= 30;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[enqueue] size=");
        stringBuilder.append(n2);
        q.b((Object)stringBuilder.toString());
        if (bl) {
            g.g();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static void c(Object object, c c2) {
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> hashMap;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        String string = c2.h().getString("log_type");
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<c>>> hashMap2 = hashMap = b;
        // MONITORENTER : hashMap2
        HashMap hashMap3 = (HashMap)hashMap.get((Object)string);
        if (hashMap3 == null) {
            hashMap3 = new HashMap();
            hashMap.put(object, (Object)hashMap3);
        }
        if ((concurrentLinkedQueue = (ConcurrentLinkedQueue)hashMap3.get((Object)string)) == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            hashMap3.put((Object)string, (Object)concurrentLinkedQueue);
        }
        // MONITOREXIT : hashMap2
        try {
            concurrentLinkedQueue.add((Object)c2);
            if (concurrentLinkedQueue.size() <= 100) return;
            concurrentLinkedQueue.poll();
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
    }

    /*
     * Exception decompiling
     */
    private static void f() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : ALOAD : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    private static void g() {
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

    public void b() {
        if (a.isEmpty()) {
            this.d.a(this.f, 30000L);
            return;
        }
        this.d.a(this.f);
    }

    /*
     * Exception decompiling
     */
    public void c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[FORLOOP]], but top level block is 1[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

