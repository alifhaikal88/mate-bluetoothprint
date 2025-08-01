/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteDatabase$CursorFactory
 *  android.database.sqlite.SQLiteOpenHelper
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.e.a.a.a.a.a;
import com.bytedance.sdk.component.e.a.a.a.a.f;
import com.bytedance.sdk.component.e.a.a.a.a.g;
import com.bytedance.sdk.component.e.a.c.c;
import java.util.ArrayList;
import java.util.Iterator;

public class d
extends SQLiteOpenHelper {
    final Context a;

    public d(Context context) {
        super(context, "ttadlog.db", null, 1);
        this.a = context;
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        c.a("DatabaseHelper", "initDB........");
        sQLiteDatabase.execSQL(a.e());
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.a.a.a.d.g());
        sQLiteDatabase.execSQL(g.g());
        sQLiteDatabase.execSQL(f.d());
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.e.a.f.f.b());
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = this.c(sQLiteDatabase);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                sQLiteDatabase.execSQL(String.format((String)"DROP TABLE IF EXISTS %s ;", (Object[])new Object[]{(String)iterator.next()}));
            }
        }
    }

    /*
     * Exception decompiling
     */
    private ArrayList<String> c(SQLiteDatabase var1) {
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

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.a(sQLiteDatabase);
        }
        catch (Throwable throwable) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int n2, int n3) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onUpgrade....Database version upgrade.....old:");
            stringBuilder.append(n2);
            stringBuilder.append(",new:");
            stringBuilder.append(n3);
            c.a("DatabaseHelper", stringBuilder.toString());
            if (n2 > n3) {
                this.b(sQLiteDatabase);
                this.a(sQLiteDatabase);
                c.a("DatabaseHelper", "onUpgrade...Reverse installation Database reset - create table.....");
                return;
            }
            this.a(sQLiteDatabase);
            return;
        }
        catch (Throwable throwable) {}
    }
}

