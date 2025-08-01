/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$ProcessErrorStateInfo
 *  android.content.Context
 *  android.os.FileObserver
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.apm.insight.c
 *  com.apm.insight.f
 *  com.apm.insight.l.v
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.apm.insight.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.f;
import com.apm.insight.l.v;
import org.json.JSONObject;

public class d {
    private static String a;
    private static long b = -1L;
    private static boolean c;
    private static FileObserver d;
    private static ActivityManager.ProcessErrorStateInfo e;

    /*
     * Exception decompiling
     */
    static String a(Context var0, int var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49.1 : GETSTATIC : trying to set 1 previously set to 0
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

    public static JSONObject a(boolean bl) {
        try {
            StackTraceElement[] arrstackTraceElement = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", (Object)v.a((StackTraceElement[])arrstackTraceElement));
            return jSONObject;
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
            return null;
        }
    }

    public static void a(final String string, final f f2) {
        FileObserver fileObserver;
        FileObserver fileObserver2 = d;
        if (fileObserver2 != null) {
            fileObserver2.stopWatching();
        }
        d = fileObserver = new FileObserver(string, 136){

            public void onEvent(int n2, String string2) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return;
                }
                try {
                    a = f2.a(string, string2);
                    return;
                }
                catch (Throwable throwable) {
                    c.a().a("NPTH_CATCH", throwable);
                    return;
                }
            }
        };
        fileObserver.startWatching();
    }

    public static boolean a() {
        return c;
    }

    public static void b() {
        e = null;
    }

}

