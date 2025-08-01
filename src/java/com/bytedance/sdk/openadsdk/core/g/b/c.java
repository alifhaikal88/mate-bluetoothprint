/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.text.TextUtils
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g.b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.openadsdk.core.g.b.a;
import com.bytedance.sdk.openadsdk.core.g.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static final Map<String, b> e = new ConcurrentHashMap();
    private static final AtomicBoolean f = new AtomicBoolean(false);
    private final String a;
    private c b;
    private boolean c;
    private boolean d;

    static {
        v.a(new v.a(){

            @Override
            public void a(Context context, Intent intent, boolean bl, int n2) {
                if (n2 != 0 && e.size() > 0) {
                    c.b();
                }
            }
        }, o.a());
    }

    protected c(String string2, c c2, Boolean bl) {
        this.a = string2;
        this.b = c2;
        this.c = bl;
    }

    public static List<String> a(List<c> list, com.bytedance.sdk.openadsdk.core.g.a.a a2, long l2, String string2) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (c c2 : list) {
            if (c2 == null || c2.e() && !c2.d()) continue;
            arrayList.add((Object)c2.c());
            c2.h_();
        }
        return new com.bytedance.sdk.openadsdk.core.g.c.c((List<String>)arrayList).a(a2).a(l2).a(string2).a();
    }

    public static List<c> a(JSONArray jSONArray) {
        return c.a(jSONArray, false);
    }

    public static List<c> a(JSONArray jSONArray, boolean bl) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string2 = jSONArray.optString(i2);
                if (TextUtils.isEmpty((CharSequence)string2)) continue;
                arrayList.add((Object)new a(string2).a(bl).a());
            }
        }
        return arrayList;
    }

    public static JSONArray a(List<c> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            jSONArray.put((Object)((c)list.get(i2)).c());
        }
        return jSONArray;
    }

    private static void a(final String string2, final b b2, final boolean bl) {
        com.bytedance.sdk.component.f.b.b b3 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
        if (b3 == null) {
            return;
        }
        b3.a(true);
        b3.a(string2);
        b3.a(new com.bytedance.sdk.component.f.a.a(){

            @Override
            public void a(com.bytedance.sdk.component.f.b.c c2, com.bytedance.sdk.component.f.b b22) {
                b b3 = b2;
                if (b3 != null && b3.b != null) {
                    boolean bl2;
                    String string22;
                    if (b22 != null && b22.f()) {
                        bl2 = true;
                        string22 = null;
                    } else {
                        String string3 = null;
                        if (b22 != null) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(b22.a());
                            stringBuilder.append(":");
                            stringBuilder.append(b22.b());
                            string3 = stringBuilder.toString();
                            if (!(bl || b22.a() > 300 && b22.a() < 400)) {
                                e.put((Object)string2, (Object)b2);
                            }
                        }
                        string22 = string3;
                        bl2 = false;
                    }
                    c.b(bl2, string22, ac.c(b2.b.aS()), b2, string2, bl);
                    if (b22 != null && b22.a() == 200 && e.size() > 0) {
                        c.b();
                    }
                }
            }

            @Override
            public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                b b22 = b2;
                if (b22 != null && b22.b != null) {
                    String string22 = ac.c(b2.b.aS());
                    String string3 = iOException != null ? iOException.getMessage() : null;
                    c.b(false, string3, string22, b2, string2, bl);
                }
                if (!bl && b2 != null) {
                    e.put((Object)string2, (Object)b2);
                }
            }
        });
    }

    public static void a(List<c> list, com.bytedance.sdk.openadsdk.core.g.a.a a2, long l2, String string2, b b2) {
        c.a(c.a(list, a2, l2, string2), b2);
    }

    public static void a(List<String> list, b b2) {
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string2 = (String)list.get(i2);
            if (TextUtils.isEmpty((CharSequence)string2)) continue;
            c.a(string2, b2, false);
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.g.b.b> b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                JSONObject jSONObject = jSONArray.optJSONObject(i2);
                if (jSONObject == null) continue;
                arrayList.add((Object)new b.a(jSONObject.optString("content"), (float)jSONObject.optDouble("trackingFraction", 0.0)).a());
            }
        }
        return arrayList;
    }

    private static void b() {
        if (f.compareAndSet(false, true)) {
            Map<String, b> map = e;
            HashSet hashSet = new HashSet((Collection)map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry == null) continue;
                c.a((String)entry.getKey(), (b)entry.getValue(), true);
            }
            f.set(false);
        }
    }

    public static void b(List<c> list, com.bytedance.sdk.openadsdk.core.g.a.a a2, long l2, String string2) {
        c.a(list, a2, l2, string2, null);
    }

    private static void b(final boolean bl, final String string2, final String string3, final b b2, final String string4, final boolean bl2) {
        h h2 = new h("dsp_track_link_result"){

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
        com.bytedance.sdk.openadsdk.b.c.a(h2);
    }

    public static List<com.bytedance.sdk.openadsdk.core.g.b.a> c(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                JSONObject jSONObject = jSONArray.optJSONObject(i2);
                if (jSONObject == null) continue;
                arrayList.add((Object)new a.a(jSONObject.optString("content"), jSONObject.optLong("trackingMilliseconds", 0L)).a());
            }
        }
        return arrayList;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public boolean e() {
        return this.d;
    }

    public void h_() {
        this.d = true;
    }

    public static class a {
        private final String a;
        private c b = c.a;
        private boolean c = false;

        public a(String string2) {
            this.a = string2;
        }

        /*
         * Exception decompiling
         */
        public static String c$a1699434667851dc(String var0) {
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

        public a a(boolean bl) {
            this.c = bl;
            return this;
        }

        public c a() {
            return new c(this.a, this.b, this.c);
        }
    }

    public static class b {
        String a;
        q b;
        float c;

        public b(String string2, q q2) {
            this(string2, q2, -1.0f);
        }

        public b(String string2, q q2, float f2) {
            this.a = string2;
            this.b = q2;
            this.c = f2;
        }

        /*
         * Exception decompiling
         */
        public static String c$b1699434667869dc(String var0) {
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
    }

    static final class c
    extends Enum<c> {
        public static final /* enum */ c a;
        public static final /* enum */ c b;
        private static final /* synthetic */ c[] c;

        static {
            c c2;
            c c3;
            a = c3 = new c();
            b = c2 = new c();
            c = new c[]{c3, c2};
        }

        public static c valueOf(String string2) {
            return (c)Enum.valueOf(c.class, (String)string2);
        }

        public static c[] values() {
            return (c[])c.clone();
        }
    }

}

