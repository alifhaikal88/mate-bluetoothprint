/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.util.Pair
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.a.c
 *  com.bytedance.sdk.component.adexpress.a.a.d
 *  com.bytedance.sdk.component.adexpress.a.c.a
 *  com.bytedance.sdk.component.adexpress.a.c.a$a
 *  com.bytedance.sdk.component.adexpress.a.c.a$b
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.q
 *  com.bytedance.sdk.component.utils.y
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.adexpress.a.b;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.adexpress.a.a.d;
import com.bytedance.sdk.component.adexpress.a.b.b;
import com.bytedance.sdk.component.adexpress.a.b.f;
import com.bytedance.sdk.component.adexpress.a.c.a;
import com.bytedance.sdk.component.adexpress.d.e;
import com.bytedance.sdk.component.f.b.a;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.q;
import com.bytedance.sdk.component.utils.y;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class c {
    private static File a;
    private static volatile c b;
    private AtomicBoolean c = new AtomicBoolean(true);
    private AtomicBoolean d = new AtomicBoolean(false);
    private boolean e = false;
    private AtomicBoolean f = new AtomicBoolean(false);
    private AtomicInteger g = new AtomicInteger(0);
    private AtomicLong h = new AtomicLong();

    private c() {
        this.h();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (b != null) return b;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (b != null) return b;
            b = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    /*
     * Exception decompiling
     */
    private List<a.a> a(com.bytedance.sdk.component.adexpress.a.c.a var1, com.bytedance.sdk.component.adexpress.a.c.a var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl161.1 : INVOKESTATIC : trying to set 1 previously set to 0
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

    private void a(int n2) {
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().d() != null) {
            com.bytedance.sdk.component.adexpress.a.a.a.a().d().a(n2);
        }
    }

    private void a(int n2, String string) {
        if (com.bytedance.sdk.component.adexpress.a.a.a.a().d() != null) {
            com.bytedance.sdk.component.adexpress.a.a.a.a().d().a(n2, string);
        }
    }

    private boolean a(a.b b2) {
        if (b2 == null) {
            return false;
        }
        List list = b2.b();
        if (list != null && list.size() > 0) {
            for (Pair pair : list) {
                File file = new File(c.f(), (String)pair.first);
                if (file.exists() && file.isFile()) continue;
                return false;
            }
        }
        return true;
    }

    private boolean a(String string) {
        String string2 = com.bytedance.sdk.component.utils.e.a((String)string);
        File file = c.f().getAbsoluteFile();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".zip");
        File file2 = new File(file, stringBuilder.toString());
        a a2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().f();
        a2.a(string);
        a2.a(file2.getParent(), file2.getName());
        com.bytedance.sdk.component.f.b b2 = a2.a();
        if (b2.f() && b2.e() != null) {
            if (!b2.e().exists()) {
                return false;
            }
            File file3 = b2.e();
            try {
                y.a((String)file3.getAbsolutePath(), (String)file2.getParent());
                if (file3.exists()) {
                    file3.delete();
                }
                return true;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return false;
    }

    private boolean a(List<a.a> list) {
        if (list != null) {
            if (list.size() <= 0) {
                return false;
            }
            for (a.a a2 : list) {
                String string = com.bytedance.sdk.component.utils.e.a((String)a2.a());
                File file = new File(c.f(), string);
                String string2 = com.bytedance.sdk.component.utils.e.a((File)file);
                if (file.exists() && file.isFile() && a2.b() != null && a2.b().equals((Object)string2)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void b(List<a.a> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : ALOAD_2 : trying to set 1 previously set to 0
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
    private void c(List<a.a> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : ALOAD_2 : trying to set 1 previously set to 0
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

    public static File f() {
        if (a == null) {
            try {
                File file = new File(new File(b.a(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                a = file;
            }
            catch (Throwable throwable) {
                l.c((String)"TemplateManager", (String)"getTemplateDir error", (Throwable)throwable);
            }
        }
        return a;
    }

    private void h() {
        com.bytedance.sdk.component.g.f.a((h)new h("init"){

            public void run() {
                f.a();
                c.this.c.set(false);
                c.this.i();
                c.this.e();
                if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null && q.a((Context)com.bytedance.sdk.component.adexpress.a.a.a.a().c().b())) {
                    com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable(){

                        public void run() {
                            if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                                com.bytedance.sdk.component.adexpress.a.a.a.a().c().d();
                            }
                        }
                    });
                }
            }

        });
    }

    private void i() {
        l.b((String)"TemplateManager", (String)"check template usable1");
        com.bytedance.sdk.component.adexpress.a.c.a a2 = f.b();
        if (a2 != null && a2.f()) {
            boolean bl = this.a(a2.d()) || this.a((List<a.a>)a2.e());
            if (!bl) {
                f.d();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("check template usable4: ");
            stringBuilder.append(bl);
            l.b((String)"TemplateManager", (String)stringBuilder.toString());
            this.e = bl;
            return;
        }
        l.b((String)"TemplateManager", (String)"check template usable2");
    }

    private void j() {
        if (this.g.getAndSet(0) > 0 && System.currentTimeMillis() - this.h.get() > 600000L) {
            this.e();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(boolean bl) {
        com.bytedance.sdk.component.adexpress.a.c.a a2;
        boolean bl2;
        List<a.a> list;
        block9 : {
            boolean bl3;
            block11 : {
                block10 : {
                    if (this.c.get()) {
                        l.b((String)"TemplateManager", (String)"loadTemplate error1");
                        return;
                    }
                    try {
                        if (this.d.get()) {
                            if (bl) {
                                this.g.getAndIncrement();
                            }
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("loadTemplate error2: ");
                            stringBuilder.append(bl);
                            l.b((String)"TemplateManager", (String)stringBuilder.toString());
                            return;
                        }
                        AtomicBoolean atomicBoolean = this.d;
                        bl3 = true;
                        atomicBoolean.set(bl3);
                        a2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c().e();
                        com.bytedance.sdk.component.adexpress.a.c.a a3 = f.b();
                        if (a2 != null && a2.f()) {
                            boolean bl4 = f.b(a2.b());
                            if (!bl4) {
                                this.d.set(false);
                                this.h.set(System.currentTimeMillis());
                                l.b((String)"TemplateManager", (String)"loadTemplate error4");
                                return;
                            }
                            if (bl4 && com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                                com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable(){

                                    public void run() {
                                        e.a().b();
                                    }
                                });
                            }
                            bl2 = a2.d() != null && !TextUtils.isEmpty((CharSequence)a2.d().a()) ? this.a(a2.d().a()) : false;
                            list = null;
                            if (bl2) break block9;
                            list = this.a(a2, a3);
                            if (list == null) break block10;
                            break block11;
                        }
                        this.d.set(false);
                        this.a(109);
                        l.b((String)"TemplateManager", (String)"loadTemplate error3");
                        return;
                    }
                    catch (Throwable throwable) {
                        l.a((String)"TemplateManager", (String)"loadTemplate error: ", (Throwable)throwable);
                        return;
                    }
                }
                bl3 = false;
            }
            bl2 = bl3;
        }
        if (bl2 && a2 != null && (this.a((List<a.a>)a2.e()) || this.a(a2.d()))) {
            f.a(a2);
            f.c();
            this.b(list);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadTemplate update success: ");
        stringBuilder.append(a2.b());
        l.b((String)"TemplateManager", (String)stringBuilder.toString());
        this.i();
        this.d.set(false);
        this.h.set(System.currentTimeMillis());
        this.j();
    }

    public void b() {
        this.h();
    }

    public void b(boolean bl) {
        this.f.set(bl);
    }

    public boolean c() {
        return this.e;
    }

    public com.bytedance.sdk.component.adexpress.a.c.a d() {
        return f.b();
    }

    public void e() {
        this.a(false);
    }

    public void g() {
        this.f.set(true);
        this.e = false;
        this.d.set(false);
    }

}

