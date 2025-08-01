/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.n
 *  com.bytedance.sdk.component.f.c.a
 *  com.bytedance.sdk.component.f.c.b
 *  com.bytedance.sdk.component.f.c.c
 *  com.bytedance.sdk.component.f.c.d
 *  com.bytedance.sdk.component.f.c.g
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.URL
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Random
 */
package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.f.c.a;
import com.bytedance.sdk.component.f.c.b;
import com.bytedance.sdk.component.f.c.c;
import com.bytedance.sdk.component.f.c.d;
import com.bytedance.sdk.component.f.c.g;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class e {
    Handler a = new Handler(Looper.getMainLooper()){

        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            boolean bl = message.arg1 != 0;
            e.this.b(bl);
        }
    };
    private long b = 0L;
    private a c;
    private boolean d;
    private b e;
    private boolean f = false;
    private Context g;
    private d h;
    private int i = 0;
    private long j = 19700101000L;
    private int k = 0;
    private HashMap<String, Integer> l = new HashMap();
    private HashMap<String, Integer> m = new HashMap();
    private int n = 0;
    private HashMap<String, Integer> o = new HashMap();
    private HashMap<String, Integer> p = new HashMap();
    private boolean q = true;
    private Map<String, Integer> r = new HashMap();
    private int s;

    private e() {
    }

    public e(int n2) {
        this.s = n2;
    }

    /*
     * Exception decompiling
     */
    private String a(l var1) {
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
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(n n2, String string) {
        StringBuilder stringBuilder;
        String string2;
        if (n2 == null) {
            return;
        }
        if (!this.q) {
            return;
        }
        String string3 = n2.a("tnc-cmd", null);
        if (TextUtils.isEmpty((CharSequence)string3)) {
            stringBuilder = new StringBuilder();
            string2 = "handleTncProbe, no probeProto, ";
        } else {
            String[] arrstring = string3.split("@");
            if (arrstring != null && arrstring.length == 2) {
                int n3;
                long l2;
                long l3;
                block12 : {
                    void var11_12;
                    block13 : {
                        l3 = 0L;
                        n3 = Integer.parseInt((String)arrstring[0]);
                        try {
                            l2 = Long.parseLong((String)arrstring[1]);
                            break block12;
                        }
                        catch (Throwable throwable) {
                            break block13;
                        }
                        catch (Throwable throwable) {
                            n3 = 0;
                        }
                    }
                    var11_12.printStackTrace();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("handleTncProbe, probeProto except, ");
                    stringBuilder2.append(string);
                    com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder2.toString());
                    l2 = l3;
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("handleTncProbe, local: ");
                stringBuilder3.append(this.i);
                stringBuilder3.append("@");
                stringBuilder3.append(this.j);
                stringBuilder3.append(" svr: ");
                stringBuilder3.append(n3);
                stringBuilder3.append("@");
                stringBuilder3.append(l2);
                stringBuilder3.append(" ");
                stringBuilder3.append(string);
                com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder3.toString());
                if (l2 <= this.j) {
                    return;
                }
                this.i = n3;
                this.j = l2;
                this.g.getSharedPreferences(this.a(), 0).edit().putInt("tnc_probe_cmd", n3).putLong("tnc_probe_version", l2).apply();
                if (this.i != 10000) return;
                c c2 = this.f();
                if (c2 == null) {
                    return;
                }
                Random random = new Random(System.currentTimeMillis());
                if (c2.l > 0) {
                    l3 = 1000L * (long)random.nextInt(c2.l);
                }
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("handleTncProbe, updateConfig delay: ");
                stringBuilder4.append(l3);
                stringBuilder4.append(" ");
                stringBuilder4.append(string);
                com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder4.toString());
                this.a(true, l3);
                return;
            }
            stringBuilder = new StringBuilder();
            string2 = "handleTncProbe, probeProto err, ";
        }
        stringBuilder.append(string2);
        stringBuilder.append(string);
        com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder.toString());
    }

    private void a(boolean bl, long l2) {
        if (this.a.hasMessages(10000)) {
            return;
        }
        Message message = this.a.obtainMessage();
        message.what = 10000;
        message.arg1 = bl ? 1 : 0;
        if (l2 > 0L) {
            this.a.sendMessageDelayed(message, l2);
            return;
        }
        this.a.sendMessage(message);
    }

    private boolean a(int n2) {
        return n2 >= 200 && n2 < 400;
    }

    private void b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        Map<String, String> map = this.g();
        if (map != null) {
            if (!map.containsValue((Object)string)) {
                return;
            }
            if (this.r.get((Object)string) == null) {
                this.r.put((Object)string, (Object)1);
                return;
            }
            int n2 = (Integer)this.r.get((Object)string);
            this.r.put((Object)string, (Object)(n2 + 1));
        }
    }

    private void b(boolean bl) {
        c c2 = this.f();
        if (c2 == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("doUpdateRemote, ");
        stringBuilder.append(bl);
        com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder.toString());
        long l2 = SystemClock.elapsedRealtime();
        if (!bl && this.b + 1000L * (long)c2.k > l2) {
            com.bytedance.sdk.component.f.d.b.b("TNCManager", "doUpdateRemote, time limit");
            return;
        }
        this.b = l2;
        g.a().a(this.s, this.g).c();
    }

    private boolean b(int n2) {
        if (n2 >= 100) {
            if (n2 >= 1000) {
                return true;
            }
            c c2 = this.f();
            if (c2 != null && !TextUtils.isEmpty((CharSequence)c2.m)) {
                String string = c2.m;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(n2);
                if (string.contains((CharSequence)stringBuilder.toString())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private void c(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        if (!this.r.containsKey((Object)string)) {
            return;
        }
        this.r.put((Object)string, (Object)0);
    }

    private boolean d(String string) {
        Map<String, String> map = this.g();
        if (map == null) {
            return false;
        }
        String string2 = (String)map.get((Object)string);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (this.r.get((Object)string2) == null) {
                return false;
            }
            if ((Integer)this.r.get((Object)string2) >= 3) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("handleHostMapping, TNC host faild num over limit: ");
                stringBuilder.append(string);
                com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder.toString());
                return true;
            }
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public static String e1699434667871dc(String var0) {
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

    private void i() {
        SharedPreferences sharedPreferences = this.g.getSharedPreferences(this.a(), 0);
        this.i = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.j = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    private void j() {
        com.bytedance.sdk.component.f.d.b.b("TNCManager", "resetTNCControlState");
        this.k = 0;
        this.l.clear();
        this.m.clear();
        this.n = 0;
        this.o.clear();
        this.p.clear();
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ttnet_tnc_config");
        stringBuilder.append(this.s);
        return stringBuilder.toString();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public String a(String var1_1) {
        block13 : {
            block11 : {
                block12 : {
                    if (TextUtils.isEmpty((CharSequence)var1_1) != false) return var1_1;
                    if (var1_1.contains((CharSequence)"/network/get_network") != false) return var1_1;
                    if (var1_1.contains((CharSequence)"/get_domains/v4") != false) return var1_1;
                    if (var1_1.contains((CharSequence)"/ies/speed")) {
                        return var1_1;
                    }
                    var2_2 = null;
                    var3_3 = new URL(var1_1);
                    var5_4 = var3_3.getProtocol();
                    try {
                        var2_2 = var3_3.getHost();
                        break block11;
                    }
                    catch (Throwable var4_5) {
                        break block12;
                    }
                    catch (Throwable var4_6) {
                        var5_4 = null;
                    }
                }
                var4_7.printStackTrace();
            }
            if (TextUtils.isEmpty((CharSequence)var5_4) != false) return var1_1;
            if (!"http".equals((Object)var5_4)) {
                if ("https".equals((Object)var5_4) == false) return var1_1;
            }
            if (TextUtils.isEmpty((CharSequence)var2_2)) {
                return var1_1;
            }
            if (!this.d(var2_2)) break block13;
            var6_8 = new StringBuilder();
            var7_9 = "handleHostMapping, TNC host faild num over limit: ";
            ** GOTO lbl58
        }
        var11_11 = this.g();
        if (var11_11 != null && var11_11.containsKey((Object)var2_2)) {
            var12_12 = (String)var11_11.get((Object)var2_2);
            if (TextUtils.isEmpty((CharSequence)var12_12)) {
                return var1_1;
            }
            var13_13 = new StringBuilder();
            var13_13.append("handleHostMapping, match, origin: ");
            var13_13.append(var1_1);
            com.bytedance.sdk.component.f.d.b.b("TNCManager", var13_13.toString());
            var16_14 = new StringBuilder();
            var16_14.append(var5_4);
            var16_14.append("://");
            var16_14.append(var2_2);
            var20_15 = var16_14.toString();
            var21_16 = new StringBuilder();
            var21_16.append(var5_4);
            var21_16.append("://");
            var21_16.append(var12_12);
            var25_17 = var21_16.toString();
            if (var1_1.startsWith(var20_15)) {
                var1_1 = var1_1.replaceFirst(var20_15, var25_17);
            }
            var26_18 = new StringBuilder();
            var26_18.append("handleHostMapping, target: ");
            var26_18.append(var1_1);
            var10_10 = var26_18.toString();
        } else {
            var6_8 = new StringBuilder();
            var7_9 = "handleHostMapping, nomatch: ";
lbl58: // 2 sources:
            var6_8.append(var7_9);
            var6_8.append(var2_2);
            var10_10 = var6_8.toString();
        }
        com.bytedance.sdk.component.f.d.b.b("TNCManager", var10_10);
        return var1_1;
    }

    public void a(Context context, boolean bl) {
        e e2 = this;
        synchronized (e2) {
            if (!this.f) {
                this.g = context;
                this.q = bl;
                this.h = new d(context, bl, this.s);
                if (bl) {
                    this.i();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("initTnc, isMainProc: ");
                stringBuilder.append(bl);
                stringBuilder.append(" probeCmd: ");
                stringBuilder.append(this.i);
                stringBuilder.append(" probeVersion: ");
                stringBuilder.append(this.j);
                com.bytedance.sdk.component.f.d.b.b("TNCManager", stringBuilder.toString());
                this.c = g.a().a(this.s, this.g);
                this.f = true;
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public void a(l var1, n var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : ALOAD : trying to set 1 previously set to 0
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
    public void a(l var1, Exception var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37.1 : ALOAD : trying to set 1 previously set to 0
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

    public void a(b b2) {
        this.e = b2;
    }

    public void a(boolean bl) {
        this.d = bl;
    }

    public a b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public b d() {
        return this.e;
    }

    public void e() {
        this.r.clear();
    }

    public c f() {
        d d2 = this.h;
        if (d2 != null) {
            return d2.c();
        }
        return null;
    }

    public Map<String, String> g() {
        c c2 = this.f();
        if (c2 != null) {
            return c2.d;
        }
        return null;
    }

    public d h() {
        return this.h;
    }

}

