/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.b.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  com.google.android.gms.security.ProviderInstaller
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.y;
import com.google.android.gms.security.ProviderInstaller;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class l
extends d {
    private static final AtomicBoolean a = new AtomicBoolean();
    private final int b;
    private final Object c = new Object();
    private a d;

    public l(int n2, o o2, a a2) {
        super("TaskFetchBasicSettings", o2, true);
        this.b = n2;
        this.d = a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(JSONObject jSONObject) {
        Object object;
        Object object2 = object = this.c;
        // MONITORENTER : object2
        a a2 = this.d;
        this.d = null;
        // MONITOREXIT : object2
        if (a2 == null) return;
        a2.a(jSONObject);
    }

    private String c() {
        return i.a((String)((String)this.f.a(com.applovin.impl.sdk.c.b.bf)), (String)"5.0/i", (o)this.d());
    }

    private String h() {
        return i.a((String)((String)this.f.a(com.applovin.impl.sdk.c.b.bg)), (String)"5.0/i", (o)this.d());
    }

    protected Map<String, String> a() {
        Boolean bl;
        Boolean bl2;
        Boolean bl3;
        HashMap hashMap = new HashMap();
        if (!((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fM)).booleanValue() && !((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fL)).booleanValue()) {
            hashMap.put((Object)"rid", (Object)UUID.randomUUID().toString());
        }
        if (!((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fx)).booleanValue()) {
            hashMap.put((Object)"sdk_key", (Object)this.f.ax());
        }
        if ((bl3 = com.applovin.impl.b.a.b().a(this.f())) != null) {
            hashMap.put((Object)"huc", (Object)bl3.toString());
        }
        if ((bl = com.applovin.impl.b.a.a().a(this.f())) != null) {
            hashMap.put((Object)"aru", (Object)bl.toString());
        }
        if ((bl2 = com.applovin.impl.b.a.c().a(this.f())) != null) {
            hashMap.put((Object)"dns", (Object)bl2.toString());
        }
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    protected JSONObject b() {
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

    public void run() {
        block3 : {
            if (!h.i() && a.compareAndSet(false, true)) {
                try {
                    ProviderInstaller.installIfNeeded((Context)o.au());
                }
                catch (Throwable throwable) {
                    if (!y.a()) break block3;
                    this.h.b(this.g, "Cannot update security provider", throwable);
                }
            }
        }
        Map<String, String> map = this.a();
        JSONObject jSONObject = this.b();
        c c2 = c.a((o)this.f).a(this.c()).c(this.h()).a(map).a(jSONObject).f(((Boolean)this.f.a(com.applovin.impl.sdk.c.b.fX)).booleanValue()).b("POST").a((Object)new JSONObject()).a(((Integer)this.f.a(com.applovin.impl.sdk.c.b.dF)).intValue()).c(((Integer)this.f.a(com.applovin.impl.sdk.c.b.dI)).intValue()).b(((Integer)this.f.a(com.applovin.impl.sdk.c.b.dE)).intValue()).c(((Boolean)this.f.a(com.applovin.impl.sdk.c.b.dS)).booleanValue()).a(r.a.a((int)((Integer)this.f.a(com.applovin.impl.sdk.c.b.fC)))).e(true).a();
        this.f.G().a((d)new b(this.f), r.b.b, 250L + (long)((Integer)this.f.a(com.applovin.impl.sdk.c.b.dE)).intValue());
        x<JSONObject> x2 = new x<JSONObject>(c2, this.f, this.g()){

            public void a(int n2, String string, JSONObject jSONObject) {
                if (y.a()) {
                    y y2 = this.h;
                    String string2 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch basic SDK settings: server returned ");
                    stringBuilder.append(n2);
                    y2.e(string2, stringBuilder.toString());
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                l.this.a(jSONObject);
            }

            public void a(JSONObject jSONObject, int n2) {
                l.this.a(jSONObject);
            }
        };
        x2.a(com.applovin.impl.sdk.c.b.bf);
        x2.b(com.applovin.impl.sdk.c.b.bg);
        this.f.G().a((d)x2);
    }

    public static interface a {
        public void a(JSONObject var1);
    }

    private class b
    extends d {
        public b(o o2) {
            super("TaskTimeoutFetchBasicSettings", o2, true);
        }

        public void run() {
            if (l.this.d != null) {
                if (y.a()) {
                    this.h.e(this.g, "Timing out fetch basic settings...");
                }
                l.this.a(new JSONObject());
            }
        }
    }

}

