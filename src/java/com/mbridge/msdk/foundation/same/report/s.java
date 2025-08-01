/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.HashMap;
import java.util.Map;

public final class s {
    private final String a;
    private final Map<String, String> b;

    private s(a a2) {
        this.a = a2.a;
        this.b = a2.b;
    }

    /*
     * Exception decompiling
     */
    private String a(Map<String, String> var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 5[WHILELOOP]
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

    public final void a(String string2) {
        block13 : {
            d d2;
            block12 : {
                String string3;
                if (TextUtils.isEmpty((CharSequence)this.a)) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key=");
                stringBuilder.append(this.a);
                try {
                    string3 = this.a(this.b);
                }
                catch (Exception exception) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("SameCommonReporter", exception.getMessage());
                    }
                    string3 = null;
                }
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    stringBuilder.append(string3);
                }
                if (k.a().c()) {
                    k.a().a(stringBuilder.toString());
                    return;
                }
                try {
                    d2 = q.a(stringBuilder.toString(), com.mbridge.msdk.foundation.controller.b.d().g(), string2);
                }
                catch (Exception exception) {
                    boolean bl = MBridgeConstans.DEBUG;
                    d2 = null;
                    if (!bl) break block12;
                    aa.d("SameCommonReporter", exception.getMessage());
                }
            }
            if (d2 != null) {
                if (d2 == null) {
                    return;
                }
                try {
                    new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, new b());
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block13;
                    aa.d("SameCommonReporter", exception.getMessage());
                }
            }
        }
    }

    public static final class a {
        private final String a;
        private final Map<String, String> b;

        public a(String string2) {
            this.a = string2;
            this.b = new HashMap();
        }

        public final a a(String string2, String string3) {
            block3 : {
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    try {
                        this.b.put((Object)string2, (Object)string3);
                        return this;
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) break block3;
                        aa.d("SameCommonReporter", exception.getMessage());
                    }
                }
            }
            return this;
        }

        public final s a() {
            return new s(this);
        }
    }

    private static final class b
    extends com.mbridge.msdk.foundation.same.report.d.b {
        @Override
        public final void onFailed(String string2) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report failed for\uff1a ");
                stringBuilder.append(string2);
                aa.a("SameCommonReporter", stringBuilder.toString());
            }
        }

        @Override
        public final void onSuccess(String string2) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report success for\uff1a ");
                stringBuilder.append(string2);
                aa.a("SameCommonReporter", stringBuilder.toString());
            }
        }
    }

}

