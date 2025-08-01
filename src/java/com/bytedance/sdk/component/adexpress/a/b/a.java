/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Pair
 *  android.webkit.WebResourceResponse
 *  com.bytedance.sdk.component.adexpress.a.c.a
 *  com.bytedance.sdk.component.adexpress.a.c.a$a
 *  com.bytedance.sdk.component.adexpress.a.c.a$b
 *  com.bytedance.sdk.component.adexpress.a.c.b
 *  com.bytedance.sdk.component.adexpress.a.c.c
 *  com.bytedance.sdk.component.adexpress.c.f
 *  com.bytedance.sdk.component.adexpress.c.f$a
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.component.utils.l
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.a.b;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.a.b.c;
import com.bytedance.sdk.component.adexpress.a.b.d;
import com.bytedance.sdk.component.adexpress.a.b.e;
import com.bytedance.sdk.component.adexpress.a.c.a;
import com.bytedance.sdk.component.adexpress.a.c.b;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

public class a {
    static Object a = new Object();

    public static WebResourceResponse a(String string, f.a a2, String string2) {
        File file = a.e(string);
        if (file == null) {
            file = a.d(string);
        }
        if (file != null) {
            try {
                WebResourceResponse webResourceResponse = new WebResourceResponse(a2.a(), "utf-8", (InputStream)new FileInputStream(file));
                return webResourceResponse;
            }
            catch (Throwable throwable) {
                l.c((String)"TTDynamic", (String)"get html WebResourceResponse error", (Throwable)throwable);
            }
        }
        return null;
    }

    public static b a(String string) {
        return e.a().a(string);
    }

    public static void a() {
        c.a();
    }

    private static void a(final b b2) {
        f.a((h)new h("updateTmplTime"){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = a.a;
                synchronized (object2) {
                    d.a().a(b2);
                    return;
                }
            }
        }, (int)10);
    }

    public static void a(com.bytedance.sdk.component.adexpress.a.c.c c2) {
        e.a().a(c2, c2.f);
    }

    public static boolean a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        Object object = jSONObject.opt("template_Plugin");
        boolean bl = false;
        if (object != null) {
            boolean bl2 = TextUtils.isEmpty((CharSequence)object.toString());
            bl = false;
            if (!bl2) {
                bl = true;
            }
        }
        return bl;
    }

    public static Set<String> b(String string) {
        return e.a().b(string);
    }

    /*
     * Exception decompiling
     */
    public static void b() {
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

    public static b c(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        b b2 = e.a().a(string);
        if (b2 != null) {
            b2.a(Long.valueOf((long)System.currentTimeMillis()));
            a.a(b2);
        }
        return b2;
    }

    public static String c() {
        return d.c();
    }

    public static com.bytedance.sdk.component.adexpress.a.c.a d() {
        return c.a().d();
    }

    private static File d(String string) {
        File file;
        block4 : {
            boolean bl = a.f();
            file = null;
            if (bl) {
                a.a a2;
                Iterator iterator = a.d().e().iterator();
                do {
                    boolean bl2 = iterator.hasNext();
                    file = null;
                    if (!bl2) break block4;
                } while ((a2 = (a.a)iterator.next()).a() == null || !a2.a().equals((Object)string));
                String string2 = com.bytedance.sdk.component.utils.e.a((String)a2.a());
                File file2 = new File(c.f(), string2);
                String string3 = com.bytedance.sdk.component.utils.e.a((File)file2);
                String string4 = a2.b();
                file = null;
                if (string4 != null) {
                    if (!a2.b().equals((Object)string3)) {
                        return null;
                    }
                    file = file2;
                }
            }
        }
        return file;
    }

    private static File e(String string) {
        File file;
        block4 : {
            a.b b2 = a.d().d();
            if (b2 == null) {
                return null;
            }
            List list = b2.b();
            file = null;
            if (list != null) {
                Pair pair;
                if (list.size() <= 0) {
                    return null;
                }
                Iterator iterator = list.iterator();
                do {
                    boolean bl = iterator.hasNext();
                    file = null;
                    if (!bl) break block4;
                    pair = (Pair)iterator.next();
                } while (pair.second == null || !((String)pair.second).equals((Object)string));
                file = new File(c.f(), (String)pair.first);
            }
        }
        return file;
    }

    public static String e() {
        if (a.d() == null) {
            return null;
        }
        return a.d().c();
    }

    public static boolean f() {
        return c.a().c();
    }

}

