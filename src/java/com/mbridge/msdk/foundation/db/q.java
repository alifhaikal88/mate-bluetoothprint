/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.List
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import java.net.URLEncoder;
import java.util.List;

public class q
extends a<n> {
    private static final String a = "com.mbridge.msdk.foundation.db.q";
    private static q b;

    private q(g g2) {
        super(g2);
    }

    public static q a(g g2) {
        Class<q> class_ = q.class;
        synchronized (q.class) {
            if (b == null) {
                b = new q(g2);
            }
            q q2 = b;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return q2;
        }
    }

    /*
     * Exception decompiling
     */
    public final int a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45.1 : ALOAD : trying to set 1 previously set to 0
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long a(n n2) {
        q q2 = this;
        synchronized (q2) {
            if (n2 == null) return -1L;
            try {
                try {
                    String string9;
                    String string10;
                    String string11;
                    String string8;
                    String string7;
                    String string5;
                    String string2;
                    String string3;
                    String string6;
                    String string4;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("key", n2.s());
                    contentValues.put("networkType", Integer.valueOf((int)n2.z()));
                    contentValues.put("network_str", n2.A());
                    contentValues.put("isCompleteView", Integer.valueOf((int)n2.B()));
                    contentValues.put("watchedMillis", Integer.valueOf((int)n2.t()));
                    contentValues.put("videoLength", Integer.valueOf((int)n2.u()));
                    if (!TextUtils.isEmpty((CharSequence)n2.v())) {
                        contentValues.put("offerUrl", n2.v());
                    }
                    if (!TextUtils.isEmpty((CharSequence)n2.w())) {
                        contentValues.put("reason", URLEncoder.encode((String)n2.w(), (String)"utf-8"));
                    }
                    contentValues.put("result", Integer.valueOf((int)n2.C()));
                    contentValues.put("duration", n2.x());
                    contentValues.put("videoSize", Long.valueOf((long)n2.y()));
                    contentValues.put("type", n2.h());
                    String string12 = n2.g();
                    if (!TextUtils.isEmpty((CharSequence)string12)) {
                        contentValues.put("endcard_url", string12);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string3 = n2.f()))) {
                        contentValues.put("video_url", string3);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string8 = n2.o()))) {
                        contentValues.put("rid", string8);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string10 = n2.p()))) {
                        contentValues.put("rid_n", string10);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string4 = n2.j()))) {
                        contentValues.put("template_url", string4);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string6 = n2.e()))) {
                        contentValues.put("image_url", string6);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string2 = n2.i()))) {
                        contentValues.put("ad_type", URLEncoder.encode((String)string2, (String)"utf-8"));
                    }
                    contentValues.put("unitId", n2.q());
                    contentValues.put("campaignId", n2.r());
                    if ("2000039".equals((Object)n2.s()) && ak.b(string9 = n.f(n2))) {
                        contentValues.put("h5_click_data", string9);
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string5 = n2.a()))) {
                        contentValues.put("resource_type", URLEncoder.encode((String)string5, (String)"utf-8"));
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string7 = n2.b()))) {
                        contentValues.put("device_id", URLEncoder.encode((String)string7, (String)"utf-8"));
                    }
                    if (!TextUtils.isEmpty((CharSequence)(string11 = n2.c()))) {
                        contentValues.put("creative", URLEncoder.encode((String)string11, (String)"utf-8"));
                    }
                    contentValues.put("adspace_t", Integer.valueOf((int)n2.l()));
                    return this.getWritableDatabase().insert("reward_report", null, contentValues);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    aa.d(a, exception.getMessage());
                }
            }
            catch (Throwable throwable2) {}
            return -1L;
            throw throwable2;
        }
    }

    /*
     * Exception decompiling
     */
    public final List<n> a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl638.1 : ALOAD : trying to set 1 previously set to 0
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
}

