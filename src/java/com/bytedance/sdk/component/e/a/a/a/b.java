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
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.i;
import java.util.List;

class b {
    private b a;
    private Context b;

    /*
     * Exception decompiling
     */
    b(Context var1) {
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

    public b a() {
        return this.a;
    }

    private class a
    extends AbstractCursor {
        private a() {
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

    public class b {
        private volatile SQLiteDatabase b = null;

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        private void a() {
            try {
                if (this.b != null) {
                    if (this.b.isOpen()) return;
                }
                b b2 = this;
                // MONITORENTER : b2
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                if (this.b()) throw throwable;
            }
            if (this.b == null || !this.b.isOpen()) {
                this.b = i.e().b().a(i.e().d());
                this.b.setLockingEnabled(false);
                c.a("---------------DB CREATE  SUCCESS------------");
            }
            // MONITOREXIT : b2
            return;
        }

        private boolean b() {
            SQLiteDatabase sQLiteDatabase = this.b;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public int a(String string, ContentValues contentValues, String string2, String[] arrstring) {
            try {
                this.a();
                int n2 = this.b.update(string, contentValues, string2, arrstring);
                return n2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                if (!this.b()) {
                    return 0;
                }
                throw exception;
            }
        }

        public int a(String string, String string2, String[] arrstring) {
            try {
                this.a();
                int n2 = this.b.delete(string, string2, arrstring);
                return n2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                if (!this.b()) {
                    return 0;
                }
                throw exception;
            }
        }

        public long a(String string, String string2, ContentValues contentValues) {
            try {
                this.a();
                long l2 = this.b.insert(string, string2, contentValues);
                return l2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                if (!this.b()) {
                    return -1L;
                }
                throw exception;
            }
        }

        public Cursor a(String string, String[] arrstring, String string2, String[] arrstring2, String string3, String string4, String string5) {
            try {
                this.a();
                Cursor cursor = this.b.query(string, arrstring, string2, arrstring2, string3, string4, string5);
                return cursor;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                a a2 = new a();
                if (!this.b()) {
                    return a2;
                }
                throw throwable;
            }
        }

        public void a(String string) throws SQLException {
            try {
                this.a();
                this.b.execSQL(string);
                return;
            }
            catch (Throwable throwable) {
                if (!this.b()) {
                    return;
                }
                throw throwable;
            }
        }

        /*
         * Exception decompiling
         */
        public void a(String var1_1, String var2_2, List<com.bytedance.sdk.component.e.a.d.a> var3_3) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[UNCONDITIONALDOLOOP]
            // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
            // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
            // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
    }

}

