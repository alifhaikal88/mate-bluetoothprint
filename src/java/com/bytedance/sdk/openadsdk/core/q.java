/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.adexpress.a.b.a
 *  com.bytedance.sdk.component.adexpress.a.c.a
 *  com.bytedance.sdk.component.adexpress.a.c.b
 *  com.bytedance.sdk.component.b.a.m
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.t
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.component.embedapplog.PangleEncryptUtils
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.f.b.b
 *  com.bytedance.sdk.component.f.b.c
 *  com.bytedance.sdk.component.f.b.d
 *  com.bytedance.sdk.component.f.c.d
 *  com.bytedance.sdk.component.f.c.e
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.b.a
 *  com.bytedance.sdk.openadsdk.b.a.a
 *  com.bytedance.sdk.openadsdk.b.a.b
 *  com.bytedance.sdk.openadsdk.b.a.f
 *  com.bytedance.sdk.openadsdk.b.e
 *  com.bytedance.sdk.openadsdk.core.a.a
 *  com.bytedance.sdk.openadsdk.core.d.b
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.l
 *  com.bytedance.sdk.openadsdk.core.model.a
 *  com.bytedance.sdk.openadsdk.core.model.b
 *  com.bytedance.sdk.openadsdk.core.model.d
 *  com.bytedance.sdk.openadsdk.core.model.g
 *  com.bytedance.sdk.openadsdk.core.model.i
 *  com.bytedance.sdk.openadsdk.core.model.j
 *  com.bytedance.sdk.openadsdk.core.model.k
 *  com.bytedance.sdk.openadsdk.core.model.n
 *  com.bytedance.sdk.openadsdk.core.model.p
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.model.s
 *  com.bytedance.sdk.openadsdk.core.model.v
 *  com.bytedance.sdk.openadsdk.core.model.w
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.core.p$b
 *  com.bytedance.sdk.openadsdk.core.r
 *  com.bytedance.sdk.openadsdk.core.settings.e
 *  com.bytedance.sdk.openadsdk.core.settings.k
 *  com.bytedance.sdk.openadsdk.core.v
 *  com.bytedance.sdk.openadsdk.core.video.a.b
 *  com.bytedance.sdk.openadsdk.d.b
 *  com.bytedance.sdk.openadsdk.e.d
 *  com.bytedance.sdk.openadsdk.j.a.c
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.SocketTimeoutException
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.d.t;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.embedapplog.PangleEncryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.b.a.f;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.d;
import com.bytedance.sdk.openadsdk.core.model.g;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.core.model.w;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.settings.k;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class q
implements p<com.bytedance.sdk.openadsdk.b.a> {
    private final Context a;

    q(Context context) {
        this.a = context;
    }

    private JSONArray a(List<FilterWord> list) {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                jSONArray.put((Object)((FilterWord)iterator.next()).getId());
            }
            return jSONArray;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject a(AdSlot adSlot) {
        JSONObject jSONObject = new JSONObject();
        try {
            r r2;
            e e2 = com.bytedance.sdk.openadsdk.core.o.d();
            jSONObject.put(i.i1699434667884dc((String)"pdppkkgkasooSlj"), e2.Q());
            jSONObject.put(i.i1699434667884dc((String)"llv"), DeviceUtils.b());
            jSONObject.put(i.i1699434667884dc((String)"cnrse"), h.b().i());
            jSONObject.put(i.i1699434667884dc((String)"gerq"), h.b().h());
            jSONObject.put(i.i1699434667884dc((String)"ir]d`utX}zoy"), com.bytedance.sdk.openadsdk.core.o.d().N());
            jSONObject.put(i.i1699434667884dc((String)"cbrb"), h.b().t());
            if (adSlot != null && r.a.containsKey((Object)Integer.valueOf((String)adSlot.getCodeId())) && (r2 = (r)r.a.get((Object)Integer.valueOf((String)adSlot.getCodeId()))) != null) {
                jSONObject.put(i.i1699434667884dc((String)"l`qweaiji`d"), (Object)r2.b());
                jSONObject.put(i.i1699434667884dc((String)"l`qwfphcdl"), (Object)r2.c());
                jSONObject.put(i.i1699434667884dc((String)"l`qwgiodc"), r2.d());
                jSONObject.put(i.i1699434667884dc((String)"l`qwwnow"), r2.e());
            }
            q.a(jSONObject, i.i1699434667884dc((String)"kd{tkwbt"), h.b().k());
            q.a(jSONObject, i.i1699434667884dc((String)"d`vb"), q.b(adSlot));
            return jSONObject;
        }
        catch (Exception exception) {}
        return jSONObject;
    }

    /*
     * Exception decompiling
     */
    private JSONObject a(AdSlot var1, int var2, s var3) {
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

    /*
     * Exception decompiling
     */
    @JProtect
    private JSONObject a(AdSlot var1, s var2, int var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl106.1 : ALOAD_1 : trying to set 1 previously set to 0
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

    private void a(long l2, String string2, int n2, a a2, int n3, String string3) {
    }

    private void a(final AdSlot adSlot, final s s2, com.bytedance.sdk.component.f.b.d d2, final Map<String, Object> map, final boolean bl, final ab ab2, final p.a a2) {
        com.bytedance.sdk.component.f.a.a a3 = new com.bytedance.sdk.component.f.a.a(){

            /*
             * Exception decompiling
             */
            public void a(com.bytedance.sdk.component.f.b.c var1_1, com.bytedance.sdk.component.f.b var2_2) {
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

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Lifted jumps to return sites
             */
            public void a(com.bytedance.sdk.component.f.b.c var1_1, IOException var2_2) {
                var3_3 = ab.a();
                if (bl) {
                    map.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"pfcg[`hc"), (Object)var3_3.a);
                }
                if (com.bytedance.sdk.openadsdk.core.o.d().U() && com.bytedance.sdk.openadsdk.core.v.a().g() == 1) {
                    var8_4 = var2_2 != null ? var2_2.getMessage() : null;
                    ac.a((String)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"P`ldh`YCmklS@aku"), (String)var8_4, (Context)q.a(q.this));
                }
                var4_5 = var2_2 != null ? var2_2.getMessage() : "";
                a2.a(601, var4_5);
                var5_6 = 29;
                var6_7 = 61;
                block15 : do {
                    var7_8 = 84;
                    do {
                        switch (var7_8) {
                            default: {
                                continue block15;
                            }
                            case 86: {
                                ** break;
                            }
                            case 85: {
                                if (var5_6 >= 27) return;
                                ** GOTO lbl30
                            }
lbl22: // 1 sources:
                            block17 : do {
                                switch (var5_6) {
                                    default: {
                                        ** break;
                                    }
                                    case 37: {
                                        ** break;
                                    }
lbl28: // 1 sources:
                                    var5_6 = 39;
                                    continue block17;
lbl30: // 2 sources:
                                    case 38: {
                                        if (var6_7 <= 61) break block17;
                                        do {
                                            // Infinite loop
                                        } while (true);
                                    }
lbl35: // 1 sources:
                                    block19 : do {
                                        switch (var6_7) {
                                            case 27: {
                                                continue block15;
                                            }
                                            default: {
                                                var6_7 = 27;
                                                continue block19;
                                            }
                                            case 25: {
                                                return;
                                            }
                                            case 26: 
                                        }
                                        break;
                                    } while (true);
                                    case 39: 
                                }
                                break;
                            } while (true);
                            case 84: 
                        }
                        var7_8 = 85;
                        var5_6 = 93;
                    } while (true);
                    break;
                } while (true);
            }
        };
        d2.a(a3);
    }

    private void a(com.bytedance.sdk.openadsdk.core.model.a a2) {
        List list = a2.c();
        if (list != null) {
            if (list.size() == 0) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                com.bytedance.sdk.openadsdk.core.model.q q2 = (com.bytedance.sdk.openadsdk.core.model.q)list.get(i2);
                if (q2 == null || q2.j() != null) continue;
                this.a("", 0, 0, q2.N(), q2);
                this.a("", 0, 0, q2.O(), q2);
                List list2 = q2.Q();
                if (list2 != null && list2.size() > 0) {
                    for (int i3 = 0; i3 < list2.size(); ++i3) {
                        this.a(q2, (n)list2.get(i3));
                    }
                }
                if (q2.K() == null) continue;
                this.a(q2.K().j(), q2.K().c(), q2.K().b(), null, q2);
            }
        }
    }

    private void a(com.bytedance.sdk.openadsdk.core.model.q q2, n n2) {
        com.bytedance.sdk.component.utils.l.c((String)com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"ile@efnb"), (String)com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"lncgMhaFfmXn|b|{*1"));
        if (n2 == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(n2).a(u.b).a(new com.bytedance.sdk.openadsdk.f.b(q2, n2.a(), new com.bytedance.sdk.component.d.o(){

            public void a(int n2, String string2, Throwable throwable) {
                com.bytedance.sdk.component.utils.l.c((String)i.i1699434667884dc((String)"ile@efnb"), (String)i.i1699434667884dc((String)"lncgMhaFfmXn|b|{*1tr}y"));
            }

            public void a(com.bytedance.sdk.component.d.k k2) {
                com.bytedance.sdk.component.utils.l.c((String)i.i1699434667884dc((String)"ile@efnb"), (String)i.i1699434667884dc((String)"lncgMhaFfmXn|b|{*1afwvsdk"));
            }
        }), t.a);
    }

    /*
     * Exception decompiling
     */
    private void a(s var1, ab var2, ab var3, int var4, ab var5, com.bytedance.sdk.openadsdk.core.model.q var6, String var7, boolean var8) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl112.1 : RETURN : trying to set 1 previously set to 0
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

    private void a(p.a a2, com.bytedance.sdk.openadsdk.core.model.b b2) {
        a2.a(-1, com.bytedance.sdk.openadsdk.core.g.a((int)-1));
        b2.a(-1);
        com.bytedance.sdk.openadsdk.core.model.b.a((com.bytedance.sdk.openadsdk.core.model.b)b2);
    }

    private void a(p.b b2) {
        b2.a(-1, com.bytedance.sdk.openadsdk.core.g.a((int)-1));
    }

    static /* synthetic */ void a(q q2, p.b b2) {
        q2.a(b2);
    }

    private void a(String string2, int n2, int n3, n n4, com.bytedance.sdk.openadsdk.core.model.q q2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            com.bytedance.sdk.openadsdk.f.d.a(string2).a(n2).b(n3).d(ad.d((Context)com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(new com.bytedance.sdk.openadsdk.f.b(q2, string2, null), t.a);
            return;
        }
        if (n4 == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.f.d.a(n4).a(u.b).a(new com.bytedance.sdk.openadsdk.f.b(q2, n4.a(), null), t.a);
    }

    private void a(Map<String, String> map, com.bytedance.sdk.component.f.b.d d2) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    d2.b((String)entry.getKey(), (String)entry.getValue());
                }
                catch (Exception exception) {
                    String string2 = com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"NdvBtlOjxe");
                    Object[] arrobject = new Object[]{com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"AEF#l`gcm{*ntnkd~b}"), exception.getMessage()};
                    com.bytedance.sdk.component.utils.l.d((String)string2, (Object[])arrobject);
                }
            }
        }
        try {
            d2.b(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"Urgq)Dabf}"), ac.c());
            return;
        }
        catch (Exception exception) {
            String string3 = com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"NdvBtlOjxe");
            Object[] arrobject = new Object[]{com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"AEF#l`gcm{*ntnkd~b}"), exception.getMessage()};
            com.bytedance.sdk.component.utils.l.d((String)string3, (Object[])arrobject);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(JSONObject var1, s var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : RETURN : trying to set 1 previously set to 0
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
    private void a(JSONObject var1, String var2, float var3, float var4) {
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

    /*
     * Exception decompiling
     */
    private void a(JSONObject var1, String var2, int var3, int var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl60.1 : RETURN : trying to set 0 previously set to 1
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

    private static void a(JSONObject jSONObject, String string2, String string3) throws JSONException {
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            jSONObject.put(string2, (Object)string3);
        }
    }

    @JProtect
    private void a(JSONObject jSONObject, boolean bl) {
        com.bytedance.sdk.component.f.b.d d2;
        block10 : {
            block9 : {
                JSONObject jSONObject2;
                block8 : {
                    block6 : {
                        byte[] arrby;
                        block7 : {
                            if (!h.b().q()) {
                                return;
                            }
                            try {
                                jSONObject.getJSONObject(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"hdcgaw")).put(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"ahf"), (Object)com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"4441"));
                            }
                            catch (Exception exception) {
                                String string2 = com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"NdvBtlOjxe");
                                Object[] arrobject = new Object[]{com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"rdrlvqCSMoex-k}b~`"), exception.getMessage()};
                                com.bytedance.sdk.component.utils.l.d((String)string2, (Object[])arrobject);
                            }
                            d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
                            d2.a(ac.m());
                            if (!bl) break block6;
                            byte[] arrby2 = this.d(jSONObject.toString());
                            arrby = PangleEncryptUtils.encrypt((byte[])arrby2, (int)arrby2.length);
                            if (arrby != null) break block7;
                            com.bytedance.sdk.component.utils.l.e((String)com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"NdvBtlOjxe"), (String)com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"V2\"fjft~x}*mmdbjt"));
                            jSONObject2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                            if (this.c(jSONObject2)) break block8;
                            break block9;
                        }
                        this.a(this.b(), d2);
                        d2.a(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"aqromfgsafd$cnzjd<agfpwz#mn6x|j~\u001d@"), arrby);
                        break block10;
                    }
                    jSONObject2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                    if (!this.c(jSONObject2)) break block9;
                }
                jSONObject = jSONObject2;
            }
            this.a(this.d(jSONObject), d2);
            d2.a(jSONObject.toString(), com.bytedance.sdk.openadsdk.core.o.d().q());
        }
        d2.a(new com.bytedance.sdk.component.f.a.a(){

            public void a(com.bytedance.sdk.component.f.b.c c2, com.bytedance.sdk.component.f.b b2) {
                if (b2 != null && b2.f()) {
                    String string2 = com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"NdvBtlOjxe");
                    Object[] arrobject = new Object[]{com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"ooPfwuii{l0+"), b2.d()};
                    com.bytedance.sdk.component.utils.l.b((String)string2, (Object[])arrobject);
                    return;
                }
                com.bytedance.sdk.component.utils.l.c((String)com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"NdvBtlOjxe"), (String)com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"ooPfwuii{l0+Bhz]ubb|zfs7qj:uiqr"));
            }

            public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                String string2 = com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"NdvBtlOjxe");
                Object[] arrobject = new Object[]{com.bytedance.sdk.openadsdk.core.model.k.k1699434667889dc((String)"ooDbmisum3*"), iOException.getMessage()};
                com.bytedance.sdk.component.utils.l.b((String)string2, (Object[])arrobject);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(AdSlot adSlot) {
        HashSet hashSet;
        int n2;
        int n3;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        block11 : {
            int n4;
            String string2 = h.b().l();
            if (adSlot == null) {
                if (!TextUtils.isEmpty((CharSequence)string2)) return string2;
                return "";
            }
            String string3 = adSlot.getUserData();
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return string3;
            }
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return string2;
            }
            hashSet = new HashSet();
            try {
                jSONArray = new JSONArray(string3);
                n4 = jSONArray.length();
                n2 = 0;
            }
            catch (Throwable throwable) {
                return string2;
            }
            for (int i2 = 0; i2 < n4; ++i2) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject == null) continue;
                hashSet.add((Object)jSONObject.optString(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"n`of"), null));
            }
            try {
                jSONArray2 = new JSONArray(string2);
                n3 = jSONArray2.length();
                break block11;
            }
            catch (Throwable throwable) {}
            return string3;
        }
        while (n2 < n3) {
            JSONObject jSONObject = jSONArray2.getJSONObject(n2);
            if (jSONObject != null && !hashSet.contains((Object)jSONObject.optString(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"n`of"), null))) {
                jSONArray.put((Object)jSONObject);
            }
            ++n2;
        }
        return jSONArray.toString();
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)c.a.c$a1699434667851dc((String)"Cnlwakr*\\pzn"), (Object)c.a.c$a1699434667851dc((String)"aqromfgsafd$cnzjd<agfpwz#mn6x|j~\u001d@"));
        return hashMap;
    }

    public static JSONArray b(String string2) {
        block6 : {
            Set set;
            com.bytedance.sdk.component.adexpress.a.c.b b2;
            JSONArray jSONArray;
            block7 : {
                set = com.bytedance.sdk.component.adexpress.a.b.a.b((String)string2);
                if (set == null) break block6;
                if (set.size() != 0) break block7;
                return null;
            }
            try {
                jSONArray = new JSONArray();
                Iterator iterator = set.iterator();
                while (iterator.hasNext()) {
                    b2 = com.bytedance.sdk.component.adexpress.a.b.a.a((String)((String)iterator.next()));
                    if (b2 == null) continue;
                }
            }
            catch (Exception exception) {
                Log.e((String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"NdvBtlOjxe"), (String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"gdvSewci|]zgEi}50"), (Throwable)exception);
                return null;
            }
            {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"ie"), (Object)b2.b());
                jSONObject.put(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"me7"), (Object)b2.c());
                jSONArray.put((Object)jSONObject);
                continue;
            }
            return jSONArray;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    @JProtect
    private JSONObject b(String var1_1, List<FilterWord> var2_2, String var3_3, String var4_4) {
        block11 : do {
            var5_5 = 88;
            var6_6 = -42;
            block12 : do {
                switch (var5_5) {
                    default: {
                        break;
                    }
                    case 89: {
                        do {
                            switch (var6_6) {
                                case 29: {
                                    continue block11;
                                }
                                default: {
                                    break;
                                }
                                case 31: {
                                    var7_7 = new JSONObject();
                                    try {
                                        var8_8 = new JSONObject();
                                        var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"abvjkk"), (Object)com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"dhqomnc"));
                                        var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"thofwqgjx"), System.currentTimeMillis());
                                        var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"ae]p`nYqm{ybcc"), (Object)com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"5/7-4+?"));
                                        var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"eyvqe"), (Object)var1_1);
                                        var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"fhnwawYpg{nx"), (Object)this.a(var2_2));
                                        if (o.ai().T() && !TextUtils.isEmpty((CharSequence)var3_3) && !TextUtils.isEmpty((CharSequence)var4_4)) {
                                            var18_9 = com.bytedance.sdk.component.utils.a.a(new JSONObject(var3_3)).toString();
                                            var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"csgbplpbW`dmc"), (Object)var18_9);
                                            var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"fdggfdelW}s{i"), 1);
                                            var8_8.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"urgq[actk{c{xdaa"), (Object)var4_4);
                                        }
                                        var15_10 = new JSONArray();
                                        var15_10.put((Object)var8_8);
                                        var7_7.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"abvjkku"), (Object)var15_10);
                                    }
                                    catch (Exception v0) {}
                                    return var7_7;
                                }
                            }
                            var6_6 = 29;
                        } while (true);
                        {
                            ** case 30:
                        }
                    }
