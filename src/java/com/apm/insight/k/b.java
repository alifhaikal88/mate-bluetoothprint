/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.apm.insight.CrashType
 *  com.apm.insight.Npth
 *  com.apm.insight.a.a
 *  com.apm.insight.c
 *  com.apm.insight.c.a
 *  com.apm.insight.d
 *  com.apm.insight.e.a
 *  com.apm.insight.entity.a
 *  com.apm.insight.entity.b
 *  com.apm.insight.entity.b$a
 *  com.apm.insight.entity.e
 *  com.apm.insight.g.a
 *  com.apm.insight.i
 *  com.apm.insight.k.c
 *  com.apm.insight.k.c$a
 *  com.apm.insight.k.e
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.p
 *  com.apm.insight.nativecrash.c
 *  com.apm.insight.runtime.a
 *  com.apm.insight.runtime.b
 *  com.apm.insight.runtime.h
 *  com.apm.insight.runtime.p
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.b;
import com.apm.insight.i;
import com.apm.insight.k.c;
import com.apm.insight.k.d;
import com.apm.insight.k.e;
import com.apm.insight.l.o;
import com.apm.insight.l.p;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.h;
import com.apm.insight.runtime.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class b {
    private static volatile b d;
    List<File> a = new ArrayList();
    List<File> b = new ArrayList();
    private Context c;
    private int e = -1;
    private b f;
    private HashMap<String, b> g;
    private volatile boolean h = false;
    private Runnable i = new Runnable(){

        public void run() {
            b.this.g();
        }
    };
    private Runnable j = new Runnable(){

        public void run() {
            b.this.e();
        }
    };

    private b(Context context) {
        this.c = context;
    }

    /*
     * Exception decompiling
     */
    private com.apm.insight.entity.e a(File var1, CrashType var2, String var3, long var4, long var6) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl236 : ALOAD : trying to set 1 previously set to 0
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
    public static b a() {
        if (d != null) return d;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (d != null) return d;
            d = new b(i.g());
            // ** MonitorExit[var1] (shouldn't be in output)
            return d;
        }
    }

    private JSONObject a(com.apm.insight.nativecrash.c c2) {
        JSONObject jSONObject = c2.d();
        if (jSONObject == null || jSONObject.length() == 0) {
            if (i.d()) {
                c2.l();
            }
            if (!c2.c()) {
                c2.k();
                return null;
            }
            if (!c2.f()) {
                c2.k();
                return null;
            }
            if (c2.g()) {
                c2.k();
                return null;
            }
            c2.e();
            jSONObject = c2.j();
        }
        return jSONObject;
    }

    private void a(b b2) {
        com.apm.insight.l.i.a((File)o.a((Context)this.c, (String)b2.a));
    }

    /*
     * Exception decompiling
     */
    private void a(b var1, boolean var2, h var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl254 : ALOAD : trying to set 1 previously set to 0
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

    private void a(File file, b b2) {
    }

    /*
     * Exception decompiling
     */
    private void a(HashMap<String, b> var1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(HashMap<String, b> hashMap, b b2) {
        File[] arrfile = o.d((Context)this.c).listFiles();
        if (arrfile != null) {
            if (arrfile.length == 0) {
                return;
            }
            for (int i2 = 0; i2 < arrfile.length && i2 < 5; ++i2) {
                File file = arrfile[i2];
                try {
                    if (file.isDirectory() && file.getName().endsWith("G")) {
                        String string2 = file.getName();
                        b b3 = (b)hashMap.get((Object)string2);
                        if (b3 == null) {
                            b3 = new b(string2);
                            hashMap.put((Object)string2, (Object)b3);
                        }
                        b3.c.add((Object)new a(file, CrashType.NATIVE));
                        continue;
                    }
                    com.apm.insight.l.i.a((File)file);
                    continue;
                }
                catch (Throwable throwable) {
                    com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                    com.apm.insight.l.i.a((File)file);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(HashMap<String, b> var1_1, b var2_2, File var3_3, String var4_4) {
        block16 : {
            if (!var4_4.endsWith("G")) {
                com.apm.insight.l.i.a((File)var3_3);
                return;
            }
            var6_5 = var4_4.split("_");
            if (var6_5.length < 5) {
                var2_2.b.add((Object)new a(var3_3, null));
                return;
            }
            try {
                var12_6 = Long.parseLong((String)var6_5[0]);
                var14_7 = Long.parseLong((String)var6_5[4]);
            }
            catch (Throwable v0) {
                var2_2.b.add((Object)new a(var3_3, null));
                var8_15 = com.apm.insight.c.a();
                var9_16 = new StringBuilder();
                var9_16.append("err format crashTime:");
                var9_16.append(var4_4);
                var8_15.a("NPTH_CATCH", (Throwable)new RuntimeException(var9_16.toString()));
                return;
            }
            var16_8 = var6_5[2];
            var17_9 = var6_5[1];
            var17_9.hashCode();
            switch (var17_9.hashCode()) {
                case 3254818: {
                    if (!var17_9.equals((Object)"java")) break;
                    var20_10 = 2;
                    ** break;
                }
                case 96741: {
                    if (!var17_9.equals((Object)"anr")) break;
                    var20_10 = 1;
                    ** break;
                }
                case -1109843021: {
                    var19_11 = var17_9.equals((Object)"launch");
                    var20_10 = 0;
                    if (var19_11) break block16;
                }
            }
            var20_10 = -1;
            ** break;
        }
        switch (var20_10) {
            default: {
                var21_12 = null;
                ** break;
            }
            case 2: {
                var21_12 = CrashType.JAVA;
                ** break;
            }
            case 1: {
                var21_12 = CrashType.ANR;
                ** break;
            }
            case 0: 
        }
        var21_12 = CrashType.LAUNCH;
lbl50: // 4 sources:
        var22_13 = (b)var1_1.get((Object)var16_8);
        if (var22_13 == null) {
            var22_13 = new b(var16_8);
            var1_1.put((Object)var16_8, (Object)var22_13);
        }
        var24_14 = new a(var3_3, var12_6, var21_12);
        var24_14.c = var14_7;
        if (!(var22_13.d != null && var22_13.d.b <= var24_14.b || var21_12 == null || var21_12 == CrashType.ANR || var4_4.contains((CharSequence)"ignore"))) {
            var22_13.d = var24_14;
        }
        var22_13.b.add((Object)var24_14);
    }

    private boolean a(File file) {
        String[] arrstring = file.list();
        if (arrstring == null) {
            return false;
        }
        for (String string2 : arrstring) {
            if (TextUtils.isEmpty((CharSequence)string2) || !string2.endsWith("")) continue;
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b(final b var1_1, boolean var2_2, h var3_3) {
        if (var1_1.c.size() <= 1 && var1_1.c.isEmpty()) {
            var1_1.e = var1_1.d;
            return;
        }
        var4_4 = p.b((Context)this.c);
        var1_1.e = var1_1.d;
        var5_5 = new com.apm.insight.nativecrash.c(this.c);
        var6_6 = var1_1.c.iterator();
        while (var6_6.hasNext() != false) {
            block25 : {
                block23 : {
                    block16 : {
                        block17 : {
                            block24 : {
                                block22 : {
                                    block20 : {
                                        block19 : {
                                            block18 : {
                                                block21 : {
                                                    var7_7 = (a)var6_6.next();
                                                    var8_8 = var7_7.a;
                                                    var5_5.a(var8_8);
                                                    var12_15 = this.a(var5_5);
                                                    if (var12_15 == null || var12_15.length() == 0) break block16;
                                                    var14_16 = var12_15.length();
                                                    if (var14_16 == 0) break block17;
                                                    if (var2_2) ** GOTO lbl47
                                                    var20_21 = var12_15.optLong("crash_time");
                                                    if (var1_1.e != null) ** GOTO lbl30
                                                    var1_1.e = var7_7;
                                                    var1_1.f = true;
                                                    if (var3_3 == null) break block18;
                                                    if (!var3_3.a("default")) {
                                                        var5_5.k();
                                                        continue;
                                                    }
                                                    break block18;
lbl30: // 1 sources:
                                                    if (var1_1.f) break block19;
                                                    var23_22 = var1_1.e;
                                                    var10_14 = var4_4;
                                                    try {
                                                        if (var20_21 >= var23_22.b) break block20;
                                                        var1_1.e = var7_7;
                                                        if (var3_3 != null && !var3_3.a("default")) {
                                                            var5_5.k();
                                                            var4_4 = var10_14;
                                                            continue;
                                                        }
                                                        if (this.a(var8_8)) break block21;
                                                        this.a(var8_8, var1_1);
                                                    }
                                                    catch (Throwable var9_12) {}
                                                }
                                                try {
                                                    var1_1.f = true;
                                                    break block22;
lbl47: // 1 sources:
                                                    var10_14 = var4_4;
                                                    if (var3_3 == null || var3_3.a("default")) break block22;
                                                    break block23;
                                                }
                                                catch (Throwable var9_10) {
                                                    break block24;
                                                }
                                                catch (Throwable var9_11) {
                                                    var10_14 = var4_4;
                                                }
                                                break block24;
                                            }
                                            var10_14 = var4_4;
                                            break block22;
                                            break block24;
                                        }
                                        var10_14 = var4_4;
                                    }
                                    com.apm.insight.entity.a.a((JSONObject)var12_15, (String)"filters", (String)"aid", (String)String.valueOf((Object)var12_15.optJSONObject("header").opt("aid")));
                                    var12_15.optJSONObject("header").put("aid", 2010);
                                }
                                com.apm.insight.entity.a.a((JSONObject)var12_15, (String)"filters", (String)"start_uuid", (String)var1_1.a);
                                com.apm.insight.entity.a.a((JSONObject)var12_15, (String)"filters", (String)"crash_thread_name", (String)var12_15.optString("crash_thread_name", "unknown"));
                                if (var10_14) {
                                    var15_17 = new c.a(var12_15, CrashType.NATIVE);
                                    var16_18 = s.a();
                                    var17_19 = var15_17.b() == -1L ? System.currentTimeMillis() : var15_17.b();
                                    var19_20 = var16_18.b(var17_19);
                                    com.apm.insight.entity.b.a((JSONObject)var12_15, (JSONArray)com.apm.insight.entity.b.a((String)var15_17.c(), (String)var15_17.a(), (JSONArray)var19_20), (b.a)new b.a(){

                                        public void a(JSONObject jSONObject) {
                                            d.a().a(jSONObject, var8_8, o.a((Context)b.this.c, (String)var1_1.a));
                                        }
                                    });
                                    if (!var5_5.k()) {
                                        var5_5.h();
                                    }
                                }
                                c.a((CrashType)CrashType.NATIVE, (JSONObject)var12_15);
                                break block25;
                                catch (Throwable var9_13) {
                                    var10_14 = var4_4;
                                }
                            }
                            com.apm.insight.c.a().a("NPTH_CATCH", (Throwable)var9_9);
                            com.apm.insight.l.i.a((File)var8_8);
                            break block25;
                        }
                        var10_14 = var4_4;
                        break block25;
                    }
                    var10_14 = var4_4;
                }
                var5_5.k();
            }
            var4_4 = var10_14;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    private void b(HashMap<String, b> var1_1, b var2_2) {
        var3_3 = o.a((Context)this.c).listFiles();
        if (var3_3 == null) {
            return;
        }
        Arrays.sort((Object[])var3_3, (Comparator)Collections.reverseOrder());
        block2 : for (var4_4 = 0; var4_4 < var3_3.length; ++var4_4) {
            var5_5 = var3_3[var4_4];
            try {
                if (com.apm.insight.e.a.a().a(var5_5.getAbsolutePath())) {
                    do {
                        com.apm.insight.l.i.a((File)var5_5);
                        continue block2;
                        break;
                    } while (true);
                }
                if (com.apm.insight.l.i.g((File)var5_5) || com.apm.insight.g.a.a().b(var5_5.getName())) continue;
                if (var5_5.isFile()) ** continue;
                this.a(var1_1, var2_2, (File)var5_5, var5_5.getName());
                continue;
            }
            catch (Throwable var6_6) {
                com.apm.insight.c.a().a("NPTH_CATCH", var6_6);
            }
        }
    }

    private void c(HashMap<String, b> hashMap, b b2) {
        com.apm.insight.l.i.a((File)o.b((Context)this.c));
    }

    private void d() {
        HashMap hashMap;
        if (this.f != null) {
            return;
        }
        this.f = new b("old_uuid");
        this.g = hashMap = new HashMap();
        this.a((HashMap<String, b>)hashMap);
        this.b(this.g, this.f);
        this.c(this.g, this.f);
        this.a(this.g, this.f);
        this.b(this.f, true, null);
        this.a(this.f, true, null);
        this.f = null;
        if (this.g.isEmpty()) {
            this.f();
            return;
        }
        this.g();
    }

    private void e() {
        if (!this.h) {
            if (this.g == null) {
                return;
            }
            if (!p.b((Context)this.c)) {
                this.f();
            }
            boolean bl = this.h();
            h h2 = new h(this.c);
            Iterator iterator = this.g.values().iterator();
            while (iterator.hasNext()) {
                this.b((b)iterator.next(), bl, h2);
            }
            Iterator iterator2 = this.g.values().iterator();
            while (iterator2.hasNext()) {
                this.a((b)iterator2.next(), bl, h2);
            }
            Iterator iterator3 = this.g.values().iterator();
            while (iterator3.hasNext()) {
                this.a((b)iterator3.next());
            }
            h2.a();
            com.apm.insight.runtime.b.a();
            this.f();
        }
    }

    private void f() {
        this.h = true;
        this.g = null;
        NativeImpl.i();
    }

    private void g() {
        if (this.h) {
            return;
        }
        if (p.b((Context)this.c) && (System.currentTimeMillis() - i.j() > 5000L || !i.i().isApmExists() || Npth.hasCrash())) {
            this.e();
            return;
        }
        com.apm.insight.runtime.p.b().a(this.i, 5000L);
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean h() {
        if (this.e == -1) {
            this.e = com.apm.insight.runtime.a.b() && com.apm.insight.runtime.a.g() ? 1 : 0;
        }
        int n2 = this.e;
        boolean bl = false;
        if (n2 != 1) return bl;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i() {
        File[] arrfile = o.i((Context)this.c).listFiles();
        if (arrfile == null) {
            return;
        }
        for (int i2 = 0; i2 < arrfile.length && i2 < 5; ++i2) {
            File file = arrfile[i2];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a().a(file.getAbsolutePath());
                continue;
            }
            try {
                com.apm.insight.entity.e e2 = com.apm.insight.l.i.e((String)file.getAbsolutePath());
                if (e2 != null) {
                    if (e2.b() != null) {
                        e2.b().put("upload_scene", (Object)"launch_scan");
                    }
                    if (!e.a((String)e.d(), (String)e2.e(), (String)e2.d(), (String)e2.f(), (List)e2.g())) continue;
                    com.apm.insight.l.i.a((File)file);
                    com.apm.insight.l.i.a((String)e2.c());
                    continue;
                }
                com.apm.insight.l.i.a((File)file);
                continue;
            }
            catch (Throwable throwable) {
                com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            }
        }
    }

    public void a(boolean bl) {
        if (Npth.isStopUpload()) {
            return;
        }
        if (bl) {
            this.d();
            this.i();
            com.apm.insight.c.a.a();
        }
    }

    /*
     * Exception decompiling
     */
    public void b() {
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

    public boolean c() {
        return this.h;
    }

    static class a {
        File a;
        long b = -1L;
        long c = -1L;
        CrashType d;
        String e;

        a(File file, long l2, CrashType crashType) {
            this.a = file;
            this.b = l2;
            this.d = crashType;
            this.e = file.getName();
        }

        a(File file, CrashType crashType) {
            this.a = file;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    static class b {
        String a;
        List<a> b = new ArrayList();
        List<a> c = new ArrayList();
        a d;
        a e;
        boolean f = false;
        int g = 0;

        b(String string2) {
            this.a = string2;
        }
    }

}

