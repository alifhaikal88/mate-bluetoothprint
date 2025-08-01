/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  com.mbridge.msdk.foundation.entity.g
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;

public final class k
extends a<com.mbridge.msdk.foundation.entity.g> {
    private static k a;

    private k(g g2) {
        super(g2);
    }

    public static k a(g g2) {
        Class<k> class_ = k.class;
        synchronized (k.class) {
            if (a == null) {
                a = new k(g2);
            }
            k k2 = a;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return k2;
        }
    }

    private long b(com.mbridge.msdk.foundation.entity.g g2) {
        k k2 = this;
        synchronized (k2) {
            ContentValues contentValues;
            block6 : {
                contentValues = new ContentValues();
                contentValues.put("id", g2.a());
                contentValues.put("fc_a", Integer.valueOf((int)g2.b()));
                contentValues.put("fc_b", Integer.valueOf((int)g2.c()));
                contentValues.put("ts", Long.valueOf((long)g2.f()));
                contentValues.put("impression_count", Integer.valueOf((int)g2.d()));
                contentValues.put("click_count", Integer.valueOf((int)g2.e()));
                contentValues.put("ts", Long.valueOf((long)g2.f()));
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block6;
                return -1L;
            }
            try {
                long l2 = this.getWritableDatabase().insert("frequence", null, contentValues);
                return l2;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {
                return -1L;
            }
            finally {
            }
        }
    }

    public final void a(com.mbridge.msdk.foundation.entity.g g2) {
        k k2 = this;
        synchronized (k2) {
            if (!this.a(g2.a())) {
                this.b(g2);
            }
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean a(String string2) {
        k k2 = this;
        // MONITORENTER : k2
        Cursor cursor = null;
        String string3 = string2;
        // MONITORENTER : string3
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT id FROM frequence WHERE id='");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        String string4 = stringBuilder.toString();
        cursor = this.getReadableDatabase().rawQuery(string4, null);
        if (cursor != null && cursor.getCount() > 0) {
            // MONITOREXIT : string3
            if (cursor == null) return true;
            cursor.close();
            // MONITOREXIT : k2
            return true;
        }
        // MONITOREXIT : string3
        if (cursor == null) return false;
        cursor.close();
        // MONITOREXIT : k2
        return false;
        {
            catch (Throwable throwable) {
                throw throwable;
            }
        }
        catch (Throwable throwable) {
            block14 : {
                if (cursor == null) throw throwable;
                cursor.close();
                throw throwable;
                catch (Exception exception) {
                    if (cursor == null) break block14;
                    cursor.close();
                    return false;
                }
            }
            // MONITOREXIT : k2
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    public final long[] a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58 : ALOAD_1 : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public final void b() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40.1 : ALOAD : trying to set 1 previously set to 0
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

    public final void b(String string2) {
        k k2 = this;
        synchronized (k2) {
            if (this.a(string2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE frequence Set impression_count=impression_count+1 WHERE id=");
                stringBuilder.append(string2);
                String string3 = stringBuilder.toString();
                if (this.getReadableDatabase() != null) {
                    this.getReadableDatabase().execSQL(string3);
                }
            }
            return;
        }
    }
}

