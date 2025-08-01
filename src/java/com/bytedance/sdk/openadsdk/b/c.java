/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.preload.falconx.loader.ILoader
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.f.c.d
 *  com.bytedance.sdk.component.f.c.e
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.b.a
 *  com.bytedance.sdk.openadsdk.b.a$a
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.b.b.a
 *  com.bytedance.sdk.openadsdk.b.g
 *  com.bytedance.sdk.openadsdk.core.b
 *  com.bytedance.sdk.openadsdk.core.d.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.b.c$b
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.model.i
 *  com.bytedance.sdk.openadsdk.core.model.j
 *  com.bytedance.sdk.openadsdk.core.model.k
 *  com.bytedance.sdk.openadsdk.core.model.p
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.r
 *  com.bytedance.sdk.openadsdk.core.video.a.b
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.n.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.m
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.b.a;
import com.bytedance.sdk.openadsdk.b.a.d;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.b;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.k;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.m;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    public static void a() {
        try {
            Class.forName((String)c.class.getName());
        }
        catch (ClassNotFoundException classNotFoundException) {}
    }

    public static void a(long l2, q q2, String string2) {
        if (q2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dtpbplii"), l2);
            jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"usn"), (Object)q2.K().l());
            jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"su{oaZoc"), (Object)q2.bs());
            jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
        }
        catch (Exception exception) {
            l.d((String)exception.getMessage());
        }
        c.b(System.currentTimeMillis(), q2, string2, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"eof`ewbXnlogeciPtd`r}zx"), jSONObject);
    }

    @JProtect
    private static void a(long l2, q q2, String string2, String string3) {
        c.b(l2, q2, string2, string3, new JSONObject());
    }

    public static void a(long l2, q q2, String string2, String string3, JSONObject jSONObject, g g2, com.bytedance.sdk.openadsdk.b.b.a a2) {
        if (q2 == null) {
            return;
        }
        new a.a(l2, q2).f(q2.Y()).h(q2.bc()).e(q2.ac()).a(q2.Z()).b(string2).c(string3).a(jSONObject).a(a2);
    }

    public static void a(final h h2) {
        if (h2 == null) {
            return;
        }
        if (aa.e()) {
            com.bytedance.sdk.component.utils.h.a().post(new Runnable(){

                public void run() {
                    aa.b((h)h2, (int)10);
                }
            });
            return;
        }
        if (!aa.f()) {
            aa.b((h)h2, (int)10);
            return;
        }
        h2.run();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(AdSlot adSlot) {
        String string2;
        if (adSlot == null) {
            string2 = "";
        } else {
            if (!TextUtils.isEmpty((CharSequence)adSlot.getBidAdm())) {
                return;
            }
            string2 = adSlot.getCodeId();
        }
        c.a(string2);
    }

    public static void a(q q2) {
        if (!TextUtils.isEmpty((CharSequence)com.bytedance.sdk.openadsdk.core.j.a((Context)o.a()))) {
            d.a((List)com.bytedance.sdk.openadsdk.n.a.a((List)q2.S(), (boolean)true));
        }
    }

    public static void a(q q2, String string2) {
        if (q2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(c.a.c$a1699434667851dc((String)"usn"), (Object)q2.K().l());
            jSONObject2.putOpt(c.a.c$a1699434667851dc((String)"su{oaZoc"), (Object)q2.bs());
            jSONObject.putOpt(c.a.c$a1699434667851dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
        }
        catch (Exception exception) {
            l.d((String)exception.getMessage());
        }
        c.c(q2, string2, c.a.c$a1699434667851dc((String)"eof`ewbXdfkoS~znbe"), jSONObject);
    }

    public static void a(q q2, String string2, int n2) {
        JSONObject jSONObject;
        if (q2 == null) {
            return;
        }
        jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(c.a.c$a1699434667851dc((String)"rdlgawYsqyo"), (Object)c.a.c$a1699434667851dc((String)"h4"));
            jSONObject2.putOpt(c.a.c$a1699434667851dc((String)"rdlgawYsqyoT>"), (Object)0);
            jSONObject2.putOpt(c.a.c$a1699434667851dc((String)"psgokdbX{}ky~"), (Object)n2);
            jSONObject.putOpt(c.a.c$a1699434667851dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
        }
        catch (Exception exception) {}
        c.c(q2, string2, c.a.c$a1699434667851dc((String)"oqgm[ptkWa?"), jSONObject);
    }

    public static void a(q q2, String string2, int n2, int n3, boolean bl) {
        c.a(q2, string2, n2, n3, bl, "");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, String string2, int n2, int n3, boolean bl, String string3) {
        block5 : {
            JSONObject jSONObject;
            block6 : {
                JSONObject jSONObject2;
                block4 : {
                    if (q2 == null) break block5;
                    if (q2.M() != 2) {
                        return;
                    }
                    jSONObject = new JSONObject();
                    try {
                        jSONObject2 = new JSONObject();
                        jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"cnwmp"), n2);
                        jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"iovfvfcw|fx"), n3);
                        jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"sta`avu"), bl);
                        if (TextUtils.isEmpty((CharSequence)string3)) break block4;
                        jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"eyaftqohfVgxk"), (Object)string3);
                        break block4;
                    }
                    catch (Exception exception) {}
                    break block6;
                }
                if (n3 == 2 || n3 == 5) {
                    jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"mdvb"), (Object)q2.ao().toString());
                }
                jSONObject.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
            }
            c.b(System.currentTimeMillis(), q2, string2, com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"oqgm[gthzoy"), jSONObject);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(q var0, String var1_1, int var2_2, long var3_3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CASE]], but top level block is 6[SWITCH]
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

    public static void a(q q2, String string2, int n2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"txrf"), n2);
        }
        catch (JSONException jSONException) {}
        c.b(q2, string2, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"oqgm[dbXdhdoS}ohuN~zz~e"), jSONObject);
    }

    public static void a(q q2, String string2, long l2) {
        if (q2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(p.p1699434667886dc((String)"usn"), (Object)q2.K().l());
            jSONObject2.putOpt(p.p1699434667886dc((String)"su{oaZoc"), (Object)q2.bs());
            jSONObject.putOpt(p.p1699434667886dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
            jSONObject.put(p.p1699434667886dc((String)"dtpbplii"), l2);
        }
        catch (Exception exception) {
            l.d((String)exception.getMessage());
        }
        c.c(q2, string2, p.p1699434667886dc((String)"eof`ewbXdfkoSkgaybz"), jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, String string2, long l2, int n2, int n3) {
        JSONObject jSONObject;
        if (q2 == null) {
            return;
        }
        jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(i.i1699434667884dc((String)"rdlgawYsqyo"), (Object)i.i1699434667884dc((String)"h4"));
            jSONObject2.putOpt(i.i1699434667884dc((String)"rdlgawYsqyoT>"), (Object)0);
            jSONObject2.putOpt(i.i1699434667884dc((String)"iovfvdesafdTahzgu"), (Object)q2.p());
            jSONObject2.put(i.i1699434667884dc((String)"fhpppZvfol"), n3);
            if (n2 >= 0) {
                jSONObject2.putOpt(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"psgokdbX{}ky~"), (Object)n2);
            }
            jSONObject.putOpt(i.i1699434667884dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
            jSONObject.put(i.i1699434667884dc((String)"dtpbplii"), Math.min((long)l2, (long)600000L));
        }
        catch (Exception exception) {}
        c.c(q2, string2, com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"lncg"), jSONObject);
    }

    public static void a(q q2, String string2, long l2, int n2, String string3) {
        int n3 = 73;
        do {
            switch (n3) {
                default: {
                    break;
                }
                case 72: {
                    if (q2 == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt(p.p1699434667886dc((String)"usn"), (Object)q2.K().l());
                        jSONObject2.putOpt(p.p1699434667886dc((String)"su{oaZoc"), (Object)q2.bs());
                        jSONObject2.put(i.i1699434667884dc((String)"esplvZehll"), n2);
                        jSONObject2.put(i.i1699434667884dc((String)"esplvZkto"), (Object)string3);
                        jSONObject.putOpt(i.i1699434667884dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
                        jSONObject.put(i.i1699434667884dc((String)"dtpbplii"), l2);
                    }
                    catch (Exception exception) {
                        l.d((String)exception.getMessage());
                    }
                    c.c(q2, string2, i.i1699434667884dc((String)"eof`ewbXdfkoSkof|"), jSONObject);
                    return;
                }
                case 73: 
                case 74: 
            }
            n3 = 72;
        } while (true);
    }

    public static void a(final q q2, final String string2, final long l2, final JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        final long l3 = System.currentTimeMillis();
        h h2 = new h(e.e1699434667871dc((String)"ooCstJvbfHn")){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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
        };
        c.a(h2);
    }

    public static void a(final q q2, final String string2, final long l2, final boolean bl) {
        h h2 = new h(e.e1699434667871dc((String)"ooNsHjgcagm")){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                if (q2 == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    String string22 = e.e1699434667871dc((String)"ig]otZjhimcekR}zsrw`g");
                    int n2 = bl ? 1 : 2;
                    jSONObject.put(string22, n2);
                    jSONObject2.put(e.e1699434667871dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    jSONObject2.put(e.e1699434667871dc((String)"dtpbplii"), l2);
                }
                catch (Throwable throwable) {
                    l.d((String)throwable.toString());
                }
                c.b(System.currentTimeMillis(), q2, string2, com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"lq]okdbnfn"), jSONObject2);
            }
        };
        c.a(h2);
    }

    public static void a(final q q2, final String string2, final ab ab2) {
        if (q2 == null) {
            return;
        }
        final long l2 = ab2.c();
        h h2 = new h(e.e1699434667871dc((String)"ae@bgnUog~^bah\\j`~`g")){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject = new JSONObject();
                try {
                    jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"cmk`oZusipUe`k"), l2);
                    jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"cmk`oZrnel"), ab2.a);
                    if (string2.equals((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"oqgm[db"))) {
                        String string22 = com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ir]jgjhXggfr");
                        int n2 = q2.br() ? 1 : 0;
                        jSONObject2.put(string22, n2);
                    }
                    jSONObject.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
                }
                catch (Throwable throwable) {}
                c.b(System.currentTimeMillis(), q2, string2, com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"sucz[asui}cdb"), jSONObject);
            }
        };
        c.a(h2);
    }

    public static void a(q q2, String string2, String string3) {
        if (q2 == null) {
            return;
        }
        c.a(System.currentTimeMillis(), q2, string2, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, String string2, String string3, long l2, int n2, JSONObject jSONObject, g g2) {
        JSONObject jSONObject2;
        if (q2 == null) {
            return;
        }
        jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"dtpbplii"), l2);
            jSONObject2.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"pdp`akr"), n2);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if ((com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"fdgg[gtbib").equals((Object)string3) || com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"fdgg[jpbz").equals((Object)string3)) && g2 != null) {
                g2.a(jSONObject);
            }
            jSONObject2.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
        }
        catch (Throwable throwable) {}
        c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject2);
    }

    public static void a(q q2, String string2, String string3, long l2, JSONObject jSONObject) {
        int n2 = 92;
        block10 : do {
            int n3 = 14;
            do {
                block1 : switch (n3) {
                    default: {
                        continue block10;
                    }
                    case 15: {
                        switch (n2) {
                            default: {
                                break block1;
                            }
                            case 95: {
                                if (q2 != null) {
                                    if (jSONObject == null) {
                                        return;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        jSONObject2.put(p.p1699434667886dc((String)"dtpbplii"), l2);
                                        jSONObject2.put(p.p1699434667886dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                                    }
                                    catch (Exception exception) {
                                        l.e((String)p.p1699434667886dc((String)"TUCG*DbB~ld"), (String)exception.getMessage());
                                    }
                                    c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject2);
                                }
                                return;
                            }
                            case 94: 
                            case 96: 
                        }
                    }
                    case 13: 
                    case 14: 
                }
                n3 = 15;
                n2 = 95;
            } while (true);
            break;
        } while (true);
    }

    @JProtect
    public static void a(final q q2, final String string2, final String string3, final String string4, final long l2, final long l3, final JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        final long l4 = System.currentTimeMillis();
        h h2 = new h(e.e1699434667871dc((String)"sdlgNvGcMoex")){

            /*
             * Exception decompiling
             */
            public void run() {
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
        };
        c.a(h2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, String string2, String string3, Map<String, Object> map) {
        JSONObject jSONObject;
        if (q2 == null) {
            return;
        }
        jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject2.put((String)entry.getKey(), entry.getValue());
                }
            }
            jSONObject2.put(k.k1699434667889dc((String)"dq]`v`gsaoTxt~j"), q2.be());
            jSONObject.put(k.k1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
        }
        catch (Exception exception) {}
        c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject);
    }

    public static void a(q q2, String string2, String string3, JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                if (jSONObject.has(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"dtpbplii"))) {
                    jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"dtpbplii"), jSONObject.get(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"dtpbplii")));
                }
            }
            catch (Exception exception) {
                l.e((String)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"TUCG*DbB~ld"), (String)exception.getMessage());
            }
            c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject2);
        } else {
            c.a(System.currentTimeMillis(), q2, string2, string3);
        }
        if (com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"cmk`o").equals((Object)string3)) {
            r.c((q)q2);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(q var0, String var1_1, String var2_2, JSONObject var3_3, long var4_4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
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

    @JProtect
    public static void a(final q q2, final String string2, final JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        final long l2 = System.currentTimeMillis();
        h h2 = new h(j.j1699434667891dc((String)"ooQkkr")){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl238 : NEW : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
        };
        c.a(h2);
    }

    public static void a(final q q2, final String string2, final boolean bl, final boolean bl2, final boolean bl3, final boolean bl4, final int n2) {
        h h2 = new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"sucqpZuog~Unbimnbu")){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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
        };
        c.a(h2);
    }

    public static void a(final String string2) {
        final long l2 = System.currentTimeMillis();
        c.a(new h(e.e1699434667871dc((String)"sdlgHdus[ae|Mi")){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"smmw"), (Object)string2);
                    jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
                    long l22 = System.currentTimeMillis() - m.d();
                    if (l22 <= 600000L && l22 >= 0L) {
                        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dtpbplii"), l22);
                        q q2 = b.a((JSONObject)new JSONObject(m.b()));
                        if (q2 == null) {
                            return;
                        }
                        c.a(l2, q2, m.c(), c.b.c$b1699434667869dc((String)"ndzw[iiflVymy}"), jSONObject, null, null);
                        return;
                    }
                    m.e();
                    return;
                }
                catch (Throwable throwable) {}
            }
        });
    }

    public static void a(String string2, long l2) {
        com.bytedance.sdk.openadsdk.core.d.c.a((String)string2, (long)l2);
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public static void a(String var0, q var1_1, i var2_2, String var3_3, boolean var4_4, Map<String, Object> var5_5, int var6_6) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    @JProtect
    public static void a(final String string2, final q q2, final String string3, final g g2) {
        if (q2 != null && g2 != null) {
            if (!g2.a()) {
                return;
            }
            final long l2 = System.currentTimeMillis();
            h h2 = new h(j.j1699434667891dc((String)"aeQkkrRnelXn|b|{")){

                /*
                 * Exception decompiling
                 */
                public void run() {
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
            };
            c.a(h2);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(String var0, q var1, String var2, Map<String, Object> var3) {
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

    public static void b() {
        f.b((h)new h(e.e1699434667871dc((String)"simtBdokDfm")){

            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.sdk.openadsdk.j.b.a().a(c.a.c$a1699434667851dc((String)"simt[cgndVfdk"), jSONObject);
                    return;
                }
                catch (Throwable throwable) {
                    l.e((String)c.a.c$a1699434667851dc((String)"TUCG*DbB~ld"), (String)throwable.getMessage());
                    return;
                }
            }
        });
    }

    @JProtect
    private static void b(final long l2, final q q2, final String string2, final String string3, final JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        h h2 = new h(i.i1699434667884dc((String)"sdlgAsci|")){

            /*
             * Exception decompiling
             */
            public void run() {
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
        };
        c.a(h2);
    }

    public static void b(final q q2, final String string2) {
        c.a(new h(e.e1699434667871dc((String)"phawqwcDd`i`")){

            public void run() {
                if (q2 == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(j.j1699434667891dc((String)"ae]phjrX|pzn"), q2.D().getNativeAdType());
                    jSONObject.put(j.j1699434667891dc((String)"iovfvdesafdTahzgu"), q2.p());
                    jSONObject2.put(j.j1699434667891dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                }
                catch (Throwable throwable) {
                    l.d((String)throwable.toString());
                }
                c.b(System.currentTimeMillis(), q2, string2, j.j1699434667891dc((String)"phawqwcXkechg"), jSONObject2);
            }
        });
        block5 : do {
            int n2 = 15;
            do {
                switch (n2) {
                    case 13: {
                        continue block5;
                    }
                    default: {
                        break;
                    }
                    case 14: {
                        return;
                    }
                    case 15: 
                }
                n2 = 14;
            } while (true);
            break;
        } while (true);
    }

    public static void b(q q2, String string2, int n2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"txrf"), n2);
        }
        catch (JSONException jSONException) {}
        c.b(q2, string2, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dnumhjgcWhz{SljPdcsp"), jSONObject);
    }

    public static void b(final q q2, final String string2, final long l2) {
        if (q2 == null) {
            return;
        }
        h h2 = new h(e.e1699434667871dc((String)"aeAomfmT`f}_e`k]ua}a`")){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24.1 : ALOAD_0 : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
        };
        c.a(h2);
    }

    @JProtect
    public static void b(final q q2, final String string2, ab ab2) {
        if (q2 == null) {
            return;
        }
        final long l2 = System.currentTimeMillis();
        final long l3 = ab2.c();
        h h2 = new h(p.p1699434667886dc((String)"sdlgHjgcL|xjxdaa")){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                String string22;
                JSONObject jSONObject;
                block15 : {
                    String string3;
                    block16 : {
                        block10 : {
                            block11 : {
                                block12 : {
                                    block13 : {
                                        block14 : {
                                            if (!o.d().W()) {
                                                return;
                                            }
                                            jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"dtpbplii"), l3);
                                            }
                                            catch (Throwable throwable) {
                                                l.e((String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"TUCG*DbB~ld"), (String)throwable.getMessage());
                                            }
                                            String string4 = string2;
                                            int n2 = -1;
                                            switch (string4.hashCode()) {
                                                default: {
                                                    break;
                                                }
                                                case 1844104722: {
                                                    if (!string4.equals((Object)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"iovfvdesafd"))) break;
                                                    n2 = 1;
                                                    break;
                                                }
                                                case -712491894: {
                                                    if (!string4.equals((Object)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"el`f``bXim"))) break;
                                                    n2 = 2;
                                                    break;
                                                }
                                                case -764631662: {
                                                    if (!string4.equals((Object)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"ftnowftbmgUbbyk}ce{g}tzHy}"))) break;
                                                    n2 = 4;
                                                    break;
                                                }
                                                case -1364000502: {
                                                    if (!string4.equals((Object)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"rdubvaccWcoib"))) break;
                                                    n2 = 3;
                                                    break;
                                                }
                                                case -1695837674: {
                                                    if (!string4.equals((Object)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"b`lmawYfl"))) break;
                                                    n2 = 0;
                                                }
                                            }
                                            if (n2 == 0) break block10;
                                            if (n2 == 1) break block11;
                                            if (n2 == 2) break block12;
                                            if (n2 == 3) break block13;
                                            if (n2 == 4) break block14;
                                            string22 = "";
                                            break block15;
                                        }
                                        string3 = "ftnowftbmgUbbyk}ce{g}tzHy}Ews|zkILG";
                                        break block16;
                                    }
                                    string3 = "rdubvaccWcoibQcpvg}xs";
                                    break block16;
                                }
                                string3 = "el`f``bXimUgclj{y|w";
                                break block16;
                            }
                            string3 = "iovfvdesafdT`bokdxv";
                            break block16;
                        }
                        string3 = "b`lmawYflVfdmizf}t";
                    }
                    string22 = com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)string3);
                }
                String string5 = string22;
                c.b(l2, q2, string2, string5, jSONObject);
            }
        };
        c.a(h2);
    }

    public static void b(q q2, String string2, String string3) {
        int n2 = 92;
        block10 : do {
            int n3 = 14;
            do {
                block1 : switch (n3) {
                    default: {
                        continue block10;
                    }
                    case 15: {
                        switch (n2) {
                            default: {
                                break block1;
                            }
                            case 95: {
                                if (q2 == null) {
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.putOpt(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"esplvZkto"), (Object)string3);
                                    jSONObject.putOpt(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
                                }
                                catch (Exception exception) {}
                                c.b(System.currentTimeMillis(), q2, string2, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"simt[`tug{"), jSONObject);
                                return;
                            }
                            case 94: 
                            case 96: 
                        }
                    }
                    case 13: 
                    case 14: 
                }
                n3 = 15;
                n2 = 95;
            } while (true);
            break;
        } while (true);
    }

    /*
     * Exception decompiling
     */
    public static void b(q var0, String var1, String var2, JSONObject var3) {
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

    public static void b(q q2, String string2, String string3, JSONObject jSONObject, long l2) {
        if (q2 != null) {
            JSONObject jSONObject2;
            if (jSONObject == null) {
                return;
            }
            jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(p.p1699434667886dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                jSONObject2.put(p.p1699434667886dc((String)"dtpbplii"), l2);
            }
            catch (Throwable throwable) {}
            c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject2);
        }
    }

    public static void b(q q2, String string2, JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        c.a(q2, string2, -1L, jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(q q2, String string2) {
        JSONObject jSONObject;
        if (q2 == null) {
            return;
        }
        jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"rdtfmfcX|z"), System.currentTimeMillis());
            if (string2.equals((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"oqgm[db"))) {
                String string3 = com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ir]jgjhXggfr");
                int n2 = q2.br() ? 1 : 0;
                jSONObject2.put(string3, n2);
            }
            jSONObject.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
        }
        catch (Exception exception) {}
        c.b(System.currentTimeMillis(), q2, string2, com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"bhfgmkaXzline{k"), jSONObject);
    }

    public static void c(q q2, String string2, long l2) {
        JSONObject jSONObject;
        if (q2 == null) {
            return;
        }
        jSONObject = new JSONObject();
        try {
            jSONObject.put(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"dtpbplii"), l2);
        }
        catch (Exception exception) {}
        c.b(System.currentTimeMillis(), q2, string2, com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"bhfgmkaXdfko"), jSONObject);
    }

    @JProtect
    public static void c(q q2, String string2, String string3, JSONObject jSONObject) {
        if (q2 == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        c.b(System.currentTimeMillis(), q2, string2, string3, jSONObject2);
    }

    public static class a {
        public static void a(final int n2, final int n3, final int n4, final int n5, final q q2, final String string2, final int n6) {
            h h2 = new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"rdqlqwebWmomdb")){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    int n22;
                    String string22;
                    JSONObject jSONObject;
                    try {
                        if (string2 == null) {
                            return;
                        }
                        if (TextUtils.isEmpty((CharSequence)q2.af())) {
                            return;
                        }
                        jSONObject = new JSONObject();
                        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ndzw[ptk"), (Object)q2.P());
                        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"cicmj`jXfhgn"), (Object)q2.af());
                        string22 = com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"psgokdbX{}ky~");
                        n22 = n2 <= 0 ? 0 : 2;
                    }
                    catch (Throwable throwable) {
                        Log.d((String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"TUCG*DbB~ld"), (String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"Gdahk+jhkhfYi~FfdCsgq5sejvh"), (Throwable)throwable);
                        return;
                    }
                    jSONObject.put(string22, n22);
                    jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"fhpppZvfol"), n6);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"cicmj`jXzly{cc}j"), n2);
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"f`koV`uh}{inOb{ad"), n3);
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"sta`avuDg|d"), n4);
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"f`koGjsi|"), n5);
                    jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"rdqlqwebW`dmc"), (Object)jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    c.b(System.currentTimeMillis(), q2, string2, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"l`lgmkaXxhmnSk|d`pqJrrlxsw"), jSONObject3);
                }
            };
            c.a(h2);
        }

        public static void a(final int n2, final int n3, final q q2) {
            c.a(new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"rdq\\llr")){

                public void run() {
                    String string2;
                    block3 : {
                        try {
                            string2 = ac.a((q)q2);
                            if (string2 != null) break block3;
                            return;
                        }
                        catch (Throwable throwable) {
                            Log.d((String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"TUCG*DbB~ld"), (String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"Gdahk+jhkhfYi~FfdCsgq5sejvh"), (Throwable)throwable);
                            return;
                        }
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"_mcm`lh`xhmn"));
                    String string3 = stringBuilder.toString();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"amn\\plkb{"), n3);
                    jSONObject.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"hhv\\plkb{"), n2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    c.b(System.currentTimeMillis(), q2, string3, com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"lnabhZtb{VbbxR|ndt"), jSONObject2);
                }
            });
            block5 : do {
                int n4 = 15;
                do {
                    switch (n4) {
                        case 13: {
                            continue block5;
                        }
                        default: {
                            break;
                        }
                        case 14: {
                            return;
                        }
                        case 15: 
                    }
                    n4 = 14;
                } while (true);
                break;
            } while (true);
        }

        public static void a(final long l2, final q q2, final String string2, final ILoader iLoader, final String string3) {
            h h2 = new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"p`ef[lhn|")){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    int n2;
                    JSONObject jSONObject;
                    String string22;
                    int n3;
                    block5 : {
                        block4 : {
                            block3 : {
                                try {
                                    if (string2 == null) {
                                        return;
                                    }
                                    n2 = com.bytedance.sdk.openadsdk.d.b.a().a(iLoader, string3);
                                    jSONObject = new JSONObject();
                                    jSONObject.put(e.e1699434667871dc((String)"usn"), (Object)q2.P());
                                    jSONObject.put(e.e1699434667871dc((String)"cicmj`jXfhgn"), (Object)q2.af());
                                    string22 = e.e1699434667871dc((String)"iovfvfcw|fxTyo{eb");
                                    if (!TextUtils.isEmpty((CharSequence)q2.af()) && n2 > 0) break block3;
                                    break block4;
                                }
                                catch (Throwable throwable) {
                                    Log.d((String)e.e1699434667871dc((String)"TUCG*DbB~ld"), (String)e.e1699434667871dc((String)"Gdahk+jhkhfYi~FfdCsgq5sejvh"), (Throwable)throwable);
                                    return;
                                }
                            }
                            n3 = 1;
                            break block5;
                        }
                        n3 = 0;
                    }
                    jSONObject.put(string22, n3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(e.e1699434667871dc((String)"rdqlqwebWje~by"), n2);
                    jSONObject.put(e.e1699434667871dc((String)"rdqlqwebW`dmc"), (Object)jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(e.e1699434667871dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    jSONObject3.put(e.e1699434667871dc((String)"dtpbplii"), l2);
                    c.b(System.currentTimeMillis(), q2, string2, e.e1699434667871dc((String)"l`lgmkawinoTecg{"), jSONObject3);
                }
            };
            c.a(h2);
        }

        public static void a(final q q2) {
            c.a(new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dnumhjgcWnohgbQ|dp`g")){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public void run() {
                    String string2;
                    try {
                        string2 = ac.a((q)q2);
                        if (string2 == null) return;
                    }
                    catch (Throwable throwable) {
                        Log.d((String)k.k1699434667889dc((String)"TUCG*DbB~ld"), (String)k.k1699434667889dc((String)"Gdahk+bhgfdmiIjsz}@`tdc8|hiso"), (Throwable)throwable);
                        return;
                    }
                    if (TextUtils.isEmpty((CharSequence)q2.af())) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(k.k1699434667889dc((String)"usn"), (Object)q2.P());
                    jSONObject.put(k.k1699434667889dc((String)"cicmj`jXfhgn"), (Object)q2.af());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(k.k1699434667889dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    c.b(System.currentTimeMillis(), q2, string2, k.k1699434667889dc((String)"dnumhjgcWnohgbQ|dp`g"), jSONObject2);
                }
            });
        }

        public static void a(final q q2, final JSONObject jSONObject) {
            c.a(new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dnumhjgcWnohgbQj~u")){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public void run() {
                    String string2;
                    try {
                        string2 = ac.a((q)q2);
                        if (string2 == null) return;
                    }
                    catch (Throwable throwable) {
                        Log.d((String)c.b.c$b1699434667869dc((String)"TUCG*DbB~ld"), (String)c.b.c$b1699434667869dc((String)"Gdahk+bhgfdmiIjsz}Vzq6rjkui"), (Throwable)throwable);
                        return;
                    }
                    if (TextUtils.isEmpty((CharSequence)q2.af())) {
                        return;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(c.b.c$b1699434667869dc((String)"usn"), (Object)q2.P());
                    jSONObject3.put(c.b.c$b1699434667869dc((String)"cicmj`jXfhgn"), (Object)q2.af());
                    jSONObject3.put(c.b.c$b1699434667869dc((String)"d`vb"), (Object)jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(c.b.c$b1699434667869dc((String)"ae]f|qtfWmkm"), (Object)jSONObject3.toString());
                    c.b(System.currentTimeMillis(), q2, string2, c.b.c$b1699434667869dc((String)"dnumhjgcWnohgbQj~u"), jSONObject2);
                }
            });
            block5 : do {
                int n2 = 15;
                do {
                    switch (n2) {
                        case 13: {
                            continue block5;
                        }
                        default: {
                            break;
                        }
                        case 14: {
                            return;
                        }
                        case 15: 
                    }
                    n2 = 14;
                } while (true);
                break;
            } while (true);
        }

        public static void a(final String string2, final JSONObject jSONObject, final q q2) {
            c.a(new h(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"rdq\\llr")){

                public void run() {
                    String string22;
                    block3 : {
                        try {
                            string22 = ac.a((q)q2);
                            if (string22 != null) break block3;
                            return;
                        }
                        catch (Throwable throwable) {
                            Log.d((String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"TUCG*DbB~ld"), (String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"Gdahk+jhimO}icz/uc`|f"), (Throwable)throwable);
                            return;
                        }
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string22);
                    stringBuilder.append(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"_mcm`lh`xhmn"));
                    String string3 = stringBuilder.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject.toString());
                    c.b(System.currentTimeMillis(), q2, string3, string2, jSONObject2);
                }
            });
            int n2 = 92;
            block8 : do {
                int n3 = 14;
                do {
                    block0 : switch (n3) {
                        default: {
                            continue block8;
                        }
                        case 15: {
                            switch (n2) {
                                default: {
                                    break block0;
                                }
                                case 95: {
                                    return;
                                }
                                case 94: 
                                case 96: 
                            }
                        }
                        case 13: 
                        case 14: 
                    }
                    n3 = 15;
                    n2 = 95;
                } while (true);
                break;
            } while (true);
        }

    }

}

