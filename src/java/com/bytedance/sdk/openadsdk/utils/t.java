/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.g
 *  com.bytedance.sdk.component.g.h
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.g;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

public class t {
    public static boolean a = false;
    public static boolean b = false;
    private static final CharSequence c = "amigo";
    private static final CharSequence d = "funtouch";
    private static String e;
    private static int f = Integer.MAX_VALUE;
    private static final ConcurrentHashMap<String, String> g;

    static {
        g = new ConcurrentHashMap();
    }

    public static String a() {
        String string;
        if (!TextUtils.isEmpty((CharSequence)e)) {
            return e;
        }
        e = string = h.a("sdk_local_rom_info", 604800000L);
        if (TextUtils.isEmpty((CharSequence)string)) {
            String string2;
            e = string2 = t.v();
            h.a("sdk_local_rom_info", string2);
        }
        return e;
    }

    public static boolean a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = t.n();
        }
        return !TextUtils.isEmpty((CharSequence)string) && string.toLowerCase().startsWith("emotionui") || t.t();
    }

    public static boolean b() {
        return Build.DISPLAY.contains((CharSequence)"Flyme") || Build.USER.equals((Object)"flyme");
        {
        }
    }

    public static String c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(t.d("ro.build.uiversion"));
        stringBuilder.append("_");
        stringBuilder.append(Build.DISPLAY);
        return stringBuilder.toString();
    }

    /*
     * Exception decompiling
     */
    private static String c(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl113.1 : ALOAD_3 : trying to set 1 previously set to 0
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
    private static String d(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl52.1 : LDC : trying to set 1 previously set to 0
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

    public static boolean d() {
        boolean bl;
        block5 : {
            block4 : {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(Build.MANUFACTURER);
                stringBuilder.append(Build.BRAND);
                String string = stringBuilder.toString();
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return false;
                }
                String string2 = string.toLowerCase();
                if (string2.contains((CharSequence)"360")) break block4;
                boolean bl2 = string2.contains((CharSequence)"qiku");
                bl = false;
                if (!bl2) break block5;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    public static boolean e() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12.1 : ICONST_1 : trying to set 1 previously set to 0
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

    public static String f() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(t.d("ro.vivo.os.build.display.id"));
        stringBuilder.append("_");
        stringBuilder.append(t.d("ro.vivo.product.version"));
        return stringBuilder.toString();
    }

    public static boolean g() {
        String string = t.d("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty((CharSequence)string) && string.toLowerCase().contains(d);
    }

    public static boolean h() {
        return !TextUtils.isEmpty((CharSequence)Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(c);
    }

    public static String i() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.DISPLAY);
        stringBuilder.append("_");
        stringBuilder.append(t.d("ro.gn.sv.version"));
        return stringBuilder.toString();
    }

    public static String j() {
        if (t.k()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("eui_");
            stringBuilder.append(t.d("ro.letv.release.version"));
            stringBuilder.append("_");
            stringBuilder.append(Build.DISPLAY);
            return stringBuilder.toString();
        }
        return "";
    }

    public static boolean k() {
        return true ^ TextUtils.isEmpty((CharSequence)t.d("ro.letv.release.version"));
    }

    public static String l() {
        if (t.e()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("miui_");
            stringBuilder.append(t.d("ro.miui.ui.version.name"));
            stringBuilder.append("_");
            stringBuilder.append(Build.VERSION.INCREMENTAL);
            return stringBuilder.toString();
        }
        return "";
    }

    public static String m() {
        String string = t.n();
        if (string != null && string.toLowerCase().contains((CharSequence)"emotionui")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_");
            stringBuilder.append(Build.DISPLAY);
            return stringBuilder.toString();
        }
        return "";
    }

    public static String n() {
        return t.d("ro.build.version.emui");
    }

    public static boolean o() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
        {
        }
    }

    /*
     * Exception decompiling
     */
    public static String p() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23.1 : GETSTATIC : trying to set 0 previously set to 1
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

    public static String q() {
        String string = Build.DISPLAY;
        if (string != null && string.toLowerCase().contains((CharSequence)"flyme")) {
            return string;
        }
        return "";
    }

    public static boolean r() {
        if (f == Integer.MAX_VALUE) {
            String string = Build.MANUFACTURER;
            String string2 = ac.g("kllk");
            f = !TextUtils.isEmpty((CharSequence)string) && string.toLowerCase().contains((CharSequence)string2) ? 1 : 0;
        }
        int n2 = f;
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public static String s() {
        if (t.r()) {
            String string = ac.g("ro.build.version.kllkrom");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("coloros_");
            stringBuilder.append(t.d(string));
            stringBuilder.append("_");
            stringBuilder.append(Build.DISPLAY);
            return stringBuilder.toString();
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    public static boolean t() {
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

    private static String v() {
        if (t.o()) {
            return t.p();
        }
        if (t.e()) {
            return t.l();
        }
        if (t.b()) {
            return t.q();
        }
        if (t.r()) {
            return t.s();
        }
        String string = t.m();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        if (t.g()) {
            return t.f();
        }
        if (t.h()) {
            return t.i();
        }
        if (t.d()) {
            return t.c();
        }
        String string2 = t.j();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        return Build.DISPLAY;
    }

    public static class a
    implements Callable<String> {
        private final String a;

        public a(String string) {
            this.a = string;
        }

        public String a() throws Exception {
            String string = (String)g.get((Object)this.a);
            if (string != null) {
                return string;
            }
            long l2 = System.currentTimeMillis();
            String string2 = t.c(this.a);
            long l3 = System.currentTimeMillis() - l2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("property:");
            stringBuilder.append(string2);
            stringBuilder.append(", use time :");
            stringBuilder.append(l3);
            l.b("RomUtils", stringBuilder.toString());
            if (string2 != null) {
                g.put((Object)this.a, (Object)string2);
            }
            return string2;
        }

        public /* synthetic */ Object call() throws Exception {
            return this.a();
        }
    }

}

