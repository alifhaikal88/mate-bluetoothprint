/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.sqlite.SQLiteDatabase
 *  com.mbridge.msdk.foundation.entity.h
 *  com.mbridge.msdk.foundation.entity.i
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.entity.i;
import java.util.List;

public final class o
extends a<h> {
    private static o a;

    private o(g g2) {
        super(g2);
    }

    public static o a(g g2) {
        Class<o> class_ = o.class;
        synchronized (o.class) {
            if (a == null) {
                a = new o(g2);
            }
            o o2 = a;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return o2;
        }
    }

    /*
     * Exception decompiling
     */
    public final List<i> a(int var1) {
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

    public final void a(String string2) {
        o o2 = this;
        synchronized (o2) {
            if (this.getWritableDatabase() != null) {
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                String[] arrstring = new String[1];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("");
                arrstring[0] = stringBuilder.toString();
                sQLiteDatabase.delete("unit_id", "unitId = ?", arrstring);
            }
            return;
        }
    }

    public final void a(String string2, String string3, int n2) {
        o o2 = this;
        synchronized (o2) {
            block4 : {
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block4;
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("placement_id", string2);
            contentValues.put("unitId", string3);
            contentValues.put("ad_type", Integer.valueOf((int)n2));
            this.getWritableDatabase().insert("unit_id", null, contentValues);
            return;
        }
    }
}

