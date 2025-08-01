/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.AbstractCursor
 *  android.database.Cursor
 *  android.database.SQLException
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteDatabase$CursorFactory
 *  android.database.sqlite.SQLiteOpenHelper
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.n.b
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.d;
import com.bytedance.sdk.openadsdk.b.h;
import com.bytedance.sdk.openadsdk.b.m;
import com.bytedance.sdk.openadsdk.b.n;
import com.bytedance.sdk.openadsdk.core.o;
import java.util.ArrayList;
import java.util.Iterator;

class f {
    private static final Object c = new Object();
    private c a;
    private Context b;

    /*
     * Exception decompiling
     */
    f(Context var1) {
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

    private Context c() {
        Context context = this.b;
        if (context == null) {
            context = o.a();
        }
        return context;
    }

    public c a() {
        return this.a;
    }

    private class a
    extends SQLiteOpenHelper {
        final Context a;

        public a(Context context) {
            super(context, "ttopensdk.db", null, 7);
            this.a = context;
        }

        private void a(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(d.b());
            sQLiteDatabase.execSQL(h.d());
            sQLiteDatabase.execSQL(n.b());
            sQLiteDatabase.execSQL(m.b());
        }

        private void a(SQLiteDatabase sQLiteDatabase, Context context) {
            l.b("DBHelper", "initDB........");
            sQLiteDatabase.execSQL(d.a());
            sQLiteDatabase.execSQL(h.c());
            sQLiteDatabase.execSQL(n.a());
            sQLiteDatabase.execSQL(m.a());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.n.b.a());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.a.b.a.c());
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
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46 : ALOAD_3 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
                this.a(sQLiteDatabase, this.a);
                return;
            }
            catch (Throwable throwable) {
                l.e("DBHelper", throwable.getMessage());
                return;
            }
        }

        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int n2, int n3) {
            if (n2 > n3) {
                try {
                    this.b(sQLiteDatabase);
                    this.a(sQLiteDatabase, f.this.b);
                    l.b("DBHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
                    return;
                }
                catch (Throwable throwable) {
                    l.d(throwable.getMessage());
                }
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int n2, int n3) {
            block12 : {
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onUpgrade....Database version upgrade.....old:");
                    stringBuilder.append(n2);
                    stringBuilder.append(",new:");
                    stringBuilder.append(n3);
                    l.b("DBHelper", stringBuilder.toString());
                    if (n2 > n3) {
                        this.b(sQLiteDatabase);
                        this.a(sQLiteDatabase, f.this.b);
                        l.b("DBHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
                    } else {
                        this.a(sQLiteDatabase, f.this.b);
                    }
                    break block12;
                }
                catch (Throwable throwable) {}
                return;
            }
            switch (n2) {
                case 6: {
                    this.a(sQLiteDatabase);
                    return;
                }
                case 5: {
                    sQLiteDatabase.execSQL(m.a());
                    this.a(sQLiteDatabase);
                    return;
                }
                case 4: {
                    sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.a.b.a.c());
                    this.a(sQLiteDatabase);
                    return;
                }
                case 3: {
                    sQLiteDatabase.execSQL(n.a());
                    this.a(sQLiteDatabase);
                    return;
                }
                case 2: {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    this.a(sQLiteDatabase);
                    return;
                }
                case 1: {
                    l.b("DBHelper", "onUpgrade.....perform table creation.....");
                    this.a(sQLiteDatabase);
                    return;
                }
            }
        }
    }

    private class b
    extends AbstractCursor {
        private b() {
        }

        public String[] getColumnNames() {
            return new String[0];
        }

        public int getCount() {
            return 0;
        }

        public double getDouble(int n2) {
            return 0.0;
        }

        public float getFloat(int n2) {
            return 0.0f;
        }

        public int getInt(int n2) {
            return 0;
        }

        public long getLong(int n2) {
            return 0L;
        }

        public short getShort(int n2) {
            return 0;
        }

        public String getString(int n2) {
            return null;
        }

        public boolean isNull(int n2) {
            return true;
        }
    }

    public class c {
        private SQLiteDatabase b = null;

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        private void e() {
            SQLiteDatabase sQLiteDatabase;
            c c2 = this;
            // MONITORENTER : c2
            try {
                Object object;
                Object object2 = object = c;
                // MONITORENTER : object2
                sQLiteDatabase = this.b;
            }
            catch (Throwable throwable) {
                l.e("DBHelper", throwable.getMessage());
                boolean bl = this.f();
                if (bl) throw throwable;
            }
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                SQLiteDatabase sQLiteDatabase2;
                f f2 = f.this;
                this.b = sQLiteDatabase2 = f2.new a(f2.c()).getWritableDatabase();
                sQLiteDatabase2.setLockingEnabled(false);
            }
            // MONITOREXIT : object2
            return;
        }

        private boolean f() {
            c c2 = this;
            synchronized (c2) {
                boolean bl;
                block5 : {
                    block4 : {
                        SQLiteDatabase sQLiteDatabase = this.b;
                        if (sQLiteDatabase == null) break block4;
                        boolean bl2 = sQLiteDatabase.inTransaction();
                        if (!bl2) break block4;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
                return bl;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public int a(String string, ContentValues contentValues, String string2, String[] arrstring) {
            c c2 = this;
            synchronized (c2) {
                Exception exception2;
                Throwable throwable2;
                block6 : {
                    try {
                        try {
                            this.e();
                            return this.b.update(string, contentValues, string2, arrstring);
                        }
                        catch (Exception exception2) {
                            l.e("DBHelper", exception2.getMessage());
                            boolean bl = this.f();
                            if (bl) break block6;
                            return 0;
                        }
                    }
                    catch (Throwable throwable2) {}
                }
                throw exception2;
                throw throwable2;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public int a(String string, String string2, String[] arrstring) {
            c c2 = this;
            synchronized (c2) {
                Exception exception2;
                Throwable throwable2;
                block6 : {
                    try {
                        try {
                            this.e();
                            return this.b.delete(string, string2, arrstring);
                        }
                        catch (Exception exception2) {
                            l.e("DBHelper", exception2.getMessage());
                            boolean bl = this.f();
                            if (bl) break block6;
                            return 0;
                        }
                    }
                    catch (Throwable throwable2) {}
                }
                throw exception2;
                throw throwable2;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public long a(String string, String string2, ContentValues contentValues) {
            c c2 = this;
            synchronized (c2) {
                Exception exception2;
                Throwable throwable2;
                block6 : {
                    try {
                        try {
                            this.e();
                            return this.b.replace(string, string2, contentValues);
                        }
                        catch (Exception exception2) {
                            l.e("DBHelper", exception2.getMessage());
                            boolean bl = this.f();
                            if (bl) break block6;
                            return -1L;
                        }
                    }
                    catch (Throwable throwable2) {}
                }
                throw exception2;
                throw throwable2;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public Cursor a(String string, String[] arrstring, String string2, String[] arrstring2, String string3, String string4, String string5) {
            c c2 = this;
            synchronized (c2) {
                try {
                    this.e();
                    return this.b.query(string, arrstring, string2, arrstring2, string3, string4, string5);
                }
                catch (Throwable throwable222) {
                    l.e("DBHelper", throwable222.getMessage());
                    b b2 = new b();
                    boolean bl = this.f();
                    if (bl) throw throwable222;
                    return b2;
                }
            }
        }

        public SQLiteDatabase a() {
            this.e();
            return this.b;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void a(String string) throws SQLException {
            c c2 = this;
            synchronized (c2) {
                Throwable throwable2222;
                block5 : {
                    try {
                        this.e();
                        this.b.execSQL(string);
                    }
                    catch (Throwable throwable2222) {
                        boolean bl = this.f();
                        if (bl) break block5;
                    }
                    return;
                }
                throw throwable2222;
            }
        }

        public void b() {
            c c2 = this;
            synchronized (c2) {
                SQLiteDatabase sQLiteDatabase;
                block4 : {
                    this.e();
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) break block4;
                    return;
                }
                sQLiteDatabase.beginTransaction();
                return;
            }
        }

        public void c() {
            c c2 = this;
            synchronized (c2) {
                SQLiteDatabase sQLiteDatabase;
                block4 : {
                    this.e();
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) break block4;
                    return;
                }
                sQLiteDatabase.setTransactionSuccessful();
                return;
            }
        }

        public void d() {
            c c2 = this;
            synchronized (c2) {
                SQLiteDatabase sQLiteDatabase;
                block4 : {
                    this.e();
                    sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) break block4;
                    return;
                }
                sQLiteDatabase.endTransaction();
                return;
            }
        }
    }

}

