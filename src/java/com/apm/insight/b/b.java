/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  com.apm.insight.b
 *  com.apm.insight.b.c
 *  com.apm.insight.c
 *  com.apm.insight.entity.b
 *  com.apm.insight.entity.b$a
 *  com.apm.insight.i
 *  com.apm.insight.l.a
 *  com.apm.insight.l.i
 *  com.apm.insight.l.l
 *  com.apm.insight.runtime.o
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.b;

import android.content.Context;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.c;
import com.apm.insight.entity.b;
import com.apm.insight.i;
import com.apm.insight.k.d;
import com.apm.insight.l.l;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a;
import com.apm.insight.runtime.o;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    static volatile boolean a = true;
    private static volatile boolean f;
    private long A = 0L;
    private final Runnable B = new Runnable(){

        public void run() {
            try {
                b.this.a(200, 25);
                return;
            }
            catch (Throwable throwable) {
                c.a().a("NPTH_CATCH", throwable);
                return;
            }
        }
    };
    private int C = 0;
    private List<Pattern> D = null;
    private File E = null;
    Pattern b = null;
    private com.apm.insight.b.c c;
    private final Context d;
    private volatile boolean e;
    private long g = -1L;
    private File h = null;
    private boolean i = true;
    private JSONObject j;
    private JSONObject k;
    private String l = "unknown";
    private String m = "unknown";
    private String n = "unknown";
    private String o = "npth_inner_default";
    private JSONArray p;
    private JSONObject q;
    private int r = 0;
    private long s = -1L;
    private JSONArray t;
    private JSONArray u;
    private JSONObject v;
    private boolean w;
    private final Object x = new Object();
    private volatile boolean y;
    private long z = -1L;

    public b(Context context) {
        this.d = context;
    }

    private static String a(float f2) {
        if (f2 <= 0.0f) {
            return "0%";
        }
        if (f2 <= 0.1f) {
            return "0% - 10%";
        }
        if (f2 <= 0.3f) {
            return "10% - 30%";
        }
        if (f2 <= 0.6f) {
            return "30% - 60%";
        }
        if (f2 <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }

    private static String a(float f2, float f3) {
        if (f3 > 0.0f) {
            return b.a(f2 / f3);
        }
        if (f2 > 0.0f) {
            return "100%";
        }
        return "0%";
    }

    private JSONObject a(String string, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = l.a((int)256, (int)128, (JSONArray)jSONArray);
        if (jSONArray2.length() != jSONArray.length()) {
            this.r = 1 + this.r;
        }
        try {
            jSONObject.put("thread_name", (Object)string);
            jSONObject.put("thread_stack", (Object)jSONArray2);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    /*
     * Exception decompiling
     */
    private void a(String var1, JSONObject var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl598 : NEW : trying to set 1 previously set to 0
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static void a(HashMap<String, Float> var0, JSONObject var1_1, String var2_2) {
        var3_3 = new StringBuilder();
        var3_3.append("npth_anr_");
        var3_3.append(var2_2);
        var6_4 = var3_3.toString();
        if (!var0.isEmpty()) {
            var13_8 = var0.entrySet().iterator();
            var14_9 = 0.0f;
            var15_10 = 0.0f;
            var16_11 = 0.0f;
            var17_12 = 0.0f;
            var18_13 = 0.0f;
        } else {
            var7_5 = new StringBuilder();
            var7_5.append(var6_4);
            var7_5.append("_total");
            var10_6 = var7_5.toString();
            var11_7 = "not found";
lbl18: // 2 sources:
            do {
                var1_1.put(var10_6, (Object)var11_7);
                return;
                break;
            } while (true);
        }
        while (var13_8.hasNext()) {
            var31_15 = (Map.Entry)var13_8.next();
            var32_14 = (String)var31_15.getKey();
            if (var32_14.endsWith("user")) {
                var14_9 += ((Float)var31_15.getValue()).floatValue();
                continue;
            }
            if (var32_14.endsWith("kernel")) {
                var15_10 += ((Float)var31_15.getValue()).floatValue();
                continue;
            }
            if (var32_14.endsWith("iowait")) {
                var16_11 += ((Float)var31_15.getValue()).floatValue();
                continue;
            }
            if (var32_14.endsWith("irq")) {
                var17_12 += ((Float)var31_15.getValue()).floatValue();
                continue;
            }
            if (!var32_14.endsWith("softirq")) continue;
            var18_13 += ((Float)var31_15.getValue()).floatValue();
        }
        var19_16 = var18_13 + (var17_12 + (var16_11 + (var14_9 + var15_10)));
        var20_17 = new StringBuilder();
        var20_17.append(var6_4);
        var20_17.append("_total");
        var1_1.put(var20_17.toString(), (Object)b.b(var19_16));
        var24_18 = new StringBuilder();
        var24_18.append(var6_4);
        var24_18.append("_kernel_user_ratio");
        var1_1.put(var24_18.toString(), (Object)b.a(var15_10, var19_16));
        var28_19 = new StringBuilder();
        var28_19.append(var6_4);
        var28_19.append("_iowait_user_ratio");
        var10_6 = var28_19.toString();
        var11_7 = b.a(var16_11, var19_16);
        ** while (true)
    }

    /*
     * Exception decompiling
     */
    private void a(JSONArray var1) {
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

    private boolean a(long l2) {
        if (this.y) {
            this.y = false;
            this.b(l2);
        }
        return false;
    }

    private boolean a(String string) {
        if (this.D == null) {
            JSONArray jSONArray = a.c();
            if (jSONArray != null) {
                this.D = new LinkedList();
                this.o = jSONArray.optString(0);
                for (int i2 = 1; i2 < jSONArray.length(); ++i2) {
                    try {
                        this.D.add((Object)Pattern.compile((String)jSONArray.optString(i2)));
                        continue;
                    }
                    catch (Throwable throwable) {}
                }
            }
            if (this.D == null) {
                LinkedList linkedList;
                this.D = linkedList = new LinkedList();
                linkedList.add((Object)Pattern.compile((String)"^main$"));
                this.D.add((Object)Pattern.compile((String)"^default_npth_thread$"));
                this.D.add((Object)Pattern.compile((String)"^RenderThread$"));
                this.D.add((Object)Pattern.compile((String)"^Jit thread pool worker thread.*$"));
            }
        }
        Iterator iterator = this.D.iterator();
        while (iterator.hasNext()) {
            if (!((Pattern)iterator.next()).matcher((CharSequence)string).matches()) continue;
            return true;
        }
        return false;
    }

    private static String b(float f2) {
        return b.a(f2 / 100.0f);
    }

    /*
     * Exception decompiling
     */
    private void b(long var1) {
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

    private static void b(String string, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : o.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b)iCrashCallback).a(CrashType.ANR, string, null, jSONArray);
                    continue;
                }
                iCrashCallback.onCrash(CrashType.ANR, string, null);
            }
            catch (Throwable throwable) {
                c.a().a("NPTH_CATCH", throwable);
            }
        }
    }

    private int[] b(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            String[] arrstring;
            String string = jSONArray.optString(i2);
            int n2 = string != null && !string.isEmpty() ? string.indexOf("utm=") : -1;
            if (n2 <= 0) continue;
            if (this.b == null) {
                this.b = Pattern.compile((String)"[^0-9]+");
            }
            if ((arrstring = this.b.split((CharSequence)string.substring(n2))) == null || arrstring.length < 2) break;
            try {
                int n3 = Integer.decode((String)arrstring[1]);
                int n4 = Integer.decode((String)arrstring[2]);
                int[] arrn = new int[]{n3, n4, n3 + n4};
                return arrn;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Err stack line: ");
                stringBuilder.append(string);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return null;
    }

    private String c(long l2) {
        long l3 = l2 - i.j();
        if (l3 < 30000L) {
            return "0 - 30s";
        }
        if (l3 < 60000L) {
            return "30s - 1min";
        }
        if (l3 < 120000L) {
            return "1min - 2min";
        }
        if (l3 < 300000L) {
            return "2min - 5min";
        }
        if (l3 < 600000L) {
            return "5min - 10min";
        }
        if (l3 < 1800000L) {
            return "10min - 30min";
        }
        if (l3 < 3600000L) {
            return "30min - 1h";
        }
        return "1h - ";
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = l.a((int)256, (int)128, (JSONArray)jSONArray);
        if (jSONArray2.length() != jSONArray.length()) {
            this.r = 1 + this.r;
        }
        jSONObject.put("thread_number", 1);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        do {
            if (n2 >= jSONArray2.length()) break;
            stringBuilder.append(jSONArray2.getString(n2));
            stringBuilder.append('\n');
            ++n2;
        } while (true);
        try {
            jSONObject.put("mainStackFromTrace", (Object)stringBuilder.toString());
            return jSONObject;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    private boolean g() {
        boolean bl = true ^ com.apm.insight.l.a.a((Context)this.d);
        if (bl && com.apm.insight.runtime.a.b.d().e() <= 2000L) {
            bl = false;
        }
        return bl;
    }

    private File h() {
        if (this.E == null) {
            File file = this.d.getFilesDir();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("has_anr_signal_");
            stringBuilder.append(com.apm.insight.l.a.c((Context)this.d).replaceAll(":", "_"));
            this.E = new File(file, stringBuilder.toString());
        }
        return this.E;
    }

    private boolean i() {
        return a.i();
    }

    public void a() {
        if (this.e) {
            return;
        }
        this.c = new com.apm.insight.b.c(this);
        this.g = i.j();
        this.e = true;
    }

    /*
     * Exception decompiling
     */
    boolean a(int var1, int var2) {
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
        if (!this.e) {
            return;
        }
        this.e = false;
        com.apm.insight.b.c c2 = this.c;
        if (c2 != null) {
            c2.b();
        }
        this.c = null;
    }

    public void c() {
        com.apm.insight.b.c c2 = this.c;
        if (c2 != null) {
            c2.a();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Object object;
        if (f) {
            return;
        }
        Object object2 = object = this.x;
        synchronized (object2) {
            if (f) {
                return;
            }
        }
        this.B.run();
    }

    public void e() {
        if (NativeImpl.g()) {
            try {
                com.apm.insight.l.i.a((File)this.h(), (String)String.valueOf((int)(1 + this.C)), (boolean)false);
            }
            catch (Throwable throwable) {
                c.a().a("NPTH_CATCH", throwable);
            }
        }
        this.z = SystemClock.uptimeMillis();
        this.y = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f() {
        File file = this.h();
        try {
            int n2;
            this.C = n2 = Integer.decode((String)com.apm.insight.l.i.c((String)file.getAbsolutePath())).intValue();
            if (n2 >= 2) {
                NativeImpl.a(false);
                return;
            }
            NativeImpl.a(true);
            return;
        }
        catch (Throwable throwable) {
            com.apm.insight.l.i.a((File)file);
            return;
        }
        catch (IOException iOException) {
            NativeImpl.a(true);
            return;
        }
    }

}

