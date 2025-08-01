/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.os.Bundle;

public class e {
    private static e a;
    private static final Object b;
    private final Bundle c;
    private final int d;
    private final boolean e;

    static {
        b = new Object();
    }

    /*
     * Exception decompiling
     */
    private e(Context var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        // java.util.ArrayList.get(ArrayList.java:437)
        // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:76)
        // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:34)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:443)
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
    public static e a(Context context) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (a != null) return a;
            a = new e(context);
            return a;
        }
    }

    public String a(String string2, String string3) {
        Bundle bundle = this.c;
        if (bundle != null) {
            string3 = bundle.getString(string2, string3);
        }
        return string3;
    }

    public boolean a(String string2) {
        Bundle bundle = this.c;
        if (bundle != null) {
            return bundle.containsKey(string2);
        }
        return false;
    }

    public boolean a(String string2, boolean bl) {
        Bundle bundle = this.c;
        if (bundle != null) {
            bl = bundle.getBoolean(string2, bl);
        }
        return bl;
    }
}

