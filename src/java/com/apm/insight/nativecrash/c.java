/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Environment
 *  com.apm.insight.ICrashFilter
 *  com.apm.insight.c
 *  com.apm.insight.entity.a
 *  com.apm.insight.i
 *  com.apm.insight.l.i
 *  com.apm.insight.l.k
 *  com.apm.insight.l.o
 *  com.apm.insight.l.s
 *  com.apm.insight.l.v
 *  com.apm.insight.l.w
 *  java.io.BufferedReader
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileReader
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Environment;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.Header;
import com.apm.insight.i;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.apm.insight.l.s;
import com.apm.insight.l.v;
import com.apm.insight.l.w;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.q;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class c {
    private static Boolean d;
    private final Context a;
    private JSONObject b = null;
    private b c;

    public c(Context context) {
        this.a = context;
    }

    private String a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            if (string.length() < 16) {
                stringBuilder.append(string);
            } else {
                stringBuilder.append(string.charAt(6));
                stringBuilder.append(string.charAt(7));
                stringBuilder.append(string.charAt(4));
                stringBuilder.append(string.charAt(5));
                stringBuilder.append(string.charAt(2));
                stringBuilder.append(string.charAt(3));
                stringBuilder.append(string.charAt(0));
                stringBuilder.append(string.charAt(1));
                stringBuilder.append(string.charAt(10));
                stringBuilder.append(string.charAt(11));
                stringBuilder.append(string.charAt(8));
                stringBuilder.append(string.charAt(9));
                stringBuilder.append(string.charAt(14));
                stringBuilder.append(string.charAt(15));
                stringBuilder.append(string.charAt(12));
                stringBuilder.append(string.charAt(13));
                if (string.length() >= 32) {
                    stringBuilder.append((CharSequence)string, 16, 32);
                    stringBuilder.append('0');
                }
            }
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
        }
        return stringBuilder.toString().toUpperCase();
    }

    private void a(com.apm.insight.entity.a a2) {
        a2.a(this.n());
        a2.a("is_native_crash", (Object)1);
        a2.a("repack_time", (Object)System.currentTimeMillis());
        a2.a("crash_uuid", (Object)this.c.b().getName());
        a2.a("jiffy", (Object)q.a.a());
    }

    private void a(Map<String, String> map) {
        boolean bl = o.i((File)this.c.b()).exists();
        String string = "true";
        String string2 = bl ? string : "false";
        map.put((Object)"has_fds_file", (Object)string2);
        File file = o.h((File)this.c.b());
        String string3 = file.exists() && file.length() > 128L ? string : "false";
        map.put((Object)"has_logcat_file", (Object)string3);
        String string4 = o.d((File)this.c.b()).exists() ? string : "false";
        map.put((Object)"has_maps_file", (Object)string4);
        String string5 = o.b((File)this.c.b()).exists() ? string : "false";
        map.put((Object)"has_tombstone_file", (Object)string5);
        String string6 = o.k((File)this.c.b()).exists() ? string : "false";
        map.put((Object)"has_meminfo_file", (Object)string6);
        if (!o.j((File)this.c.b()).exists()) {
            string = "false";
        }
        map.put((Object)"has_threads_file", (Object)string);
    }

    /*
     * Exception decompiling
     */
    private void b(com.apm.insight.entity.a var1) {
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

    private void c(com.apm.insight.entity.a a2) {
        Map<String, String> map = this.c.b.b();
        if (map.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (String string : map.keySet()) {
            String string2 = this.a((String)map.get((Object)string));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lib_name", (Object)string);
                jSONObject.put("lib_uuid", (Object)string2);
                jSONArray.put((Object)jSONObject);
            }
            catch (JSONException jSONException) {
                com.apm.insight.c.a().a("NPTH_CATCH", (Throwable)jSONException);
            }
        }
        a2.a("crash_lib_uuid", (Object)jSONArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(com.apm.insight.entity.a a2) {
        File file = o.e((File)this.c.b());
        if (!file.exists() && this.b == null) {
            a2.b(w.a((Context)i.g()));
            a2.a("has_callback", "false");
            return;
        }
        try {
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                jSONObject = new JSONObject(com.apm.insight.l.i.c((String)file.getAbsolutePath()));
            }
            a2.c(jSONObject);
            a2.a("has_callback", "true");
            if (a2.h().opt("storage") == null) {
                a2.b(w.a((Context)i.g()));
            }
            s.a((com.apm.insight.entity.a)a2, (Header)a2.i(), (CrashType)CrashType.NATIVE);
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
        }
        JSONObject jSONObject = a2.h();
        long l2 = -1L;
        long l3 = jSONObject.optLong("crash_time", l2);
        long l4 = a2.h().optLong("java_end", l2);
        if (l4 != l2 && l3 != l2) {
            l2 = l4 - l3;
        }
        try {
            a2.b("total_cost", String.valueOf((long)l2));
            a2.a("total_cost", String.valueOf((long)(l2 / 1000L)));
            return;
        }
        catch (Throwable throwable) {}
    }

    private void e(com.apm.insight.entity.a a2) {
        String string;
        block9 : {
            File file = o.g((File)this.c.b());
            if (file.exists()) {
                try {
                    string = v.a((String)file.getAbsolutePath());
                    break block9;
                }
                catch (Throwable throwable) {
                    com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                }
            }
            string = "";
        }
        File file = o.o((File)this.c.b());
        if (file.exists()) {
            String string2 = a.b(file);
            if (!string.isEmpty()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("\n");
                stringBuilder.append(string2);
                string = stringBuilder.toString();
            } else {
                string = string2;
            }
        }
        try {
            if (!string.isEmpty()) {
                a2.a("java_data", (Object)string);
                return;
            }
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
        }
    }

    private void f(com.apm.insight.entity.a a2) {
        File file = o.a((File)this.c.b());
        if (!file.exists()) {
            return;
        }
        try {
            a2.a("native_log", (Object)com.apm.insight.l.i.b((String)com.apm.insight.l.i.a((String)file.getAbsolutePath(), (String)"\n"), (String)"\n"));
            return;
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private void g(com.apm.insight.entity.a var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl102 : ALOAD_1 : trying to set 1 previously set to 0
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

    private void h(com.apm.insight.entity.a a2) {
        Map<String, String> map = this.a();
        if (map != null) {
            String string;
            String string2;
            String string3;
            String string4;
            if (a2 == null) {
                return;
            }
            String string5 = (String)map.get((Object)"process_name");
            if (string5 != null) {
                a2.a("process_name", (Object)string5);
            }
            if ((string3 = (String)map.get((Object)"start_time")) != null) {
                try {
                    a2.a(Long.decode((String)string3).longValue());
                }
                catch (Throwable throwable) {
                    com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                }
            }
            if ((string4 = (String)map.get((Object)"pid")) != null) {
                try {
                    a2.a("pid", (Object)Long.decode((String)string4));
                }
                catch (Throwable throwable) {
                    com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                }
            }
            if ((string2 = (String)map.get((Object)"crash_thread_name")) != null) {
                a2.a("crash_thread_name", (Object)string2);
            }
            if ((string = (String)map.get((Object)"crash_time")) != null) {
                try {
                    a2.a("crash_time", (Object)Long.decode((String)string));
                }
                catch (Throwable throwable) {
                    com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                }
            }
            a2.a("data", (Object)this.b());
        }
    }

    public static long i() {
        if (NativeImpl.e()) {
            return Long.MAX_VALUE;
        }
        if (Header.a()) {
            return 3891200L;
        }
        return 2867200L;
    }

    public static boolean m() {
        Boolean bl;
        Boolean bl2 = d;
        if (bl2 != null) {
            return bl2;
        }
        String[] arrstring = new String[]{"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i2 = 0; i2 < 11; ++i2) {
            String string = arrstring[i2];
            try {
                Boolean bl3;
                if (!new File(string).exists()) continue;
                d = bl3 = Boolean.valueOf((boolean)true);
                boolean bl4 = bl3;
                return bl4;
            }
            catch (Throwable throwable) {
                com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            }
        }
        d = bl = Boolean.valueOf((boolean)false);
        return bl;
    }

    private Header n() {
        Header header = new Header(this.a);
        JSONObject jSONObject = com.apm.insight.runtime.s.a().a(this.c.a());
        if (jSONObject != null) {
            header.a(jSONObject);
            header.d();
            header.e();
        }
        Header.b(header);
        return header;
    }

    private int o() {
        return new c().a();
    }

    private int p() {
        return new f().a();
    }

    private int q() {
        return new d().a();
    }

    public Map<String, String> a() {
        b b2 = this.c;
        if (b2 != null) {
            return b2.c.c();
        }
        return null;
    }

    public void a(File file) {
        this.c = new b(file);
    }

    public String b() {
        b b2 = this.c;
        if (b2 != null) {
            String string = b2.b.c();
            if (string == null || string.isEmpty()) {
                string = this.c.c.b();
            }
            return string;
        }
        return null;
    }

    public boolean c() {
        b b2 = this.c;
        if (b2 != null) {
            return b2.c();
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public JSONObject d() {
        File file = o.f((File)this.c.b());
        if (!file.exists()) {
            return null;
        }
        String string = com.apm.insight.l.i.c((String)file.getAbsolutePath());
        if (string == null) return null;
        try {
            if (string.isEmpty()) return null;
            return new JSONObject(string);
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public void e() {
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

    public boolean f() {
        ICrashFilter iCrashFilter = i.b().b();
        if (iCrashFilter != null) {
            try {
                boolean bl = iCrashFilter.onNativeCrashFilter(this.b(), "");
                if (!bl) {
                    return false;
                }
            }
            catch (Throwable throwable) {
                com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            }
        }
        return true;
    }

    public boolean g() {
        File file = o.f((File)this.c.b());
        return com.apm.insight.e.a.a().a(file.getAbsolutePath());
    }

    public void h() {
        com.apm.insight.e.a.a a2 = com.apm.insight.e.a.a.a(o.f((File)this.c.b()).getAbsolutePath());
        com.apm.insight.e.a.a().a(a2);
    }

    public JSONObject j() {
        try {
            com.apm.insight.entity.a a2 = new com.apm.insight.entity.a();
            this.a(a2);
            this.h(a2);
            this.c(a2);
            this.d(a2);
            this.e(a2);
            this.g(a2);
            this.f(a2);
            this.b(a2);
            File file = o.f((File)this.c.b());
            JSONObject jSONObject = a2.h();
            com.apm.insight.l.i.a((File)file, (JSONObject)jSONObject, (boolean)false);
            return jSONObject;
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            return null;
        }
    }

    public boolean k() {
        return com.apm.insight.l.i.a((File)this.c.b());
    }

    public void l() {
        try {
            String string = this.c.b().getAbsolutePath();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            stringBuilder.append("/");
            stringBuilder.append("localDebug");
            stringBuilder.append("/");
            stringBuilder.append(i.g().getPackageName());
            stringBuilder.append("/");
            stringBuilder.append(this.c.b().getName());
            stringBuilder.append(".zip");
            com.apm.insight.l.i.c((String)string, (String)stringBuilder.toString());
            return;
        }
        catch (Throwable throwable) {
            com.apm.insight.c.a().a("NPTH_CATCH", throwable);
            return;
        }
    }

    private static class a {
        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        private static String b(File file) {
            BufferedReader bufferedReader;
            block11 : {
                BufferedReader bufferedReader2;
                block10 : {
                    String string;
                    String string2;
                    block9 : {
                        bufferedReader = null;
                        bufferedReader2 = new BufferedReader((Reader)new FileReader(file));
                        string = bufferedReader2.readLine();
                        if (string != null) break block9;
                        k.a((Closeable)bufferedReader2);
                        return "";
                    }
                    try {
                        if (!string.startsWith("[FATAL:jni_android.cc") || !string.contains((CharSequence)"Please include Java exception stack in crash report ttwebview:")) break block10;
                        StringBuilder stringBuilder = new StringBuilder();
                        int n2 = string.indexOf(" ttwebview:");
                        stringBuilder.append("Caused by: ");
                        stringBuilder.append("Please include Java exception stack in crash report");
                        stringBuilder.append("\n");
                        stringBuilder.append(string.substring(n2 + 11));
                        do {
                            stringBuilder.append("\n");
                            String string3 = bufferedReader2.readLine();
                            if (string3 == null) break;
                            stringBuilder.append(string3);
                        } while (true);
                        string2 = stringBuilder.toString();
                    }
                    catch (Throwable throwable) {
                        bufferedReader = bufferedReader2;
                    }
                    k.a((Closeable)bufferedReader2);
                    return string2;
                }
                k.a((Closeable)bufferedReader2);
                return "";
                break block11;
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            try {
                void var3_10;
                com.apm.insight.c.a().a("NPTH_CATCH", (Throwable)var3_10);
                return "";
            }
            finally {
                k.a(bufferedReader);
            }
        }
    }

    private class b {
        private final com.apm.insight.nativecrash.e b;
        private final com.apm.insight.nativecrash.a c;
        private final File d;
        private final File e;

        public b(File file) {
            com.apm.insight.nativecrash.a a2;
            com.apm.insight.nativecrash.e e2;
            this.d = file;
            this.e = o.a((Context)i.g(), (String)file.getName());
            this.c = a2 = new com.apm.insight.nativecrash.a(file);
            this.b = e2 = new com.apm.insight.nativecrash.e(file);
            if (a2.a() && e2.a() == null) {
                e2.a(file);
            }
        }

        static /* synthetic */ File c(b b2) {
            return b2.d;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public long a() {
            String string;
            block4 : {
                block3 : {
                    Map<String, String> map = this.c.c();
                    if (map != null) {
                        try {
                            if (map.isEmpty()) break block3;
                            string = (String)map.get((Object)"start_time");
                            break block4;
                        }
                        catch (Throwable throwable) {}
                        com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                        return System.currentTimeMillis();
                    }
                }
                string = null;
            }
            if (string == null) return System.currentTimeMillis();
            return Long.parseLong(string);
        }

        public File b() {
            return this.d;
        }

        public boolean c() {
            return this.c.a();
        }
    }

    public class c
    extends e {
        c() {
            super();
            this.c = "Total FD Count:";
            this.b = o.i((File)c.this.c.b());
            this.d = ":";
            this.e = -2;
        }
    }

    public class d
    extends e {
        d() {
            super();
            this.c = "VmSize:";
            this.b = o.k((File)c.this.c.b());
            this.d = "\\s+";
            this.e = -1;
        }
    }

    public class e {
        protected File b;
        protected String c;
        protected String d;
        protected int e;

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public int a() {
            int n2;
            Throwable throwable;
            BufferedReader bufferedReader;
            block10 : {
                int n3;
                BufferedReader bufferedReader2;
                if (!this.b.exists()) return -1;
                if (!this.b.isFile()) {
                    return -1;
                }
                bufferedReader = null;
                try {
                    bufferedReader2 = new BufferedReader((Reader)new FileReader(this.b));
                    n3 = -1;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    n2 = -1;
                    break block10;
                }
                try {
                    String string;
                    while ((string = bufferedReader2.readLine()) != null && (n3 = this.a(string)) == -1) {
                    }
                }
                catch (Throwable throwable3) {
                    n2 = n3;
                    bufferedReader = bufferedReader2;
                }
                k.a((Closeable)bufferedReader2);
                return n3;
            }
            try {
                com.apm.insight.c.a().a("NPTH_CATCH", throwable);
                return n2;
            }
            finally {
                if (bufferedReader != null) {
                    k.a(bufferedReader);
                }
            }
        }

        public int a(String string) {
            int n2 = this.e;
            if (string.startsWith(this.c)) {
                String[] arrstring = string.split(this.d);
                try {
                    n2 = Integer.parseInt((String)arrstring[1].trim());
                }
                catch (NumberFormatException numberFormatException) {
                    com.apm.insight.c.a().a("NPTH_CATCH", (Throwable)numberFormatException);
                }
                if (n2 < 0) {
                    n2 = -2;
                }
            }
            return n2;
        }
    }

    public class f
    extends e {
        f() {
            this.c = "Total Threads Count:";
            this.b = o.j((File)c.this.c.b());
            this.d = ":";
            this.e = -2;
        }
    }

}

