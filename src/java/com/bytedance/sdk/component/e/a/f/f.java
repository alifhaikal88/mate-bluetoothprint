/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  com.bytedance.sdk.component.e.a.a.a.c
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.bytedance.sdk.component.e.a.f;

import android.content.ContentValues;
import android.content.Context;
import com.bytedance.sdk.component.e.a.a.a.c;
import com.bytedance.sdk.component.e.a.f.d;
import com.bytedance.sdk.component.e.a.f.e;
import java.util.List;

public class f
implements e {
    private Context a;

    public f(Context context) {
        this.a = context;
    }

    public static String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append("trackurl");
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        stringBuilder.append("id");
        stringBuilder.append(" TEXT UNIQUE,");
        stringBuilder.append("url");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("replaceholder");
        stringBuilder.append(" INTEGER default 0, ");
        stringBuilder.append("retry");
        stringBuilder.append(" INTEGER default 0");
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<d> a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59 : ALOAD_2 : trying to set 1 previously set to 0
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

    @Override
    public void a(d d2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", d2.a());
        contentValues.put("url", d2.b());
        contentValues.put("replaceholder", Integer.valueOf((int)d2.c()));
        contentValues.put("retry", Integer.valueOf((int)d2.d()));
        c.a((Context)this.a, (String)"trackurl", (ContentValues)contentValues);
    }

    @Override
    public void b(d d2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", d2.a());
        contentValues.put("url", d2.b());
        contentValues.put("replaceholder", Integer.valueOf((int)d2.c()));
        contentValues.put("retry", Integer.valueOf((int)d2.d()));
        Context context = this.a;
        String[] arrstring = new String[]{d2.a()};
        c.a((Context)context, (String)"trackurl", (ContentValues)contentValues, (String)"id=?", (String[])arrstring);
    }

    @Override
    public void c(d d2) {
        Context context = this.a;
        String[] arrstring = new String[]{d2.a()};
        c.a((Context)context, (String)"trackurl", (String)"id=?", (String[])arrstring);
    }
}

