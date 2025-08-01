/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.d;

import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class g {
    private final o a;
    private final Map<String, Long> b = new HashMap();

    public g(o o2) {
        if (o2 != null) {
            this.a = o2;
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private void e() {
        this.a.G().a(new Runnable(){

            public void run() {
                try {
                    g.this.a.a(d.E, (Object)g.this.c().toString());
                    return;
                }
                catch (Throwable throwable) {
                    g.this.a.F();
                    if (y.a()) {
                        g.this.a.F().b("GlobalStatsManager", "Unable to save stats", throwable);
                    }
                    return;
                }
            }
        });
    }

    public long a(f f2) {
        return this.a(f2, 1L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    long a(f f2, long l2) {
        Map<String, Long> map;
        long l3;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            Long l4 = (Long)this.b.get((Object)f2.a());
            if (l4 == null) {
                l4 = 0L;
            }
            l3 = l2 + l4;
            this.b.put((Object)f2.a(), (Object)l3);
        }
        this.e();
        return l3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            this.b.clear();
        }
        this.e();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public long b(f f2) {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            Long l2 = (Long)this.b.get((Object)f2.a());
            if (l2 != null) return l2;
            l2 = 0L;
            return l2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            Iterator iterator = f.b().iterator();
            do {
                if (!iterator.hasNext()) {
                    this.e();
                    return;
                }
                f f2 = (f)iterator.next();
                this.b.remove((Object)f2.a());
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(f f2, long l2) {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            this.b.put((Object)f2.a(), (Object)l2);
        }
        this.e();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject c() {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            JSONObject jSONObject = new JSONObject();
            Iterator iterator = this.b.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                JsonUtils.putLong(jSONObject, (String)entry.getKey(), (Long)entry.getValue());
            }
            return jSONObject;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(f f2) {
        Map<String, Long> map;
        Map<String, Long> map2 = map = this.b;
        synchronized (map2) {
            this.b.remove((Object)f2.a());
        }
        this.e();
    }

    /*
     * Exception decompiling
     */
    public void d() {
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

}