lbl38: // 2 sources:
                    case 87: 
                    case 88: {
                        var5_5 = 89;
                        var6_6 = 31;
                        continue block12;
                    }
                }
                var5_5 = 87;
            } while (true);
            break;
        } while (true);
    }

    /*
     * Exception decompiling
     */
    @JProtect
    private void b(AdSlot var1, s var2, int var3, p.a var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl334.1 : INVOKESTATIC : trying to set 1 previously set to 0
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
    @JProtect
    private JSONObject c() {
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

    private boolean c(String string2) {
        if (com.bytedance.sdk.openadsdk.core.d.b.a()) {
            return true;
        }
        if (com.bytedance.sdk.openadsdk.core.d.b.a((String)string2)) {
            String string3 = com.bytedance.sdk.openadsdk.core.d.b.b();
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                com.bytedance.sdk.openadsdk.b.c.a(string3, System.currentTimeMillis());
            }
            return true;
        }
        return false;
    }

    private boolean c(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private Map<String, String> d(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)c.a.c$a1699434667851dc((String)"Cnlwakr*\\pzn"), (Object)c.a.c$a1699434667851dc((String)"aqromfgsafd$f~aa+1q{ugerl$ooz0&"));
        if (this.c(jSONObject)) {
            hashMap.put((Object)c.a.c$a1699434667851dc((String)"Cnlwakr*Mgidhd`h"), (Object)c.a.c$a1699434667851dc((String)"uokljZuccVoeobjj"));
        }
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    private byte[] d(String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.IllegalStateException: Backjump on non jumping statement [] lbl41 : af: try { 5[TRYBLOCK]

        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:44)
        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:22)
        // org.benf.cfr.reader.util.d.c.d(GraphVisitorDFS.java:68)
        // org.benf.cfr.reader.b.a.a.b.g.a(Cleaner.java:54)
        // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:38)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:443)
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
    private boolean e(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30.1 : ICONST_0 : trying to set 0 previously set to 1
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

    @JProtect
    private void f(JSONObject jSONObject) {
        try {
            jSONObject.put(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"p`ahebcXfhgn"), (Object)ac.e());
            jSONObject.put(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"vdppmjhXkfnn"), (Object)ac.f());
            jSONObject.put(com.bytedance.sdk.openadsdk.core.model.p.p1699434667886dc((String)"vdppmjh"), (Object)ac.g());
        }
        catch (Exception exception) {}
    }

    /*
     * Exception decompiling
     */
    public com.bytedance.sdk.component.adexpress.a.c.a a() {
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

    /*
     * Exception decompiling
     */
    public com.bytedance.sdk.openadsdk.b.e a(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl129 : GETSTATIC : trying to set 0 previously set to 1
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JProtect
    public com.bytedance.sdk.openadsdk.b.e a(JSONObject jSONObject, String string2, boolean bl) {
        boolean bl2;
        boolean bl3;
        int n2;
        String string3;
        boolean bl4;
        com.bytedance.sdk.openadsdk.j.a.c c2;
        long l2;
        com.bytedance.sdk.component.f.b b2;
        block8 : {
            try {
                com.bytedance.sdk.component.f.b.d d2;
                block12 : {
                    boolean bl5;
                    String string4;
                    block11 : {
                        block9 : {
                            byte[] arrby;
                            block10 : {
                                l2 = System.currentTimeMillis();
                                if (!k.a()) {
                                    return null;
                                }
                                d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
                                d2.a(string2);
                                if (!bl) break block9;
                                byte[] arrby2 = this.d(jSONObject.toString());
                                arrby = PangleEncryptUtils.encrypt((byte[])arrby2, (int)arrby2.length);
                                if (arrby != null) break block10;
                                com.bytedance.sdk.component.utils.l.e((String)c.a.c$a1699434667851dc((String)"NdvBtlOjxe"), (String)c.a.c$a1699434667851dc((String)"V2\"fjft~x}*mmdbjt"));
                                JSONObject jSONObject2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                                if (!this.c(jSONObject2)) {
                                    jSONObject2 = jSONObject;
                                }
                                this.a(this.d(jSONObject2), d2);
                                string4 = jSONObject2.toString();
                                bl5 = com.bytedance.sdk.openadsdk.core.o.d().q();
                                break block11;
                            }
                            this.a(this.b(), d2);
                            d2.a(c.a.c$a1699434667851dc((String)"aqromfgsafd$cnzjd<agfpwz#mn6x|j~\u001d@"), arrby);
                            break block12;
                        }
                        JSONObject jSONObject3 = com.bytedance.sdk.component.utils.a.a(jSONObject);
                        if (!this.c(jSONObject3)) {
                            jSONObject3 = jSONObject;
                        }
                        this.a(this.d(jSONObject3), d2);
                        string4 = jSONObject3.toString();
                        bl5 = com.bytedance.sdk.openadsdk.core.o.d().q();
                    }
                    d2.a(string4, bl5);
                }
                c2 = new com.bytedance.sdk.openadsdk.j.a.c();
                c2.a(string2).a(d2.c()).a();
                b2 = d2.a();
                bl2 = b2 != null && b2.f() && !TextUtils.isEmpty((CharSequence)b2.d()) ? this.e(new JSONObject(b2.d())) : false;
                string3 = com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"esplv%sicge|b");
                n2 = b2 != null ? b2.a() : 0;
                bl4 = true;
                if (!bl2 && n2 == 200) {
                    string3 = com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"sdpuaw&tip*ecy.|erqvgf");
                    bl3 = true;
                    break block8;
                }
                if (b2 != null && b2.b() != null) {
                    string3 = b2.b();
                }
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.c((String)c.a.c$a1699434667851dc((String)"NdvBtlOjxe"), (String)c.a.c$a1699434667851dc((String)"uqnleaCqmg~+i|`b"), (Throwable)throwable);
                return new com.bytedance.sdk.openadsdk.b.e(false, 509, c.a.c$a1699434667851dc((String)"sdpumfcXj|yr"), false);
            }
            bl3 = false;
        }
        boolean bl6 = b2 == null;
        if (bl6 || !b2.f()) {
            bl4 = false;
        }
        com.bytedance.sdk.openadsdk.j.a.c c3 = c2.a(bl4);
        String string5 = bl6 ? null : b2.d();
        com.bytedance.sdk.openadsdk.j.a.c c4 = c3.c(string5);
        int n3 = bl6 ? com.bytedance.sdk.openadsdk.j.a.c.b : n2;
        com.bytedance.sdk.openadsdk.j.a.c c5 = c4.a(n3);
        String string6 = bl6 ? null : b2.b();
        c5.d(string6).c();
        this.a(jSONObject, bl);
        com.bytedance.sdk.openadsdk.b.a.a.a((com.bytedance.sdk.openadsdk.b.a.b)com.bytedance.sdk.openadsdk.b.a.a.a, (boolean)bl2, (int)n2, (long)(System.currentTimeMillis() - l2));
        return new com.bytedance.sdk.openadsdk.b.e(bl2, n2, string3, bl3);
    }

    public void a(final AdSlot adSlot, final s s2, final int n2, p.a a2) {
        com.bytedance.sdk.openadsdk.core.a.a a3 = new com.bytedance.sdk.openadsdk.core.a.a(a2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Handler handler = l.b();
            com.bytedance.sdk.component.g.h h2 = new com.bytedance.sdk.component.g.h(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"gdvB`"), (p.a)a3){
                final /* synthetic */ p.a d;
                {
                    this.d = a2;
                    super(string2);
                }

                public void run() {
                    q.this.b(adSlot, s2, n2, this.d);
                }
            };
            handler.post((Runnable)h2);
            return;
        }
        this.b(adSlot, s2, n2, (p.a)a3);
    }

    public void a(String string2) {
        com.bytedance.sdk.component.f.b.b b2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
        b2.a(string2);
        b2.a(new com.bytedance.sdk.component.f.a.a(){

            public void a(com.bytedance.sdk.component.f.b.c c2, com.bytedance.sdk.component.f.b b2) {
                com.bytedance.sdk.component.utils.l.b((String)c.a.c$a1699434667851dc((String)"cmkfjq&eamnbbj.|erqvgf"), (String)b2.d());
            }

            public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                com.bytedance.sdk.component.utils.l.b((String)c.a.c$a1699434667851dc((String)"cmkfjq&eamnbbj.iqx~"), (String)iOException.toString());
            }
        });
    }

    public void a(String string2, List<FilterWord> list, String string3, String string4) {
        if (!k.a()) {
            return;
        }
        JSONObject jSONObject = this.b(string2, list, string3, string4);
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.component.f.b.d d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        String string5 = ac.d((String)com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"/`rj+db(}gcdb\"jfc}{xqJsa}wn4"));
        String string6 = com.bytedance.sdk.component.utils.a.a(jSONObject).toString();
        d2.a(string5);
        d2.c(string6);
        final com.bytedance.sdk.openadsdk.j.a.c c2 = new com.bytedance.sdk.openadsdk.j.a.c();
        c2.a(string5).b(string6).a();
        d2.a(new com.bytedance.sdk.component.f.a.a(){

            /*
             * Enabled aggressive block sorting
             */
            public void a(com.bytedance.sdk.component.f.b.c c22, com.bytedance.sdk.component.f.b b2) {
                com.bytedance.sdk.openadsdk.j.a.c c3;
                if (b2 != null) {
                    boolean bl = b2.f();
                    c3 = c2.a(bl).a(b2.a()).d(b2.b()).c(b2.d());
                } else {
                    c3 = c2.a(false).a(com.bytedance.sdk.openadsdk.j.a.c.b);
                }
                c3.c();
            }

            /*
             * Exception decompiling
             */
            public void a(com.bytedance.sdk.component.f.b.c var1_1, IOException var2_2) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[CASE]], but top level block is 5[SWITCH]
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
                // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
                // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
        });
    }

    public void a(JSONObject jSONObject, final p.b b2) {
        if (!k.a()) {
            if (b2 != null) {
                b2.a(1000, com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"Ae\"qatsb{}*b-zj}a}aug{a9jzin{{\f\u0001rOADUB\bJEEXLM[\u0010H]FF\u0015fVV^V^\u001c|s"));
            }
            return;
        }
        if (jSONObject != null) {
            if (b2 == null) {
                return;
            }
            JSONObject jSONObject2 = com.bytedance.sdk.component.utils.a.a(jSONObject);
            final com.bytedance.sdk.openadsdk.j.a.c c2 = new com.bytedance.sdk.openadsdk.j.a.c();
            com.bytedance.sdk.component.f.b.d d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
            try {
                String string2 = com.bytedance.sdk.openadsdk.e.d.a((com.bytedance.sdk.component.f.b.c)d2, (String)ac.d((String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"/`rj+db(}gcdb\"}k{>`vctdsGosyr1mEVCQ@\n")));
                d2.a(string2);
                c2.a(string2);
            }
            catch (Exception exception) {
                com.bytedance.sdk.component.utils.l.e((String)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"NdvBtlOjxe"), (String)exception.getMessage());
            }
            d2.c(jSONObject2.toString());
            c2.a(d2.c()).a();
            d2.a(new com.bytedance.sdk.component.f.a.a(){

                /*
                 * Exception decompiling
                 */
                public void a(com.bytedance.sdk.component.f.b.c var1, com.bytedance.sdk.component.f.b var2) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61.3 : FAKE_TRY : trying to set 0 previously set to 1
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

                public void a(com.bytedance.sdk.component.f.b.c c22, IOException iOException) {
                    String string2 = iOException != null ? iOException.getMessage() : "";
                    c2.a(false).d(string2).c();
                    b2.a(-2, string2);
                }
            });
        }
    }

    public void a(JSONObject jSONObject, String string2) {
        com.bytedance.sdk.component.f.b.d d2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        d2.a(string2);
        d2.a(jSONObject);
        d2.a(new com.bytedance.sdk.component.f.a.a(){

            public void a(com.bytedance.sdk.component.f.b.c c2, com.bytedance.sdk.component.f.b b2) {
                com.bytedance.sdk.component.utils.l.b((String)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"eyg`TSRhIyg+xmluba"), (String)b2.d());
            }

            public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                com.bytedance.sdk.component.utils.l.b((String)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"eyg`TSRhIyg+jlgc"), (String)iOException.toString());
            }
        });
    }

    /*
     * Exception decompiling
     */
    public JSONObject b(JSONObject var1) {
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

    public static class a {
        final int a;
        final long b;
        final long c;
        final int d;
        final String e;
        final int f;
        final String g;
        public final com.bytedance.sdk.openadsdk.core.model.a h;
        final String i;
        final ArrayList<Integer> j;

        private a(String string2, int n2, int n3, String string3, int n4, String string4, com.bytedance.sdk.openadsdk.core.model.a a2, long l2, long l3, ArrayList<Integer> arrayList) {
            this.a = n2;
            this.d = n3;
            this.e = string3;
            this.g = string4;
            this.h = a2;
            this.i = string2;
            this.f = n4;
            this.b = l2;
            this.c = l3;
            this.j = arrayList;
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot, s s2) {
            String string2 = jSONObject.optString(j.j1699434667891dc((String)"dhf"));
            int n2 = jSONObject.optInt(j.j1699434667891dc((String)"psm`avunfnUe`kP}b"));
            long l2 = jSONObject.optLong(j.j1699434667891dc((String)"s^pfg`oqmV~x"));
            long l3 = jSONObject.optLong(j.j1699434667891dc((String)"s^qfjaYs{"));
            int n3 = jSONObject.optInt(j.j1699434667891dc((String)"sucwqvYdgmo"));
            String string3 = jSONObject.optString(j.j1699434667891dc((String)"ddq`"));
            String string4 = jSONObject.optString(j.j1699434667891dc((String)"rdsvavrXam"));
            int n4 = jSONObject.optInt(j.j1699434667891dc((String)"rdcpkk"));
            if (adSlot != null && adSlot.getBiddingTokens() != null) {
                JSONArray jSONArray = jSONObject.optJSONArray(j.j1699434667891dc((String)"ael\\flbXzly~`y"));
                com.bytedance.sdk.openadsdk.core.model.a a2 = new com.bytedance.sdk.openadsdk.core.model.a();
                if (jSONArray != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                        String string5;
                        int n5;
                        JSONArray jSONArray2;
                        long l4;
                        long l5;
                        JSONObject jSONObject2 = jSONArray.optJSONObject(i2);
                        if (jSONObject2 != null) {
                            String string6 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"n`of"));
                            String string7 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"rdlgawYci}k"));
                            jSONArray2 = jSONArray;
                            String string8 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"psk`a"));
                            l4 = l3;
                            JSONArray jSONArray3 = jSONObject2.optJSONArray(c.a.c$a1699434667851dc((String)"whl\\jjrnkl"));
                            JSONArray jSONArray4 = jSONObject2.optJSONArray(c.a.c$a1699434667851dc((String)"lnqp[kisajo"));
                            l5 = l2;
                            String string9 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"chf"));
                            String string10 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"cskg"));
                            string5 = string4;
                            JSONArray jSONArray5 = jSONObject2.optJSONArray(c.a.c$a1699434667851dc((String)"aemnelh"));
                            n5 = n4;
                            String string11 = jSONObject2.optString(c.a.c$a1699434667851dc((String)"ael\\v`uwggynSdj"));
                            g g2 = new g();
                            g2.a(string6);
                            g2.b(string7);
                            g2.c(string8);
                            g2.d(string9);
                            g2.e(string10);
                            g2.f(string11);
                            if (jSONArray5 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i3 = 0; i3 < jSONArray5.length(); ++i3) {
                                    arrayList.add((Object)jSONArray5.optString(i3));
                                }
                                g2.c((List)arrayList);
                            }
                            if (jSONArray3 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i4 = 0; i4 < jSONArray3.length(); ++i4) {
                                    arrayList.add((Object)jSONArray3.optString(i4));
                                }
                                g2.a((List)arrayList);
                            }
                            if (jSONArray4 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i5 = 0; i5 < jSONArray4.length(); ++i5) {
                                    arrayList.add((Object)jSONArray4.optString(i5));
                                }
                                g2.b((List)arrayList);
                            }
                            a2.a(g2);
                        } else {
                            jSONArray2 = jSONArray;
                            n5 = n4;
                            string5 = string4;
                            l5 = l2;
                            l4 = l3;
                        }
                        jSONArray = jSONArray2;
                        string4 = string5;
                        l3 = l4;
                        l2 = l5;
                        n4 = n5;
                    }
                }
                int n6 = n4;
                String string12 = string4;
                long l6 = l2;
                long l7 = l3;
                a a3 = new a(string2, n2, n3, string3, n6, string12, a2, l6, l7, null);
                return a3;
            }
            int n7 = n4;
            String string13 = string4;
            long l8 = l2;
            long l9 = l3;
            a a4 = new a(string2, n2, n3, string3, n7, string13, null, l8, l9, null);
            return a4;
        }

        /*
         * Exception decompiling
         */
        public static a a(JSONObject var0, AdSlot var1, s var2, com.bytedance.sdk.openadsdk.core.model.b var3) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1560)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1816)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:332)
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
    }

    public static class b {
        public final int a;
        public final boolean b;
        public final w c;

        private b(int n2, boolean bl, w w2) {
            this.a = n2;
            this.b = bl;
            this.c = w2;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int n2 = jSONObject.optInt(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"cnff"));
            boolean bl = jSONObject.optBoolean(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"vdpjb|"));
            JSONObject jSONObject2 = jSONObject.optJSONObject(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"d`vb"));
            w w2 = new w();
            if (jSONObject2 != null) {
                try {
                    w2.a(jSONObject2.optInt(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"rdcpkk")));
                    w2.b(jSONObject2.optInt(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"cnps[qwm")));
                    w2.c(jSONObject2.optInt(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"rdubvaYfefex")));
                    w2.a(jSONObject2.optString(com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"rdubvaYiido")));
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.e((String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"NdvBtlOjxe"), (String)throwable.getMessage());
                }
            }
            return new b(n2, bl, w2);
        }
    }

}

