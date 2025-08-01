/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.webkit.WebResourceResponse
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.b.b
 *  com.bytedance.sdk.openadsdk.core.video.b.c
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.video.b;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.b.c;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class a {
    private static volatile a a;
    private String b;
    private final Map<q, b> c = Collections.synchronizedMap((Map)new HashMap());
    private final Map<String, JSONObject> d = Collections.synchronizedMap((Map)new HashMap());
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final Set<String> f = Collections.synchronizedSet((Set)new HashSet());

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (a != null) return a;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) return a;
            a = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    static /* synthetic */ File a(a a2, File file) {
        return a2.a(file);
    }

    private File a(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        if (this.b(file2)) {
            return file2;
        }
        return new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    static /* synthetic */ String a(a a2) {
        return a2.c();
    }

    private String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        String[] arrstring = string.split("\\?");
        if (arrstring != null && arrstring.length == 2) {
            if (arrstring[0] != null && arrstring[0].endsWith("/")) {
                string = string.substring(0, -1 + arrstring.length);
            }
            if (arrstring[0] != null && arrstring[0].endsWith("index.html")) {
                string = arrstring[0];
            }
        }
        return string.replace((CharSequence)"index.html", (CharSequence)"");
    }

    static /* synthetic */ JSONObject a(a a2, File file, boolean bl) {
        return a2.a(file, bl);
    }

    /*
     * Exception decompiling
     */
    private JSONObject a(File var1, boolean var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    private void a(final a a2, final boolean bl) {
        aa.a((Runnable)new Runnable(){

            public void run() {
                a a22 = a2;
                if (a22 != null) {
                    a22.a(bl);
                }
            }
        });
    }

    private boolean a(String string, String string2, File file) {
        boolean bl = false;
        if (file != null) {
            if (!file.exists()) {
                return false;
            }
            JSONObject jSONObject = (JSONObject)this.d.get((Object)string);
            if (jSONObject == null) {
                return false;
            }
            String string3 = jSONObject.optString(string2);
            bl = false;
            if (string3 != null) {
                boolean bl2 = string3.equalsIgnoreCase(e.a(file));
                bl = false;
                if (bl2) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    static /* synthetic */ AtomicBoolean b(a a2) {
        return a2.e;
    }

    static /* synthetic */ void b(a a2, File file) {
        a2.c(file);
    }

    private boolean b(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    private String c() {
        File file = new File(this.d(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private void c(File file) {
        this.d(file);
        try {
            h.b().n().a(file);
        }
        catch (Throwable throwable) {}
    }

    private String d() {
        if (TextUtils.isEmpty((CharSequence)this.b)) {
            try {
                File file = new File(o.a().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = file.getAbsolutePath();
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("init root path error: ");
                stringBuilder.append((Object)throwable);
                l.e("PlayableCache", stringBuilder.toString());
            }
        }
        return this.b;
    }

    /*
     * Exception decompiling
     */
    private void d(File var1) {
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

    private boolean e(File file) {
        Object[] arrobject;
        if (file != null && file.isDirectory() && (arrobject = file.list()) != null && arrobject.length > 0) {
            return Arrays.asList((Object[])arrobject).contains((Object)"index.html");
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public WebResourceResponse a(String var1, String var2, String var3) {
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

    public void a(final q q2, final a a2) {
        if (q2 != null && q2.K() != null && !TextUtils.isEmpty((CharSequence)q2.K().m())) {
            String string;
            File file;
            String string2;
            string = q2.K().m();
            if (this.f.contains((Object)string)) {
                return;
            }
            this.c.put((Object)q2, (Object)new b().a(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.video.b.b.a((q)q2);
            string2 = e.a(string);
            file = new File(this.c(), string2);
            if (this.e(file)) {
                com.bytedance.sdk.openadsdk.core.video.b.b.a((q)q2, (int)-702, null);
                this.d(file);
                this.c.remove((Object)q2);
                this.a(a2, true);
                return;
            }
            try {
                f.c(file);
            }
            catch (Throwable throwable) {}
            this.f.add((Object)string);
            String string3 = this.d();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(".zip");
            File file2 = new File(string3, stringBuilder.toString());
            com.bytedance.sdk.component.f.b.a a3 = com.bytedance.sdk.openadsdk.k.c.a().b().d();
            a3.a(string);
            a3.a(file2.getParent(), file2.getName());
            com.bytedance.sdk.component.f.a.a a4 = new com.bytedance.sdk.component.f.a.a(){

                public void a(com.bytedance.sdk.component.f.b.c c2, final com.bytedance.sdk.component.f.b b2) {
                    a.this.f.remove((Object)string);
                    final b b3 = (b)a.this.c.remove((Object)q2);
                    if (b3 != null) {
                        b3.b(System.currentTimeMillis());
                    }
                    if (b2.f() && b2.e() != null && b2.e().exists()) {
                        l.c("PlayableCache", "onResponse: Playable zip download success");
                        aa.b((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("downloadZip"){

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
                        return;
                    }
                    int n2 = -700;
                    if (b2.a() != 0) {
                        n2 = b2.a();
                    }
                    com.bytedance.sdk.openadsdk.core.video.b.b.a((q)q2, (int)n2, null);
                    l.c("PlayableCache", "onResponse: Playable zip download fail");
                    a.this.a(a2, false);
                }

                public void a(com.bytedance.sdk.component.f.b.c c2, IOException iOException) {
                    a.this.f.remove((Object)string);
                    a.this.c.remove((Object)q2);
                    String string2 = iOException.getMessage();
                    com.bytedance.sdk.openadsdk.core.video.b.b.a((q)q2, (int)-700, (String)string2);
                    a.this.a(a2, false);
                    l.c("PlayableCache", "onFailure: Playable zip download fail");
                }

            };
            a3.a(a4);
            return;
        }
        com.bytedance.sdk.openadsdk.core.video.b.b.a((q)q2, (int)-701, null);
        this.a(a2, false);
    }

    /*
     * Exception decompiling
     */
    public boolean a(q var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42.1 : ICONST_0 : trying to set 0 previously set to 1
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

    public void b() {
        if (!this.e.get()) {
            aa.a((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("PlayableCache_init"){

                /*
                 * Exception decompiling
                 */
                public void run() {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51.1 : ALOAD_0 : trying to set 1 previously set to 0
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
            });
        }
    }

    public static interface a {
        public void a(boolean var1);
    }

    private static class b {
        long a;
        long b;
        long c;
        long d;

        private b() {
        }

        public long a() {
            return this.b - this.a;
        }

        public b a(long l2) {
            this.a = l2;
            return this;
        }

        public long b() {
            return this.d - this.c;
        }

        public b b(long l2) {
            this.b = l2;
            return this;
        }

        public b c(long l2) {
            this.c = l2;
            return this;
        }

        public b d(long l2) {
            this.d = l2;
            return this;
        }
    }

}

