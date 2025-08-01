/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.pgl.ssdk.B
 *  com.pgl.ssdk.D
 *  com.pgl.ssdk.ces.a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 */
package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.B;
import com.pgl.ssdk.D;
import com.pgl.ssdk.ces.a;
import com.pgl.ssdk.r;
import com.pgl.ssdk.u;

public class y {
    static int a = 504;
    static String b;
    static String c = "";
    private static Context d;

    /*
     * Exception decompiling
     */
    public static String a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : ALOAD_1 : trying to set 1 previously set to 0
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

    public static void a(Context context, String string, D d) {
        int n2;
        if (y.d == null) {
            y.d = context;
        }
        if ((n2 = a) == 102) {
            return;
        }
        if (n2 == 202) {
            return;
        }
        if (n2 == 200) {
            return;
        }
        System.currentTimeMillis();
        b = string;
        a = 102;
        r r2 = u.a().b();
        if (r2 != null) {
            r2.post((Runnable)new B(context, d));
        }
    }

    public static String b() {
        if (TextUtils.isEmpty((CharSequence)c)) {
            c = (String)a.meta((int)303, (Context)d, null);
        }
        return c;
    }

    public static void c() {
        if (d != null) {
            a = 102;
            u.a().b().post((Runnable)new B(d, null));
        }
    }
}

